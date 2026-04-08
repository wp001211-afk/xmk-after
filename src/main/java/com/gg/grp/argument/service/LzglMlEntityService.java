package com.gg.grp.argument.service;

import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.model.LzglMlEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.argument.vo.LzglMlVO;

/**
* @author 123
* @description 针对表【LZGL_ML(项目论证管理目录表)】的数据库操作Service
* @createDate 2025-11-28 10:25:28
*/
public interface LzglMlEntityService extends IService<LzglMlEntity> {


    LzglMlDTO saveOne(LzglMlDTO lzglMlDTO, String mlid, String djbh,String lzfs,Integer djlx);

    LzglMlDTO updateOne(LzglMlDTO lzglMlDTO, String mlid, String djbh);
    LzglMlDTO findByDjbh( String djbh);

    void del(String djbh);


     String selectMaxDjbh(StringBuilder bef);

     String selectMaxMlid();

}
