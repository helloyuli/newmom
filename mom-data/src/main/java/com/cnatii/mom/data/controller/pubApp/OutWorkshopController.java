package com.cnatii.mom.data.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.data.mapper.WorkshopMapper;
import com.cnatii.mom.data.service.WorkshopService;
import com.cnatii.mom.data.vo.output.WorkshopGetVo;
import com.cnatii.mom.data.vo.query.WorkshopQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 工段表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/workshop")
@Tag(name = "APP-工段表")
public class OutWorkshopController {

    private final WorkshopService service;

    @Autowired(required = false)
    public OutWorkshopController(WorkshopService service) {
        this.service = service;
    }


    /**
     * 查询工段表列表（不分页）
     *
     * @param queryWorkshopVo 查询工段表vo
     * @return 工段表列表
     */
    @PostMapping({"/queryList"})
    @Operation(summary = "根据条件查询工段表列表")
    public RestResult<List<WorkshopGetVo>> queryList(@RequestBody @Valid WorkshopQueryVo queryWorkshopVo) {
        //1、信息转换处理
        DataWorkshopQueryDto queryWorkshopDto = WorkshopMapper.INSTANCE.queryVo2Dto(queryWorkshopVo);
        queryWorkshopDto.setSortColumn("+sort");

        //3、查询处理
        List<DataWorkshopViewDto> viewDtoList = service.queryList(queryWorkshopDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WorkshopGetVo> getVoList = WorkshopMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
