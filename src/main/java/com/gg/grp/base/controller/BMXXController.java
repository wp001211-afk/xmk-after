package com.gg.grp.base.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.model.dto.BmxxPageQueryDTO;
import com.gg.grp.base.model.dto.BmxxSaveDTO;
import com.gg.grp.base.model.dto.DeptTreeQueryDTO;
import com.gg.grp.base.model.pojo.PubBmxx;
import com.gg.grp.base.model.vo.BmxxListVO;
import com.gg.grp.base.model.vo.DeptTreeVO;
import com.gg.grp.base.service.BmxxService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 部门信息控制器
 * @author rmx
 */
@Tag(name = "部门信息管理")
@Slf4j
@RestController
@RequestMapping("/bmxx")
public class BMXXController {

    @Autowired
    private BmxxService bmxxService;

    /**
     * 分页查询部门信息（支持模糊搜索）
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    @PostMapping("/list")
    public Result<IPage<BmxxListVO>> getDeptPage(@RequestBody(required = false) BmxxPageQueryDTO queryDTO) {
        try {
            // 如果请求体为空，创建默认参数
            if (queryDTO == null) {
                queryDTO = new BmxxPageQueryDTO();
            }

            // 创建分页对象
            Page<PubBmxx> page = new Page<>(queryDTO.getCurrent(), queryDTO.getSize());

            // 构建查询条件
            LambdaQueryWrapper<PubBmxx> queryWrapper = new LambdaQueryWrapper<>();
//            queryWrapper.eq(PubBmxx::getKjnd, LoginInfo.getCurrAccountantYear());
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

            // 按部门代码排序
            queryWrapper.orderByAsc(PubBmxx::getBmdm);

            // 执行分页查询
            IPage<PubBmxx> deptPage = bmxxService.page(page, queryWrapper);

            // 转换为VO对象
            Page<BmxxListVO> resultPage = new Page<>(deptPage.getCurrent(), deptPage.getSize(), deptPage.getTotal());
            List<BmxxListVO> voList = new ArrayList<>();
            deptPage.getRecords().forEach(dept -> {
                BmxxListVO vo = new BmxxListVO();
                BeanUtils.copyProperties(dept, vo);
                vo.setDeptName(dept.getBmmc());
                vo.setDeptCode(dept.getBmdm());
                vo.setFzrdm(dept.getFzrdm());
                voList.add(vo);
            });
            resultPage.setRecords(voList);

            return Result.success("查询部门信息成功", resultPage);

        } catch (Exception e) {
            log.error("分页查询部门信息异常：{}", e.getMessage(), e);
            return Result.error("查询部门信息失败");
        }
    }

    /**
     * 获取部门树形结构（支持查询条件）
     * @param queryDTO 查询条件
     * @return 部门树形结构列表
     */
    @Operation(summary = "获取部门树形结构", description = "获取所有有效部门的树形结构，按级次返回，支持部门代码、部门名称、condition模糊查询")
    @PostMapping("/tree")
    public Result<List<DeptTreeVO>> getDeptTree(@RequestBody(required = false) DeptTreeQueryDTO queryDTO) {
        try {
            List<DeptTreeVO> deptTree = bmxxService.getDeptTree(queryDTO);
            return Result.success("获取部门树形结构成功", deptTree);
        } catch (Exception e) {
            log.error("获取部门树形结构异常：{}", e.getMessage(), e);
            return Result.error("获取部门树形结构失败");
        }
    }

    /**
     * 新增部门
     * @param bmxxSaveDTO 部门保存信息
     * @return 操作结果
     */
    @PostMapping("/add")
    public Result<String> addDept(@Valid @RequestBody BmxxSaveDTO bmxxSaveDTO) {
        try {
            // 检查部门代码是否已存在
            LambdaQueryWrapper<PubBmxx> checkWrapper = new LambdaQueryWrapper<>();
            checkWrapper
//                    .eq(PubBmxx::getKjnd, LoginInfo.getCurrAccountantYear())
                       .eq(PubBmxx::getGsdm, LoginInfo.getCurrCorpCode())
                       .eq(PubBmxx::getBmdm, bmxxSaveDTO.getBmdm());

            if (bmxxService.count(checkWrapper) > 0) {
                return Result.error("部门代码已存在");
            }

            // 创建部门实体
            PubBmxx dept = new PubBmxx();
            BeanUtils.copyProperties(bmxxSaveDTO, dept);

            // 设置必要字段
            dept.setKjnd(LoginInfo.getCurrAccountantYear());
            dept.setGsdm(LoginInfo.getCurrCorpCode());
            dept.setJlrId(LoginInfo.getCurrEmployeeCode());
            dept.setJlRq(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            // 保存部门
            boolean success = bmxxService.save(dept);

            if (success) {
                return Result.success("新增部门成功");
            } else {
                return Result.error("新增部门失败");
            }

        } catch (Exception e) {
            log.error("新增部门异常：{}", e.getMessage(), e);
            return Result.error("新增部门失败");
        }
    }

    /**
     * 批量新增部门
     * @param bmxxSaveDTOList 部门保存信息列表
     * @return 操作结果
     */
    @PostMapping("/batchAdd")
    public Result<String> batchAddDept(@Valid @RequestBody List<BmxxSaveDTO> bmxxSaveDTOList) {
        try {
            if (bmxxSaveDTOList == null || bmxxSaveDTOList.isEmpty()) {
                return Result.error("部门数据不能为空");
            }

            List<PubBmxx> deptList = new ArrayList<>();
            String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            for (BmxxSaveDTO bmxxSaveDTO : bmxxSaveDTOList) {
                // 检查部门代码是否已存在
                LambdaQueryWrapper<PubBmxx> checkWrapper = new LambdaQueryWrapper<>();
                checkWrapper
//                        .eq(PubBmxx::getKjnd, LoginInfo.getCurrAccountantYear())
                           .eq(PubBmxx::getGsdm, LoginInfo.getCurrCorpCode())
                           .eq(PubBmxx::getBmdm, bmxxSaveDTO.getBmdm());

                if (bmxxService.count(checkWrapper) > 0) {
                    return Result.error("部门代码【" + bmxxSaveDTO.getBmdm() + "】已存在");
                }

                // 创建部门实体
                PubBmxx dept = new PubBmxx();
                BeanUtils.copyProperties(bmxxSaveDTO, dept);

                // 设置必要字段
                dept.setKjnd(LoginInfo.getCurrAccountantYear());
                dept.setGsdm(LoginInfo.getCurrCorpCode());
                dept.setJlrId(LoginInfo.getCurrEmployeeCode());
                dept.setJlRq(currentTime);

                deptList.add(dept);
            }

            // 批量保存部门
            boolean success = bmxxService.saveBatch(deptList);

            if (success) {
                return Result.success("批量新增部门成功，共新增" + deptList.size() + "个部门");
            } else {
                return Result.error("批量新增部门失败");
            }

        } catch (Exception e) {
            log.error("批量新增部门异常：{}", e.getMessage(), e);
            return Result.error("批量新增部门失败");
        }
    }

    /**
     * 删除部门
     * @return 操作结果
     */
    @GetMapping("/delete/{bmdm}")
    public Result<String> deleteDept(@PathVariable String bmdm) {
        try {
            // 构建删除条件
            LambdaQueryWrapper<PubBmxx> deleteWrapper = new LambdaQueryWrapper<>();
            deleteWrapper
//                    .eq(PubBmxx::getKjnd, LoginInfo.getCurrAccountantYear())
                        .eq(PubBmxx::getGsdm, LoginInfo.getCurrCorpCode())
                        .eq(PubBmxx::getBmdm, bmdm);

            // 检查部门是否存在
            if (bmxxService.count(deleteWrapper) == 0) {
                return Result.error("部门不存在");
            }

            // 删除部门
            boolean success = bmxxService.remove(deleteWrapper);

            if (success) {
                return Result.success("删除部门成功");
            } else {
                return Result.error("删除部门失败");
            }

        } catch (Exception e) {
            log.error("删除部门异常：{}", e.getMessage(), e);
            return Result.error("删除部门失败");
        }
    }

    /**
     * 批量删除部门
     * @param bmdmList 部门代码列表
     * @return 操作结果
     */
    @PostMapping("/batchDelete")
    public Result<String> batchDeleteDept(@RequestBody List<String> bmdmList) {
        try {
            if (bmdmList == null || bmdmList.isEmpty()) {
                return Result.error("删除的部门代码列表不能为空");
            }

            // 构建删除条件
            LambdaQueryWrapper<PubBmxx> deleteWrapper = new LambdaQueryWrapper<>();
            deleteWrapper
//                    .eq(PubBmxx::getKjnd, LoginInfo.getCurrAccountantYear())
                        .eq(PubBmxx::getGsdm, LoginInfo.getCurrCorpCode())
                        .in(PubBmxx::getBmdm, bmdmList);

            // 检查要删除的部门数量
            long count = bmxxService.count(deleteWrapper);
            if (count == 0) {
                return Result.error("没有找到要删除的部门");
            }

            // 批量删除部门
            boolean success = bmxxService.remove(deleteWrapper);

            if (success) {
                return Result.success("批量删除部门成功，共删除" + count + "个部门");
            } else {
                return Result.error("批量删除部门失败");
            }

        } catch (Exception e) {
            log.error("批量删除部门异常：{}", e.getMessage(), e);
            return Result.error("批量删除部门失败");
        }
    }

    /**
     * 修改部门
     * @param bmxxSaveDTO 部门保存信息
     * @return 操作结果
     */
    @PostMapping("/update")
    public Result<String> updateDept(@Valid @RequestBody BmxxSaveDTO bmxxSaveDTO) {
        try {
            // 检查部门是否存在
            LambdaQueryWrapper<PubBmxx> checkWrapper = new LambdaQueryWrapper<>();
            checkWrapper
//                    .eq(PubBmxx::getKjnd, LoginInfo.getCurrAccountantYear())
                       .eq(PubBmxx::getGsdm, LoginInfo.getCurrCorpCode())
                       .eq(PubBmxx::getBmdm, bmxxSaveDTO.getBmdm());

            PubBmxx existingDept = bmxxService.getOne(checkWrapper);
            if (existingDept == null) {
                return Result.error("部门不存在");
            }

            // 更新部门信息
            BeanUtils.copyProperties(bmxxSaveDTO, existingDept);
            existingDept.setXgrId(LoginInfo.getCurrEmployeeCode());
            existingDept.setXgRq(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            // 保存更新
            boolean success = bmxxService.updateById(existingDept);

            if (success) {
                return Result.success("修改部门成功");
            } else {
                return Result.error("修改部门失败");
            }

        } catch (Exception e) {
            log.error("修改部门异常：{}", e.getMessage(), e);
            return Result.error("修改部门失败");
        }
    }
}
