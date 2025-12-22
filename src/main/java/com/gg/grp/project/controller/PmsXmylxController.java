package com.gg.grp.project.controller;

import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.utils.UpdateAttachmentRelUtils;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsXmylxDTO;
import com.gg.grp.project.mapStruct.PmsFundsSourceDVMapStruct;
import com.gg.grp.project.mapStruct.PmsXmylxDVMapStruct;
import com.gg.grp.project.param.ProjectPreParam;
import com.gg.grp.project.param.ProjectPreQueryParams;
import com.gg.grp.project.service.PmsFundsSourceEntityService;
import com.gg.grp.project.service.PmsXmylxEntityService;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsXmylxVO;
import com.gg.grp.project.vo.ProjectStatisticsVO;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 项目预立项Controller
 * @author: shan
 * @createTime: 2025/11/14
 * @description: 项目预立项控制器
 * @version: v1.0
 */
@RestController
@RequestMapping("/projectPre")
@Tag(name = "项目预立项管理", description = "项目预立项信息管理接口")
public class PmsXmylxController {

    @Autowired
    private PmsXmylxEntityService pmsXmylxEntityService;

    @Autowired
    private PmsFundsSourceEntityService pmsFundsSourceEntityService;

    @Autowired
    private PmsXmylxDVMapStruct pmsXmylxDVMapStruct;

    @Autowired
    private PmsFundsSourceDVMapStruct pmsFundsSourceDVMapStruct;

    /**
     * 保存项目预立项信息
     * @param param 项目预立项参数
     * @return 保存结果
     */
    @Operation(summary = "保存项目预立项信息", description = "保存项目预立项基本信息和资金来源")
    @RequestMapping(value = "/save", method = {RequestMethod.POST})
    public Result<ProjectPreParam> saveOne(@RequestBody ProjectPreParam param) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String newXmbh = pmsXmylxEntityService.getNewXmbh(gsdm, kjnd);
        Integer newXmlsh = pmsXmylxEntityService.getNewXmlsh(gsdm, kjnd);

        // 保存项目预立项基本信息
        PmsXmylxDTO dto = pmsXmylxDVMapStruct.toDTO(param.getBaseInfo());
        dto = pmsXmylxEntityService.saveOne(dto, newXmlsh, newXmbh);
        PmsXmylxVO baseInfoVO = pmsXmylxDVMapStruct.toVO(dto);

        // 保存项目资金来源
        List<PmsFundsSourceVO> fundsSourceList = param.getFundsSourceList();
        if (fundsSourceList == null || fundsSourceList.isEmpty()) {
            throw new RuntimeException("请填写资金来源");
        }
        List<PmsFundsSourceDTO> fundsSourceDTOS = pmsFundsSourceDVMapStruct.toDTO(fundsSourceList);
        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.saveList(fundsSourceDTOS, newXmlsh, newXmbh);
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);

        param.setBaseInfo(baseInfoVO);
        param.setFundsSourceList(fundsSourceVOS);
        UpdateAttachmentRelUtils.updateRel(BillnoType.PMS, newXmbh);

        return Result.success(param);
    }

    /**
     * 根据项目流水号和项目编号查询项目预立项信息
     * @param xmbh 项目编号
     * @return 项目预立项信息
     */
    @Operation(summary = "查询项目预立项信息", description = "根据项目流水号和项目编号查询项目预立项详细信息")
    @RequestMapping(value = "/findByXmbh", method = {RequestMethod.POST})
    public Result<ProjectPreParam> findByXmbh(String xmbh) {
        // 查询项目预立项基本信息
        PmsXmylxDTO dto = pmsXmylxEntityService.findByXmbh(xmbh);
        PmsXmylxVO baseInfoVO = pmsXmylxDVMapStruct.toVO(dto);

        // 查询项目资金来源
        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(xmbh);
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);

        ProjectPreParam param = new ProjectPreParam();
        param.setBaseInfo(baseInfoVO);
        param.setFundsSourceList(fundsSourceVOS);
        
        return Result.success(param);
    }

    /**
     * 更新项目预立项信息
     * @param param 项目预立项参数
     * @return 更新结果
     */
    @Operation(summary = "更新项目预立项信息", description = "更新项目预立项基本信息和资金来源")
    @RequestMapping(value = "/update", method = {RequestMethod.POST})
    public Result<ProjectPreParam> updateOne(@RequestBody ProjectPreParam param) {
        // 更新项目预立项基本信息
        PmsXmylxDTO dto = pmsXmylxDVMapStruct.toDTO(param.getBaseInfo());
        dto = pmsXmylxEntityService.updateOne(dto, param.getBaseInfo().getXmlsh(), param.getBaseInfo().getXmbh());
        PmsXmylxVO baseInfoVO = pmsXmylxDVMapStruct.toVO(dto);
        param.setBaseInfo(baseInfoVO);

        // 更新项目资金来源
        List<PmsFundsSourceDTO> fundsSourceDTOS = pmsFundsSourceDVMapStruct.toDTO(param.getFundsSourceList());
        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.updateList(fundsSourceDTOS, param.getBaseInfo().getXmlsh(), param.getBaseInfo().getXmbh());
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        param.setFundsSourceList(fundsSourceVOS);
        UpdateAttachmentRelUtils.updateRel(BillnoType.PMS, param.getBaseInfo().getXmbh());
        return Result.success(param);
    }

    /**
     * 删除项目预立项信息
     * @param xmbh 项目预立项参数
     * @return 删除结果
     */
    @Operation(summary = "删除项目预立项信息", description = "删除项目预立项基本信息和资金来源")
    @RequestMapping(value = "/delete", method = {RequestMethod.POST})
    public Result<String> deleteOne(String xmbh) {
        try {
            pmsXmylxEntityService.del(xmbh);
            pmsFundsSourceEntityService.del(xmbh);
            return Result.success("删除成功");
        } catch (Exception e) {
            throw new GlobalException("系统异常，删除失败!");
        }
    }

    /**
     * 分页查询项目预立项列表
     * @param queryParams 查询参数
     * @return 分页结果
     */
    @Operation(summary = "分页查询项目预立项列表", description = "根据查询条件分页查询项目预立项列表")
    @RequestMapping(value = "/list", method = {RequestMethod.POST})
    public Result<PageInfo<PmsXmylxVO>> queryList(@RequestBody ProjectPreQueryParams queryParams) {
        PageInfo<PmsXmylxDTO> pageInfo = pmsXmylxEntityService.queryPreList(queryParams);
        
        // 转换为VO
        PageInfo<PmsXmylxVO> result = new PageInfo<>();
        result.setTotal(pageInfo.getTotal());
        result.setPageNum(pageInfo.getPageNum());
        result.setPageSize(pageInfo.getPageSize());
        result.setPages(pageInfo.getPages());
        result.setList(pmsXmylxDVMapStruct.toVO(pageInfo.getList()));
        
        return Result.success(result);
    }

    /**
     * 查询预立项项目统计列表
     * @return 包含所有预立项项目统计信息的结果集
     */
    @Operation(summary = "查询预立项项目统计列表", description = "查询所有预立项项目的统计信息，剩余时间、进度等")
    @GetMapping(value = "/statistics")
    public Result<List<ProjectStatisticsVO>> queryProjectStatistics() {
        List<ProjectStatisticsVO> stats = pmsXmylxEntityService.queryProjectStatistics();
        return Result.success(stats);
    }

    /**
     * 查询项目备选单列表
     * 查询条件：bxxm为否的数据，或bxxm为是且审核状态是已终审的数据
     * @param queryParams 查询参数
     * @return 分页结果
     */
    @Operation(summary = "查询项目备选单列表", description = "查询bxxm为否的数据，或bxxm为是且审核状态是已终审的数据")
    @RequestMapping(value = "/queryBxxmList", method = {RequestMethod.POST})
    public Result<PageInfo<PmsXmylxVO>> queryBxxmList(@RequestBody ProjectPreQueryParams queryParams) {
        PageInfo<PmsXmylxDTO> pageInfo = pmsXmylxEntityService.queryBxxmList(queryParams);
        
        // 转换为VO
        PageInfo<PmsXmylxVO> result = new PageInfo<>();
        result.setTotal(pageInfo.getTotal());
        result.setPageNum(pageInfo.getPageNum());
        result.setPageSize(pageInfo.getPageSize());
        result.setPages(pageInfo.getPages());
        result.setList(pmsXmylxDVMapStruct.toVO(pageInfo.getList()));
        
        return Result.success(result);
    }
}


