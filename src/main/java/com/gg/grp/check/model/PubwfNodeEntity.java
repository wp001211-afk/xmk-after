package com.gg.grp.check.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 审核节点记录表
 * @TableName PUBWFNODE
 */
@TableName(value ="PUBWFNODE")
@Data
public class PubwfNodeEntity {
    /**
     * 审核流程代码
     */
    @TableField(value = "FLOWCODE")
    private String flowcode;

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
     * 节点代码
     */
    @TableField(value = "NODESEQ")
    private Integer nodeseq;

    /**
     * 节点名称
     */
    @TableField(value = "NODENAME")
    private String nodename;

    /**
     *
     */
    @TableField(value = "NODEHOUR")
    private Integer nodehour;

    /**
     *
     */
    @TableField(value = "NODECONDITION")
    private String nodecondition;

    /**
     *
     */
    @TableField(value = "EXESQL")
    private String exesql;

    /**
     *
     */
    @TableField(value = "EDITFIELD")
    private String editfield;

    /**
     * 是否开始节点
     */
    @TableField(value = "ISBEGIN")
    private String isbegin;

    /**
     * 是否结束节点
     */
    @TableField(value = "ISEND")
    private String isend;

    /**
     * 备注
     */
    @TableField(value = "REMARK")
    private String remark;
}