package com.gg.grp.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.mapper.ZyxxMapper;
import com.gg.grp.base.model.pojo.PubZyxx;
import com.gg.grp.base.service.ZyxxService;
import org.springframework.stereotype.Service;

@Service
public class ZyxxServiceImpl extends ServiceImpl<ZyxxMapper, PubZyxx> implements ZyxxService {

    @Override
    public PubZyxx getByEmployeeCode(String employeeCode) {
        LambdaQueryWrapper<PubZyxx> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PubZyxx::getEmployeeCode, employeeCode);
        return this.getOne(queryWrapper);
    }

    @Override
    public PubZyxx getUserInfo(String employeeCode) {
        return baseMapper.getUserInfo(employeeCode, LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear());
    }
}
