package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.HangerLineAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.view.CommonSelectDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.hanger.biz.LineBiz;
import com.cnatii.mom.hanger.biz.LineDeptBiz;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.entity.LineDept;
import com.cnatii.mom.hanger.mapper.LineDeptMapper;
import com.cnatii.mom.hanger.mapper.LineMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.LineService;
import com.cnatii.mom.hanger.vo.input.LinePostVo;
import com.cnatii.mom.hanger.vo.input.LinePutVo;
import com.cnatii.mom.hanger.vo.output.LineDeptGetVo;
import com.cnatii.mom.hanger.vo.output.LineGetVo;
import com.cnatii.mom.hanger.vo.query.LineDeptQueryVo;
import com.cnatii.mom.hanger.vo.query.LineQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 吊挂产线管理 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/line")
@Tag(name = "吊挂产线管理")
public class LineController {

    private final LineBiz biz;

    private final LineDeptBiz lineDeptBiz;
    private final LineService service;



    public LineController(LineBiz biz, LineDeptBiz lineDeptBiz, LineService service) {
        this.biz = biz;
        this.lineDeptBiz = lineDeptBiz;
        this.service = service;
    }


    /**
     * 生成吊挂产线管理
     *
     * @param postLineVo 生成吊挂产线管理vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂产线管理")
    public RestResult<String> add(@RequestBody @Valid LinePostVo postLineVo) {
        log.info("LineController#add,请求参数信息为postLineVo:{}", JsonUtils.toJsonString(postLineVo));

        // 2、新增处理
        HangerLineAddDto addDto = LineMapper.INSTANCE.postVo2Dto(postLineVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新吊挂产线管理
     *
     * @param putLineVo 更新吊挂产线管理vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新吊挂产线管理")
    public RestResult<String> update(@RequestBody @Valid LinePutVo putLineVo) {
        log.info("LineController#update,请求参数信息为putLineVo:{}", JsonUtils.toJsonString(putLineVo));


        // 2、更新处理
        HangerLineModifyDto modifyDto = LineMapper.INSTANCE.putVo2Dto(putLineVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除吊挂产线管理
     *
     * @param id 吊挂产线管理Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除吊挂产线管理")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("LineController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = service.delete(id);
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询吊挂产线管理列表
     *
     * @param queryLineVo 查询吊挂产线管理vo
     * @return 吊挂产线管理列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂产线管理列表")
    public RestResult<List<LineGetVo>> queryPage(@RequestBody @Valid LineQueryVo queryLineVo) {
        log.info("LineController#queryPage,请求参数信息为queryLineVo:{}", JsonUtils.toJsonString(queryLineVo));

        //1、信息转换处理
        HangerLineQueryDto queryLineDto = LineMapper.INSTANCE.queryVo2Dto(queryLineVo);

        //2、校验租户

        //3、查询处理
        PageInfo<HangerLineViewDto> pageInfo = service.queryLinePage(queryLineDto);


        List<LineGetVo> getVoList = new ArrayList<>();

        if (pageInfo != null) {
            getVoList = new ArrayList<>(pageInfo.getList().size());

            for (HangerLineViewDto viewDto : pageInfo.getList()) {

                LineGetVo lineGetVo = LineMapper.INSTANCE.viewDto2Vo(viewDto);
                if (lineGetVo.getLineStatus()) {
                    lineGetVo.setLineStatusName("已启用");
                } else {
                    lineGetVo.setLineStatusName("未启用");
                }
                getVoList.add(lineGetVo);
            }

            getVoList = LineMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());

        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询吊挂产线管理列表
     *
     * @param queryLineVo 查询吊挂产线管理vo
     * @return 吊挂产线管理列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询吊挂产线管理列表")
    public RestResult<List<LineGetVo>> queryList(@RequestBody @Valid LineQueryVo queryLineVo) {
        log.info("LineController#queryList,请求参数信息为queryLineVo:{}", JsonUtils.toJsonString(queryLineVo));

        //1、信息转换处理
        HangerLineQueryDto queryLineDto = LineMapper.INSTANCE.queryVo2Dto(queryLineVo);

        //2、查询处理
        List<Line> lines = biz.queryList(queryLineDto);

        if (CollUtil.isEmpty(lines)) {
            return RestResult.success(null);
        }

        //3、实体类型转换
        List<LineGetVo> getVoList = LineMapper.INSTANCE.entityList2VoList(lines);

        //4、初始化返回前端内容
        for (LineGetVo lineGetVo : getVoList) {
            if (lineGetVo.getLineStatus()) {
                lineGetVo.setLineStatusName("已启用");
            } else {
                lineGetVo.setLineStatusName("未启用");
            }
        }

        return RestResult.success(getVoList);
    }

    /**
     * 查询吊挂产线管理详情
     *
     * @param id 吊挂产线管理ID
     * @return 吊挂产线管理信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂产线管理ID查询吊挂产线管理详情")
    public RestResult<LineGetVo> queryById(@PathVariable String id) {
        log.info("LineController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        Line viewLineDto = biz.queryById(id);
        if (viewLineDto == null) {
            return RestResult.success(null);
        }
        LineGetVo getLineVo = LineMapper.INSTANCE.entity2Vo(viewLineDto);
        List<LineDept> lineDepts = lineDeptBiz.queryList(LineDeptQueryDto.builder().hangerLineId(id).build());
        if (CollUtil.isNotEmpty(lineDepts)){
            getLineVo.setLineDeptList(LineDeptMapper.INSTANCE.entityList2VoList(lineDepts));
        }

        if (getLineVo.getLineStatus()) {
            getLineVo.setLineStatusName("已启用");
        } else {
            getLineVo.setLineStatusName("未启用");
        }
        return RestResult.success(getLineVo);
    }

    /**
     * 产线管理下拉框
     *
     * @param queryVo 查询Vo
     * @return 返回结果
     */
    @PostMapping("/querySelect")
    @Operation(summary = "查询款式批次下拉框接口")
    public RestResult<List<CommonSelectDto>> querySelect(@RequestBody LineQueryVo queryVo) {
        log.info("LineController#querySelect,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));
        //1、信息转换处理
        HangerLineQueryDto queryDto = LineMapper.INSTANCE.queryVo2Dto(queryVo);

        List<Line> batches = biz.queryList(queryDto);
        if (CollUtil.isEmpty(batches)) {
            return RestResult.success(null);
        }

        List<CommonSelectDto> selectDtoList = new ArrayList<>();
        for (Line batch : batches) {
            CommonSelectDto selectDto = new CommonSelectDto();
            selectDto.setCode(batch.getId());
            selectDto.setName(batch.getLineName() + "/" + batch.getLineCode());
            selectDtoList.add(selectDto);
        }
        return RestResult.success(selectDtoList);
    }


    /**
     * 查询对应产线班组的列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link LineDeptGetVo }>>
     */
    @PostMapping("/queryLineDeptList")
    @Operation(summary = "查询对应产线班组的列表")
    public RestResult<List<LineDeptGetVo>> queryLineDeptList(@RequestBody LineDeptQueryVo queryVo){
        LineDeptQueryDto queryDto = LineDeptMapper.INSTANCE.queryVo2Dto(queryVo);


        List<LineDept> lineDeptList = lineDeptBiz.queryList(queryDto);
        if (CollUtil.isEmpty(lineDeptList)) {
            return RestResult.success(null);
        }
        List<LineDeptGetVo> getVoList = LineDeptMapper.INSTANCE.entityList2VoList(lineDeptList);
        return RestResult.success(getVoList);
    }

    @PostMapping("/fixHistoryData")
    @Operation(summary = "修复班组代码为空的历史数据")
    public RestResult<String> fixHistoryData(){
        service.fixHistoryData();
        return RestResult.success("修复成功");
    }

}
