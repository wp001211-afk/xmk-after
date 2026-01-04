package com.gg.grp.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gg.grp.base.model.pojo.PubZyxx;
import com.gg.grp.base.model.vo.AllPersonAndDeptListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ZyxxMapper extends BaseMapper<PubZyxx> {
    
    /**
     * 查询指定年度和公司代码下的最大职员代码
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 最大职员代码
     */
    @Select("SELECT MAX(ZYDM) FROM PUBZYXX WHERE KJND = #{kjnd} AND GSDM = #{gsdm} AND ZYDM LIKE CONCAT(#{kjnd}, '%')")
    String getMaxZydmByYear(@Param("kjnd") String kjnd, @Param("gsdm") String gsdm);
    
    /**
     * 分页查询职员信息（连接部门表查询部门名称）
     * @param page 分页对象
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param condition 查询条件（职员代码或职员姓名）
     * @return 职员信息分页列表
     */
    IPage<AllPersonAndDeptListVO> selectZyxxWithDeptPageList(Page<AllPersonAndDeptListVO> page,
                                                             @Param("gsdm") String gsdm,
                                                             @Param("kjnd") String kjnd,
                                                             @Param("condition") String condition,
                                                             @Param("bmdm") String bmdm);

    PubZyxx getUserInfo(@Param("zydm") String employeeCode, @Param("gsdm") String currCorpCode, @Param("kjnd") String currAccountantYear);
}
