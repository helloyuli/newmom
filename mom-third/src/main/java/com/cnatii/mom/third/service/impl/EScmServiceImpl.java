package com.cnatii.mom.third.service.impl;

import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.cnatii.mom.common.core.exception.FeignCatchException;
import com.cnatii.mom.common.core.utils.HttpApiUtil;
import com.cnatii.mom.common.enums.third.ThirdApiCode;
import com.cnatii.mom.common.enums.third.ThirdAppId;
import com.cnatii.mom.common.log.dto.ThirdApiLogEntity;
import com.cnatii.mom.common.log.service.EsThirdApiLogService;
import com.cnatii.mom.common.third.dto.escm.*;
import com.cnatii.mom.third.biz.ThirdSystemIntegratorBiz;
import com.cnatii.mom.third.entity.ThirdSystemIntegrator;
import com.cnatii.mom.third.service.EScmService;
import com.cnatii.mom.third.thirdparty.ApiFlagConstant;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-22
 */
@Service
@Slf4j
public class EScmServiceImpl implements EScmService {

    private static final String SUCCESS_KEY = "Success";
    private static final String MSG_KEY = "Msg";
    private static final String USER_NAME = "UserName";
    private static final String USER_PASSWORD = "UserPassword";
    @Resource
    private ThirdSystemIntegratorBiz biz;
    @Resource
    private EsThirdApiLogService esThirdApiLogService;


    @Override
    public List<ThirdEScmBomDto> getBomByStyleNo(ThirdEScmQueryStyleDto queryDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETBOMSTYLENO, queryDto), new TypeReference<>() {
        });
    }

    private String getThirdEScmBomDtos(ThirdApiCode apiCode, Object queryDto) {
        String json;
        String envUrl;
        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.ESCM_FLAG)
                .setServerName(apiCode.name())
                .setMethod(apiCode.getCode());

        ThirdSystemIntegrator systemIntegrator = biz.queryByAppId(ThirdAppId.ESCM, null);
        try {
            envUrl = systemIntegrator.getAppHost() + apiCode.getCode();
            Map<String, String> headers = new HashMap<>();
            headers.put(USER_NAME, systemIntegrator.getAppKey());
            headers.put(USER_PASSWORD, systemIntegrator.getAppSecret());

            String param = JSON.toJSONString(queryDto);

            thirdApiLogEntity.setUrl(envUrl);
            thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage(param);

            HttpResponse httpResponse = HttpApiUtil.postBody(envUrl, param, headers);
            if (httpResponse.isOk()) {
                log.info(httpResponse.body());
            } else {
                log.error("获取款式{}信息失败", apiCode.getValue());
                throw new FeignCatchException("escm 获取" + apiCode.getValue() + "异常,网络请求失败");
            }
            String body = httpResponse.body();
            JSONArray objects = JSON.parseArray(body);

            JSONObject jsonObject = ((com.alibaba.fastjson.JSONObject) objects.get(0));
            boolean success = jsonObject.getBooleanValue(SUCCESS_KEY);

            if (success) {
                json = jsonObject.getString(MSG_KEY);
                thirdApiLogEntity.setResponseMessage(body);
                esThirdApiLogService.infoLog(thirdApiLogEntity);
            } else {
                String message = jsonObject.getString(MSG_KEY);
                if (!message.contains("没有查询到对应的数据")) {
                    log.error("escm 获取{}异常:{}", apiCode.getValue(), message);
                }
                thirdApiLogEntity.setMessage(message);
                esThirdApiLogService.errorLog(thirdApiLogEntity);
                throw new FeignCatchException("escm 获取" + apiCode.getValue() + "异常:" + message);
            }
        } catch (Exception e) {
            if (e instanceof FeignCatchException) {
                throw e;
            }
            log.error("escm 获取{}异常，参数:{}", apiCode.getValue(), JSON.toJSONString(queryDto), e);
            thirdApiLogEntity.setMessage(e.getMessage());
            esThirdApiLogService.errorLog(thirdApiLogEntity);
            throw new FeignCatchException("escm 获取" + apiCode.getValue() + "异常");
        }


        return json;
    }

    @Override
    public List<ThirdEScmSizeDto> getSizeInfo(ThirdEScmQueryStyleDto queryDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETSIZEINFO, queryDto), new TypeReference<>() {
        });
    }

    @Override
    public List<ThirdEScmOrderDto> getOrderInfo(ThirdEScmQueryOrderDto queryDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETORDERINFO, queryDto), new TypeReference<>() {
        });
    }

    @Override
    public List<ThirdEScmAccessoriesDto> getAccessoriesInfo(ThirdEScmQueryMaterialDto queryDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETACCESSORIESINFO, queryDto), new TypeReference<>() {
        });
    }

    @Override
    public List<ThirdEScmFabricDto> getFabricInfo(ThirdEScmQueryMaterialDto queryDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETFABRICINFO, queryDto), new TypeReference<>() {
        });
    }


    @Override
    public List<ThirdEScmModelDetailSizeDto> getModelDetailSize(ThirdEScmQueryDetailSizeDto queryDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETYYGLQDCPYY, queryDto), new TypeReference<>() {
        });
    }

    @Override
    public List<ThirdEScmModelFabricProgressDto> getModelFabricProgress(ThirdEScmQueryDetailSizeDto queryDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETKFJDCPML, queryDto), new TypeReference<>() {
        });
    }


    /**
     * 获取安踏统筹进度跟踪
     * GetTCGDJD_CPML
     *
     */
    @Override
    public List<ThirdEScmAntaModelFabricProgressDto> getAntaModelFabricProgress(ThirdEScmQueryDetailSizeDto queryDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETTCGDJDCPML, queryDto), new TypeReference<>() {
        });
    }

    /**
     * 获取款式复版
     *
     */
    @Override
    public List<ThirdEScmModelRepeatProgressDto> getModelRepeatProgress(ThirdEScmQueryStyleRepeatDto styleRepeatDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETYYFBJDCPYY, styleRepeatDto), new TypeReference<>() {
        });
    }

    /**
     * 获取订单Fob
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdEScmFobDto }>
     */
    @Override
    public List<ThirdEScmFobDto> getOrderFob(ThirdEScmQueryOrderDto queryDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETCONTRACTFOB, queryDto), new TypeReference<>() {
        });
    }

    @Override
    public List<ThirdEScmModelAccessoriesProgressDto> getModelAccessoriesProgress(ThirdEScmQueryDetailSizeDto queryDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETKJDCPFL, queryDto), new TypeReference<>() {
        });
    }

    @Override
    public List<ThirdEscmBulkGarmentProgressDetailsDto> getBulkGarmentProgressDetails(ThirdEscmBulkGarmentProgressDetailQueryDto queryDto) {
        return JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GETDHJD_CP_DETAIL, queryDto), new TypeReference<>() {
        });
    }


    @Override
    public List<ThirdEScmCraftReviewDto> getCraftReview(ThirdEScmCraftReviewQueryDto queryDto){
        List<ThirdEScmCraftReviewDto> list = JSON.parseObject(getThirdEScmBomDtos(ThirdApiCode.GET_CRAFT_REVIE, queryDto), new TypeReference<>() {
        });
        return list;
    }

}
