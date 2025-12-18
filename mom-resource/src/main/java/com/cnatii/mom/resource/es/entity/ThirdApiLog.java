package com.cnatii.mom.resource.es.entity;

import lombok.Data;
import org.dromara.easyes.annotation.IndexField;
import org.dromara.easyes.annotation.IndexId;
import org.dromara.easyes.annotation.IndexName;
import org.dromara.easyes.annotation.rely.IdType;

import java.time.LocalDateTime;

/**
 * 请求三方接口log
 *
 * @author liyang
 * @date 2021-05-16
 */
@Data
@IndexName(value = "third_api_log")
public class ThirdApiLog {

    /**
     * es中的唯一id,如果你想自定义es中的id为你提供的id,比如MySQL中的id,请将注解中的type指定为customize,如此id便支持任意数据类型)
     * 同裁剪包次打印主键
     */
    @IndexId(type = IdType.UUID)
    private String id;

    /**
     * 第三方供应商类型: ina:衣拿
     */
    @IndexField(value = "third_supply")
    private String thirdSupply;

    /**
     * 文档内容,指定了类型及存储/查询分词器
     */
    /**
     * 请求方式
     */
    @IndexField(value = "request_method")
    private String requestMethod;


    /**
     * 请求url
     */
    @IndexField(value = "request_url")
    private String requestUrl;

    /**
     * 操作地址
     */
    @IndexField(value = "request_ip")
    private String requestIp;


    /**
     * 请求头
     */
    @IndexField(value = "header_params")
    private String headerParams;

    /**
     * 请求参数
     */
    @IndexField(value = "query_params")
    private String queryParams;

    /**
     * 返回参数
     */
    @IndexField(value = "result_params")
    private String resultParams;

    /**
     * 操作状态（0正常 1异常）
     */
    @IndexField(value = "status")
    private Integer status;

    /**
     * 错误消息
     */
    @IndexField(value = "error_msg")
    private String errorMsg;


    /**
     * 操作时间
     */
    @IndexField(value = "create_time")
    private LocalDateTime createTime;

    /**
     * 消耗时间
     */
    @IndexField(value = "cost_time")
    private Long costTime;

    /**
     * 请求流水号
     */
    @IndexField(value = "seq")
    private String seq;


}
