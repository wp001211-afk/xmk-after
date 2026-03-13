package com.gg.grp.projectTag.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.ComponentScan;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/02/25 9:29
 * @description:
 * @version: v1.0
 */

/**
 * 标签项目表
 */
@Schema(description="标签项目表")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TagProjectVO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @JSONField(name = "id")
    @Schema(description="主键ID")
    private String id;

    /**
     * 所属标签ID，外键到T_USER_TAG(ID)
     */
    @JSONField(name = "tagId")
    @Schema(description="所属标签ID，外键到T_USER_TAG(ID)")
    private String tagId;

    /**
     * 项目编号
     */
    @JSONField(name = "projectId")
    @Schema(description="项目编号")
    private String projectId;

    /**
     * 项目名称
     */
    @JSONField(name = "projectName")
    @Schema(description="项目名称")
    private String projectName;

    /**
     * 排序序号
     */
    @JSONField(name = "sortOrder")
    @Schema(description="排序序号")
    private Integer sortOrder;

//    /**
//     * 创建时间
//     */
//    @Schema(description="创建时间")
//    private LocalDateTime createTime;
//
//    /**
//     * 更新时间
//     */
//    @Schema(description="更新时间")
//    private LocalDateTime updateTime;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    @Schema(description="备注")
    private String remark;
}