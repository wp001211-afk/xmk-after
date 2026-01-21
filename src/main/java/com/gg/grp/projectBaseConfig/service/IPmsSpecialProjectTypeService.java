package com.gg.grp.projectBaseConfig.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.projectBaseConfig.model.dto.PmsSpecialProjectTypeDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsSpecialProjectType;
import com.gg.grp.projectBaseConfig.model.vo.PmsSpecialProjectTypeVO;

import java.util.List;

/**
 * 专项类型配置Service接口
 * 
 * @author shan
 * @date 2025-11-12
 */
public interface IPmsSpecialProjectTypeService extends IService<PmsSpecialProjectType> {
    
    /**
     * 分页查询专项类型配置列表
     * 
     * @param dto 查询条件
     * @return 分页结果
     */
    IPage<PmsSpecialProjectTypeVO> selectPmsSpecialProjectTypePage(PmsSpecialProjectTypeDTO dto);

    /**
     * 查询专项类型配置详情
     * 
     * @param id 专项类型配置主键
     * @return 专项类型配置VO
     */
    PmsSpecialProjectTypeVO selectPmsSpecialProjectTypeById(String id);

    /**
     * 新增专项类型配置
     * 
     * @param pmsSpecialProjectType 专项类型配置
     * @return 结果
     */
    boolean insertPmsSpecialProjectType(PmsSpecialProjectType pmsSpecialProjectType);

    /**
     * 修改专项类型配置
     * 
     * @param pmsSpecialProjectType 专项类型配置
     * @return 结果
     */
    boolean updatePmsSpecialProjectType(PmsSpecialProjectType pmsSpecialProjectType);

    /**
     * 批量删除专项类型配置
     * 
     * @param ids 需要删除的专项类型配置主键集合
     * @return 结果
     */
    boolean deletePmsSpecialProjectTypeByIds(String[] ids);

    /**
     * 删除专项类型配置信息
     * 
     * @param id 专项类型配置主键
     * @return 结果
     */
    boolean deletePmsSpecialProjectTypeById(String id);

    /**
     * 批量保存专项类型配置
     * 
     * @param typeList 专项类型配置列表
     * @param specialProjectId 关联的专项主表ID
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @return 结果
     */
    boolean saveTypeList(List<PmsSpecialProjectTypeDTO> typeList, String specialProjectId, String gsdm, String kjnd);

    /**
     * 根据专项主表ID查询类型列表
     * 
     * @param specialProjectId 专项主表ID
     * @return 类型列表
     */
    List<PmsSpecialProjectTypeVO> selectBySpecialProjectId(String specialProjectId);

    /**
     * 根据专项主表ID查询类型列表
     *
     * @param specialProjectIds 专项主表ID
     * @return 类型列表
     */
    List<PmsSpecialProjectTypeVO> selectBySpecialProjectIds(List<String> specialProjectIds);

    /**
     * 根据专项主表ID删除类型配置
     * 
     * @param specialProjectId 专项主表ID
     * @return 结果
     */
    boolean deleteBySpecialProjectId(String specialProjectId);

    /**
     * 批量保存或更新专项类型配置
     * 
     * @param typeList 专项类型配置列表
     * @param specialProjectId 关联的专项主表ID
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @return 结果
     */
    boolean saveOrUpdateTypeList(List<PmsSpecialProjectTypeDTO> typeList, String specialProjectId, String gsdm, String kjnd);
}

