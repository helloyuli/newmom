package com.cnatii.mom.data.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.result.EnumModel;
import com.cnatii.mom.common.enums.result.EnumParam;
import com.cnatii.mom.common.enums.util.EnumUtil;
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
 * app-外部通用控制器
 *
 * @author WangY
 * @date 2024/09/02
 */
@RestController
@Slf4j
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/common")
@Tag(name = "app-公共接口")
public class OutCommonController {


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
