package com.gg.grp.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.base.model.pojo.PubObjFlow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 对象流程映射器接口
 * @author rmx
 */
@Mapper
public interface PubObjFlowMapper extends BaseMapper<PubObjFlow> {

    /**
     * 根据单据号查询对象流程
     * @param billno 单据号
     * @return 对象流程列表
     */
    List<PubObjFlow> selectByBillno(@Param("billno") String billno);

    /**
     * 查询当前审核节点
     * @param modCode 模块代码
     * @param djlx 单据类型
     * @param djh 单据号
     * @return 当前审核节点
     */
    PubObjFlow selectNowNodeByDjh(@Param("modCode") String modCode, 
                                  @Param("djlx") String djlx, 
                                  @Param("djh") String djh);
                                  
    /**
     * 根据单据号删除对象流程
     * @param billno 单据号
     * @return 删除的记录数
     */
    int deleteByBillno(@Param("billno") String billno);
} 