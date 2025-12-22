package com.gg.grp.project.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.project.dto.PmsXmylxDTO;
import com.gg.grp.project.model.PmsXmylxEntity;
import com.gg.grp.project.param.ProjectPreQueryParams;
import com.gg.grp.project.vo.ProjectStatisticsVO;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * 项目预立项Service接口
 * @author: shan
 * @description 针对表【PMS_XMYLX(项目预立项表)】的数据库操作Service
 * @createDate 2025-11-14
 */
public interface PmsXmylxEntityService extends IService<PmsXmylxEntity>, ProjectUpdateAudit {

    /**
     * 保存项目预立项信息
     * @param dto 项目预立项DTO
     * @param xmlsh 项目流水号
     * @param xmbh 项目编号
     * @return 保存后的项目预立项DTO
     */
    PmsXmylxDTO saveOne(PmsXmylxDTO dto, Integer xmlsh, String xmbh);

    /**
     * 根据项目编号查询项目预立项信息
     * @param xmbh 项目编号
     * @return 项目预立项DTO
     */
    PmsXmylxDTO findByXmbh(String xmbh);

    /**
     * 根据项目流水号和项目编号查询项目预立项信息
     * @param xmlsh 项目流水号
     * @param xmbh 项目编号
     * @return 项目预立项DTO
     */
    PmsXmylxDTO findByXmlshAndXmbh(Integer xmlsh, String xmbh);

    /**
     * 更新项目预立项信息
     * @param dto 项目预立项DTO
     * @param xmlsh 项目流水号
     * @param xmbh 项目编号
     * @return 更新后的项目预立项DTO
     */
    PmsXmylxDTO updateOne(PmsXmylxDTO dto, Integer xmlsh, String xmbh);

    /**
     * 更新预立项项目状态
     * @param xmbh 项目编号
     * @param status 项目状态
     */
    void updateSbzt(String xmbh, String status);

    /**
     * 删除项目预立项信息（逻辑删除）
     * @param xmbh 项目编号
     */
    void del(String xmbh);

    /**
     * 获取新的项目编号
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @return 新的项目编号
     */
    String getNewXmbh(String gsdm, String kjnd);

    /**
     * 获取新的项目流水号
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @return 新的项目流水号
     */
    Integer getNewXmlsh(String gsdm, String kjnd);

    /**
     * 分页查询项目预立项列表
     * @param queryParams 查询参数
     * @return 分页结果
     */
    PageInfo<PmsXmylxDTO> queryPreList(ProjectPreQueryParams queryParams);

    /**
     * 查询项目统计列表
     * @return 项目统计列表
     */
    List<ProjectStatisticsVO> queryProjectStatistics();

    /**
     * 查询项目备选单列表
     * 查询条件：bxxm为否的数据，或bxxm为是且审核状态是已终审的数据
     * @param queryParams 查询参数
     * @return 分页结果
     */
    PageInfo<PmsXmylxDTO> queryBxxmList(ProjectPreQueryParams queryParams);
}
