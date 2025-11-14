package com.gg.grp.project.service;

import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.model.PmsGroupMemberEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.project.vo.PmsGroupMemberVO;

import java.util.List;

/**
* @author 123
* @description 针对表【PMS_GROUP_MEMBER(项目申报——项目建设小组成员及分工)】的数据库操作Service
* @createDate 2025-11-12 11:32:14
*/
/**
 * 项目申报——项目建设小组成员及分工服务接口
 */
public interface PmsGroupMemberEntityService extends IService<PmsGroupMemberEntity> {

    /**
     * 保存或新增一组项目小组成员信息
     * @param pmsGroupMemberDTOS 项目小组成员列表
     * @param xmlsh             项目流水号
     * @return 保存后的项目小组成员列表
     */
    List<PmsGroupMemberDTO> saveList(List<PmsGroupMemberDTO> pmsGroupMemberDTOS, Integer xmlsh, String xmbh);

    /**
     * 根据项目流水号查询项目小组成员列表
     * @param xmlsh 项目流水号
     * @return 项目小组成员列表
     */
    List<PmsGroupMemberDTO> findByBid(Integer xmlsh, String xmbh);

    /**
     * 更新一组项目小组成员信息
     * @param pmsGroupMemberDTOS 项目小组成员列表
     * @param xmlsh             项目流水号
     * @return 更新后的项目小组成员列表
     */
    List<PmsGroupMemberDTO> updateList(List<PmsGroupMemberDTO> pmsGroupMemberDTOS, Integer xmlsh, String xmbh);

    /**
     * 删除指定项目流水号下的所有项目小组成员信息
     * @param xmlsh 项目流水号
     */
    void del(Integer xmlsh,String xmbh);

}
