package com.gg.grp.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.base.model.dto.ModuleGivenDTO;
import com.gg.grp.base.model.pojo.GpmRolezb;
import com.gg.grp.base.model.vo.RoleUserIndexListVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RolezbMapper extends BaseMapper<GpmRolezb> {
    List<RoleUserIndexListVO> queryRoleIndexList(ModuleGivenDTO moduleGivenDTO);
}
