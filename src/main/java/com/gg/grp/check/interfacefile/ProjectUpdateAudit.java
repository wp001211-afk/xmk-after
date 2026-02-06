package com.gg.grp.check.interfacefile;

/**
 * @author: WangPeng
 * @createTime: 2025/11/14 15:43
 * @description:
 * @version: v1.0
 */

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.gg.grp.check.param.AuditParam;

/**
 * 所有单据修改自己的审核节点的规范接口
 * 用于配合审核模块--无法根据项目id修改数据库的解决办法。
 */
public interface ProjectUpdateAudit {
    /**
     * 更新状态
     * @param param 审核参数
     * @param flowCode 流程编码
     * @param shzt 审核状态
     * @param currSHJD 当前审核节点
     * @param nextSHJD 下一审核节点
     */
    void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD);

    /**
     * 根据ID或编号获取对象
     * @param id 主键ID
     * @param djbh 编号
     * @return 业务对象
     */
    Object getByIdOrBh(Long id, String djbh);

    /**
     * 验证审核节点
     * @param mlid 目录ID
     * @param jdshtj 节点审核条件
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 验证结果
     */
    boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm);

    /**
     * 查找审核人信息
     * @param mlid 目录ID
     * @param shtj 审核条件
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 审核人信息（JSON格式）
     */
    JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm);


}

