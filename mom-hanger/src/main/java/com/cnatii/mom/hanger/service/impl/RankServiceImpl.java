package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.hanger.*;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.enums.product.DefaultWorkShop;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.hanger.dto.add.RankAddDto;
import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.add.RankStationAddDto;
import com.cnatii.mom.common.hanger.dto.add.RankSyncAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.*;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.product.client.ModelAnalysisClient;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.mapper.RankMapper;
import com.cnatii.mom.hanger.mapper.RankStationMapper;
import com.cnatii.mom.hanger.mapper.RankStationProcessMapper;
import com.cnatii.mom.hanger.service.RankService;
import com.cnatii.mom.hanger.vo.RankTestRedisVo;
import com.cnatii.mom.hanger.vo.RankTestVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 人机排位主表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Slf4j
@Service
public class RankServiceImpl implements RankService {


    @Resource
    private RankBiz biz;

    @Resource
    private RankStationBiz rankStationBiz;

    @Resource
    private RankStationProcessBiz rankStationProcessBiz;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private StationBiz stationBiz;

    @Resource
    private RankLogBiz rankLogBiz;

    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;

    @Resource
    private MesApi mesApi;

    @Resource
    private ModelAnalysisClient modelAnalysisClient;

    @Resource
    private LineDeptBiz lineDeptBiz;

    @Resource
    private AccountDeptClient deptClient;



    /**
     * 通过主键查询人机排位
     *
     * @param id id
     * @return {@link RankViewDto}
     */
    @Override
    public RankViewDto queryById(String id) {

        Rank rank = biz.queryById(id);
        if (rank == null) {
            return null;
        }
        RankViewDto rankViewDto = RankMapper.INSTANCE.entity2ViewDto(rank);
        initVoResult(rankViewDto);
        return rankViewDto;
    }

    /**
     * 人机排位分页实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link RankViewDto}>
     */
    @Override
    public PageInfo<RankViewDto> queryPage(RankQueryDto queryDto) {

        PageInfo<RankViewDto> pageInfo = biz.queryRankPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 根据条件查询可以拷贝的人机排位列表
     *
     * @param queryRankDto 查询秩dto
     * @return {@link List }<{@link RankViewDto }>
     */
    @Override
    public PageInfo<RankViewDto> queryCopyList(RankQueryDto queryRankDto) {
        if (StrUtil.isBlank(queryRankDto.getRankId())) {
            throw new CheckedException("人机排位主键不能为空");
        }
        if (queryRankDto.getCurrentModel() == null) {
            throw new CheckedException("是否未当前款标志不能为空");
        }
        Rank rank = biz.queryById(queryRankDto.getRankId());
        if (rank == null) {
            throw new CheckedException("人机排位记录异常");
        }
        RankQueryDto param = new RankQueryDto();
        param.setIndex(queryRankDto.getIndex());
        param.setSize(queryRankDto.getSize());
        if (queryRankDto.getCurrentModel() == 1) {
            param.setNeId(rank.getId());
            param.setEqLineId(rank.getLineId());
            param.setEqModelId(rank.getModelId());
        }
        if (queryRankDto.getCurrentModel() == 0) {
            param.setNeId(rank.getId());
            param.setEqLineId(rank.getLineId());
            param.setNeModelId(rank.getModelId());
            param.setLikeArticleNo(queryRankDto.getLikeArticleNo());
        }
        PageInfo<RankViewDto> pageInfo = biz.queryRankPage(param);
        if (pageInfo != null) {
            return pageInfo;
        }
        return null;
    }


    /**
     * 人机排位完成
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean done(RankModifyDto modifyDto) {
        return biz.update(new LambdaUpdateWrapper<Rank>().set(Rank::getStatus, RankStatus.DONE.getCode()).eq(Rank::getId, modifyDto.getId()));
    }


    /**
     * 人机排位新增同步接口    实现方法
     *
     * @param addDto 添加dto
     * @return {@link List<String>}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<Rank> addSync(RankSyncAddDto addDto) {
        List<String> rankIdList = new ArrayList<>();
        if (CollUtil.isEmpty(addDto.getAddList())) {
            throw new ServiceException("数据异常");
        }
        //赋值主键
        List<RankStationAddDto> batchAddList = new ArrayList<>();
        for (RankAddDto rankAddDto : addDto.getAddList()) {
            String rankId = IdUtil.getSnowflakeNextIdStr();
            rankIdList.add(rankId);
            rankAddDto.setId(rankId);
            if (CollUtil.isNotEmpty(rankAddDto.getStationAddList())) {
                for (RankStationAddDto rankStationAddDto : rankAddDto.getStationAddList()) {
                    rankStationAddDto.setRankId(rankAddDto.getId());
                    batchAddList.add(rankStationAddDto);
                }
            }
        }
        List<Rank> ranks = biz.batchAdd(addDto.getAddList());
        if (CollUtil.isEmpty(ranks)) {
            throw new CheckedException("批量生成人机排位记录出现异常，请查验");
        }
        rankStationBiz.batchAdd(batchAddList);
        return ranks;
    }

    /**
     * 初始化数据
     *
     * @param testVo 测试vo
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void initData(RankTestVo testVo) {
        String modelId = testVo.getModelId();
        String lineId = testVo.getLineId();
        String articleNo = testVo.getArticleNo();

        Map<String, Object> modelColourGroupMap = new HashMap<>();
        modelColourGroupMap.put("eqModelId", modelId);
        List<ModelColourGroupViewDto> modelColourGroupViewDtoList = mesApi.queryColourGroupList(modelColourGroupMap);

        //人机排位新增重复性校验
        List<Rank> ranks = biz.queryList(RankQueryDto.builder().eqLineId(lineId).eqModelId(modelId).eqArticleNo(articleNo).build());
        if (CollUtil.isNotEmpty(ranks)) {
            throw new ServiceException("当前款和当前产线已经生成过人机排位记录，请查验");
        }

        //初始化人机排位
        RankSyncAddDto syncAddDto = new RankSyncAddDto();
        List<RankAddDto> rankAddDtoList = new ArrayList<>();
        ModelViewDto modelViewDto = mesApi.queryModelById(modelId);
        Line line = lineBiz.queryById(lineId);
        if (line == null) {
            throw new CheckedException("产线查询异常");
        }
        //获取产线部门的列表
        List<LineDept> deptList = lineDeptBiz.queryList(LineDeptQueryDto.builder().hangerLineId(lineId).build());
        LineDept firstDept = null;
        if (CollUtil.isNotEmpty(deptList)) {
            firstDept = deptList.stream().sorted(Comparator.comparing(BaseEntity::getCreateTime)).findFirst().orElse(null);
        }

        HangerStationQueryDto build = HangerStationQueryDto.builder().eqLineId(lineId).build();
        build.setSortColumn("+sortNum");
        List<Station> stations = stationBiz.queryList(build);

        if (CollUtil.isNotEmpty(modelColourGroupViewDtoList)) {
            for (ModelColourGroupViewDto modelColourGroupViewDto : modelColourGroupViewDtoList) {
                if (StrUtil.isNotBlank(articleNo) && !articleNo.equals(modelColourGroupViewDto.getColourArticleNo())) {
                    continue;
                }
                RankAddDto tmpAdd = new RankAddDto();
                tmpAdd.setLineId(lineId);
                tmpAdd.setLineName(line.getLineName());
                if (firstDept != null) {
                    tmpAdd.setDeptId(firstDept.getDeptId());
                    tmpAdd.setDeptName(firstDept.getDeptName());
                }
                tmpAdd.setModelId(modelId);
                tmpAdd.setModelCode(modelViewDto.getModelCode());
                tmpAdd.setStyleClassifyId(modelViewDto.getStyleClassifyId());
                tmpAdd.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                tmpAdd.setQuarterCode(modelViewDto.getQuarterDictionaryDetailCode());
                tmpAdd.setQuarterName(modelViewDto.getQuarterDictionaryDetailName());
                tmpAdd.setStageCode(modelViewDto.getStageDictionaryDetailCode());
                tmpAdd.setStageName(modelViewDto.getStageDictionaryDetailName());
                tmpAdd.setArticleNo(modelColourGroupViewDto.getColourArticleNo());
                tmpAdd.setColor(modelColourGroupViewDto.getColourDetails());
                tmpAdd.setStatus(RankStatus.WAIT_ALLOCATION.getCode());
                if (CollUtil.isNotEmpty(stations)) {
                    List<RankStationAddDto> stationAddList = new ArrayList<>();
                    for (Station station : stations) {
                        RankStationAddDto tmpStationAdd = new RankStationAddDto();
                        tmpStationAdd.setModelId(tmpAdd.getModelId());
                        tmpStationAdd.setModelCode(tmpAdd.getModelCode());
                        tmpStationAdd.setArticleNo(tmpAdd.getArticleNo());
                        tmpStationAdd.setStationId(station.getId());
                        //2024.03.20 人机生成的时候，当前站位人员不同步  by WangY
//                        tmpStationAdd.setStationUserId(station.getCurrentUserId());
//                        tmpStationAdd.setStationUserName(station.getCurrentUserName());
                        tmpStationAdd.setStationLineId(lineId);
                        tmpStationAdd.setStationLineName(line.getLineName());
                        tmpStationAdd.setStatus(Status.ABLE.getCode());
                        tmpStationAdd.setStationCode(station.getStationCode());
                        tmpStationAdd.setStationName(station.getStationName());
                        tmpStationAdd.setSortNum(station.getSortNum());
                        stationAddList.add(tmpStationAdd);
                    }
                    tmpAdd.setStationAddList(stationAddList);
                }
                rankAddDtoList.add(tmpAdd);
            }
        }
        syncAddDto.setAddList(rankAddDtoList);
        List<Rank> rankList = this.addSync(syncAddDto);
        // 人机排位任务创建后 从款式工序流拉取该款式及货号工序流保存到人机排位工序流
        pullProcessFlowToRank(modelId, articleNo, rankList);
        //生成人机任务之后，回写款式工序编排，将编排是否生成人机状态修改为是
        updateExistStatus(modelId);
    }

    /**
     *  修改款式工序编排状态为已生成人机排位
     *
     * @param modelId 款id
     */
    private void updateExistStatus(String modelId) {
        if (TenantEnum.CHANGTING.getCode().equals(LoginHelper.getTenantId())) {
            modelAnalysisClient.modifyExistRankFlag(ModelAnalysisModifyDto.builder().existRankFlag(BooleanEnum.YES.getCode().intValue())
                    .modelId(modelId).build());
        } else {
            // 同安同步人机对应工序编排状态
            List<Rank> updateRanks = biz.queryList(RankQueryDto.builder().eqModelId(modelId).build());
            int size = CollUtil.isEmpty(updateRanks) ? 0 :
                    (int) updateRanks.stream().map(Rank::getArticleNo).distinct().count();
            modelAnalysisClient.modifyAnalysisFlag(ModelAnalysisModifyDto.builder().statusFlag(BooleanEnum.NO.getIntCode())
                    .modelId(modelId).allocationNum(size).build());
        }
    }

    /**
     * 撤销人机排位记录
     *
     * @param rankId 等级id
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean undoRank(String rankId) {
        Rank rank = biz.queryById(rankId);
        if (rank == null) {
            throw new CheckedException("该人机排位记录不存在");
        }
        if (!Objects.equals(rank.getStatus(), RankStatus.WAIT_ALLOCATION.getCode())) {
            throw new CheckedException("当前人机排位记录不是待分配阶段，无法撤回");
        }
        //如果不存在其他的款式人机信息则将工序编排的是否存在人机的状态修改为否
        List<Rank> otherRanks = biz.queryList(RankQueryDto.builder().eqModelId(rank.getModelId()).neId(rank.getId()).build());
        if (CollUtil.isEmpty(otherRanks)) {
            modelAnalysisClient.modifyExistRankFlag(ModelAnalysisModifyDto.builder()
                    .modelId(rank.getModelId())
                    .existRankFlag(BooleanEnum.NO.getCode().intValue()).build());
        }
        //删除站位工序信息
        rankStationProcessBiz.remove(new LambdaQueryWrapper<RankStationProcess>().eq(RankStationProcess::getRankId, rankId));
        //删除站位信息
        rankStationBiz.remove(new LambdaQueryWrapper<RankStation>().eq(RankStation::getRankId, rankId));
        //删除人机排位工序流
        rankProcessFlowBiz.remove(new LambdaQueryWrapper<RankProcessFlow>().eq(RankProcessFlow::getRankId, rankId));
        //删除人机排位记录表
        rankLogBiz.remove(new LambdaQueryWrapper<RankLog>().eq(RankLog::getRankId, rankId));
        //删除人家排位主表信息
        return biz.delete(rankId);
    }

    /**
     * @describe 从款式工序流拉取数据同步到人机排位工序流
     * @author sxm
     * @date 2024/1/21 12:02
     **/
    private void pullProcessFlowToRank(String modelId, String articleNo, List<Rank> rankList) {
//        List<ProcessFlowViewDto> flowViewDtoList = processFlowService.queryList(ProcessFlowQueryDto.builder().eqModelId(modelId).articleNo(articleNo).build());
        Map<String, Object> param = new HashMap<>();
        param.put("modelId", modelId);
        param.put("articleNo", articleNo);
        List<ModelAnalysisProcessViewDto> processList = mesApi.queryAnalysisProcess(param);
        if (CollUtil.isEmpty(processList)) {
            return;
        }
        //工序编排获取到的工序列表删除工序名称和代码的前后空格
        processList.forEach(i -> {
            i.setProcessName(i.getProcessName().trim());
            i.setProcessCode(i.getProcessCode().trim());
        });
        List<ModelAnalysisProcessViewDto> checkList = processList.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).toList();
        if (CollUtil.isEmpty(checkList)) {
            throw new CheckedException("吊挂工段下没有工序，同步人机失败");
        }
        List<RankProcessFlowAddDto> batchAddList = new ArrayList<>();
        for (Rank rank : rankList) {
            List<ModelAnalysisProcessViewDto> tmpProcessList = processList.stream().filter(i -> i.getArticleNo().equals(rank.getArticleNo()) && DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).toList();
            if (CollUtil.isNotEmpty(tmpProcessList)) {
                for (ModelAnalysisProcessViewDto analysisProcess : tmpProcessList) {
                    RankProcessFlowAddDto tmpAdd = new RankProcessFlowAddDto();
                    tmpAdd.setModelId(modelId);
                    tmpAdd.setModelCode(rank.getModelCode());
                    tmpAdd.setArticleNo(rank.getArticleNo());
                    tmpAdd.setComponentId(analysisProcess.getComponent());
                    tmpAdd.setComponentName(analysisProcess.getComponentName());
                    tmpAdd.setProcessId(analysisProcess.getProcessId());
                    tmpAdd.setProcessCode(analysisProcess.getProcessCode());
                    tmpAdd.setProcessName(analysisProcess.getProcessName());
                    tmpAdd.setStandTime(analysisProcess.getStandTime());
                    tmpAdd.setLeadTime(analysisProcess.getLeadTime());
                    tmpAdd.setWorkshopId(analysisProcess.getWorkshop());
                    tmpAdd.setWorkshopName(analysisProcess.getWorkshopName());
                    tmpAdd.setSortNum(analysisProcess.getSortNumber());
                    if (DefaultProcess.contains(analysisProcess.getProcessName())) {
                        tmpAdd.setLineType(LineType.IN_LINE.getCode().byteValue());
                    } else {
                        tmpAdd.setLineType(LineType.OUT_LINE.getCode().byteValue());
                    }
                    tmpAdd.setRankId(rank.getId());
                    tmpAdd.setReflowFlag(RankReflowFlag.REFLOW.getCode());
                    tmpAdd.setDisableFlag(analysisProcess.getDisableFlag());
                    batchAddList.add(tmpAdd);
                }
            }
        }
        rankProcessFlowBiz.batchAdd(batchAddList);
    }

    /**
     * 排位图-工序   实现方法
     *
     * @param rankQueryDto 秩查询dto
     */
    @Override
    public List<RankImageProcessViewDto> rankImageProcess(RankQueryDto rankQueryDto) {
        if (StrUtil.isBlank(rankQueryDto.getId())) {
            throw new ServiceException("数据异常,人机排位主键不能为空");
        }
        List<RankImageProcessViewDto> returnList = new ArrayList<>();
        // 站位信息做一个键值对的map
        List<RankStation> rankStations = rankStationBiz.queryList(RankStationQueryDto.builder().eqRankId(rankQueryDto.getId()).build());
        // 吊挂站位map
        Map<String, Station> stationMap = new HashMap<>();
        if (CollUtil.isNotEmpty(rankStations)) {
            List<String> stationIdList = rankStations.stream().map(RankStation::getStationId).collect(Collectors.toList());
            // 吊挂站位表
            List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(stationIdList).build());
            if (CollUtil.isNotEmpty(stationList)) {
                stationMap = stationList.stream().collect(Collectors.toMap(Station::getId, Function.identity()));
            }
        }

        List<RankStationProcess> rankStationProcesses = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankId(rankQueryDto.getId()).build());
        if (CollUtil.isNotEmpty(rankStationProcesses)) {
//            List<String> processCodeList = rankStationProcesses.stream().map(RankStationProcess::getProcessCode).distinct().collect(Collectors.toList());
//            Map<String, String> processMap = null;
//            if (CollUtil.isNotEmpty(processCodeList)) {
//                List<DataProcessLibViewDto> dataProcessLibViewDtoList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().processCodeList(processCodeList).build());
//                if (CollUtil.isNotEmpty(dataProcessLibViewDtoList)) {
//                    List<String> checkProcessCodeList = new ArrayList<>();
//                    dataProcessLibViewDtoList.stream().collect(Collectors.groupingBy(DataProcessLibViewDto::getProcessCode)).forEach((tmpProcessCode, tmpList) -> {
//                        if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
//                            checkProcessCodeList.add(tmpProcessCode);
//                        }
//                    });
//                    if (CollUtil.isNotEmpty(checkProcessCodeList)) {
//                        throw new CheckedException("工序代码：" + StrUtil.join(",", checkProcessCodeList) + "，在临时工序库存在重复，请处理过后再继续操作");
//                    }
//                    processMap = dataProcessLibViewDtoList.stream().collect(Collectors.toMap(DataProcessLibViewDto::getProcessCode, DataProcessLibViewDto::getProcessCode));
//                }
//            }

            Map<String, Station> finalStationMap = stationMap;
//            Map<String, String> finalProcessMap = processMap;
            rankStationProcesses.stream().collect(Collectors.groupingBy(RankStationProcess::getProcessCode)).forEach((processCode, list) -> {
                RankImageProcessViewDto tmp = new RankImageProcessViewDto();
                tmp.setProcessId(list.get(0).getProcessId());
                if (CollUtil.isNotEmpty(list)) {
                    tmp.setProcessName(list.stream().map(RankStationProcess::getProcessName).filter(StrUtil::isNotBlank).findFirst().orElse(""));
                    tmp.setProcessCode(processCode);
                    tmp.setSortNum(list.stream().map(RankStationProcess::getSortNum).filter(integer -> integer != null
                            && !integer.toString().trim().isEmpty()).findFirst().orElse(null));
                    List<String> stationIdList = list.stream().map(RankStationProcess::getRankStationId).distinct().toList();
                    if (CollUtil.isNotEmpty(rankStations)) {
                        List<RankStation> checkStation = rankStations.stream().filter(i -> stationIdList.contains(i.getId())).toList();
                        if (CollUtil.isNotEmpty(checkStation)) {
                            tmp.setStationDeviceName(checkStation.stream().map(RankStation::getStationDeviceName).filter(StrUtil::isNotBlank).distinct().collect(Collectors.joining(",")));
                            tmp.setStationCode(checkStation.stream().map(RankStation::getStationCode).filter(StrUtil::isNotBlank).distinct().collect(Collectors.joining(",")));
                            tmp.setStationUserName(checkStation.stream().map(RankStation::getStationUserName).filter(StrUtil::isNotBlank).distinct().collect(Collectors.joining(",")));
                            tmp.setEntryRatio(checkStation.stream().filter(i -> i.getEntryRatio() != null).map(i -> i.getEntryRatio().multiply(new BigDecimal(100)).toString() + "%").collect(Collectors.joining(",")));
                            List<String> stationStatusStrList = new ArrayList<>();
                            List<String> maxVolumeStrList = new ArrayList<>();
                            List<String> currentVolumeStrList = new ArrayList<>();
                            for (RankStation rankStation : checkStation) {
                                Station station = finalStationMap.get(rankStation.getStationId());
                                if (station != null) {
                                    stationStatusStrList.add(station.getStationCode() + "(" + station.getStationStatusName() + ")");
                                    maxVolumeStrList.add(station.getStationCode() + "(" + station.getMaxVolume() + ")");
                                    currentVolumeStrList.add(station.getStationCode() + "(" + station.getCurrentVolume() + ")");
                                }
                            }
                            tmp.setStationStatusName(StrUtil.join(",", stationStatusStrList));
                            tmp.setMaxVolume(StrUtil.join(",", maxVolumeStrList));
                            tmp.setCurrentVolume(StrUtil.join(",", currentVolumeStrList));
                        }
                    }
                }
                returnList.add(tmp);
            });
        }

        // 按工序号进行升序
        Comparator<RankImageProcessViewDto> comparator = new Comparator<RankImageProcessViewDto>() {
            @Override
            public int compare(RankImageProcessViewDto o1, RankImageProcessViewDto o2) {
                return Integer.compare(o1.getSortNum(), o2.getSortNum());
            }
        };
        Collections.sort(returnList, comparator);

        return returnList;
    }

    /**
     * 员工线平衡  实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link RankImageProcessViewDto}>
     */
    @Override
    public List<RankUserBalanceViewDto> rankUserBalance(RankQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getId())) {
            throw new ServiceException("数据异常,人机排位主键不能为空");
        }
        List<RankUserBalanceViewDto> returnList = new ArrayList<>();
        List<RankStation> rankStations = rankStationBiz.queryList(RankStationQueryDto.builder().eqRankId(queryDto.getId()).build());
        int userCount = 0;
        int maxTime = 0;
        if (CollUtil.isNotEmpty(rankStations)) {
            userCount = rankStations.size();
        }

        List<RankStationProcess> rankStationProcesses = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankId(queryDto.getId()).build());
        Map<String, List<RankStationProcess>> stationMap = null;
        if (CollUtil.isNotEmpty(rankStationProcesses)) {
            maxTime = rankStationProcesses.stream().map(RankStationProcess::getStandTime).filter(Objects::nonNull).max(Integer::compareTo).orElse(0);
            stationMap = rankStationProcesses.stream().collect(Collectors.groupingBy(RankStationProcess::getRankStationId));
        }
        for (RankStation rankStation : rankStations) {
            RankUserBalanceViewDto tmpDto = new RankUserBalanceViewDto();
            tmpDto.setUserName(rankStation.getStationUserName());
            if (CollUtil.isNotEmpty(stationMap) && userCount != 0 && maxTime != 0) {
                List<RankStationProcess> processList = stationMap.get(rankStation.getId());
                if (CollUtil.isNotEmpty(processList)) {
                    BigDecimal processSum = new BigDecimal(processList.stream().mapToInt(RankStationProcess::getStandTime).sum());
                    tmpDto.setRate((processSum.divide(new BigDecimal(userCount).multiply(new BigDecimal(maxTime)), RoundingMode.HALF_UP)).multiply(new BigDecimal("100")).toString());
                } else {
                    tmpDto.setRate("0");
                }
            } else {
                tmpDto.setRate("0");
            }
            returnList.add(tmpDto);
        }


        return returnList;
    }

    /**
     * 工序线平衡列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link RankProcessLineBalanceViewDto}>
     */
    @Override
    public List<RankProcessLineBalanceViewDto> rankProcessLineBalance(RankQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getId())) {
            throw new ServiceException("数据异常,人机排位主键不能为空");
        }
        List<RankProcessLineBalanceViewDto> returnList = new ArrayList<>();
        List<RankStation> rankStations = rankStationBiz.queryList(RankStationQueryDto.builder().eqRankId(queryDto.getId()).build());
        if (CollUtil.isEmpty(rankStations)) {
            return returnList;
        }
        rankStations = rankStations.stream().filter(item -> StrUtil.isNotBlank(item.getStationDeviceId())).collect(Collectors.toList());
        if (CollUtil.isEmpty(rankStations)) {
            return returnList;
        }
        List<RankStationProcess> rankStationProcessList = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankId(queryDto.getId()).build());
        rankStations.stream().collect(Collectors.groupingBy(RankStation::getStationDeviceId)).forEach((deviceId, list) -> {
            RankProcessLineBalanceViewDto tmpViewDto = new RankProcessLineBalanceViewDto();
            if (CollUtil.isNotEmpty(list)) {
                List<String> stationIdList = list.stream().map(RankStation::getId).toList();

                tmpViewDto.setDeviceName(list.stream().map(RankStation::getStationDeviceName).filter(StrUtil::isNotBlank).findFirst().orElse(""));
                tmpViewDto.setStationCode(list.stream().map(RankStation::getStationCode).filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
                tmpViewDto.setStationUserName(list.stream().map(RankStation::getStationUserName).filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
                tmpViewDto.setEntryRatio(list.stream().filter(i -> i.getEntryRatio() != null).map(i -> i.getEntryRatio().multiply(new BigDecimal("100")).toString() + "%").collect(Collectors.joining(",")));
                if (CollUtil.isNotEmpty(rankStationProcessList)) {
                    tmpViewDto.setProcessName(rankStationProcessList.stream().filter(i -> stationIdList.contains(i.getRankStationId())).map(RankStationProcess::getProcessName).filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
                }
            }
            returnList.add(tmpViewDto);
        });
        return returnList;
    }


    /**
     * 根据条件查询人机信息
     *
     * @param rankQueryDto
     * @return
     */
    @Override
    public List<RankViewDto> queryList(RankQueryDto rankQueryDto) {
        List<Rank> ranks = biz.queryList(rankQueryDto);
        return RankMapper.INSTANCE.entityList2ViewDtoList(ranks);
    }

    /**
     * 补录人机redis信息切线时使用
     */
    @Override
    public void testRedisRank(RankTestRedisVo rankTestRedisVo) {
        Rank rank = biz.queryByModel(RankQueryDto.builder().eqLineId(rankTestRedisVo.getLineId())
                .eqArticleNo(rankTestRedisVo.getArticleNo()).build());

        for (String carrierCode : rankTestRedisVo.getCarrierCodeList()) {
            String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_RANK + carrierCode;
            RedisUtils.setCacheObject(redisKey, rank, Duration.ofDays(20));
        }
    }

    /**
     * 拷贝人机排位
     *
     * @param rankAddDto 秩加dto
     * @return {@link Boolean }
     */
    @Override
//    @Transactional(rollbackFor = Exception.class)
    public Boolean copyRank(RankAddDto rankAddDto) {
        checkCopyParam(rankAddDto);
        //查询当前人机排位主表
        Rank currentRank = biz.queryById(rankAddDto.getRankId());
        //查询拷贝的人机排位主表
        Rank copyRank = biz.queryById(rankAddDto.getCopyRankId());
        checkCopyRankMain(currentRank, copyRank);
        //查询当前人机排位工序流
        List<RankProcessFlow> currentProcessFlow = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().eqRankId(rankAddDto.getRankId()).build());
        //查询拷贝的人机排位工序流
        List<RankProcessFlow> copyProcessFlow = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().eqRankId(rankAddDto.getCopyRankId()).build());
        checkCopyRankProcessFlow(currentProcessFlow, copyProcessFlow);
        //过滤掉非吊挂工段
        currentProcessFlow = currentProcessFlow.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).toList();
        copyProcessFlow = copyProcessFlow.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).toList();
        //拷贝工序流做键值对
        Map<String, RankProcessFlow> copyProcessFlowMap = copyProcessFlow.stream().collect(Collectors.toMap(RankProcessFlow::getProcessCode, Function.identity()));
        //获取拷贝的人机排位最大的顺序号
        int maxSortNumber = copyProcessFlow.stream().mapToInt(RankProcessFlow::getSortNum).max().orElse(0) + 1;
        //校验工序是否相同
        List<String> current = currentProcessFlow.stream().map(RankProcessFlow::getProcessCode).toList();
        List<String> copy = copyProcessFlow.stream().map(RankProcessFlow::getProcessCode).toList();
        List<RankProcessFlow> checkProcessList = copyProcessFlow.stream().filter(i -> !current.contains(i.getProcessCode())).toList();
        if (CollUtil.isNotEmpty(checkProcessList)) {
            throw new CheckedException("拷贝的人机排位记录中存在当前人机排位没有的工序，请查验");
        }
        //当前人机排位比拷贝多的工序
        List<String> copyNotExistProcessList = current.stream().filter(i -> !copy.contains(i)).toList();
        //当前人机排位禁用的工序列表
        List<String> currentDisableProcessList = currentProcessFlow.stream().filter(i -> i.getDisableFlag() == 1).map(RankProcessFlow::getProcessCode).toList();

        //筛选出哪些工序需要复制
        List<RankProcessFlow> finalCurrentProcessFlow = currentProcessFlow;
        List<RankProcessFlow> sameProcessList = copyProcessFlow.stream().filter(i -> finalCurrentProcessFlow.stream()
                .anyMatch(j -> i.getProcessCode().equals(j.getProcessCode()) && Objects.equals(i.getDisableFlag(), j.getDisableFlag()))).toList();
        if (CollUtil.isEmpty(sameProcessList)) {
            throw new CheckedException("拷贝的工序没有相同工序,无法拷贝");
        }

        List<RankProcessFlow> updateProcessFlow = new ArrayList<>();
        //需要拷贝的工序代码
        List<String> sameProcessCodeList = sameProcessList.stream().map(RankProcessFlow::getProcessCode).toList();//更新站位及站位下的工序
        //获取需要更新的工序流
        for (RankProcessFlow rankProcessFlow : finalCurrentProcessFlow) {
            maxSortNumber = initUpdateProcessFlow(rankProcessFlow, copyProcessFlowMap, updateProcessFlow, copyNotExistProcessList, maxSortNumber);
        }
        Map<String, RankStation> rankStationMap = null;
        List<RankStation> insertRankStation = new ArrayList<>();
        List<RankStation> updateRankStation = new ArrayList<>();
        List<RankStationProcess> insertStationProcess = new ArrayList<>();
        //当前的站位信息
        List<RankStation> currentStation = rankStationBiz.queryList(RankStationQueryDto.builder().eqRankId(rankAddDto.getRankId()).build());
        //拷贝的站位信息
        List<RankStation> copyStation = rankStationBiz.queryList(RankStationQueryDto.builder().eqRankId(rankAddDto.getCopyRankId()).build());
        //拷贝的站位下工序
        List<RankStationProcess> copyStationProcess = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankId(rankAddDto.getCopyRankId()).build());
        Map<String, List<RankStationProcess>> copyStationProcessMap = null;
        if (CollUtil.isNotEmpty(copyStationProcess)) {
            if (CollUtil.isNotEmpty(copyStationProcess)) {
                copyStationProcessMap = copyStationProcess.stream().filter(i -> sameProcessCodeList.contains(i.getProcessCode()) && !currentDisableProcessList.contains(i.getProcessCode())).collect(Collectors.groupingBy(RankStationProcess::getRankStationId));
            }
        }
        if (CollUtil.isNotEmpty(copyStation) && CollUtil.isNotEmpty(currentStation)) {
            //获取拷贝站位键值对
            rankStationMap = copyStation.stream().collect(Collectors.toMap(RankStation::getStationCode, Function.identity()));
            //筛选出新增的线外站位
            List<String> currentStationCode = currentStation.stream().map(RankStation::getStationCode).toList();
            List<RankStation> insertStation = copyStation.stream().filter(i -> !currentStationCode.contains(i.getStationCode())).toList();
            if (CollUtil.isNotEmpty(insertStation)) {
                for (RankStation rankStation : insertStation) {
                    String rankStationId = IdUtil.getSnowflakeNextIdStr();
                    //拷贝站位下的工序
                    initCopyStationProcess(rankStation, copyStationProcessMap, currentRank, rankStationId, insertStationProcess);
                    rankStation.setRankId(rankAddDto.getRankId());
                    rankStation.setArticleNo(currentRank.getArticleNo());
                    rankStation.setId(rankStationId);
                }
                insertRankStation.addAll(insertStation);
            }
            //筛选出要复制数据的站位
            for (RankStation rankStation : currentStation) {
                if (CollUtil.isNotEmpty(rankStationMap) && rankStationMap.containsKey(rankStation.getStationCode())) {
                    RankStation tmpStation = rankStationMap.get(rankStation.getStationCode());
                    //拷贝站位下的工序
                    initUpdateCopyStationProcess(rankStation, copyStationProcessMap, tmpStation, insertStationProcess);
                    updateRankStation.add(rankStation);
                }
            }
        }
        batchSaveData(updateProcessFlow, insertRankStation, updateRankStation);
        afterInitStationProcess(rankAddDto, insertStationProcess);
        return true;
    }

    /**
     * 初始化站进程后
     *
     * @param rankAddDto           排名添加dto
     * @param insertStationProcess 插入站过程
     */
    private void afterInitStationProcess(RankAddDto rankAddDto, List<RankStationProcess> insertStationProcess) {
        if (CollUtil.isEmpty(insertStationProcess)) {
            //清空当前工序
            rankStationProcessBiz.remove(new LambdaQueryWrapper<RankStationProcess>().eq(RankStationProcess::getRankId, rankAddDto.getRankId()));
            //清空站位下工序的冗余字段
            rankStationBiz.update(new LambdaUpdateWrapper<RankStation>()
                    .eq(RankStation::getRankId, rankAddDto.getRankId())
                    .set(RankStation::getConnectProcessCode, null)
                    .set(RankStation::getConnectProcessSortNumber, null)
                    .set(RankStation::getLeadTime, null)
                    .set(RankStation::getStandTime, null));
        }
        //批量添加工序
        if (CollUtil.isNotEmpty(insertStationProcess)) {
            rankStationProcessBiz.remove(new LambdaQueryWrapper<RankStationProcess>().eq(RankStationProcess::getRankId, rankAddDto.getRankId()));
            //先删后插
            rankStationProcessBiz.saveBatch(insertStationProcess);
        }
    }

    /**
     * 批量保存数据
     *
     * @param updateProcessFlow 更新流程
     * @param insertRankStation 插入排名站
     * @param updateRankStation 更新排名站
     */
    private void batchSaveData(List<RankProcessFlow> updateProcessFlow, List<RankStation> insertRankStation, List<RankStation> updateRankStation) {
        //批量更新工序流
        if (CollUtil.isNotEmpty(updateProcessFlow)) {
            rankProcessFlowBiz.updateBatchById(updateProcessFlow);
        }
        //批量插入新增的线外站位
        if (CollUtil.isNotEmpty(insertRankStation)) {
            rankStationBiz.saveBatch(insertRankStation);
        }
        //批量更新站位
        if (CollUtil.isNotEmpty(updateRankStation)) {
            rankStationBiz.updateBatchById(updateRankStation);
        }
    }

    /**
     * init更新复制站进程
     *
     * @param rankStation           排名站
     * @param copyStationProcessMap 复制站点流程图
     * @param tmpStation            tmp站
     * @param insertStationProcess  插入站过程
     */
    private void initUpdateCopyStationProcess(RankStation rankStation, Map<String, List<RankStationProcess>> copyStationProcessMap, RankStation tmpStation, List<RankStationProcess> insertStationProcess) {
        if (CollUtil.isNotEmpty(copyStationProcessMap) && copyStationProcessMap.containsKey(tmpStation.getId())) {
            List<RankStationProcess> tmpStationProcess = copyStationProcessMap.get(tmpStation.getId());
            List<RankStationProcess> tmpInsertStationProcess = new ArrayList<>();
            for (RankStationProcess stationProcess : tmpStationProcess) {
                stationProcess.setRankId(rankStation.getRankId());
                stationProcess.setRankStationId(rankStation.getId());
                stationProcess.setArticleNo(rankStation.getArticleNo());
                stationProcess.setId(null);
                tmpInsertStationProcess.add(stationProcess);
            }
            //因为提前对站位下工序做过筛选，所以，计算字段，冗余字段需要重新跑
            computeStationData(rankStation, tmpInsertStationProcess);
            insertStationProcess.addAll(tmpInsertStationProcess);
        }
    }

    /**
     * init复制站进程
     *
     * @param rankStation           排名站
     * @param copyStationProcessMap 复制站点流程图
     * @param currentRank           当前排名
     * @param rankStationId         排名站id
     * @param insertStationProcess  插入站过程
     */
    private void initCopyStationProcess(RankStation rankStation, Map<String, List<RankStationProcess>> copyStationProcessMap, Rank currentRank, String rankStationId, List<RankStationProcess> insertStationProcess) {
        if (CollUtil.isNotEmpty(copyStationProcessMap) && copyStationProcessMap.containsKey(rankStation.getId())) {
            List<RankStationProcess> tmpProcessList = copyStationProcessMap.get(rankStation.getId());
            List<RankStationProcess> tmpInsertStationProcess = new ArrayList<>();
            for (RankStationProcess rankStationProcess : tmpProcessList) {
                rankStationProcess.setId(null);
                rankStationProcess.setRankId(currentRank.getId());
                rankStationProcess.setArticleNo(currentRank.getArticleNo());
                rankStationProcess.setRankStationId(rankStationId);
                tmpInsertStationProcess.add(rankStationProcess);
            }
            //因为提前对站位下工序做过筛选，所以，计算字段，冗余字段需要重新跑
            computeStationData(rankStation, tmpInsertStationProcess);
            insertStationProcess.addAll(tmpInsertStationProcess);
        }
    }

    /**
     * init更新进程流
     *
     * @param rankProcessFlow         排名流程
     * @param copyProcessFlowMap      复制流程图
     * @param updateProcessFlow       更新流程
     * @param copyNotExistProcessList 复制不存在进程列表
     * @param maxSortNumber           最大排序编号
     * @return int
     */
    private int initUpdateProcessFlow(RankProcessFlow rankProcessFlow, Map<String, RankProcessFlow> copyProcessFlowMap, List<RankProcessFlow> updateProcessFlow, List<String> copyNotExistProcessList, int maxSortNumber) {
        if (CollUtil.isNotEmpty(copyProcessFlowMap) && copyProcessFlowMap.containsKey(rankProcessFlow.getProcessCode())) {
            RankProcessFlow tmpCopyProcessFlow = copyProcessFlowMap.get(rankProcessFlow.getProcessCode());
            rankProcessFlow.setLineType(tmpCopyProcessFlow.getLineType());
//            rankProcessFlow.setReflowFlag(tmpCopyProcessFlow.getReflowFlag());
            rankProcessFlow.setSortNum(tmpCopyProcessFlow.getSortNum());
            updateProcessFlow.add(rankProcessFlow);
        }
        if (copyNotExistProcessList.contains(rankProcessFlow.getProcessCode())) {
            rankProcessFlow.setLineType(LineType.OUT_LINE.getCode().byteValue());
            rankProcessFlow.setSortNum(maxSortNumber);
            maxSortNumber++;
            updateProcessFlow.add(rankProcessFlow);
        }
        return maxSortNumber;
    }

    /**
     * 检查复制排名流程
     *
     * @param currentProcessFlow 当前工艺流程
     * @param copyProcessFlow    复制流程
     */
    private void checkCopyRankProcessFlow(List<RankProcessFlow> currentProcessFlow, List<RankProcessFlow> copyProcessFlow) {
        if (CollUtil.isEmpty(currentProcessFlow)) {
            throw new CheckedException("当前人机排位没有同步人机排位工序流");
        }
        if (CollUtil.isEmpty(copyProcessFlow)) {
            throw new CheckedException("拷贝的人机排位没有同步人机排位工序流");
        }
    }

    /**
     * 检查主副本排名
     *
     * @param currentRank 当前排名
     * @param copyRank    复制等级
     */
    private void checkCopyRankMain(Rank currentRank, Rank copyRank) {
        if (currentRank == null) {
            throw new CheckedException("当前人机记录存在异常，请查验");
        }
        if (copyRank == null) {
            throw new CheckedException("拷贝的人机记录存在异常，请查验");
        }
    }


    /**
     * 计算台站数据
     *
     * @param rankStation    秩站
     * @param tmpProcessList tmp进程列表
     */
    private void computeStationData(RankStation rankStation, List<RankStationProcess> tmpProcessList) {
        if (CollUtil.isEmpty(tmpProcessList)) {
            return;
        }
        if (rankStation == null) {
            return;
        }
        tmpProcessList = tmpProcessList.stream().sorted(Comparator.comparing(RankStationProcess::getSortNum)).toList();
        rankStation.setConnectProcessCode(tmpProcessList.stream().map(RankStationProcess::getProcessCode).collect(Collectors.joining(",")));
        rankStation.setConnectProcessSortNumber(tmpProcessList.stream().map(i -> String.valueOf(i.getSortNum())).collect(Collectors.joining(",")));
        rankStation.setStandTime(tmpProcessList.stream().filter(i -> i.getStandTime() != null).mapToInt(RankStationProcess::getStandTime).sum());
        rankStation.setLeadTime(tmpProcessList.stream().filter(i -> i.getLeadTime() != null).mapToInt(RankStationProcess::getLeadTime).sum());
    }

    /**
     * 检查复制参数
     *
     * @param rankAddDto 秩加dto
     */
    private void checkCopyParam(RankAddDto rankAddDto) {
        if (StrUtil.isBlank(rankAddDto.getRankId())) {
            throw new CheckedException("人机排位主键不能为空");
        }
        if (StrUtil.isBlank(rankAddDto.getCopyRankId())) {
            throw new CheckedException("拷贝的人机排位主键不能为空");
        }
    }

    /**
     * 人机排位拷贝校验功能
     *
     * @param rankAddDto 秩加dto
     */
    @Override
    public String checkCopyProcess(RankAddDto rankAddDto) {
        //校验参数
        checkCopyParam(rankAddDto);
        //查询当前人机排位主表
        Rank currentRank = biz.queryById(rankAddDto.getRankId());
        //查询拷贝的人机排位主表
        Rank copyRank = biz.queryById(rankAddDto.getCopyRankId());
        checkCopyRankMain(currentRank, copyRank);
        //查询当前人机排位工序流
        List<RankProcessFlow> currentProcessFlow = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().eqRankId(rankAddDto.getRankId()).build());
        //查询拷贝的人机排位工序流
        List<RankProcessFlow> copyProcessFlow = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().eqRankId(rankAddDto.getCopyRankId()).build());
        checkCopyRankProcessFlow(currentProcessFlow, copyProcessFlow);
        //过滤掉非吊挂工段
        currentProcessFlow = currentProcessFlow.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).toList();
        copyProcessFlow = copyProcessFlow.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).toList();
        //校验工序是否相同
        List<String> current = currentProcessFlow.stream().map(RankProcessFlow::getProcessCode).toList();
        List<String> copy = copyProcessFlow.stream().map(RankProcessFlow::getProcessCode).toList();
        List<RankProcessFlow> checkProcessList = copyProcessFlow.stream().filter(i -> !current.contains(i.getProcessCode())).toList();
        List<RankProcessFlow> finalCurrentProcessFlow = currentProcessFlow;
        List<RankProcessFlow> checkDisableProcessList = copyProcessFlow.stream().filter(i -> finalCurrentProcessFlow.stream().anyMatch(j -> Objects.equals(i.getDisableFlag(), DisableFlag.ABLE.getCode())
                && (Objects.equals(i.getProcessCode(), j.getProcessCode()) && !Objects.equals(i.getDisableFlag(), j.getDisableFlag())))).toList();
        if (CollUtil.isNotEmpty(checkProcessList) || CollUtil.isNotEmpty(checkDisableProcessList)) {
            StringBuilder msg = new StringBuilder();
            msg.append("复制款与当前款款存在工序差异，请进入编排阶段检查");
            if (CollUtil.isNotEmpty(checkProcessList)) {
                msg.append(" 以下工序在当前人机不存在: ").append(StrUtil.join(",", checkProcessList.stream().map(RankProcessFlow::getProcessCode).toList()));
            }
            if (CollUtil.isNotEmpty(checkDisableProcessList)) {
                msg.append(" 以下工序在当前人机是禁用状态: ").append(StrUtil.join(",", checkDisableProcessList.stream().map(RankProcessFlow::getProcessCode).toList()));
            }
            throw new CheckedException(msg.toString());
        }
        //当前款多的工序，要进行提示
        List<RankProcessFlow> warningProcessList = currentProcessFlow.stream().filter(i -> !copy.contains(i.getProcessCode())).toList();
        //
        List<RankProcessFlow> warningDisableProcessList = copyProcessFlow.stream().filter(i -> finalCurrentProcessFlow.stream().anyMatch(j -> Objects.equals(i.getDisableFlag(), DisableFlag.DISABLE.getCode())
                && (Objects.equals(i.getProcessCode(), j.getProcessCode()) && !Objects.equals(i.getDisableFlag(), j.getDisableFlag())))).toList();
        if (CollUtil.isNotEmpty(warningProcessList) || CollUtil.isNotEmpty(warningDisableProcessList)) {
            StringBuilder msg = new StringBuilder();
            msg.append("当前款存在复制款款禁用/无的工序，请进入编排阶段检查");
            if (CollUtil.isNotEmpty(checkProcessList)) {
                msg.append(" 以下工序在复制款不存在: ").append(StrUtil.join(",", warningProcessList.stream().map(RankProcessFlow::getProcessCode).toList()));
            }
            if (CollUtil.isNotEmpty(checkDisableProcessList)) {
                msg.append(" 以下工序在复制款是禁用状态: ").append(StrUtil.join(",", warningDisableProcessList.stream().map(RankProcessFlow::getProcessCode).toList()));
            }
            return msg.toString();
        }

        return "";
    }

    /**
     * 修改班组
     *
     * @param rankModifyDto 排名修改数据
     */
    @Override
    public void updateDept(RankModifyDto rankModifyDto) {
        //1. 查询对应的人机排位
        Rank rank = biz.queryById(rankModifyDto.getId());
        if (rank == null) {
            throw new CheckedException("人机排位记录查询异常，请核实");
        }
        AccountDeptViewDto deptViewDto = deptClient.queryById(AccountDeptQueryDto.builder().id(rankModifyDto.getDeptId()).build());
        if (deptViewDto == null) {
            throw new CheckedException("没有查到指定部门,请核实");
        }
        rank.setDeptId(deptViewDto.getId());
        rank.setDeptName(deptViewDto.getName());
        biz.updateById(rank);
    }


    /**
     * 获取车站地图
     *
     * @param rankId 等级
     */
    private Map<String, List<RankStationProcess>> getStationMap(String rankId) {
        Map<String, List<RankStationProcess>> stationMap = null;
        List<RankStationProcess> rankStationProcesses = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankId(rankId).build());
        if (CollUtil.isNotEmpty(rankStationProcesses)) {
            stationMap = rankStationProcesses.stream().collect(Collectors.groupingBy(RankStationProcess::getRankStationId));
        }
        return stationMap;
    }


    /**
     * 初始化对象查询结果
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(RankViewDto viewDto) {
        if (viewDto != null) {
            RankStationQueryDto build = RankStationQueryDto.builder().eqRankId(viewDto.getId()).build();
            build.setSortColumn("+spanLineFlag,+stationCode");
            List<RankStation> rankStations = rankStationBiz.queryList(build);
            List<RankStationViewDto> rankStationViewDtoList = RankStationMapper.INSTANCE.entityList2ViewDtoList(rankStations);

            Map<String, List<RankStationProcess>> stationMap = getStationMap(viewDto.getId());

            if (CollUtil.isNotEmpty(rankStationViewDtoList)) {

                List<String> stationIdList = rankStationViewDtoList.stream().map(RankStationViewDto::getStationId).distinct().toList();

                Map<String, Station> stationIdMap = getStationMap(stationIdList);

                List<RankProcessFlow> rankProcessFlows = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().rankId(viewDto.getId()).build());
                Map<String, RankProcessFlow> processFlowMap = getProcessFlowMap(rankProcessFlows);

                for (RankStationViewDto rankStation : rankStationViewDtoList) {
                    initStandTimeAndProcess(rankStation, stationMap, processFlowMap);

                    initStationInfo(rankStation, stationIdMap);

                }
            }

            //如果是桥接站则不展示
            if (CollUtil.isNotEmpty(rankStationViewDtoList)) {
                rankStationViewDtoList = rankStationViewDtoList.stream().filter(i -> !Boolean.FALSE.equals(i.getDisplayStatus())).toList();
            }
            viewDto.setStationList(rankStationViewDtoList);
        }
    }

    /**
     * 初始化站信息
     *
     * @param rankStation  排名站
     * @param stationIdMap 车站id图
     */
    private void initStationInfo(RankStationViewDto rankStation, Map<String, Station> stationIdMap) {
        if (CollUtil.isNotEmpty(stationIdMap) && StrUtil.isNotBlank(rankStation.getStationId())) {
            Station station = stationIdMap.get(rankStation.getStationId());
            if (ObjectUtil.isNotEmpty(station)) {
                rankStation.setStationUserId(station.getCurrentUserId());
                rankStation.setStationUserName(station.getCurrentUserName());
                rankStation.setStationTypeCode(station.getStationTypeCode());
                rankStation.setStationStatus(station.getStationStatus());
                rankStation.setMaxVolume(station.getMaxVolume());
                rankStation.setOnTrackVolume(station.getOnTrackVolume());
                rankStation.setCurrentVolume(station.getCurrentVolume());
                rankStation.setDisplayStatus(station.getDisplayStatus());
            }
        }
    }

    /**
     * 初始化等待时间和进程
     *
     * @param rankStation    排名站
     * @param stationMap     车站地图
     * @param processFlowMap 工艺流程图
     */
    private void initStandTimeAndProcess(RankStationViewDto rankStation, Map<String, List<RankStationProcess>> stationMap, Map<String, RankProcessFlow> processFlowMap) {
        if (CollUtil.isNotEmpty(stationMap)) {
            List<RankStationProcess> stationProcessList = stationMap.get(rankStation.getId());
            if (CollUtil.isNotEmpty(stationProcessList)) {
                List<RankStationProcessViewDto> processViewDtoList = RankStationProcessMapper.INSTANCE.entityList2ViewDtoList(stationProcessList);
                for (RankStationProcessViewDto rankStationProcessViewDto : processViewDtoList) {
                    if (CollUtil.isNotEmpty(processFlowMap) && processFlowMap.containsKey(rankStationProcessViewDto.getProcessId())) {
                        rankStationProcessViewDto.setReflowFlag(processFlowMap.get(rankStationProcessViewDto.getProcessId()).getReflowFlag());
                        rankStationProcessViewDto.setReflowFlagName(RankReflowFlag.getNameByCode(processFlowMap.get(rankStationProcessViewDto.getProcessId()).getReflowFlag()));
                    }
                }
                rankStation.setStationProcessList(processViewDtoList.stream().sorted(Comparator.comparingInt(RankStationProcessViewDto::getSortNum)).toList());
                rankStation.setStandTime(processViewDtoList.stream().filter(i -> i.getStandTime() != null).mapToInt(RankStationProcessViewDto::getStandTime).sum());
            }
        }
    }

    /**
     * 获取工艺流程图
     *
     * @param rankProcessFlows 排名流程
     * @return {@link Map }<{@link String }, {@link RankProcessFlow }>
     */
    private Map<String, RankProcessFlow> getProcessFlowMap(List<RankProcessFlow> rankProcessFlows) {
        Map<String, RankProcessFlow> processFlowMap = null;
        if (CollUtil.isNotEmpty(rankProcessFlows)) {
            List<String> tmpErrorMsg = new ArrayList<>();
            rankProcessFlows.stream().collect(Collectors.groupingBy(RankProcessFlow::getProcessCode)).forEach((getProcessCode, tmpList) -> {
                if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                    tmpErrorMsg.add(getProcessCode);
                }
            });
            if (CollUtil.isNotEmpty(tmpErrorMsg)) {
                throw new CheckedException("存在重复工序，重复工序工序代码:" + String.join(",", tmpErrorMsg));
            }
            processFlowMap = rankProcessFlows.stream().collect(Collectors.toMap(RankProcessFlow::getProcessId, Function.identity()));
        }
        return processFlowMap;
    }

    /**
     * 获取车站地图
     *
     * @param stationIdList 站点id列表
     * @return {@link Map }<{@link String }, {@link Station }>
     */
    private Map<String, Station> getStationMap(List<String> stationIdList) {
        Map<String, Station> stationIdMap = new HashMap<>();
        List<Station> stations = stationBiz.queryList(HangerStationQueryDto.builder().idList(stationIdList).build());
        if (CollUtil.isNotEmpty(stations)) {
            stationIdMap = stations.stream().collect(Collectors.toMap(Station::getId, Function.identity()));
        }
        return stationIdMap;
    }


    /**
     * 初始化列表查询结果
     *
     * @param list 列表
     */
    private void initListResult(List<RankViewDto> list) {
        if (CollUtil.isNotEmpty(list)) {
            for (RankViewDto rankViewDto : list) {
                rankViewDto.setStatusName(RankStatus.getNameByCode(rankViewDto.getStatus()));
                if (rankViewDto.getStatus() != null) {
                    rankViewDto.setBtnsStatus(rankViewDto.getStatus());
                    //0：待分配;1：已分配;2：生产中;3：已完成  前端生产中和已完成与表里是相反的
                    if (rankViewDto.getStatus() == 3) {
                        rankViewDto.setBtnsStatus(2);
                    } else if (rankViewDto.getStatus() == 2) {
                        rankViewDto.setBtnsStatus(3);
                    }
                }
            }
        }
    }

}
