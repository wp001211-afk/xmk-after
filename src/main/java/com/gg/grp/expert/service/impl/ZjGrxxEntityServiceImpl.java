package com.gg.grp.expert.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.expert.dto.ZjGrxxDTO;
import com.gg.grp.expert.mapStruct.ZjGrxxDVMapStruct;
import com.gg.grp.expert.mapStruct.ZjGrxxEDMaoStruct;
import com.gg.grp.expert.model.ZjGrxxEntity;
import com.gg.grp.expert.param.ZjParam;
import com.gg.grp.expert.service.ZjGrxxEntityService;
import com.gg.grp.expert.mapper.ZjGrxxEntityMapper;
import com.gg.grp.expert.vo.ZjGrxxVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

/**
* @author 123
* @description 针对表【ZJ_GRXX(专家——个人基础信息表)】的数据库操作Service实现
* @createDate 2025-11-11 10:06:58
*/
@Service
public class ZjGrxxEntityServiceImpl extends ServiceImpl<ZjGrxxEntityMapper, ZjGrxxEntity>
    implements ZjGrxxEntityService{

    @Autowired
    private ZjGrxxEDMaoStruct zjGrxxEDMaoStruct;
    @Autowired
    private ZjGrxxDVMapStruct zjGrxxDVMapStruct;

    @Override
    public boolean save(ZjGrxxDTO zjGrxxDTO) {
        // 获取当前登录信息
        String currentKjnd = LoginInfo.getCurrAccountantYear();
        String currentGsdm = LoginInfo.getCurrCorpCode();
        String zyxm = StringTool.getMergeString(LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrEmployeeName());
        if (currentKjnd == null || currentGsdm == null) {
            throw new GlobalException("无法获取当前会计年度或公司代码");
        }
        zjGrxxDTO.setGsdm(currentGsdm);
        zjGrxxDTO.setKjnd(currentKjnd);
        zjGrxxDTO.setCreatorPersonal(zyxm);
        ZjGrxxEntity zjGrxxEntity = zjGrxxEDMaoStruct.toEntity(zjGrxxDTO);
        zjGrxxEntity.setZjgs(zjGrxxDTO.getZjgs().toString());
        return save(zjGrxxEntity);
    }
;
    @Override
    public boolean delete(String zjId) {
        String zyxm = StringTool.getMergeString(LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrEmployeeName());
        LambdaUpdateWrapper<ZjGrxxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ZjGrxxEntity::getId, zjId)
                .eq(ZjGrxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(ZjGrxxEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(ZjGrxxEntity::getDel, "0")
                .set(ZjGrxxEntity::getUpdatePersonal,zyxm)
                .set(ZjGrxxEntity::getUpdateTime, LocalDateTime.now())
                .set(ZjGrxxEntity::getDelTime, LocalDateTime.now())
                .set(ZjGrxxEntity::getDel,"1");
        return  remove(ew);
    }

    @Override
    public boolean update(ZjGrxxDTO zjGrxxDTO) {
        String zyxm = StringTool.getMergeString(LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrEmployeeName());
        LambdaQueryWrapper<ZjGrxxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ZjGrxxEntity::getId, zjGrxxDTO.getId())
                .eq(ZjGrxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ZjGrxxEntity::getDel, "0");
//                .eq(ZjGrxxEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        zjGrxxDTO.setUpdatePersonal(zyxm);
        ZjGrxxEntity zjGrxxEntity = zjGrxxEDMaoStruct.toEntity(zjGrxxDTO);
        return update(zjGrxxEntity,ew);
    }

    @Override
    public ZjGrxxDTO selectByZjId(String zjId) {
        LambdaQueryWrapper<ZjGrxxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ZjGrxxEntity::getId, zjId)
                .eq(ZjGrxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ZjGrxxEntity::getDel, "0");
//                .eq(ZjGrxxEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return zjGrxxEDMaoStruct.toDTO(getOne(ew));
    }

    @Override
    @SuppressWarnings("unchecked")
    public PageInfo<ZjGrxxDTO> selectAll(ZjParam zjParam) {
        LambdaQueryWrapper<ZjGrxxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ZjGrxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
        .eq(ZjGrxxEntity::getKjnd, zjParam.getKjnd())
                .eq(ZjGrxxEntity::getDel, "0")
                .like(ZjGrxxEntity::getZjName, zjParam.getZjxm());
        if (!Objects.isNull(zjParam.getZjgs())&&zjParam.getZjgs().size()>0){
           ew.and(item->{
               zjParam.getZjgs().stream().forEach(zjgs -> {
                   //表中根据专家归属来进行区分
                   item.or().like(ZjGrxxEntity::getZjgs, zjgs);
               });
           });
        }else {
            ew.eq(ZjGrxxEntity::getZjgs, "");
        }
        PageHelper.startPage(zjParam.getPageNum(), zjParam.getPageSize());
        List<ZjGrxxEntity> list = list(ew);
        PageInfo pageInfo = new PageInfo(list);

        List<ZjGrxxDTO> zjGrxxDTOList = zjGrxxEDMaoStruct.toDTO(list);
         pageInfo.setList(zjGrxxDTOList);
         return pageInfo;
    }

    @Override
    public Page<ZjGrxxDTO> selectAll1(ZjParam zjParam) {
        return null;
    }

    @Override
    public List<ZjGrxxDTO> randomSelectExperts(ZjParam zjParam) {
        // 构建查询条件
        LambdaQueryWrapper<ZjGrxxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ZjGrxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ZjGrxxEntity::getDel, "0");

        // 添加专家归属条件
        if (!Objects.isNull(zjParam.getZjgs()) && zjParam.getZjgs().size() > 0) {
            ew.and(wrapper -> {
                zjParam.getZjgs().forEach(zjgs -> {
                    wrapper.or().like(ZjGrxxEntity::getZjgs, zjgs);
                });
            });
        }

        // 查询符合条件的所有专家
        List<ZjGrxxEntity> allMatchedExperts = list(ew);

        // 如果没有匹配的专家，返回空列表
        if (allMatchedExperts.isEmpty()) {
            throw new GlobalException("当前专项没有专家。");
        }

        // 获取需要抽取的数量，使用pageSize作为抽取数量
        int requiredCount = zjParam.getRequiredCount() != null ? zjParam.getRequiredCount() : 0;
        if (requiredCount <= 0) {
            // 如果未指定数量，默认返回3个
            requiredCount = 3;
        }

        // 如果请求的数量大于等于匹配的专家总数，则返回所有专家（随机排序）
        if (requiredCount >= allMatchedExperts.size()) {
            // 随机打乱顺序
//            Collections.shuffle(allMatchedExperts);
//            List<ZjGrxxEntity> result = allMatchedExperts.subList(0, Math.min(requiredCount, allMatchedExperts.size()));
//            return zjGrxxEDMaoStruct.toDTO(result);
            throw new GlobalException("当前专项专家少于需要抽取的人数,请减少抽取人数。");
        }

        // 使用Set来确保不重复选择
        Set<Integer> selectedIndices = new HashSet<>();
        Random random = new Random();
        List<ZjGrxxEntity> selectedExperts = new ArrayList<>();

        // 随机选择指定数量的专家，确保不重复
        while (selectedIndices.size() < requiredCount) {
            int randomIndex = random.nextInt(allMatchedExperts.size());
            if (!selectedIndices.contains(randomIndex)) {
                selectedIndices.add(randomIndex);
                selectedExperts.add(allMatchedExperts.get(randomIndex));
            }
        }

        return zjGrxxEDMaoStruct.toDTO(selectedExperts);
    }
}




