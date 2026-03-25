package com.gg.grp.subscribe.service;

import com.gg.grp.construction.vo.ConstructionContentVO;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.subscribe.dto.SgProcurementInformationDTO;
import com.gg.grp.subscribe.model.SgProcurementInformationEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【SG_PROCUREMENT_INFORMATION(采购方案信息表 )】的数据库操作Service
* @createDate 2025-12-09 19:24:59
*/
public interface SgProcurementInformationEntityService extends IService<SgProcurementInformationEntity> {

    /**
    * 批量保存采购方案信息信息
    * @param sgProcurementInformationDTOList 采购方案信息DTO列表
    * @param djbh 单据编号
    * @param xmbh 项目编号
    * @return 保存后的采购方案信息DTO列表
    */
    List<SgProcurementInformationDTO> saveList(List<SgProcurementInformationDTO> sgProcurementInformationDTOList, String djbh, String xmbh);

    /**
    * 根据项目流水号和项目编号查询采购方案信息
    * @param djbh 项目编号
    * @return 采购方案信息DTO列表
    */
    List<SgProcurementInformationDTO> findByDjbh(String djbh);

    /**
    * 批量更新采购方案信息
    * @param sgProcurementInformationDTOList 采购方案信息DTO列表
    * @param djbh 项目流水号
    * @param xmbh 项目编号
    * @return 更新后的采购方案信息DTO列表
    */
    List<SgProcurementInformationDTO> updateList(List<SgProcurementInformationDTO> sgProcurementInformationDTOList, String djbh, String xmbh);

    /**
    * 根据项目编号删除采购方案信息
    * @param djbh 单据编号
    */
    void del(String djbh);

    SgProcurementInformationDTO findByCgfadm(String cgfadm);

    List<ConstructionContentVO> findByXmbh(String xmbh);

    List<ConstructionContentVO> findByCgfaList(List<String> cgfaList);
}
