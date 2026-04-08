package com.gg.grp.project.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.model.PmsXmxxEntity;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.github.pagehelper.PageInfo;

/**
* @author 123
* @description 针对表【PMS_XMXX(项目申报——项目信息主表)】的数据库操作Service
* @createDate 2025-11-12 11:32:14
*/
public interface PmsXmxxEntityService extends IService<PmsXmxxEntity> {
    /**
     * 保存项目信息
     * @param pmsXmxxDTO 项目信息DTO
     * @return 保存后的项目信息DTO
     */
    PmsXmxxDTO saveOne(PmsXmxxDTO pmsXmxxDTO,Integer xmlsh, String xmbh);

    /**
     * 根据项目流水号和项目编号查询项目信息
     * @param xmbh 项目编号
     * @return 项目信息DTO
     */
    PmsXmxxDTO findByXmbh(String xmbh);

    /**
     * 更新项目信息
     * @param pmsXmxxDTO 项目信息DTO
     * @param xmbh 项目编号
     * @return 更新后的项目信息DTO
     */
    PmsXmxxDTO updateOne(PmsXmxxDTO pmsXmxxDTO, String xmbh);

    /**
     * 根据项目流水号和项目编号删除项目信息
     * @param xmbh 项目编号
     */
    void del(String xmbh);

    /**
     * 查询项目流水号
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @return 项目流水号
     */
    Integer getNewXmlsh(String gsdm, String kjnd);

    /**
     * 查询获取最新项目编号
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @return 项目流水号
     */
    String getNewXmbh(String gsdm, String kjnd);


    /**
     * 根据流程状态查询项目信息
     *
     * @return
     */
    PageInfo<PmsXmxxDTO> queryXmxxByLczt(Integer lczt, QueryCheckParam param);

    void updateLcztByXmbhList(String xmbh, Integer lczt);

    void updateByxmbh(PmsXmxxDTO pmsXmxxDTO, String xmbh);

    PageInfo<PmsXmxxDTO> queryDlzList(QueryCheckParam dto);

    PageInfo<PmsXmxxDTO> queryDsxbghList(QueryCheckParam dto);

    PageInfo<PmsXmxxDTO> queryDdwhList(QueryCheckParam dto);

    PageInfo<PmsXmxxVO> queryDsqBudgetProject(QueryCheckParam param);

    /**
     * 查询储备库的项目列表
     * @param dto
     * @return
     */
    PageInfo<PmsXmxxDTO> queryReserveList(QueryCheckParam dto);

    /**
     * 查询立项库的项目列表
     * @param dto
     * @return
     */
    PageInfo<PmsXmxxDTO> queryEstablishList(QueryCheckParam dto);

    /**
     * 查询执行库的项目列表
     * @param dto
     * @return
     */
    PageInfo<PmsXmxxDTO> queryExecutionList(QueryCheckParam dto);


    /**
     * 查询完结库的项目列表
     * @param dto
     * @return
     */
    PageInfo<PmsXmxxDTO> queryDoneList(QueryCheckParam dto);
}
