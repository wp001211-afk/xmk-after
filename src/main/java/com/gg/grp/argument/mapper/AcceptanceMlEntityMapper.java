// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\mapper\AcceptanceMlEntityMapper.java
package com.gg.grp.argument.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.argument.model.AcceptanceMlEntity;
import com.gg.grp.argument.param.AcceptanceQueryParams;
import com.gg.grp.argument.vo.CheckLZDBillVO;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.vo.PmsXmxxVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Collection;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证管理目录表Mapper
 * @version: v1.0
 */
@Mapper
public interface AcceptanceMlEntityMapper extends BaseMapper<AcceptanceMlEntity> {
    /**
     * 获取最大目录ID
     * @return 最大目录ID
     */
    String selectMaxMlid(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd);

    /**
     * 获取最大单据编号
     * @return 最大单据编号
     */
    String selectMaxDjbh(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd);

    List<PmsXmxxVO> acceptanceMlEntityMapper(@Param("gsdm")String gsdm, AcceptanceQueryParams param);

    List<CheckLZDBillVO> queryMyApplications(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                             @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                             @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

    List<CheckLZDBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                        @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                        @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

    /**
     * 审核简易信息
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @param proposer 审核人
     * @return BillSimpleCustom模型
     */
    List<CheckLZDBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                          @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                          @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);
}
