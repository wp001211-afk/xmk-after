package com.gg.grp.base.controller;

import cn.idev.excel.FastExcel;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.mapper.ZyxxMapper;
import com.gg.grp.base.model.dto.ZyxxDTO;
import com.gg.grp.base.model.dto.ZyxxExcelImportDTO;
import com.gg.grp.base.model.pojo.GpmRoleUser;
import com.gg.grp.base.model.pojo.PubZyxx;
import com.gg.grp.base.model.vo.AllPersonAndDeptListVO;
import com.gg.grp.base.service.RoleUserService;
import com.gg.grp.base.service.ZyxxService;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * 职员信息控制器
 * @author rmx
 */
@Tag(name = "职员信息管理")
@RestController
@RequestMapping("/zyxx")
public class ZYXXController {
    @Autowired
    private ZyxxService zyxxService;

    @Autowired
    private RoleUserService roleUserService;

    @Autowired
    private ZyxxMapper zyxxMapper;

    @Operation(summary = "分页查询职员信息")
    @PostMapping("/qryEmplyee")
    public Result<IPage<AllPersonAndDeptListVO>> qrySalaryEmplyee(@RequestBody ZyxxDTO zyxxDTO) {
        String gsdm = StringUtils.isNotBlank(zyxxDTO.getGsdm()) ? zyxxDTO.getGsdm() : LoginInfo.getCurrCorpCode();
        String kjnd = StringUtils.isNotBlank(zyxxDTO.getKjnd()) ? zyxxDTO.getKjnd() : LoginInfo.getCurrAccountantYear();
        String condition = zyxxDTO.getCondition();
        String bmdm = StringUtils.isNotBlank(zyxxDTO.getBmdm()) ? zyxxDTO.getBmdm() : null;
        Page<AllPersonAndDeptListVO> page = new Page<>();
        page.setCurrent(zyxxDTO.getPages());
        page.setSize(zyxxDTO.getPageNum());
        
        IPage<AllPersonAndDeptListVO> employees = zyxxMapper.selectZyxxWithDeptPageList(page, gsdm, kjnd, condition,bmdm);
        
        // 对身份证号进行脱敏处理
        if (employees.getRecords() != null && !employees.getRecords().isEmpty()) {
            employees.getRecords().forEach(employee -> {
                if (StringUtils.isNotBlank(employee.getSfzh())) {
                    employee.setSfzh(desensitizeIdCard(employee.getSfzh()));
                }
                employee.setEmployeeCode(employee.getZydm());
                employee.setEmployeeName(employee.getZyxm());
            });
        }
        
        return Result.success(employees);
    }

    @Operation(summary = "新增职员信息")
    @PostMapping("/add")
    public Result<String> addEmployee(@RequestBody @Validated PubZyxx pubZyxx) {
        // 获取当前登录信息
        String currentKjnd = LoginInfo.getCurrAccountantYear();
        String currentGsdm = LoginInfo.getCurrCorpCode();

        if (currentKjnd == null || currentGsdm == null) {
            return Result.error("无法获取当前会计年度或公司代码");
        }

        // 生成ZYDM
        if (StringUtils.isBlank(pubZyxx.getEmployeeCode())) {
            String maxZydm = zyxxMapper.getMaxZydmByYear(currentKjnd, currentGsdm);
            int nextSequence = 1; // 默认从1开始
            if (maxZydm != null && maxZydm.length() >= 7 && maxZydm.startsWith(currentKjnd)) {
                // 提取序号部分（后3位）并+1
                String sequenceStr = maxZydm.substring(4); // 年度后面的部分
                nextSequence = Integer.parseInt(sequenceStr) + 1;
            }
            if (nextSequence > 999) {
                pubZyxx.setEmployeeCode(LoginInfo.getCurrAccountantYear() + nextSequence);
            } else {
                pubZyxx.setEmployeeCode(LoginInfo.getCurrAccountantYear() + String.format("%03d", nextSequence));
            }
        }else {
            // 检查ZYDM是否已存在
            LambdaQueryWrapper<PubZyxx> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(PubZyxx::getGsdm, currentGsdm);
//            queryWrapper.eq(PubZyxx::getKjnd, currentKjnd);
            queryWrapper.eq(PubZyxx::getEmployeeCode, pubZyxx.getEmployeeCode());
            long count = zyxxService.count(queryWrapper);
            if (count > 0) {
                return Result.error("职员代码已存在!");
            }
        }
        pubZyxx.setGsdm(currentGsdm);
        pubZyxx.setKjnd(currentKjnd);
        pubZyxx.setJLR_ID(Integer.parseInt(LoginInfo.getCurEmployeeCode() == null ? "0" : LoginInfo.getCurEmployeeCode()));
        pubZyxx.setJL_RQ(LocalDate.now().toString());
        pubZyxx.setSyzt("1");
        boolean save = zyxxService.save(pubZyxx);

        GpmRoleUser roleUser = new GpmRoleUser();
        roleUser.setGsdm(currentGsdm);
        roleUser.setKjnd(currentKjnd);
        roleUser.setRolecode("z001");
        roleUser.setZydm(pubZyxx.getEmployeeCode());
        roleUser.setSqren(LoginInfo.getCurEmployeeCode());
        roleUserService.save(roleUser);

        if (save) {
            return Result.success("新增职员信息成功");
        } else {
            return Result.error("新增职员信息失败");
        }
    }

    @Operation(summary = "更新职员信息")
    @PostMapping("/update")
    public Result<String> updateEmployee(@RequestBody @Validated PubZyxx pubZyxx) {
        // 获取当前登录信息
        String currentKjnd = LoginInfo.getCurrAccountantYear();
        String currentGsdm = LoginInfo.getCurrCorpCode();

        if (currentKjnd == null || currentGsdm == null) {
            return Result.error("无法获取当前会计年度或公司代码");
        }

        pubZyxx.setXGR_ID(Integer.parseInt(LoginInfo.getCurEmployeeCode() == null ? "0" : LoginInfo.getCurEmployeeCode()));
        pubZyxx.setXG_RQ(LocalDate.now().toString());

        LambdaUpdateWrapper<PubZyxx> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(PubZyxx::getGsdm, currentGsdm);
//        updateWrapper.eq(PubZyxx::getKjnd, currentKjnd);
        updateWrapper.eq(PubZyxx::getEmployeeCode, pubZyxx.getEmployeeCode());
        boolean update = zyxxService.update(pubZyxx, updateWrapper);

        if (update) {
            return Result.success("更新职员信息成功");
        } else {
            return Result.error("更新职员信息失败");
        }
    }

    @Operation(summary = "删除职员信息")
    @GetMapping("/delete/{zydm}")
    public Result<String> deleteEmployee(@PathVariable String zydm) {
        LambdaUpdateWrapper<PubZyxx> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(PubZyxx::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubZyxx::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubZyxx::getEmployeeCode, zydm)
                .set(PubZyxx::getSyzt, "0"); // 逻辑删除，设置使用状态为"0"（无效）
        boolean remove = zyxxService.update(updateWrapper);
        if (remove) {
            return Result.success("删除职员信息成功");
        } else {
            return Result.error("删除职员信息失败");
        }
    }

    @Operation(summary = "批量删除职员信息")
    @PostMapping("/delete")
    public Result<String> batchDeleteEmployee(@RequestBody List<String> zydmList) {
        LambdaUpdateWrapper<PubZyxx> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(PubZyxx::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubZyxx::getKjnd, LoginInfo.getCurrAccountantYear())
                .in(PubZyxx::getEmployeeCode, zydmList)
                .set(PubZyxx::getSyzt, "0"); // 逻辑删除，设置使用状态为"0"（无效）
        boolean remove = zyxxService.remove(updateWrapper);
        if (remove) {
            return Result.success("删除职员信息成功");
        } else {
            return Result.error("删除职员信息失败");
        }
    }

    @Operation(summary = "Excel批量导入职员信息")
    @PostMapping("/importExcel")
    public Result<String> importExcel(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return Result.error("上传文件不能为空");
        }

        // 验证文件格式
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || (!originalFilename.endsWith(".xlsx") && !originalFilename.endsWith(".xls"))) {
            return Result.error("只支持Excel文件格式（.xlsx或.xls）");
        }

        try {
            // 读取Excel文件
            List<ZyxxExcelImportDTO> excelData = EasyExcel.read(file.getInputStream())
                    .head(ZyxxExcelImportDTO.class)
                    .sheet()
                    .doReadSync();

            if (excelData == null || excelData.isEmpty()) {
                return Result.error("Excel文件中没有数据");
            }

            // 查询当前年度最大的ZYDM（用于生成新的ZYDM）
            String maxZydm = zyxxMapper.getMaxZydmByYear(LoginInfo.getCurrAccountantYear(), LoginInfo.getCurrCorpCode());
            int nextSequence = 1; // 默认从1开始
            if (maxZydm != null && maxZydm.length() >= 7 && maxZydm.startsWith(LoginInfo.getCurrAccountantYear())) {
                // 提取序号部分（后3位）并+1
                String sequenceStr = maxZydm.substring(4); // 年度后面的部分
                nextSequence = Integer.parseInt(sequenceStr) + 1;
            }

            int successCount = 0;
            int totalCount = excelData.size();
            StringBuilder errorMessages = new StringBuilder();

            // 处理每条数据
            for (int i = 0; i < excelData.size(); i++) {
                try {
                    ZyxxExcelImportDTO excelItem = excelData.get(i);

                    // 转换为实体对象
                    PubZyxx employee = new PubZyxx();
                    BeanUtils.copyProperties(excelItem, employee);
                    employee.setGsdm(LoginInfo.getCurrCorpCode());
                    employee.setKjnd(LoginInfo.getCurrAccountantYear());
                    employee.setJLR_ID(Integer.parseInt(LoginInfo.getCurEmployeeCode() == null ? "0" : LoginInfo.getCurEmployeeCode()));
                    employee.setJL_RQ(LocalDate.now().toString());
                    employee.setSyzt("1");
                    employee.setPassword("1");

                    // 生成ZYDM
                    if (StringUtils.isBlank(employee.getEmployeeCode())) {
                        if (nextSequence > 999) {
                            employee.setEmployeeCode(LoginInfo.getCurrAccountantYear() + nextSequence);
                        } else {
                            employee.setEmployeeCode(LoginInfo.getCurrAccountantYear() + String.format("%03d", nextSequence));
                        }
                    }

                    // 保存到数据库
                    boolean saved = zyxxService.save(employee);

                    GpmRoleUser roleUser = new GpmRoleUser();
                    roleUser.setGsdm(LoginInfo.getCurrCorpCode());
                    roleUser.setKjnd(LoginInfo.getCurrAccountantYear());
                    roleUser.setRolecode("z001");
                    roleUser.setZydm(employee.getEmployeeCode());
                    roleUser.setSqren(LoginInfo.getCurEmployeeCode());
                    roleUserService.save(roleUser);

                    if (saved) {
                        successCount++;
                    } else {
                        errorMessages.append("第").append(i + 2).append("行保存失败; ");
                    }

                } catch (Exception e) {
                    errorMessages.append("第").append(i + 2).append("行处理失败：").append(e.getMessage()).append("; ");
                }
            }

            // 构造返回结果
            String message = String.format("Excel导入完成，成功导入%d条记录，总共处理%d条记录", successCount, totalCount);
            if (errorMessages.length() > 0) {
                message += "。错误信息：" + errorMessages.toString();
            }

            return Result.success(message);

        } catch (IOException e) {
            return Result.error("读取Excel文件失败");
        } catch (Exception e) {
            return Result.error("Excel导入失败");
        }
    }

    @Operation(summary = "下载Excel导入模板")
    @GetMapping("/downloadTemplate")
    @Deprecated
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("职员信息模版", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        List<ZyxxExcelImportDTO> zyxxExcelImportDTOList = new ArrayList<>();
        ZyxxExcelImportDTO zyxxExcelImportDTO = new ZyxxExcelImportDTO();
        zyxxExcelImportDTO.setEmployeeCode("2024001");
        zyxxExcelImportDTO.setEmployeeName("张三");
        zyxxExcelImportDTOList.add(zyxxExcelImportDTO);

        FastExcel.write(response.getOutputStream(), ZyxxExcelImportDTO.class)
                .sheet("Sheet")
                .doWrite(zyxxExcelImportDTOList);
    }

    /**
     * 身份证号脱敏处理
     * @param idCard 身份证号
     * @return 脱敏后的身份证号
     */
    private String desensitizeIdCard(String idCard) {
        if (StringUtils.isBlank(idCard)) {
            return idCard;
        }
        
        // 去掉空格
        idCard = idCard.trim();
        
        // 15位身份证号脱敏：保留前6位和后4位，中间用*替代
        if (idCard.length() == 15) {
            return idCard.substring(0, 6) + "*****" + idCard.substring(11);
        }
        // 18位身份证号脱敏：保留前6位和后4位，中间用*替代  
        else if (idCard.length() == 18) {
            return idCard.substring(0, 6) + "********" + idCard.substring(14);
        }
        // 其他长度的身份证号，简单脱敏处理
        else if (idCard.length() > 8) {
            return idCard.substring(0, 4) + "****" + idCard.substring(idCard.length() - 4);
        }
        
        return idCard;
    }
}
