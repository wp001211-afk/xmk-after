package com.gg.grp.contract.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.construction.dto.ConstructionMlDTO;
import com.gg.grp.contract.dto.ContractRecordMlDTO;
import com.gg.grp.contract.mapStruct.ContractRecordEDMapStruct;
import com.gg.grp.contract.mapStruct.ContractRecordQrsxxDVMapStruct;
import com.gg.grp.contract.mapStruct.ContractRecordQrsxxEDMapStruct;
import com.gg.grp.contract.model.ContractRecordMlEntity;
import com.gg.grp.contract.model.ContractRecordMlEntity;
import com.gg.grp.contract.service.ContractRecordMlEntityService;
import com.gg.grp.contract.mapper.ContractRecordMlEntityMapper;
import com.gg.grp.contract.vo.ContractRecordMlVO;
import com.gg.grp.paymentProject.param.PayParam;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
* @author 123
* @description 针对表【CONTRACT_RECORD_ML(合同备案目录表)】的数据库操作Service实现
* @createDate 2025-12-18 18:58:23
*/
@Service
public class ContractRecordMlEntityServiceImpl extends ServiceImpl<ContractRecordMlEntityMapper, ContractRecordMlEntity>
    implements ContractRecordMlEntityService{

    @Autowired
    private ContractRecordQrsxxEDMapStruct contractRecordQrsxxEDMapStruct;
    @Autowired
    private ContractRecordEDMapStruct contractRecordEDMapStruct;
    @Autowired
    private AttachmentService attachmentService;


    @Override
    public ContractRecordMlDTO saveOne(ContractRecordMlDTO dto, String djbh) {
        try {
            // 设置创建相关信息
            dto.setGsdm(LoginInfo.getCurrCorpCode());
            dto.setKjnd(LoginInfo.getCurrAccountantYear());
            dto.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            dto.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            dto.setCreateTime(LocalDateTime.now());
            dto.setDjbh(djbh);
            dto.setTbnd(LoginInfo.getCurrAccountantYear());
            dto.setTbrdm(LoginInfo.getCurrEmployeeCode());
            dto.setTbrmc(LoginInfo.getCurrEmployeeName());
            dto.setTbbmdm(LoginInfo.getCurrDeptCode());
            dto.setTbbmmc(LoginInfo.getCurrDeptName());
            dto.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            dto.setHtjeJedx(AmountToChineseUtil.convert(dto.getHtje()));
            dto.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            dto.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            ContractRecordMlEntity entity = contractRecordEDMapStruct.toEntity(dto);
            entity.setId(null);
            boolean saved = save(entity);
            if (saved) {
                return findByDjbh( djbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常: " + e.getMessage());
        }
    }

    @Override
    public ContractRecordMlDTO updateOne(ContractRecordMlDTO dto, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        dto.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        dto.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        dto.setUpdateTime(LocalDateTime.now());
        dto.setHtjeJedx(AmountToChineseUtil.convert(dto.getHtje()));
        ContractRecordMlEntity entity = contractRecordEDMapStruct.toEntity(dto);

        LambdaUpdateWrapper<ContractRecordMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ContractRecordMlEntity::getDjbh, djbh)
                .eq(ContractRecordMlEntity::getGsdm, gsdm)
                .eq(ContractRecordMlEntity::getDel, false)
                .eq(ContractRecordMlEntity::getKjnd, kjnd);

        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public ContractRecordMlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<ContractRecordMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ContractRecordMlEntity::getDjbh, djbh)
                .eq(ContractRecordMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ContractRecordMlEntity::getDel, false)
                .eq(ContractRecordMlEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return contractRecordEDMapStruct.toDTO(getOne(ew));
    }

    @Override
    public ContractRecordMlDTO findByHtbh(String htbh) {
        LambdaQueryWrapper<ContractRecordMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ContractRecordMlEntity::getHtbh, htbh)
                .eq(ContractRecordMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ContractRecordMlEntity::getDel, false)
                .eq(ContractRecordMlEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .orderByDesc(ContractRecordMlEntity::getCreateTime);
        List<ContractRecordMlEntity> list = list(ew);
        if (list.isEmpty()) {
            return null;
        }else {
            return contractRecordEDMapStruct.toDTO(list.get(0));
        }
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<ContractRecordMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ContractRecordMlEntity::getDjbh, djbh)
                .eq(ContractRecordMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ContractRecordMlEntity::getDel, false)
                .eq(ContractRecordMlEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(ContractRecordMlEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ContractRecordMlEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(ContractRecordMlEntity::getUpdateTime, LocalDateTime.now())
                .set(ContractRecordMlEntity::getDel, true)
                .set(ContractRecordMlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ContractRecordMlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(ContractRecordMlEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("CRB");
        LambdaQueryWrapper<ContractRecordMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(ContractRecordMlEntity::getGsdm, gsdm)
                .eq(ContractRecordMlEntity::getKjnd, kjnd)
                .likeRight(ContractRecordMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(ContractRecordMlEntity::getDjbh);

        List<ContractRecordMlEntity> list = list(ew);
        if(!list.isEmpty()){
            ContractRecordMlEntity entity = list.get(0);
            maxBillCode = Integer.parseInt(entity.getDjbh().substring(entity.getDjbh().length()-3, entity.getDjbh().length()));
        }
        int newBillCode = maxBillCode +1;
        String billCode = String.valueOf(newBillCode);
        while(true){
            if(billCode.length() == 3){
                break;
            }else{
                billCode = "0"+billCode;
            }
        }
        return bef.append(billCode).toString();
    }

    @Override
    public PageInfo<ContractRecordMlVO> queryNeedRecordList(PayParam param) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<ContractRecordMlVO> list = baseMapper.queryNeedRecordList(param, LoginInfo.getCurrCorpCode());
        list.forEach(item -> {
            if ("0".equals(item.getIsBeian())){
                item.setIsBeian("否");
            }
            if ("1".equals(item.getIsBeian())){
                item.setIsBeian("是");
            }
            if (StringTool.isNotEmpty(item.getHtbh())){
                List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.CPB.getModCode(), item.getHtbh(), "签订项目","合同附件");
                JSONArray jsonArray = new JSONArray();
                attachmentVOS.forEach(attachmentVO -> {
                    JSONObject json1 = new JSONObject();
                    json1.put("label",attachmentVO.getName());
                    json1.put("value",attachmentVO.getDownloadUrl());
                    jsonArray.add(json1);
                });
                item.setFileDownloadList(jsonArray);
            }
        });
        return new PageInfo<>(list);
    }

    @Override
    public ContractRecordMlVO findBaseInfoByHtbh(String htbh) {
       return baseMapper.findBaseInfoByHtbh(htbh, LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear());
    }
}




