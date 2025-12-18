package com.cnatii.mom.common.core.http;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 衣拿返回结果
 * @author admin
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InaResult<T> implements Serializable {

    /**
     * 成功
     */
    public static final int SUCCESS = 0;
    /**
     * 失败
     */
    public static final int FAIL = 2;

    private int code;

    private String message;

    private transient T data;

    private String seq;

    public static <T> InaResult<T> success(String seq) {
        return restResult(null, SUCCESS, "操作成功", seq);
    }

    public static <T> InaResult<T> success(String seq, T data) {
        return restResult(data, SUCCESS, "操作成功", seq);
    }

    public static <T> InaResult<T> fail(String seq, String msg) {
        return restResult(null, FAIL, msg, seq);
    }

    public static <T> InaResult<T> fail(int code, String seq, String msg) {
        return restResult(null, code, msg, seq);
    }

    private static <T> InaResult<T> restResult(T data, int code, String msg, String seq) {
        InaResult<T> r = new InaResult<>();
        r.setCode(code);
        r.setData(data);
        r.setMessage(msg);
        r.setSeq(seq);
        return r;
    }

}
