package com.gg.grp.project.controller;

import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.mapper.AttachmentRelMapper;
import com.gg.grp.base.model.pojo.GpmAttachmentRel;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.base.utils.UpdateAttachmentRelUtils;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.dto.PmsXmbgsqdDTO;
import com.gg.grp.project.dto.PmsXmbgxzDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.mapStruct.PmsGroupMemberDVMapStruct;
import com.gg.grp.project.mapStruct.XmbgsqdDVMapStruct;
import com.gg.grp.project.mapStruct.XmbgxzDVMapStruct;
import com.gg.grp.project.param.XmbgsqdBillParam;
import com.gg.grp.project.param.XmbgsqdQueryParams;
import com.gg.grp.project.service.PmsGroupMemberEntityService;
import com.gg.grp.project.service.PmsXmbgsqdEntityService;
import com.gg.grp.project.service.PmsXmbgxzEntityService;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import com.gg.grp.project.vo.PmsXmbgsqdVO;
import com.gg.grp.project.vo.PmsXmbgxzVO;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * 项目变更申请单管理
 * @author: shan
 * @createTime: 2025/12/17
 * @description: 项目变更申请单Controller
 * @version: v1.0
 */
@RestController
@RequestMapping("/xmbgsqd")
@Tag(name = "项目变更申请单管理", description = "项目变更申请单管理接口")
public class PmsXmbgsqdController {

    @Autowired
    private PmsXmbgsqdEntityService xmbgsqdEntityService;
    @Autowired
    private PmsXmbgxzEntityService xmbgxzEntityService;
    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;
    @Autowired
    private XmbgsqdDVMapStruct xmbgsqdDVMapStruct;
    @Autowired
    private XmbgxzDVMapStruct xmbgxzDVMapStruct;
    @Autowired
    private PmsGroupMemberEntityService pmsGroupMemberEntityService;
    @Autowired
    private PmsGroupMemberDVMapStruct pmsGroupMemberDVMapStruct;
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    private AttachmentRelMapper attachmentRelMapper;

    /**
     * 保存项目变更申请单
     * @param param 项目变更申请单参数
     * @return 保存结果
     */
    @Operation(summary = "保存项目变更申请单")
    @RequestMapping(value = "/save", method = {RequestMethod.POST})
    public Result<XmbgsqdBillParam> saveOne(@RequestBody XmbgsqdBillParam param) {
        try {
            // 保存主表
            PmsXmbgsqdDTO xmbgsqdDTO = xmbgsqdDVMapStruct.toDTO(param.getXmbgsqdVO());
            
            // 获取项目信息设置基本字段
            PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(xmbgsqdDTO.getXmbh());
            if (xmxxDTO == null) {
                throw new RuntimeException("项目信息不存在");
            }
            xmbgsqdDTO.setXmbh(xmxxDTO.getXmbh());
            xmbgsqdDTO.setXmmc(xmxxDTO.getXmmc());
            xmbgsqdDTO.setSsnd(xmxxDTO.getSbnd());
            
            // 设置原值
            xmbgsqdDTO.setYXmfzrdm(xmxxDTO.getXmfzrdm());
            xmbgsqdDTO.setYXmfzrmc(xmxxDTO.getXmfzrmc());
            xmbgsqdDTO.setYXmys(xmxxDTO.getZjjhys());
            
            xmbgsqdDTO = xmbgsqdEntityService.insert(xmbgsqdDTO);

            // 查询变更前的项目建设小组成员列表（来自 PMS_GROUP_MEMBER）
            List<PmsGroupMemberDTO> beforeGroupMemberDTOList = pmsGroupMemberEntityService.findByBid(xmbgsqdDTO.getXmbh());
            List<PmsGroupMemberVO> beforeGroupMemberVOList = pmsGroupMemberDVMapStruct.toVO(beforeGroupMemberDTOList);
            
            // 保存变更后的小组成员（仅当bgxxJsxzcy为true时）
            if (Boolean.TRUE.equals(xmbgsqdDTO.getBgxxJsxzcy()) 
                    && param.getXmbgxzList() != null && !param.getXmbgxzList().isEmpty()) {
                List<PmsXmbgxzDTO> xmbgxzDTOList = xmbgxzDVMapStruct.toDTO(param.getXmbgxzList());
                xmbgxzDTOList = xmbgxzEntityService.saveList(xmbgxzDTOList, 
                        xmbgsqdDTO.getDjbh(), xmbgsqdDTO.getXmbh());
                param.setXmbgxzList(xmbgxzDVMapStruct.toVO(xmbgxzDTOList));
            }
            
            // 更新附件关联
            UpdateAttachmentRelUtils.updateRel(BillnoType.BGD, xmbgsqdDTO.getDjbh());
            
            // 复制附件：从PMS复制到BGD
            copyAttachmentsFromPmsToBgd(xmbgsqdDTO.getXmbh(), xmbgsqdDTO.getDjbh(), 
                    xmbgsqdDTO.getBgxxSbs(), xmbgsqdDTO.getBgxxJsfa());
            
            PmsXmbgsqdVO xmbgsqdVO = xmbgsqdDVMapStruct.toVO(xmbgsqdDTO);
            param.setXmbgsqdVO(xmbgsqdVO);
            param.setGroupMemberBeforeList(beforeGroupMemberVOList);
            
            return Result.success(param);
        } catch (Exception e) {
            throw new GlobalException("保存失败: " + e.getMessage());
        }
    }

    /**
     * 修改项目变更申请单
     * @param param 项目变更申请单参数
     * @return 修改结果
     */
    @Operation(summary = "修改项目变更申请单")
    @RequestMapping(value = "/update", method = {RequestMethod.POST})
    public Result<XmbgsqdBillParam> updateOne(@RequestBody XmbgsqdBillParam param) {
        try {
            PmsXmbgsqdDTO xmbgsqdDTO = xmbgsqdDVMapStruct.toDTO(param.getXmbgsqdVO());
            xmbgsqdDTO = xmbgsqdEntityService.update(xmbgsqdDTO);

            // 查询变更前的项目建设小组成员列表（来自 PMS_GROUP_MEMBER）
            List<PmsGroupMemberDTO> beforeGroupMemberDTOList = pmsGroupMemberEntityService.findByBid(xmbgsqdDTO.getXmbh());
            List<PmsGroupMemberVO> beforeGroupMemberVOList = pmsGroupMemberDVMapStruct.toVO(beforeGroupMemberDTOList);

            // 更新变更后的小组成员（仅当bgxxJsxzcy为true时）
            if (Boolean.TRUE.equals(xmbgsqdDTO.getBgxxJsxzcy())
                    && param.getXmbgxzList() != null) {
                List<PmsXmbgxzDTO> xmbgxzDTOList = xmbgxzDVMapStruct.toDTO(param.getXmbgxzList());
                xmbgxzDTOList = xmbgxzEntityService.updateList(xmbgxzDTOList,
                        xmbgsqdDTO.getDjbh(), xmbgsqdDTO.getXmbh());
                param.setXmbgxzList(xmbgxzDVMapStruct.toVO(xmbgxzDTOList));
            }

            // 更新附件关联
            UpdateAttachmentRelUtils.updateRel(BillnoType.BGD, xmbgsqdDTO.getDjbh());

            // 复制附件：从PMS复制到BGD
            copyAttachmentsFromPmsToBgd(xmbgsqdDTO.getXmbh(), xmbgsqdDTO.getDjbh(),
                    xmbgsqdDTO.getBgxxSbs(), xmbgsqdDTO.getBgxxJsfa());

            PmsXmbgsqdVO xmbgsqdVO = xmbgsqdDVMapStruct.toVO(xmbgsqdDTO);
            param.setXmbgsqdVO(xmbgsqdVO);
            param.setGroupMemberBeforeList(beforeGroupMemberVOList);

            return Result.success(param);
        } catch (Exception e) {
            throw new GlobalException("修改失败: " + e.getMessage());
        }
    }

    /**
     * 根据单据编号查询项目变更申请单
     * @param djbh 单据编号
     * @return 项目变更申请单信息
     */
    @Operation(summary = "根据单据编号查询项目变更申请单")
    @RequestMapping(value = "/findByDjbh", method = {RequestMethod.POST})
    public Result<XmbgsqdBillParam> findByDjbh(String djbh) {
        try {
            PmsXmbgsqdDTO xmbgsqdDTO = xmbgsqdEntityService.selectByDjbh(djbh);
            if (xmbgsqdDTO == null) {
                throw new GlobalException("项目变更申请单不存在");
            }
            PmsXmbgsqdVO xmbgsqdVO = xmbgsqdDVMapStruct.toVO(xmbgsqdDTO);

            // 获取变更后的项目建设小组成员
            List<PmsXmbgxzDTO> xmbgxzDTOList = xmbgxzEntityService.findByDjbh(djbh);
            List<PmsXmbgxzVO> pmsXmbgxzVOList = xmbgxzDVMapStruct.toVO(xmbgxzDTOList);

            // 获取变更前的项目建设小组成员（当前项目小组成员）
            List<PmsGroupMemberDTO> beforeGroupMemberDTOList = pmsGroupMemberEntityService.findByBid(xmbgsqdDTO.getXmbh());
            List<PmsGroupMemberVO> beforeGroupMemberVOList = pmsGroupMemberDVMapStruct.toVO(beforeGroupMemberDTOList);

            // 查询原申报书附件列表
            List<AttachmentVO> ysbsList = attachmentService.queryAttachmentsByBill(
                    BillnoType.BGD.getModCode(), djbh, "项目变更", "原申报书");

            // 查询现申报书附件列表
            List<AttachmentVO> xsbsList = attachmentService.queryAttachmentsByBill(
                    BillnoType.BGD.getModCode(), djbh, "项目变更", "现申报书");

            // 查询原建设方案附件列表
            List<AttachmentVO> yjsfaList = attachmentService.queryAttachmentsByBill(
                    BillnoType.BGD.getModCode(), djbh, "项目变更", "原建设方案");

            // 查询现建设方案附件列表
            List<AttachmentVO> xjsfaList = attachmentService.queryAttachmentsByBill(
                    BillnoType.BGD.getModCode(), djbh, "项目变更", "现建设方案");

            XmbgsqdBillParam param = new XmbgsqdBillParam();
            param.setXmbgsqdVO(xmbgsqdVO);
            param.setXmbgxzList(pmsXmbgxzVOList);
            param.setGroupMemberBeforeList(beforeGroupMemberVOList);
            param.setYsbsList(ysbsList);
            param.setXsbsList(xsbsList);
            param.setYjsfaList(yjsfaList);
            param.setXjsfaList(xjsfaList);

            return Result.success(param);
        } catch (Exception e) {
            throw new GlobalException("查询失败: " + e.getMessage());
        }
    }

    /**
     * 分页查询项目变更申请单列表
     * @param queryParams 查询参数
     * @return 分页结果
     */
    @Operation(summary = "分页查询项目变更申请单列表", description = "根据查询条件分页查询项目变更申请单列表")
    @RequestMapping(value = "/list", method = {RequestMethod.POST})
    public Result<PageInfo<PmsXmbgsqdVO>> queryList(@RequestBody XmbgsqdQueryParams queryParams) {
        try {
            PageInfo<PmsXmbgsqdDTO> pageInfo = xmbgsqdEntityService.queryList(queryParams);
            
            // 转换为VO
            PageInfo<PmsXmbgsqdVO> result = new PageInfo<>();
            result.setTotal(pageInfo.getTotal());
            result.setPageNum(pageInfo.getPageNum());
            result.setPageSize(pageInfo.getPageSize());
            result.setPages(pageInfo.getPages());
            result.setList(xmbgsqdDVMapStruct.toVO(pageInfo.getList()));
            
            return Result.success(result);
        } catch (Exception e) {
            throw new GlobalException("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据项目编号查询变更申请单集合
     * @param xmbh 项目编号
     * @return 变更申请单集合
     */
    @Operation(summary = "根据项目编号查询变更申请单集合", description = "根据项目编号查询该项目的所有变更申请单")
    @RequestMapping(value = "/findByXmbh", method = {RequestMethod.POST})
    public Result<List<PmsXmbgsqdVO>> findByXmbh(@RequestParam String xmbh) {
        try {
            List<PmsXmbgsqdDTO> dtoList = xmbgsqdEntityService.findByXmbh(xmbh);
            List<PmsXmbgsqdVO> voList = xmbgsqdDVMapStruct.toVO(dtoList);
            return Result.success(voList);
        } catch (Exception e) {
            throw new GlobalException("查询失败: " + e.getMessage());
        }
    }

    /**
     * 删除项目变更申请单
     * @param djbh 单据编号
     * @return 删除结果
     */
    @Operation(summary = "删除项目变更申请单")
    @RequestMapping(value = "/delete", method = {RequestMethod.POST})
    public Result<String> deleteOne(String djbh) {
        try {
            xmbgsqdEntityService.deleteByDjbh(djbh);
            xmbgxzEntityService.deleteByDjbh(djbh);
            return Result.success("删除成功");
        } catch (Exception e) {
            throw new GlobalException("系统异常，删除失败!");
        }
    }

    /**
     * 从PMS模块复制附件到BGD模块
     * @param xmbh 项目编号
     * @param djbh 单据编号（BGD的单据编号）
     * @param bgxxSbs 是否变更申报书
     * @param bgxxJsfa 是否变更建设方案
     */
    private void copyAttachmentsFromPmsToBgd(String xmbh, String djbh, Boolean bgxxSbs, Boolean bgxxJsfa) {
        if (xmbh == null || djbh == null) {
            return;
        }
        
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        
        // 如果bgxxSbs为是，复制申报书附件
        if (Boolean.TRUE.equals(bgxxSbs)) {
            List<AttachmentVO> sbsAttachments = attachmentService.queryAttachmentsByBill(
                    BillnoType.PMS.getModCode(), xmbh, "项目申报", "申报书");
            if (sbsAttachments != null && !sbsAttachments.isEmpty()) {
                for (AttachmentVO attachment : sbsAttachments) {
                    if (attachment != null && attachment.getFjid() != null) {
                        // 创建新的附件关联记录
                        GpmAttachmentRel rel = new GpmAttachmentRel();
                        rel.setRelid(UUID.randomUUID().toString().replace("-", ""));
                        rel.setFjid(attachment.getFjid());
                        rel.setGsdm(gsdm);
                        rel.setKjnd(kjnd);
                        rel.setDjlx(BillnoType.BGD.getModCode());
                        rel.setDjh(djbh);
                        rel.setLevelOneType("项目变更");
                        rel.setLevelTwoType("原申报书");
                        rel.setDel(false);
                        attachmentRelMapper.insert(rel);
                    }
                }
            }
        }
        
        // 如果bgxxJsfa为是，复制建设方案附件
        if (Boolean.TRUE.equals(bgxxJsfa)) {
            List<AttachmentVO> jsfaAttachments = attachmentService.queryAttachmentsByBill(
                    BillnoType.PMS.getModCode(), xmbh, "项目申报", "建设方案");
            if (jsfaAttachments != null && !jsfaAttachments.isEmpty()) {
                for (AttachmentVO attachment : jsfaAttachments) {
                    if (attachment != null && attachment.getFjid() != null) {
                        // 创建新的附件关联记录
                        GpmAttachmentRel rel = new GpmAttachmentRel();
                        rel.setRelid(UUID.randomUUID().toString().replace("-", ""));
                        rel.setFjid(attachment.getFjid());
                        rel.setGsdm(gsdm);
                        rel.setKjnd(kjnd);
                        rel.setDjlx(BillnoType.BGD.getModCode());
                        rel.setDjh(djbh);
                        rel.setLevelOneType("项目变更");
                        rel.setLevelTwoType("原建设方案");
                        rel.setDel(false);
                        attachmentRelMapper.insert(rel);
                    }
                }
            }
        }
    }
}

