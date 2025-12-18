package com.cnatii.mom.common.resource.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 请求衣拿接口log ina_api_log
 *
 * @author liyang
 * @date 2021-05-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdApiLogAddDto implements Serializable {


    private String id;

    /**
     * 第三方供应商类型: ina:衣拿
     */
    private String thirdSupply;

    /**
     * 请求方式
     */
    private String requestMethod;

    /**
     * 请求url
     */
    private String requestUrl;

    /**
     * 操作地址
     */
    private String requestIp;


    /**
     * 请求头
     */
    private String headerParams;

    /**
     * 请求参数
     */
    private String queryParams;

    /**
     * 返回参数
     */
    private String resultParams;

    /**
     * 操作状态（0正常 1异常）
     */
    private Integer status;

    /**
     * 错误消息
     */
    private String errorMsg;

    /**
     * 操作时间
     */
    private LocalDateTime createTime;

    /**
     * 消耗时间
     */
    private Long costTime;

    /**
     * 请求来源: INA:衣拿, MES:mes
     */
    private String requestSource;

    /**
     * 请求流水号
     */
    private String seq;

}
