package com.gg.grp.project.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 项目申报——项目建设小组成员及分工
 * @TableName PMS_GROUP_MEMBER
 */
@TableName(value ="PMS_GROUP_MEMBER")
@Data
public class PmsGroupMemberEntity {
    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    private Long id;

    /**
     * 公司代码
     */
    @TableField(value = "GSDM")
    private String gsdm;

    /**
     * 会计年度
     */
    @TableField(value = "KJND")
    private String kjnd;

    /**
     * 项目流水号
     */
    @TableField(value = "XMLSH")
    private Long xmlsh;

    /**
     * 项目编号
     */
    @TableField(value = "XMBH")
    private String xmbh;

    /**
     * 序号
     */
    @TableField(value = "XH")
    private Long xh;

    /**
     * 部门代码
     */
    @TableField(value = "BMDM")
    private String bmdm;

    /**
     * 部门名称
     */
    @TableField(value = "BMMC")
    private String bmmc;

    /**
     * 小组成员代码
     */
    @TableField(value = "GROUP_MEMBER_ID")
    private String groupMemberId;

    /**
     * 小组成员名称
     */
    @TableField(value = "GROUP_MEMBER_NAME")
    private String groupMemberName;

    /**
     * 分工
     */
    @TableField(value = "FG")
    private String fg;

    /**
     * 备注
     */
    @TableField(value = "REMARK")
    private String remark;

    /**
     * 创建人ID
     */
    @TableField(value = "CREATE_PEOPLE_ID")
    private String createPeopleId;

    /**
     * 创建人名称
     */
    @TableField(value = "CREATE_PEOPLE_NAME")
    private String createPeopleName;

    /**
     * 创建时间
     */
    @TableField(value = "CREATE_TIME")
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    @TableField(value = "UPDATE_PEOPLE_ID")
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    @TableField(value = "UPDATE_PEOPLE_NAME")
    private String updatePeopleName;

    /**
     * 修改时间
     */
    @TableField(value = "UPDATE_TIME")
    private LocalDateTime updateTime;

    /**
     * 删除人ID
     */
    @TableField(value = "DEL_PEOPLE_ID")
    private String delPeopleId;

    /**
     * 删除人名称
     */
    @TableField(value = "DEL_PEOPLE_NAME")
    private String delPeopleName;

    /**
     * 删除时间
     */
    @TableField(value = "DEL_TIME")
    private LocalDateTime delTime;

    /**
     * 是否删除（0未删除 1删除）
     */
    @TableField(value = "DEL")
    private Integer del;
}