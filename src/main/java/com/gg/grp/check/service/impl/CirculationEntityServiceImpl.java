package com.gg.grp.check.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.check.mapper.CirculationRecipientsEntityMapper;
import com.gg.grp.check.model.CirculationRecipientsEntity;
import com.gg.grp.check.param.CirculationParams;
import com.gg.grp.check.vo.CirculationMsgVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;
import com.gg.grp.check.mapper.CirculationEntityMapper;
import com.gg.grp.check.model.CirculationEntity;
import com.gg.grp.check.service.CirculationEntityService;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:05
 * @description:
 * @version: v1.0
 */
@Service
public class CirculationEntityServiceImpl extends ServiceImpl<CirculationEntityMapper, CirculationEntity> implements CirculationEntityService{
    @Autowired
    private CirculationRecipientsEntityMapper circulationRecipientsModelMapper;
    @Override
    public int updateBatch(List<CirculationEntity> list) {
        return baseMapper.updateBatch(list);
    }
    @Override
    public int updateBatchSelective(List<CirculationEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }
    @Override
    public int batchInsert(List<CirculationEntity> list) {
        return baseMapper.batchInsert(list);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveCirculation(CirculationParams params) {
        validateAndProcess(params, false);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addCirculation(CirculationParams params) {
        validateAndProcess(params, true);
    }
    
    /**
     * 验证并处理传阅逻辑
     * @param params 传阅参数
     * @param isAddMode 是否为添加模式（true: addCirculation 使用简化版留言，false: saveCirculation 使用详细版留言）
     */
    private void validateAndProcess(CirculationParams params, boolean isAddMode) {
        if (params.getCyjsrList().isEmpty()) {
            throw new RuntimeException("传阅人不能为空");
        }
        
        String employeeCode = LoginInfo.getCurrEmployeeCode();
        String employeeName = LoginInfo.getCurrEmployeeName();
        
        // 构建传阅主表数据
        CirculationEntity model = new CirculationEntity();
        model.setGsdm(LoginInfo.getCurrCorpCode());
        model.setKjnd(LoginInfo.getCurrAccountantYear());
        model.setDjbh(params.getDjbh());
        model.setDjlx(params.getDjlx());
        model.setFqrid(employeeCode);
        model.setFqsj(LocalDateTime.now());
        
        // 获取单据类型说明
        BillnoType byCode = BillnoType.findByCode(Integer.valueOf(params.getDjlx()));
        String comment = byCode.getComment();
        
        // 根据模式设置不同的留言内容
        String fy;
        if (isAddMode) {
            // addCirculation 使用简化版留言
            fy = "【知会】—— [" + employeeCode + "]" + employeeName + "提醒您：《" + comment + ":" + params.getDjbh() + "》" + params.getFqfy() + "。请及时查阅！";
        } else {
            // saveCirculation 使用详细版留言
            if (StringUtils.isEmpty(params.getNodeName())) {
                fy = "【知会】—— [" + employeeCode + "]" + employeeName + "提醒您：" + "[" + params.getTbrdm() + "]" + params.getTbrmc() + "提交的《" + comment + ":" + params.getDjbh() + "》已终审。请及时查阅";
            } else {
                fy = "【知会】—— [" + employeeCode + "]" + employeeName + "提醒您：" + "[" + params.getTbrdm() + "]" + params.getTbrmc() + "提交的《" + comment + ":" + params.getDjbh() + "》已进入 \"" + params.getNodeName() + "\" 审核环节。请及时查阅";
            }
        }
        model.setFqfy(fy);
        baseMapper.insert(model);
        
        // 批量插入传阅接收人
        insertRecipients(String.valueOf(model.getId()), params.getCyjsrList());
    }
    
    /**
     * 批量插入传阅接收人
     * @param circulationId 传阅 ID
     * @param cyjsrList 传阅人列表
     */
    private void insertRecipients(String circulationId, List<String> cyjsrList) {
        LocalDateTime now = LocalDateTime.now();
        for (String cyjsrid : cyjsrList) {
            CirculationRecipientsEntity recipientsModel = new CirculationRecipientsEntity();
            recipientsModel.setGsdm(LoginInfo.getCurrCorpCode());
            recipientsModel.setKjnd(LoginInfo.getCurrAccountantYear());
            recipientsModel.setCirculationId(Long.valueOf(circulationId));
            recipientsModel.setCyjsrid(cyjsrid);
            recipientsModel.setCreateTime(now);
            recipientsModel.setIsFollow("0");
            recipientsModel.setIsRead("0");
            circulationRecipientsModelMapper.insert(recipientsModel);
        }
    }
    @Override
    public Integer queryUnreadCirculatedMsg() {
        return circulationRecipientsModelMapper.queryUnreadCirculatedMsg(LoginInfo.getCurrEmployeeCode());
    }

    @Override
    public PageInfo<CirculationMsgVO> queryCirculatedMsg(CirculationParams params) {

        PageHelper.startPage(params.getPageNum(), params.getPageSize());
        HashMap<String, Object> map = new HashMap<>();
        map.put("cyjsrid",LoginInfo.getCurrEmployeeCode());
        map.put("pageSize",params.getPageSize());
        map.put("pageNum",params.getPageNum());
        if (StringUtils.isNotEmpty(params.getDjbh())){
            map.put("djbh",params.getDjbh());
        }
        if (StringUtils.isNotEmpty(params.getDjlx())){
            map.put("djlx",params.getDjlx());
        }
        if (StringUtils.isNotEmpty(params.getIsRead())){
            map.put("isRead",params.getIsRead());
        }
        if (StringUtils.isNotEmpty(params.getBeginDate()) && StringUtils.isNotEmpty(params.getEndDate())){
            map.put("beginDate",params.getBeginDate().substring(0,10).concat(" 00:00:00"));
            map.put("endDate",params.getEndDate().substring(0,10).concat(" 23:59:59"));
        }
        List<CirculationMsgVO> jsonObjects = baseMapper.queryCirculatedMsg(map);

        jsonObjects.forEach(jsonObject -> {
            String djlx = jsonObject.getDjlx();
            BillnoType billnoType = BillnoType.findByCode(djlx);
            String comment = billnoType.getComment();
            jsonObject.setDjlx(comment);
        });
        PageInfo<CirculationMsgVO> pageInfo = new PageInfo<>(jsonObjects);

        return pageInfo;
    }

    @Override
    public Boolean updateCirculatedMsg(String circulationId) {
        LambdaUpdateWrapper<CirculationRecipientsEntity> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(CirculationRecipientsEntity::getCirculationId,circulationId)
                .eq(CirculationRecipientsEntity::getCyjsrid,LoginInfo.getCurrEmployeeCode())
                .eq(CirculationRecipientsEntity::getIsRead,"0")
                .set(CirculationRecipientsEntity::getIsRead,"1")
                .set(CirculationRecipientsEntity::getReadTime,LocalDateTime.now());
                return circulationRecipientsModelMapper.update(null,wrapper) >= 0;
    }
}
