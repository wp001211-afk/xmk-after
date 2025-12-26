package com.gg.grp.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.base.model.dto.BmxxPageQueryDTO;
import com.gg.grp.base.model.dto.DeptTreeQueryDTO;
import com.gg.grp.base.model.pojo.PubBmxx;
import com.gg.grp.base.model.vo.BmxxListVO;
import com.gg.grp.base.model.vo.DeptTreeVO;
import com.gg.grp.base.model.vo.ZyxxListVO;

import java.util.List;

/**
 * 部门服务接口
 */
public interface BmxxService extends IService<PubBmxx> {
    
    /**
     * 根据部门代码获取部门信息
     * @param deptCode 部门代码
     * @return 部门信息
     */
    PubBmxx getByDeptCode(String deptCode);
    
    /**
     * 根据部门代码获取部门名称
     * @param deptCode 部门代码
     * @return 部门名称
     */
    String getDeptNameByCode(String deptCode,String gsdm,String kjnd);
    
    /**
     * 根据部门代码查询部门信息
     * @param deptCode 部门代码
     * @return 部门模型
     */
    PubBmxx qryDeptByCode(String deptCode);

    IPage<ZyxxListVO> queryAllDept(BmxxPageQueryDTO queryDTO);
    
    /**
     * 查询部门信息并关联负责人姓名
     * @param queryDTO 查询参数
     * @return 部门列表VO分页结果
     */
    IPage<BmxxListVO> queryAllDeptWithResponsiblePerson(BmxxPageQueryDTO queryDTO);

    /**
     * 获取部门树形结构
     * @param queryDTO 查询条件
     * @return 部门树形结构列表
     */
    List<DeptTreeVO> getDeptTree(DeptTreeQueryDTO queryDTO);
}