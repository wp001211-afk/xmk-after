package com.gg.grp.project.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 11:42
 * @description: 项目申报——项目建设小组成员及分工DTO
 * @version: v1.0
 */
@Data
public class PmsGroupMemberDTO {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 公司代码
     */
    private String gsdm;

    /**
     * 会计年度
     */
    private String kjnd;

    /**
     * 项目流水号
     */
    private Integer xmlsh;

    /**
     * 项目编号
     */
    private String xmbh;

    /**
     * 序号
     */
    private Integer xh;

    /**
     * 部门代码
     */
    private String bmdm;

    /**
     * 部门名称
     */
    private String bmmc;

    /**
     * 小组成员代码
     */
    private String groupMemberId;

    /**
     * 小组成员名称
     */
    private String groupMemberName;

    /**
     * 分工
     */
    private String fg;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建人ID
     */
    private String createPeopleId;

    /**
     * 创建人名称
     */
    private String createPeopleName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    private String updatePeopleName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除人ID
     */
    private String delPeopleId;

    /**
     * 删除人名称
     */
    private String delPeopleName;

    /**
     * 删除时间
     */
    private LocalDateTime delTime;
    /**
     * 是否删除（0未删除 1删除）
     */
    private Integer del;
}
