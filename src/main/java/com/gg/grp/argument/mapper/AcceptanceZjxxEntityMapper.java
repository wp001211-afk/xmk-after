// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\mapper\AcceptanceZjxxEntityMapper.java
package com.gg.grp.argument.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.argument.model.AcceptanceZjxxEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证专家信息Mapper
 * @version: v1.0
 */
@Mapper
public interface AcceptanceZjxxEntityMapper extends BaseMapper<AcceptanceZjxxEntity> {
    /**
     * 根据单据编号查询列表
     * @param djbh 单据编号
     * @return 查询结果
     */
    List<AcceptanceZjxxEntity> selectByDjbh(@Param("djbh") String djbh);

    /**
     * 根据单据编号删除记录
     * @param djbh 单据编号
     * @return 删除结果
     */
    int deleteByDjbh(@Param("djbh") String djbh);
}
