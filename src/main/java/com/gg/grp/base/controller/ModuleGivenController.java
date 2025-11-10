package com.gg.grp.base.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.model.dto.ModuleGivenDTO;
import com.gg.grp.base.model.dto.RoleDto;
import com.gg.grp.base.service.RoleUserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * 模块授权控制器
 * @author rmx
 */
@Tag(name = "模块授权管理")
@RestController
@RequestMapping("modelGiven")
public class ModuleGivenController {
    
    @Autowired
    private RoleUserService roleUserService;

    /**
     * 查询人员和部门信息
     * @return
     */
    @GetMapping("getAllPersonAndDeptList")
    public Result getAllPersonAndDeptList(ModuleGivenDTO moduleGivenDTO){
        return roleUserService.getAllPersonAndDeptList(moduleGivenDTO);
    }

    /**
     * 查询指标信息
     * @return
     */
    @GetMapping("getIndexList")
    public Result getIndexList(ModuleGivenDTO moduleGivenDTO){
        return roleUserService.getAllIndexList(moduleGivenDTO);
    }


    /**
     * 1-1.通过角色查看角色权限
     * @return
     */
    @GetMapping("/queryRolePermissions")
    public Result queryRolePermissions(RoleDto params){
        return roleUserService.queryRolePermissions(params);
    }

    /**
     * 1-2.保存、修改保存角色权限
     * @return
     */
    @PostMapping("saveRolePermissions")
    public Result saveRolePermissions(RoleDto roleDto){
        return roleUserService.saveRolePermissions(roleDto);
    }

    /**
     * 2-1.查询角色授权人员
     * @return
     */
    @GetMapping("queryRoleUserList")
    public Result queryRoleUserList(ModuleGivenDTO moduleGivenDTO){
        return roleUserService.queryRoleUserList(moduleGivenDTO);
    }

    /**
     * 2-2.保存、修改保存角色授权人员
     * @return
     */
    @PostMapping("/saveRoleUser")
    public Result saveRoleUser(RoleDto roleDto){
        return roleUserService.saveRoleUser(roleDto);
    }

    /**
     * 2-3.删除角色授权人员
     * @return
     */
    @PostMapping("/deleteRoleUser")
    public Result deleteRoleUser(RoleDto roleDto){
        return roleUserService.deleteRoleUser(roleDto);
    }

    /**
     * 3-1.查询角色授权指标
     * @return
     */
    @GetMapping( "/queryRoleIndexList")
    public Result queryRoleIndexList(ModuleGivenDTO moduleGivenDTO){
        return roleUserService.queryRoleIndexList(moduleGivenDTO);
    }

    /**
     * 3-2.保存、修改保存角色授权指标
     * @return
     */
    @PostMapping("/saveRoleIndex")
    public Result saveRoleIndex(RoleDto roleDto){
        return roleUserService.saveRoleIndex(roleDto);
    }

    /**
     * 3-3.删除角色授权指标
     * @return
     */
    @PostMapping("/deleteRoleIndex")
    public Result deleteRoleIndex(RoleDto roleDto){
        return roleUserService.deleteRoleIndex(roleDto);
    }

    /**
     * 3-4.查询角色授权(基础业务和系统配置)
     * @return
     */
    @GetMapping("/queryUserAuthorizeList")
    public Result queryUserAuthorizeList(){
        List<String> authorizeStrings = roleUserService.queryUserAuthorizeList();
//        UserAuthorizeVO userAuthorizeVO = new UserAuthorizeVO();
        List<String> userAuthorizeVO = new ArrayList<>();
        authorizeStrings.forEach(authorizeString -> {
            if (StringUtils.isBlank(authorizeString)){
                return;
            }
            if (authorizeString.contains("8001")){
                userAuthorizeVO.add("1");
//                userAuthorizeVO.setYhyw(true);
            } else if (authorizeString.contains("8002")){
                userAuthorizeVO.add("2");
//                userAuthorizeVO.setBmyw(true);
            }else if (authorizeString.contains("8003")){
                userAuthorizeVO.add("3");
//                userAuthorizeVO.setXtpz(true);
            }
        });
        userAuthorizeVO.sort(String::compareTo);
        return Result.success(userAuthorizeVO);
    }
}