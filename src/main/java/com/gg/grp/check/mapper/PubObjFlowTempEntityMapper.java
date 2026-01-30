package com.gg.grp.check.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.check.model.PubObjFlowTempEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 对象流程模板映射器接口
 * @author rmx
 */
@Mapper
public interface PubObjFlowTempEntityMapper extends BaseMapper<PubObjFlowTempEntity> {

    /**
     * 根据单据类型ID查询流程模板
     * @param djlxid 单据类型ID
     * @return 流程模板列表
     */
    List<PubObjFlowTempEntity> selectListByDjlxid(@Param("djlxid") Integer djlxid);

    /**
     * 根据单据类型id, 节点代码查询节点名称
     * @param gsdm 公司代码
     * @param djlxid 单据类型id
     * @param jddm 节点代码
     * @return 节点名称(去重)
     */
    String selectJdmcByJddm(@Param("gsdm") String gsdm, @Param("djlxid") Integer djlxid, @Param("jddm") Integer jddm);


    /**
     * 根据单据类型id, 节点代码查询
     * @param gsdm 公司代码
     * @param djlxid 单据类型id
     * @param jddm 节点代码
     * @return 节点代码，节点名称(全部去重)
     */
    List<PubObjFlowTempEntity> selectByDjlxIdInJddm(@Param("gsdm") String gsdm,
                                                   @Param("djlxid") String djlxid,
                                                   @Param("jddm") List<Integer> jddm,
                                                   @Param("zxlxdm") String zxlxdm
    );
}