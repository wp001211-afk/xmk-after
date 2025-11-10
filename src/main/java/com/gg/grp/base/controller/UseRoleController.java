package com.gg.grp.base.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.model.dto.UseRoleSaveDTO;
import com.gg.grp.base.model.pojo.UseRole;
import com.gg.grp.base.service.UseRoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 用户选中列表控制器
 * @author rmx
 */
@Tag(name = "用户选中列表管理")
@Slf4j
@RestController
@RequestMapping("/useRole")
public class UseRoleController {

    @Autowired
    private UseRoleService useRoleService;

    /**
     * 根据类型查询当前登录用户选中的字段
     * @param type 类型
     * @return 用户选中的字段
     */
    @Operation(summary = "查询用户选中的字段", description = "根据类型查询当前登录用户选中的字段")
    @GetMapping("/getSelectedColumns")
    public Result<List<UseRole>> getSelectedColumns(
            @Parameter(description = "类型", required = true)
            @RequestParam String type) {
        try {
            if (!StringUtils.hasText(type)) {
                return Result.error("类型参数不能为空");
            }

            List<UseRole> useRole = useRoleService.getSelectedColumnsByType(type);
            if (useRole == null) {
                return Result.success("未找到用户选中的字段", null);
            }

            return Result.success("查询用户选中字段成功", useRole);

        } catch (Exception e) {
            log.error("查询用户选中字段异常：{}", e.getMessage(), e);
            return Result.error("查询用户选中字段失败");
        }
    }

    /**
     * 保存用户选中的字段（如果存在则删除后新增）
     * @param saveDTO 保存信息
     * @return 保存结果
     */
    @Operation(summary = "保存用户选中的字段", description = "保存用户选中的字段，如果存在则删除后新增")
    @PostMapping("/save")
    public Result<List<UseRole>> saveSelectedColumns(
            @Parameter(description = "保存信息", required = true)
            @Valid @RequestBody UseRoleSaveDTO saveDTO) {
        try {
            UseRole useRole = new UseRole();
            BeanUtils.copyProperties(saveDTO, useRole);

            boolean result = useRoleService.saveSelectedColumns(useRole);
            if (result) {
                return Result.success("保存用户选中字段成功", getSelectedColumns(saveDTO.getType()).getData());
            } else {
                return Result.error("保存用户选中字段失败");
            }

        } catch (Exception e) {
            log.error("保存用户选中字段异常：{}", e.getMessage(), e);
            return Result.error("保存用户选中字段失败");
        }
    }
} 