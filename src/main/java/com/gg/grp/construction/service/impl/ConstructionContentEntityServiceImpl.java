package com.gg.grp.construction.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.construction.dto.ConstructionContentDTO;
import com.gg.grp.construction.mapStruct.ConstructionContentEDMapStruct;
import com.gg.grp.construction.model.ConstructionContentEntity;
import com.gg.grp.construction.service.ConstructionContentEntityService;
import com.gg.grp.construction.mapper.ConstructionContentEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【CONSTRUCTION_PROJECT_CONTENT(建设——项目内容表)】的数据库操作Service实现
* @createDate 2025-12-16 09:26:36
*/
@Service
public class ConstructionContentEntityServiceImpl extends ServiceImpl<ConstructionContentEntityMapper, ConstructionContentEntity>
    implements ConstructionContentEntityService{

    @Autowired
    private ConstructionContentEDMapStruct constructionContentEDMapStruct;

    @Override
    public List<ConstructionContentDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<ConstructionContentEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ConstructionContentEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ConstructionContentEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(ConstructionContentEntity::getDjbh,djbh)
                .eq(ConstructionContentEntity::getDel, false);
        List<ConstructionContentEntity> constructionContentEntityList = list(wrapper);
        List<ConstructionContentDTO> dto = constructionContentEDMapStruct.toDTO(constructionContentEntityList);

//        dto.forEach(item -> {
//            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.CPB.getModCode(), item.getHtbh(), "签订项目","合同附件");
//            item.setFileList(attachmentVOS);
//        });
        return dto;
    }

    @Override
    public List<ConstructionContentDTO> saveList(List<ConstructionContentDTO> constructionContentDTOS, String djbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<ConstructionContentDTO> dtos = constructionContentDTOS.stream().peek(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setDjbh(djbh);
                item.setCgMoneyJedx(AmountToChineseUtil.convert(item.getCgMoney()));
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<ConstructionContentEntity> entities = constructionContentEDMapStruct.toEntity(dtos);

            boolean saveResult = true;
            for(ConstructionContentEntity entity : entities) {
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
    public List<ConstructionContentDTO> updateList(List<ConstructionContentDTO> constructionContentDTOS, String djbh) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            Map<Boolean, List<ConstructionContentDTO>> map = constructionContentDTOS.stream().collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<ConstructionContentDTO> updateConstructionContentDTOS = map.get(true);
            if (!updateConstructionContentDTOS.isEmpty()){
                constructionContentEDMapStruct.toEntity(updateConstructionContentDTOS).forEach(item -> {
                    LambdaUpdateWrapper<ConstructionContentEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(ConstructionContentEntity::getId, item.getId())
                            .eq(ConstructionContentEntity::getKjnd, kjnd)
                            .eq(ConstructionContentEntity::getGsdm, gsdm)
                            .eq(ConstructionContentEntity::getDjbh, djbh)
                            .eq(ConstructionContentEntity::getDel, false)
                            .set(ConstructionContentEntity::getUpdatePeopleId, zydm)
                            .set(ConstructionContentEntity::getUpdatePeopleName, zymc);
                    item.setCgMoneyJedx(AmountToChineseUtil.convert(item.getCgMoney()));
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
            LambdaUpdateWrapper<ConstructionContentEntity> ew = new LambdaUpdateWrapper<>();
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            ew.eq(ConstructionContentEntity::getGsdm, gsdm)
                    .eq(ConstructionContentEntity::getKjnd, kjnd)
                    .eq(ConstructionContentEntity::getDjbh, djbh)
                    .eq(ConstructionContentEntity::getDel, false)
                    .set(ConstructionContentEntity::getUpdatePeopleId, zydm)
                    .set(ConstructionContentEntity::getUpdatePeopleName, zymc)
                    .set(ConstructionContentEntity::getDelTime, LocalDateTime.now())
                    .set(ConstructionContentEntity::getDel, true)
                    .set(ConstructionContentEntity::getDelPeopleName, zymc)
                    .set(ConstructionContentEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }
    }
}




