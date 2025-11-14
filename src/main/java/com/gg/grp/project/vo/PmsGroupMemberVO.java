package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 11:43
 * @description: 项目申报——项目建设小组成员及分工VO
 * @version: v1.0
 */
@Data
public class PmsGroupMemberVO {

    /**
     * 主键ID
     */
    @JSONField(name = "xh")
    private Long id;

//    /**
//     * 公司代码
//     */
//    @JSONField(name = "gsdm")
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
//    @JSONField(name = "kjnd")
//    private String kjnd;

    /**
     * 项目流水号
     */
    @JSONField(name = "xmlsh")
    private Long xmlsh;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    private String xmbh;

//    /**
//     * 序号
//     */
//    @JSONField(name = "xh")
//    private Long xh;

    /**
     * 部门代码
     */
    @JSONField(name = "bmdm")
    private String bmdm;

    /**
     * 部门名称
     */
    @JSONField(name = "bmmc")
    private String bmmc;

    /**
     * 小组成员代码
     */
    @JSONField(name = "xzyxdm")
    private String groupMemberId;

    /**
     * 小组成员名称
     */
    @JSONField(name = "xzyxmc")
    private String groupMemberName;

    /**
     * 分工
     */
    @JSONField(name = "fg")
    private String fg;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    private String remark;

//    /**
//     * 创建人ID
//     */
//    @JSONField(name = "createPeopleId")
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    @JSONField(name = "createPeopleName")
//    private String createPeopleName;
//
//    /**
//     * 创建时间
//     */
//    @JSONField(name = "createTime")
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人ID
//     */
//    @JSONField(name = "updatePeopleId")
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    @JSONField(name = "updatePeopleName")
//    private String updatePeopleName;
//
//    /**
//     * 修改时间
//     */
//    @JSONField(name = "updateTime")
//    private LocalDateTime updateTime;
//
//    /**
//     * 删除人ID
//     */
//    @JSONField(name = "delPeopleId")
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    @JSONField(name = "delPeopleName")
//    private String delPeopleName;
//
//    /**
//     * 删除时间
//     */
//    @JSONField(name = "delTime")
//    private LocalDateTime delTime;
}
