package com.gg.grp.projectTag.controller;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.projectTag.dto.TagProjectDTO;
import com.gg.grp.projectTag.mapStruct.TagProjectDVMapStruct;
import com.gg.grp.projectTag.param.TagProjectParam;
import com.gg.grp.projectTag.service.TagProjectEntityService;
import com.gg.grp.projectTag.vo.TagProjectVO;
import lombok.RequiredArgsConstructor;
import net.bytebuddy.implementation.bytecode.Throw;
import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
* 标签项目表(JSXMK.T_TAG_PROJECT)表控制层
*
* @author xxxxx
*/
@RestController
@RequestMapping("/tagProject")
@RequiredArgsConstructor
public class TagProjectEntityController {


    private final TagProjectEntityService tTagProjectEntityService;
    private final TagProjectDVMapStruct mapStruct;


    /**
     * 为标签添加项目
     * @param param
     * @return
     */
    @PostMapping("/add")
    public Result<List<TagProjectVO>> add(@RequestBody TagProjectParam param)  {

        List<TagProjectVO> tagProjectList = param.getTagProjectList();
        if (tagProjectList == null){
            throw new GlobalException("添加项目不能为空");
        }
        List<TagProjectDTO> tagProjectVOS = mapStruct.toDTO(tagProjectList);
        List<TagProjectDTO> projectDTOList = tTagProjectEntityService.save(tagProjectVOS, param.getTagId());
        return Result.success(mapStruct.toVO(projectDTOList));
    }

    /**
     * 修改标签项目
     * @param param
     * @return
     */
    @PostMapping("/update")
    public Result<List<TagProjectVO>> update(@RequestBody TagProjectParam param)  {
        List<TagProjectVO> tagProjectList = param.getTagProjectList();
        if (tagProjectList == null){
            throw new GlobalException("修改项目不能为空");
        }
        List<TagProjectDTO> tagProjectVOS = mapStruct.toDTO(tagProjectList);
        List<TagProjectDTO> projectDTOList = tTagProjectEntityService.update(tagProjectVOS, param.getTagId());
        return Result.success(mapStruct.toVO(projectDTOList));
    }

    /**
     * 删除标签项目
     * @param param
     * @return
     */
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestBody TagProjectParam param)  {
        return Result.success(tTagProjectEntityService.delete(mapStruct.toDTO(param.getTagProjectList()), param.getTagId()));
    }

    /**
     * 查询标签项目
     * @param param
     * @return
     */
    @PostMapping("/query")
    public Result<List<TagProjectVO>> query(@RequestBody TagProjectParam param)  {
        List<TagProjectDTO> tagProjectDTOList = tTagProjectEntityService.queryByTagId(param.getTagId());
        return Result.success(mapStruct.toVO(tagProjectDTOList));
    }


}
