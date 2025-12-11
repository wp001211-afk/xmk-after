package com.gg.grp.base.service.impl;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.base.model.pojo.GpmAttachmentRel;
import com.gg.grp.base.model.vo.AttachmentVO;

import java.util.List;

public interface AttachmentRelService extends IService<GpmAttachmentRel> {
    void updateBydjbh(List<AttachmentVO> attachmentVOS, String djbh);
}
