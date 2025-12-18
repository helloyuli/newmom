package com.cnatii.mom.hanger.api;

import cn.hutool.http.HttpResponse;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.ResultCode;
import com.cnatii.mom.common.core.utils.HttpApiUtil;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.hanger.UrlConstant;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * MES-API对接
 *
 * @author admin
 */
@RequiredArgsConstructor
@Slf4j
@Component
public class MesApi {

    @Value("${mes.api-url}")
    private String apiUrl;


    /**
     * 获取用户信息
     *
     * @param tenantId
     * @param presentNum
     * @return
     */
    public AccountUserViewDto getUserInfo(String tenantId, String presentNum) {
        String url = apiUrl + UrlConstant.MES_QUERY_USER_INFO + tenantId + "/" + presentNum;
        HttpResponse httpResponse = HttpApiUtil.get(url, null);
        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }
        String body = httpResponse.body();
        RestResult result = JsonUtils.parseObject(body, RestResult.class);
        if (!Objects.isNull(result) && result.getCode() == ResultCode.SUCCESS.getValue()) {
            return JsonUtils.parseObject(JsonUtils.toJsonString(result.getBody()), AccountUserViewDto.class);
        } else {
            return null;
        }
    }

    /**
     * 根据条件查询菜单信息
     *
     * @param paramMap
     * @return accountMenuQueryDto
     */
    public AccountMenuViewDto queryAccountMenu(Map<String, Object> paramMap) {
        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_MENU_INFO;

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseObject(JsonUtils.toJsonString(result.getBody()), AccountMenuViewDto.class);
        } else {
            return null;
        }
    }

    /**
     * 根据条件查询部门信息
     *
     * @param deptId
     * @return AccountDeptViewDto
     */
    public AccountDeptViewDto queryDeptById(String deptId) {
        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_DEPT_INFO + deptId;

        // 2.get请求查询信息
        HttpResponse httpResponse = HttpApiUtil.get(url, null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseObject(JsonUtils.toJsonString(result.getBody()), AccountDeptViewDto.class);
        } else {
            return null;
        }
    }

    /**
     * 根据ID查询疵点信息
     *
     * @param id
     * @return QualityTestProjectViewDto
     */
    public QualityTestProjectViewDto queryQualityTestProjectById(String id) {
        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_QUALITYTESTPROJECT_INFO + id;

        // 2.get请求查询信息
        HttpResponse httpResponse = HttpApiUtil.get(url, null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseObject(JsonUtils.toJsonString(result.getBody()), QualityTestProjectViewDto.class);
        } else {
            return null;
        }
    }

    /**
     * 获取款式下配置的工序(拼装过数据的)远程调用
     *
     * @param paramMap
     * @return ModelProcessLibViewDto
     */
    public List<ModelProcessLibViewDto> queryProcessLibAllList(Map<String, Object> paramMap) {
        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_PROCESSLIB_INFO;

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), ModelProcessLibViewDto.class);
        } else {
            return null;
        }
    }

    /**
     * 查询款式工序分析第二阶段的工序详情
     *
     * @param paramMap 参数映射
     * @return {@link List}<{@link ModelAnalysisViewDto}>
     */
    public List<ModelAnalysisProcessViewDto> queryAnalysisProcess(Map<String, Object> paramMap) {
        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_ANALYSIS_PROCESS_INFO;

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), ModelAnalysisProcessViewDto.class);
        } else {
            return null;
        }
    }

    /**
     * 查询所有款式远程调用
     *
     * @param paramMap
     * @return ModelViewDto
     */
    public List<ModelViewDto> queryAllModelList(Map<String, Object> paramMap) {
        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_MODEL_INFO;

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), ModelViewDto.class);
        } else {
            return null;
        }
    }

    /**
     * 根据ID查询款式信息
     *
     * @param id
     * @return ModelViewDto
     */
    public ModelViewDto queryModelById(String id) {
        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_MODEL_ID_INFO + id;

        // 2.get请求查询信息
        HttpResponse httpResponse = HttpApiUtil.get(url, null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return new ModelViewDto();
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseObject(JsonUtils.toJsonString(result.getBody()), ModelViewDto.class);
        } else {
            return new ModelViewDto();
        }
    }

    /**
     * 根据条件查询款式基础信息-关联色域列表
     *
     * @param paramMap
     * @return ModelViewDto
     */
    public List<ModelColourGroupViewDto> queryColourGroupList(Map<String, Object> paramMap) {
        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_MODEL_COLOUR_INFO;

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), ModelColourGroupViewDto.class);
        } else {
            return null;
        }
    }

    /**
     * 根据用户ID集合查询用户信息
     *
     * @param paramMap
     * @return ModelViewDto
     */
    public List<AccountUserViewDto> getAccountUserAllInfo(Map<String, Object> paramMap) {
        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_USER_ALL_INFO;

        if (!paramMap.containsKey("idList")) {
            return null;
        }

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap.get("idList")), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), AccountUserViewDto.class);
        } else {
            return null;
        }
    }

    /**
     * 根据条件查询字典信息
     *
     * @param paramMap
     * @return DataDictionaryDetailViewDto
     */
    public DataDictionaryDetailViewDto queryDictionDetailByModel(Map<String, Object> paramMap) {
        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_DATA_DICTION_INFO;

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseObject(JsonUtils.toJsonString(result.getBody()), DataDictionaryDetailViewDto.class);
        } else {
            return null;
        }
    }

    /**
     * 根据ID查询款式信息
     *
     * @param id
     * @return ModelViewDto
     */
    public DataDeviceTypeViewDto queryDeviceTypeById(String id) {
        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_DATA_DEVICE_TYPE_INFO + id;

        // 2.get请求查询信息
        HttpResponse httpResponse = HttpApiUtil.get(url, null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return new DataDeviceTypeViewDto();
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseObject(JsonUtils.toJsonString(result.getBody()), DataDeviceTypeViewDto.class);
        } else {
            return new DataDeviceTypeViewDto();
        }
    }

    public List<QualityTestProjectViewDto> queryQualityTestProjectByIdList(List<String> list) {

        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_QUALITYTESTPROJECT_BYIDLIST;

        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("idList", list);

        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), QualityTestProjectViewDto.class);
        }
        return null;
    }

    /**
     * 查询指示表单按id打印
     *
     * @param id 身份证件
     * @return {@link List }<{@link InstructFormPrintViewDto }>
     */
    public List<InstructFormPrintViewDto> queryInstructFormPrintById(String id) {

        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_INSTRUCTFORMPRINT + id;


        HttpResponse httpResponse = HttpApiUtil.get(url, null);
        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), InstructFormPrintViewDto.class);
        }
        return null;
    }

    /**
     * 根据条件查询线外报工信息
     * <p>
     * 对应mom-product服务
     * post方式
     * 返回多个实体信息
     */
    public List<ReportRecordViewDto> queryRrHttpList(Map<String, Object> paramMap) {

        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_REPORT_RECORD_INFO;

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), ReportRecordViewDto.class);
        }

        return null;
    }

    /**
     * 根据条件查询销售订单详情
     * <p>
     * 对应mom-product服务
     * post方式
     * 返回多个实体信息
     */
    public List<OrderDetailsViewDto> queryOrderHttpList(Map<String, Object> paramMap) {

        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_ORDER_DETAILS_INFO;

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
//            return JsonUtils.parseArray(httpResponse.body(), OrderDetailsViewDto.class);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), OrderDetailsViewDto.class);
        }

        return null;
    }


    /**
     * 根据条件查询班组部门日历设置表
     * <p>
     * 对应mom-product服务
     * post方式
     * 返回多个实体信息
     */
    public List<CalendarSettingDeptViewDto> queryCalendarSettingDeptList(Map<String, Object> paramMap) {

        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_CALENDAR_SETTING_DEPT_INFO;

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), CalendarSettingDeptViewDto.class);
        }

        return null;
    }


    /**
     * 根据条件查询吊挂领裁汇总信息
     * <p>
     * 对应mom-report服务
     * post方式
     * 返回多个实体信息
     */
    public List<HangerReceiveSummaryViewDto> queryHangerReceiveSummaryList(Map<String, Object> paramMap) {

        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_HANGER_RECEIVE_SUMMARY_INFO;

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), HangerReceiveSummaryViewDto.class);
        }

        return null;
    }

    /**
     * 根据吊挂领裁日志信息
     * <p>
     * 对应mom-report服务
     * post方式
     * 返回多个实体信息
     */
    public List<ReceiveLogViewDto> queryReceiveLogList(Map<String, Object> paramMap) {

        // 1.封装访问的URL地址
        String url = apiUrl + UrlConstant.MES_QUERY_RECEIVE_LOG_INFO;

        // 2.post请求查询信息
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), null);

        if (httpResponse.isOk()) {
            log.info("请求mes-api成功:{}, url:{}", httpResponse.body(), url);
        } else {
            log.error("请求mes-api失败:{}, url:{}", httpResponse.body(), url);
            return null;
        }

        // 3.处理返回实体
        RestResult result = JsonUtils.parseObject(httpResponse.body(), RestResult.class);

        if (!Objects.isNull(result) && Objects.equals(result.getCode(), ResultCode.SUCCESS.getValue())) {
            return JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody()), ReceiveLogViewDto.class);
        }

        return null;
    }
}
