package com.gg.grp.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.model.dto.AttachmentUploadDTO;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.project.dto.ProjectFileChangeDTO;
import com.gg.grp.project.mapStruct.ProjectFileChangeDVMapStruct;
import com.gg.grp.project.mapStruct.ProjectFileChangeEDMapStruct;
import com.gg.grp.project.model.ProjectFileChangeEntity;
import com.gg.grp.project.service.ProjectFileChangeEntityService;
import com.gg.grp.project.mapper.ProjectFileChangeEntityMapper;
import com.gg.grp.project.vo.ProjectFileChangeVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collections;
import java.util.List;


/**
* @author 123
* @description 针对表【PMS_XMXX_FILE_CHANGE】的数据库操作Service实现
* @createDate 2025-12-06 09:48:00
*/
@Service
public class ProjectFileChangeEntityServiceImpl extends ServiceImpl<ProjectFileChangeEntityMapper, ProjectFileChangeEntity>
    implements ProjectFileChangeEntityService{

    @Autowired
    private ProjectFileChangeEDMapStruct  projectFileChangeEDMapStruct;

    private static final Logger logger = LoggerFactory.getLogger(ProjectFileChangeEntityServiceImpl.class);
    @Override
    public void insertList(List<AttachmentVO> attachmentVOS, String djbh) {
        try {
            attachmentVOS.forEach(item -> {
                ProjectFileChangeEntity entity = new ProjectFileChangeEntity();
                BeanUtils.copyProperties(item, entity);
                entity.setGsdm(LoginInfo.getCurrCorpCode());
                entity.setKjnd(LoginInfo.getCurrAccountantYear());
                entity.setBgsx(0);
                entity.setDjbh(djbh);
                save(entity);
            });
        } catch (Exception e) {
            logger.error("插入项目文件变更记录失败", e);
            throw new GlobalException("服务错误，请联系管理员！");
        }
    }

    @Override
    public  List<ProjectFileChangeDTO>  queryAttachmentsByBill(String djlx, String djh, String levelOneType, String levelTwoType) {
        try {
            // 参数校验
            if (!StringUtils.hasText(djlx)) {
                throw new GlobalException("单据信息不完整");
            }
            // 获取当前登录用户信息
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();

            if (!StringUtils.hasText(gsdm) || !StringUtils.hasText(kjnd)) {
                throw new GlobalException("用户未登录或登录信息无效");
            }
            LambdaQueryWrapper<ProjectFileChangeEntity> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(ProjectFileChangeEntity::getGsdm, gsdm)
                .eq(ProjectFileChangeEntity::getKjnd, kjnd)
                .eq(ProjectFileChangeEntity::getDjlx, djlx)
                .eq(ProjectFileChangeEntity::getDjh, djh)
                .eq(ProjectFileChangeEntity::getLevelOneType, levelOneType)
                .eq(ProjectFileChangeEntity::getLevelTwoType, levelTwoType);
                List<ProjectFileChangeEntity> list = list(wrapper);
            List<ProjectFileChangeDTO> projectFileChangeDTOS = projectFileChangeEDMapStruct.toDTO(list);
            return projectFileChangeDTOS;
        } catch (Exception e) {
            log.error("查询单据关联的附件列表异常", e);
            throw new GlobalException("查询单据关联的附件列表失败");
        }


    }

    @Override
    public void delBydjbh(String djbh) {
        LambdaQueryWrapper<ProjectFileChangeEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProjectFileChangeEntity::getDjbh, djbh)
                .eq(ProjectFileChangeEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ProjectFileChangeEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        remove(wrapper);
    }
}




