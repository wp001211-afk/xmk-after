package com.gg.grp.projectLife.Interface;

/**
 * @author: WangPeng
 * @createTime: 2025/11/17 10:38
 * @description:
 * @version: v1.0
 */
public interface ProjectLifeService {
    /**
     * 获取项目详情
     *
     * @param projectId 项目编号
     * @param moduleId  单据的主键ID
     * @param moduleNO  具体的单据编号
     * @return
     */
    Object getDetail(String projectId, Long moduleId, String moduleNO);
}

