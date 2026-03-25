package com.gg.grp.subscribe.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.construction.vo.ConstructionContentVO;
import com.gg.grp.subscribe.dto.SgProcurementInformationDTO;
import com.gg.grp.subscribe.mapStrust.SgProcurementInformationEDMapStruct;
import com.gg.grp.subscribe.model.SgProcurementInformationEntity;
import com.gg.grp.subscribe.model.SgZjysmxEntity;
import com.gg.grp.subscribe.service.SgProcurementInformationEntityService;
import com.gg.grp.subscribe.mapper.SgProcurementInformationEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【SG_PROCUREMENT_INFORMATION(采购方案信息表 )】的数据库操作Service实现
* @createDate 2025-12-09 19:24:59
*/
@Service
public class SgProcurementInformationEntityServiceImpl extends ServiceImpl<SgProcurementInformationEntityMapper, SgProcurementInformationEntity>
    implements SgProcurementInformationEntityService{
    // 在类顶部添加日志声明
    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(SgProcurementInformationEntityServiceImpl.class);
    @Autowired
    private SgProcurementInformationEDMapStruct sgProcurementInformationEDMapStruct;
    @Autowired
    private AttachmentService attachmentService;
    @Override
    public List<SgProcurementInformationDTO> saveList(List<SgProcurementInformationDTO> sgProcurementInformationDTOList, String djbh, String xmbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            List<SgProcurementInformationDTO> dtos = sgProcurementInformationDTOList.stream().peek(item -> {
                item.setGsdm(LoginInfo.getCurrCorpCode());
                item.setKjnd(LoginInfo.getCurrAccountantYear());
                item.setXmbh(xmbh);
                item.setDjbh(djbh);
                item.setTbrdm(LoginInfo.getCurrEmployeeCode());
                item.setTbrmc(LoginInfo.getCurrEmployeeName());
                item.setTbbmdm(LoginInfo.getCurrDeptCode());
                item.setTbbmmc(LoginInfo.getCurrDeptName());
                item.setJedx(AmountToChineseUtil.convert(item.getCgMoney()));
                item.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
                item.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<SgProcurementInformationEntity> entityList = sgProcurementInformationEDMapStruct.toEntity(dtos);
            boolean b = true;
            for (SgProcurementInformationEntity entity : entityList) {
                entity.setId(null);
                b = b && save(entity);
            }
            if (b) {
                return findByDjbh(djbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            logger.error("保存采购方案信息时发生异常: ", e);
            throw new GlobalException("保存异常: " + e.getMessage(), e);
        }
    }

    @Override
    public List<SgProcurementInformationDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<SgProcurementInformationEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(SgProcurementInformationEntity::getDjbh, djbh)
                .eq(SgProcurementInformationEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(SgProcurementInformationEntity::getDel, 0);
//                .eq(SgProcurementInformationEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        List<SgProcurementInformationEntity> list = list(ew);
        List<SgProcurementInformationDTO> dto = sgProcurementInformationEDMapStruct.toDTO(list);
        dto.forEach(item -> {
            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.SGB.getModCode(), item.getCgfabh(), "","");
            List<AttachmentVO> cgfaFiles = new ArrayList<>();
            List<AttachmentVO> bmzsmjFiles = new ArrayList<>();
            attachmentVOS.forEach(attachmentVO -> {
                if (attachmentVO.getLevelTwoType().equals("部门章扫描件")) {
                    cgfaFiles.add(attachmentVO);
                }
                if (attachmentVO.getLevelTwoType().equals("采购方案附件")) {
                    bmzsmjFiles.add(attachmentVO);
                }
            });
            item.setCgfaFiles(cgfaFiles);
            item.setBmzsmjFiles(bmzsmjFiles);
        });
        return sgProcurementInformationEDMapStruct.toDTO(list);
    }

    @Override
    public List<SgProcurementInformationDTO> updateList(List<SgProcurementInformationDTO> sgProcurementInformationDTOList, String djbh, String xmbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        Map<Boolean, List<SgProcurementInformationDTO>> map = sgProcurementInformationDTOList.stream()
                .collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
        List<SgProcurementInformationDTO> sgProcurementInformationDTOS = map.get(true);
        if (!sgProcurementInformationDTOS.isEmpty()) {
            sgProcurementInformationEDMapStruct.toEntity(sgProcurementInformationDTOS)
                    .forEach(item -> {
                        LambdaUpdateWrapper<SgProcurementInformationEntity> ew = new LambdaUpdateWrapper<>();
                        ew.eq(SgProcurementInformationEntity::getId, item.getId())
                                .eq(SgProcurementInformationEntity::getDjbh, djbh)
                                .eq(SgProcurementInformationEntity::getGsdm, gsdm)
                                .eq(SgProcurementInformationEntity::getDel, 0)
                                .set(SgProcurementInformationEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                                .set(SgProcurementInformationEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName());
                        item.setJedx( AmountToChineseUtil.convert(item.getCgMoney()));
                        update(item, ew);
                    });
        }
        if (!map.get(false).isEmpty()) {
            saveList(map.get(false),djbh,xmbh);
        }
        return findByDjbh(djbh);
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<SgProcurementInformationEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(SgProcurementInformationEntity::getDjbh, djbh)
                .eq(SgProcurementInformationEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(SgProcurementInformationEntity::getDel, 0)
                .set(SgProcurementInformationEntity::getDel, 1)
                .set(SgProcurementInformationEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(SgProcurementInformationEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(SgProcurementInformationEntity::getDelTime, LocalDateTime.now());
        boolean update = update(ew);
        if (!update) {
            throw new GlobalException("删除异常");
        }

    }

    @Override
    public SgProcurementInformationDTO findByCgfadm(String cgfadm) {
        LambdaQueryWrapper<SgProcurementInformationEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(SgProcurementInformationEntity::getCgfabh, cgfadm)
                .eq(SgProcurementInformationEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(SgProcurementInformationEntity::getDel, 0)
                .eq(SgProcurementInformationEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        SgProcurementInformationEntity entity = getOne(ew);

        return sgProcurementInformationEDMapStruct.toDTO(entity);
    }

    @Override
    public List<ConstructionContentVO> findByXmbh(String xmbh) {
        LambdaQueryWrapper<SgProcurementInformationEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(SgProcurementInformationEntity::getXmbh, xmbh)
                .eq(SgProcurementInformationEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(SgProcurementInformationEntity::getDel, 0)
                .eq(SgProcurementInformationEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        List<SgProcurementInformationEntity> list = list(ew);
        List<ConstructionContentVO> constructionContentVOList = new ArrayList<>();
        list.forEach(item -> {
            ConstructionContentVO constructionContentVO = new ConstructionContentVO();
            constructionContentVO.setXh(item.getXh());
            constructionContentVO.setCgfadm(item.getCgfabh());
            constructionContentVO.setCgfamc(item.getCgfamc());
            constructionContentVO.setCgMoney(item.getCgMoney());
            constructionContentVO.setCgMoneyJedx(item.getJedx());
            constructionContentVO.setCglxdm(item.getCglxdm());
            constructionContentVO.setCglxmc(item.getCglxmc());
            constructionContentVOList.add(constructionContentVO);
        });
        return constructionContentVOList;
    }

    @Override
    public List<ConstructionContentVO> findByCgfaList(List<String> cgfaList) {
        LambdaQueryWrapper<SgProcurementInformationEntity> ew = new LambdaQueryWrapper<>();
        ew.in(SgProcurementInformationEntity::getCgfabh, cgfaList)
                .eq(SgProcurementInformationEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(SgProcurementInformationEntity::getDel, 0)
                .eq(SgProcurementInformationEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        List<SgProcurementInformationEntity> list = list(ew);
        List<ConstructionContentVO> constructionContentVOList = new ArrayList<>();
        list.forEach(item -> {
            ConstructionContentVO constructionContentVO = new ConstructionContentVO();
            constructionContentVO.setXh(item.getXh());
            constructionContentVO.setCgfadm(item.getCgfabh());
            constructionContentVO.setCgfamc(item.getCgfamc());
            constructionContentVO.setCgMoney(item.getCgMoney());
            constructionContentVO.setCgMoneyJedx(item.getJedx());
            constructionContentVO.setCglxdm(item.getCglxdm());
            constructionContentVO.setCglxmc(item.getCglxmc());
            constructionContentVOList.add(constructionContentVO);
        });
        return constructionContentVOList;
    }
}




