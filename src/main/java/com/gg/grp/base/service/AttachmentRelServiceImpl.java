package com.gg.grp.base.service;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.mapper.AttachmentRelMapper;
import com.gg.grp.base.model.pojo.GpmAttachmentRel;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.impl.AttachmentRelService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.autoconfigure.web.embedded.EmbeddedWebServerFactoryCustomizerAutoConfiguration;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AttachmentRelServiceImpl extends ServiceImpl<AttachmentRelMapper, GpmAttachmentRel> implements AttachmentRelService {
    @Override
    public void updateBydjbh(List<AttachmentVO> attachmentVOS, String djbh) {
    // 参数校验
    if (attachmentVOS == null || attachmentVOS.isEmpty() || StringUtils.isBlank(djbh)) {
        return;
    }
    attachmentVOS.forEach(item -> {
        // 空值检查
        if (item == null || item.getFjid() == null) {
            return;
        }
        LambdaUpdateWrapper<GpmAttachmentRel> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(GpmAttachmentRel::getDjh, djbh)
               .eq(GpmAttachmentRel::getFjid, item.getFjid());
        GpmAttachmentRel gpmAttachmentRel = null;
        switch (item.getLevelTwoType()) {
            case "建设方案":
                wrapper.set(GpmAttachmentRel::isDel, true);
                this.update(wrapper);
                break;
            case "申报书":
                wrapper.set(GpmAttachmentRel::isDel, true);
                this.update(wrapper);
                break;
            case "修订后建设方案":
                gpmAttachmentRel = getOne(wrapper);
                gpmAttachmentRel.setLevelTwoType("建设方案");
                //复制一份
                gpmAttachmentRel.setRelid(UUID.randomUUID().toString());
                save(gpmAttachmentRel);
                break;
            case "修订后申报书":
                gpmAttachmentRel = getOne(wrapper);
                gpmAttachmentRel.setLevelTwoType("申报书");
                //复制一份
                gpmAttachmentRel.setRelid(UUID.randomUUID().toString());
                save(gpmAttachmentRel);
                break;
            default:
                // 不处理未知类型
                return;
        }
        wrapper.clear();
    });
}

}
