package com.cnatii.mom.product.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.add.AnalysisProcessDraftsAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.query.AnalysisProcessDraftsQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.AnalysisProcessDraftsViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.product.mapper.AnalysisProcessDraftsMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisProcessMapper;
import com.cnatii.mom.product.service.AnalysisProcessDraftsService;
import com.cnatii.mom.product.service.ModelAnalysisProcessService;
import com.cnatii.mom.product.vo.input.AnalysisProcessDraftsPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisPostVo;
import com.cnatii.mom.product.vo.output.AnalysisProcessDraftsGetVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessGetVo;
import com.cnatii.mom.product.vo.query.AnalysisProcessDraftsQueryVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisProcessQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * APP-款式工序分析工序控制器
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE +"/modelAnalysisProcess")
@Tag(name = "APP-款式工序分析工序控制器")
public class OutModelAnalysisProcessController {

    @Resource
    private ModelAnalysisProcessService service;

    @Resource
    private AnalysisProcessDraftsService draftsService;

    /**
     * 配套工序维护
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/mobileAddProcess")
    @Operation(summary = "移动端添加工序功能")
    public RestResult<String> mobileAddProcess(@RequestBody ModelAnalysisPostVo postVo){
        ModelAnalysisAddDto modelAnalysisAddDto = ModelAnalysisMapper.INSTANCE.postVo2Dto(postVo);
        service.mobileAddProcess(modelAnalysisAddDto);
        return RestResult.success("添加成功");
    }


    /**
     * 工序维护查询(已确认)
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link ModelAnalysisProcessGetVo }>
     */
    @PostMapping("/queryProcessList")
    @Operation(summary = "工序维护查询(已确认)")
    public RestResult<List<ModelAnalysisProcessGetVo>> queryProcessList(@RequestBody ModelAnalysisProcessQueryVo queryVo){
        ModelAnalysisProcessQueryDto queryDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ModelAnalysisProcessViewDto> viewDtoList = service.queryProcessList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisProcessGetVo> getVoList = ModelAnalysisProcessMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 工序维护查询(待确认)
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link ModelAnalysisProcessGetVo }>
     */
    @PostMapping("/queryProcessDraftsList")
    @Operation(summary = "工序维护查询(待确认)")
    public RestResult<List<AnalysisProcessDraftsGetVo>> queryProcessDraftsList(@RequestBody AnalysisProcessDraftsQueryVo queryVo){
        AnalysisProcessDraftsQueryDto queryDto = AnalysisProcessDraftsMapper.INSTANCE.queryVo2Dto(queryVo);
        List<AnalysisProcessDraftsViewDto> viewDtoList = draftsService.queryProcessDraftsList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<AnalysisProcessDraftsGetVo> getVoList = AnalysisProcessDraftsMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    @PostMapping("/processConfirm")
    @Operation(summary = "工序维护确认")
    public RestResult<String> processConfirm(@RequestBody AnalysisProcessDraftsPostVo postVo){
        AnalysisProcessDraftsAddDto addDto = AnalysisProcessDraftsMapper.INSTANCE.postVo2Dto(postVo);
        draftsService.processConfirm(addDto);
        return RestResult.success("确认成功");
    }


    @PostMapping("/queryList")
    @Operation(summary = "款式工序法分析查询")
    public RestResult<List<ModelAnalysisProcessGetVo>> queryList(@RequestBody ModelAnalysisProcessQueryVo queryVo){
        ModelAnalysisProcessQueryDto queryDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryVo);
        if (StrUtil.isBlank(queryDto.getArticleNo())) {
            return RestResult.success(null);
        }
        List<ModelAnalysisProcessViewDto> viewDtoList = service.queryList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        // 根据工序id去重
        List<ModelAnalysisProcessGetVo> getVoList = new ArrayList<>();
        viewDtoList.stream().collect(Collectors.groupingBy(s -> s.getProcessId() + s.getModelId())).forEach((k, v) -> {
            getVoList.add(ModelAnalysisProcessMapper.INSTANCE.viewDtoList2Vo(v).get(0));
        });
//        List<ModelAnalysisProcessGetVo> getVoList = ModelAnalysisProcessMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }
}
