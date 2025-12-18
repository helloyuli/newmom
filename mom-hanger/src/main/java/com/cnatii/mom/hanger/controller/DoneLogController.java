package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.DoneLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DoneLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DoneLogQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DoneLogViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.biz.DoneLogBiz;
import com.cnatii.mom.hanger.biz.RankProcessFlowBiz;
import com.cnatii.mom.hanger.biz.StationBiz;
import com.cnatii.mom.hanger.entity.DoneLog;
import com.cnatii.mom.hanger.entity.RankProcessFlow;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.mapper.DoneLogMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.DoneLogService;
import com.cnatii.mom.hanger.vo.input.DoneLogPostVo;
import com.cnatii.mom.hanger.vo.input.DoneLogPutVo;
import com.cnatii.mom.hanger.vo.output.DoneLogGetVo;
import com.cnatii.mom.hanger.vo.query.DoneLogCarrierQueryVo;
import com.cnatii.mom.hanger.vo.query.DoneLogQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 吊挂完工流水表信息 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-12-02
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/done-log")
@Tag(name = "吊挂完工流水表信息")
public class DoneLogController {

    private final DoneLogBiz biz;

    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;

    @Resource
    private DoneLogService doneLogService;

    @Resource
    private StationBiz stationBiz;

    @Autowired(required = false)
    public DoneLogController(DoneLogBiz biz) {
        this.biz = biz;
    }

    /**
     * 生成吊挂完工流水表信息
     *
     * @param postDoneLogVo 生成吊挂完工流水表信息vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂完工流水表信息")
    public RestResult<String> add(@RequestBody @Valid DoneLogPostVo postDoneLogVo) {
        log.info("DoneLogController#add,请求参数信息为postDoneLogVo:{}", JsonUtils.toJsonString(postDoneLogVo));

        // 1、新增处理
        DoneLogAddDto addDto = DoneLogMapper.INSTANCE.postVo2Dto(postDoneLogVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新吊挂完工流水表信息
     *
     * @param putDoneLogVo 更新吊挂完工流水表信息vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新吊挂完工流水表信息")
    public RestResult<String> update(@RequestBody @Valid DoneLogPutVo putDoneLogVo) {
        log.info("DoneLogController#update,请求参数信息为putDoneLogVo:{}", JsonUtils.toJsonString(putDoneLogVo));

        // 1、更新处理
        DoneLogModifyDto modifyDto = DoneLogMapper.INSTANCE.putVo2Dto(putDoneLogVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除吊挂完工流水表信息
     *
     * @param id 吊挂完工流水表信息Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除吊挂完工流水表信息")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("DoneLogController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询吊挂完工流水表信息列表
     *
     * @param queryDoneLogVo 查询吊挂完工流水表信息vo
     * @return 吊挂完工流水表信息列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂完工流水表信息列表")
    public RestResult<List<DoneLogGetVo>> queryPage(@RequestBody @Valid DoneLogQueryVo queryDoneLogVo) {
        log.info("DoneLogController#queryPage,请求参数信息为queryDoneLogVo:{}", JsonUtils.toJsonString(queryDoneLogVo));

        //1、信息转换处理
        DoneLogQueryDto queryDoneLogDto = DoneLogMapper.INSTANCE.queryVo2Dto(queryDoneLogVo);

        //2、查询处理
        PageInfo<DoneLogViewDto> pageInfo = biz.queryDoneLogPage(queryDoneLogDto);

        List<DoneLogGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DoneLogMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询吊挂完工流水表信息列表（不分页）
     *
     * @param queryDoneLogVo 查询吊挂完工流水表信息vo
     * @return 吊挂完工流水表信息列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询吊挂完工流水表信息列表")
    public RestResult<List<DoneLogGetVo>> queryList(@RequestBody @Valid DoneLogQueryVo queryDoneLogVo) {
        log.info("DoneLogController#queryList,请求参数信息为queryDoneLogVo:{}", JsonUtils.toJsonString(queryDoneLogVo));

        //1、信息转换处理
        DoneLogQueryDto queryDoneLogDto = DoneLogMapper.INSTANCE.queryVo2Dto(queryDoneLogVo);

        //2、查询处理
        List<DoneLog> viewDtoList = biz.queryList(queryDoneLogDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DoneLogGetVo> getVoList = DoneLogMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询吊挂完工流水表信息详情
     *
     * @param id 吊挂完工流水表信息ID
     * @return 吊挂完工流水表信息信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂完工流水表信息ID查询吊挂完工流水表信息详情")
    public RestResult<DoneLogGetVo> queryById(@PathVariable String id) {
        log.info("DoneLogController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DoneLog viewDoneLogDto = biz.queryById(id);
        if (viewDoneLogDto == null) {
            return RestResult.success(null);
        }

        DoneLogGetVo getDoneLogVo = DoneLogMapper.INSTANCE.entity2Vo(viewDoneLogDto);
        return RestResult.success(getDoneLogVo);
    }

    /**
     * 查询吊挂已完成/未完成流水表信息列表
     *
     * @param queryVo 查询吊挂完工流水表信息vo
     * @return 吊挂完工流水表信息列表
     */
    @PostMapping("/queryByCarrier")
    @Operation(summary = "查询吊挂已完成/未完成流水表信息列表")
    public RestResult<List<DoneLogGetVo>> queryByCarrier(@RequestBody @Valid DoneLogCarrierQueryVo queryVo) {
        // 1.根据条件查询已做工序信息
        List<DoneLog> doneLogViewDtoList = doneLogService.queryByCarrier(queryVo);

        if (CollUtil.isEmpty(doneLogViewDtoList)) {
            return RestResult.success(null);
        }

        List<DoneLogGetVo> doneLogGetVoList = DoneLogMapper.INSTANCE.entityList2VoList(doneLogViewDtoList);

        // 2.处理前端返回数据
        Boolean rowColorFlag = Boolean.TRUE;
        for (DoneLogGetVo doneLogGetVo : doneLogGetVoList) {
            // 查询出来的都是已经完工的数据
            doneLogGetVo.setFinishStatus("是");

            // 最后完成工序标红行
            if (rowColorFlag) {
                doneLogGetVo.setRowColorType("1");
                rowColorFlag = Boolean.FALSE;
            }

            // 处理上一站和下一站前端显示内容
            if (StrUtil.isNotBlank(doneLogGetVo.getPrevStationId())){
                Station prevStation = stationBiz.queryById(doneLogGetVo.getPrevStationId());
                doneLogGetVo.setPrevStationCode(prevStation.getStationCode());
            }

            if (StrUtil.isNotBlank(doneLogGetVo.getNextStationId())){
                Station nextStation = stationBiz.queryById(doneLogGetVo.getNextStationId());
                doneLogGetVo.setNextStationCode(nextStation.getStationCode());
            }
        }

        // 3.封装未完成工序
        enclosureNoDoneLog(doneLogGetVoList);

        // 4.返回数据处理结果
        return RestResult.success(doneLogGetVoList);
    }

    /**
     * 封装未完成工序
     *
     * @param doneLogGetVoList
     */
    private void enclosureNoDoneLog(List<DoneLogGetVo> doneLogGetVoList) {
        // 抽取已完成工序编码
        Map<String, DoneLogGetVo> doneLogGetVoMap = doneLogGetVoList.stream().collect(Collectors.toMap(DoneLogGetVo::getProcessLibCode,
                Function.identity(), (oldValue, newValue) -> oldValue));

        // 根据人机ID查询对应的工序流
        DoneLogGetVo doneLogGetVo = doneLogGetVoList.get(0);

        RankProcessFlowQueryDto queryRankProcessFlowDto = RankProcessFlowQueryDto.builder()
                .eqRankId(doneLogGetVo.getRankId())
                .lineType((byte) 1)
                .build();
        List<RankProcessFlow> rankProcessFlowList = rankProcessFlowBiz.queryList(queryRankProcessFlowDto);

        if (CollUtil.isEmpty(rankProcessFlowList)) {
            return;
        }

        // 遍历排除已做工序信息
        List<RankProcessFlow> processFlows = new ArrayList<>();
        for (RankProcessFlow rankProcessFlow : rankProcessFlowList) {
            if (!Optional.ofNullable(doneLogGetVoMap.get(rankProcessFlow.getProcessCode())).isEmpty()) {
                continue;
            }

            processFlows.add(rankProcessFlow);
        }

        if (CollUtil.isEmpty(processFlows)) {
            return;
        }

        // 使用匿名内部类实现Comparator接口,顺序号进行倒序排列
        Collections.sort(processFlows, new Comparator<RankProcessFlow>() {
            @Override
            public int compare(RankProcessFlow s1, RankProcessFlow s2) {
                return Integer.compare(s2.getSortNum(), s1.getSortNum());
            }
        });

        // 重新组装需要返回前端的展示内容
        List<DoneLogGetVo> doneLogGetVos = new ArrayList<>();
        for (RankProcessFlow rankProcessFlow : processFlows) {
            DoneLogGetVo getVo = new DoneLogGetVo();
            getVo.setProcessLibName(rankProcessFlow.getProcessName());
            getVo.setProcessLibCode(rankProcessFlow.getProcessCode());
            getVo.setSortNum(rankProcessFlow.getSortNum());
            getVo.setFinishStatus("否");

            doneLogGetVos.add(getVo);
        }

        // 把未完成工序和已完成工序合并展示
        doneLogGetVoList.addAll(0, doneLogGetVos);
    }
}
