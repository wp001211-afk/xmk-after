package com.gg.grp.openDataRest.common.bean;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * @author 2017
 * @since Created in 2023-12-28 10:18:23
 */
@Data
@Schema( description= "认证Token响应结果对象")
public class AccessTokenResponse implements Serializable {

    @Schema(description = "状态码", title = "success:代表请求响应成功，其他则为请求失败")
    private String status;

    @Schema(description = "认证Token对应的json字符串")
    private String token;

    @Schema(description = "认证Token有效时间", title = "时间单位为秒，默认有效时常为2小时")
    private String tokenExpiryTime;

    @Schema(description = "认证Token值")
    private String accessToken;

    @Schema(description = "缓存Token有效时长", title = "默认缓存有效时间为1.5小时")
    private Long expireTime = 5400L;

    @Schema(description= "上次刷新时间", title = "时间戳")
    private Long lastRefreshTime;

    /**
     * 校验Token是否在有效时间范围内
     */
    public boolean checkTokenTime() {
        if (this.lastRefreshTime != null) {
            long currentTime = System.currentTimeMillis();
            long intervalTime = currentTime - this.lastRefreshTime;
            return (this.expireTime * 1000) >= intervalTime;
        }
        return false;
    }

}
