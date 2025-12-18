package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ModelDispatchHangerAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelDispatchHangerModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelDispatchHangerQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelDispatchHangerViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.biz.ModelDispatchHangerBiz;
import com.cnatii.mom.product.entity.ModelDispatchHanger;
import com.cnatii.mom.product.mapper.ModelDispatchHangerMapper;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelDispatchHangerService;
import com.cnatii.mom.product.service.ModelDispatchService;
import com.cnatii.mom.product.vo.input.ModelAnalysisPostVo;
import com.cnatii.mom.product.vo.input.ModelDispatchBatchPostVo;
import com.cnatii.mom.product.vo.input.ModelDispatchHangerPostVo;
import com.cnatii.mom.product.vo.input.ModelDispatchHangerPutVo;
import com.cnatii.mom.product.vo.output.ModelDispatchHangerGetVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.query.ModelDispatchHangerQueryVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 款式信息-车缝派工 前端控制器
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-dispatch-hanger")
@Tag(name = "款式信息-车缝派工")
public class ModelDispatchHangerController {

    private final ModelDispatchHangerBiz biz;

    @Autowired(required = false)
    public ModelDispatchHangerController(ModelDispatchHangerBiz biz) {
        this.biz = biz;
    }

    @Resource
    private ModelDispatchHangerService dispatchHangerService;

    /**
     * 分页查询款式信息-车缝派工列表
     *
     * @param queryModelVo 查询款式信息-车缝派工vo
     * @return 款式信息-车缝派工列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式信息-车缝派工列表")
    public RestResult<List<ModelGetVo>> queryPage(@RequestBody @Valid ModelQueryVo queryModelVo) {

        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);


        //3、查询处理
        PageInfo<ModelViewDto> pageInfo = dispatchHangerService.queryModelPage(queryModelDto);

        List<ModelGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    @PostMapping("/detail")
    @Operation(summary = "查询车缝派工工序详情")
    public RestResult<List<ModelDispatchHangerGetVo>> queryPageDetail(@RequestBody @Valid ModelDispatchHangerQueryVo queryModelDispatchHangerVo) {

        //1、信息转换处理
        ModelDispatchHangerQueryDto queryModelDispatchHangerDto = ModelDispatchHangerMapper.INSTANCE.queryVo2Dto(queryModelDispatchHangerVo);


        //3、查询处理
        List<ModelDispatchHangerViewDto> list = dispatchHangerService.queryDetail(queryModelDispatchHangerDto);
        if (Objects.isNull(list)) {
            return RestResult.success(null);
        }
        return RestResult.success(ModelDispatchHangerMapper.INSTANCE.viewDtoList2Vo(list));
    }

    /**
     * 生成款式信息-车缝派工
     *
     * @param vo 生成款式信息-车缝派工vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式信息-车缝派工")
    public RestResult<String> add(@RequestBody @Valid ModelDispatchBatchPostVo vo) {

        Boolean addFlg = dispatchHangerService.add(vo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 查询已派工的记录
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/queryArticleList")
    @Operation(summary = "根据条件查询已派工的记录")
    public RestResult<List<ModelDispatchHangerGetVo>> queryArticleList(@RequestBody ModelDispatchHangerQueryVo queryVo){
        ModelDispatchHangerQueryDto queryDto = ModelDispatchHangerMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ModelDispatchHangerViewDto> viewDtoList = dispatchHangerService.queryArticleList(queryDto);
        return RestResult.success(ModelDispatchHangerMapper.INSTANCE.viewDtoList2Vo(viewDtoList));
    }


    /**
     * 拷贝调度信息
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/copyDispatchHanger")
    @Operation(summary = "拷贝调度信息")
    public RestResult<List<ModelDispatchHangerGetVo>> copyDispatchHanger(@RequestBody ModelDispatchHangerPostVo postVo){
        ModelDispatchHangerAddDto addDto = ModelDispatchHangerMapper.INSTANCE.postVo2Dto(postVo);
        List<ModelDispatchHangerViewDto> viewDtoList = dispatchHangerService.copyDispatchHanger(addDto);
        return RestResult.success(ModelDispatchHangerMapper.INSTANCE.viewDtoList2Vo(viewDtoList));
    }

}
