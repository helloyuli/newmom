package com.cnatii.mom.hanger.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.SizeRecordAddDto;
import com.cnatii.mom.common.hanger.dto.query.SizeRecordQueryDto;
import com.cnatii.mom.common.hanger.dto.view.SizeRecordViewDto;
import com.cnatii.mom.hanger.mapper.SizeRecordMapper;
import com.cnatii.mom.hanger.service.SizeRecordService;
import com.cnatii.mom.hanger.vo.input.SizeRecordPostVo;
import com.cnatii.mom.hanger.vo.output.SizeRecordGetVo;
import com.cnatii.mom.hanger.vo.query.SizeRecordQueryVo;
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

import java.util.List;

/**
 * app-线外质检尺码记录表
 *
 * @author WangY
 * @date 2025/03/22
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE +"/size-record")
@Tag(name = "app-线外质检尺码记录表")
public class OutSizeRecordController {

    @Resource
    private SizeRecordService service;

    /**
     * 生成线外质检尺码记录表
     *
     * @param postSizeRecordVo 生成线外质检尺码记录表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增线外质检尺码记录表")
    public RestResult<String> add(@RequestBody @Valid SizeRecordPostVo postSizeRecordVo) {
        // 1、新增处理
        SizeRecordAddDto addDto = SizeRecordMapper.INSTANCE.postVo2Dto(postSizeRecordVo);
        service.add(addDto);
        return RestResult.success("新增成功");
    }


    /**
     * 查询列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link SizeRecordGetVo }>
     */
    @PostMapping("queryList")
    @Operation(summary = "根据线外质检尺码记录表ID查询线外质检尺码记录表详情")
    public RestResult<List<SizeRecordGetVo>> queryList(@RequestBody SizeRecordQueryVo queryVo) {
        SizeRecordQueryDto queryDto = SizeRecordMapper.INSTANCE.queryVo2Dto(queryVo);
        //1、查询处理
        List<SizeRecordViewDto> viewDtoList = service.queryList(queryDto);
        if (viewDtoList == null) {
            return RestResult.success(null);
        }

        List<SizeRecordGetVo> getVoList = SizeRecordMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
