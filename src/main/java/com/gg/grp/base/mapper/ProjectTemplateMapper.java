package com.gg.grp.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.base.model.Entity.ProjectTemplate;
import com.gg.grp.base.page.ProjectTemplateQuery;

import java.util.List;

/**
 * <p>
 * 项目模板文件维护 Mapper 接口
 * </p>
 *
 * @author cmr
 * @since 2026-01-16
 */
public interface ProjectTemplateMapper extends BaseMapper<ProjectTemplate> {

    List<ProjectTemplate> getProjectTemplatePage(ProjectTemplateQuery query);
}
