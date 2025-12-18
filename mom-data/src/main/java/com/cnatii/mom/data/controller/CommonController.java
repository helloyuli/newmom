package com.cnatii.mom.data.controller;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.result.EnumModel;
import com.cnatii.mom.common.enums.result.EnumParam;
import com.cnatii.mom.common.enums.util.EnumUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 公用控制器
 *
 * @author WangY
 * @date 2023/09/13
 */
@RestController
@Slf4j
@RequestMapping("/common")
@Tag(name = "公共接口")
public class CommonController {


    /**
     * 提供给前端的公共方法，转换key值
     *
     * @param idStr id str
     * @return {@link RestResult}<{@link Object}>
     */
    @PostMapping("/convertParentId")
    @Operation(summary = "供前端使用，id转换为parentId")
    public RestResult<Object> convertParentId(@RequestBody String idStr) {
        log.info("CommonController#convertParentId,请求参数信息为idStr:{}", JsonUtils.toJsonString(idStr));
        JSONObject entries = JSONUtil.parseObj(idStr);
        JSONObject obj = JSONUtil.createObj();
        obj.set("parentId", entries.get("id"));
        return RestResult.success(obj);
    }

    /**
     * 获取单个枚举
     *
     * @param enumParam 枚举参数
     * @return {@link RestResult}<{@link List}<{@link EnumModel}>>
     */
    @Operation(summary = "获取下拉信息(单个)")
    @PostMapping("/getCommonByName")
    public RestResult<List<EnumModel>> getCommonByName(@RequestBody EnumParam enumParam) {
        return RestResult.success(EnumUtil.getByName(enumParam));
    }

    /**
     * 获取多个枚举
     *
     * @param enumList 枚举列表
     * @return {@link RestResult}<{@link Map}<{@link String}, {@link List}<{@link EnumModel}>>>
     */
    @Operation(summary = "获取下拉信息(多个)")
    @PostMapping("/getCommonListByName")
    public RestResult<Map<String, List<EnumModel>>> getCommonListByName(@RequestBody List<EnumParam> enumList) {
        return RestResult.success(EnumUtil.getListByName(enumList));
    }
}
