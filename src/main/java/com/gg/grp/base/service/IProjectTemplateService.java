package com.gg.grp.base.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.base.model.Entity.ProjectTemplate;
import com.gg.grp.base.model.vo.ProjectTemplateVO;
import com.gg.grp.base.page.ProjectTemplateQuery;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 项目模板文件维护 服务类
 * </p>
 *
 * @author cmr
 * @since 2026-01-16
 */
public interface IProjectTemplateService extends IService<ProjectTemplate> {

    ProjectTemplateVO addProjectTemplate(ProjectTemplateVO projectTemplateVO);

    ProjectTemplateVO getProjectTemplateById(Long id);

    void deleteProjectTemplate(Long id);

    ProjectTemplateVO updateProjectTemplate(ProjectTemplateVO projectTemplateVO);

    PageInfo<ProjectTemplateVO> getProjectTemplatePage(ProjectTemplateQuery query);
}
