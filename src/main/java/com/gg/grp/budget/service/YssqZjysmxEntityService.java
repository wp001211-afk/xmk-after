package com.gg.grp.budget.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.budget.dto.YssqZjysmxDTO;
import com.gg.grp.budget.model.YssqZjysmxEntity;
import com.gg.grp.subscribe.dto.SgZjysmxDTO;
import com.gg.grp.subscribe.model.SgZjysmxEntity;

import java.util.List;

/**
* @author 123
* @description 针对表【SG_ZJYSMX(资金预算明细)】的数据库操作Service
* @createDate 2025-12-09 19:24:59
*/
public interface YssqZjysmxEntityService extends IService<YssqZjysmxEntity> {

    /**
     * 批量保存资金预算明细信息信息
     * @param yssqZjysmxDTOList 资金预算明细信息DTO列表
     * @param djbh 单据编号
     * @param xmbh 单据编号
     * @return 保存后的资金预算明细信息DTO列表
     */
    List<YssqZjysmxDTO> saveList(List<YssqZjysmxDTO> yssqZjysmxDTOList, String djbh, String xmbh);

    /**
     * 根据项目流水号和单据编号查询资金预算明细信息
     * @param djbh 单据编号
     * @return 资金预算明细信息DTO列表
     */
    List<YssqZjysmxDTO> findByDjbh(String djbh);

    /**
     * 批量更新资金预算明细信息
     * @param yssqZjysmxDTOList 资金预算明细信息DTO列表
     * @param djbh 项目流水号
     * @param xmbh 项目编号
     * @return 更新后的资金预算明细信息DTO列表
     */
    List<YssqZjysmxDTO> updateList(List<YssqZjysmxDTO> yssqZjysmxDTOList, String djbh, String xmbh);

    /**
     * 根据单据编号删除资金预算明细信息
     * @param djbh 单据编号
     */
    void del(String djbh);


    List<YssqZjysmxDTO> findByXmbh(String xmbh);
}
