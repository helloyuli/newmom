package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.OverhaulFlawAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulFlawModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlawViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.biz.OverhaulFlawBiz;
import com.cnatii.mom.hanger.entity.OverhaulFlaw;
import com.cnatii.mom.hanger.mapper.OverhaulFlawMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.OverhaulFlawService;
import com.cnatii.mom.hanger.vo.input.OverhaulFlawPostVo;
import com.cnatii.mom.hanger.vo.input.OverhaulFlawPutVo;
import com.cnatii.mom.hanger.vo.output.OverhaulFlawGetVo;
import com.cnatii.mom.hanger.vo.query.OverhaulFlawCarrierQueryVo;
import com.cnatii.mom.hanger.vo.query.OverhaulFlawQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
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
 * 检修疵点记录表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/overhaul-flaw")
@Tag(name = "检修疵点记录表")
public class OverhaulFlawController {

    private final OverhaulFlawBiz biz;

    private final OverhaulFlawService service;

    @Autowired(required = false)
    public OverhaulFlawController(OverhaulFlawBiz biz, OverhaulFlawService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 生成检修疵点记录表
     *
     * @param postOverhaulFlawVo 生成检修疵点记录表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增检修疵点记录表")
    public RestResult<String> add(@RequestBody @Valid OverhaulFlawPostVo postOverhaulFlawVo) {
        log.info("OverhaulFlawController#add,请求参数信息为postOverhaulFlawVo:{}", JsonUtils.toJsonString(postOverhaulFlawVo));

        // 1、新增处理
        OverhaulFlawAddDto addDto = OverhaulFlawMapper.INSTANCE.postVo2Dto(postOverhaulFlawVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 更新检修疵点记录表
     *
     * @param putOverhaulFlawVo 更新检修疵点记录表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新检修疵点记录表")
    public RestResult<String> update(@RequestBody @Valid OverhaulFlawPutVo putOverhaulFlawVo) {
        log.info("OverhaulFlawController#update,请求参数信息为putOverhaulFlawVo:{}", JsonUtils.toJsonString(putOverhaulFlawVo));

        // 1、更新处理
        OverhaulFlawModifyDto modifyDto = OverhaulFlawMapper.INSTANCE.putVo2Dto(putOverhaulFlawVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 分页查询检修疵点记录表列表
     *
     * @param queryOverhaulFlawVo 查询检修疵点记录表vo
     * @return 检修疵点记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询检修疵点记录表列表")
    public RestResult<List<OverhaulFlawGetVo>> queryPage(@RequestBody @Valid OverhaulFlawQueryVo queryOverhaulFlawVo) {
        log.info("OverhaulFlawController#queryPage,请求参数信息为queryOverhaulFlawVo:{}", JsonUtils.toJsonString(queryOverhaulFlawVo));

        //1、信息转换处理
        OverhaulFlawQueryDto queryOverhaulFlawDto = OverhaulFlawMapper.INSTANCE.queryVo2Dto(queryOverhaulFlawVo);

        //2、查询处理
        PageInfo<OverhaulFlawViewDto> pageInfo = service.queryOverhaulFlawPage(queryOverhaulFlawDto);

        List<OverhaulFlawGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OverhaulFlawMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询检修疵点记录表列表（不分页）
     *
     * @param queryOverhaulFlawVo 查询检修疵点记录表vo
     * @return 检修疵点记录表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询检修疵点记录表列表")
    public RestResult<List<OverhaulFlawGetVo>> queryList(@RequestBody @Valid OverhaulFlawQueryVo queryOverhaulFlawVo) {
        log.info("OverhaulFlawController#queryList,请求参数信息为queryOverhaulFlawVo:{}", JsonUtils.toJsonString(queryOverhaulFlawVo));

        //1、信息转换处理
        OverhaulFlawQueryDto queryOverhaulFlawDto = OverhaulFlawMapper.INSTANCE.queryVo2Dto(queryOverhaulFlawVo);

        //2、查询处理
        List<OverhaulFlaw> viewDtoList = biz.queryList(queryOverhaulFlawDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        List<OverhaulFlawGetVo> getVoList = OverhaulFlawMapper.INSTANCE.entityList2VoList(viewDtoList);

        return RestResult.success(getVoList);
    }

    /**
     * 查询检修疵点记录表详情
     *
     * @param id 检修疵点记录表ID
     * @return 检修疵点记录表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据检修疵点记录表ID查询检修疵点记录表详情")
    public RestResult<OverhaulFlawGetVo> queryById(@PathVariable String id) {
        log.info("OverhaulFlawController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        OverhaulFlaw viewOverhaulFlawDto = biz.queryById(id);
        if (viewOverhaulFlawDto == null) {
            return RestResult.success(null);
        }

        OverhaulFlawGetVo getOverhaulFlawVo = OverhaulFlawMapper.INSTANCE.entity2Vo(viewOverhaulFlawDto);
        return RestResult.success(getOverhaulFlawVo);
    }

    /**
     * 导出检修疵点记录表列表
     *
     * @param param 导出检修疵点记录表列表
     * @return 导出检修疵点记录表列表
     */
    @PostMapping("/export")
    @Operation(summary = "导出检修疵点记录表列表")
    public void export(@RequestBody @Valid OverhaulFlawQueryVo param, HttpServletResponse response) {
        service.export(OverhaulFlawMapper.INSTANCE.queryVo2Dto(param), response);
    }

    /**
     * 根据衣架ID查询单件流已做和未做的质检工序信息
     *
     * @param queryVo 衣架ID
     * @return 衣架号对应单件流工序信息
     */
    @PostMapping("/queryFlawsByCarrierId")
    @Operation(summary = "根据衣架ID查询已做/未做的质检工序")
    public RestResult<List<OverhaulFlawGetVo>> queryOverhaulFlawsByCarrierId(@RequestBody @Valid OverhaulFlawCarrierQueryVo queryVo) {
        // 根据衣架ID查询信息
        List<OverhaulFlaw> overhaulFlawList = service.queryOverhaulFlawsByCarrierId(queryVo.getCarrierId());
        if (CollUtil.isEmpty(overhaulFlawList)) {
            return RestResult.success(null);
        }

        // 信息转换处理
        List<OverhaulFlawGetVo> overhaulFlawVoList = OverhaulFlawMapper.INSTANCE.entityList2VoList(overhaulFlawList);

        if (CollUtil.isEmpty(overhaulFlawVoList)) {
            return RestResult.success(overhaulFlawVoList);
        }

        // 处理前端展示内容
        Boolean rowColorFlag = Boolean.TRUE;
        for (OverhaulFlawGetVo overhaulFlawGetVo : overhaulFlawVoList) {
            // 完成状态转换
            if (Objects.equals(overhaulFlawGetVo.getFinishStatus(), Boolean.TRUE)) {
                overhaulFlawGetVo.setFinishStatusName("是");

                // 最后完成工序标红行
                if (rowColorFlag) {
                    overhaulFlawGetVo.setRowColorType("1");
                    rowColorFlag = Boolean.FALSE;
                }

                continue;
            }

            overhaulFlawGetVo.setFinishStatusName("否");
        }

        // 返回查询数据
        return RestResult.success(overhaulFlawVoList);
    }
}
