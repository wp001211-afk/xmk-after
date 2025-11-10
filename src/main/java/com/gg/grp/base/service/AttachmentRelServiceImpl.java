package com.gg.grp.base.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.mapper.AttachmentRelMapper;
import com.gg.grp.base.model.pojo.GpmAttachmentRel;
import com.gg.grp.base.service.impl.AttachmentRelService;
import org.springframework.stereotype.Service;

@Service
public class AttachmentRelServiceImpl extends ServiceImpl<AttachmentRelMapper, GpmAttachmentRel> implements AttachmentRelService {
}
