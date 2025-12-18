package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.hanger.RankReflowFlag;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.*;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.mapper.RankProcessFlowLogMapper;
import com.cnatii.mom.hanger.mapper.RankProcessFlowMapper;
import com.cnatii.mom.hanger.service.RankLogService;
import com.cnatii.mom.hanger.service.RankProcessFlowService;
import com.cnatii.mom.hanger.vo.output.RankProcessFlowExportVo;
import com.cnatii.mom.hanger.vo.query.RankProcessFlowAsyncVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 人机排位工序流 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Service
@Slf4j
public class RankProcessFlowServiceImpl implements RankProcessFlowService {

    @Resource
    private RankProcessFlowBiz biz;
    @Resource
    private ProcessFlowBiz processFlowBiz;
    @Resource
    private RankBiz rankBiz;
    @Resource
    private RankProcessFlowLogBiz rankProcessFlowLogBiz;
    @Resource
    private RankStationProcessBiz rankStationProcessBiz;
    @Resource
    private RankLogService rankLogService;
    @Resource
    private RankStationBiz rankStationBiz;
    @Resource
    private MesApi mesApi;
    @Resource
    private CommonLogic commonLogic;

    /**
     * @describe 从款式工序流同步到人机排位工序流
     * @author sxm
     * @date 2024/1/6 15:00
     **/
    @Override
    public void syncHangerRankProcessFlow(String modelId, String articleNo) {
        // 根据款式及货号加载款式工序流
        List<ProcessFlow> processFlowList = processFlowBiz.queryList(ProcessFlowQueryDto.builder().eqModelId(modelId).articleNo(articleNo).build());
        if (CollUtil.isEmpty(processFlowList)) {
            return;
        }
        // 根据货号分组
        Map<String, List<ProcessFlow>> groupArticleNoAprocessFlowMap = processFlowList.stream().collect(Collectors.groupingBy(ProcessFlow::getArticleNo));
        // 查询该款式及货号的人机排位
        List<Rank> rankList = rankBiz.queryList(RankQueryDto.builder().eqModelId(modelId).eqArticleNo(articleNo).build());
        if (CollUtil.isEmpty(rankList)) {
            return;
        }
        for (Rank rank : rankList) {
            RankProcessFlowLog rankProcessFlowLog = rankProcessFlowLogBiz.queryByModel(RankProcessFlowLogQueryDto.builder()
                    .rankId(rank.getId())
                    .build());
            // 如果该人机排位状态不为未维护则不同步
            if (rank.getStatus() > RankStatus.WAIT_ALLOCATION.getCode()) {
                continue;
            }
            // 已存在日志说明该人机排位工序流已经修改过，修改过的工序流不进行同步
            if (rankProcessFlowLog != null) {
                continue;
            }
            // 将该人机工序流删除
            List<RankProcessFlow> rankProcessFlowList = biz.queryList(RankProcessFlowQueryDto.builder().eqRankId(rank.getId()).build());
            if (CollUtil.isNotEmpty(rankProcessFlowList)) {
                rankProcessFlowList.stream().map(RankProcessFlow::getId).toList().forEach(biz::delete);
            }
            // 拿到当前人机排位货号的款式工序流
            List<ProcessFlow> modelProcessFlowList = groupArticleNoAprocessFlowMap.get(rank.getArticleNo());
            List<RankProcessFlowAddDto> addList = RankProcessFlowMapper.INSTANCE.entity2AddList(modelProcessFlowList);
            addList.forEach(item -> {
                item.setRankId(rank.getId());
                item.setId(IdUtil.getSnowflakeNextIdStr());
            });
            // 进行同步
            biz.batchAdd(addList);
        }
    }

    /**
     * @describe 人机排位工序流保存
     * @author sxm
     * @date 2024/1/9 14:29
     **/
    @Override
    public Boolean allSave(RankProcessFlowToAddDto addDto) {
        List<ProcessFlowShowViewDto> allLineList = addDto.getAllLineList();
        if (CollUtil.isEmpty(allLineList)) {
            throw new ServiceException("数据异常");
        }
        List<RankProcessFlow> batchUpdateList = new ArrayList<>();
        for (ProcessFlowShowViewDto processFlowShowViewDto : allLineList) {
            if (CollUtil.isNotEmpty(processFlowShowViewDto.getProcessLibList())) {
                List<RankProcessFlow> processFlows = RankProcessFlowMapper.INSTANCE.modelToRank(processFlowShowViewDto.getProcessLibList());
                batchUpdateList.addAll(processFlows);
            }
        }

        // 前台没传rankId，通过id去获取
        RankProcessFlow rankProcessFlow = biz.queryById(batchUpdateList.iterator().next().getId());

        boolean bool = biz.updateBatchById(batchUpdateList);
        if (bool && addDto.getFlowLogGetVo() != null) {
            String logNo = "LOG" + DateUtil.current();
            RankProcessFlowLogViewDto flowLogViewDto = addDto.getFlowLogGetVo();
            saveUserChangeLog(flowLogViewDto, logNo, rankProcessFlow.getRankId());
            /* 保存历史
            List<ProcessFlow> processFlows = biz.queryList(ProcessFlowQueryDto.builder().eqModelId(flowLogViewDto.getModelId()).articleNo(flowLogViewDto.getArticleNo()).build());
            saveHis(flowLogViewDto.getModelId(), flowLogViewDto.getArticleNo(), processFlows, logNo);
            */
        }
        return bool;
    }

    @Override
    public List<RankProcessFlowShowViewDto> queryProcessLibFlow(RankProcessFlowQueryDto rankProcessLibQueryDto) {
        if (StrUtil.isBlank(rankProcessLibQueryDto.getRankId())) {
            throw new ServiceException("人机排位主键不能为空");
        }
        if (StrUtil.isBlank(rankProcessLibQueryDto.getModelId())) {
            throw new ServiceException("款式主键不能为空");
        }
        if (StrUtil.isBlank(rankProcessLibQueryDto.getArticleNo())) {
            throw new ServiceException("货号不能为空");
        }
        List<RankProcessFlow> rankProcessFlowList = biz.queryList(rankProcessLibQueryDto);
        if (CollUtil.isEmpty(rankProcessFlowList)) {
            return null;
        }
        List<RankProcessFlowViewDto> processLibViewDtoList = RankProcessFlowMapper.INSTANCE.entityList2ViewDtoList(rankProcessFlowList);
        return initFlow(processLibViewDtoList);
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link RankProcessFlowViewDto}>
     */
    @Override
    public List<RankProcessFlowViewDto> queryList(RankProcessFlowQueryDto queryDto) {
        initQueryVo(queryDto);
        List<RankProcessFlow> rankProcessFlows = biz.queryList(queryDto);
        if (CollUtil.isEmpty(rankProcessFlows)) {
            return null;
        }
        List<RankProcessFlowViewDto> rankProcessFlowViewDtoList = RankProcessFlowMapper.INSTANCE.entityList2ViewDtoList(rankProcessFlows);
        initListResult(rankProcessFlowViewDtoList);
        return rankProcessFlowViewDtoList;
    }

    /**
     * 初始化查询对象
     *
     * @param queryDto 查询dto
     */
    private void initQueryVo(RankProcessFlowQueryDto queryDto) {
        if ((StrUtil.isNotBlank(queryDto.getLineId()) || StrUtil.isNotBlank(queryDto.getDeptId())) && StrUtil.isNotBlank(queryDto.getArticleNo())) {
            Rank rank = rankBiz.queryByModel(RankQueryDto.builder().eqArticleNo(queryDto.getArticleNo()).eqLineId(queryDto.getLineId()).eqDeptId(queryDto.getDeptId()).build());
            if (rank == null) {
                throw new CheckedException("查询不到对应的人机记录");
            }
            queryDto.setEqRankId(rank.getId());
        }
    }

    /**
     * 分页查询工序
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link RankProcessFlowViewDto }>
     */
    @Override
    public PageInfo<RankProcessFlowViewDto> queryPage(RankProcessFlowQueryDto queryDto) {
        initQueryVo(queryDto);
        PageInfo<RankProcessFlowViewDto> pageInfo = biz.queryRankProcessFlowPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 异步流
     *
     * @param asyncVo 异步Vo
     * @return {@link Boolean}
     */
    @Override
    public Boolean asyncFlow(RankProcessFlowAsyncVo asyncVo) {
        //1. 获取所有人机排位主表数据
        List<Rank> ranks = rankBiz.queryList(RankQueryDto.builder().idList(asyncVo.getRankIdList()).build());
        List<RankProcessFlow> saveFlowList = new LinkedList<>();
        for (Rank rank : ranks) {
            //2. 获取款式工序流数据
            List<ProcessFlow> processFlows = processFlowBiz.queryList(ProcessFlowQueryDto.builder().eqModelId(rank.getModelId()).articleNo(rank.getArticleNo()).build());
            //3. 同步款式工序流数据到人机排位工序流
            List<RankProcessFlow> rankProcessFlows = RankProcessFlowMapper.INSTANCE.flowList2RankFlowList(processFlows);
            for (RankProcessFlow rankProcessFlow : rankProcessFlows) {
                rankProcessFlow.setRankId(rank.getId());
            }
            saveFlowList.addAll(rankProcessFlows);
        }
        if (CollUtil.isEmpty(saveFlowList)) {
            return true;
        }
        return biz.saveBatch(saveFlowList);
    }

    /**
     * 修改人机排位工序线内线外类型
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean changeLineType(RankProcessFlowModifyDto modifyDto) {
        //1. 获取当前工序记录
        RankProcessFlow rankProcessFlow = biz.queryById(modifyDto.getId());
        if (rankProcessFlow == null) {
            throw new CheckedException("找不到当前人机排位工序流的对应工序");
        }
        //当前人机的站位下是否存在当前工序
        List<RankStationProcess> rankStationProcesses = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankId(rankProcessFlow.getRankId()).eqProcessId(rankProcessFlow.getProcessId()).build());
        checkHasProcess(rankStationProcesses, rankProcessFlow);
        if (Objects.equals(LineType.OUT_LINE.getCode().byteValue(), modifyDto.getLineType()) && !rankProcessFlow.getLineType().equals(modifyDto.getLineType())) {
            //获取整个工序流
            List<RankProcessFlow> rankProcessFlows = biz.queryList(RankProcessFlowQueryDto.builder().rankId(rankProcessFlow.getRankId()).build());
            //获取最大的排序号
            int maxSortNum = rankProcessFlows.stream().map(RankProcessFlow::getSortNum).max(Integer::compareTo).orElse(0);
            //第一次遍历需要修改为线外的工序的顺序号后移
            for (RankProcessFlow tmpFlowVo : rankProcessFlows) {
                if (tmpFlowVo.getId().equals(modifyDto.getId())) {
                    tmpFlowVo.setSortNum(maxSortNum + 1);
                    tmpFlowVo.setLineType(modifyDto.getLineType());
                }
            }
            //对工序流进行排序
            rankProcessFlows = rankProcessFlows.stream().sorted(Comparator.comparing(RankProcessFlow::getSortNum)).toList();
            //第二次便利，重排顺序号，去除空隙
            for (int i = 0; i < rankProcessFlows.size(); i++) {
                rankProcessFlows.get(i).setSortNum(i + 1);
            }
            //做键值对
            Map<String, RankProcessFlow> rankProcessFlowMap = rankProcessFlows.stream().collect(Collectors.toMap(RankProcessFlow::getProcessId, Function.identity()));
            //获取站位下的所有工序并修改顺序号
            List<RankStationProcess> updateList = new ArrayList<>();
            List<RankStationProcess> rankStationProcessList = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().rankId(rankProcessFlow.getRankId()).build());
            initUpdateList(rankStationProcessList, rankProcessFlowMap, updateList);
            if (CollUtil.isNotEmpty(updateList)) {
                rankStationProcessBiz.updateBatchById(updateList);
            }
            if (CollUtil.isNotEmpty(rankProcessFlows)) {
                biz.updateBatchById(rankProcessFlows);
            }
        } else {
            //2. 修改当前工序的线内线外类型。
            biz.update(new LambdaUpdateWrapper<RankProcessFlow>().set(RankProcessFlow::getLineType, modifyDto.getLineType()).eq(RankProcessFlow::getId, modifyDto.getId()));
            //3. 修改站位下工序的线内线外类型。暂时同步修改站位下工序类型的逻辑先注释掉。
            rankStationProcessBiz.update(new LambdaUpdateWrapper<RankStationProcess>().set(RankStationProcess::getLineType, modifyDto.getLineType()).eq(RankStationProcess::getRankId, rankProcessFlow.getRankId()).eq(RankStationProcess::getProcessId, rankProcessFlow.getProcessId()));
        }
        //4. 记录log
        rankLogService.saveLog(rankProcessFlow.getRankId(), "工序(" + rankProcessFlow.getProcessName() + ")修改站位类型", LineType.getNameByCode(rankProcessFlow.getLineType().intValue()), LineType.getNameByCode(modifyDto.getLineType().intValue()));
        return true;
    }

    /**
     * init更新列表
     *
     * @param rankStationProcessList 排名站过程列表
     * @param rankProcessFlowMap     排名流程图
     * @param updateList             更新列表
     */
    private void initUpdateList(List<RankStationProcess> rankStationProcessList, Map<String, RankProcessFlow> rankProcessFlowMap, List<RankStationProcess> updateList) {
        if (CollUtil.isNotEmpty(rankStationProcessList)) {
            for (RankStationProcess rankStationProcess : rankStationProcessList) {
                if (rankProcessFlowMap.containsKey(rankStationProcess.getProcessId())) {
                    RankProcessFlow tmpProcessFlow = rankProcessFlowMap.get(rankStationProcess.getProcessId());
                    if (!Objects.equals(tmpProcessFlow.getSortNum(), rankStationProcess.getSortNum()) || !Objects.equals(tmpProcessFlow.getLineType(), rankStationProcess.getLineType().byteValue())) {
                        rankStationProcess.setSortNum(tmpProcessFlow.getSortNum());
                        rankStationProcess.setLineType(tmpProcessFlow.getLineType().intValue());
                        updateList.add(rankStationProcess);
                    }
                }
            }
        }
    }

    /**
     * 检查有流程
     *
     * @param rankStationProcesses 排名站流程
     * @param rankProcessFlow      排名流程
     */
    private void checkHasProcess(List<RankStationProcess> rankStationProcesses, RankProcessFlow rankProcessFlow) {
        if (CollUtil.isNotEmpty(rankStationProcesses)) {
            List<String> rankStationIdList = rankStationProcesses.stream().map(RankStationProcess::getRankStationId).distinct().toList();
            List<RankStation> rankStations = rankStationBiz.queryList(RankStationQueryDto.builder().idList(rankStationIdList).build());
            if (CollUtil.isNotEmpty(rankStations)) {
                String allStationName = rankStations.stream().map(RankStation::getStationName).distinct().collect(Collectors.joining(","));
                throw new CheckedException("工序:" + rankProcessFlow.getProcessName() + " 在站位:" + allStationName + " 下存在，请先从站位下删除在修改产线类型(线内/线外)");
            }
        }
    }

    /**
     * 批量修改人机排位工序线内线外类型
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchChangeLineType(RankProcessFlowAddDto addDto) {
        checkBatchChangeLineTypeParam(addDto);
        //获取想要修改线内线外的工序
        List<RankProcessFlow> changeProcessFlows = biz.queryList(RankProcessFlowQueryDto.builder().idList(addDto.getProcessIdList()).build());
        if (CollUtil.isEmpty(changeProcessFlows)) {
            throw new CheckedException("找不到当前人机排位工序流的对应工序");
        }
        List<String> processIdList = changeProcessFlows.stream().map(RankProcessFlow::getProcessId).toList();
        checkExistsProcess(addDto, processIdList);
        if (Objects.equals(LineType.OUT_LINE.getCode().byteValue(), addDto.getLineType())) {
            //获取整个工序流
            List<RankProcessFlow> rankProcessFlows = biz.queryList(RankProcessFlowQueryDto.builder().rankId(addDto.getRankId()).build());
            //获取最大的排序号
            Integer maxSortNum = rankProcessFlows.stream().map(RankProcessFlow::getSortNum).max(Integer::compareTo).orElse(0);
            //第一次遍历需要修改为线外的工序的顺序号后移
            initOutLineType(addDto, rankProcessFlows, maxSortNum);
            //对工序流进行排序
            rankProcessFlows = rankProcessFlows.stream().sorted(Comparator.comparing(RankProcessFlow::getSortNum)).toList();
            //第二次便利，重排顺序号，去除空隙
            for (int i = 0; i < rankProcessFlows.size(); i++) {
                rankProcessFlows.get(i).setSortNum(i + 1);
            }
            //做键值对
            Map<String, RankProcessFlow> rankProcessFlowMap = rankProcessFlows.stream().collect(Collectors.toMap(RankProcessFlow::getProcessId, Function.identity()));
            //获取站位下的所有工序并修改顺序号
            List<RankStationProcess> updateList = new ArrayList<>();
            List<RankStationProcess> rankStationProcessList = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().rankId(addDto.getRankId()).build());
            initUpdateList(rankStationProcessList, rankProcessFlowMap, updateList);
            if (CollUtil.isNotEmpty(updateList)) {
                rankStationProcessBiz.updateBatchById(updateList);
            }
            if (CollUtil.isNotEmpty(rankProcessFlows)) {
                biz.updateBatchById(rankProcessFlows);
            }
        } else {
            //批量更新线内线外
            biz.update(new LambdaUpdateWrapper<RankProcessFlow>().set(RankProcessFlow::getLineType, addDto.getLineType()).in(RankProcessFlow::getId, addDto.getProcessIdList()));
        }
        //记录LOG
        rankLogService.saveLog(addDto.getRankId(), "工序" + changeProcessFlows.stream().map(RankProcessFlow::getProcessName).distinct().collect(Collectors.joining(",")) + "修改工序线内线外类型", null, LineType.getNameByCode(addDto.getLineType().intValue()));
        return true;
    }

    /**
     * init输出线路类型
     *
     * @param addDto           添加dto
     * @param rankProcessFlows 排名流程
     * @param maxSortNum       最大排序数
     */
    private void initOutLineType(RankProcessFlowAddDto addDto, List<RankProcessFlow> rankProcessFlows, Integer maxSortNum) {
        for (RankProcessFlow rankProcessFlow : rankProcessFlows) {
            if (addDto.getProcessIdList().contains(rankProcessFlow.getId()) && !rankProcessFlow.getLineType().equals(addDto.getLineType())) {
                maxSortNum++;
                rankProcessFlow.setSortNum(maxSortNum);
                rankProcessFlow.setLineType(addDto.getLineType());
            }
        }
    }

    /**
     * 检查是否存在进程
     *
     * @param addDto        添加dto
     * @param processIdList 进程id列表
     */
    private void checkExistsProcess(RankProcessFlowAddDto addDto, List<String> processIdList) {
        if (CollUtil.isNotEmpty(processIdList)) {
            List<RankStationProcess> rankStationProcesses = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().rankId(addDto.getRankId()).processIdList(processIdList).build());
            if (CollUtil.isNotEmpty(rankStationProcesses)) {
                throw new CheckedException("工序:" + rankStationProcesses.stream().map(RankStationProcess::getProcessName).distinct().collect(Collectors.joining(",")) + " 在站位下存在，请先从站位下删除在修改产线类型(线内/线外)");
            }
        }
    }

    /**
     * 检查批量更改行类型参数
     *
     * @param addDto 添加dto
     */
    private void checkBatchChangeLineTypeParam(RankProcessFlowAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getProcessIdList())) {
            throw new CheckedException("请选择要修改的工序");
        }
        if (addDto.getLineType() == null) {
            throw new CheckedException("请选择修改后的线内线外类型");
        }
    }

    /**
     * 人机排位工序流导出
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    @Override
    public void exportLineFlow(RankProcessFlowQueryDto queryDto, HttpServletResponse response) {
        //1. 校验参数
        if (StrUtil.isBlank(queryDto.getRankId())) {
            throw new CheckedException("人机排位主键不能为空");
        }
        //查询人机排位主表数据
        Rank rank = rankBiz.queryById(queryDto.getRankId());
        //1.1 按照顺序号排序
        queryDto.setSortColumn("+disableFlag,+lineType,+sortNum");
        //因为数据问题，这里要多用货号去重新限制一次。
        queryDto.setArticleNo(rank.getArticleNo());
        //添加默认的禁用启用状态
        queryDto.setDisableFlag(DisableFlag.ABLE.getCode());
        //2. 查询基本数据源
        List<RankProcessFlow> rankProcessFlows = biz.queryList(queryDto);
        if (CollUtil.isEmpty(rankProcessFlows)) {
            throw new CheckedException("导出的表格为空");
        }

        //3. 拼装数据
        List<RankProcessFlowExportVo> exportList = initExportResult(rankProcessFlows, rank);
        //4. 导出表格
        ExcelUtil.exportExcel(exportList, "人机排位工序流", RankProcessFlowExportVo.class, response);
    }

    /**
     * 人机排位工序流导入更新
     *
     * @param file   文件
     * @param rankId 人机排位主表主键
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean importLineFlow(MultipartFile file, String rankId) {
        List<RankProcessFlowExportVo> rankProcessFlowExportVos = getExportVoList(file);
        //获取当前人机排位的所有工序
        List<RankProcessFlow> rankProcessFlows = biz.queryList(RankProcessFlowQueryDto.builder().eqRankId(rankId).build());
        if (CollUtil.isEmpty(rankProcessFlows)) {
            throw new CheckedException("当前人机排位工序流为空，数据异常");
        }
        long ableProcessCount = rankProcessFlows.stream().filter(i -> DisableFlag.ABLE.getCode().equals(i.getDisableFlag())).count();
        if (ableProcessCount != rankProcessFlowExportVos.size()) {
            throw new CheckedException("导入的工序流和当前工序流存在差异，请重试");
        }
        List<String> checkProcessCodeList = rankProcessFlowExportVos.stream().map(RankProcessFlowExportVo::getProcessCode).toList();
        List<RankProcessFlow> checkList = rankProcessFlows.stream().filter(i -> DisableFlag.ABLE.getCode().equals(i.getDisableFlag()) && !checkProcessCodeList.contains(i.getProcessCode())).toList();
        if (CollUtil.isNotEmpty(checkList)) {
            throw new CheckedException("导入的工序流和当前工序流存在差异，请重试");
        }
        //获取到最大的顺序号
        int maxSortNumber = getMaxSortNumber(rankProcessFlowExportVos);
        Map<String, RankProcessFlowExportVo> sortNumMap = rankProcessFlowExportVos.stream().collect(Collectors.toMap(RankProcessFlowExportVo::getProcessCode, Function.identity()));
        List<RankProcessFlow> changeFlow = new ArrayList<>();
        List<String> beforeStr = new ArrayList<>();
        List<String> afterStr = new ArrayList<>();
        if (CollUtil.isNotEmpty(sortNumMap)) {
            for (RankProcessFlow rankProcessFlow : rankProcessFlows) {
                RankProcessFlowExportVo tmpExportVo = sortNumMap.get(rankProcessFlow.getProcessCode());
                if (tmpExportVo != null) {
                    if (!rankProcessFlow.getSortNum().equals(tmpExportVo.getSortNum()) || !rankProcessFlow.getLineType().equals(tmpExportVo.getLineType().byteValue())) {
                        beforeStr.add(rankProcessFlow.getProcessName() + "(顺序号" + rankProcessFlow.getSortNum() + "," + LineType.getNameByCode(rankProcessFlow.getLineType().intValue()) + ")");
                        afterStr.add(rankProcessFlow.getProcessName() + "(顺序号" + tmpExportVo.getSortNum() + "," + LineType.getNameByCode(tmpExportVo.getLineType()) + ")");
                        rankProcessFlow.setSortNum(tmpExportVo.getSortNum());
                        rankProcessFlow.setLineType(tmpExportVo.getLineType().byteValue());
                    }
                }
                if (DisableFlag.DISABLE.getCode().equals(rankProcessFlow.getDisableFlag())) {
                    rankProcessFlow.setSortNum(maxSortNumber);
                    maxSortNumber++;
                }
                changeFlow.add(rankProcessFlow);
            }
        }
        //更新顺序号并对站位下的工序进行操作
        if (CollUtil.isNotEmpty(changeFlow)) {
            //更新顺序号
            biz.updateBatchById(changeFlow);
            //更新站位下的工序顺序号
            changeStationProcess(rankId, changeFlow);
        }
        rankLogService.saveLog(rankId, "导入修改人机排位工序流", String.join(",", beforeStr), String.join(",", afterStr));

        return true;
    }

    private static List<RankProcessFlowExportVo> getExportVoList(MultipartFile file) {
        InputStream inputStream;

        try {
            inputStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件导入失败，文件错误");
        }
        //导入文件
        List<RankProcessFlowExportVo> rankProcessFlowExportVos = ExcelUtil.importExcel(inputStream, RankProcessFlowExportVo.class);
        if (CollUtil.isEmpty(rankProcessFlowExportVos)) {
            throw new CheckedException("导入数据为空，请查验");
        }
        rankProcessFlowExportVos = rankProcessFlowExportVos.stream().filter(i -> StrUtil.isNotBlank(i.getProcessName())).toList();
        if (CollUtil.isEmpty(rankProcessFlowExportVos)) {
            throw new CheckedException("导入的数据为空，请查验");
        }
        //校验
        List<RankProcessFlowExportVo> nullSortList = rankProcessFlowExportVos.stream().filter(i -> i.getSortNum() == null).toList();
        if (CollUtil.isNotEmpty(nullSortList)) {
            throw new CheckedException("修改失败，存在顺序号为空的记录");
        }
        List<String> errorSortMsg = new ArrayList<>();
        rankProcessFlowExportVos.stream().collect(Collectors.groupingBy(RankProcessFlowExportVo::getSortNum)).forEach((sortNum, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                errorSortMsg.add(String.valueOf(sortNum));
            }
        });
        if (CollUtil.isNotEmpty(errorSortMsg)) {
            throw new CheckedException("顺序号(" + String.join(",", errorSortMsg) + ")在表格中存在重复，请查验");
        }
        return rankProcessFlowExportVos;
    }

    /**
     * 获取最大排序编号
     *
     * @param rankProcessFlowExportVos 分级工艺流程输出vos
     * @return int
     */
    private int getMaxSortNumber(List<RankProcessFlowExportVo> rankProcessFlowExportVos) {
        int maxSortNumber = 0;
        if (CollUtil.isNotEmpty(rankProcessFlowExportVos)) {
            maxSortNumber = rankProcessFlowExportVos.stream().mapToInt(RankProcessFlowExportVo::getSortNum).max().orElse(0) + 1;
        }
        return maxSortNumber;
    }


    /**
     * 修改人机排位工序流序号
     *
     * @param modifyDtoList 修改dto列表
     * @return {@link Boolean}
     */
    @Override
    public Boolean changeLineFlowSort(String rankId, List<RankProcessFlowModifyDto> modifyDtoList) {
        //列表非空校验
        if (CollUtil.isEmpty(modifyDtoList)) {
            throw new CheckedException("没有提交修改过后的顺序号，请查验");
        }
        //修改过后的款式工序代码和顺序号的键值对
        Map<String, Integer> afterSortMap = modifyDtoList.stream().collect(Collectors.toMap(RankProcessFlowModifyDto::getProcessCode, RankProcessFlowModifyDto::getSortNum));
        //查询修改前的人机排位工序流
        List<RankProcessFlow> rankProcessFlows = biz.queryList(RankProcessFlowQueryDto.builder().eqRankId(rankId).build());
        if (CollUtil.isEmpty(rankProcessFlows)) {
            throw new CheckedException("修改的人机排位工序流数据存在异常，请查验");
        }
        if (rankProcessFlows.size() != modifyDtoList.size()) {
            throw new CheckedException("无法在存在筛选条件的前提下进行拖拽排序，请去除查询条件后，重新拖拽工序流进行排序。");
        }
        List<RankProcessFlow> changeFlow = new ArrayList<>();
        List<String> beforeStr = new ArrayList<>();
        List<String> afterStr = new ArrayList<>();
        for (RankProcessFlow rankProcessFlow : rankProcessFlows) {
            Integer tmpSort = afterSortMap.get(rankProcessFlow.getProcessCode());
            if (tmpSort != null && !tmpSort.equals(rankProcessFlow.getSortNum())) {
                beforeStr.add(rankProcessFlow.getProcessName() + "(顺序号" + rankProcessFlow.getSortNum() + ")");
                afterStr.add(rankProcessFlow.getProcessName() + "(顺序号" + tmpSort + ")");
                rankProcessFlow.setSortNum(tmpSort);
                changeFlow.add(rankProcessFlow);
            }
        }

        if (CollUtil.isNotEmpty(changeFlow)) {
            //更新顺序号
            biz.updateBatchById(rankProcessFlows);
            //更新站位下的顺序号
            this.changeStationProcess(rankId, changeFlow);
        }
        rankLogService.saveLog(rankId, "拖拽修改人机排位工序流", String.join(",", beforeStr), String.join(",", afterStr));
        return true;
    }

    /**
     * 人机排位工序流主动同步款式工序流
     *
     * @param rankId 等级id
     */
    @Override
    public void syncRankProcessFlow(String rankId) {
        //1. 查询人机主表信息
        Rank rank = rankBiz.queryById(rankId);
        if (rank == null) {
            throw new CheckedException("查询不到对应人机排位的记录");
        }
        //调用同步公共方法
        commonLogic.syncRankProcessFlow(rank.getId(), rank.getModelId(), rank.getModelCode(), rank.getArticleNo(), 1);
    }

    /**
     * 修改回流标志
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean changeReFlow(RankProcessFlowModifyDto modifyDto) {
        RankProcessFlow rankProcessFlow = biz.queryById(modifyDto.getId());
        boolean update = biz.update(new LambdaUpdateWrapper<RankProcessFlow>().set(RankProcessFlow::getReflowFlag, modifyDto.getReflowFlag()).eq(RankProcessFlow::getId, modifyDto.getId()));
        rankLogService.saveLog(rankProcessFlow.getRankId(), "工序" + rankProcessFlow.getProcessName() + "修改回流标志", RankReflowFlag.getNameByCode(rankProcessFlow.getReflowFlag()), RankReflowFlag.getNameByCode(modifyDto.getReflowFlag()));
        return update;
    }

    /**
     * 批量修改回流标志
     *
     * @param queryDto 查询dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchChangeReFlow(RankProcessFlowQueryDto queryDto) {

        if (CollUtil.isEmpty(queryDto.getIdList())) {
            throw new CheckedException("请选择要修改的记录");
        }
        List<RankProcessFlow> rankProcessFlows = biz.queryList(RankProcessFlowQueryDto.builder().idList(queryDto.getIdList()).build());
        boolean updateFlag = biz.update(new LambdaUpdateWrapper<RankProcessFlow>().set(RankProcessFlow::getReflowFlag, queryDto.getReflowFlag()).in(RankProcessFlow::getId, queryDto.getIdList()));
        rankLogService.saveLog(rankProcessFlows.get(0).getRankId(), "工序" + rankProcessFlows.stream().map(RankProcessFlow::getProcessName).collect(Collectors.joining(",")) + "修改回流标志", null, RankReflowFlag.getNameByCode(queryDto.getReflowFlag()));
        return updateFlag;
    }

    /**
     * 查询当前人机部件信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link RankProcessFlowViewDto }>
     */
    @Override
    public List<RankProcessFlowViewDto> queryComponentList(RankProcessFlowQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getRankId())) {
            throw new CheckedException("人机排位主键不能为空");
        }
        List<RankProcessFlow> rankProcessFlows = biz.queryList(RankProcessFlowQueryDto.builder().eqRankId(queryDto.getRankId()).build());
        if (CollUtil.isNotEmpty(rankProcessFlows)) {
            List<RankProcessFlowViewDto> returnList = new ArrayList<>();
            rankProcessFlows.stream().collect(Collectors.groupingBy(RankProcessFlow::getComponentId)).forEach((componentId, componentList) -> {
                RankProcessFlowViewDto viewDto = new RankProcessFlowViewDto();
                viewDto.setComponentId(componentId);
                viewDto.setComponentName(componentList.get(0).getComponentName());
                returnList.add(viewDto);
            });
            return returnList;
        }
        return null;
    }


    /**
     * 修改站位下的工序
     *
     * @param rankId     等级id
     * @param changeFlow 变更流程
     */
    private void changeStationProcess(String rankId, List<RankProcessFlow> changeFlow) {
        //需要修改的工序代码
        List<String> changeProcessCode = changeFlow.stream().map(RankProcessFlow::getProcessCode).toList();
        //获取所有的工序流
        List<RankProcessFlow> changeAfterProcess = biz.queryList(RankProcessFlowQueryDto.builder().eqRankId(rankId).build());
        Map<Integer, RankProcessFlow> sortMap = null;
        Map<String, RankProcessFlow> processCodeMap = null;
        if (CollUtil.isNotEmpty(changeAfterProcess)) {
            checkData(changeAfterProcess);
            sortMap = changeAfterProcess.stream().collect(Collectors.toMap(RankProcessFlow::getSortNum, Function.identity()));
            processCodeMap = changeAfterProcess.stream().collect(Collectors.toMap(RankProcessFlow::getProcessCode, Function.identity()));
        }
        //获取所有的站位
        List<RankStation> rankStations = rankStationBiz.queryList(RankStationQueryDto.builder().eqRankId(rankId).build());
        //获取所有站位下的工序
        List<RankStationProcess> rankStationProcesses = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankId(rankId).build());
        //将站位下的工序做键值对
        //遍历并判断站位下的工序是否在需要修改的工序中。
        List<RankStationProcess> stationProcessUpdateList = new ArrayList<>();
        if (CollUtil.isNotEmpty(rankStationProcesses)) {
            Map<String, List<RankStationProcess>> processMap = rankStationProcesses.stream().collect(Collectors.groupingBy(RankStationProcess::getRankStationId));

            for (RankStationProcess rankStationProcess : rankStationProcesses) {
                if (changeProcessCode.contains(rankStationProcess.getProcessCode())) {
                    if (CollUtil.isNotEmpty(processCodeMap)) {
                        rankStationProcess.setSortNum(processCodeMap.get(rankStationProcess.getProcessCode()).getSortNum());
                    }
                    if (CollUtil.isNotEmpty(sortMap)) {
                        RankProcessFlow before = sortMap.get(rankStationProcess.getSortNum() - 1);
                        if (before != null) {
                            rankStationProcess.setBeforeProcessId(before.getProcessId());
                            rankStationProcess.setBeforeProcessCode(before.getProcessCode());
                        }
                        RankProcessFlow after = sortMap.get(rankStationProcess.getSortNum() + 1);
                        if (after != null) {
                            rankStationProcess.setNextProcessId(after.getProcessId());
                            rankStationProcess.setNextProcessCode(after.getProcessCode());
                        }
                    }
                    stationProcessUpdateList.add(rankStationProcess);
                }
            }
            if (CollUtil.isNotEmpty(rankStations)) {
                for (RankStation rankStation : rankStations) {
                    List<RankStationProcess> tmpProcessList = processMap.get(rankStation.getId());
                    if (CollUtil.isNotEmpty(tmpProcessList)) {
                        rankStation.setConnectProcessSortNumber(tmpProcessList.stream().map(i -> String.valueOf(i.getSortNum())).sorted().collect(Collectors.joining(",")));
                        rankStation.setConnectProcessCode(tmpProcessList.stream().sorted(Comparator.comparingInt(RankStationProcess::getSortNum)).map(RankStationProcess::getProcessCode).collect(Collectors.joining(",")));
                    }
                }
            }
        }
        if (CollUtil.isNotEmpty(stationProcessUpdateList)) {
            rankStationProcessBiz.updateBatchById(stationProcessUpdateList);
            rankStationBiz.updateBatchById(rankStations);
        }
    }

    private static void checkData(List<RankProcessFlow> changeAfterProcess) {
        List<String> errorMsg = new ArrayList<>();
        changeAfterProcess.stream().collect(Collectors.groupingBy(RankProcessFlow::getSortNum)).forEach((sortNum, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                errorMsg.add(String.valueOf(sortNum));
            }
        });
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException("顺序号" + String.join(",", errorMsg) + "重复，请去除查询条件后，重新对工序进行排序");
        }
    }

    /**
     * 初始化导出列表
     *
     * @param flowList 流程列表
     * @return {@link List}<{@link RankProcessFlowExportVo}>
     */
    private List<RankProcessFlowExportVo> initExportResult(List<RankProcessFlow> flowList, Rank rank) {
        List<RankProcessFlowExportVo> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(flowList)) {
            Map<String, Object> paramMap = new HashMap<>();
            //获取款式信息的详细数据
            ModelViewDto modelViewDto = mesApi.queryModelById(rank.getModelId());
            if (modelViewDto == null) {
                throw new CheckedException("缺失款式信息");
            }
            ModelColourGroupViewDto modelColourGroupViewDto = getModelColourGroupViewDto(rank, paramMap);
            //获取所有的工序数据
            Map<String, ModelAnalysisProcessViewDto> processMap = getProcessViewDtoMap(rank);
            //获取所有包含工序数据的站位
            List<RankStationProcessViewDto> existList = rankStationProcessBiz.queryExistStationProcess(rank.getId());
            Map<String, List<RankStationProcessViewDto>> existMap = null;
            if (CollUtil.isNotEmpty(existList)) {
                existMap = existList.stream().collect(Collectors.groupingBy(RankStationProcessViewDto::getProcessId));
            }

            for (RankProcessFlow flow : flowList) {
                RankProcessFlowExportVo exportVo = new RankProcessFlowExportVo();
                exportVo.setSortNum(flow.getSortNum());
                exportVo.setModelCode(flow.getModelCode());
                exportVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                exportVo.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                exportVo.setColourDetails(modelColourGroupViewDto.getColourDetails());
                exportVo.setProcessCode(flow.getProcessCode());
                exportVo.setProcessName(flow.getProcessName());
                exportVo.setLineType(Integer.valueOf(flow.getLineType()));
                exportVo.setLeadTime(flow.getLeadTime());
                exportVo.setDisableFlagName(DisableFlag.getNameByCode(flow.getDisableFlag()));
                if (CollUtil.isNotEmpty(processMap)) {
                    ModelAnalysisProcessViewDto processViewDto = processMap.get(flow.getProcessCode());
                    if (processViewDto != null) {
                        exportVo.setProcessLevelName(processViewDto.getProcessLevelName());
                        exportVo.setComponentName(processViewDto.getComponentName());
                        exportVo.setWorkshopName(processViewDto.getWorkshopName());
                        exportVo.setMachineTypeName(processViewDto.getMachineTypeName());
                        exportVo.setClothingTypeName(processViewDto.getClothingTypeName());
//                        exportVo.setAnalysisTime(processViewDto.getAnalysisTime());
//                        exportVo.setFlowingWaterTime(processViewDto.getDrainageTime() == null ? new BigDecimal(0) : new BigDecimal(processViewDto.getDrainageTime()));
//                        exportVo.setWidthSite(processViewDto.getTimeAllowance());
//                        exportVo.setDifficultyLevel(processViewDto.getDifficultyLevel());
//                        exportVo.setStandTime(processViewDto.getStandTime());
//                        exportVo.setWages(processViewDto.getWages());
                    }
                }
                if (CollUtil.isNotEmpty(existMap)) {
                    List<RankStationProcessViewDto> tmpExistList = existMap.get(flow.getProcessId());
                    if (CollUtil.isNotEmpty(tmpExistList)) {
                        exportVo.setStationName(tmpExistList.stream().map(RankStationProcessViewDto::getStationCode).distinct().collect(Collectors.joining(",")));
                        exportVo.setOperator(tmpExistList.stream().map(RankStationProcessViewDto::getStationUserName).distinct().collect(Collectors.joining(",")));
                    }
                }
                exportVo.setCreateName(flow.getCreateName());
                exportVo.setCreateTime(flow.getCreateTime());
                returnList.add(exportVo);
            }


        }
        return returnList;
    }

    private Map<String, ModelAnalysisProcessViewDto> getProcessViewDtoMap(Rank rank) {
        Map<String, Object> paramMap;
        paramMap = new HashMap<>();
        paramMap.put("modelId", rank.getModelId());
        paramMap.put("articleNo", rank.getArticleNo());
        List<ModelAnalysisProcessViewDto> processViewDtoList = mesApi.queryAnalysisProcess(paramMap);
        if (CollUtil.isEmpty(processViewDtoList)) {
            throw new CheckedException("款式工序流导出，获取工序详细数据失败");
        }
        List<String> errorMsg = new ArrayList<>();
        processViewDtoList.stream().collect(Collectors.groupingBy(ModelAnalysisProcessViewDto::getProcessCode)).forEach((processCode, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                errorMsg.add(processCode);
            }
        });
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException("存在重复工序，重复工序工序代码:" + String.join(",", errorMsg));
        }

        Map<String, ModelAnalysisProcessViewDto> processMap = processViewDtoList.stream().collect(Collectors.toMap(ModelAnalysisProcessViewDto::getProcessCode, Function.identity()));
        return processMap;
    }

    private ModelColourGroupViewDto getModelColourGroupViewDto(Rank rank, Map<String, Object> paramMap) {
        //获取颜色的详细数据
        paramMap.put("modelId", rank.getModelId());
        List<ModelColourGroupViewDto> colourGroupList = mesApi.queryColourGroupList(paramMap);
        if (CollUtil.isEmpty(colourGroupList)) {
            throw new CheckedException("款式工序流导出，获取颜色数据失败");
        }
        ModelColourGroupViewDto modelColourGroupViewDto = colourGroupList.stream().filter(i -> i.getColourArticleNo().equals(rank.getArticleNo())).findFirst().orElse(null);
        if (modelColourGroupViewDto == null) {
            throw new CheckedException("款式工序流导出，获取颜色数据失败");
        }
        return modelColourGroupViewDto;
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 排序流程视图dto列表
     */
    private void initListResult(List<RankProcessFlowViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (RankProcessFlowViewDto rankProcessFlowViewDto : viewDtoList) {
                rankProcessFlowViewDto.setLineTypeName(LineType.getNameByCode(rankProcessFlowViewDto.getLineType().intValue()));
                rankProcessFlowViewDto.setReflowFlagName(RankReflowFlag.getNameByCode(rankProcessFlowViewDto.getReflowFlag()));
                rankProcessFlowViewDto.setRowColorType(rankProcessFlowViewDto.getDisableFlag());
            }
        }
    }


    /**
     * 初始化工序流
     *
     * @param processLibViewDtoList 进程库视图dto列表
     * @return {@link List}<{@link ProcessFlowShowViewDto}>
     */
    private List<RankProcessFlowShowViewDto> initFlow(List<RankProcessFlowViewDto> processLibViewDtoList) {
        List<RankProcessFlowShowViewDto> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(processLibViewDtoList)) {

            Map<String, String> componentMap = processLibViewDtoList.stream().collect(Collectors.toMap(i -> i.getComponentId() + "-" + i.getProcessId(), y -> y.getComponentName() + "-" + y.getProcessName()));

            Map<String, List<RankProcessFlowViewDto>> componentIdMap = processLibViewDtoList.stream().collect(Collectors.groupingBy(RankProcessFlowViewDto::getComponentId));
            //通过部件分组拼装对应的数据结构。
            componentIdMap.forEach((componentId, processLibList) -> {
                RankProcessFlowShowViewDto showViewDto = new RankProcessFlowShowViewDto();
                showViewDto.setComponentId(componentId);
                ProcessFlowComponentViewDto componentViewDto = new ProcessFlowComponentViewDto();
                componentViewDto.setComponentId(componentId);
                if (CollUtil.isNotEmpty(processLibList)) {
                    String componentCode = processLibList.stream().map(RankProcessFlowViewDto::getComponentCode).findFirst().orElse(null);
                    String componentName = processLibList.stream().map(RankProcessFlowViewDto::getComponentName).findFirst().orElse(null);
                    showViewDto.setComponentCode(componentCode);
                    showViewDto.setComponentName(componentName);
                    componentViewDto.setComponentCode(componentCode);
                    componentViewDto.setComponentName(componentName);
                    //初始化上级节点和下级节点的名称
                    for (RankProcessFlowViewDto processFlowViewDto : processLibList) {
                        initName(componentMap, processFlowViewDto);
                    }
                }
                showViewDto.setComponentVo(componentViewDto);
                showViewDto.setProcessLibList(processLibList.stream().sorted(Comparator.comparing(RankProcessFlowViewDto::getSortNum)).toList());
                returnList.add(showViewDto);
            });
        }
        return returnList;
    }


    /**
     * 初始化上级节点以及下级节点的名称
     *
     * @param componentMap       组件映射
     * @param processFlowViewDto 流程视图dto
     */
    private void initName(Map<String, String> componentMap, RankProcessFlowViewDto processFlowViewDto) {
        if (CollUtil.isNotEmpty(componentMap) && processFlowViewDto != null) {
            if (StrUtil.isNotBlank(processFlowViewDto.getNextComponentProcessId()) && StrUtil.isNotBlank(processFlowViewDto.getNextProcessId())) {
                processFlowViewDto.setNextProcessName(componentMap.get(processFlowViewDto.getNextComponentProcessId() + "-" + processFlowViewDto.getNextProcessId()));
            }
            if (StrUtil.isNotBlank(processFlowViewDto.getBeforeProcessIdStr())) {
                List<String> processName = new ArrayList<>();
                if (processFlowViewDto.getBeforeProcessIdStr().contains(",")) {
                    for (String processId : processFlowViewDto.getBeforeProcessIdStr().split(",")) {
                        processName.add(componentMap.get(processId));
                    }
                } else {
                    processName.add(componentMap.get(processFlowViewDto.getBeforeProcessIdStr()));
                }
                processFlowViewDto.setBeforeProcessNameList(processName);
            }
        }
    }


    /**
     * @describe 记录用户更新工序流日志
     * @author sxm
     * @date 2023/12/26 17:13
     **/
    private void saveUserChangeLog(RankProcessFlowLogViewDto flowLogViewDto, String logNo, String rankId) {
        RankProcessFlowLogAddDto logAddDto = RankProcessFlowLogMapper.INSTANCE.viewVo2addDto(flowLogViewDto);
        logAddDto.setRankId(rankId);
        logAddDto.setLogNo(logNo);
        logAddDto.setChengeTime(LocalDateTime.now());
        logAddDto.setChengePersonId(LoginHelper.getUserId());
        logAddDto.setChangePersonName(LoginHelper.getUsername());
        rankProcessFlowLogBiz.add(logAddDto);
    }

}
