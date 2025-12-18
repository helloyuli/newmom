package com.cnatii.mom.third.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.third.service.ThirdApiKeyService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 共同逻辑
 *
 * @author WangY
 * @date 2025/01/13
 */
@Component
public class CommonLogic {

    @Resource
    private ThirdApiKeyService thirdApiKeyService;

    @Resource
    private DataCustomerClient dataCustomerClient;


    /**
     * 验签
     *
     * @param request 请求
     * @return boolean
     */
    public boolean checkSign(HttpServletRequest request) {
        String appId = request.getHeader("appId");
        String timestamp = request.getHeader("timestamp");
        String md5Str = request.getHeader("apiSign");
        if (!thirdApiKeyService.checkApiKey(appId, timestamp, md5Str)) {
            return true;
        }
        return false;
    }

    /**
     * 供应商验证
     *
     * @param request 请求
     * @return boolean
     */
    public Boolean supplierVerify(HttpServletRequest request) {
        String appId = request.getHeader("appId");
        List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().appId(appId).build());
        if (CollUtil.isEmpty(dataCustomerViewDtos)){
            return true;
        }
        return false;
    }

}
