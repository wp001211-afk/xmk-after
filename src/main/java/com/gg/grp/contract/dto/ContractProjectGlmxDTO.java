package com.gg.grp.contract.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.gg.grp.base.model.vo.AttachmentVO;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/14 14:45
 * @description:
 * @version: v1.0
 */
@Data
public class ContractProjectGlmxDTO {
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
     * 单据编号
     */
    private String djbh;

    /**
     * 关联办事大厅合同流程
     */
    private String glbsdthtlc;

    /**
     * 合同编号
     */
    private String htbh;

    /**
     * 合同金额
     */
    private BigDecimal htje;

    /**
     * 合同金额大写
     */
    private String htjeDx;

    /**
     * 付款方式代码
     */
    private String fkfsdm;

    /**
     * 付款方式名称
     */
    private String fkfsmc;

    /**
     * 合同预付款
     */
    private BigDecimal htyfk;

    /**
     * 合同预付款大写
     */
    private String htyfkDx;

    /**
     * 单位开户银行
     */
    private String dwkhyh;

    /**
     * 银行账号
     */
    private String yhzh;

    /**
     * 签约负责人
     */
    private String yqfzr;

    /**
     * 签约方联系电话
     */
    private String qyfTel;

    /**
     * 签约单位
     */
    private String qydw;

    /**
     * 第三方见证方
     */
    private String dsfjzf;

    /**
     * 签约时间
     */
    private LocalDateTime qysj;

    /**
     * 合同说明
     */
    private String htsm;

    /**
     * 质保期限
     */
    private String zbqx;

    /**
     * 质保金额
     */
    private BigDecimal zbje;

    /**
     * 质保金额大写
     */
    private String zbjeDx;

    /**
     * 创建人代码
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
     * 修改人代码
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
     * 是否删除（0 未删除；1 已删除）
     */
    private Boolean del;

    /**
     * 删除人代码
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
     * 序号
     */
    private Integer xh;

    /**
     * 是否备案
     */
    private Boolean isBeiAn;

    /**
     * 付款状态
     */
    private String FKZT;

    /**
     * 建设状态
     */
    private Boolean jszt;

    /**
     * 附件列表
     */
    private List<AttachmentVO> fileList;

}
