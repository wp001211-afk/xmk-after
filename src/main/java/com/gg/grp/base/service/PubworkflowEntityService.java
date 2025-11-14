package com.gg.grp.base.service;

import com.gg.grp.base.model.pojo.PubworkflowEntity;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 123
* @description 针对表【PUBWORKFLOW(工作流程表)】的数据库操作Service
* @createDate 2025-11-14 09:54:51
*/
public interface PubworkflowEntityService extends IService<PubworkflowEntity> {

    PubworkflowEntity findByCon(String modName,Integer billType);

}
