package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.BedDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.BedDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.BedDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.BedDetailViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.crop.biz.BedDetailBiz;
import com.cnatii.mom.crop.entity.BedDetail;
import com.cnatii.mom.crop.mapper.BedDetailMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.BedDetailService;
import com.cnatii.mom.crop.vo.input.BedDetailPostVo;
import com.cnatii.mom.crop.vo.input.BedDetailPutVo;
import com.cnatii.mom.crop.vo.output.BedDetailGetVo;
import com.cnatii.mom.crop.vo.query.BedDetailQueryVo;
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
 * 裁剪指令床次表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/bedDetail")
@Tag(name = "裁剪指令床次表")
public class BedDetailController {

    private final BedDetailBiz biz;

    private final BedDetailService service;

    @Autowired(required = false)
    public BedDetailController(BedDetailBiz biz, BedDetailService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成裁剪指令床次表
     *
     * @param postBedDetailVo 生成裁剪指令床次表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁剪指令床次表")
    public RestResult<String> add(@RequestBody @Valid BedDetailPostVo postBedDetailVo) {
        log.info("OutBedDetailController#add,请求参数信息为postBedDetailVo:{}", JsonUtils.toJsonString(postBedDetailVo));

        // 1、新增处理
        BedDetailAddDto addDto = BedDetailMapper.INSTANCE.postVo2Dto(postBedDetailVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁剪指令床次表
     *
     * @param putBedDetailVo 更新裁剪指令床次表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁剪指令床次表")
    public RestResult<String> update(@RequestBody @Valid BedDetailPutVo putBedDetailVo) {
        log.info("OutBedDetailController#update,请求参数信息为putBedDetailVo:{}", JsonUtils.toJsonString(putBedDetailVo));

        // 1、更新处理
        BedDetailModifyDto modifyDto = BedDetailMapper.INSTANCE.putVo2Dto(putBedDetailVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁剪指令床次表
     *
     * @param id 裁剪指令床次表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁剪指令床次表")
    public RestResult<String> delete(@PathVariable String id) {


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁剪指令床次表列表
     *
     * @param queryBedDetailVo 查询裁剪指令床次表vo
     * @return 裁剪指令床次表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪指令床次表列表")
    public RestResult<List<BedDetailGetVo>> queryPage(@RequestBody @Valid BedDetailQueryVo queryBedDetailVo) {

        //1、信息转换处理
        BedDetailQueryDto queryBedDetailDto = BedDetailMapper.INSTANCE.queryVo2Dto(queryBedDetailVo);

        //3、查询处理
        PageInfo<BedDetailViewDto> pageInfo = service.queryPage(queryBedDetailDto);

        List<BedDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BedDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁剪指令床次表列表（不分页）
     *
     * @param queryBedDetailVo 查询裁剪指令床次表vo
     * @return 裁剪指令床次表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁剪指令床次表列表")
    public RestResult<List<BedDetailGetVo>> queryList(@RequestBody @Valid BedDetailQueryVo queryBedDetailVo) {

        //1、信息转换处理
        BedDetailQueryDto queryBedDetailDto = BedDetailMapper.INSTANCE.queryVo2Dto(queryBedDetailVo);

        //2、校验租户

        //3、查询处理
        List<BedDetail> viewDtoList = biz.queryList(queryBedDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<BedDetailGetVo> getVoList = BedDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁剪指令床次表详情
     *
     * @param id 裁剪指令床次表ID
     * @return 裁剪指令床次表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁剪指令床次表ID查询裁剪指令床次表详情")
    public RestResult<BedDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        BedDetailViewDto viewDto = service.queryById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }

        BedDetailGetVo getBedDetailVo = BedDetailMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getBedDetailVo);
    }

    @PostMapping("/cropStart")
    @Operation(summary = "裁剪开始")
    public RestResult<String> cropStart(@RequestBody BedDetailPutVo putVo) {

        BedDetailModifyDto bedDetailModifyDto = BedDetailMapper.INSTANCE.putVo2Dto(putVo);

        Boolean startFlag = service.cropStart(bedDetailModifyDto);

        return startFlag ? RestResult.success("成功") : RestResult.fail("失败");
    }


    /**
     * 不影响其他接口优化
     *
     * @param queryBedDetailVo
     * @return
     */
    @PostMapping("/queryCropNewPage")
    @Operation(summary = "裁剪报工列表-查询裁剪指令床次新")
    public RestResult<List<BedDetailGetVo>> queryCropNewPage(@RequestBody @Valid BedDetailQueryVo queryBedDetailVo) {

        //1、信息转换处理
        BedDetailQueryDto queryBedDetailDto = BedDetailMapper.INSTANCE.queryVo2Dto(queryBedDetailVo);

        //3、查询处理
        PageInfo<BedDetailViewDto> pageInfo = service.queryCropNewPage(queryBedDetailDto);

        List<BedDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BedDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }
}
