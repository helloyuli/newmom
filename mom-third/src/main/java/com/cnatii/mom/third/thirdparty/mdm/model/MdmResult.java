package com.cnatii.mom.third.thirdparty.mdm.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * The type Mdm result.
 *
 * @className: MdmResult
 * @description:
 * @author: qiuguochao
 * @date: 2023 /3/2
 */
@Data
public class MdmResult {

    /**
     * The constant SUCCESS_CODE.
     */
    public static final long SUCCESS_CODE = 0;

    /**
     * The constant FAIL_SUCCESS_CODE.
     */
    public static final long FAIL_SUCCESS_CODE = 1;

    private static final String RESULT_MSG = "成功";

    /**
     * Instantiates a new Mdm result.
     */
    public MdmResult() {
        this.setSynStatus(SUCCESS_CODE);
        this.setSynResult(RESULT_MSG);
    }

    /**
     * 数据唯一标识
     */
    @JsonProperty("UUID")
    private String uuid;

    /**
     * 0（成功）或者1（失败）
     */
    @JsonProperty("SYNSTATUS")
    private long synStatus;

    /**
     * 成功或者失败原因
     */
    @JsonProperty("SYNRESULT")
    private String synResult;

    /**
     * 主编码
     */
    @JsonProperty("CODE")
    private String code;

}
