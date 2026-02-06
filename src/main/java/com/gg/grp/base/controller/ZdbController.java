package com.gg.grp.base.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.ZdType;
import com.gg.grp.base.model.dto.BmxxPageQueryDTO;
import com.gg.grp.base.model.dto.ZdQueryDTO;
import com.gg.grp.base.model.pojo.Zdb;
import com.gg.grp.base.model.vo.BmxxListVO;
import com.gg.grp.base.model.vo.GpmZdmxbVO;
import com.gg.grp.base.model.vo.ZdbListVO;
import com.gg.grp.base.model.vo.CfddTreeVO;
import com.gg.grp.base.service.BmxxService;
import com.gg.grp.base.service.ZdbService;
import com.gg.grp.base.service.GpmZdmxbService;
import com.gg.grp.base.model.pojo.GpmZdmxb;
import com.gg.grp.base.model.pojo.PubBmxx;
import com.gg.grp.base.model.dto.*;

import java.util.stream.Collectors;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 字段控制器（基础信息配置）
 * @author rmx
 */
@Tag(name = "字段管理")
@RestController
@RequestMapping("/zd")
public class ZdbController {

    @Autowired
    private ZdbService zdbService;
    @Autowired
    private BmxxService bmxxService;
    @Autowired
    private GpmZdmxbService gpmZdmxbService;

    @GetMapping("/list")
    public Result<List<Zdb>> getZdList(){
        LambdaQueryWrapper<Zdb> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Zdb::getSyzt, "0");
        return Result.success("查询成功", zdbService.list(wrapper));
    }

    @PostMapping("/getByZddm")
    public Result<IPage<ZdbListVO>> getZdByZddm(@RequestBody ZdQueryDTO zdQueryDTO){
        if (zdQueryDTO.getZdlx().equals(ZdType.BMXX.getZdlx())){
            BmxxPageQueryDTO queryDTO = new BmxxPageQueryDTO();
            queryDTO.setCurrent(zdQueryDTO.getCurrent());
            queryDTO.setSize(zdQueryDTO.getSize());
            queryDTO.setCondition(zdQueryDTO.getCondition());
            IPage<BmxxListVO> deptListVOIPage = bmxxService.queryAllDeptWithResponsiblePerson(queryDTO);
            IPage<ZdbListVO> zdbListVOIPage = new Page<>();
            zdbListVOIPage.setTotal(deptListVOIPage.getTotal());
            zdbListVOIPage.setPages(deptListVOIPage.getPages());
            zdbListVOIPage.setCurrent(deptListVOIPage.getCurrent());
            zdbListVOIPage.setSize(deptListVOIPage.getSize());
            List<ZdbListVO> zdbListVOS = new ArrayList<>();
            deptListVOIPage.getRecords().forEach(deptListVO -> {
                ZdbListVO zdbListVO = new ZdbListVO();
                zdbListVO.setId(deptListVO.getBmid());
                zdbListVO.setDm(deptListVO.getDeptCode());
                zdbListVO.setMc(deptListVO.getDeptName());
                zdbListVO.setFzrdm(deptListVO.getFzrdm());
                zdbListVO.setFzrmc(deptListVO.getFzrmc());
                zdbListVOS.add(zdbListVO);
            });
            zdbListVOIPage.setRecords(zdbListVOS);
            return Result.success(zdbListVOIPage);
        }
        
        // 通用字典明细表查询逻辑
        Page<GpmZdmxb> page = new Page<>();
        page.setCurrent(zdQueryDTO.getCurrent());
        page.setSize(zdQueryDTO.getSize());
        
        LambdaQueryWrapper<GpmZdmxb> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(GpmZdmxb::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(GpmZdmxb::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(GpmZdmxb::getSyzt, "1"); // 只查询有效状态的记录
        
        // 根据字典类型查询
        if (StringUtils.isNotBlank(zdQueryDTO.getZdlx())) {
            wrapper.eq(GpmZdmxb::getZddm, ZdType.findByZdlx(zdQueryDTO.getZdlx()).getZddm());
        }
        
        // 根据字典代码查询
        if (StringUtils.isNotBlank(zdQueryDTO.getZddm())) {
            wrapper.eq(GpmZdmxb::getZddm, zdQueryDTO.getZddm());
        }
        
        // 条件查询
        if (StringUtils.isNotBlank(zdQueryDTO.getCondition())){
            wrapper.and(w -> w.like(GpmZdmxb::getZdmxmc, zdQueryDTO.getCondition())
                            .or()
                            .like(GpmZdmxb::getZdmxdm, zdQueryDTO.getCondition()));
        }
        
        wrapper.orderByAsc(GpmZdmxb::getZdmxdm);
        
        IPage<GpmZdmxb> zdmxPage = gpmZdmxbService.page(page, wrapper);
        
        // 转换为ZdbListVO
        IPage<ZdbListVO> zdbListVOIPage = new Page<>();
        zdbListVOIPage.setTotal(zdmxPage.getTotal());
        zdbListVOIPage.setPages(zdmxPage.getPages());
        zdbListVOIPage.setCurrent(zdmxPage.getCurrent());
        zdbListVOIPage.setSize(zdmxPage.getSize());
        
        List<ZdbListVO> zdbListVOS = zdmxPage.getRecords().stream()
                .map(zdmx -> {
                    ZdbListVO zdbListVO = new ZdbListVO();
                    zdbListVO.setId(zdmx.getZdmxid());
                    zdbListVO.setDm(zdmx.getZdmxdm());
                    zdbListVO.setMc(zdmx.getZdmxmc());
                    return zdbListVO;
                })
                .collect(Collectors.toList());
        
        zdbListVOIPage.setRecords(zdbListVOS);
        return Result.success(zdbListVOIPage);
    }

    @PostMapping("/add")
    public Result addZd(@RequestBody ZdbAddDTO zdbAddDTO){
        String zdlx = zdbAddDTO.getZdlx().toUpperCase();
        String dm = zdbAddDTO.getDm();
        String mc = zdbAddDTO.getMc();
        String fzrdm = zdbAddDTO.getFzrdm();
        String zjm = zdbAddDTO.getZjm();
        String bz = zdbAddDTO.getBz();
        
        ZdQueryDTO zdQueryDTO = new ZdQueryDTO();
        zdQueryDTO.setZdlx(zdlx);
        zdQueryDTO.setCurrent(1);
        zdQueryDTO.setSize(10);
        
        if (zdlx.toUpperCase().equals(ZdType.BMXX.getZdlx())) {

            LambdaQueryWrapper<PubBmxx> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(PubBmxx::getGsdm, LoginInfo.getCurrCorpCode())
//                        .eq(PubBmxx::getKjnd, LoginInfo.getCurrAccountantYear())
                        .eq(PubBmxx::getBmdm, dm);
            PubBmxx bmxx = bmxxService.getOne(queryWrapper);
            if (bmxx != null) {
                return Result.error("部门代码已存在，新增失败");
            }

            PubBmxx dept = new PubBmxx();
            dept.setBmid(UUID.randomUUID().toString().replace("-", ""));
            dept.setBmdm(dm);
            dept.setBmmc(mc);
            dept.setFzrdm(fzrdm);
            dept.setGsdm(LoginInfo.getCurrCorpCode());
            dept.setKjnd(LoginInfo.getCurrAccountantYear());
            dept.setJlrId(LoginInfo.getCurrEmployeeCode());
            dept.setJlRq(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            dept.setSftck("0");
            dept.setSyzt("1");
            dept.setZjm(zjm);
            boolean save = bmxxService.save(dept);
            if (save) {
                return Result.success("新增成功", getZdByZddm(zdQueryDTO));
            }
            return Result.error("新增失败");
        }
        
        // 通用字典明细表新增逻辑
        GpmZdmxb gpmZdmxb = new GpmZdmxb();
        gpmZdmxb.setZdmxid(UUID.randomUUID().toString().replace("-", ""));
        gpmZdmxb.setGsdm(LoginInfo.getCurrCorpCode());
        gpmZdmxb.setKjnd(LoginInfo.getCurrAccountantYear());
        gpmZdmxb.setZdmxdm(dm);
        gpmZdmxb.setZdmxmc(mc);
        gpmZdmxb.setZddm(ZdType.findByZdlx(zdlx).getZddm());
        gpmZdmxb.setZdlx(zdlx);
        gpmZdmxb.setSyzt("1");
        gpmZdmxb.setZjm(zjm);
        gpmZdmxb.setBz(bz);
        
        // 设置排序号（可以根据现有记录数量+1）
        LambdaQueryWrapper<GpmZdmxb> countWrapper = new LambdaQueryWrapper<>();
        countWrapper.eq(GpmZdmxb::getGsdm, LoginInfo.getCurrCorpCode())
//                   .eq(GpmZdmxb::getKjnd, LoginInfo.getCurrAccountantYear())
                   .eq(GpmZdmxb::getZdlx, zdlx);
        long count = gpmZdmxbService.count(countWrapper);
        gpmZdmxb.setPxh(new java.math.BigDecimal(count + 1));
        
        boolean save = gpmZdmxbService.save(gpmZdmxb);
        if (save) {
            return Result.success("新增成功", getZdByZddm(zdQueryDTO));
        }
        
        return Result.error("新增失败");
    }

    @PostMapping("/delete")
    public Result deleteZd(@RequestBody ZdbDeleteDTO zdbDeleteDTO){
        String zdlx = zdbDeleteDTO.getZdlx().toUpperCase();
        String id = zdbDeleteDTO.getId();
        
        ZdQueryDTO zdQueryDTO = new ZdQueryDTO();
        zdQueryDTO.setZdlx(zdlx);
        zdQueryDTO.setCurrent(1);
        zdQueryDTO.setSize(10);
        
        // 部门信息使用原有逻辑
        if (zdlx.equals(ZdType.BMXX.getZdlx())) {
            LambdaUpdateWrapper<PubBmxx> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(PubBmxx::getBmid, id)
                    .set(PubBmxx::getSyzt, "0");
            boolean remove = bmxxService.update(updateWrapper);
            if (remove) {
                return Result.success("删除成功", getZdByZddm(zdQueryDTO).getData());
            }
            return Result.error("删除失败");
        }
        
        // 通用字典明细表删除逻辑
        boolean remove = gpmZdmxbService.removeById(id);
        if (remove) {
            return Result.success("删除成功", getZdByZddm(zdQueryDTO).getData());
        }
        
        return Result.error("删除失败");
    }

    @PostMapping("/delete/batch")
    public Result deleteBatchZd(@RequestBody ZdbBatchDeleteDTO zdbBatchDeleteDTO){
        String zdlx = zdbBatchDeleteDTO.getZdlx().toUpperCase();
        List<String> ids = zdbBatchDeleteDTO.getIds();
        
        ZdQueryDTO zdQueryDTO = new ZdQueryDTO();
        zdQueryDTO.setZdlx(zdlx);
        zdQueryDTO.setCurrent(1);
        zdQueryDTO.setSize(10);
        
        // 部门信息使用原有逻辑
        if (zdlx.equals(ZdType.BMXX.getZdlx())) {
            LambdaUpdateWrapper<PubBmxx> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.in(PubBmxx::getBmid, ids)
                    .set(PubBmxx::getSyzt, "0");
            boolean remove = bmxxService.update(updateWrapper);
            if (remove) {
                return Result.success("删除成功", getZdByZddm(zdQueryDTO).getData());
            }
            return Result.error("删除失败");
        }
        
        // 通用字典明细表批量删除逻辑
        boolean remove = gpmZdmxbService.removeByIds(ids);
        if (remove) {
            return Result.success("删除成功", getZdByZddm(zdQueryDTO).getData());
        }
        
        return Result.error("删除失败");
    }

    @PostMapping("/update")
    public Result updateZd(@RequestBody ZdbUpdateDTO zdbUpdateDTO){
        String zdlx = zdbUpdateDTO.getZdlx().toUpperCase();
        String id = zdbUpdateDTO.getId();
        String dm = zdbUpdateDTO.getDm();
        String mc = zdbUpdateDTO.getMc();
        String fzrdm = zdbUpdateDTO.getFzrdm();
        String zjm = zdbUpdateDTO.getZjm();
        String bz = zdbUpdateDTO.getBz();
        
        ZdQueryDTO zdQueryDTO = new ZdQueryDTO();
        zdQueryDTO.setZdlx(zdlx);
        zdQueryDTO.setCurrent(1);
        zdQueryDTO.setSize(10);
        
        if (zdlx.equals(ZdType.BMXX.getZdlx())) {
            LambdaUpdateWrapper<PubBmxx> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(StringUtils.isNotBlank(dm),PubBmxx::getBmdm, dm)
                        .eq(StringUtils.isNotBlank(mc),PubBmxx::getBmmc, mc)
                        .set(StringUtils.isNotBlank(fzrdm),PubBmxx::getFzrdm, fzrdm)
                        .set(StringUtils.isNotBlank(zjm),PubBmxx::getZjm, zjm)
                        .set(PubBmxx::getXgRq, LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")))
                        .set(PubBmxx::getXgrId, LoginInfo.getCurrEmployeeCode())
                        .eq(StringUtils.isNotBlank(id),PubBmxx::getBmid, id);
            
            boolean update = bmxxService.update(null,updateWrapper);
            if (update) {
                return Result.success("更新成功", getZdByZddm(zdQueryDTO).getData());
            }
            return Result.error("更新失败");
        }
        
        // 通用字典明细表更新
        LambdaUpdateWrapper<GpmZdmxb> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(StringUtils.isNotBlank(dm),GpmZdmxb::getZdmxdm, dm)
                    .set(StringUtils.isNotBlank(mc),GpmZdmxb::getZdmxmc, mc)
                    .set(StringUtils.isNotBlank(zjm),GpmZdmxb::getZjm, zjm)
                    .set(StringUtils.isNotBlank(bz),GpmZdmxb::getBz, bz)
                    .eq(StringUtils.isNotBlank(id),GpmZdmxb::getZdmxid, id);
        
        boolean update = gpmZdmxbService.update(updateWrapper);
        if (update) {
            return Result.success("更新成功", getZdByZddm(zdQueryDTO).getData());
        }
        return Result.error("更新失败");
    }

    @GetMapping("/cfddList")
    @Operation(summary = "查询存放地点树形结构", description = "查询所有存放地点的树形结构")
    public Result<List<CfddTreeVO>> getCfddTree() {
        try {
            // 查询所有存放地点数据
            LambdaQueryWrapper<GpmZdmxb> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(GpmZdmxb::getGsdm, LoginInfo.getCurrCorpCode())
//                   .eq(GpmZdmxb::getKjnd, LoginInfo.getCurrAccountantYear())
                   .eq(GpmZdmxb::getZdlx, ZdType.CFDD.getZdlx())
                   .eq(GpmZdmxb::getSyzt, "1")
                   .orderByAsc(GpmZdmxb::getZdmxdm);

            List<GpmZdmxb> allCfddList = gpmZdmxbService.list(wrapper);

            // 构建树形结构
            List<CfddTreeVO> treeList = buildCfddTree(allCfddList);

            return Result.success("查询成功", treeList);
        } catch (Exception e) {
            return Result.error("查询存放地点树形结构失败");
        }
    }

    /**
     * 构建存放地点树形结构
     * @param allCfddList 所有存放地点数据
     * @return 树形结构列表
     */
    private List<CfddTreeVO> buildCfddTree(List<GpmZdmxb> allCfddList) {
        List<CfddTreeVO> result = new ArrayList<>();
        
        // 找出所有一级节点（代码长度为6位）
        List<GpmZdmxb> level1List = allCfddList.stream()
            .filter(item -> item.getZdmxdm().length() == 6)
            .collect(Collectors.toList());

        for (GpmZdmxb level1 : level1List) {
            CfddTreeVO level1Node = new CfddTreeVO();
            level1Node.setId(level1.getZdmxdm());
            level1Node.setLabel(level1.getZdmxmc());

            // 查找二级子节点（代码长度为9位且前6位匹配）
            List<CfddTreeVO> level2Children = new ArrayList<>();
            List<GpmZdmxb> level2List = allCfddList.stream()
                .filter(item -> item.getZdmxdm().length() == 9 && 
                               item.getZdmxdm().startsWith(level1.getZdmxdm()))
                .collect(Collectors.toList());

            for (GpmZdmxb level2 : level2List) {
                CfddTreeVO level2Node = new CfddTreeVO();
                level2Node.setId(level2.getZdmxdm());
                level2Node.setLabel(level2.getZdmxmc());

                // 查找三级子节点（代码长度为12位且前9位匹配）
                List<CfddTreeVO> level3Children = new ArrayList<>();
                List<GpmZdmxb> level3List = allCfddList.stream()
                    .filter(item -> item.getZdmxdm().length() == 12 && 
                                   item.getZdmxdm().startsWith(level2.getZdmxdm()))
                    .collect(Collectors.toList());

                for (GpmZdmxb level3 : level3List) {
                    CfddTreeVO level3Node = new CfddTreeVO();
                    level3Node.setId(level3.getZdmxdm());
                    level3Node.setLabel(level3.getZdmxmc());
                    level3Children.add(level3Node);
                }

                if (!level3Children.isEmpty()) {
                    level2Node.setChildren(level3Children);
                }
                level2Children.add(level2Node);
            }

            if (!level2Children.isEmpty()) {
                level1Node.setChildren(level2Children);
            }
            result.add(level1Node);
        }

        return result;
    }

    /**
     * 查询字典明细--资产分类
     */
    @GetMapping("/getZcflByZdmxb")
    public Result<List<GpmZdmxbVO>> getZcflByZdmxb() {
        List<GpmZdmxbVO> gpmZdmxb = gpmZdmxbService.getZcflByZdmxb();
        return Result.success(gpmZdmxb);
    }

    /**
     * 查询字典明细--资产大类
     */
    @GetMapping("/getZcdlByZdmxb")
    public Result<List<GpmZdmxbVO>> getZcdlByZdmxb() {
        List<GpmZdmxbVO> gpmZdmxb = gpmZdmxbService.getZcdlByZdmxb();
        return Result.success(gpmZdmxb);
    }

    /**
     * 查询卡片分类
     */
    @GetMapping("/getKpflByZdmxb")
    public Result<List<GpmZdmxbVO>> getKpflByZdmxb() {
        List<GpmZdmxbVO> gpmZdmxb = gpmZdmxbService.getKpflByZdmxb();
        return Result.success(gpmZdmxb);
    }
}
