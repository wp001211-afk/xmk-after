package com.gg.grp.procurement.mapper;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.procurement.model.pojo.ConfirmationNotice;
import org.apache.ibatis.annotations.Param;

/**
 * 确认书下达表Mapper接口
 * 
 * @author shan
 * @date 2025-11-12
 */
public interface ConfirmationNoticeMapper extends BaseMapper<ConfirmationNotice> {

    /**
     * 查询有效审核节点
     * @param mlid
     * @param jdshtj
     * @param kjnd
     * @param gsdm
     * @return
     */
    Boolean validAuditNode(@Param("mlid") String mlid, @Param("con") String jdshtj, @Param("kjnd") String kjnd, @Param("gsdm") String gsdm);

    /**
     * 查询有效节点审核人
     * @param mlid
     * @param shtj
     * @param kjnd
     * @param gsdm
     * @return
     */
    JSONObject findAuditorInfo(@Param("mlid") String mlid, @Param("con") String shtj, @Param("kjnd") String kjnd, @Param("gsdm") String gsdm);

}

