package com.gg.grp.argument.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.gg.grp.base.model.vo.AttachmentVO;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:26
 * @description: 论证管理——项目信息DTO
 * @version: v1.0
 */
@Data
public class LzglXmxxDTO {
    /**
     * 主键ID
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
     * 目录ID
     */
    private String mlid;

    /**
     * 单据编号
     */
    private String djbh;

    /**
     * 序号
     */
    private Integer xh;

    /**
     * 项目编号
     */
    private String xmbh;

    /**
     * 项目名称
     */
    private String xmmc;

    /**
     * 项目负责人代码
     */
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    private String xmfzrmc;

    /**
     * 项目预算
     */
    private BigDecimal xmys;

    /**
     * 技术论证
     */
    private String jslz;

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
     * 是否删除
     */
    private boolean del;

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
     * 是否上传申报书
     */
    private  boolean sfscsbs;

    /**
     * 是否上传建设方案
     */
    private  boolean sfscjsfa;

    /**
     * 论证结果
     */
    private String lzjg;

    /**
     * 专家意见附件id
     */
    private String zjyjfjid;

    /**
     * 是否提请院办公会审定通过后实施采购
     */
    private boolean isYbghsd;

    /**
     * 是否提请党委会审定通过后实施采购
     */
    private boolean isdwhsd;

    /**
     * 附件列表
     */
    private List<AttachmentVO> files;

    /**
     * 校办公会附件
     */
    private List<AttachmentVO> xbghFiles;

    /**
     * 党委会附件
     */
    private List<AttachmentVO> dwhFiles;

    /**
     * 单据类型
     */
    private Integer djlx;

    /**
     * 专项类型代码
     */
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    private String zxlxmc;

    /**
     * 论证方式
     */
    private String lzfs;

    /**
     * 是否进行论证 0：进行 1：不进行
     */
    private String isJxlz;

    /**
     * 项目简介
     */
    private String xmjj;

    /**
     * 建设参与部门名称
     */
    private String jscybmmc;
}
