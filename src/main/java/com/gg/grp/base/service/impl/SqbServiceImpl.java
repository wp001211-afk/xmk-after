package com.gg.grp.base.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.mapper.SqbMapper;
import com.gg.grp.base.model.pojo.GpmSqb;
import com.gg.grp.base.service.SqbService;
import org.springframework.stereotype.Service;

@Service
public class SqbServiceImpl extends ServiceImpl<SqbMapper, GpmSqb> implements SqbService {
}
