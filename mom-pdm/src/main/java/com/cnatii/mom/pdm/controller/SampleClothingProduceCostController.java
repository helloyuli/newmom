//package com.cnatii.mom.pdm.controller;
//
//import com.cnatii.mom.common.json.utils.JsonUtils;
//import com.cnatii.mom.common.core.http.Page;
//import com.cnatii.mom.common.core.http.RestResult;
//import com.cnatii.mom.pdm.biz.SampleClothingProduceCostBiz;
//import com.cnatii.mom.common.pdm.dto.add.SampleClothingProduceCostAddDto;
//import com.cnatii.mom.common.pdm.dto.modify.SampleClothingProduceCostModifyDto;
//import com.cnatii.mom.common.pdm.dto.query.SampleClothingProduceCostQueryDto;
//import com.cnatii.mom.common.pdm.dto.view.SampleClothingProduceCostViewDto;
//import com.cnatii.mom.pdm.entity.SampleClothingProduceCost;
//import com.cnatii.mom.pdm.mapper.PageMapper;
//import com.cnatii.mom.pdm.mapper.SampleClothingProduceCostMapper;
//import com.cnatii.mom.pdm.vo.input.SampleClothingProduceCostPostVo;
//import com.cnatii.mom.pdm.vo.input.SampleClothingProduceCostPutVo;
//import com.cnatii.mom.pdm.vo.output.SampleClothingProduceCostGetVo;
//import com.cnatii.mom.pdm.vo.query.SampleClothingProduceCostQueryVo;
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
// * 样衣核算-生产成本 前端控制器
// * </p>
// *
// * @author hcy
// * @since 2024-10-16
// */
//@Slf4j
//@RestController
//@Validated
//@RequestMapping("/sample-clothing-produce-cost")
//@Tag(name = "样衣核算-生产成本")
//public class SampleClothingProduceCostController {
//
//    private final SampleClothingProduceCostBiz biz;
//
//    @Autowired(required = false)
//    public SampleClothingProduceCostController(SampleClothingProduceCostBiz biz) {
//        this.biz = biz;
//    }
//
//
//    /**
//     * 生成样衣核算-生产成本
//     *
//     * @param postSampleClothingProduceCostVo 生成样衣核算-生产成本vo
//     * @return 新增结果
//     */
//    @PostMapping("/create")
//    @Operation(summary = "新增样衣核算-生产成本")
//    public RestResult<String> add(@RequestBody @Valid SampleClothingProduceCostPostVo postSampleClothingProduceCostVo) {
//
//        // 1、新增处理
//        SampleClothingProduceCostAddDto addDto = SampleClothingProduceCostMapper.INSTANCE.postVo2Dto(postSampleClothingProduceCostVo);
//
//        Boolean addFlg = biz.add(addDto);
//
//        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
//    }
//
//
//    /**
//     * 更新样衣核算-生产成本
//     *
//     * @param putSampleClothingProduceCostVo 更新样衣核算-生产成本vo
//     * @return 更新结果
//     */
//    @PutMapping("/update")
//    @Operation(summary = "更新样衣核算-生产成本")
//    public RestResult<String> update(@RequestBody @Valid SampleClothingProduceCostPutVo putSampleClothingProduceCostVo) {
//
//        // 1、更新处理
//        SampleClothingProduceCostModifyDto modifyDto = SampleClothingProduceCostMapper.INSTANCE.putVo2Dto(putSampleClothingProduceCostVo);
//
//        Boolean updateFlg = biz.update(modifyDto);
//
//        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
//    }
//
//
//    /**
//     * 删除样衣核算-生产成本
//     *
//     * @param id 样衣核算-生产成本Id
//     * @return 删除结果
//     */
//    @DeleteMapping("/delete/{id}")
//    @Operation(summary = "删除样衣核算-生产成本")
//    public RestResult<String> delete(@PathVariable String id) {
//
//        Boolean deleteFlg = biz.delete(id);
//
//        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
//    }
//
//
//    /**
//     * 分页查询样衣核算-生产成本列表
//     *
//     * @param querySampleClothingProduceCostVo 查询样衣核算-生产成本vo
//     * @return 样衣核算-生产成本列表
//     */
//    @PostMapping("/page")
//    @Operation(summary = "根据条件分页查询样衣核算-生产成本列表")
//    public RestResult<List<SampleClothingProduceCostGetVo>> queryPage(@RequestBody @Valid SampleClothingProduceCostQueryVo querySampleClothingProduceCostVo) {
//
//        //1、信息转换处理
//        SampleClothingProduceCostQueryDto querySampleClothingProduceCostDto = SampleClothingProduceCostMapper.INSTANCE.queryVo2Dto(querySampleClothingProduceCostVo);
//
//        //2、查询处理
//        PageInfo<SampleClothingProduceCostViewDto> pageInfo = biz.querySampleClothingProduceCostPage(querySampleClothingProduceCostDto);
//
//        List<SampleClothingProduceCostGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = SampleClothingProduceCostMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
//    }
//
//
//    /**
//     * 查询样衣核算-生产成本列表（不分页）
//     *
//     * @param querySampleClothingProduceCostVo 查询样衣核算-生产成本vo
//     * @return 样衣核算-生产成本列表
//     */
//    @PostMapping("/queryList")
//    @Operation(summary = "根据条件查询样衣核算-生产成本列表")
//    public RestResult<List<SampleClothingProduceCostGetVo>> queryList(@RequestBody @Valid SampleClothingProduceCostQueryVo querySampleClothingProduceCostVo) {
//
//        //1、信息转换处理
//        SampleClothingProduceCostQueryDto querySampleClothingProduceCostDto = SampleClothingProduceCostMapper.INSTANCE.queryVo2Dto(querySampleClothingProduceCostVo);
//
//        //2、查询处理
//        List<SampleClothingProduceCost> viewDtoList = biz.queryList(querySampleClothingProduceCostDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<SampleClothingProduceCostGetVo> getVoList = SampleClothingProduceCostMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
//    }
//
//
//    /**
//     * 查询样衣核算-生产成本详情
//     *
//     * @param id 样衣核算-生产成本ID
//     * @return 样衣核算-生产成本信息
//     */
//    @GetMapping("/queryById/{id}")
//    @Operation(summary = "根据样衣核算-生产成本ID查询样衣核算-生产成本详情")
//    public RestResult<SampleClothingProduceCostGetVo> queryById(@PathVariable String id) {
//
//        //1、查询处理
//        SampleClothingProduceCost viewSampleClothingProduceCostDto = biz.queryById(id);
//        if (viewSampleClothingProduceCostDto == null) {
//            return RestResult.success(null);
//        }
//
//        SampleClothingProduceCostGetVo getSampleClothingProduceCostVo = SampleClothingProduceCostMapper.INSTANCE.entity2Vo(viewSampleClothingProduceCostDto);
//        return RestResult.success(getSampleClothingProduceCostVo);
//    }
//
//}
