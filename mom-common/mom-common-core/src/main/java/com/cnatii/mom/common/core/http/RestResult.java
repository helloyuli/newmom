package com.cnatii.mom.common.core.http;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

/**
 * 统一Rest响应结果
 *
 * @author linyuan
 * @version 1.0.0
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RestResult<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 2255595423912987288L;

    private Integer code;

    private String msg;

    private Timestamp timestamp;

    private Page page;

    private transient T body;

    /**
     * 用于表头数量统计使用
     */
    private transient List<TotalVO> totalList;
    /**
     * 提醒(用于工艺单提示是否合并裁剪)
     */
    private String remind;

    /**
     * error异常报错信息
     */
    private String errMsg;

    /**
     * error异常状态码
     */
    private String errCode;

    /**
     * 用于相应操作成功
     *
     * @return 成功响应
     */
    public static RestResult success() {
        return build(ResultCode.SUCCESS);
    }

    /**
     * 用于相应操作成功
     *
     * @param data 返回值
     * @param <T>  响应的数据对象类型
     * @return 成功响应
     */
    public static <T> RestResult<T> success(T data) {
        return build(ResultCode.SUCCESS, data);
    }


    public static <T> RestResult<T> success(T data,Page page,String remind) {
        return build(ResultCode.SUCCESS, data, null, null,remind);
    }


    /**
     * 用于分页数据的响应
     *
     * @param data 分页的数据列表信息
     * @param page 分页信息
     * @param <T>  响应的数据对象类型
     * @return 成功响应
     */
    public static <T> RestResult<T> success(T data, Page page) {
        return build(ResultCode.SUCCESS, data, page);
    }

    /**
     * 用于表头数据统计的响应
     *
     * @param data 分页的数据列表信息
     * @param page 分页信息
     * @param <T>  响应的数据对象类型
     * @return 成功响应
     */
    public static <T> RestResult<T> success(T data, Page page, List<TotalVO> totalNum) {
        return build(ResultCode.SUCCESS, data, page, totalNum,null);
    }

    /**
     * 用于表头数据统计的响应
     *
     * @param data 分页的数据列表信息
     * @param <T>  响应的数据对象类型
     * @return 成功响应
     */
    public static <T> RestResult<T> success(T data, List<TotalVO> totalNum) {
        return build(ResultCode.SUCCESS, data, null, totalNum,null);
    }
    /**
     * 用于响应无结果集
     *
     * @return 空结果集
     */
    @Deprecated
    public static <T> RestResult<T> nonData() {
        return build(ResultCode.NON_DATA);
    }

    /**
     * 用于相应操作失败
     *
     * @return
     */
    public static RestResult fail() {
        return build(ResultCode.FAIL);
    }

    /**
     * 用于相应操作失败
     *
     * @param data
     * @param <T>
     * @return
     */
    public static <T> RestResult<T> fail(T data) {
        return build(ResultCode.FAIL, data);
    }

    public static <T> RestResult<T> fail(String errMsg) {
        return build(ResultCode.FAIL, null, null, errMsg);
    }

    public static <T> RestResult<T> fail(String errCode, String errMsg) {
        return build(ResultCode.FAIL, null, errCode, errMsg);
    }

    public static <T> RestResult<T> fail(SampleNameValue data) {
        return build(ResultCode.FAIL, null, String.valueOf(data.getValue()), data.getName());
    }

    /**
     * 用于标记访问接口地址不存在
     *
     * @return
     */
    public static RestResult notFound() {
        return build(ResultCode.NOT_FOUND);
    }

    /**
     * 用于标记系统异常
     *
     * @return
     */
    public static RestResult error() {
        return build(ResultCode.ERROR);
    }

    /**
     * 用于标记系统异常
     *
     * @param data
     * @param <T>
     * @return
     */
    @Deprecated
    public static <T> RestResult<T> error(T data) {
        return build(ResultCode.ERROR, data);
    }

    /**
     * 用于标记系统异常
     *
     * @param errCode
     * @param errMsg
     * @param <T>
     * @return
     */
    public static <T> RestResult<T> error(String errCode, String errMsg) {
        return build(ResultCode.ERROR, null, errCode, errMsg);
    }

    public static <T> RestResult<T> error(String errMsg) {
        return build(ResultCode.ERROR, null, null, errMsg);
    }

    /**
     * 用于标记系统异常
     *
     * @param data
     * @param errMsg
     * @param <T>
     * @return
     */
    public static <T> RestResult<T> error(T data, String errCode, String errMsg) {
        return build(ResultCode.ERROR, data, errCode, errMsg);
    }

    public static <T> RestResult<T> error(BaseEnumCode baseEnumCode) {
        return build(ResultCode.ERROR, null, baseEnumCode.getErrCode(), baseEnumCode.getErrMsg());
    }

    /**
     * 用于标记入参错误
     *
     * @return
     */
    public static RestResult param() {
        return build(ResultCode.PARAM);
    }

    /**
     * 用于标记入参错误
     *
     * @param data
     * @param <T>
     * @return
     */
    public static <T> RestResult<T> param(T data) {
        return build(ResultCode.PARAM, data);
    }

    public static <T> RestResult<T> param(String errMsg) {
        return build(ResultCode.PARAM, null, null, errMsg);
    }

    /**
     * 用于标记未获得访问授权
     *
     * @return
     */
    public static RestResult auth() {
        return build(ResultCode.AUTH);
    }

    /**
     * 用于标记未获得访问授权
     *
     * @param data
     * @param <T>
     * @return
     */
    public static <T> RestResult<T> auth(T data) {
        return build(ResultCode.AUTH, data);
    }

    public static <T> RestResult<T> auth(String errMsg) {
        return build(ResultCode.AUTH, null, null, errMsg);
    }

    /**
     * 用于标记系统忙
     *
     * @return
     */
    public static RestResult busy() {
        return build(ResultCode.BUSY);
    }

    /**
     * 用于标记系统忙
     *
     * @param data
     * @param <T>
     * @return
     */
    public static <T> RestResult<T> busy(T data) {
        return build(ResultCode.BUSY, data);
    }

    /**
     * 用于标记未知错误
     *
     * @return
     */
    public static RestResult unknown() {
        return build(ResultCode.UNKNOWN);
    }

    private static <T> RestResult<T> build(ResultCode resultCode) {
        return build(resultCode, null, String.valueOf(resultCode.getValue()), resultCode.getMessage(), null, null,null);
    }

    private static <T> RestResult<T> build(ResultCode resultCode, T data) {
        return build(resultCode, data, String.valueOf(resultCode.getValue()), resultCode.getMessage(), null, null,null);
    }

    private static <T> RestResult<T> build(ResultCode resultCode, T data, String errCode, String errMsg) {
        return build(resultCode, data, errCode, errMsg, null, null,null);
    }

    private static <T> RestResult<T> build(ResultCode resultCode, T data, Page page) {
        return build(resultCode, data, String.valueOf(resultCode.getValue()), resultCode.getMessage(), page, null,null);
    }

    private static <T> RestResult<T> build(ResultCode resultCode, T data, Page page, List<TotalVO> totalNum,String remind) {
        return build(resultCode, data, String.valueOf(resultCode.getValue()), resultCode.getMessage(), page, totalNum,remind);
    }

    private static <T> RestResult<T> build(ResultCode resultCode, T data, String errCode, String errMsg, Page page, List<TotalVO> totalNum,String remind) {
        return RestResult.<T>builder()
                .code(resultCode.getValue())
                .msg(resultCode.getMessage())
                .timestamp(new Timestamp(System.currentTimeMillis()))
                .body(data)
                .errCode(errCode)
                .errMsg(errMsg)
                .page(page)
                .totalList(totalNum)
                .remind(remind)
                .build();
    }

    public Boolean isSuccess() {
        return ResultCode.SUCCESS.isEqualToVal(this.code) ? Boolean.TRUE : Boolean.FALSE;
    }
}
