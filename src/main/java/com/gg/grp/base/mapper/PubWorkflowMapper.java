package com.gg.grp.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.base.model.pojo.PubWorkflow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 工作流配置映射器接口
 * @author rmx
 */
@Mapper
public interface PubWorkflowMapper extends BaseMapper<PubWorkflow> {

    /**
     * 根据模块和业务代码查询工作流
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param modcode 模块代码
     * @param bizcode 业务代码
     * @return 工作流配置
     */
    PubWorkflow selectByModAndBiz(@Param("gsdm") String gsdm, 
                                  @Param("kjnd") String kjnd, 
                                  @Param("modcode") String modcode, 
                                  @Param("bizcode") String bizcode);
} 