//package com.cnatii.mom.crop.controller;
//
//import com.cnatii.mom.common.json.utils.JsonUtils;
//import com.cnatii.mom.common.core.http.Page;
//import com.cnatii.mom.common.core.http.RestResult;
//import com.cnatii.mom.crop.biz.MatingDeliverMeasuresBiz;
//import com.cnatii.mom.common.crop.dto.add.MatingDeliverMeasuresAddDto;
//import com.cnatii.mom.common.crop.dto.modify.MatingDeliverMeasuresModifyDto;
//import com.cnatii.mom.common.crop.dto.query.MatingDeliverMeasuresQueryDto;
//import com.cnatii.mom.common.crop.dto.view.MatingDeliverMeasuresViewDto;
//import com.cnatii.mom.crop.entity.MatingDeliverMeasures;
//import com.cnatii.mom.crop.mapper.PageMapper;
//import com.cnatii.mom.crop.mapper.MatingDeliverMeasuresMapper;
//import com.cnatii.mom.crop.vo.input.MatingDeliverMeasuresPostVo;
//import com.cnatii.mom.crop.vo.input.MatingDeliverMeasuresPutVo;
//import com.cnatii.mom.crop.vo.output.MatingDeliverMeasuresGetVo;
//import com.cnatii.mom.crop.vo.query.MatingDeliverMeasuresQueryVo;
//
//import com.github.pagehelper.PageInfo;
//import io.swagger.v3.oas.annotations.Operation;
//import lombok.extern.slf4j.Slf4j;
//import cn.hutool.core.collection.CollUtil;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//import io.swagger.v3.oas.annotations.tags.Tag;
//
//import jakarta.validation.Valid;
//
//import java.util.ArrayList;
//import java.util.List;
//
///**
// * <p>
// * 配套交接尺码配套数表 前端控制器
// * </p>
// *
// * @author hcy
// * @since 2025-07-18
// */
//@Slf4j
//@RestController
//@Validated
//@RequestMapping("/mating-deliver-measures")
//@Tag(name = "配套交接尺码配套数表")
//public class MatingDeliverMeasuresController {
//
//    private final MatingDeliverMeasuresBiz biz;
//
//    @Autowired(required = false)
//    public MatingDeliverMeasuresController(MatingDeliverMeasuresBiz biz) {
//        this.biz = biz;
//    }
//
//
//    /**
//     * 生成配套交接尺码配套数表
//     *
//     * @param postMatingDeliverMeasuresVo 生成配套交接尺码配套数表vo
//     * @return 新增结果
//     */
//    @PostMapping("/create")
//    @Operation(summary = "新增配套交接尺码配套数表")
//    public RestResult<String> add(@RequestBody @Valid MatingDeliverMeasuresPostVo postMatingDeliverMeasuresVo) {
//
//        // 1、新增处理
//        MatingDeliverMeasuresAddDto addDto = MatingDeliverMeasuresMapper.INSTANCE.postVo2Dto(postMatingDeliverMeasuresVo);
//
//        Boolean addFlg = biz.add(addDto);
//
//        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
//    }
//
//
//    /**
//     * 更新配套交接尺码配套数表
//     *
//     * @param putMatingDeliverMeasuresVo 更新配套交接尺码配套数表vo
//     * @return 更新结果
//     */
//    @PutMapping("/update")
//    @Operation(summary = "更新配套交接尺码配套数表")
//    public RestResult<String> update(@RequestBody @Valid MatingDeliverMeasuresPutVo putMatingDeliverMeasuresVo) {
//
//        // 1、更新处理
//        MatingDeliverMeasuresModifyDto modifyDto = MatingDeliverMeasuresMapper.INSTANCE.putVo2Dto(putMatingDeliverMeasuresVo);
//
//        Boolean updateFlg = biz.update(modifyDto);
//
//        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
//    }
//
//
//    /**
//     * 删除配套交接尺码配套数表
//     *
//     * @param id 配套交接尺码配套数表Id
//     * @return 删除结果
//     */
//    @DeleteMapping("/delete/{id}")
//    @Operation(summary = "删除配套交接尺码配套数表")
//    public RestResult<String> delete(@PathVariable String id) {
//
//        Boolean deleteFlg = biz.delete(id);
//
//        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
//    }
//
//
//    /**
//     * 分页查询配套交接尺码配套数表列表
//     *
//     * @param queryMatingDeliverMeasuresVo 查询配套交接尺码配套数表vo
//     * @return 配套交接尺码配套数表列表
//     */
//    @PostMapping("/page")
//    @Operation(summary = "根据条件分页查询配套交接尺码配套数表列表")
//    public RestResult<List<MatingDeliverMeasuresGetVo>> queryPage(@RequestBody @Valid MatingDeliverMeasuresQueryVo queryMatingDeliverMeasuresVo) {
//
//        //1、信息转换处理
//        MatingDeliverMeasuresQueryDto queryMatingDeliverMeasuresDto = MatingDeliverMeasuresMapper.INSTANCE.queryVo2Dto(queryMatingDeliverMeasuresVo);
//
//        //2、查询处理
//        PageInfo<MatingDeliverMeasuresViewDto> pageInfo = biz.queryMatingDeliverMeasuresPage(queryMatingDeliverMeasuresDto);
//
//        List<MatingDeliverMeasuresGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = MatingDeliverMeasuresMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
//    }
//
//
//    /**
//     * 查询配套交接尺码配套数表列表（不分页）
//     *
//     * @param queryMatingDeliverMeasuresVo 查询配套交接尺码配套数表vo
//     * @return 配套交接尺码配套数表列表
//     */
//    @PostMapping("/queryList")
//    @Operation(summary = "根据条件查询配套交接尺码配套数表列表")
//    public RestResult<List<MatingDeliverMeasuresGetVo>> queryList(@RequestBody @Valid MatingDeliverMeasuresQueryVo queryMatingDeliverMeasuresVo) {
//
//        //1、信息转换处理
//        MatingDeliverMeasuresQueryDto queryMatingDeliverMeasuresDto = MatingDeliverMeasuresMapper.INSTANCE.queryVo2Dto(queryMatingDeliverMeasuresVo);
//
//        //2、查询处理
//        List<MatingDeliverMeasures> viewDtoList = biz.queryList(queryMatingDeliverMeasuresDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<MatingDeliverMeasuresGetVo> getVoList = MatingDeliverMeasuresMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
//    }
//
//
//    /**
//     * 查询配套交接尺码配套数表详情
//     *
//     * @param id 配套交接尺码配套数表ID
//     * @return 配套交接尺码配套数表信息
//     */
//    @GetMapping("/queryById/{id}")
//    @Operation(summary = "根据配套交接尺码配套数表ID查询配套交接尺码配套数表详情")
//    public RestResult<MatingDeliverMeasuresGetVo> queryById(@PathVariable String id) {
//
//        //1、查询处理
//        MatingDeliverMeasures viewMatingDeliverMeasuresDto = biz.queryById(id);
//        if (viewMatingDeliverMeasuresDto == null) {
//            return RestResult.success(null);
//        }
//
//        MatingDeliverMeasuresGetVo getMatingDeliverMeasuresVo = MatingDeliverMeasuresMapper.INSTANCE.entity2Vo(viewMatingDeliverMeasuresDto);
//        return RestResult.success(getMatingDeliverMeasuresVo);
//    }
//
//}
