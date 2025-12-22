package com.gg.grp.project.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.mapper.AttachmentRelMapper;
import com.gg.grp.base.model.pojo.GpmAttachmentRel;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.dto.PmsXmbgsqdDTO;
import com.gg.grp.project.dto.PmsXmbgxzDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.mapStruct.XmbgsqdDVMapStruct;
import com.gg.grp.project.mapStruct.XmbgsqdEDMapStruct;
import com.gg.grp.project.mapStruct.XmbgxzDVMapStruct;
import com.gg.grp.project.mapper.XmbgsqdEntityMapper;
import com.gg.grp.project.model.PmsXmbgsqdEntity;
import com.gg.grp.project.param.XmbgsqdBillParam;
import com.gg.grp.project.param.XmbgsqdQueryParams;
import com.gg.grp.project.service.PmsGroupMemberEntityService;
import com.gg.grp.project.service.PmsXmbgsqdEntityService;
import com.gg.grp.project.service.PmsXmbgxzEntityService;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.project.vo.PmsXmbgsqdVO;
import com.gg.grp.project.vo.PmsXmbgxzVO;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 项目变更申请单 Service实现
 * @author 123
 */
@Service("xmbgsqdEntityServiceImpl")
public class PmsXmbgsqdEntityServiceImpl extends ServiceImpl<XmbgsqdEntityMapper, PmsXmbgsqdEntity>
        implements PmsXmbgsqdEntityService, ProjectUpdateAudit, ProjectLifeService, CheckBillMet {

    @Autowired
    private XmbgsqdEDMapStruct xmbgsqdEDMapStruct;
    @Autowired
    private XmbgsqdDVMapStruct xmbgsqdDVMapStruct;
    @Autowired
    private PmsXmbgxzEntityService xmbgxzEntityService;
    @Autowired
    private XmbgxzDVMapStruct xmbgxzDVMapStruct;
    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;
    @Autowired
    private PmsGroupMemberEntityService pmsGroupMemberEntityService;
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    private AttachmentRelMapper attachmentRelMapper;
    @Autowired
    private CommonAuditMapper commonAuditMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PmsXmbgsqdDTO insert(PmsXmbgsqdDTO xmbgsqdDTO) {
        // 校验变更选项不能为空
        validateChangeOptions(xmbgsqdDTO);

        String djbh = selectMaxDjbh();
        xmbgsqdDTO.setDjbh(djbh);
        xmbgsqdDTO.setGsdm(LoginInfo.getCurrCorpCode());
        xmbgsqdDTO.setKjnd(LoginInfo.getCurrAccountantYear());
        xmbgsqdDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
        xmbgsqdDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
        xmbgsqdDTO.setCreateTime(LocalDateTime.now());
        xmbgsqdDTO.setSqrdm(LoginInfo.getCurrEmployeeCode());
        xmbgsqdDTO.setSqrmc(LoginInfo.getCurrEmployeeName());
        xmbgsqdDTO.setSqrq(LocalDateTime.now());
        xmbgsqdDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
        xmbgsqdDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
        xmbgsqdDTO.setShzt(1);
        xmbgsqdDTO.setDel(false);
        
        PmsXmbgsqdEntity entity = xmbgsqdEDMapStruct.toEntity(xmbgsqdDTO);
        boolean save = save(entity);
        if (save) {
            return selectByDjbh(djbh);
        } else {
            throw new GlobalException("保存失败");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PmsXmbgsqdDTO update(PmsXmbgsqdDTO xmbgsqdDTO) {
        // 校验变更选项不能为空
        validateChangeOptions(xmbgsqdDTO);

        xmbgsqdDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        xmbgsqdDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        xmbgsqdDTO.setUpdateTime(LocalDateTime.now());
        
        PmsXmbgsqdEntity entity = xmbgsqdEDMapStruct.toEntity(xmbgsqdDTO);
        updateById(entity);
        return selectByDjbh(xmbgsqdDTO.getDjbh());
    }

    @Override
    public PmsXmbgsqdDTO selectByDjbh(String djbh) {
        PmsXmbgsqdEntity entity = getOne(new LambdaQueryWrapper<PmsXmbgsqdEntity>()
                .eq(PmsXmbgsqdEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsXmbgsqdEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PmsXmbgsqdEntity::getDel, false)
                .eq(PmsXmbgsqdEntity::getDjbh, djbh));
        return xmbgsqdEDMapStruct.toDTO(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteByDjbh(String djbh) {
        LambdaUpdateWrapper<PmsXmbgsqdEntity> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(PmsXmbgsqdEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsXmbgsqdEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PmsXmbgsqdEntity::getDel, false)
                .eq(PmsXmbgsqdEntity::getDjbh, djbh)
                .set(PmsXmbgsqdEntity::getDel, true)
                .set(PmsXmbgsqdEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PmsXmbgsqdEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(PmsXmbgsqdEntity::getDelTime, LocalDateTime.now());
        update(wrapper);
    }

    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();

        if (busiDate == null) {
            throw new IllegalStateException("业务日期不能为空");
        }
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0, 8);
        StringBuilder bef = new StringBuilder("BGD");
        LambdaQueryWrapper<PmsXmbgsqdEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(PmsXmbgsqdEntity::getGsdm, gsdm)
                .eq(PmsXmbgsqdEntity::getKjnd, kjnd)
                .likeRight(PmsXmbgsqdEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(PmsXmbgsqdEntity::getDjbh);

        List<PmsXmbgsqdEntity> list = list(ew);
        if (!list.isEmpty()) {
            PmsXmbgsqdEntity entity = list.get(0);
            maxBillCode = Integer.parseInt(entity.getDjbh().substring(entity.getDjbh().length() - 3));
        }
        int newBillCode = maxBillCode + 1;
        String billCode = String.format("%03d", newBillCode);
        return bef.append(billCode).toString();
    }

    @Override
    public PageInfo<PmsXmbgsqdDTO> queryList(XmbgsqdQueryParams queryParams) {
        // 执行分页查询
        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<PmsXmbgsqdDTO> dtoList = baseMapper.queryList(
                LoginInfo.getCurrCorpCode(),
                LoginInfo.getCurrAccountantYear(),
                queryParams
        );
        PageInfo<PmsXmbgsqdDTO> pageInfo = new PageInfo<>(dtoList);

        return pageInfo;
    }

    @Override
    public List<PmsXmbgsqdDTO> findByXmbh(String xmbh) {
        return baseMapper.findByXmbh(
                LoginInfo.getCurrCorpCode(),
                LoginInfo.getCurrAccountantYear(),
                xmbh
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        PmsXmbgsqdDTO entity = Optional.ofNullable(selectByDjbh(param.getBillNo()))
                .orElseThrow(() -> new GlobalException("项目变更申请单不存在！"));
        entity.setShzt(shzt);
        entity.setCurrentShjd(currSHJD);
        entity.setNextShjd(nextSHJD);
        entity.setFlowCode(flowCode);
        entity.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        entity.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        entity.setUpdateTime(LocalDateTime.now());
        
        if (StringUtils.isNotBlank(param.getCzmc())) {
            switch (param.getCzmc()) {
                case "提交":
                    entity.setSsrid(LoginInfo.getCurrEmployeeCode());
                    entity.setSsrmc(LoginInfo.getCurrEmployeeName());
                    entity.setSsrq(LocalDateTime.now());
                    break;
                case "审核":
                    if (shzt == 4) {
                        // 终审后更新项目信息
                        updateProjectInfo(entity);
                    }
                    entity.setShrid(LoginInfo.getCurrEmployeeCode());
                    entity.setShrmc(LoginInfo.getCurrEmployeeName());
                    entity.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        PmsXmbgsqdEntity xmbgsqdEntity = xmbgsqdEDMapStruct.toEntity(entity);
        updateById(xmbgsqdEntity);
    }

    /**
     * 终审后更新项目信息
     */
    @Transactional(rollbackFor = Exception.class)
    public void updateProjectInfo(PmsXmbgsqdDTO xmbgsqdDTO) {
        // 获取项目信息
        PmsXmxxDTO pmsXmxxDTO = pmsXmxxEntityService.findByXmbh(xmbgsqdDTO.getXmbh());
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String xmbh = pmsXmxxDTO.getXmbh();

        // 更新负责人
        if (Boolean.TRUE.equals(xmbgsqdDTO.getBgxxFzr())) {
            pmsXmxxDTO.setXmfzrdm(xmbgsqdDTO.getXXmfzrdm());
            pmsXmxxDTO.setXmfzrmc(xmbgsqdDTO.getXXmfzrmc());
        }

        // 更新资金预算
        if (Boolean.TRUE.equals(xmbgsqdDTO.getBgxxZjys())) {
            pmsXmxxDTO.setZjjhys(xmbgsqdDTO.getXXmys());
        }

        // 如果变更申报书，处理申报书附件
        if (Boolean.TRUE.equals(xmbgsqdDTO.getBgxxSbs())
                && Boolean.TRUE.equals(pmsXmxxDTO.getSfscsbs())) {
            replaceAttachmentFromBgdToPms(
                    xmbgsqdDTO.getDjbh(), xmbh, gsdm, kjnd, "现申报书", "申报书");
        }

        // 如果变更建设方案，处理建设方案附件
        if (Boolean.TRUE.equals(xmbgsqdDTO.getBgxxJsfa())
                && Boolean.TRUE.equals(pmsXmxxDTO.getSfscjsfa())) {
            replaceAttachmentFromBgdToPms(
                    xmbgsqdDTO.getDjbh(), xmbh, gsdm, kjnd, "现建设方案", "建设方案");
        }
        
        // 更新建设小组成员
        if (Boolean.TRUE.equals(xmbgsqdDTO.getBgxxJsxzcy())) {
            // 删除原有小组成员
            pmsGroupMemberEntityService.del(pmsXmxxDTO.getXmbh());
            
            // 获取变更后的小组成员
            List<PmsXmbgxzDTO> xmbgxzDTOList = xmbgxzEntityService.findByDjbh(xmbgsqdDTO.getDjbh());
            
            // 转换为项目建设小组成员并保存
            List<PmsGroupMemberDTO> groupMemberDTOList = xmbgxzDTOList.stream().map(xmbgxz -> {
                PmsGroupMemberDTO groupMember = new PmsGroupMemberDTO();
                groupMember.setGsdm(xmbgxz.getGsdm());
                groupMember.setKjnd(xmbgxz.getKjnd());
                groupMember.setXmbh(xmbgxz.getXmbh());
                groupMember.setXmlsh(pmsXmxxDTO.getXmlsh());
                groupMember.setXh(xmbgxz.getXh().intValue());
                groupMember.setBmdm(xmbgxz.getBmdm());
                groupMember.setBmmc(xmbgxz.getBmmc());
                groupMember.setGroupMemberId(xmbgxz.getGroupMemberId());
                groupMember.setGroupMemberName(xmbgxz.getGroupMemberName());
                groupMember.setFg(xmbgxz.getFg());
                groupMember.setRemark(xmbgxz.getRemark());
                return groupMember;
            }).collect(Collectors.toList());
            
            pmsGroupMemberEntityService.saveList(groupMemberDTOList, 
                    pmsXmxxDTO.getXmlsh(), pmsXmxxDTO.getXmbh());
        }
        
        // 保存项目信息
        pmsXmxxEntityService.updateByxmbh(pmsXmxxDTO, pmsXmxxDTO.getXmbh());
    }

    /**
     * 校验变更选项：负责人、资金预算、申报书、建设方案、建设小组成员不能全部为 0/false/null
     */
    private void validateChangeOptions(PmsXmbgsqdDTO xmbgsqdDTO) {
        if (StringUtils.isBlank(xmbgsqdDTO.getBgsy())) {
            throw new GlobalException("请填写变更事由");
        }
        boolean allFalse =
                (xmbgsqdDTO.getBgxxFzr() == null || !xmbgsqdDTO.getBgxxFzr()) &&
                (xmbgsqdDTO.getBgxxZjys() == null || !xmbgsqdDTO.getBgxxZjys()) &&
                (xmbgsqdDTO.getBgxxSbs() == null || !xmbgsqdDTO.getBgxxSbs()) &&
                (xmbgsqdDTO.getBgxxJsfa() == null || !xmbgsqdDTO.getBgxxJsfa()) &&
                (xmbgsqdDTO.getBgxxJsxzcy() == null || !xmbgsqdDTO.getBgxxJsxzcy());
        if (allFalse) {
            throw new GlobalException("变更信息不能为空");
        }
    }

    @Override
    public Object getByIdOrBh(Long id, String djbh) {
        if (id != null) {
            return getById(id);
        }
        if (djbh != null) {
            return selectByDjbh(djbh);
        }
        return null;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return commonAuditMapper.validAuditNodeCommon("JSXMK.PMS_XMBGSQD",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        PmsXmbgsqdDTO xmbgsqdDTO = selectByDjbh(moduleNO);
        PmsXmbgsqdVO xmbgsqdVO = xmbgsqdDVMapStruct.toVO(xmbgsqdDTO);
        xmbgsqdVO.setState(String.valueOf(xmbgsqdDTO.getShzt()));

        List<PmsXmbgxzDTO> xmbgxzDTOList = xmbgxzEntityService.findByDjbh(moduleNO);
        List<PmsXmbgxzVO> pmsXmbgxzVOList = xmbgxzDVMapStruct.toVO(xmbgxzDTOList);

        XmbgsqdBillParam param = new XmbgsqdBillParam();
        param.setXmbgsqdVO(xmbgsqdVO);
        param.setXmbgxzList(pmsXmbgxzVOList);
        return param;
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        return baseMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    JSONArray jsonArray = new JSONArray();
                    CheckBillVO checkBillVO = new CheckBillVO();
                    BeanUtils.copyProperties(item, checkBillVO);
                    if (item.getXXmfzrmc() != null) {
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "原项目负责人");
                        json1.put("value", item.getYXmfzrmc());
                        jsonArray.add(json1);
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "现项目负责人");
                        json3.put("value", item.getXXmfzrmc());
                        jsonArray.add(json3);
                    }
                    if (item.getXXmys() != null) {
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "原项目预算");
                        json2.put("value", item.getYXmys());
                        jsonArray.add(json2);
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "现项目预算");
                        json4.put("value", item.getXXmys());
                        jsonArray.add(json4);
                    }
                    JSONObject json5 = new JSONObject();
                    json5.put("label", "变更事由");
                    json5.put("value", item.getBgsy());
                    jsonArray.add(json5);
                    checkBillVO.setZhaiYaoList(jsonArray);
                    checkBillVO.setBillType(BillnoType.BGD.getComment());
                    checkBillVO.setBillTypeId(BillnoType.BGD.getBillType());
                    return checkBillVO;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return 0L;
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param) {
        return queryCheckedBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
        return baseMapper.queryCheckedBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
            JSONArray jsonArray = new JSONArray();
            CheckBillVO checkBillVO = new CheckBillVO();
            BeanUtils.copyProperties(item, checkBillVO);
            if (item.getXXmfzrmc() != null) {
                JSONObject json1 = new JSONObject();
                json1.put("label", "原项目负责人");
                json1.put("value", item.getYXmfzrmc());
                jsonArray.add(json1);
                JSONObject json3 = new JSONObject();
                json3.put("label", "现项目负责人");
                json3.put("value", item.getXXmfzrmc());
                jsonArray.add(json3);
            }
            if (item.getXXmys() != null) {
                JSONObject json2 = new JSONObject();
                json2.put("label", "原项目预算");
                json2.put("value", item.getYXmys());
                jsonArray.add(json2);
                JSONObject json4 = new JSONObject();
                json4.put("label", "现项目预算");
                json4.put("value", item.getXXmys());
                jsonArray.add(json4);
            }
            JSONObject json5 = new JSONObject();
            json5.put("label", "变更事由");
            json5.put("value", item.getBgsy());
            jsonArray.add(json5);
            checkBillVO.setZhaiYaoList(jsonArray);
            checkBillVO.setBillType(BillnoType.BGD.getComment());
            checkBillVO.setBillTypeId(BillnoType.BGD.getBillType());
            return checkBillVO;
        }).collect(Collectors.toList());
    }

    /**
     * 将BGD中的附件替换PMS中的附件
     *
     * @param bgdDjbh         BGD单据编号
     * @param xmbh            项目编号（PMS单据编号）
     * @param gsdm            公司代码
     * @param kjnd            会计年度
     * @param bgdLevelTwoType BGD中的二级附件类型（如"现申报书"、"现建设方案"）
     * @param pmsLevelTwoType PMS中的二级附件类型（如"申报书"、"建设方案"）
     */
    private void replaceAttachmentFromBgdToPms(String bgdDjbh, String xmbh, String gsdm, String kjnd,
                                               String bgdLevelTwoType, String pmsLevelTwoType) {
        // 查询BGD中的附件
        List<AttachmentVO> bgdAttachmentList = attachmentService.queryAttachmentsByBill(
                BillnoType.BGD.getModCode(), bgdDjbh, "项目变更", bgdLevelTwoType);

        // 删除PMS中原来的附件关联
        LambdaUpdateWrapper<GpmAttachmentRel> deleteWrapper = new LambdaUpdateWrapper<>();
        deleteWrapper.eq(GpmAttachmentRel::getGsdm, gsdm)
                .eq(GpmAttachmentRel::getKjnd, kjnd)
                .eq(GpmAttachmentRel::getDjlx, BillnoType.PMS.getModCode())
                .eq(GpmAttachmentRel::getDjh, xmbh)
                .eq(GpmAttachmentRel::getLevelTwoType, pmsLevelTwoType)
                .set(GpmAttachmentRel::isDel, true);
        attachmentRelMapper.update(null, deleteWrapper);

        // 将BGD中的附件关联到PMS，类型改为PMS的类型
        if (bgdAttachmentList != null && !bgdAttachmentList.isEmpty()) {
            for (AttachmentVO attachment : bgdAttachmentList) {
                if (attachment != null && attachment.getFjid() != null) {
                    GpmAttachmentRel rel = new GpmAttachmentRel();
                    rel.setRelid(java.util.UUID.randomUUID().toString().replace("-", ""));
                    rel.setFjid(attachment.getFjid());
                    rel.setGsdm(gsdm);
                    rel.setKjnd(kjnd);
                    rel.setDjlx(BillnoType.PMS.getModCode());
                    rel.setDjh(xmbh);
                    rel.setLevelOneType("项目申报");
                    rel.setLevelTwoType(pmsLevelTwoType);
                    rel.setDel(false);
                    attachmentRelMapper.insert(rel);
                }
            }
        }
    }
}

