package com.gg.grp.check.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.check.model.PubObjFlowEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

/**
 * 对象流程映射器接口
 * @author rmx
 */
@Mapper
public interface PubObjFlowEntityMapper extends BaseMapper<PubObjFlowEntity> {

    /**
     * 根据单据号查询对象流程
     * @param billno 单据号
     * @return 对象流程列表
     */
    List<PubObjFlowEntity> selectByBillno(@Param("billno") String billno);

    /**
     * 查询当前审核节点
     * @param modCode 模块代码
     * @param djlx 单据类型
     * @param djh 单据号
     * @return 当前审核节点
     */
    PubObjFlowEntity selectNowNodeByDjh(@Param("modCode") String modCode,
                                        @Param("djlx") String djlx,
                                        @Param("djh") String djh);
                                  
    /**
     * 根据单据号删除对象流程
     * @param billno 单据号
     * @return 删除的记录数
     */
    int deleteByBillno(@Param("billno") String billno);

    List<PubObjFlowEntity> selectBatchByDjh(@Param("moduleBhS") Set<String> moduleBhS);
}