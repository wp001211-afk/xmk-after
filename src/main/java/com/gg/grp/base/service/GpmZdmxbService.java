package com.gg.grp.base.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.base.model.pojo.GpmZdmxb;
import com.gg.grp.base.model.vo.GpmZdmxbVO;

import java.util.List;

public interface GpmZdmxbService extends IService<GpmZdmxb> {

    List<GpmZdmxbVO> getZcflByZdmxb();

    List<GpmZdmxbVO> getKpflByZdmxb();

    List<GpmZdmxbVO> getZcdlByZdmxb();
}