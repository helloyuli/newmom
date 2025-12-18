package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.enums.hanger.StationType;
import com.cnatii.mom.common.hanger.dto.add.StorageTaskAddDto;
import com.cnatii.mom.common.hanger.dto.add.StorageTaskDetileAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StorageTaskModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.StorageTaskViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.api.InaApi;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.service.StorageTaskService;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 存储杆呼叫任务主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@RequiredArgsConstructor
@Service
@Slf4j
@Transactional(rollbackFor = Exception.class)
public class StorageTaskServiceImpl implements StorageTaskService {

    private final StorageTaskBiz biz;

    private final AccountUserClient accountUserClient;

    private final CarrierBiz carrierBiz;

    private final StationBiz stationBiz;

    private final StorageTaskBiz storageTaskBiz;

    private final StorageTaskDetileBiz storageTaskDetileBiz;

    private final BirdStorageBiz birdStorageBiz;

    private final BirdStorageDetailsBiz birdStorageDetailsBiz;

    private final InaApi inaApi;

    private final MesApi mesApi;

    /**
     * 定时任务查询未完成的呼叫任务分批次呼叫
     */
    public void storageTaskTiredCarrierAllocation() {
        log.info("开始执行定时任务查询未完成的呼叫任务分批次呼叫");
        //查询未完成任务
        List<StorageTask> storageTaskList = storageTaskBiz.queryList(StorageTaskQueryDto.builder().finshStatus(false).build());
        //查询每个任务下一站空余
        if (CollUtil.isEmpty(storageTaskList)) {
            return;
        }
        for (StorageTask storageTask : storageTaskList) {
            log.info("{}执行任务id{}", CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, LocalDateTime.now()), storageTask.getId());
            //该任务下空余未完成衣架
            StorageTaskDetileQueryDto storageTaskDetileQueryDto = StorageTaskDetileQueryDto.builder()
                    .storageTaskId(storageTask.getId())
                    .finshStatus(false)
                    .build();
            storageTaskDetileQueryDto.setSortColumn("+trainSort");
            List<StorageTaskDetile> storageTaskDetileList = storageTaskDetileBiz.queryList(storageTaskDetileQueryDto);
            if (CollUtil.isEmpty(storageTaskDetileList)) {
                //更新主任务完成
                StorageTaskModifyDto modifyStorageTaskDto = new StorageTaskModifyDto();
                modifyStorageTaskDto.setId(storageTask.getId());
                modifyStorageTaskDto.setFinshStatus(true);
                modifyStorageTaskDto.setUpdateTime(LocalDateTime.now());
                storageTaskBiz.update(modifyStorageTaskDto);
                continue;
            }
            //每个存储杆对应衣架
            Map<String, List<StorageTaskDetile>> stationCarrierMap = getStationCarrierMap(storageTaskDetileList);
            int allnum; //呼出数量
            Map<String, Station> nextStationMap = new HashMap<>(); //下一站集合
            Map<String, Integer> nextStationNumMap = new HashMap<>(); //每个站位空余数
            if (CommonStringUtils.isNotEmpty(storageTask.getRuleDryerIds())) {
                //计算下货件数
                List<String> dryerStationidList = Arrays.stream(storageTask.getRuleDryerIds().split(",")).map(String::valueOf).toList();
                List<String> packgStationidList = Arrays.stream(storageTask.getRulePackgIds().split(",")).map(String::valueOf).toList();
                List<Station> dryerStationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(dryerStationidList).build());
                List<Station> packgStationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(packgStationidList).build());
                int dryernum = 0;//烘干空余
                int packgnum = 0;//包装空余
                for (Station station : dryerStationList) {
                    int temp = station.getMaxVolume() - station.getCurrentVolume();
                    if (temp > 0) {
                        dryernum += temp;
                        nextStationMap.put(station.getId(), station);
                        nextStationNumMap.put(station.getId(), temp);
                    }
                }
                packgnum = getPackgnum(packgStationList, packgnum);
                allnum = Math.min(dryernum, packgnum);
            } else {
                List<String> packgStationidList = Arrays.stream(storageTask.getRulePackgIds().split(",")).map(String::valueOf).toList();
                List<Station> packgStationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(packgStationidList).build());
                int packgnum = 0;//包装空余
                for (Station station : packgStationList) {
                    int temp = station.getMaxVolume() - station.getCurrentVolume();
                    if (temp > 0) {
                        packgnum += temp;
                        nextStationMap.put(station.getId(), station);
                        nextStationNumMap.put(station.getId(), temp);
                    }
                }
                allnum = packgnum;
            }
            //所有呼出衣架
            List<StorageTaskDetile> allStorageTaskDetileList = new ArrayList<>();
            //根据空余站位分配任务批次衣架
            List<Map.Entry<String, List<StorageTaskDetile>>> list = new ArrayList<Map.Entry<String, List<StorageTaskDetile>>>(stationCarrierMap.entrySet());
            Collections.sort(list, new Comparator<Map.Entry<String, List<StorageTaskDetile>>>() {
                @Override
                public int compare(Map.Entry<String, List<StorageTaskDetile>> o1, Map.Entry<String, List<StorageTaskDetile>> o2) {
                    int size1 = o1.getValue().size();
                    int size2 = o2.getValue().size();
                    return size1 - size2;
                }
            });
            for (Map.Entry<String, List<StorageTaskDetile>> mapping : list) {
                List<StorageTaskDetile> taskDetileList = mapping.getValue();
                int size = taskDetileList.size(); //衣架数
                if (allnum > size) {
                    allStorageTaskDetileList.addAll(taskDetileList);
                    allnum = allnum - size;
                } else {
                    allStorageTaskDetileList.addAll(taskDetileList.subList(0, allnum));
                    break;
                }
            }
            //将所有衣架下发衣拿出仓
            List<Map.Entry<String, Integer>> numlist = new ArrayList<Map.Entry<String, Integer>>(nextStationNumMap.entrySet());
            Collections.sort(numlist, new Comparator<Map.Entry<String, Integer>>() {
                @Override
                public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                    return o2.getValue().compareTo(o1.getValue());
                }
            });
            Map<String, List<StorageTaskDetile>> sendYnCarrierMap = new LinkedHashMap<>();
            int allcarrersize = allStorageTaskDetileList.size(); //所有出仓衣架数
            int subsize = 0; //截取位数
            for (Map.Entry<String, Integer> mapping : numlist) {
                String stationid = mapping.getKey();
                int num = mapping.getValue();
                if (num < allcarrersize) {
                    sendYnCarrierMap.put(stationid, allStorageTaskDetileList.subList(subsize, subsize + num));
                    allcarrersize = allcarrersize - num;
                    subsize = subsize + num;
                } else {
                    sendYnCarrierMap.put(stationid, allStorageTaskDetileList.subList(subsize, subsize + allcarrersize));
                    break;
                }
            }
            Map<String, Station> carrierStationMap = new HashMap<>();
            List<String> carrierIds = new ArrayList<>();
            List<StorageTaskDetile> updateTaskStatusList = new ArrayList<>();//更新任务明细
            //下发衣拿出仓
            for (String stationid : sendYnCarrierMap.keySet()) {
                Station station = nextStationMap.get(stationid);
                List<StorageTaskDetile> taskDetileList = sendYnCarrierMap.get(stationid);
                for (StorageTaskDetile task : taskDetileList) {
                    inaApi.storageCarrierChangeDestination(station.getLineCode(), station.getStationCode(), task.getCarrierCode(), station.getInOrbitCode());
                    task.setFinshStatus(true);
                    task.setNextStationId(station.getId());
                    task.setNextStationCode(station.getStationCode());
                    task.setNextOrbitCode(station.getInOrbitCode());
                    updateTaskStatusList.add(task);
                    carrierIds.add(task.getCarrierId());
                    carrierStationMap.put(task.getCarrierId(), station);
                }
            }
            storageTaskDetileBiz.updateBatchById(updateTaskStatusList);
            //更新衣架下一站
            if (!carrierIds.isEmpty()) {
                List<Carrier> nextStationList = carrierBiz.queryList(HangerCarrierQueryDto.builder().idList(carrierIds).build());
                for (Carrier carrier : nextStationList) {
                    Station station = carrierStationMap.get(carrier.getId());
                    carrier.setPrevStationId(carrier.getStationOrbitId());
                    carrier.setPrevInOrbitCode(carrier.getInOrbitCode());
                    carrier.setInOrbitCode("");
                    carrier.setStationOrbitId("");
                    carrier.setNextStationId(station.getId());
                    carrier.setNextOrbitCode(station.getInOrbitCode());
                    carrier.setHangerStorageTaskId(storageTask.getId());
                    String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
                    RedisUtils.setCacheObject(destinationRedisKey, station, Duration.ofDays(14));
                }
                carrierBiz.updateBatchById(nextStationList);
            }
        }
    }

    private static int getPackgnum(List<Station> packgStationList, int packgnum) {
        for (Station station : packgStationList) {
            int temp = station.getMaxVolume() - station.getCurrentVolume();
            if (temp > 0) {
                packgnum += temp;
            }
        }
        return packgnum;
    }

    private static Map<String, List<StorageTaskDetile>> getStationCarrierMap(List<StorageTaskDetile> storageTaskDetileList) {
        Map<String, List<StorageTaskDetile>> stationCarrierMap = new HashMap<>();
        for (StorageTaskDetile storageTaskDetile : storageTaskDetileList) {
            String stationid = storageTaskDetile.getCurrentStationId();
            if (stationCarrierMap.containsKey(stationid)) {
                stationCarrierMap.get(stationid).add(storageTaskDetile);
            } else {
                List<StorageTaskDetile> newList = new ArrayList<>();
                newList.add(storageTaskDetile);
                stationCarrierMap.put(stationid, newList);
            }
        }
        return stationCarrierMap;
    }

    /**
     * 出库方案页面方案设置保存存储呼叫任务主表
     *
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(StorageTaskAddDto addDto) {

        //1.初始化数据
        StorageTaskAddDto storageTaskAddDto = this.addDtoInit(addDto);

        //2.操作数据
        String id = biz.add(storageTaskAddDto);

        //新增明细数据
        addDetileDtoInit(addDto, id);
        return true;
    }


    /**
     * 出库方案查询历史呼叫任务数据列表信息
     *
     * @param queryStorageTaskDto
     * @return
     */
    @Override
    public PageInfo<StorageTaskViewDto> queryStorageTaskModel(StorageTaskQueryDto queryStorageTaskDto) {

        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryStorageTaskDto.getCreateTimeList())) {
            List<String> dayDates = queryStorageTaskDto.getCreateTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryStorageTaskDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryStorageTaskDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        } else {
            //无时间区间 默认查询当天
            queryStorageTaskDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(LocalDate.now().atStartOfDay()));
            queryStorageTaskDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(LocalDate.now().atStartOfDay()));
        }

        List<StorageTask> storageTasks = biz.queryList(queryStorageTaskDto);

        //站位id转换站位name
        Map<String, String> stationNameMap = stationBiz.queryList(new HangerStationQueryDto())
                .stream()
                .filter(station -> (station.getStationTypeCode().equals(StationType.POSITION.getCode())
                        || station.getStationTypeCode().equals(StationType.PACKAGE.getCode())
                        || station.getStationTypeCode().equals(StationType.DRY_BIN.getCode())))
                .collect(Collectors.toMap(station -> station.getId(), station -> station.getStationName()));

        List<StorageTaskViewDto> storageTaskViewDtos = new ArrayList<>();
        for (StorageTask storageTask : storageTasks) {
            //根据当前呼叫任务款,货,当前站位查询衣架信息
            List<Carrier> carriers = carrierBiz.queryList(new HangerCarrierQueryDto().builder()
                    .currentStationId(storageTask.getStationId())
                    .style(storageTask.getStyle())
                    .articleNo(storageTask.getArticleNo()).build());

            //存储站位name集合
            List<String> ruleDryNames = new ArrayList<>();
            List<String> rulePackgNames = new ArrayList<>();
            List<String> ruleStoreNames = new ArrayList<>();

            // 存储杆name转换
            if (CommonStringUtils.isNotBlank(storageTask.getRuleStoreIds())) {
                String[] ruleStoreIds = storageTask.getRuleStoreIds().split(",");
                for (int i = 0; i < ruleStoreIds.length; i++) {
                    if (stationNameMap.containsKey(ruleStoreIds[i])) {
                        ruleStoreNames.add(stationNameMap.get(ruleStoreIds[i]));
                    }
                }
            }

            //烘干机name转换
            if (CommonStringUtils.isNotBlank(storageTask.getRuleDryerIds())) {
                String[] ruleDryIds = storageTask.getRuleDryerIds().split(",");
                for (int i = 0; i < ruleDryIds.length; i++) {
                    if (stationNameMap.containsKey(ruleDryIds[i])) {
                        ruleDryNames.add(stationNameMap.get(ruleDryIds[i]));
                    }
                }
            }

            //打包站name转换
            if (CommonStringUtils.isNotBlank(storageTask.getRulePackgIds())) {
                String[] rulePackgIds = storageTask.getRulePackgIds().split(",");
                for (int i = 0; i < rulePackgIds.length; i++) {
                    if (stationNameMap.containsKey(rulePackgIds[i])) {
                        rulePackgNames.add(stationNameMap.get(rulePackgIds[i]));
                    }
                }
            }

            //返回前端数据封装
            StorageTaskViewDto storageTaskViewDto = new StorageTaskViewDto()
                    .builder()
                    .countryName(storageTask.getCountryName())
                    .style(storageTask.getStyle())
                    .articleNo(storageTask.getArticleNo())
                    .singleFlowMeasures(storageTask.getSingleFlowMeasures())
                    .color("")
                    .styleClassifyName("")
                    .lineName(storageTask.getLineName())
                    .stationCode(storageTask.getStationCode())
                    .stationName(String.join(",", ruleStoreNames))
                    .carrierSum(carriers.size())
                    .dryerStatus(CollUtil.isNotEmpty(ruleDryNames) ? "是" : "否")
                    .ruleDryerIds(String.join(",", ruleDryNames))
                    .rulePackgIds(String.join(",", rulePackgNames))
                    .checkUserName(storageTask.getCheckUserName())
                    .packgNum(storageTask.getPackgNum()).checkUserName(storageTask.getCheckUserName())
                    .createName(storageTask.getCreateName()).createTime(storageTask.getCreateTime()).build();

            storageTaskViewDtos.add(storageTaskViewDto);
        }

        PageInfo<StorageTaskViewDto> srcPageInfo = new PageInfo<>(storageTaskViewDtos);

        return srcPageInfo;
    }

    /**
     * 初始化数据
     *
     * @param addDto
     * @return
     */
    private StorageTaskAddDto addDtoInit(StorageTaskAddDto addDto) {
        //1.数据校验
        if (CollUtil.isEmpty(addDto.getBirdStorageIds())) {
            throw new ServiceException("出库方案保存基础页面id为空 新增失败");
        }

        // 判断是否烘干
        if (addDto.getIsDried() != null && addDto.getIsDried()) {
            if (CollUtil.isEmpty(addDto.getRuleDryerIdList())) {
                throw new ServiceException("请选择烘干机");
            }
        }

        List<BirdStorage> birdStorages = birdStorageBiz.queryList(new BirdStorageQueryDto().builder().idList(addDto.getBirdStorageIds()).build());

        // 获取衣架数量总合
        int carrierSum = birdStorages.stream().mapToInt(BirdStorage::getBridStorageSum).sum();

        List<String> stationIds = birdStorages
                .stream()
                .map(birdStorage -> birdStorage.getStationId()).distinct().collect(Collectors.toList());

        Map<String, String> stationCodeMap = birdStorages
                .stream()
                .collect(Collectors.toMap(birdStorage -> birdStorage.getStationCode(), birdStorage -> birdStorage.getStationName(), (k1, k2) -> k1));

        BirdStorage birdStorage = birdStorages.get(0);

        // 根据站位 款色码查询历史任务的呼叫数量
        List<StorageTaskViewDto> storageTaskViewDtos = queryStorageTaskModel(new StorageTaskQueryDto()
                .builder()
                .articleNo(birdStorage.getArticleNo())
                .style(birdStorage.getStyle())
                .singleFlowMeasures(birdStorage.getMeasures())
                .countryName(birdStorage.getCountryName())
                .build()).getList();

        int pagesum = 0;
        if (CollUtil.isNotEmpty(storageTaskViewDtos)) {
            //历史任务呼叫总数量
            pagesum = storageTaskViewDtos.stream().mapToInt(StorageTaskViewDto::getPackgNum).sum();
        }

        if (addDto.getPackgNum() != null) {
            if (addDto.getPackgNum() > carrierSum) {
                throw new ServiceException("页面包装数量大于在库数量 新增失败");
            }

            if (addDto.getPackgNum() > carrierSum - pagesum) {
                throw new ServiceException("页面包装数量大于当前(在库衣架数量-历史任务衣架数量) 新增失败");
            }

        }


        //任务烘干机id集合
        String ruleDryerIds = "";
        if (CollUtil.isNotEmpty(addDto.getRuleDryerIdList())) {
            ruleDryerIds = String.join(",", addDto.getRuleDryerIdList());
        }
        List<String> stationCode = new ArrayList<>();

        for (String key : stationCodeMap.keySet()) {
            stationCode.add(key);
        }

        //任务存储杆id集合
        String ruleStoreIds = String.join(",", stationIds);

        //任务存储杆code集合
        String ruleStoreCodes = String.join(",", stationCode);

        //任务包装站id集合
        String rulePackgIds = "";
        if (CollUtil.isNotEmpty(addDto.getRulePackgIdList())) {
            rulePackgIds = String.join(",", addDto.getRulePackgIdList());
        }

        //员工id集合
        String chekUserId = "";
        if (CollUtil.isNotEmpty(addDto.getCheckUserIdList())) {
            chekUserId = String.join(",", addDto.getCheckUserIdList());
        }

        // 员工姓名name值转换
        List<String> usernameList = new ArrayList<>();
        if (CollUtil.isNotEmpty(addDto.getCheckUserIdList())) {
            Map<String, Object> userMap = new HashMap<>();
            userMap.put("idList", addDto.getCheckUserIdList());
            List<AccountUserViewDto> allInfo = mesApi.getAccountUserAllInfo(userMap);

            if (CollUtil.isNotEmpty(allInfo)) {
                usernameList = allInfo
                        .stream()
                        .map(accountUserViewDto -> accountUserViewDto.getName())
                        .collect(Collectors.toList());
            }
        }

        //员工姓名集合
        String chekUserName = String.join(",", usernameList);

        //封装数据
        StorageTaskAddDto storageTaskAddDto = new StorageTaskAddDto().builder()
                .tenantId(TenantEnum.CHANGTING.getCode())
                .storageTaskCode(this.codeUtil())
                .countryName(birdStorage.getCountryName())
                .style(birdStorage.getStyle())
                .articleNo(birdStorage.getArticleNo())
                .singleFlowMeasures(birdStorage.getMeasures())
                .lineName(birdStorage.getLineName())
                .stationId(addDto.getStationId())
                .stationCode(ruleStoreCodes)
                .ruleStoreIds(ruleStoreIds)
                .rulePackgIds(rulePackgIds)
                .ruleDryerIds(ruleDryerIds)
                .packgNum(addDto.getPackgNum())
                .checkUserId(chekUserId)
                .checkUserName(chekUserName)
                .finshStatus(false)
                .build();

        return storageTaskAddDto;
    }

    /**
     * 初始化数据
     *
     * @param addDto
     * @return
     */
    private void addDetileDtoInit(StorageTaskAddDto addDto, String taskheadid) {
        List<BirdStorage> birdStorages = birdStorageBiz
                .queryList(new BirdStorageQueryDto().builder().idList(addDto.getBirdStorageIds()).build());

        //按照存储杆分组
        Map<String, List<BirdStorage>> stationBirdMap = new LinkedHashMap<>();
        for (BirdStorage birdStorage : birdStorages) {
            String stationid = birdStorage.getStationId();
            if (stationBirdMap.containsKey(stationid)) {
                stationBirdMap.get(stationid).add(birdStorage);
            } else {
                List<BirdStorage> newbirdStorageList = new ArrayList<>();
                newbirdStorageList.add(birdStorage);
                stationBirdMap.put(stationid, newbirdStorageList);
            }
        }
        List<Map.Entry<String, List<BirdStorage>>> stationBirodEntylist = new ArrayList<Map.Entry<String, List<BirdStorage>>>(stationBirdMap.entrySet());
        //按照衣架数排序
        Collections.sort(stationBirodEntylist, new Comparator<Map.Entry<String, List<BirdStorage>>>() {
            @Override
            public int compare(Map.Entry<String, List<BirdStorage>> o1, Map.Entry<String, List<BirdStorage>> o2) {
                List<BirdStorage> newList1 = o1.getValue();
                List<BirdStorage> newList2 = o2.getValue();
                int temp1 = 0;
                int temp2 = 0;
                for (BirdStorage birdStorage : newList1) {
                    temp1 = temp1 + birdStorage.getBridStorageSum();
                }
                for (BirdStorage birdStorage : newList2) {
                    temp2 = temp2 + birdStorage.getBridStorageSum();
                }
                return temp1 - temp2;
            }
        });

        int allpacknum = 0;
        int packnum = 0;
        if (addDto.getPackgNum() != null) {
            allpacknum = addDto.getPackgNum(); //呼叫任务衣架总数
            packnum = addDto.getPackgNum(); //呼叫任务衣架总数
        }
        int allnum = 0; //呼出数量
        Map<String, Station> nextStationMap = new HashMap<>(); //下一站集合
        Map<String, Integer> nextStationNumMap = new LinkedHashMap<>(); //每个站位空余数
        if (CollUtil.isNotEmpty(addDto.getRuleDryerIdList())) {
            //计算下货件数
            List<String> dryerStationidList = addDto.getRuleDryerIdList();
            List<String> packgStationidList = addDto.getRulePackgIdList();
            List<Station> dryerStationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(dryerStationidList).build());
            List<Station> packgStationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(packgStationidList).build());
            int dryernum = 0;//烘干空余
            int packgnum = 0;//包装空余
            for (Station station : dryerStationList) {
                int temp = station.getMaxVolume() - station.getCurrentVolume();
                if (temp > 0) {
                    dryernum += temp;
                    nextStationMap.put(station.getId(), station);
                    nextStationNumMap.put(station.getId(), temp);
                }
            }
            packgnum = getPackgnum(packgStationList, packgnum);
            if (dryernum > packgnum) {
                allnum = packgnum;
            } else {
                allnum = dryernum;
            }
        } else {
            List<String> packgStationidList = addDto.getRulePackgIdList();
            List<Station> packgStationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(packgStationidList).build());
            int packgnum = 0;//包装空余
            for (Station station : packgStationList) {
                int temp = station.getMaxVolume() - station.getCurrentVolume();
                if (temp > 0) {
                    packgnum += temp;
                    nextStationMap.put(station.getId(), station);
                    nextStationNumMap.put(station.getId(), temp);
                }
            }
            allnum = packgnum;
        }
        if (packnum > allnum) { //最终呼叫出货数量
            packnum = allnum;
        }
        //下一站空余数排序
        List<Map.Entry<String, Integer>> numlist = new ArrayList<Map.Entry<String, Integer>>(nextStationNumMap.entrySet());
        Collections.sort(numlist, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });
        List<BirdStorageDetails> allupdateBirdStorageDetails = new ArrayList<>();
        List<StorageTaskDetileAddDto> addStorageTaskDetileDtoList = new ArrayList<>();
        Map<String, Station> carrierNextStationMap = new LinkedHashMap<>();
        Map<String, Station> carrierStationMap = new HashMap<>();
        List<String> carrierIds = new ArrayList<>();
        for (Map.Entry<String, List<BirdStorage>> birodmapping : stationBirodEntylist) {
            List<BirdStorage> newbirdStorages = birodmapping.getValue();
            List<BirdStorageDetails> allBirdStorageDetails = new ArrayList<>();
            for (BirdStorage birdStorage : newbirdStorages) {
                List<BirdStorageDetails> birdStorageDetails = birdStorageDetailsBiz
                        .queryList(new BirdStorageDetailsQueryDto().setBirdStorageId(birdStorage.getId())
                                .setBridStorageDetailsStatus(0L).setBridStorageDetailsCreatTask(0));
                if (CollUtil.isNotEmpty(birdStorageDetails) && birdStorageDetails.size() > 0) {
                    allBirdStorageDetails.addAll(birdStorageDetails);
                }
            }
            //通过排序队列排序
            Collections.sort(allBirdStorageDetails, new Comparator<BirdStorageDetails>() {
                @Override
                public int compare(BirdStorageDetails o1, BirdStorageDetails o2) {
                    return o1.getTrainSort().compareTo(o2.getTrainSort());
                }
            });
            for (BirdStorageDetails birdStorageDetail : allBirdStorageDetails) {
                StorageTaskDetileAddDto taskDetileAddDto = new StorageTaskDetileAddDto();
                taskDetileAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                taskDetileAddDto.setStorageTaskId(taskheadid);
                taskDetileAddDto.setCarrierId(birdStorageDetail.getCarrierId());
                taskDetileAddDto.setCarrierCode(birdStorageDetail.getCarrierCode());
                taskDetileAddDto.setCurrentLineId(birdStorageDetail.getLineId());
                taskDetileAddDto.setCurrentStationId(birdStorageDetail.getStationId());
                taskDetileAddDto.setCurrentStationCode(birdStorageDetail.getStationCode());
                taskDetileAddDto.setCountryName(birdStorageDetail.getCountryName());
                taskDetileAddDto.setCountryCode(birdStorageDetail.getCountryCode());
                taskDetileAddDto.setStyle(birdStorageDetail.getStyle());
                taskDetileAddDto.setArticleNo(birdStorageDetail.getArticleNo());
                taskDetileAddDto.setSingleFlowMeasures(birdStorageDetail.getMeasures());
                taskDetileAddDto.setLineName(birdStorageDetail.getLineName());
                taskDetileAddDto.setTrainSort(birdStorageDetail.getTrainSort());
                //呼叫任务下发衣拿
                if (packnum > 0) {
                    Station nextstation = null;
                    for (Map.Entry<String, Integer> mapping : numlist) {
                        String stationid = mapping.getKey();
                        int num = mapping.getValue();
                        if (num > 0) {
                            nextstation = nextStationMap.get(stationid);
                            mapping.setValue(num - 1);
                            break;
                        }
                    }
                    taskDetileAddDto.setFinshStatus(true);
                    taskDetileAddDto.setNextStationId(nextstation.getId());
                    taskDetileAddDto.setNextStationCode(nextstation.getStationCode());
                    taskDetileAddDto.setNextOrbitCode(nextstation.getInOrbitCode());
                    packnum -= 1;
                    carrierNextStationMap.put(birdStorageDetail.getCarrierCode(), nextstation);
                    carrierIds.add(birdStorageDetail.getCarrierId());
                    carrierStationMap.put(birdStorageDetail.getCarrierId(), nextstation);
                } else {
                    taskDetileAddDto.setFinshStatus(false);
                }
                addStorageTaskDetileDtoList.add(taskDetileAddDto);
                birdStorageDetail.setBridStorageDetailsCreatTask(1);
                allupdateBirdStorageDetails.add(birdStorageDetail);
                allpacknum -= 1;
                if (allpacknum <= 0) {
                    break;
                }
            }
            if (allpacknum <= 0) {
                break;
            }
        }
        storageTaskDetileBiz.batchAdd(addStorageTaskDetileDtoList);
        birdStorageDetailsBiz.updateBatchById(allupdateBirdStorageDetails);
        if (CollUtil.isNotEmpty(carrierIds)) {
            //更新衣架下一站
            List<Carrier> nextStationList = carrierBiz.queryList(HangerCarrierQueryDto.builder().idList(carrierIds).build());
            for (Carrier carrier : nextStationList) {
                Station station = carrierStationMap.get(carrier.getId());
                carrier.setPrevStationId(carrier.getStationOrbitId());
                carrier.setPrevInOrbitCode(carrier.getInOrbitCode());
                carrier.setInOrbitCode("");
                carrier.setStationOrbitId("");
                carrier.setNextStationId(station.getId());
                carrier.setNextOrbitCode(station.getInOrbitCode());
                carrier.setHangerStorageTaskId(taskheadid);
                String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
                RedisUtils.setCacheObject(destinationRedisKey, station, Duration.ofDays(14));
            }
            carrierBiz.updateBatchById(nextStationList);
        }
        //下发衣架目的站给衣拿
        for (String carrierCode : carrierNextStationMap.keySet()) {
            Station nextstation = carrierNextStationMap.get(carrierCode);
            inaApi.storageCarrierChangeDestination(nextstation.getLineCode(), nextstation.getStationCode(), carrierCode, nextstation.getInOrbitCode());
        }
    }

    /**
     * 生成任务编号有序
     *
     * @return
     */
    public Integer codeUtil() {
        StorageTask storageTask = biz.queryList(new StorageTaskQueryDto())
                .stream()
                .sorted(Comparator.comparing(StorageTask::getStorageTaskCode).reversed())
                .findFirst()
                .orElse(null);

        int i = 1;
        if (!Objects.isNull(storageTask)) {
            try {
                i = storageTask.getStorageTaskCode();
            } catch (Exception e) {
                storageTask.setStorageTaskCode(1);
                i = storageTask.getStorageTaskCode();
            }

        }
        i++;

        return i;
    }

    /**
     * 异步执行调用衣拿更改目的站
     *
     * @param carrierNextStationMap
     */
    @Async("asyncTaskExecutor")
    public void asyncSendInaChangeStation(Map<String, Station> carrierNextStationMap) {
        log.info("异步执行调用衣拿更改目的站 asyncSendInaChangeStation; carrierNextStationMap:{}", carrierNextStationMap);
        for (String carrierCode : carrierNextStationMap.keySet()) {
            Station nextstation = carrierNextStationMap.get(carrierCode);
            inaApi.storageCarrierChangeDestination(nextstation.getLineCode(), nextstation.getStationCode(), carrierCode, nextstation.getInOrbitCode());
        }
    }
}
