package com.gg.grp.project.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.project.model.PmsXmylxEntity;
import com.gg.grp.project.vo.ProjectStatisticsVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 项目预立项Mapper
 * @author: shan
 * @createTime: 2025/11/14
 * @description: 项目预立项数据访问接口
 * @version: v1.0
 */
@Mapper
public interface PmsXmylxEntityMapper extends BaseMapper<PmsXmylxEntity> {

    /**
     * 根据项目流水号和项目编号查询项目预立项信息
     * @param xmlsh 项目流水号
     * @param xmbh 项目编号
     * @return 项目预立项信息
     */
    PmsXmylxEntity findByXmlshAndXmbh(@Param("xmlsh") Integer xmlsh, @Param("xmbh") String xmbh);

    /**
     * 根据项目流水号和项目编号删除项目预立项信息（逻辑删除）
     * @param xmlsh 项目流水号
     * @param xmbh 项目编号
     * @return 影响行数
     */
    int delByXmlshAndXmbh(@Param("xmlsh") Integer xmlsh, @Param("xmbh") String xmbh);

    /**
     * 获取新的项目流水号
     * @param params 查询参数
     * @return 新的项目流水号
     */
    Integer getNewXmlsh(Map<String, Object> params);

    /**
     * 分页查询项目预立项列表
     * @param params 查询参数
     * @return 项目预立项列表
     */
    List<PmsXmylxEntity> queryPreList(Map<String, Object> params);

    /**
     * 查询项目统计信息
     * @return 项目统计信息
     */
    List<ProjectStatisticsVO> queryProjectStatistics(@Param("zydm")String zydm);
}


