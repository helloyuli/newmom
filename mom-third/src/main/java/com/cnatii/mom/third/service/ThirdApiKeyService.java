package com.cnatii.mom.third.service;

import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.third.dto.add.ThirdApiKeyAddDto;
import com.cnatii.mom.common.third.dto.modify.ThirdApiKeyModifyDto;
import com.cnatii.mom.common.third.dto.query.ThirdApiKeyQueryDto;
import com.cnatii.mom.common.third.dto.view.ThirdApiKeyViewDto;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 三方API密钥表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
public interface ThirdApiKeyService {

    /**
     * 创建API key
     *
     * @param addDto 添加dto
     * @return {@link JSONObject }
     */
    JSONObject create(ThirdApiKeyAddDto addDto);


    /**
     * 更新
     *
     * @param modifyDto 修改数据
     */
    void update(ThirdApiKeyModifyDto modifyDto);


    /**
     * 检查api密钥
     *
     * @param appId     应用程序id
     * @param timestamp 时间戳
     * @param md5Str    md5-str
     * @return {@link Integer }
     */
    Boolean checkApiKey(String appId, String timestamp, String md5Str);


    /**
     * 查询页面
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ThirdApiKeyViewDto }>
     */
    PageInfo<ThirdApiKeyViewDto> queryPage(ThirdApiKeyQueryDto queryDto);
}
