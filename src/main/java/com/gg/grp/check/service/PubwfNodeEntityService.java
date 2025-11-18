package com.gg.grp.check.service;

import com.gg.grp.check.model.PubwfNodeEntity;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author 123
 * @description 针对表【PUBWFNODE(审核节点记录表)】的数据库操作Service
 * @createDate 2025-11-17 13:41:48
 */
public interface PubwfNodeEntityService extends IService<PubwfNodeEntity> {

    /**
     * 获取当前审核节点名称
     * @param flowCode 流程编号
     * @param nodeCode 节点编号
     * @return 节点名称
     */
    public String getNodeNameByNodeCode(String flowCode,Integer nodeCode);
}
