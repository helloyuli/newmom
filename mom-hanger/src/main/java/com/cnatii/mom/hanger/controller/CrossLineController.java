package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.HangerCrossLineAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCrossLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCrossLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCrossLineViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.hanger.biz.CrossLineBiz;
import com.cnatii.mom.hanger.entity.CrossLine;
import com.cnatii.mom.hanger.mapper.CrossLineMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.CrossLineService;
import com.cnatii.mom.hanger.vo.input.CrossLinePostVo;
import com.cnatii.mom.hanger.vo.input.CrossLinePutVo;
import com.cnatii.mom.hanger.vo.output.CrossLineGetVo;
import com.cnatii.mom.hanger.vo.query.CrossLineQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 吊挂跨线配置 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/cross-line")
@Tag(name = "吊挂跨线配置")
public class CrossLineController {

    private final CrossLineBiz biz;
    private final CrossLineService service;

    @Autowired(required = false)
    public CrossLineController(CrossLineBiz biz, CrossLineService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成吊挂跨线配置
     *
     * @param postCrossLineVo 生成吊挂跨线配置vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂跨线配置")
    public RestResult<String> add(@RequestBody @Valid CrossLinePostVo postCrossLineVo) {
        log.info("CrossLineController#add,请求参数信息为postCrossLineVo:{}", JsonUtils.toJsonString(postCrossLineVo));



        // 2、新增处理
        HangerCrossLineAddDto addDto = CrossLineMapper.INSTANCE.postVo2Dto(postCrossLineVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新吊挂跨线配置
     *
     * @param putCrossLineVo 更新吊挂跨线配置vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新吊挂跨线配置")
    public RestResult<String> update(@RequestBody @Valid CrossLinePutVo putCrossLineVo) {
        log.info("CrossLineController#update,请求参数信息为putCrossLineVo:{}", JsonUtils.toJsonString(putCrossLineVo));

        // 2、更新处理
        HangerCrossLineModifyDto modifyDto = CrossLineMapper.INSTANCE.putVo2Dto(putCrossLineVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除吊挂跨线配置
     *
     * @param id 吊挂跨线配置Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除吊挂跨线配置")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("CrossLineController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询吊挂跨线配置列表
     *
     * @param queryCrossLineVo 查询吊挂跨线配置vo
     * @return 吊挂跨线配置列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂跨线配置列表")
    public RestResult<List<CrossLineGetVo>> queryPage(@RequestBody @Valid CrossLineQueryVo queryCrossLineVo) {
        log.info("CrossLineController#queryPage,请求参数信息为queryCrossLineVo:{}", JsonUtils.toJsonString(queryCrossLineVo));

        //1、信息转换处理
        HangerCrossLineQueryDto queryCrossLineDto = CrossLineMapper.INSTANCE.queryVo2Dto(queryCrossLineVo);

        //2、校验租户

        //3、查询处理
        PageInfo<HangerCrossLineViewDto> pageInfo = service.queryCrossLinePage(queryCrossLineDto);

        List<CrossLineGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CrossLineMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询吊挂跨线配置详情
     *
     * @param id 吊挂跨线配置ID
     * @return 吊挂跨线配置信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂跨线配置ID查询吊挂跨线配置详情")
    public RestResult<CrossLineGetVo> queryById(@PathVariable String id) {
        log.info("CrossLineController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        CrossLine viewCrossLineDto = biz.queryById(id);
        if (viewCrossLineDto == null) {
            return RestResult.success(null);
        }

        CrossLineGetVo getCrossLineVo = CrossLineMapper.INSTANCE.entity2Vo(viewCrossLineDto);
        return RestResult.success(getCrossLineVo);
    }

}
