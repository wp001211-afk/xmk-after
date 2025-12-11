package com.gg.grp.subscribe.dto;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.model.vo.AttachmentVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/09 19:52
 * @description:
 * @version: v1.0
 */
@Data
public class SgProcurementInformationDTO {
    /**
     * 主键id
     */
    private Integer id;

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
     * 项目编号
     */
    private String xmbh;

    /**
     * 采购方案编号
     */
    private String cgfabh;

    /**
     * 采购方案名称
     */
    private String cgfamc;

    /**
     * 采购金额
     */
    private BigDecimal cgMoney;

    /**
     * 序号
     */
    private Integer xh;

    /**
     * 金额大写
     */
    private String jedx;

    /**
     * 采购类型代码
     */
    private String cglxdm;

    /**
     * 采购类型名称
     */
    private String cglxmc;

    /**
     * 该采购方案是否需要下达确认书
     */
    private Boolean isNeedXdqrs;

    /**
     * 是否适宜面向中小企业
     */
    private Boolean isSymxzxqy;

    /**
     * 采购方案备注
     */
    private String cgfaRemark;

    /**
     * 采购意向公开连接
     */
    private String cgyxgklj;

    /**
     * 填报人代码
     */
    private String tbrdm;

    /**
     * 填报人名称
     */
    private String tbrmc;

    /**
     * 填报部门代码
     */
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    private String tbbmmc;

    /**
     * 创建人ID
     */
    private String createPeopleId;

    /**
     * 创建人姓名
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
     * 是否删除
     */
    private Boolean del;

    /**
     * 删除人ID
     */
    private String delPeopleId;

    /**
     * 删除名称
     */
    private String delPeopleName;

    /**
     * 删除时间
     */
    private LocalDateTime delTime;

    /**
     * 附件
     */
    private List<AttachmentVO> bmzsmjFiles;

    /**
     * 采购方案附件
     */
    private List<AttachmentVO> cgfaFiles;
}
