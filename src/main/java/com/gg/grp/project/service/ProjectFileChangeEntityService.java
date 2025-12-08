package com.gg.grp.project.service;

import com.gg.grp.base.model.dto.AttachmentUploadDTO;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.project.dto.ProjectFileChangeDTO;
import com.gg.grp.project.model.ProjectFileChangeEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.project.vo.ProjectFileChangeVO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
* @author 123
* @description 针对表【PMS_XMXX_FILE_CHANGE】的数据库操作Service
* @createDate 2025-12-06 09:48:00
*/
public interface ProjectFileChangeEntityService extends IService<ProjectFileChangeEntity> {

    void insertList(List<AttachmentVO> attachmentVOS, String djbh);

    /**
     * 查询单据关联的附件列表
     * @param djlx 单据类型
     * @param djh 单据号
     * @return 附件列表
     */
    List<ProjectFileChangeDTO>  queryAttachmentsByBill(String djlx, String djh, String levelOneType, String levelTwoType);


    void delBydjbh(String djbh);
}
