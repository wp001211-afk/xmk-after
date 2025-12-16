package com.gg.grp.construction.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.construction.dto.ConstructionPlanDTO;
import com.gg.grp.construction.mapStruct.ConstructionPlanEDMapStruct;
import com.gg.grp.construction.model.ConstructionPlanEntity;
import com.gg.grp.construction.service.ConstructionPlanEntityService;
import com.gg.grp.construction.mapper.ConstructionPlanEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【CONSTRUCTION_PROJECT_PLAN(建设—项目主体计划)】的数据库操作Service实现
* @createDate 2025-12-16 09:26:36
*/
@Service
public class ConstructionPlanEntityServiceImpl extends ServiceImpl<ConstructionPlanEntityMapper, ConstructionPlanEntity>
    implements ConstructionPlanEntityService{

    @Autowired
    private ConstructionPlanEDMapStruct constructionPlanEDMapStruct;

    @Override
    public List<ConstructionPlanDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<ConstructionPlanEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ConstructionPlanEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ConstructionPlanEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(ConstructionPlanEntity::getDjbh,djbh)
                .eq(ConstructionPlanEntity::getDel, false);
        List<ConstructionPlanEntity> constructionPlanEntityList = list(wrapper);
        List<ConstructionPlanDTO> dto = constructionPlanEDMapStruct.toDTO(constructionPlanEntityList);

//        dto.forEach(item -> {
//            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.CPB.getModCode(), item.getHtbh(), "签订项目","合同附件");
//            item.setFileList(attachmentVOS);
//        });
        return dto;
    }

    @Override
    public List<ConstructionPlanDTO> saveList(List<ConstructionPlanDTO> contractProjectGlmxDTOS, String djbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<ConstructionPlanDTO> dtos = contractProjectGlmxDTOS.stream().peek(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setDjbh(djbh);
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<ConstructionPlanEntity> entities = constructionPlanEDMapStruct.toEntity(dtos);

            boolean saveResult = true;
            for(ConstructionPlanEntity entity : entities) {
                saveResult = saveResult && save(entity);
            }
            if(saveResult) {
                return findByDjbh( djbh);
            } else {
                throw new RuntimeException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存失败！！");
        }
    }

    @Override
    public List<ConstructionPlanDTO> updateList(List<ConstructionPlanDTO> constructionPlanDTOS, String djbh) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            Map<Boolean, List<ConstructionPlanDTO>> map = constructionPlanDTOS.stream().collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<ConstructionPlanDTO> updateConstructionPlanDTOS = map.get(true);
            if (!updateConstructionPlanDTOS.isEmpty()){
                constructionPlanEDMapStruct.toEntity(updateConstructionPlanDTOS).forEach(item -> {
                    LambdaUpdateWrapper<ConstructionPlanEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(ConstructionPlanEntity::getId, item.getId())
                            .eq(ConstructionPlanEntity::getKjnd, kjnd)
                            .eq(ConstructionPlanEntity::getGsdm, gsdm)
                            .eq(ConstructionPlanEntity::getDjbh, djbh)
                            .eq(ConstructionPlanEntity::getDel, false)
                            .set(ConstructionPlanEntity::getUpdatePeopleId, zydm)
                            .set(ConstructionPlanEntity::getUpdatePeopleName, zymc);
                    update(item, ew);
                });
            }
            if (!map.get(false).isEmpty()){
                saveList(map.get(false),djbh);
            }
            return findByDjbh( djbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败！！");
        }
    }

    @Override
    public void del(String djbh) {
        try {
            LambdaUpdateWrapper<ConstructionPlanEntity> ew = new LambdaUpdateWrapper<>();
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            ew.eq(ConstructionPlanEntity::getGsdm, gsdm)
                    .eq(ConstructionPlanEntity::getKjnd, kjnd)
                    .eq(ConstructionPlanEntity::getDjbh, djbh)
                    .eq(ConstructionPlanEntity::getDel, false)
                    .set(ConstructionPlanEntity::getUpdatePeopleId, zydm)
                    .set(ConstructionPlanEntity::getUpdatePeopleName, zymc)
                    .set(ConstructionPlanEntity::getDelTime, LocalDateTime.now())
                    .set(ConstructionPlanEntity::getDel, true)
                    .set(ConstructionPlanEntity::getDelPeopleName, zymc)
                    .set(ConstructionPlanEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }
    }
}




