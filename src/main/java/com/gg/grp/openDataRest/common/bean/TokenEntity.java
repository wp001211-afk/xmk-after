package com.gg.grp.openDataRest.common.bean;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * @author 2017
 * @since Created in 2023-12-28 09:42:24
 */
@Data
@Schema(description = "Token对象")
public class TokenEntity implements Serializable {

    @Schema(description = "认证Token有效时间", title = "时间单位为秒，默认有效时常为2小时")
    private String tokenExpiryTime;

    @Schema(description = "认证Token值")
    private String accessToken;

}
