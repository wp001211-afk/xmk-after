package com.gg.grp.check.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:05
 * @description:
 * @version: v1.0
 */

/**
 * 知会信息记录表
 */
@Schema(description="知会信息记录表")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CirculationDTO implements Serializable {
    private static final long serialVersionUID = 1L;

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
     * 单据编号
     */
    private String djbh;

    /**
     * 单据类型
     */
    private String djlx;

    /**
     * 发起人ID
     */
    private String fqrid;

    /**
     * 发起时间
     */
    private LocalDateTime fqsj;

    /**
     * 发起附言
     */
    private String fqfy;
}