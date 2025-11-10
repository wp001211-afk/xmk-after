package com.gg.grp.base.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.model.dto.ModuleGivenDTO;
import com.gg.grp.base.model.dto.RoleDto;
import com.gg.grp.base.model.pojo.GpmRoleUser;

import java.util.List;

public interface RoleUserService extends IService<GpmRoleUser> {
    Result deleteRoleIndex(RoleDto roleDto);

    Result saveRoleIndex(RoleDto roleDto);

    Result queryRoleIndexList(ModuleGivenDTO moduleGivenDTO);

    Result deleteRoleUser(RoleDto roleDto);

    Result saveRoleUser(RoleDto roleDto);

    Result queryRoleUserList(ModuleGivenDTO moduleGivenDTO);

    Result saveRolePermissions(RoleDto roleDto);

    Result queryRolePermissions(RoleDto params);

    Result getAllIndexList(ModuleGivenDTO moduleGivenDTO);

    Result getAllPersonAndDeptList(ModuleGivenDTO moduleGivenDTO);

    List<String> queryUserAuthorizeList();
}
