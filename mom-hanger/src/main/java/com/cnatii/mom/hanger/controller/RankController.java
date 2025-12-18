package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.hanger.dto.add.RankAddDto;
import com.cnatii.mom.common.hanger.dto.add.RankSyncAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.*;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.hanger.biz.RankBiz;
import com.cnatii.mom.hanger.biz.YieldDayBiz;
import com.cnatii.mom.hanger.entity.Rank;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.RankMapper;
import com.cnatii.mom.hanger.service.RankService;
import com.cnatii.mom.hanger.vo.RankTestRedisVo;
import com.cnatii.mom.hanger.vo.RankTestVo;
import com.cnatii.mom.hanger.vo.input.RankDoneVo;
import com.cnatii.mom.hanger.vo.input.RankPostVo;
import com.cnatii.mom.hanger.vo.input.RankPutVo;
import com.cnatii.mom.hanger.vo.input.RankSyncPostVo;
import com.cnatii.mom.hanger.vo.output.RankGetVo;
import com.cnatii.mom.hanger.vo.output.RankImageProcessGetVo;
import com.cnatii.mom.hanger.vo.output.RankProcessLineBalanceGetVo;
import com.cnatii.mom.hanger.vo.output.RankUserBalanceGetVo;
import com.cnatii.mom.hanger.vo.query.RankQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 人机排位主表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rank")
@Tag(name = "人机排位主表")
public class RankController {

    @Resource
    private RankBiz biz;

    @Resource
    private RankService rankService;

    @Resource
    private YieldDayBiz hangerYieldDayBiz;

    @Resource
    private ProductModelClient modelClient;

    /**
     * 生成人机排位主表
     *
     * @param postRankVo 生成人机排位主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增人机排位主表")
    public RestResult<String> add(@RequestBody @Valid RankPostVo postRankVo) {
        log.info("RankController#add,请求参数信息为postRankVo:{}", JsonUtils.toJsonString(postRankVo));

        // 1、新增处理
        RankAddDto addDto = RankMapper.INSTANCE.postVo2Dto(postRankVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新人机排位主表
     *
     * @param putRankVo 更新人机排位主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新人机排位主表")
    public RestResult<String> update(@RequestBody @Valid RankPutVo putRankVo) {
        log.info("RankController#update,请求参数信息为putRankVo:{}", JsonUtils.toJsonString(putRankVo));

        // 1、更新处理
        RankModifyDto modifyDto = RankMapper.INSTANCE.putVo2Dto(putRankVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除人机排位主表
     *
     * @param id 人机排位主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除人机排位主表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("RankController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询人机排位主表列表
     *
     * @param queryRankVo 查询人机排位主表vo
     * @return 人机排位主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询人机排位主表列表")
    public RestResult<List<RankGetVo>> queryPage(@RequestBody @Valid RankQueryVo queryRankVo) {
        log.info("RankController#queryPage,请求参数信息为queryRankVo:{}", JsonUtils.toJsonString(queryRankVo));

        //1、信息转换处理
        RankQueryDto queryRankDto = RankMapper.INSTANCE.queryVo2Dto(queryRankVo);

        //2、查询处理
        PageInfo<RankViewDto> pageInfo = rankService.queryPage(queryRankDto);

        List<RankGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RankMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询人机排位主表列表（不分页）
     *
     * @param queryRankVo 查询人机排位主表vo
     * @return 人机排位主表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询人机排位主表列表")
    public RestResult<List<RankGetVo>> queryList(@RequestBody @Valid RankQueryVo queryRankVo) {
        log.info("RankController#queryList,请求参数信息为queryRankVo:{}", JsonUtils.toJsonString(queryRankVo));

        //1、信息转换处理
        RankQueryDto queryRankDto = RankMapper.INSTANCE.queryVo2Dto(queryRankVo);

        //2、查询处理
        List<Rank> viewDtoList = biz.queryList(queryRankDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankGetVo> getVoList = RankMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 根据条件查询可以拷贝的人机排位列表
     *
     * @param queryRankVo 查询秩vo
     * @return {@link RestResult }<{@link RankGetVo }>
     */
    @PostMapping("/queryCopyList")
    @Operation(summary = "根据条件查询可以拷贝的人机排位列表")
    public RestResult<List<RankGetVo>> queryCopyList(@RequestBody @Valid RankQueryVo queryRankVo){
        log.info("RankController#queryList,请求参数信息为queryRankVo:{}", JsonUtils.toJsonString(queryRankVo));

        //1、信息转换处理
        RankQueryDto queryRankDto = RankMapper.INSTANCE.queryVo2Dto(queryRankVo);

        //2、查询处理
        PageInfo<RankViewDto> pageInfo = rankService.queryCopyList(queryRankDto);

        List<RankGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RankMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询人机排位主表详情
     *
     * @param id 人机排位主表ID
     * @return 人机排位主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据人机排位主表ID查询人机排位主表详情")
    public RestResult<RankGetVo> queryById(@PathVariable String id) {
        log.info("RankController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        RankViewDto rankViewDto = rankService.queryById(id);
        if (rankViewDto == null) {
            return RestResult.success(null);
        }

        RankGetVo getRankVo = RankMapper.INSTANCE.viewDto2Vo(rankViewDto);
        return RestResult.success(getRankVo);
    }


    /**
     * 人机排位完成
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/done")
    @Operation(summary = "人机排位完成")
    public RestResult<String> done(@RequestBody RankDoneVo requestVo) {
        log.info("RankController#allSave,请求参数信息为postVo:{}", JSONUtil.toJsonStr(requestVo));

        RankModifyDto modifyDto = RankMapper.INSTANCE.doneVo2ModifyDto(requestVo);

        Boolean doneFlag = rankService.done(modifyDto);

        return doneFlag ? RestResult.success("修改状态成功") : RestResult.fail("修改状态失败");
    }


    /**
     * 人机排位拷贝功能
     *
     * @param rankPostVo 职务vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/copyRank")
    @Operation(summary = "人机排位拷贝功能")
    public RestResult<String> copyRank(@RequestBody RankPostVo rankPostVo){
        RankAddDto rankAddDto = RankMapper.INSTANCE.postVo2Dto(rankPostVo);
        Boolean copyFlag = rankService.copyRank(rankAddDto);
        return copyFlag?RestResult.success("拷贝成功"):RestResult.fail("拷贝失败");
    }

    /**
     * 人机排位拷贝校验功能
     *
     * @param rankPostVo 职务vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/checkCopyProcess")
    @Operation(summary = "人机排位拷贝校验功能")
    public RestResult<String> checkCopyProcess(@RequestBody RankPostVo rankPostVo){
        RankAddDto rankAddDto = RankMapper.INSTANCE.postVo2Dto(rankPostVo);
        String checkStr = rankService.checkCopyProcess(rankAddDto);
        return RestResult.success(checkStr);
    }


    /**
     * 人机排位任务新增同步接口
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/syncRank")
    @Operation(summary = "同步生成人机排位任务接口")
    public RestResult<String> syncRank(@RequestBody RankSyncPostVo postVo) {
        log.info("RankController#syncRank,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));

        RankSyncAddDto rankSyncAddDto = RankMapper.INSTANCE.addSyncVo2Dto(postVo);

        rankService.addSync(rankSyncAddDto);

        return RestResult.success("同步成功");
    }

    /**
     * 排位图-工序
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link List}<{@link RankImageProcessGetVo}>>
     */
    @PostMapping("/rankImageProcess")
    @Operation(summary = "排位图-工序")
    public RestResult<List<RankImageProcessGetVo>> rankImageProcess(@RequestBody RankQueryVo queryVo) {
        log.info("RankController#rankImageProcess,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(queryVo));

        RankQueryDto rankQueryDto = RankMapper.INSTANCE.queryVo2Dto(queryVo);

        List<RankImageProcessViewDto> viewDtoList = rankService.rankImageProcess(rankQueryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankImageProcessGetVo> getVoList = RankMapper.INSTANCE.rankImageProcessViewDto2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 员工线平衡接口
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<>
     */
    @PostMapping("/rankUserBalance")
    @Operation(summary = "员工线平衡")
    public RestResult<List<RankUserBalanceGetVo>> rankUserBalance(@RequestBody RankQueryVo queryVo) {
        log.info("RankController#rankUserBalance,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(queryVo));

        RankQueryDto rankQueryDto = RankMapper.INSTANCE.queryVo2Dto(queryVo);

        List<RankUserBalanceViewDto> viewDtoList = rankService.rankUserBalance(rankQueryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankUserBalanceGetVo> getVoList = RankMapper.INSTANCE.rankUserBalanceViewDto2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 工序线平衡列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/rankProcessLineBalance")
    @Operation(summary = "工序线平衡列表")
    public RestResult<List<RankProcessLineBalanceGetVo>> rankProcessLineBalance(@RequestBody RankQueryVo queryVo) {
        log.info("RankController#rankProcessLineBalance,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(queryVo));

        RankQueryDto rankQueryDto = RankMapper.INSTANCE.queryVo2Dto(queryVo);

        List<RankProcessLineBalanceViewDto> viewDtoList = rankService.rankProcessLineBalance(rankQueryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankProcessLineBalanceGetVo> getVoList = RankMapper.INSTANCE.rankLineBalanceViewDto2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 初始化数据
     *
     * @param rankTestVo 秩检验vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/testInitData")
    @Operation(summary = "初始化数据(款式工序流已经有了同步入口，相关初始化代码已注销，仅可同步人机排位)")
    @RepeatSubmit
    public RestResult<String> testInitData(@RequestBody RankTestVo rankTestVo) {
        rankService.initData(rankTestVo);
        return RestResult.success("初始化成功");
    }

    /**
     * 撤销人机排位记录
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/undoRank")
    @Operation(summary = "撤销人机排位记录")
    @RepeatSubmit
    public RestResult<String> undoRank(@RequestBody RankQueryVo queryVo){
        if (StrUtil.isBlank(queryVo.getRankId())) {
            return RestResult.fail("人机排位主键不能为空");
        }
        Boolean undoFlag = rankService.undoRank(queryVo.getRankId());
        return undoFlag ? RestResult.success("撤销成功") : RestResult.fail("撤销失败");
    }


    /**
     * 修改班组
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/updateDept")
    @Operation(summary = "修改部门班组")
    public RestResult<String> updateDept(@RequestBody RankPutVo putVo){
        RankModifyDto rankModifyDto = RankMapper.INSTANCE.putVo2Dto(putVo);
        rankService.updateDept(rankModifyDto);
        return RestResult.success("修改成功");
    }



    /**
     * 补录人机redis信息切线时使用
     */
    @PostMapping("/testRedisRank")
    public void testRedisRank(@RequestBody RankTestRedisVo rankTestRedisVo) {
        rankService.testRedisRank(rankTestRedisVo);
    }

    @PostMapping("/fixRankProductData")
    @Operation(summary = "修复人机排位记录的开始生产时间")
    public RestResult<String> fixRankProductData(){
        List<Rank> ranks = biz.queryList(RankQueryDto.builder().status(RankStatus.IN_PRODUCTION.getCode())
                .nullProductDateFlag(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(ranks)) {
            List<YieldDayViewDto> yieldDayViewDtoList = hangerYieldDayBiz.queryFirstReportDate(YieldDayQueryDto.builder().processLibCode(DefaultProcess.GROUP_CHECK.getCode()).build());
            Map<String, YieldDayViewDto> yieldDayMap = null;
            if (CollUtil.isNotEmpty(yieldDayViewDtoList)) {
                yieldDayMap = yieldDayViewDtoList.stream().collect(Collectors.toMap(i -> i.getRankLineId() + i.getArticleNo(), Function.identity()));
            }

            List<Rank> updateList = new ArrayList<>();
            for (Rank rank : ranks) {
                if (CollUtil.isNotEmpty(yieldDayMap) && yieldDayMap.containsKey(rank.getLineId() + rank.getArticleNo())) {
                    rank.setProductDate(yieldDayMap.get(rank.getLineId() + rank.getArticleNo()).getDayDate());
                    updateList.add(rank);
                }
            }
            if (CollUtil.isNotEmpty(updateList)) {
                biz.updateBatchById(updateList);
            }
        }
        return RestResult.success("修复完成");
    }


    @PostMapping("/fixRankStageAndQuarter")
    @Operation(summary = "修复人机排位记录的阶段和季度")
    public RestResult<String> fixRankStageAndQuarter(){
        List<Rank> ranks = biz.queryList(RankQueryDto.builder().blankQuarterFlag(Boolean.TRUE).blankStageFlag(Boolean.TRUE).build());
        Map<String, ModelViewDto> modelMap = null;
        List<Rank> batchUpdateList = new ArrayList<>();
        if (CollUtil.isNotEmpty(ranks)) {
            List<String> modelIdList = ranks.stream().map(Rank::getModelId).distinct().toList();
            List<ModelViewDto> modelList = modelClient.queryAllModelList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelList)) {
                modelMap = modelList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
            }

            for (Rank rank : ranks) {
                if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(rank.getModelId())) {
                    ModelViewDto modelViewDto = modelMap.get(rank.getModelId());
                    rank.setStageCode(modelViewDto.getStageDictionaryDetailCode());
                    rank.setStageName(modelViewDto.getStageDictionaryDetailName());
                    rank.setQuarterCode(modelViewDto.getQuarterDictionaryDetailCode());
                    rank.setQuarterName(modelViewDto.getQuarterDictionaryDetailName());
                    batchUpdateList.add(rank);
                }
            }
        }
        if (CollUtil.isNotEmpty(batchUpdateList)) {
            biz.updateBatchById(batchUpdateList);
        }
        return RestResult.success("修复完成");
    }

}
