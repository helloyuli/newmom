package com.cnatii.mom.lower.remote;


import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageViewDto;
import com.cnatii.mom.lower.service.LowerCodePageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 低码模块页面数据feign控制器
 *
 * @author WangY
 * @date 2023/09/11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/remote/codePage")
@Tag(name = "页面feign控制器")
public class LowerCodePageRemote {

    private final LowerCodePageService service;

    @Autowired
    public LowerCodePageRemote(LowerCodePageService service) {
        this.service = service;
    }

    /**
     * 查询页面列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageViewDto}>
     */
    @PostMapping("/queryListHasSon")
    @Operation(summary = "列表查询页面信息")
    public List<LowerCodePageViewDto> queryPageList(@RequestBody LowerCodePageQueryDto queryDto) {
        log.info("LowerCodePageRemote#queryPageList,请求参数信息为postLowerCodePageVo:{}", JsonUtils.toJsonString(queryDto));
        return service.queryPageHasSonList(queryDto);
    }

    /**
     * 查询页面列表，并返回按钮层级信息
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageViewDto}>
     */
    @PostMapping(value = "/query/button")
    public List<LowerCodePageViewDto> queryPageButtonList(@RequestBody LowerCodePageQueryDto queryDto) {
        return service.queryPageButtonList(queryDto);
    }


}
