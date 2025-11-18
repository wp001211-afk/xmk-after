package com.gg.grp.check.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.ModeInfo;
import com.gg.grp.check.model.PubWorkFlowEntity;
import com.gg.grp.check.service.PubWorkFlowEntityService;
import com.gg.grp.check.mapper.PubWorkFlowEntityMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
* @author 123
* @description 针对表【PUBWORKFLOW(工作流程表)】的数据库操作Service实现
* @createDate 2025-11-14 09:54:51
*/
@Service
public class PubWorkFlowEntityServiceImpl extends ServiceImpl<PubWorkFlowEntityMapper, PubWorkFlowEntity>
    implements PubWorkFlowEntityService {


    @Override
    public PubWorkFlowEntity findByCon(String modName, Integer bitlType) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        ModeInfo modeInfo = ModeInfo.findByModeName(modName);

        LambdaQueryWrapper<PubWorkFlowEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PubWorkFlowEntity::getGsdm,gsdm)
                .eq(PubWorkFlowEntity::getKjnd,kjnd);

        if(StringUtils.isNotBlank(modName)) {
            ew.eq(PubWorkFlowEntity::getModName,modName);
        }
        ew.eq(PubWorkFlowEntity::getIsStart, "是")
                .likeRight(PubWorkFlowEntity::getBizCode, modeInfo.getBizCode());

        return baseMapper.selectOne(ew);
    }
}




