package com.gg.grp.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.base.model.pojo.PubObjFlowTemp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 对象流程模板映射器接口
 * @author rmx
 */
@Mapper
public interface PubObjFlowTempMapper extends BaseMapper<PubObjFlowTemp> {

    /**
     * 根据单据类型ID查询流程模板
     * @param djlxid 单据类型ID
     * @return 流程模板列表
     */
    List<PubObjFlowTemp> selectListByDjlxid(@Param("djlxid") Integer djlxid);
} 