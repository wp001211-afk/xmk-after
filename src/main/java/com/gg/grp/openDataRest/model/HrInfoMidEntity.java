package com.gg.grp.openDataRest.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author: WangPeng
 * @createTime: 2026/01/27 9:26
 * @description:
 * @version: v1.0
 */
/**
 * 人事信息中间表 - 用于存储从接口同步的人事数据
 */
@Schema(description="人事信息中间表 - 用于存储从接口同步的人事数据")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.HR_INFO_MID")
public class HrInfoMidEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    @Schema(description="主键ID")
    private BigDecimal id;

    /**
     * 创建时间
     */
    @TableField(value = "CREATE_TIME")
    @Schema(description="创建时间")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "UPDATE_TIME")
    @Schema(description="更新时间")
    private LocalDateTime updateTime;

    /**
     * 批次号，用于标识数据同步批次
     */
    @TableField(value = "BATCH_NO")
    @Schema(description="批次号，用于标识数据同步批次")
    private String batchNo;

    /**
     * 职工号，10位数字，四位年份+流水
     */
    @TableField(value = "GH")
    @Schema(description="职工号，10位数字，四位年份+流水")
    private String gh;

    /**
     * 上网账号，6位数字，新增教职工是按顺序增加的，比如004523
     */
    @TableField(value = "SWZH")
    @Schema(description="上网账号，6位数字，新增教职工是按顺序增加的，比如004523")
    private String swzh;

    /**
     * 姓名，与身份证证件上一致。外籍华裔也与证件一致，中文名字写入曾用名中
     */
    @TableField(value = "XM")
    @Schema(description="姓名，与身份证证件上一致。外籍华裔也与证件一致，中文名字写入曾用名中")
    private String xm;

    /**
     * 姓名拼音
     */
    @TableField(value = "XMPY")
    @Schema(description="姓名拼音")
    private String xmpy;

    /**
     * 曾用名
     */
    @TableField(value = "CYM")
    @Schema(description="曾用名")
    private String cym;

    /**
     * 性别码，DM_GB_XBM
     */
    @TableField(value = "XBM")
    @Schema(description="性别码，DM_GB_XBM")
    private String xbm;

    /**
     * 出生日期，以第一份记录出生日期的档案为准
     */
    @TableField(value = "CSRQ")
    @Schema(description="出生日期，以第一份记录出生日期的档案为准")
    private LocalDateTime csrq;

    /**
     * 出生地码，DM_GB_XZQHM
     */
    @TableField(value = "CSDM")
    @Schema(description="出生地码，DM_GB_XZQHM")
    private String csdm;

    /**
     * 民族码，DM_GB_MZM。要求与身份证保持一致，中国籍居民请按实际情况选择，华裔请按原民族情况选择，非华裔外籍请选择"其他"
     */
    @TableField(value = "MZM")
    @Schema(description="民族码，DM_GB_MZM。要求与身份证保持一致，中国籍居民请按实际情况选择，华裔请按原民族情况选择，非华裔外籍请选择'其他'")
    private String mzm;

    /**
     * 人事单位代码，T_GXXX_YXSDWXX 人事关系所在单位
     */
    @TableField(value = "DWDM")
    @Schema(description="人事单位代码，T_GXXX_YXSDWXX 人事关系所在单位")
    private String dwdm;

    /**
     * 籍贯码，DM_GB_XZQHM。指曾祖父及以上父系祖先的长久居住地或出生地。与身份证上保持一致
     */
    @TableField(value = "JGM")
    @Schema(description="籍贯码，DM_GB_XZQHM。指曾祖父及以上父系祖先的长久居住地或出生地。与身份证上保持一致")
    private String jgm;

    /**
     * 户口所在地，DM_GB_XZQHM。户口所在地。精确到门牌号，与身份证地址保持一致
     */
    @TableField(value = "HKSZDM")
    @Schema(description="户口所在地，DM_GB_XZQHM。户口所在地。精确到门牌号，与身份证地址保持一致")
    private String hkszdm;

    /**
     * 国籍/地区码，DM_GB_SJGGHDQMCM
     */
    @TableField(value = "GJDQM")
    @Schema(description="国籍/地区码，DM_GB_SJGGHDQMCM")
    private String gjdqm;

    /**
     * 身份证件类型码，DM_XB_RS_SFZJLXM
     */
    @TableField(value = "SFZJLXM")
    @Schema(description="身份证件类型码，DM_XB_RS_SFZJLXM")
    private String sfzjlxm;

    /**
     * 身份证件号
     */
    @TableField(value = "SFZJH")
    @Schema(description="身份证件号")
    private String sfzjh;

    /**
     * 港澳台侨外码，DM_XB_RS_GATQWM
     */
    @TableField(value = "GATQWM")
    @Schema(description="港澳台侨外码，DM_XB_RS_GATQWM")
    private String gatqwm;

    /**
     * 政治面貌码，DM_GB_ZZMMM
     */
    @TableField(value = "ZZMMM")
    @Schema(description="政治面貌码，DM_GB_ZZMMM")
    private String zzmmm;

    /**
     * 参加党派时间
     */
    @TableField(value = "CJDPSJ")
    @Schema(description="参加党派时间")
    private LocalDateTime cjdpsj;

    /**
     * 党政职务，学校组织部认定的党政职务，由人事处根据组织的文件维护。如有多个党政职务，则通过文本拼接而成
     */
    @TableField(value = "DZZW")
    @Schema(description="党政职务，学校组织部认定的党政职务，由人事处根据组织的文件维护。如有多个党政职务，则通过文本拼接而成")
    private String dzzw;

    /**
     * 党政职务级别码，DM_XB_RS_DZZWJBM。如有多个党政职务，则填最高的党政职务级别码
     */
    @TableField(value = "DZZWJBM")
    @Schema(description="党政职务级别码，DM_XB_RS_DZZWJBM。如有多个党政职务，则填最高的党政职务级别码")
    private String dzzwjbm;

    /**
     * 聘任专业技术职务码，DM_XB_RS_ZYJSZWM。学校聘任该教职工的专业技术职务（即职称）所对应的代码
     */
    @TableField(value = "PRZYJSZWM")
    @Schema(description="聘任专业技术职务码，DM_XB_RS_ZYJSZWM。学校聘任该教职工的专业技术职务（即职称）所对应的代码")
    private String przyjszwm;

    /**
     * 聘任专业技术职务等级码，DM_XB_RS_ZYJSZWJBM。初级、中级、副高、正高、无等
     */
    @TableField(value = "PRZYJSZWMDJM")
    @Schema(description="聘任专业技术职务等级码，DM_XB_RS_ZYJSZWJBM。初级、中级、副高、正高、无等")
    private String przyjszwmdjm;

    /**
     * 专业技术岗位等级码，DM_XB_RS_ZYJSGWDJM。包括从一级到十三级
     */
    @TableField(value = "ZYJSGWDJM")
    @Schema(description="专业技术岗位等级码，DM_XB_RS_ZYJSGWDJM。包括从一级到十三级")
    private String zyjsgwdjm;

    /**
     * 专业技术岗位等级聘任日期
     */
    @TableField(value = "ZYJSZWPRRQ")
    @Schema(description="专业技术岗位等级聘任日期")
    private LocalDateTime zyjszwprrq;

    /**
     * 管理岗位等级码，DM_XB_RS_GLGWDJM。包括从一级到十级
     */
    @TableField(value = "GLGWDJM")
    @Schema(description="管理岗位等级码，DM_XB_RS_GLGWDJM。包括从一级到十级")
    private String glgwdjm;

    /**
     * 管理岗位职级聘任日期，管理岗位等级的起始聘任日期
     */
    @TableField(value = "GLGWPRSJ")
    @Schema(description="管理岗位职级聘任日期，管理岗位等级的起始聘任日期")
    private LocalDateTime glgwprsj;

    /**
     * 聘用工人技术等级码，DM_XB_RS_GRJSDJM。学校聘任该教职工的工人技术等级所对应的代码
     */
    @TableField(value = "PYGRJSDJM")
    @Schema(description="聘用工人技术等级码，DM_XB_RS_GRJSDJM。学校聘任该教职工的工人技术等级所对应的代码")
    private String pygrjsdjm;

    /**
     * 工人技术等级起聘日期
     */
    @TableField(value = "GRJSDJQPRQ")
    @Schema(description="工人技术等级起聘日期")
    private LocalDateTime grjsdjqprq;

    /**
     * 学缘情况码，指最后学历毕业学校。如：海外学校、本校、境内其他高校
     */
    @TableField(value = "XYQKM")
    @Schema(description="学缘情况码，指最后学历毕业学校。如：海外学校、本校、境内其他高校")
    private String xyqkm;

    /**
     * 岗位类别码，教职工岗位类别码，如：教学科研并重岗、党政管理、学科博后、工程技术等
     */
    @TableField(value = "JZGGWLBM")
    @Schema(description="岗位类别码，教职工岗位类别码，如：教学科研并重岗、党政管理、学科博后、工程技术等")
    private String jzggwlbm;

    /**
     * 在岗状态码，人员的在岗状态：全职在岗(占编)、公派出境、退休、不在岗(解除合同)等
     */
    @TableField(value = "ZGZTM")
    @Schema(description="在岗状态码，人员的在岗状态：全职在岗(占编)、公派出境、退休、不在岗(解除合同)等")
    private String zgztm;

    /**
     * 是否全职，是否为全职
     */
    @TableField(value = "SFQZ")
    @Schema(description="是否全职，是否为全职")
    private String sfqz;

    /**
     * 进校前单位，进校前单位，外聘教师指现任职单位
     */
    @TableField(value = "JXQDW")
    @Schema(description="进校前单位，进校前单位，外聘教师指现任职单位")
    private String jxqdw;

    /**
     * 外语语种码
     */
    @TableField(value = "WYYZM")
    @Schema(description="外语语种码")
    private String wyyzm;

    /**
     * 最高学历码
     */
    @TableField(value = "ZGXLM")
    @Schema(description="最高学历码")
    private String zgxlm;

    /**
     * 最高学历毕业单位
     */
    @TableField(value = "ZGXLBYDW")
    @Schema(description="最高学历毕业单位")
    private String zgxlbydw;

    /**
     * 最高学位码
     */
    @TableField(value = "ZGXWM")
    @Schema(description="最高学位码")
    private String zgxwm;

    /**
     * 获最高学位日期
     */
    @TableField(value = "HZGXWRQ")
    @Schema(description="获最高学位日期")
    private LocalDateTime hzgxwrq;

    /**
     * 首次参加工作时间，参加工作日期
     */
    @TableField(value = "CJGZNY")
    @Schema(description="首次参加工作时间，参加工作日期")
    private LocalDateTime cjgzny;

    /**
     * 来校年月，最近一次进校时间
     */
    @TableField(value = "LXRQ")
    @Schema(description="来校年月，最近一次进校时间")
    private LocalDateTime lxrq;

    /**
     * 是否双师
     */
    @TableField(value = "SFSS")
    @Schema(description="是否双师")
    private String sfss;

    /**
     * 是否骨干教师
     */
    @TableField(value = "SFGGJS")
    @Schema(description="是否骨干教师")
    private String sfggjs;

    /**
     * 最高职业资格证书名称
     */
    @TableField(value = "ZGZYZGZSMC")
    @Schema(description="最高职业资格证书名称")
    private String zgzyzgzsmc;

    /**
     * 证书等级
     */
    @TableField(value = "ZSDJ")
    @Schema(description="证书等级")
    private String zsdj;

    /**
     * 发证单位
     */
    @TableField(value = "FZDW")
    @Schema(description="发证单位")
    private String fzdw;

    /**
     * 发证日期
     */
    @TableField(value = "FZRQ")
    @Schema(description="发证日期")
    private LocalDateTime fzrq;

    /**
     * 从事专业
     */
    @TableField(value = "CSZY")
    @Schema(description="从事专业")
    private String cszy;

    /**
     * 进本单位时间
     */
    @TableField(value = "JBDWSJ")
    @Schema(description="进本单位时间")
    private LocalDateTime jbdwsj;

    /**
     * 进本单位形式
     */
    @TableField(value = "JBDWXS")
    @Schema(description="进本单位形式")
    private String jbdwxs;

    /**
     * 进入人员来源
     */
    @TableField(value = "JRRYLY")
    @Schema(description="进入人员来源")
    private String jrryly;

    /**
     * 企业全职工作经历（约年），保留一位小数
     */
    @TableField(value = "QYQZGZJL")
    @Schema(description="企业全职工作经历（约年），保留一位小数")
    private BigDecimal qyqzgzjl;

    /**
     * 校聘岗位等级
     */
    @TableField(value = "XPGW")
    @Schema(description="校聘岗位等级")
    private String xpgw;

    /**
     * 同步状态：0-未处理，1-已处理，2-处理失败
     */
    @TableField(value = "SYNC_STATUS")
    @Schema(description="同步状态：0-未处理，1-已处理，2-处理失败")
    private String syncStatus;

    /**
     * 错误信息
     */
    @TableField(value = "ERROR_MSG")
    @Schema(description="错误信息")
    private String errorMsg;

    /**
     * 同步时间
     */
    @TableField(value = "SYNC_TIME")
    @Schema(description="同步时间")
    private LocalDateTime syncTime;
}