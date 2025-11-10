package com.gg.grp.base.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.base.model.dto.RoleDto;
import com.gg.grp.base.model.pojo.GpmRole;
import com.gg.grp.base.common.consts.Result;

public interface RoleService extends IService<GpmRole> {
    Result upRoleList();

    Result saveRole(RoleDto roleDto);

    Result deleteRole(RoleDto roleDto);

    Result updateRole(RoleDto roleDto);
}
