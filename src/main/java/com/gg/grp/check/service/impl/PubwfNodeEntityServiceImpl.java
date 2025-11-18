package com.gg.grp.check.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.check.model.PubwfNodeEntity;
import com.gg.grp.check.service.PubwfNodeEntityService;
import com.gg.grp.check.mapper.PubwfNodeEntityMapper;
import org.springframework.stereotype.Service;

/**
 * @author 123
 * @description 针对表【PUBWFNODE(审核节点记录表)】的数据库操作Service实现
 * @createDate 2025-11-17 13:41:48
 */
@Service
public class PubwfNodeEntityServiceImpl extends ServiceImpl<PubwfNodeEntityMapper, PubwfNodeEntity>
        implements PubwfNodeEntityService{
    /**
     * 获取当前审核节点名称
     * @param flowCode
     * @param nodeCode
     * @return
     */
    @Override
    public String getNodeNameByNodeCode(String flowCode, Integer nodeCode) {
        if (nodeCode == -9){
            return "送审";
        }else if (nodeCode == 0){
            return "已保存";
        }
        LambdaQueryWrapper<PubwfNodeEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PubwfNodeEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PubwfNodeEntity::getKjnd,LoginInfo.getCurrAccountantYear())
                .eq(PubwfNodeEntity::getFlowcode,flowCode)
                .eq(PubwfNodeEntity::getNodeseq,nodeCode);
        return getOne(ew).getNodename();
    }

}




