package com.gg.grp.projectLife.service;

import com.gg.grp.projectLife.model.vo.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 业务层，项目生命周期映射
 */
public interface ProjectLifeMappingService {
    List<ProjectLifeNode> getProLife(String projectBh);

    List<ProjectProcessVO> getProProcess(String projectBh);

    List<ProjectProcurementPlanVO> getProcurementPlan(String projectBh);

    List<ProjectTendersVO> getTenders(String projectBh);

    List<ProjectContractVO> getContracts(String projectBh);

    List<ProjectConfitmationsVO> getConfirmations(String projectBh);

    List<ProjectFildVO> getProjectFiles(String projectBh);

    /**
     * 一键打包项目所有的文件
     * @param projectBh
     * @param response
     */
    void downloadProjectFilesAsZip(String projectBh, HttpServletResponse response);
}
