package com.gg.grp.procurement.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.procurement.mapper.BidDocumentUploadMapper;
import com.gg.grp.procurement.model.dto.BidDocumentUploadDTO;
import com.gg.grp.procurement.model.pojo.BidDocumentUpload;
import com.gg.grp.procurement.model.vo.BidDocumentUploadVO;
import com.gg.grp.procurement.service.IBidDocumentUploadService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 招标文件上传表Service业务层处理
 * @author 123
 */
@Service
public class BidDocumentUploadServiceImpl extends ServiceImpl<BidDocumentUploadMapper, BidDocumentUpload>
        implements IBidDocumentUploadService, ProjectUpdateAudit, ProjectLifeService {

    private static final String DATE_PATTERN = "yyyy-MM-dd";

    @Override
    public IPage<BidDocumentUploadVO> selectBidDocumentUploadPage(BidDocumentUploadDTO dto) {
        Page<BidDocumentUpload> page = dto.getPage();
        String keyword = dto.getKeyword();

        LambdaQueryWrapper<BidDocumentUpload> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            queryWrapper.and(wrapper ->
                    wrapper.like(BidDocumentUpload::getXmmc, keyword)
                            .or()
                            .like(BidDocumentUpload::getXmbh, keyword)
                            .or()
                            .like(BidDocumentUpload::getBsbh, keyword)
                            .or()
                            .like(BidDocumentUpload::getDjbh, keyword)
                            .or()
                            .like(BidDocumentUpload::getXmfszr, keyword));
        }

        queryWrapper.eq(StringUtils.hasText(dto.getGsdm()), BidDocumentUpload::getGsdm, dto.getGsdm())
                .like(StringUtils.hasText(dto.getKjnd()), BidDocumentUpload::getKjnd, dto.getKjnd())
                .eq(StringUtils.hasText(dto.getSsrid()), BidDocumentUpload::getSsrid, dto.getSsrid())
                .like(StringUtils.hasText(dto.getSsrmc()), BidDocumentUpload::getSsrmc, dto.getSsrmc())
                .like(StringUtils.hasText(dto.getFlowCode()), BidDocumentUpload::getFlowCode, dto.getFlowCode())
                .eq(dto.getCurrentShjd() != null, BidDocumentUpload::getCurrentShjd, dto.getCurrentShjd())
                .eq(dto.getNextShjd() != null, BidDocumentUpload::getNextShjd, dto.getNextShjd())
                .eq(StringUtils.hasText(dto.getShrid()), BidDocumentUpload::getShrid, dto.getShrid())
                .like(StringUtils.hasText(dto.getShrmc()), BidDocumentUpload::getShrmc, dto.getShrmc())
                .eq(dto.getShzt() != null, BidDocumentUpload::getShzt, dto.getShzt())
                .like(StringUtils.hasText(dto.getXmbh()), BidDocumentUpload::getXmbh, dto.getXmbh())
                .like(StringUtils.hasText(dto.getXmmc()), BidDocumentUpload::getXmmc, dto.getXmmc())
                .like(StringUtils.hasText(dto.getBsbh()), BidDocumentUpload::getBsbh, dto.getBsbh())
                .like(StringUtils.hasText(dto.getDjbh()), BidDocumentUpload::getDjbh, dto.getDjbh())
                .like(StringUtils.hasText(dto.getXmfszr()), BidDocumentUpload::getXmfszr, dto.getXmfszr())
                .orderByDesc(BidDocumentUpload::getCreateTime);

        Date kbsj = parseDate(dto.getKbsj());
        if (kbsj != null) {
            queryWrapper.eq(BidDocumentUpload::getKbsj, kbsj);
        }

        IPage<BidDocumentUpload> entityPage = this.page(page, queryWrapper);

        Page<BidDocumentUploadVO> voPage = new Page<>(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal());
        List<BidDocumentUploadVO> voList = entityPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        return voPage;
    }

    @Override
    public BidDocumentUploadVO selectBidDocumentUploadById(Long id) {
        BidDocumentUpload entity = this.getById(id);
        return entity != null ? convertToVO(entity) : null;
    }

    @Override
    public BidDocumentUploadVO selectBidDocumentUploadByDjbh(String djbh) {
        BidDocumentUpload entity = this.getOne(new LambdaQueryWrapper<BidDocumentUpload>()
                .eq(BidDocumentUpload::getDjbh, djbh));
        return entity != null ? convertToVO(entity) : null;
    }

    @Override
    public boolean insertBidDocumentUpload(BidDocumentUpload entity) {
        entity.setGsdm(LoginInfo.getCurrCorpCode());
        entity.setKjnd(LoginInfo.getCurrAccountantYear());
        entity.setCreateBy(LoginInfo.getCurEmployeeCode());
        return this.save(entity);
    }

    @Override
    public boolean updateBidDocumentUpload(BidDocumentUpload entity) {
        entity.setUpdateBy(LoginInfo.getCurEmployeeCode());
        return this.updateById(entity);
    }

    @Override
    public boolean deleteBidDocumentUploadByDjbh(String djbh) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidDocumentUpload> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidDocumentUpload::getDel, 1)
                .set(BidDocumentUpload::getUpdateBy, employeeCode)
                .eq(BidDocumentUpload::getDjbh, djbh);
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean deleteBidDocumentUploadByDjbhs(String[] djbhs) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidDocumentUpload> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidDocumentUpload::getDel, 1)
                .set(BidDocumentUpload::getUpdateBy, employeeCode)
                .in(djbhs.length > 0, BidDocumentUpload::getDjbh, Arrays.asList(djbhs));
        return this.update(null, updateWrapper);
    }

    @Override
    public String generateBillCode() {
        final String prefix = "ZBD";
        String dateStr = new SimpleDateFormat("yyyyMMdd").format(new Date());
        String likePrefix = prefix + dateStr;

        Page<BidDocumentUpload> page = new Page<>(1, 1);
        LambdaQueryWrapper<BidDocumentUpload> wrapper = new LambdaQueryWrapper<>();
        wrapper.likeRight(BidDocumentUpload::getDjbh, likePrefix)
                .orderByDesc(BidDocumentUpload::getDjbh);
        IPage<BidDocumentUpload> resultPage = this.page(page, wrapper);

        int max = 0;
        if (resultPage.getRecords() != null && !resultPage.getRecords().isEmpty()
                && StringUtils.hasText(resultPage.getRecords().get(0).getDjbh())) {
            String latest = resultPage.getRecords().get(0).getDjbh();
            if (latest.length() >= 4) {
                String tail = latest.substring(latest.length() - 4);
                try {
                    max = Integer.parseInt(tail);
                } catch (NumberFormatException ignored) {
                }
            }
        }
        int next = max + 1;
        String suffix = String.format("%04d", next);
        return likePrefix + suffix;
    }

    private BidDocumentUploadVO convertToVO(BidDocumentUpload entity) {
        BidDocumentUploadVO vo = new BidDocumentUploadVO();
        BeanUtils.copyProperties(entity, vo);
        if (entity.getKbsj() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
            vo.setKbsj(sdf.format(entity.getKbsj()));
        }
        if (entity.getSsrq() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
            vo.setSsrq(sdf.format(entity.getSsrq()));
        }
        if (entity.getShrq() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
            vo.setShrq(sdf.format(entity.getShrq()));
        }
        return vo;
    }

    public void fillDate(BidDocumentUploadDTO dto, BidDocumentUpload entity) throws ParseException {
        if (StringUtils.hasText(dto.getKbsj())) {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
            entity.setKbsj(sdf.parse(dto.getKbsj()));
        }
        if (StringUtils.hasText(dto.getSsrq())) {
            entity.setSsrq(LocalDateTime.parse(dto.getSsrq()));
        }
        if (StringUtils.hasText(dto.getShrq())) {
            entity.setShrq(LocalDateTime.parse(dto.getShrq()));
        }
    }

    private Date parseDate(String dateStr) {
        if (!StringUtils.hasText(dateStr)) {
            return null;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
            return sdf.parse(dateStr);
        } catch (ParseException e) {
            return null;
        }
    }

    @Override
    public void updateState(AuditParam param, String flowcode, Integer shzt, Integer ashjd, Integer axshjd) {
        BidDocumentUpload entity = this.getOne(new LambdaQueryWrapper<BidDocumentUpload>()
                .eq(BidDocumentUpload::getDjbh, param.getBillNo()));
        if (entity == null) {
            throw new RuntimeException("招标文件上传单据不存在");
        }
        entity.setShzt(shzt);
        entity.setCurrentShjd(ashjd);
        entity.setNextShjd(axshjd);
        entity.setFlowCode(flowcode);
        entity.setUpdateBy(LoginInfo.getCurEmployeeCode());

        if (StringUtils.hasText(param.getCzmc())) {
            switch (param.getCzmc()) {
                case "提交":
                    entity.setSsrid(LoginInfo.getCurEmployeeCode());
                    entity.setSsrmc(LoginInfo.getCurrEmployeeName());
                    entity.setSsrq(LocalDateTime.now());
                    break;
                case "审核":
                    entity.setShrid(LoginInfo.getCurEmployeeCode());
                    entity.setShrmc(LoginInfo.getCurrEmployeeName());
                    entity.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        this.updateById(entity);
    }

    @Override
    public Object getByIdOrBh(Long id, String bh) {
        if (id != null) {
            return this.getById(id);
        }
        if (StringUtils.hasText(bh)) {
            return this.getOne(new LambdaQueryWrapper<BidDocumentUpload>().eq(BidDocumentUpload::getDjbh, bh));
        }
        return null;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return baseMapper.validAuditNode(mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return baseMapper.findAuditorInfo(mlid, shtj, kjnd, gsdm);
    }


    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        BidDocumentUpload entity = this.getOne(new LambdaQueryWrapper<BidDocumentUpload>()
                .eq(BidDocumentUpload::getDjbh, moduleNO));
        return entity != null ? convertToVO(entity) : null;
    }
}


