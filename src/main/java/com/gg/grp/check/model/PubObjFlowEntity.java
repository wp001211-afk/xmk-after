package com.gg.grp.check.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.jws.HandlerChain;

/**
 * 对象流程实体类
 * @author rmx
 */
@Data
@TableName("PUB_OBJ_FLOW")
@Accessors(chain = true)
public class PubObjFlowEntity {

    @TableId("POF_ID")
    private String pofId;

    @TableField("GSDM")
    private String gsdm;

    @TableField("KJND")
    private String kjnd;

    @TableField("MODCODE")
    private String modcode;

    @TableField("DJLX")
    private String djlx;

    @TableField("DJH")
    private String djh;

    @TableField("SHR")
    private String shr1;

    @TableField("FLOWCODE")
    private String flowcode;

    @TableField("AUDIT_FLAG")
    private String auditFlag;

    @TableField("AUDIT_AFT_FLAG")
    private String auditAftFlag;

    @TableField("ISAUDIT")
    private String isaudit;

    @TableField("SHRMC")
    private String shrmc;

    @TableField("SPECIFICCHECKPERSON")
    private String specificCheckPerson;

    @TableField("NODE_NAME")
    private String nodeName;

    /**
     * 会签标识
     */
    @TableField(value = "COUNTERSIGN_FLAG")
    private Boolean countersignFlag;
} 