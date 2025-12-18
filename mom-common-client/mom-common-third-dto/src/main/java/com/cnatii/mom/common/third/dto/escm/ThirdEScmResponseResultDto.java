package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class ThirdEScmResponseResultDto<T> {
    @JSONField(name = "Success")
    private Boolean Success;
    @JSONField(name = "Msg")
    private T Msg;

    @JSONField(name = "Message")
    private String message;
    @JSONField(name = "Page")
    private String page;
    @JSONField(name = "PageSize")
    private String pageSize;
    @JSONField(name = "TotalPage")
    private String totalPage;
    @JSONField(name = "TotalCount")
    private String totalCount;
    @JSONField(name = "CacheKey")
    private String cacheKey;
}
