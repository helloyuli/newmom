package com.cnatii.mom.hanger.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.OverhaulStatisticsAddDto;
import com.cnatii.mom.hanger.biz.OverhaulStatisticsBiz;
import com.cnatii.mom.hanger.mapper.OverhaulStatisticsMapper;
import com.cnatii.mom.hanger.service.OverhaulStatisticsService;
import com.cnatii.mom.hanger.vo.input.OverhaulStatisticsPostVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 大修统计控制器
 *
 * @author WangY
 * @date 2024/08/20
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE +"/overhaulStatistics")
@Tag(name = "APP-吊挂返修处理统计表")
public class OutOverhaulStatisticsController {


    @Resource
    private OverhaulStatisticsBiz biz;

    @Resource
    private OverhaulStatisticsService service;

    /**
     * 生成吊挂返修处理统计表
     *
     * @param postOverhaulStatisticsVo 生成吊挂返修处理统计表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂返修处理统计表")
    public RestResult<String> add(@RequestBody @Valid OverhaulStatisticsPostVo postOverhaulStatisticsVo) {
        // 1、新增处理
        OverhaulStatisticsAddDto addDto = OverhaulStatisticsMapper.INSTANCE.postVo2Dto(postOverhaulStatisticsVo);
        service.create(addDto);
        return RestResult.success("新增成功");
    }

}
