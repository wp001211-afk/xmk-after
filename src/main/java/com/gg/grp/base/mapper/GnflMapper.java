package com.gg.grp.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.base.model.pojo.GpmGnfl;
import com.gg.grp.base.model.vo.UserGnflUrlVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 功能Mapper接口
 */
@Mapper
public interface GnflMapper extends BaseMapper<GpmGnfl> {
    
    /**
     * 根据角色代码获取授权的功能列表
     */
    @Select("SELECT g.* FROM GPM_GNFL g " +
            "INNER JOIN GPM_ROLEGNFL rg ON g.CODE = rg.GNFLCODE " +
            "WHERE rg.ROLECODE = #{roleCode} " +
            "AND g.STATUS = '1'")
    List<GpmGnfl> getFunctionsByRoleCode(@Param("roleCode") String roleCode);

    List<UserGnflUrlVO> getUserGnflUrl(
            @Param("gsdm") String currCorpCode,
            @Param("kjnd") String currAccountantYear,
            @Param("zydm") String currEmployeeCode);
}