package com.cnatii.mom.third.service.impl;


import cn.hutool.core.codec.Base64;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.third.dto.add.ThirdApiKeyAddDto;
import com.cnatii.mom.common.third.dto.modify.ThirdApiKeyModifyDto;
import com.cnatii.mom.common.third.dto.query.ThirdApiKeyQueryDto;
import com.cnatii.mom.common.third.dto.view.ThirdApiKeyViewDto;
import com.cnatii.mom.third.biz.ThirdApiKeyBiz;
import com.cnatii.mom.third.entity.ThirdApiKey;
import com.cnatii.mom.third.service.ThirdApiKeyService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 三方API密钥表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@Service
public class ThirdApiKeyServiceImpl implements ThirdApiKeyService {

    @Resource
    private ThirdApiKeyBiz thirdApiKeyBiz;


    /**
     * 创建API key
     *
     * @param addDto 添加dto
     * @return {@link JSONObject }
     */
    @Override
    public JSONObject create(ThirdApiKeyAddDto addDto) {
        if (StrUtil.isBlank(addDto.getAppName())) {
            throw new CheckedException("应用名称不能为空");
        }
        if (checkName(addDto.getAppName(), null)) {
            throw new CheckedException("应用名称已存在");
        }
        JSONObject returnObj = new JSONObject();
        //获取appId
        String appId = IdUtil.getSnowflakeNextIdStr();
        addDto.setAppId(appId);
        returnObj.put("appId", appId);
        //获取appSecret
        String appSecret = Base64.encode(appId);
        addDto.setAppSecret(appSecret);
        returnObj.put("appSecret", appSecret);
        if (!thirdApiKeyBiz.add(addDto)) {
            throw new CheckedException("创建失败");
        }
        return returnObj;
    }

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void update(ThirdApiKeyModifyDto modifyDto) {
        if (StrUtil.isBlank(modifyDto.getAppName())) {
            throw new CheckedException("应用名称不能为空");
        }
        if (checkName(modifyDto.getAppName(), modifyDto.getId())) {
            throw new CheckedException("应用名称已存在");
        }
        thirdApiKeyBiz.update(modifyDto);
    }

    /**
     * 检查api密钥
     *
     * @param appId     应用程序id
     * @param timestamp 时间戳
     * @param md5Str    md5-str
     * @return {@link Integer }
     */
    @Override
    public Boolean checkApiKey(String appId, String timestamp, String md5Str) {
        //通过apiId获取对应的记录
        ThirdApiKey thirdApiKey = thirdApiKeyBiz.queryByModel(ThirdApiKeyQueryDto.builder().appId(appId).build());
        if (thirdApiKey == null || BooleanEnum.NO.getIntCode().equals(thirdApiKey.getStatus())) {
            return false;
        }
        //获取加密的md5字符串
        String beforeMd5 = SecureUtil.md5(appId + thirdApiKey.getAppSecret() + timestamp);
        //比对加密字符串
        return beforeMd5.equals(md5Str);
    }

    /**
     * 查询页面
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ThirdApiKeyViewDto }>
     */
    @Override
    public PageInfo<ThirdApiKeyViewDto> queryPage(ThirdApiKeyQueryDto queryDto) {
        PageInfo<ThirdApiKeyViewDto> pageInfo = thirdApiKeyBiz.queryThirdApiKeyPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    private Boolean checkName(String name, String neId){
        List<ThirdApiKey> thirdApiKeys = thirdApiKeyBiz.queryList(ThirdApiKeyQueryDto.builder().appName(name).neId(neId).build());
        if (CollUtil.isNotEmpty(thirdApiKeys)) {
            return true;
        }
        return false;
    }


    /**
     * 初始化列表查询结果
     *
     * @param resultList 结果列表
     */
    private void initListResult(List<ThirdApiKeyViewDto> resultList) {
        if (CollUtil.isNotEmpty(resultList)) {
            for (ThirdApiKeyViewDto thirdApiKeyViewDto : resultList) {
                if (BooleanEnum.YES.getIntCode().equals(thirdApiKeyViewDto.getStatus())) {
                    thirdApiKeyViewDto.setStatusName("启用");
                } else {
                    thirdApiKeyViewDto.setStatusName("禁用");
                }
            }
        }
    }
}
