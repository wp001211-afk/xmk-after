package com.gg.grp.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.mapper.BmxxMapper;
import com.gg.grp.base.model.dto.BmxxPageQueryDTO;
import com.gg.grp.base.model.dto.DeptTreeQueryDTO;
import com.gg.grp.base.model.pojo.PubBmxx;
import com.gg.grp.base.model.vo.BmxxListVO;
import com.gg.grp.base.model.vo.DeptTreeVO;
import com.gg.grp.base.model.vo.ZyxxListVO;
import com.gg.grp.base.service.BmxxService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * 部门服务实现类
 */
@Service
public class BmxxServiceImpl extends ServiceImpl<BmxxMapper, PubBmxx> implements BmxxService {

    @Override
    public PubBmxx getByDeptCode(String deptCode) {
        LambdaQueryWrapper<PubBmxx> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PubBmxx::getGsdm, LoginInfo.getCurrCorpCode());
//        queryWrapper.eq(PubBmxx::getKjnd, LoginInfo.getCurrAccountantYear());
        queryWrapper.eq(PubBmxx::getBmdm, deptCode);
        return this.getOne(queryWrapper);
    }
    public PubBmxx getByDeptCode(String deptCode,String gsdm,String kjnd) {
        LambdaQueryWrapper<PubBmxx> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PubBmxx::getGsdm,gsdm);
//        queryWrapper.eq(PubBmxx::getKjnd,kjnd);
        queryWrapper.eq(PubBmxx::getBmdm, deptCode);
        return this.getOne(queryWrapper);
    }

    @Override
    public String getDeptNameByCode(String deptCode,String gsdm,String kjnd) {
        PubBmxx pubBmxx = getByDeptCode(deptCode, gsdm, kjnd);
        return pubBmxx != null ? pubBmxx.getBmmc() : null;
    }

    @Override
    public PubBmxx qryDeptByCode(String deptCode) {
        PubBmxx pubBmxx = getByDeptCode(deptCode);
        if (pubBmxx == null) {
            return null;
        }

        // 转换为DeptModel
        PubBmxx pubBmxxModel = new PubBmxx();
        pubBmxxModel.setGsdm(pubBmxx.getGsdm());
        pubBmxxModel.setKjnd(pubBmxx.getKjnd());
        pubBmxxModel.setBmdm(pubBmxx.getBmdm());
        pubBmxxModel.setBmmc(pubBmxx.getBmmc());
        pubBmxxModel.setFzrdm(pubBmxx.getFzrdm());

        return pubBmxxModel;
    }

    @Override
    public IPage<ZyxxListVO> queryAllDept(BmxxPageQueryDTO queryDTO) {
        // 创建分页对象
        Page<PubBmxx> page = new Page<>(queryDTO.getCurrent(), queryDTO.getSize());

        // 构建查询条件
        LambdaQueryWrapper<PubBmxx> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PubBmxx::getKjnd, LoginInfo.getCurrAccountantYear());
        queryWrapper.eq(PubBmxx::getGsdm, LoginInfo.getCurrCorpCode());
        queryWrapper.ne(PubBmxx::getBmmc, "停用");

        // 部门代码模糊查询
        if (StringUtils.hasText(queryDTO.getDeptCode())) {
            queryWrapper.like(PubBmxx::getBmdm, queryDTO.getDeptCode());
        }

        // 部门名称模糊查询
        if (StringUtils.hasText(queryDTO.getDeptName())) {
            queryWrapper.like(PubBmxx::getBmmc, queryDTO.getDeptName());
        }

        if (StringUtils.hasText(queryDTO.getCondition())) {
            queryWrapper.and(wrapper ->
                    wrapper.like(PubBmxx::getBmdm, queryDTO.getCondition())
                            .or()
                            .like(PubBmxx::getBmmc, queryDTO.getCondition())
            );
        }

        // 按部门代码排序
        queryWrapper.orderByAsc(PubBmxx::getBmdm);

        // 执行分页查询
        IPage<PubBmxx> deptPage = page(page, queryWrapper);

        // 转换为VO对象
        Page<ZyxxListVO> resultPage = new Page<>(deptPage.getCurrent(), deptPage.getSize(), deptPage.getTotal());
        List<ZyxxListVO> voList = new ArrayList<>();
        deptPage.getRecords().forEach(pubBmxx -> {
            ZyxxListVO vo = new ZyxxListVO();
            BeanUtils.copyProperties(pubBmxx, vo);
            vo.setDeptName(pubBmxx.getBmmc());
            vo.setDeptCode(pubBmxx.getBmdm());
            vo.setFzrdm(pubBmxx.getFzrdm());
            voList.add(vo);
        });
        resultPage.setRecords(voList);
        return resultPage;
    }

    @Override
    public IPage<BmxxListVO> queryAllDeptWithResponsiblePerson(BmxxPageQueryDTO queryDTO) {
        // 创建正确的分页对象
        Page<BmxxListVO> page = new Page<>(queryDTO.getCurrent(), queryDTO.getSize());
        
        // 调用Mapper方法进行联表查询
        return baseMapper.selectDeptWithResponsiblePerson(page,
                LoginInfo.getCurrCorpCode(), 
                LoginInfo.getCurrAccountantYear(), 
                queryDTO.getCondition());
    }

    @Override
    public List<DeptTreeVO> getDeptTree(DeptTreeQueryDTO queryDTO) {
        // 构建查询条件
        LambdaQueryWrapper<PubBmxx> queryWrapper = new LambdaQueryWrapper<>();
//        queryWrapper.eq(PubBmxx::getKjnd, LoginInfo.getCurrAccountantYear());
        queryWrapper.eq(PubBmxx::getGsdm, LoginInfo.getCurrCorpCode());
        queryWrapper.ne(PubBmxx::getBmmc, "停用");
        queryWrapper.eq(PubBmxx::getSyzt , "1");

        // 如果queryDTO不为空，则添加查询条件
        if (queryDTO != null) {
            // 部门代码模糊查询
            if (StringUtils.hasText(queryDTO.getDeptCode())) {
                queryWrapper.like(PubBmxx::getBmdm, queryDTO.getDeptCode());
            }

            // 部门名称模糊查询
            if (StringUtils.hasText(queryDTO.getDeptName())) {
                queryWrapper.like(PubBmxx::getBmmc, queryDTO.getDeptName());
            }

            // 通用条件查询（部门代码或部门名称）
            if (StringUtils.hasText(queryDTO.getCondition())) {
                queryWrapper.and(wrapper ->
                    wrapper.like(PubBmxx::getBmdm, queryDTO.getCondition())
                            .or()
                            .like(PubBmxx::getBmmc, queryDTO.getCondition())
                );
            }
        }

        // 按部门代码排序
        queryWrapper.orderByAsc(PubBmxx::getBmdm);

        // 查询所有部门数据
        List<PubBmxx> allDepts = this.list(queryWrapper);

        // 创建Map用于存储所有部门节点，key为部门代码，value为DeptTreeVO
        Map<String, DeptTreeVO> deptMap = new HashMap<>();

        // 遍历所有部门，创建DeptTreeVO节点
        for (PubBmxx dept : allDepts) {
            DeptTreeVO deptTreeVO = new DeptTreeVO(dept.getBmdm(), dept.getBmmc());
            deptMap.put(dept.getBmdm(), deptTreeVO);
        }

        // 建立父子关系
        List<DeptTreeVO> rootDepts = new ArrayList<>();
        for (PubBmxx dept : allDepts) {
            String deptCode = dept.getBmdm();
            DeptTreeVO currentDept = deptMap.get(deptCode);

            // 根据部门代码长度判断级次，每4位为一个级次
            if (deptCode.length() <= 3) {
                // 一级部门，作为根节点
                rootDepts.add(currentDept);
            } else {
                // 多级部门，找到父部门
                String parentCode = getParentDeptCode(deptCode);
                DeptTreeVO parentDept = deptMap.get(parentCode);
                if (parentDept != null) {
                    if (parentDept.getChildren() == null) {
                        parentDept.setChildren(new ArrayList<>());
                    }
                    parentDept.getChildren().add(currentDept);
                }
            }
        }

        return rootDepts;
    }

    /**
     * 获取父部门代码
     * @param deptCode 当前部门代码
     * @return 父部门代码
     */
    private String getParentDeptCode(String deptCode) {
        if (deptCode == null || deptCode.length() <= 3) {
            return null;
        }
        // 每2位为一个级次，父部门代码为当前代码去掉最后2位
        return deptCode.substring(0, deptCode.length() - 3);
    }

}