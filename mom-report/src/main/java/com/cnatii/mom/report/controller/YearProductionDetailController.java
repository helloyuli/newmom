package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.YearProductionDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.YearProductionDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.YearProductionDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionDetailViewDto;
import com.cnatii.mom.report.biz.YearProductionDetailBiz;
import com.cnatii.mom.report.entity.YearProductionDetail;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.YearProductionDetailMapper;
import com.cnatii.mom.report.vo.input.YearProductionDetailPostVo;
import com.cnatii.mom.report.vo.input.YearProductionDetailPutVo;
import com.cnatii.mom.report.vo.output.YearProductionDetailGetVo;
import com.cnatii.mom.report.vo.query.YearProductionDetailQueryVo;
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
 * 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据 前端控制器
 * </p>
 *
 * @author sxm
 * @since 2024-04-22
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/year-production-detail")
@Tag(name = "年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据")
public class YearProductionDetailController {

    private final YearProductionDetailBiz biz;

    @Autowired(required = false)
    public YearProductionDetailController(YearProductionDetailBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据
     *
     * @param postYearProductionDetailVo 生成年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据")
    public RestResult<String> add(@RequestBody @Valid YearProductionDetailPostVo postYearProductionDetailVo) {

        // 1、新增处理
        YearProductionDetailAddDto addDto = YearProductionDetailMapper.INSTANCE.postVo2Dto(postYearProductionDetailVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据
     *
     * @param putYearProductionDetailVo 更新年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据")
    public RestResult<String> update(@RequestBody @Valid YearProductionDetailPutVo putYearProductionDetailVo) {

        // 1、更新处理
        YearProductionDetailModifyDto modifyDto = YearProductionDetailMapper.INSTANCE.putVo2Dto(putYearProductionDetailVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据
     *
     * @param id 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表
     *
     * @param queryYearProductionDetailVo 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据vo
     * @return 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表")
    public RestResult<List<YearProductionDetailGetVo>> queryPage(@RequestBody @Valid YearProductionDetailQueryVo queryYearProductionDetailVo) {

        //1、信息转换处理
        YearProductionDetailQueryDto queryYearProductionDetailDto = YearProductionDetailMapper.INSTANCE.queryVo2Dto(queryYearProductionDetailVo);

        //2、查询处理
        PageInfo<YearProductionDetailViewDto> pageInfo = biz.queryYearProductionDetailPage(queryYearProductionDetailDto);

        List<YearProductionDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = YearProductionDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表（不分页）
     *
     * @param queryYearProductionDetailVo 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据vo
     * @return 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表")
    public RestResult<List<YearProductionDetailGetVo>> queryList(@RequestBody @Valid YearProductionDetailQueryVo queryYearProductionDetailVo) {

        //1、信息转换处理
        YearProductionDetailQueryDto queryYearProductionDetailDto = YearProductionDetailMapper.INSTANCE.queryVo2Dto(queryYearProductionDetailVo);

        //2、查询处理
        List<YearProductionDetail> viewDtoList = biz.queryList(queryYearProductionDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<YearProductionDetailGetVo> getVoList = YearProductionDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据详情
     *
     * @param id 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据ID
     * @return 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据ID查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据详情")
    public RestResult<YearProductionDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        YearProductionDetail viewYearProductionDetailDto = biz.queryById(id);
        if (viewYearProductionDetailDto == null) {
            return RestResult.success(null);
        }

        YearProductionDetailGetVo getYearProductionDetailVo = YearProductionDetailMapper.INSTANCE.entity2Vo(viewYearProductionDetailDto);
        return RestResult.success(getYearProductionDetailVo);
    }

}
