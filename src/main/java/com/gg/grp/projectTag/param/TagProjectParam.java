package com.gg.grp.projectTag.param;

import com.gg.grp.projectTag.vo.TagProjectVO;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/02/27 16:49
 * @description:
 * @version: v1.0
 */
@Data
public class TagProjectParam {

    private List<TagProjectVO> tagProjectList;

    private String tagId;

}
