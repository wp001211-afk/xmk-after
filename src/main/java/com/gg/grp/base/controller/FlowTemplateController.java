package com.gg.grp.base.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.CheckBillType;
import com.gg.grp.base.model.vo.*;
import com.gg.grp.check.model.PubObjFlowTempEntity;
import com.gg.grp.check.service.PubObjFlowTempEntityService;
import com.gg.grp.base.utils.BeanConvertUtils;
import com.gg.grp.base.utils.ConvertUtils;
import com.gg.grp.project.service.PmsFundsSourceEntityService;
import com.gg.grp.projectBaseConfig.model.dto.PmsSpecialProjectTypeDTO;
import com.gg.grp.projectBaseConfig.model.dto.PmsYearlySpecialProjectDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsSpecialProjectType;
import com.gg.grp.projectBaseConfig.model.vo.PmsSpecialProjectTypeVO;
import com.gg.grp.projectBaseConfig.model.vo.PmsYearlySpecialProjectVO;
import com.gg.grp.projectBaseConfig.service.IPmsSpecialProjectMainService;
import com.gg.grp.projectBaseConfig.service.IPmsSpecialProjectTypeService;
import com.gg.grp.projectBaseConfig.service.IPmsYearlySpecialProjectService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 流程模板控制器
 * @author rmx
 */
@Tag(name = "流程模板管理")
@RestController
@RequestMapping("/flow/template")
@RequiredArgsConstructor
public class FlowTemplateController {

    /**
     * 审核流程模板表的编辑专用服务
     */
    private final PubObjFlowTempEntityService pubObjFlowTempService;
    private final IPmsYearlySpecialProjectService pmsYearlySpecialProjectService;


    // 添加缺失的Mapper注入
//    @Autowired
//    private ZcSqmlMapper zcSqmlMapper;
//    @Autowired
//    private ZcPzmlMapper zcPzmlMapper;
//    @Autowired
//    private ZcDjmlMapper zcDjmlMapper;
//    @Autowired
//    private ZcglMlMapper zcglMapper;
//    @Autowired
//    private ZcCzmlMapper zcCzmlMapper;
//    @Autowired
//    private ZcyhywmlMapper zcyhywmlMapper;

    // 添加缺失的服务类注入（这些类需要创建）
//    @Autowired
//    private TemplateTemporaryService templateTemporaryService;

    /**
     * 获取所有单据类型
     * @return
     */
    @GetMapping("/getBillType")
    public Result<List<BillTypeVO>> getBillType() {
        List<BillnoType> typeList = Arrays.stream(BillnoType.values())
                .collect(Collectors.toList());
        List<BillTypeVO> billTypeVoS = BeanConvertUtils
                .convertListTo(typeList, BillTypeVO::new);
        return Result.success("查询所有单据类型成功!", billTypeVoS);
    }
    /**
     * 获取所有审核单据类型
     * @return
     */
    @GetMapping("/getCheckBillType")
    public Result<List<BillTypeVO>> getCheckBillType() {
        List<CheckBillType> typeList = Arrays.stream(CheckBillType.values())
                .collect(Collectors.toList());
        List<BillTypeVO> billTypeVoS = BeanConvertUtils
                .convertListTo(typeList, BillTypeVO::new);
        return Result.success("查询所有单据类型成功!", billTypeVoS);
    }


    /**
     * 获取业务类型
     */
    @GetMapping(value = "getBusinessType")
    public Result findBaseLib(@RequestParam("billTypeId") Integer billTypeId) {
        List<BusinessVO> dataModels = new ArrayList<>() ;
        if (billTypeId == 100 || billTypeId == 101) {
            IPage<PmsYearlySpecialProjectVO> page = pmsYearlySpecialProjectService.selectPmsYearlySpecialProjectPage(new PmsYearlySpecialProjectDTO());
            page.getRecords().forEach(item -> {
                BusinessVO businessVO = new BusinessVO();
                businessVO.setBusinessCode(item.getTypeCode());
                businessVO.setBusinessName(item.getTypeName());
                dataModels.add(businessVO);
            });
        }else {
            BusinessVO businessVO = new BusinessVO();
            businessVO.setBusinessCode("01");
            businessVO.setBusinessName("");
            dataModels.add(businessVO);
        }

        return Result.success(dataModels);
    }
    /**
     * 获取单据类型的审核节点及其审核人
     * @param billTypeId 单据类型id
     * @return 审核节点列表及其审核人
     */
    @GetMapping("/getNodes")
    public Result getNodes(@RequestParam("billTypeId") Integer billTypeId,@RequestParam(value = "businessType",required = false) String businessType ) {
        CheckFlowTemplateBillVO checkFlowTemplateBillVO = new CheckFlowTemplateBillVO();
        checkFlowTemplateBillVO.setBillTypeId(billTypeId);
        checkFlowTemplateBillVO.setBillTypeName(BillnoType.findByCode(billTypeId).getComment());

        LambdaQueryWrapper<PubObjFlowTempEntity> pubObjFlowTempWrapper = new LambdaQueryWrapper<>();
        pubObjFlowTempWrapper.eq(PubObjFlowTempEntity::getGsdm, LoginInfo.getCurrCorpCode());
        pubObjFlowTempWrapper.eq(PubObjFlowTempEntity::getDjlxid, billTypeId);
        pubObjFlowTempWrapper.orderByAsc(PubObjFlowTempEntity::getJddm);
        if (StringUtils.isNotBlank(businessType)){
            pubObjFlowTempWrapper.eq(PubObjFlowTempEntity::getXh, businessType);
        }
        List<PubObjFlowTempEntity> pubObjFlowTempList = pubObjFlowTempService.list(pubObjFlowTempWrapper);
        List<FlowTemplateNodeVO> nodeVoList = new ArrayList<>();

        FlowTemplateNodeVO currentFlowTemplateNodeVO = null;
        Integer lastXh = null;

        for (PubObjFlowTempEntity pubObjFlowTemp : pubObjFlowTempList) {
            Integer currentXh = pubObjFlowTemp.getJddm();

            // 如果序号变化或当前节点为空，创建新节点
            if (currentFlowTemplateNodeVO == null || !currentXh.equals(lastXh)) {
                currentFlowTemplateNodeVO = new FlowTemplateNodeVO();
                currentFlowTemplateNodeVO.setJddm(Integer.valueOf(currentXh));
                currentFlowTemplateNodeVO.setJdmc(pubObjFlowTemp.getJdmc());
                currentFlowTemplateNodeVO.setJdshtj(pubObjFlowTemp.getJdshtj());
                currentFlowTemplateNodeVO.setNodeAuditorList(new ArrayList<>());
                currentFlowTemplateNodeVO.setXh(currentXh);
                nodeVoList.add(currentFlowTemplateNodeVO);
                lastXh = currentXh;
            }

            // 添加审批人信息到当前节点
            FlowTemplateAuditorVO auditorVo = new FlowTemplateAuditorVO();
            auditorVo.setShrdm(pubObjFlowTemp.getShrdm());
            auditorVo.setShrxm(pubObjFlowTemp.getShrxm());
            auditorVo.setDynamicAcquisition(ConvertUtils.convertStringToBoolean(pubObjFlowTemp.getDynamicAcquisition()));
            auditorVo.setShtj(pubObjFlowTemp.getShtj());
            auditorVo.setJdshtj(pubObjFlowTemp.getJdshtj());

            currentFlowTemplateNodeVO.getNodeAuditorList().add(auditorVo);
        }

        checkFlowTemplateBillVO.setNodeList(nodeVoList);
        return Result.success("查询成功!", checkFlowTemplateBillVO);
    }

    /**
     * 获取单据类型的审核节点及其审核人
     * @param templateBillVo 模板单信息
     * @return 审核节点列表及其审核人
     */
    @PostMapping("/saveNodes")
    public Result saveNodes(@RequestBody @Validated CheckFlowTemplateBillVO templateBillVo) {
        List<FlowTemplateNodeVO> nodeList = templateBillVo.getNodeList();
//        templateTemporaryService.checkBeforeSave(nodeList);

//        int count = 1;
        List<PubObjFlowTempEntity> pubObjFlowTempList = new ArrayList<>();
        for (FlowTemplateNodeVO node : nodeList){
//            int finalCount = count;
            node.getNodeAuditorList().forEach(auditor -> {
                PubObjFlowTempEntity pubObjFlowTemp = new PubObjFlowTempEntity();
                pubObjFlowTemp.setJddm(node.getJddm());
                pubObjFlowTemp.setJdmc(node.getJdmc());
                pubObjFlowTemp.setJdshtj(auditor.getJdshtj());
                pubObjFlowTemp.setDjlxid(templateBillVo.getBillTypeId());
                pubObjFlowTemp.setXh(templateBillVo.getBusinessType());
                pubObjFlowTemp.setGsdm(LoginInfo.getCurrCorpCode());
                pubObjFlowTemp.setShrdm(StringUtils.isNotBlank(auditor.getShrdm())?auditor.getShrdm():"");
                pubObjFlowTemp.setShrxm(StringUtils.isNotBlank(auditor.getShrxm())?auditor.getShrxm():"");
                pubObjFlowTemp.setShtj(auditor.getShtj());
                pubObjFlowTemp.setDynamicAcquisition(ConvertUtils.convertBooleanToString(auditor.getDynamicAcquisition()));
                pubObjFlowTemp.setCountersignFlag(node.getCountersignFlag());
                pubObjFlowTempList.add(pubObjFlowTemp);
            });
//            count++;
        }
        LambdaQueryWrapper<PubObjFlowTempEntity> pubObjFlowTempWrapper = new LambdaQueryWrapper<>();
        pubObjFlowTempWrapper.eq(PubObjFlowTempEntity::getDjlxid, templateBillVo.getBillTypeId())
                .eq(PubObjFlowTempEntity::getXh, templateBillVo.getBusinessType());
        pubObjFlowTempService.remove(pubObjFlowTempWrapper);
        pubObjFlowTempService.saveBatch(pubObjFlowTempList);
        return Result.success("保存成功!", getNodes(templateBillVo.getBillTypeId(),templateBillVo.getBusinessType()));
    }

    /**
     * 删除临时保存的节点列表
     * @param templateBillVo 模板单信息
     * @return 正式流程的节点
     */
    @PostMapping("/deleteNodes")
    public Result deleteNodes(@RequestBody CheckFlowTemplateBillVO templateBillVo) {
        LambdaQueryWrapper<PubObjFlowTempEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PubObjFlowTempEntity::getGsdm, LoginInfo.getCurrCorpCode());
        wrapper.eq(PubObjFlowTempEntity::getDjlxid, templateBillVo.getBillTypeId());
        pubObjFlowTempService.remove(wrapper);
        return Result.success("删除成功!", getNodes(templateBillVo.getBillTypeId(), templateBillVo.getBusinessType()));
    }

//    /**
//     * 获取审核流程在使用某一单据生成的流程，并校验其合法性
//     * @return 审核节点列表及其审核人
//     */
//    @PostMapping("/cfl")
//    public Result checkFlowLegally(@RequestBody CheckFlowDto checkFlowDto) {
//        Integer billTypeId = checkFlowDto.getBillTypeId();
//        String billNo = checkFlowDto.getBillNo();
//        BillHeadVO billHeadVo = new BillHeadVO();
//        switch (BillnoType.findByCode(billTypeId)) {
//            case ZCPZ: // 资产配置
//                LambdaQueryWrapper<ZcPzml> zcpzWrapper = new LambdaQueryWrapper<>();
//                zcpzWrapper.eq(ZcPzml::getZcpzbh, billNo);
//                ZcPzml zcpzml = zcPzmlMapper.selectOne(zcpzWrapper);
//                billHeadVo.setDjh(zcpzml.getZcpzbh());
//                billHeadVo.setBillType(BillnoType.ZCPZ);
//                billHeadVo.setBillNo(zcpzml.getZcpzbh());
//                billHeadVo.setBillAmount(zcpzml.getZje());
//                billHeadVo.setCreator(String.valueOf(zcpzml.getCjrdm()));
//                billHeadVo.setBillNote(zcpzml.getPzyy());
//                break;
//            case ZCSQ: // 资产申请
//                LambdaQueryWrapper<ZcSqml> zcsqWrapper = new LambdaQueryWrapper<>();
//                zcsqWrapper.eq(ZcSqml::getZcsqmlbh, billNo);
//                ZcSqml zcsqml = zcSqmlMapper.selectOne(zcsqWrapper);
//                billHeadVo.setDjh(zcsqml.getZcsqmlbh());
//                billHeadVo.setBillType(BillnoType.ZCSQ);
//                billHeadVo.setBillNo(zcsqml.getZcsqmlbh());
//                billHeadVo.setBillAmount(null); // 需要从明细表计算总金额
//                billHeadVo.setCreator(String.valueOf(zcsqml.getSqrdm()));
//                billHeadVo.setBillNote(zcsqml.getYy());
//                break;
//            case ZCDJ: // 资产登记
//                LambdaQueryWrapper<ZcDjml> zcdjWrapper = new LambdaQueryWrapper<>();
//                zcdjWrapper.eq(ZcDjml::getZcdjmlbh, billNo);
//                ZcDjml zcdjml = zcDjmlMapper.selectOne(zcdjWrapper);
//                billHeadVo.setDjh(zcdjml.getZcdjmlbh());
//                billHeadVo.setBillType(BillnoType.ZCDJ);
//                billHeadVo.setBillNo(zcdjml.getZcdjmlbh());
//                billHeadVo.setBillAmount(zcdjml.getYz());
//                billHeadVo.setCreator(String.valueOf(zcdjml.getCjrdm()));
//                billHeadVo.setBillNote(zcdjml.getBz());
//                break;
//            case ZCGL: // 资产管理
//                LambdaQueryWrapper<ZcglMl> zcglWrapper = new LambdaQueryWrapper<>();
//                zcglWrapper.eq(ZcglMl::getZcbh, billNo);
//                ZcglMl zcgl = zcglMapper.selectOne(zcglWrapper);
//                billHeadVo.setDjh(zcgl.getZcbh());
//                billHeadVo.setBillType(BillnoType.ZCGL);
//                billHeadVo.setBillNo(zcgl.getZcbh());
//                billHeadVo.setBillAmount(zcgl.getYz());
//                billHeadVo.setCreator(String.valueOf(zcgl.getCreator()));
//                billHeadVo.setBillNote(zcgl.getBz());
//                break;
//            case ZCCZ: // 资产处置
//                LambdaQueryWrapper<ZcCzml> zcczWrapper = new LambdaQueryWrapper<>();
//                zcczWrapper.eq(ZcCzml::getZcczbh, billNo);
//                ZcCzml zcczml = zcCzmlMapper.selectOne(zcczWrapper);
//                billHeadVo.setDjh(zcczml.getZcczbh());
//                billHeadVo.setBillType(BillnoType.ZCCZ);
//                billHeadVo.setBillNo(zcczml.getZcczbh());
//                billHeadVo.setBillAmount(null); // 需要从明细表计算总金额
//                billHeadVo.setCreator(String.valueOf(zcczml.getJbrdm()));
//                billHeadVo.setBillNote(zcczml.getYy());
//                break;
//            case ZCBX: // 资产保修
//                LambdaQueryWrapper<Zcyhywml> zcbxWrapper = new LambdaQueryWrapper<>();
//                zcbxWrapper.eq(Zcyhywml::getZcyhywbh, billNo);
//                Zcyhywml zcbxml = zcyhywmlMapper.selectOne(zcbxWrapper);
//                billHeadVo.setDjh(zcbxml.getZcyhywbh());
//                billHeadVo.setBillType(BillnoType.ZCBX);
//                billHeadVo.setBillNo(zcbxml.getZcyhywbh());
//                billHeadVo.setBillAmount(null); // 保修通常不涉及金额
//                billHeadVo.setCreator(String.valueOf(zcbxml.getSqrdm()));
//                billHeadVo.setBillNote(zcbxml.getYy());
//                break;
//            case ZCZY: // 资产转移
//                LambdaQueryWrapper<Zcyhywml> zczyWrapper = new LambdaQueryWrapper<>();
//                zczyWrapper.eq(Zcyhywml::getZcyhywbh, billNo);
//                Zcyhywml zczyml = zcyhywmlMapper.selectOne(zczyWrapper);
//                billHeadVo.setDjh(zczyml.getZcyhywbh());
//                billHeadVo.setBillType(BillnoType.ZCZY);
//                billHeadVo.setBillNo(zczyml.getZcyhywbh());
//                billHeadVo.setBillAmount(null);
//                billHeadVo.setCreator(String.valueOf(zczyml.getSqrdm()));
//                billHeadVo.setBillNote(zczyml.getYy());
//                break;
//            case ZCGX: // 资产更新
//                LambdaQueryWrapper<Zcyhywml> zcgxWrapper = new LambdaQueryWrapper<>();
//                zcgxWrapper.eq(Zcyhywml::getZcyhywbh, billNo);
//                Zcyhywml zcgxml = zcyhywmlMapper.selectOne(zcgxWrapper);
//                billHeadVo.setDjh(zcgxml.getZcyhywbh());
//                billHeadVo.setBillType(BillnoType.ZCGX);
//                billHeadVo.setBillNo(zcgxml.getZcyhywbh());
//                billHeadVo.setBillAmount(null);
//                billHeadVo.setCreator(String.valueOf(zcgxml.getSqrdm()));
//                billHeadVo.setBillNote(zcgxml.getYy());
//                break;
//            case ZCYY: // 资产延用
//                LambdaQueryWrapper<Zcyhywml> zcyyWrapper = new LambdaQueryWrapper<>();
//                zcyyWrapper.eq(Zcyhywml::getZcyhywbh, billNo);
//                Zcyhywml zcyyml = zcyhywmlMapper.selectOne(zcyyWrapper);
//                billHeadVo.setDjh(zcyyml.getZcyhywbh());
//                billHeadVo.setBillType(BillnoType.ZCYY);
//                billHeadVo.setBillNo(zcyyml.getZcyhywbh());
//                billHeadVo.setBillAmount(null);
//                billHeadVo.setCreator(String.valueOf(zcyyml.getSqrdm()));
//                billHeadVo.setBillNote(zcyyml.getYy());
//                break;
//            case ZCBS: // 资产报失
//                LambdaQueryWrapper<Zcyhywml> zcbsWrapper = new LambdaQueryWrapper<>();
//                zcbsWrapper.eq(Zcyhywml::getZcyhywbh, billNo);
//                Zcyhywml zcbsml = zcyhywmlMapper.selectOne(zcbsWrapper);
//                billHeadVo.setDjh(zcbsml.getZcyhywbh());
//                billHeadVo.setBillType(BillnoType.ZCBS);
//                billHeadVo.setBillNo(zcbsml.getZcyhywbh());
//                billHeadVo.setBillAmount(null);
//                billHeadVo.setCreator(String.valueOf(zcbsml.getSqrdm()));
//                billHeadVo.setBillNote(zcbsml.getYy());
//                break;
//            case LZYJ: // 离职移交
//                LambdaQueryWrapper<Zcyhywml> lzyjWrapper = new LambdaQueryWrapper<>();
//                lzyjWrapper.eq(Zcyhywml::getZcyhywbh, billNo);
//                Zcyhywml lzyjml = zcyhywmlMapper.selectOne(lzyjWrapper);
//                billHeadVo.setDjh(lzyjml.getZcyhywbh());
//                billHeadVo.setBillType(BillnoType.LZYJ);
//                billHeadVo.setBillNo(lzyjml.getZcyhywbh());
//                billHeadVo.setBillAmount(null);
//                billHeadVo.setCreator(String.valueOf(lzyjml.getSqrdm()));
//                billHeadVo.setBillNote(lzyjml.getYy());
//                break;
//            case ZCJK: // 资产交库
//                LambdaQueryWrapper<Zcyhywml> zcjkWrapper = new LambdaQueryWrapper<>();
//                zcjkWrapper.eq(Zcyhywml::getZcyhywbh, billNo);
//                Zcyhywml zcjkml = zcyhywmlMapper.selectOne(zcjkWrapper);
//                billHeadVo.setDjh(zcjkml.getZcyhywbh());
//                billHeadVo.setBillType(BillnoType.ZCJK);
//                billHeadVo.setBillNo(zcjkml.getZcyhywbh());
//                billHeadVo.setBillAmount(null);
//                billHeadVo.setCreator(String.valueOf(zcjkml.getSqrdm()));
//                billHeadVo.setBillNote(zcjkml.getYy());
//                break;
//        }
////        List<FlowTemplateDTO> flowTemplateDtoList = templateTemporaryService.queryCacheNodes(billTypeId);
//        FlowDto flowDto = new FlowDto();
//        flowDto.setDjh(billHeadVo.getDjh());
//        flowDto.setBillType(billHeadVo.getBillType());
//        try {
////            List<ObjflowVO> objflowVoList = pubObjFlowTempService
////                    .commitTemporary(flowTemplateDtoList, flowDto);
//            CheckFlowVO checkFlowVO = new CheckFlowVO();
//            checkFlowVO.setBillHead(billHeadVo);
////            checkFlowVO.setObjflowVoList(objflowVoList);
//            //无异常获取到单据的流程后表示流程合法
////            templateTemporaryService.legal(billTypeId);
//            return Result.success("校验成功!", checkFlowVO);
//        } catch (Exception exception) {
//            exception.printStackTrace();
//            return Result.error("使用单据" + billHeadVo.getBillNo()
//                    + "生成流程时，" + exception.getMessage());
//        }
//    }

}
