package com.gg.grp.base.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.mapper.ProjectTemplateMapper;
import com.gg.grp.base.model.Entity.ProjectTemplate;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.model.vo.ProjectTemplateVO;
import com.gg.grp.base.model.vo.TemplateFileVO;
import com.gg.grp.base.page.ProjectTemplateQuery;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.base.service.IProjectTemplateService;
import com.gg.grp.base.utils.BeanConvertUtils;
import com.gg.grp.base.utils.UpdateAttachmentRelUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.gg.grp.base.constant.ProjectTemplateConstant.*;

/**
 * <p>
 * 项目模板文件维护 服务实现类
 * </p>
 *
 * @author cmr
 * @since 2026-01-16
 */
@Service
@RequiredArgsConstructor
public  class ProjectTemplateServiceImpl extends ServiceImpl<ProjectTemplateMapper, ProjectTemplate>
        implements IProjectTemplateService {

    private final AttachmentService attachmentService;
    private final ProjectTemplateMapper projectTemplateMapper;
    @Override
    @Transactional
    public ProjectTemplateVO addProjectTemplate(ProjectTemplateVO projectTemplateVO) {
        ProjectTemplate projectTemplate = BeanUtil.copyProperties(projectTemplateVO, ProjectTemplate.class);

        save(projectTemplate);
        UpdateAttachmentRelUtils.updateRel(BillnoType.TEM, String.valueOf(projectTemplate.getId()));

        return getProjectTemplateById(projectTemplate.getId());
    }

    @Override
    public ProjectTemplateVO getProjectTemplateById(Long id) {
        ProjectTemplate projectTemplate = getById(id);
        ProjectTemplateVO projectTemplateVO = BeanUtil.copyProperties(projectTemplate, ProjectTemplateVO.class);
        List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.TEM.getModCode(), String.valueOf(id), null,null);

        //构建返回vo
        attachmentVOS.forEach(item->{
            if (PROJECT_SBS_LEVELTWOTYPE.equals(item.getLevelTwoType())){
                TemplateFileVO fileVO = BeanUtil.copyProperties(item, TemplateFileVO.class);
                projectTemplateVO.setApplicationTemplate(fileVO);
            } else if (PROJECT_CGFA_LEVELTWOTYPE.equals(item.getLevelTwoType())) {
                TemplateFileVO fileVO = BeanUtil.copyProperties(item, TemplateFileVO.class);
                projectTemplateVO.setPurchaseTemplate(fileVO);
            } else if (PROJECT_JSFA_LEVELTWOTYPE.equals(item.getLevelTwoType())) {
                TemplateFileVO fileVO = BeanUtil.copyProperties(item, TemplateFileVO.class);
                projectTemplateVO.setConstructionTemplate(fileVO);
            }
        });
        return projectTemplateVO;
    }

    @Override
    @Transactional
    public void deleteProjectTemplate(Long id) {
        update(Wrappers.<ProjectTemplate>lambdaUpdate()
                .eq(ProjectTemplate::getId, id)
                .set(ProjectTemplate::getDel, 1));
        List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.TEM.getModCode(), String.valueOf(id), null,null);
        attachmentService.deleteAttachment(attachmentVOS);
    }

    @Override
    public ProjectTemplateVO updateProjectTemplate(ProjectTemplateVO projectTemplateVO) {
        ProjectTemplate projectTemplate = BeanUtil.copyProperties(projectTemplateVO, ProjectTemplate.class);
        updateById(projectTemplate);
        return getProjectTemplateById(projectTemplate.getId());
    }

    @Override
    public PageInfo getProjectTemplatePage(ProjectTemplateQuery query) {

        PageHelper.startPage(query.getPageNum(), query.getPageSize());
        List<ProjectTemplate> projectTemplates = projectTemplateMapper.getProjectTemplatePage(query);
        PageInfo projectTemplatePageInfo = new PageInfo(projectTemplates);

        List<ProjectTemplateVO> projectTemplateVOS = BeanConvertUtils.convertList(projectTemplates, ProjectTemplateVO.class);

        //处理文件相关
        List<String> bhList = projectTemplateVOS.stream().map(item -> {
            return String.valueOf(item.getId());
        }).collect(Collectors.toList());

        if (bhList!=null && !bhList.isEmpty()){
            List<AttachmentVO> attachmentVOS = attachmentService.queryBatchAttachmentsBybhList(bhList);
            Map<String, List<AttachmentVO>> fileMap = attachmentVOS.stream().collect(Collectors.groupingBy(item -> item.getDjh()));

            //构建vo
            projectTemplateVOS.forEach(projectTemplateVO->{
                List<AttachmentVO> fileList = fileMap.get(String.valueOf(projectTemplateVO.getId()));
                if (fileList != null && !fileList.isEmpty()) {
                    fileList.forEach(item-> {
                        if (PROJECT_SBS_LEVELTWOTYPE.equals(item.getLevelTwoType())) {
                            TemplateFileVO fileVO = BeanUtil.copyProperties(item, TemplateFileVO.class);
                            projectTemplateVO.setApplicationTemplate(fileVO);
                        } else if (PROJECT_CGFA_LEVELTWOTYPE.equals(item.getLevelTwoType())) {
                            TemplateFileVO fileVO = BeanUtil.copyProperties(item, TemplateFileVO.class);
                            projectTemplateVO.setPurchaseTemplate(fileVO);
                        } else if (PROJECT_JSFA_LEVELTWOTYPE.equals(item.getLevelTwoType())) {
                            TemplateFileVO fileVO = BeanUtil.copyProperties(item, TemplateFileVO.class);
                            projectTemplateVO.setConstructionTemplate(fileVO);
                        }
                    });
                }
            });
        }

        projectTemplatePageInfo.setList(projectTemplateVOS);
        return projectTemplatePageInfo;
    }
}
