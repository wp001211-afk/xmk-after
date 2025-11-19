package com.gg.grp.project.service;

import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.model.PmsFundsSourceEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【PMS_FUNDS_SOURCE(项目申报——项目资金来源)】的数据库操作Service
* @createDate 2025-11-12 11:32:14
*/
public interface PmsFundsSourceEntityService extends IService<PmsFundsSourceEntity> {


    /**
     * 批量保存资金来源信息
     * @param pmsFundsSourceDTOS 资金来源DTO列表
     * @param xmlsh 项目流水号
     * @param xmbh 项目编号
     * @return 保存后的资金来源DTO列表
     */
    List<PmsFundsSourceDTO> saveList(List<PmsFundsSourceDTO> pmsFundsSourceDTOS, Integer xmlsh, String xmbh);

    /**
     * 根据项目流水号和项目编号查询资金来源信息
     * @param xmbh 项目编号
     * @return 资金来源DTO列表
     */
    List<PmsFundsSourceDTO> findByBid(String xmbh);

    /**
     * 批量更新资金来源信息
     * @param pmsFundsSourceDTOS 资金来源DTO列表
     * @param xmlsh 项目流水号
     * @param xmbh 项目编号
     * @return 更新后的资金来源DTO列表
     */
    List<PmsFundsSourceDTO> updateList(List<PmsFundsSourceDTO> pmsFundsSourceDTOS, Integer xmlsh, String xmbh);

    /**
     * 根据项目流水号和项目编号删除资金来源信息
     * @param xmlsh 项目流水号
     * @param xmbh 项目编号
     */
    void del(Integer xmlsh, String xmbh);

    /**
     * 根据项目编号删除资金来源信息
     * @param xmbh 项目编号
     */
    void del(String xmbh);

}
