package com.gg.grp.project.param;

import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import com.gg.grp.project.vo.PmsXmbgsqdVO;
import com.gg.grp.project.vo.PmsXmbgxzVO;
import lombok.Data;

import java.util.List;

/**
 * 项目变更申请单参数
 * @author 123
 */
@Data
public class XmbgsqdBillParam {
    /**
     * 项目变更申请单信息
     */
    private PmsXmbgsqdVO xmbgsqdVO;

    /**
     * 变更前的项目建设小组成员列表
     */
    private List<PmsGroupMemberVO> groupMemberBeforeList;

    /**
     * 变更后的项目建设小组成员列表
     */
    private List<PmsXmbgxzVO> xmbgxzList;

    /**
     * 原申报书附件列表
     */
    private List<AttachmentVO> ysbsList;

    /**
     * 现申报书附件列表
     */
    private List<AttachmentVO> xsbsList;

    /**
     * 原建设方案附件列表
     */
    private List<AttachmentVO> yjsfaList;

    /**
     * 现建设方案附件列表
     */
    private List<AttachmentVO> xjsfaList;
}

