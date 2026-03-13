package com.gg.grp.projectTag.controller;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.projectTag.dto.UserTagDTO;
import com.gg.grp.projectTag.mapStruct.UserTagDVMapStruct;
import com.gg.grp.projectTag.mapStruct.UserTagEDMapStruct;
import com.gg.grp.projectTag.service.UserTagEntityService;
import com.gg.grp.projectTag.vo.UserTagVO;
import com.itextpdf.text.pdf.PRIndirectReference;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
* 用户自定义标签表(JSXMK.T_USER_TAG)表控制层
*
* @author WangPeng
*/
@RestController
@RequestMapping("/userTag")
@RequiredArgsConstructor
public class UserTagEntityController {

    private final UserTagEntityService tUserTagEntityService;
    private final UserTagDVMapStruct mapStruct;



    /**
     * 为用户添加标签
     * @param userTagVO
     * @return
     */
    @PostMapping("/add")
    public Result<List<UserTagVO>> add(@RequestBody UserTagVO userTagVO) {
        List<UserTagDTO> userTagDTOList = tUserTagEntityService.addTag(mapStruct.toDTO(userTagVO));
        return Result.success(mapStruct.toVO(userTagDTOList));
    }

    /**
     * 修改用户标签
     * @param userTagVO
     * @return
     */
    @PostMapping("/update")
    public Result<List<UserTagVO>> update(@RequestBody UserTagVO userTagVO) {
        List<UserTagDTO> userTagDTOList = tUserTagEntityService.updateTag(mapStruct.toDTO(userTagVO));
        return Result.success(mapStruct.toVO(userTagDTOList));
    }

    /**
     * 删除用户标签
     * @param userTagVO
     * @return
     */
    @PostMapping("/delete")
    public Result<List<UserTagVO>> delete(@RequestBody UserTagVO userTagVO) {
        tUserTagEntityService.deleteTag(mapStruct.toDTO(userTagVO));
        return Result.success("删除成功");
    }

    /**
     * 查询用户标签
     * @return
     */
    @PostMapping("/query")
    public Result<List<UserTagVO>> query() {
        List<UserTagDTO> userTagDTOList = tUserTagEntityService.queryByUserId();
        return Result.success(mapStruct.toVO(userTagDTOList));
    }

}
