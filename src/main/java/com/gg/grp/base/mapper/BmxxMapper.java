package com.gg.grp.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gg.grp.base.model.pojo.PubBmxx;
import com.gg.grp.base.model.vo.BmxxListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 部门Mapper接口
 */
@Mapper
public interface BmxxMapper extends BaseMapper<PubBmxx> {
    
    /**
     * 分页查询部门信息并关联查询负责人姓名
     * @param page 分页对象
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param condition 查询条件
     * @return 部门列表VO分页结果
     */
    IPage<BmxxListVO> selectDeptWithResponsiblePerson(Page<BmxxListVO> page,
                                                      @Param("gsdm") String gsdm,
                                                      @Param("kjnd") String kjnd,
                                                      @Param("condition") String condition);
} 