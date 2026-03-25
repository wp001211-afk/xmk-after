package com.gg.grp.contract.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.contract.mapStruct.ContractProjectGlmxEDMapStruct;
import com.gg.grp.contract.model.ContractProjectGlmxEntity;
import com.gg.grp.contract.service.ContractProjectGlmxEntityService;
import com.gg.grp.contract.mapper.ContractProjectGlmxEntityMapper;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【CONTRACT_PROJECT_GLMX(合同项目关联明细)】的数据库操作Service实现
* @createDate 2025-12-14 14:37:39
*/
@Service
public class ContractProjectGlmxEntityServiceImpl extends ServiceImpl<ContractProjectGlmxEntityMapper, ContractProjectGlmxEntity>
    implements ContractProjectGlmxEntityService {

    @Autowired
    private ContractProjectGlmxEDMapStruct contractProjectGlmxEDMapStruct;
    @Autowired
    private AttachmentService attachmentService;

    @Override
    public List<ContractProjectGlmxDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<ContractProjectGlmxEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ContractProjectGlmxEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(ContractProjectGlmxEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(ContractProjectGlmxEntity::getDjbh,djbh)
                .eq(ContractProjectGlmxEntity::getDel, false);
        List<ContractProjectGlmxEntity> contractProjectGlmxEntityList = list(wrapper);
        List<ContractProjectGlmxDTO> dto = contractProjectGlmxEDMapStruct.toDTO(contractProjectGlmxEntityList);

        dto.forEach(item -> {
            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.CPB.getModCode(), item.getHtbh(), "签订项目","合同附件");
            item.setFileList(attachmentVOS);
        });
        return contractProjectGlmxEDMapStruct.toDTO(contractProjectGlmxEntityList);
    }

    @Override
    public List<ContractProjectGlmxDTO> saveList(List<ContractProjectGlmxDTO> contractProjectGlmxDTOS, String djbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<ContractProjectGlmxDTO> dtos = contractProjectGlmxDTOS.stream().peek(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setDjbh(djbh);
                item.setHtjeDx(AmountToChineseUtil.convert(item.getHtje()));
                item.setHtyfkDx(AmountToChineseUtil.convert(item.getHtyfk()));
                item.setZbjeDx(AmountToChineseUtil.convert(item.getZbje()));
                item.setXh(xh.getAndIncrement());
                item.setFKZT("未付款");
            }).collect(Collectors.toList());
            List<ContractProjectGlmxEntity> entities = contractProjectGlmxEDMapStruct.toEntity(dtos);

            boolean saveResult = true;
            for(ContractProjectGlmxEntity entity : entities) {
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
    public List<ContractProjectGlmxDTO> updateList(List<ContractProjectGlmxDTO> contractProjectGlmxDTOS, String djbh) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            Map<Boolean, List<ContractProjectGlmxDTO>> map = contractProjectGlmxDTOS.stream().collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<ContractProjectGlmxDTO> updateContractProjectGlmxDTOS = map.get(true);
            if (!updateContractProjectGlmxDTOS.isEmpty()){
                contractProjectGlmxEDMapStruct.toEntity(updateContractProjectGlmxDTOS).forEach(item -> {
                    LambdaUpdateWrapper<ContractProjectGlmxEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(ContractProjectGlmxEntity::getId, item.getId())
                            .eq(ContractProjectGlmxEntity::getGsdm, gsdm)
                            .eq(ContractProjectGlmxEntity::getDjbh, djbh)
                            .eq(ContractProjectGlmxEntity::getDel, false)
                            .set(ContractProjectGlmxEntity::getUpdatePeopleId, zydm)
                            .set(ContractProjectGlmxEntity::getUpdatePeopleName, zymc);
                    item.setHtjeDx(AmountToChineseUtil.convert(item.getHtje()));
                    item.setHtyfkDx(AmountToChineseUtil.convert(item.getHtyfk()));
                    item.setZbjeDx(AmountToChineseUtil.convert(item.getZbje()));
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
            LambdaUpdateWrapper<ContractProjectGlmxEntity> ew = new LambdaUpdateWrapper<>();
            String gsdm = LoginInfo.getCurrCorpCode();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            ew.eq(ContractProjectGlmxEntity::getGsdm, gsdm)
                    .eq(ContractProjectGlmxEntity::getDjbh, djbh)
                    .eq(ContractProjectGlmxEntity::getDel, false)
                    .set(ContractProjectGlmxEntity::getUpdatePeopleId, zydm)
                    .set(ContractProjectGlmxEntity::getUpdatePeopleName, zymc)
                    .set(ContractProjectGlmxEntity::getDelTime, LocalDateTime.now())
                    .set(ContractProjectGlmxEntity::getDel, true)
                    .set(ContractProjectGlmxEntity::getDelPeopleName, zymc)
                    .set(ContractProjectGlmxEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }
    }

    @Override
    public List<ContractProjectGlmxEntity> getBatchListByDjbh(List<String> djbhList) {

        return baseMapper.getBatchListByDjbh(djbhList);
    }

    @Override
    public ContractProjectGlmxDTO findByHtbh(String htbh) {
        try {
            LambdaQueryWrapper<ContractProjectGlmxEntity> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(ContractProjectGlmxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                    .eq(ContractProjectGlmxEntity::getHtbh,htbh)
                    .eq(ContractProjectGlmxEntity::getDel, false);
            ContractProjectGlmxEntity entity = getOne(wrapper);
            return contractProjectGlmxEDMapStruct.toDTO(entity);
        } catch (Exception e) {
            throw new GlobalException("系统异常，请联系管理员！");
        }
    }

    @Override
    public Boolean updateByHtbh(String htbh, ContractProjectGlmxDTO contractProjectGlmxDTO) {
        try {
            LambdaUpdateWrapper<ContractProjectGlmxEntity> wrapper = new LambdaUpdateWrapper<>();
            wrapper.eq(ContractProjectGlmxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                    .eq(ContractProjectGlmxEntity::getHtbh,htbh)
                    .eq(ContractProjectGlmxEntity::getDel, false);
            ContractProjectGlmxEntity entity = contractProjectGlmxEDMapStruct.toEntity(contractProjectGlmxDTO);
            return update(entity, wrapper);
        } catch (Exception e) {
            throw new GlobalException("系统异常，请联系管理员！");
        }
    }

    @Override
    public Boolean updateJsztByHtbh(String htbh, Boolean jszt) {
        try {
            LambdaUpdateWrapper<ContractProjectGlmxEntity> wrapper = new LambdaUpdateWrapper<>();
            wrapper.eq(ContractProjectGlmxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                    .eq(ContractProjectGlmxEntity::getHtbh,htbh)
                    .eq(ContractProjectGlmxEntity::getDel, false)
                    .set(ContractProjectGlmxEntity::getJszt, jszt);
            return update(wrapper);
        } catch (Exception e) {
            throw new GlobalException("系统异常，请联系管理员！");
        }
    }

}




