package com.gg.grp.argument.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.dto.LzglZjxxDTO;
import com.gg.grp.argument.mapStruct.LzglMlDVMapStruct;
import com.gg.grp.argument.mapStruct.LzglMlEDMapStruct;
import com.gg.grp.argument.mapStruct.LzglXmxxDVMapStruct;
import com.gg.grp.argument.mapStruct.LzglZjxxDVMapStruct;
import com.gg.grp.argument.model.LzglMlEntity;
import com.gg.grp.argument.param.LzglBillParam;
import com.gg.grp.argument.service.LzglMlEntityService;
import com.gg.grp.argument.mapper.LzglMlEntityMapper;
import com.gg.grp.argument.service.LzglXmxxEntityService;
import com.gg.grp.argument.service.LzglZjxxEntityService;
import com.gg.grp.argument.vo.LzglMlVO;
import com.gg.grp.argument.vo.LzglXmxxVO;
import com.gg.grp.argument.vo.LzglZjxxVO;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.event.model.BillOneToManyEvent;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.project.service.ProjectChangeEntityService;
import com.gg.grp.project.service.ProjectFileChangeEntityService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【LZGL_ML(项目论证管理目录表)】的数据库操作Service实现
* @createDate 2025-11-28 10:25:28
*/
@Service("LzglMlEntityServiceImpl")
public class LzglMlEntityServiceImpl extends ServiceImpl<LzglMlEntityMapper, LzglMlEntity>
    implements LzglMlEntityService, ProjectUpdateAudit, ProjectLifeService {

    @Autowired
    private LzglMlEDMapStruct lzglMlEDMapStruct;
    @Autowired
    private LzglMlDVMapStruct lzglMlDVMapStruct;
    @Autowired
    private CommonAuditMapper commonAuditMapper;
    @Autowired
    private LzglXmxxDVMapStruct lzglXmxxDVMapStruct;
    @Autowired
    private LzglZjxxDVMapStruct lzglZjxxDVMapStruct;
    @Autowired
    private LzglXmxxEntityService lzglXmxxEntityService;
    @Autowired
    private LzglZjxxEntityService lzglZjxxEntityService;
    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;
    @Autowired
    private PubObjFlowEntityService pubObjFlowEntityService;
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    private ProjectFileChangeEntityService projectFileChangeEntityService;
    @Autowired
    private ProjectChangeEntityService projectChangeEntityService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @Override
    public LzglMlDTO saveOne(LzglMlDTO lzglMlDTO, String mlid, String djbh,String lzfs) {
        try {
            // 设置创建相关信息
            lzglMlDTO.setGsdm(LoginInfo.getCurrCorpCode());
            lzglMlDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            lzglMlDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            lzglMlDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            lzglMlDTO.setCreateTime(LocalDateTime.now());
            lzglMlDTO.setMlid(mlid);
            lzglMlDTO.setDjbh(djbh);
            lzglMlDTO.setLzfs(lzfs);
            lzglMlDTO.setTbnd(LoginInfo.getCurrAccountantYear());
            lzglMlDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
            lzglMlDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
            lzglMlDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
            lzglMlDTO.setTbbmmc(LoginInfo.getCurrDeptName());
            lzglMlDTO.setFlowCode(DocumentStatus.LZD.getFlowCode());
            lzglMlDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            lzglMlDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            lzglMlDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            LzglMlEntity entity = lzglMlEDMapStruct.toEntity(lzglMlDTO);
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
    public LzglMlDTO updateOne(LzglMlDTO lzglMlDTO, String mlid, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        lzglMlDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        lzglMlDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        lzglMlDTO.setUpdateTime(LocalDateTime.now());
        if (lzglMlDTO.getCurrentShjd() == AuditStatusConstants.CURRENT_CHECK_NODE){
            lzglMlDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
        }else if (lzglMlDTO.getCurrentShjd() == AuditStatusConstants.START_CHECK_NODE){
            lzglMlDTO.setShzt(BillCheckStatusEnum.COMMIT.getStatus());
        }else if (lzglMlDTO.getCurrentShjd() == AuditStatusConstants.FINAL_CHECK_NODE_FLAG){
            lzglMlDTO.setShzt(BillCheckStatusEnum.REVIEWED.getStatus());
        }else {
            lzglMlDTO.setShzt(BillCheckStatusEnum.AUDIT.getStatus());
        }
        LzglMlEntity entity = lzglMlEDMapStruct.toEntity(lzglMlDTO);

        LambdaUpdateWrapper<LzglMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(LzglMlEntity::getMlid, mlid)
                .eq(LzglMlEntity::getDjbh, djbh)
                .eq(LzglMlEntity::getGsdm, gsdm)
                .eq(LzglMlEntity::isDel, false);
//                .eq(LzglMlEntity::getKjnd, kjnd);

        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public LzglMlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<LzglMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(LzglMlEntity::getDjbh, djbh)
                .eq(LzglMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(LzglMlEntity::isDel, false);
        LzglMlDTO dto = lzglMlEDMapStruct.toDTO(getOne(ew));
        if (dto.getShzt().equals(BillCheckStatusEnum.SAVE.getStatus()) || dto.getShzt().equals(BillCheckStatusEnum.REVIEWED.getStatus())){
            return dto;
        }else {
            Integer nextShjd = dto.getNextShjd();
            PubObjFlowEntity pubObjFlow = pubObjFlowEntityService.selectNowNodeByCon(dto.getFlowCode(), String.valueOf(BillnoType.LZD.getCode()), dto.getDjbh(), nextShjd);
            if (pubObjFlow==null){
                dto.setNodeName("");
            }else{
                dto.setNodeName(pubObjFlow.getNodeName());
            }
            return dto;
        }

    }

    @Override
    public void del( String djbh) {
        LambdaUpdateWrapper<LzglMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(LzglMlEntity::getDjbh, djbh)
                .eq(LzglMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(LzglMlEntity::isDel, false)
                .set(LzglMlEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(LzglMlEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(LzglMlEntity::getUpdateTime, LocalDateTime.now())
                .set(LzglMlEntity::isDel, true)
                .set(LzglMlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(LzglMlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(LzglMlEntity::getDelTime, LocalDateTime.now());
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
        StringBuilder bef = new StringBuilder("LZD");
        LambdaQueryWrapper<LzglMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(LzglMlEntity::getGsdm, gsdm)
                .eq(LzglMlEntity::getKjnd, kjnd)
                .likeRight(LzglMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(LzglMlEntity::getDjbh);

        List<LzglMlEntity> list = list(ew);
        if(!list.isEmpty()){
            LzglMlEntity lzglMlEntity = list.get(0);
            maxBillCode = Integer.parseInt(lzglMlEntity.getDjbh().substring(lzglMlEntity.getDjbh().length()-3, lzglMlEntity.getDjbh().length()));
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
    public String selectMaxMlid() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,6);
        StringBuilder bef = new StringBuilder(busiDate);
        LambdaQueryWrapper<LzglMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(LzglMlEntity::getGsdm, gsdm)
                .eq(LzglMlEntity::getKjnd, kjnd)
                .likeRight(LzglMlEntity::getMlid, bef)
                .orderByDesc(LzglMlEntity::getMlid);

        List<LzglMlEntity> list = list(ew);
        if(!list.isEmpty()){
            LzglMlEntity lzglMlEntity = list.get(0);
            maxBillCode = Integer.parseInt(lzglMlEntity.getDjbh().substring(lzglMlEntity.getDjbh().length()-4, lzglMlEntity.getDjbh().length()));
        }
        int newBillCode = maxBillCode +1;
        String billCode = String.valueOf(newBillCode);
        while(true){
            if(billCode.length() == 4){
                break;
            }else{
                billCode = "0"+billCode;
            }
        }
        return bef.append(billCode).toString();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        LzglMlDTO entity = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("论证单据不存在！"));

        entity.setShzt(shzt);
        entity.setCurrentShjd(currSHJD);
        entity.setNextShjd(nextSHJD);
        entity.setFlowCode(flowCode);
        entity.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        entity.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        if (StringUtils.isNotBlank(param.getCzmc())) {
            List<LzglXmxxDTO> xmxxDTOS=null;
            List<String> projectBhs =null;
            BillOneToManyEvent billCommonEvent =null;
            switch (param.getCzmc()) {
                case "提交":
                    entity.setSsrid(LoginInfo.getCurrEmployeeCode());
                    entity.setSsrmc(LoginInfo.getCurrEmployeeName());
                    entity.setSsrq(LocalDateTime.now());
                    //获取论证单的专家信息列表
                    List<LzglZjxxDTO> zjxxDTOS = lzglZjxxEntityService.findByDjbh(param.getBillNo());
                    // 提取 zjZh 字段并拼接成以逗号开头和结尾的 shrdm 字符串
                    String shrdm = "," + zjxxDTOS.stream()
                            .map(LzglZjxxDTO::getZjZh)
                            .filter(StringUtils::isNotBlank)
                            .collect(Collectors.joining(",")) + ",";
                    // 提取 zjxm 字段并拼接成中间用逗号分隔的 shrmc 字符串
                    String shrmc = zjxxDTOS.stream()
                            .map(LzglZjxxDTO::getZjxm)
                            .filter(StringUtils::isNotBlank)
                            .collect(Collectors.joining(","));
                    //TODO 方案一、配置一条专家审核的节点 审核人初始为空 提交时修改 查询最后一条审核流程
                    PubObjFlowEntity pubObjFlowEntity = pubObjFlowEntityService.selectNextNodeByCon(flowCode,  String.valueOf(BillnoType.LZD.getCode()), param.getBillNo(), AuditStatusConstants.END_CHECK_NODE);
                    pubObjFlowEntity.setShr1(shrdm);
                    pubObjFlowEntity.setShrmc(shrmc);
                    pubObjFlowEntityService.updateNextNodeByCon(pubObjFlowEntity, flowCode,  String.valueOf(BillnoType.LZD.getCode()), param.getBillNo(), AuditStatusConstants.END_CHECK_NODE);
                    xmxxDTOS = lzglXmxxEntityService.findByDjbh(param.getBillNo());
                    projectBhs = xmxxDTOS.stream().map(LzglXmxxDTO::getXmbh).collect(Collectors.toList());
                    billCommonEvent = new BillOneToManyEvent(this, DocumentStatus.SDSHZ,
                            BillEventType.LZDCHECK, Long.valueOf(entity.getId())
                            , entity.getDjbh(), projectBhs, null,DocumentStatus.LZJD.getModeCode());
                    //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
                    applicationEventPublisher.publishEvent(billCommonEvent);

                    //                    //TODO 方案二、查询最后一条审核流程 然后修改最后一条 在插入一个新的最后节点的审核流程
//                    PubObjFlowEntity pubObjFlowEntity = pubObjFlowEntityService.selectNextNodeByCon(flowCode, String.valueOf(BillnoType.LZD.getCode()), param.getBillNo(), AuditStatusConstants.END_CHECK_NODE);
//                    String auditAftFlag = pubObjFlowEntity.getAuditFlag()+1;
//                    pubObjFlowEntity.setAuditAftFlag(auditAftFlag);
//                    //修改节点信息
//                    pubObjFlowEntityService.updateByCon(pubObjFlowEntity, flowCode, String.valueOf(BillnoType.LZD.getCode()), param.getBillNo(), Integer.valueOf(pubObjFlowEntity.getAuditFlag()));
//                    PubObjFlowEntity pubObjFlow = new PubObjFlowEntity();
//                    pubObjFlow.setPofId(UUID.randomUUID().toString().toUpperCase());
//                    pubObjFlow.setGsdm(LoginInfo.getCurrCorpCode());
//                    pubObjFlow.setKjnd(LoginInfo.getCurrAccountantYear());
//                    pubObjFlow.setModcode(BillnoType.LZD.getModCode());
//                    pubObjFlow.setDjlx(String.valueOf(BillnoType.LZD.getCode()));
//                    pubObjFlow.setDjh(param.getBillNo());
//                    pubObjFlow.setShr1(shrdm);
//                    pubObjFlow.setFlowcode(flowCode);
//                    pubObjFlow.setAuditFlag(auditAftFlag);
//                    pubObjFlow.setAuditAftFlag(String.valueOf(AuditStatusConstants.END_CHECK_NODE));
//                    pubObjFlow.setIsaudit(AuditStatusConstants.IS_AUDIT_NO);
//                    pubObjFlow.setShrmc(shrmc);
//                    pubObjFlow.setNodeName("专家审核");
//                    pubObjFlow.setCountersignFlag(true);
//                    pubObjFlowEntityService.insert(pubObjFlow);
                    break;
                case "审核":
                    if (shzt == 4) {
                        xmxxDTOS = lzglXmxxEntityService.findByDjbh(param.getBillNo());
                        xmxxDTOS.forEach(xmxx -> {
                            PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(xmxx.getXmbh());
                            if (xmxxDTO.getSfjslz() && xmxxDTO.getSfkxxlz()){
                                if("建议实施".equals(xmxx.getLzjg())){
                                    pmsXmxxEntityService.updateLcztByXmbhList(xmxx.getXmbh(),4);
                                }
                                if ("建议修订后实施".equals(xmxx.getLzjg())){
                                    pmsXmxxEntityService.updateLcztByXmbhList(xmxx.getXmbh(),3);
                                    List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), xmxx.getXmbh(), null,null);
                                    projectFileChangeEntityService.insertList(attachmentVOS,null);
                                    attachmentService.deleteAttachment(attachmentVOS);
                                    projectChangeEntityService.insert(xmxx);
                                }
                            }else {
                                pmsXmxxEntityService.updateLcztByXmbhList(xmxx.getXmbh(),2);
                            }
                        });
                        projectBhs = xmxxDTOS.stream().map(LzglXmxxDTO::getXmbh).collect(Collectors.toList());
                        billCommonEvent = new BillOneToManyEvent(this, DocumentStatus.LZD,
                                BillEventType.LZDCHECKED, Long.valueOf(entity.getId())
                                , entity.getDjbh(), projectBhs, null,DocumentStatus.LZJD.getModeCode());
                        //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
                        applicationEventPublisher.publishEvent(billCommonEvent);
                    }
                    entity.setShrid(LoginInfo.getCurrEmployeeCode());
                    entity.setShrmc(LoginInfo.getCurrEmployeeName());
                    entity.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        LzglMlEntity lzglMl = lzglMlEDMapStruct.toEntity(entity);
        updateById(lzglMl);
    }

    @Override
    public Object getByIdOrBh(Long id, String bh) {
        if (id != null){
            return getById(id);
        }
        if (bh != null){
            return findByDjbh(bh);
        }
        return null;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return commonAuditMapper.validAuditNodeCommon("LZGL_ML",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {

        LzglMlDTO lzglMlDTO = findByDjbh(moduleNO);
        LzglMlVO lzglMlVO = lzglMlDVMapStruct.toVO(lzglMlDTO);

        List<LzglXmxxDTO> xmxxDTOS = lzglXmxxEntityService.findByDjbh(moduleNO);
        List<LzglXmxxVO> xmxxVOS = lzglXmxxDVMapStruct.toVO(xmxxDTOS);

        List<LzglZjxxDTO> zjxxDTOS = lzglZjxxEntityService.findByDjbh(moduleNO);
        List<LzglZjxxVO> zjxxVOS = lzglZjxxDVMapStruct.toVO(zjxxDTOS);

        LzglBillParam param = new LzglBillParam();
        param.setLzglMlVO(lzglMlVO);
        param.setLzglXmxxListVO(xmxxVOS);
        param.setLzglZjxxListVO(zjxxVOS);
        return param;
    }
}




