package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.crop.biz.SupermarketBiz;
import com.cnatii.mom.crop.entity.Supermarket;
import com.cnatii.mom.crop.entity.SupermarketStock;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.SupermarketMapper;
import com.cnatii.mom.crop.service.SupermarketService;
import com.cnatii.mom.crop.vo.input.SupermarketPostVo;
import com.cnatii.mom.crop.vo.input.SupermarketPutVo;
import com.cnatii.mom.crop.vo.output.SupermarketGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketInOutGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketMsgGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketQueryVo;
import com.cnatii.mom.crop.vo.query.SupermarketStockQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁片超市 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/supermarket")
@Tag(name = "裁片超市")
public class SupermarketController {

    private final SupermarketBiz biz;

    private final SupermarketService supermarketService;

    @Autowired(required = false)
    public SupermarketController(SupermarketBiz biz, SupermarketService supermarketService) {
        this.biz = biz;
        this.supermarketService = supermarketService;
    }

    /**
     * 裁片超市批量出入库
     *
     * @param postSupermarketVos 生成vo
     * @return 新增结果
     */
    @PostMapping("/batchCreate")
    @Operation(summary = "裁片超市批量入库")
    public RestResult<List<SupermarketMsgGetVo>> batchAdd(@RequestBody @Valid List<SupermarketPostVo> postSupermarketVos) {
        log.info("SupermarketController#batchAdd,请求参数信息为postSupermarketVos:{}", JsonUtils.toJsonString(postSupermarketVos));

        if (CollUtil.isEmpty(postSupermarketVos)) {
            return RestResult.fail("裁片入库数据不可为空");
        }

        // 数据排重防止重复入库
        postSupermarketVos = postSupermarketVos.stream().collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                new TreeSet<>(Comparator.comparing(SupermarketPostVo::getInstructFormPrintId))), ArrayList::new));

        List<CropSupermarketAddDto> addDtos = SupermarketMapper.INSTANCE.postVoList2Dto(postSupermarketVos);

        // 新增处理
        List<SupermarketMsgGetVo> msgGetVos = supermarketService.batchAdd(addDtos);

        // 如果为空则表示不存在业务异常数据,否则返回错误提示
        if (CollUtil.isEmpty(msgGetVos)) {
            return RestResult.success(Collections.singletonList(SupermarketMsgGetVo.builder().content("入库成功").build()));
        } else {
            return RestResult.fail(msgGetVos);
        }
    }

    /**
     * 批量更新裁片超市
     *
     * @param putSupermarketVos 更新vo
     * @return 更新结果
     */
    @PutMapping("/batchUpdate")
    @Operation(summary = "裁片超市批量出库")
    public RestResult<List<SupermarketMsgGetVo>> batchUpdate(@RequestBody @Valid List<SupermarketPutVo> putSupermarketVos) {
        log.info("SupermarketController#batchUpdate,请求参数信息为putSupermarketVos:{}", JsonUtils.toJsonString(putSupermarketVos));

        // 数据排重防止重复出库
        putSupermarketVos = putSupermarketVos.stream().collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                new TreeSet<>(Comparator.comparing(SupermarketPutVo::getInstructFormPrintId))), ArrayList::new));

        // 更新处理
        List<CropSupermarketModifyDto> modifyDtos = SupermarketMapper.INSTANCE.putVoList2Dto(putSupermarketVos);

        List<SupermarketMsgGetVo> msgGetVos = supermarketService.batchUpdate(modifyDtos);

        // 如果为空则表示不存在业务异常数据,否则返回错误提示
        if (CollUtil.isEmpty(msgGetVos)) {
            return RestResult.success(Collections.singletonList(SupermarketMsgGetVo.builder().content("出库成功").build()));
        } else {
            return RestResult.fail(msgGetVos);
        }
    }

    /**
     * 裁片超市批量移库
     *
     * @param putSupermarketVos 更新vo
     * @return 更新结果
     */
    @PutMapping("/batchMove")
    @Operation(summary = "裁片超市批量移库")
    public RestResult<String> batchMove(@RequestBody @Valid List<SupermarketPutVo> putSupermarketVos) {
        log.info("SupermarketController#batchMove,请求参数信息为putSupermarketVos:{}", JsonUtils.toJsonString(putSupermarketVos));

        // 更新处理
        List<CropSupermarketModifyDto> modifyDtos = SupermarketMapper.INSTANCE.putVoList2Dto(putSupermarketVos);

        Boolean flag = supermarketService.batchMove(modifyDtos);

        return flag ? RestResult.success("裁片移库成功") : RestResult.fail("裁片移库失败");
    }

    /**
     * 删除裁片超市
     *
     * @param id 裁片超市Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁片超市")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("SupermarketController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    @PostMapping("/pageByStock")
    @Operation(summary = "查询库存明细根据裁片库存呢")
    public RestResult<List<SupermarketGetVo>> queryPageByStock(@RequestBody @Valid SupermarketQueryVo querySupermarketVo) {

        //2、查询处理
        PageInfo<CropSupermarketViewDto> pageInfo = supermarketService.queryPageByStock(querySupermarketVo);

        List<SupermarketGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SupermarketMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 分页查询裁片超市列表
     *
     * @param querySupermarketVo 查询裁片超市vo
     * @return 裁片超市列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片超市列表")
    public RestResult<List<SupermarketGetVo>> queryPage(@RequestBody @Valid SupermarketQueryVo querySupermarketVo) {
        log.info("SupermarketController#queryPage,请求参数信息为querySupermarketVo:{}", JsonUtils.toJsonString(querySupermarketVo));

        //1、信息转换处理
        CropSupermarketQueryDto querySupermarketDto = SupermarketMapper.INSTANCE.queryVo2Dto(querySupermarketVo);

        //2、查询处理
        PageInfo<CropSupermarketViewDto> pageInfo = supermarketService.querySupermarketPage(querySupermarketDto);

        List<SupermarketGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SupermarketMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁片超市列表（不分页）
     *
     * @param querySupermarketVo 查询裁片超市vo
     * @return 裁片超市列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁片超市列表")
    public RestResult<List<SupermarketGetVo>> queryList(@RequestBody @Valid SupermarketQueryVo querySupermarketVo) {
        log.info("SupermarketController#queryList,请求参数信息为querySupermarketVo:{}", JsonUtils.toJsonString(querySupermarketVo));

        //1、信息转换处理
        CropSupermarketQueryDto querySupermarketDto = SupermarketMapper.INSTANCE.queryVo2Dto(querySupermarketVo);


        //2、查询处理
        List<CropSupermarketViewDto> viewDtoList = supermarketService.queryList(querySupermarketDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

//        List<SupermarketGetVo> getVoList = SupermarketMapper.INSTANCE.entityList2VoList(viewDtoList);
        List<SupermarketGetVo> getVoList = SupermarketMapper.INSTANCE.viewDtoList2Vo(viewDtoList);

        return RestResult.success(getVoList);
    }

    /**
     * 查询裁片超市详情
     *
     * @param id 裁片超市ID
     * @return 裁片超市信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁片超市ID查询裁片超市详情")
    public RestResult<SupermarketGetVo> queryById(@PathVariable String id) {
        log.info("SupermarketController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        Supermarket viewSupermarketDto = biz.queryById(id);
        if (viewSupermarketDto == null) {
            return RestResult.success(null);
        }

        SupermarketGetVo getSupermarketVo = SupermarketMapper.INSTANCE.entity2Vo(viewSupermarketDto);
        return RestResult.success(getSupermarketVo);
    }


    /**
     * @describe 1、根据菲票id获取该床次
     * 2、通过床次在裁剪指令床次表下获取当前正在裁剪的裁剪指令单主键
     * 3、通过裁剪指令单主键去crop_instruct_form_print 获取此顺序号所有款式部位
     * 4、计算已入库的部位、未入库部位的个数
     * @author sxm
     * @date 2024/3/5 16:46
     **/
    @GetMapping("/getInLibPartInfo/{instructFormPrintId}")
    @Operation(summary = "根据菲票id获取该床次下此顺序号已入库的部位、未入库部位的个数")
    public RestResult<String> getInLibPartInfo(@PathVariable String instructFormPrintId) {
        log.info("SupermarketController#getInLibPartInfo,请求参数信息为instructFormPrintId:{}", instructFormPrintId);
        return supermarketService.getInLibPartInfo(instructFormPrintId);

    }

    @PostMapping("/check")
    @Operation(summary = "裁片外发数据校验")
    public RestResult<String> check(@RequestBody SupermarketPostVo supermarketPostVo) {

        CropSupermarketAddDto cropSupermarketAddDto = SupermarketMapper.INSTANCE.postVo2Dto(supermarketPostVo);

        return RestResult.success(supermarketService.check(cropSupermarketAddDto));
    }

    /**
     * 查询裁片出入库列表
     *
     * @param queryVo 查询超市vo
     * @return {@link RestResult }<{@link SupermarketGetVo }>
     */
    @PostMapping("/queryInOutPushList")
    @Operation(summary = "查询裁片出入库列表")
    public RestResult<List<SupermarketGetVo>> queryInOutPushList(@RequestBody SupermarketQueryVo queryVo){
        CropSupermarketQueryDto queryDto = SupermarketMapper.INSTANCE.queryVo2Dto(queryVo);
        List<CropSupermarketViewDto> viewDtoList = supermarketService.queryInOutPushList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SupermarketGetVo> getVoList = SupermarketMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 分页查询裁片出入库列表
     *
     * @param queryVo 查询超市vo
     * @return {@link RestResult }<{@link SupermarketGetVo }>
     */
    @PostMapping("/queryInOutPushPage")
    @Operation(summary = "分页查询裁片出入库列表")
    public RestResult<List<SupermarketGetVo>> queryInOutPushPage(@RequestBody SupermarketQueryVo queryVo){
        CropSupermarketQueryDto queryDto = SupermarketMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<CropSupermarketViewDto> pageInfo = supermarketService.queryInOutPushPage(queryDto);

        List<SupermarketGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SupermarketMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 配送表 通过入库数点击跳转 裁片布种入库数汇总页面
     *
     * @param queryVo 查询超市vo
     * @return {@link RestResult }<{@link SupermarketGetVo }>
     */
    @PostMapping("/queryInOutPushPartCodeSummary")
    @Operation(summary = "裁片布种入库数汇总")
    public RestResult<List<SupermarketGetVo>> queryInOutPushPartCodeSummary(@RequestBody SupermarketQueryVo queryVo){
        CropSupermarketQueryDto queryDto = SupermarketMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(supermarketService.queryInOutPushPartCodeSummary(queryDto));
    }


    /**
     *  裁片出入库三级报表
     *
     * @param queryVo 查询超市vo
     * @return {@link RestResult }<{@link List }<{@link SupermarketGetVo }>>
     */
    @PostMapping("/queryInOutPushThreeLevelReport")
    @Operation(summary = "裁片出入库三级报表")
    public RestResult<List<SupermarketInOutGetVo>> queryInOutPushThreeLevelReport(@RequestBody SupermarketQueryVo queryVo){
        CropSupermarketQueryDto queryDto = SupermarketMapper.INSTANCE.queryVo2Dto(queryVo);
        PageInfo<SupermarketInOutGetVo> pageInfo = supermarketService.queryInOutPushThreeLevelReport(queryDto);

        // 2.返回数据信息
        return getListRestResult(pageInfo);
    }


    /**
     *  裁片出入库二级报表
     *
     * @param queryVo 查询超市vo
     * @return {@link RestResult }<{@link List }<{@link SupermarketGetVo }>>
     */
    @PostMapping("/queryInOutPushTwoLevelReport")
    @Operation(summary = "裁片出入库二级报表")
    public RestResult<List<SupermarketInOutGetVo>> queryInOutPushTwoLevelReport(@RequestBody SupermarketQueryVo queryVo){
        CropSupermarketQueryDto queryDto = SupermarketMapper.INSTANCE.queryVo2Dto(queryVo);
        PageInfo<SupermarketInOutGetVo> pageInfo = supermarketService.queryInOutPushTwoLevelReport(queryDto);

        // 2.返回数据信息
        return getListRestResult(pageInfo);
    }

    /**
     *  裁片出入库一级报表
     *
     * @param queryVo 查询超市vo
     * @return {@link RestResult }<{@link List }<{@link SupermarketGetVo }>>
     */
    @PostMapping("/queryInOutPushTopLevelReport")
    @Operation(summary = "裁片出入库一级报表")
    public RestResult<List<SupermarketInOutGetVo>> queryInOutPushTopLevelReport(@RequestBody SupermarketQueryVo queryVo){
        CropSupermarketQueryDto queryDto = SupermarketMapper.INSTANCE.queryVo2Dto(queryVo);
        PageInfo<SupermarketInOutGetVo> pageInfo = supermarketService.queryInOutPushTopLevelReport(queryDto);

        // 2.返回数据信息
        return getListRestResult(pageInfo);
    }

    /**
     *  裁片出入库报表
     *
     * @param pageInfo 分页信息
     * @return {@link RestResult }<{@link List }<{@link SupermarketInOutGetVo }>>
     */
    private RestResult<List<SupermarketInOutGetVo>> getListRestResult(PageInfo<SupermarketInOutGetVo> pageInfo) {
        List<SupermarketInOutGetVo> getVoList = new ArrayList<>();
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return RestResult.success(getVoList, PageMapper.INSTANCE.mapping(pageInfo));
        }

        getVoList = pageInfo.getList();

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(getVoList, page);
    }
}
