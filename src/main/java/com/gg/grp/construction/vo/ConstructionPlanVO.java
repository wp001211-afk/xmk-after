package com.gg.grp.construction.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 9:54
 * @description:
 * @version: v1.0
 */
@Data
public class ConstructionPlanVO {

    /**
     * 主键ID
     */
    @JSONField(name = "uid")
    @Schema(description = "主键ID")
    private Integer id;

//    /**
//     * 公司代码
//     */
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
//    private String kjnd;

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description = "单据编号")
    private String djbh;

    /**
     * 序号
     */
    @JSONField(name = "xh")
    @Schema(description = "序号")
    private Integer xh;

    /**
     * 阶段名称
     */
    @JSONField(name = "jdmc")
    @Schema(description = "阶段名称")
    private String jdmc;

    /**
     * 开始日期
     */
    @JSONField(name = "ksrq")
    @Schema(description = "开始日期")
    private LocalDateTime ksrq;

    /**
     * 结束日期
     */
    @JSONField(name = "jsrq")
    @Schema(description = "结束日期")
    private LocalDateTime jsrq;

    /**
     * 阶段总结内容
     */
    @JSONField(name = "jdzjnr")
    @Schema(description = "阶段总结内容")
    private String jdzjnr;

//    /**
//     * 创建人
//     */
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    private String createPeopleName;
//
//    /**
//     * 创建时间
//     */
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人ID
//     */
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    private String updatePeopleName;
//
//    /**
//     * 修改时间
//     */
//    private LocalDateTime updateTime;
//
//    /**
//     * 是否删除
//     */
//    private Boolean del;
//
//    /**
//     * 删除人ID
//     */
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    private String delPeopleName;
//
//    /**
//     * 删除时间
//     */
//    private LocalDateTime delTime;

}
