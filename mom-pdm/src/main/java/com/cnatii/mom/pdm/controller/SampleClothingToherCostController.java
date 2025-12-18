//package com.cnatii.mom.pdm.controller;
//
//import com.cnatii.mom.common.json.utils.JsonUtils;
//import com.cnatii.mom.common.core.http.Page;
//import com.cnatii.mom.common.core.http.RestResult;
//import com.cnatii.mom.pdm.biz.SampleClothingOtherCostBiz;
//import com.cnatii.mom.common.pdm.dto.add.SampleClothingOtherCostAddDto;
//import com.cnatii.mom.common.pdm.dto.modify.SampleClothingOtherCostModifyDto;
//import com.cnatii.mom.common.pdm.dto.query.SampleClothingOtherCostQueryDto;
//import com.cnatii.mom.common.pdm.dto.view.SampleClothingOtherCostViewDto;
//import com.cnatii.mom.pdm.entity.SampleClothingOtherCost;
//import com.cnatii.mom.pdm.mapper.PageMapper;
//import com.cnatii.mom.pdm.mapper.SampleClothingOtherCostMapper;
//import com.cnatii.mom.pdm.vo.input.SampleClothingOtherCostPostVo;
//import com.cnatii.mom.pdm.vo.input.SampleClothingOtherCostPutVo;
//import com.cnatii.mom.pdm.vo.output.SampleClothingOtherCostGetVo;
//import com.cnatii.mom.pdm.vo.query.SampleClothingOtherCostQueryVo;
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
// * 样衣核算-其他成本 前端控制器
// * </p>
// *
// * @author hcy
// * @since 2024-10-16
// */
//@Slf4j
//@RestController
//@Validated
//@RequestMapping("/sample-clothing-toher-cost")
//@Tag(name = "样衣核算-其他成本")
//public class SampleClothingOtherCostController {
//
//    private final SampleClothingOtherCostBiz biz;
//
//    @Autowired(required = false)
//    public SampleClothingOtherCostController(SampleClothingOtherCostBiz biz) {
//        this.biz = biz;
//    }
//
//
//    /**
//     * 生成样衣核算-其他成本
//     *
//     * @param postSampleClothingOtherCostVo 生成样衣核算-其他成本vo
//     * @return 新增结果
//     */
//    @PostMapping("/create")
//    @Operation(summary = "新增样衣核算-其他成本")
//    public RestResult<String> add(@RequestBody @Valid SampleClothingOtherCostPostVo postSampleClothingOtherCostVo) {
//
//        // 1、新增处理
//        SampleClothingOtherCostAddDto addDto = SampleClothingOtherCostMapper.INSTANCE.postVo2Dto(postSampleClothingOtherCostVo);
//
//        Boolean addFlg = biz.add(addDto);
//
//        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
//    }
//
//
//    /**
//     * 更新样衣核算-其他成本
//     *
//     * @param putSampleClothingOtherCostVo 更新样衣核算-其他成本vo
//     * @return 更新结果
//     */
//    @PutMapping("/update")
//    @Operation(summary = "更新样衣核算-其他成本")
//    public RestResult<String> update(@RequestBody @Valid SampleClothingOtherCostPutVo putSampleClothingOtherCostVo) {
//
//        // 1、更新处理
//        SampleClothingOtherCostModifyDto modifyDto = SampleClothingOtherCostMapper.INSTANCE.putVo2Dto(putSampleClothingOtherCostVo);
//
//        Boolean updateFlg = biz.update(modifyDto);
//
//        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
//    }
//
//
//    /**
//     * 删除样衣核算-其他成本
//     *
//     * @param id 样衣核算-其他成本Id
//     * @return 删除结果
//     */
//    @DeleteMapping("/delete/{id}")
//    @Operation(summary = "删除样衣核算-其他成本")
//    public RestResult<String> delete(@PathVariable String id) {
//
//        Boolean deleteFlg = biz.delete(id);
//
//        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
//    }
//
//
//    /**
//     * 分页查询样衣核算-其他成本列表
//     *
//     * @param querySampleClothingOtherCostVo 查询样衣核算-其他成本vo
//     * @return 样衣核算-其他成本列表
//     */
//    @PostMapping("/page")
//    @Operation(summary = "根据条件分页查询样衣核算-其他成本列表")
//    public RestResult<List<SampleClothingOtherCostGetVo>> queryPage(@RequestBody @Valid SampleClothingOtherCostQueryVo querySampleClothingOtherCostVo) {
//
//        //1、信息转换处理
//        SampleClothingOtherCostQueryDto querySampleClothingOtherCostDto = SampleClothingOtherCostMapper.INSTANCE.queryVo2Dto(querySampleClothingOtherCostVo);
//
//        //2、查询处理
//        PageInfo<SampleClothingOtherCostViewDto> pageInfo = biz.querySampleClothingOtherCostPage(querySampleClothingOtherCostDto);
//
//        List<SampleClothingOtherCostGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = SampleClothingOtherCostMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
//    }
//
//
//    /**
//     * 查询样衣核算-其他成本列表（不分页）
//     *
//     * @param querySampleClothingOtherCostVo 查询样衣核算-其他成本vo
//     * @return 样衣核算-其他成本列表
//     */
//    @PostMapping("/queryList")
//    @Operation(summary = "根据条件查询样衣核算-其他成本列表")
//    public RestResult<List<SampleClothingOtherCostGetVo>> queryList(@RequestBody @Valid SampleClothingOtherCostQueryVo querySampleClothingOtherCostVo) {
//
//        //1、信息转换处理
//        SampleClothingOtherCostQueryDto querySampleClothingOtherCostDto = SampleClothingOtherCostMapper.INSTANCE.queryVo2Dto(querySampleClothingOtherCostVo);
//
//        //2、查询处理
//        List<SampleClothingOtherCost> viewDtoList = biz.queryList(querySampleClothingOtherCostDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<SampleClothingOtherCostGetVo> getVoList = SampleClothingOtherCostMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
//    }
//
//
//    /**
//     * 查询样衣核算-其他成本详情
//     *
//     * @param id 样衣核算-其他成本ID
//     * @return 样衣核算-其他成本信息
//     */
//    @GetMapping("/queryById/{id}")
//    @Operation(summary = "根据样衣核算-其他成本ID查询样衣核算-其他成本详情")
//    public RestResult<SampleClothingOtherCostGetVo> queryById(@PathVariable String id) {
//
//        //1、查询处理
//        SampleClothingOtherCost viewSampleClothingOtherCostDto = biz.queryById(id);
//        if (viewSampleClothingOtherCostDto == null) {
//            return RestResult.success(null);
//        }
//
//        SampleClothingOtherCostGetVo getSampleClothingOtherCostVo = SampleClothingOtherCostMapper.INSTANCE.entity2Vo(viewSampleClothingOtherCostDto);
//        return RestResult.success(getSampleClothingOtherCostVo);
//    }
//
//}
