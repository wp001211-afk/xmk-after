package com.gg.grp.base.mapper;

import com.gg.grp.base.model.pojo.PubworkflowEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
* @author 123
* @description 针对表【PUBWORKFLOW(工作流程表)】的数据库操作Mapper
* @createDate 2025-11-14 09:54:51
* @Entity com.gg.grp.base.model.pojo.PubworkflowEntity
*/
public interface PubworkflowEntityMapper extends BaseMapper<PubworkflowEntity> {

    /**
     * 根据模块和业务代码查询工作流
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param modcode 模块代码
     * @param bizcode 业务代码
     * @return 工作流配置
     */
    PubworkflowEntity selectByModAndBiz(@Param("gsdm") String gsdm,
                                        @Param("kjnd") String kjnd,
                                        @Param("modcode") String modcode,
                                        @Param("bizcode") String bizcode);
}




