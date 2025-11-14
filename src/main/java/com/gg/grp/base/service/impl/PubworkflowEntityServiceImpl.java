package com.gg.grp.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.ModeInfo;
import com.gg.grp.base.model.pojo.PubworkflowEntity;
import com.gg.grp.base.service.PubworkflowEntityService;
import com.gg.grp.base.mapper.PubworkflowEntityMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
* @author 123
* @description 针对表【PUBWORKFLOW(工作流程表)】的数据库操作Service实现
* @createDate 2025-11-14 09:54:51
*/
@Service
public class PubworkflowEntityServiceImpl extends ServiceImpl<PubworkflowEntityMapper, PubworkflowEntity>
    implements PubworkflowEntityService{


    @Override
    public PubworkflowEntity findByCon(String modName, Integer bitlType) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        ModeInfo modeInfo = ModeInfo.findByModeName(modName);

        LambdaQueryWrapper<PubworkflowEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PubworkflowEntity::getGsdm,gsdm)
                .eq(PubworkflowEntity::getKjnd,kjnd);

        if(StringUtils.isNotBlank(modName)) {
            ew.eq(PubworkflowEntity::getModname,modName);
        }
        ew.eq(PubworkflowEntity::getIsstart, "是")
                .likeRight(PubworkflowEntity::getBizcode, modeInfo.getBizCode());

        return baseMapper.selectOne(ew);
    }
}




