package com.gg.grp.base.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.mapper.RolezbMapper;
import com.gg.grp.base.model.pojo.GpmRolezb;
import com.gg.grp.base.service.RolezbService;
import org.springframework.stereotype.Service;

@Service
public class RolezbServiceImpl extends ServiceImpl<RolezbMapper, GpmRolezb> implements RolezbService {
}
