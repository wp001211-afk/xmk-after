package com.gg.grp.base.utils;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.model.pojo.GpmAttachmentRel;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.base.service.impl.AttachmentRelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;

@Component
public class UpdateAttachmentRelUtils {

    @Autowired
    private AttachmentService attachmentServiceTemp;
    @Autowired
    private AttachmentRelService attachmentRelServiceTemp;
    private static AttachmentService attachmentService;
    private static AttachmentRelService attachmentRelService;
    @PostConstruct
    public void init() {
        attachmentService = attachmentServiceTemp;
        attachmentRelService = attachmentRelServiceTemp;
    }

    public static boolean updateRel(BillnoType billnoType, String djh) {
        List<AttachmentVO> attachmentlist = attachmentService.getAttachmentlist(billnoType.getBillType(),"","");
        if (attachmentlist != null && !attachmentlist.isEmpty()) {
            for (AttachmentVO attachmentVO : attachmentlist) {
                LambdaUpdateWrapper<GpmAttachmentRel> attachmentUpdateWrapper = new LambdaUpdateWrapper<>();
                attachmentUpdateWrapper.eq(GpmAttachmentRel::getFjid, attachmentVO.getFjid())
                        .eq(GpmAttachmentRel::getDjlx, billnoType.getBillType())
                        .eq(GpmAttachmentRel::getGsdm, LoginInfo.getCurrCorpCode())
//                        .eq(GpmAttachmentRel::getKjnd, LoginInfo.getCurrAccountantYear())
                        .set(GpmAttachmentRel::getDjh, djh);
                boolean update = attachmentRelService.update(attachmentUpdateWrapper);
                if (!update) {
                    return false; // 如果更新失败，直接返回false
                }
            }
        }
        return true;
    }
}
