package com.gg.grp.project.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.project.dto.PmsXmbgsqdDTO;
import com.gg.grp.project.model.PmsXmbgsqdEntity;
import com.gg.grp.project.param.XmbgsqdBillParam;
import com.gg.grp.project.param.XmbgsqdQueryParams;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * 项目变更申请单 Service
 * @author 123
 */
public interface PmsXmbgsqdEntityService extends IService<PmsXmbgsqdEntity> {
    
    /**
     * 根据单据编号查询
     * @param djbh 单据编号
     * @return 项目变更申请单DTO
     */
    PmsXmbgsqdDTO selectByDjbh(String djbh);
    
    /**
     * 根据单据编号删除
     * @param djbh 单据编号
     */
    void deleteByDjbh(String djbh);
    
    /**
     * 分页查询项目变更申请单列表
     * @param queryParams 查询参数
     * @return 分页结果
     */
    PageInfo<PmsXmbgsqdDTO> queryList(XmbgsqdQueryParams queryParams);
    
    /**
     * 根据项目编号查询变更申请单集合
     * @param xmbh 项目编号
     * @return 变更申请单DTO列表
     */
    List<PmsXmbgsqdDTO> findByXmbh(String xmbh);

    /**
     * 根据单据编号查询项目变更申请单整单信息
     * @param djbh 单据编号
     * @return 项目变更申请单整单参数
     */
    XmbgsqdBillParam findBillByDjbh(String djbh);

    /**
     * 保存项目变更申请单整单
     * @param param 整单参数
     * @return 保存后的整单参数
     */
    XmbgsqdBillParam saveBill(XmbgsqdBillParam param);

    /**
     * 修改项目变更申请单整单
     * @param param 整单参数
     * @return 修改后的整单参数
     */
    XmbgsqdBillParam updateBill(XmbgsqdBillParam param);
}

