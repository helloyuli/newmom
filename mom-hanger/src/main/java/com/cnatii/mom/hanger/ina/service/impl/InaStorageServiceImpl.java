package com.cnatii.mom.hanger.ina.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.lock.annotation.Lock4j;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.InaException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.hanger.CarrierStatus;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.enums.hanger.StationType;
import com.cnatii.mom.common.hanger.dto.add.BirdStorageAddDto;
import com.cnatii.mom.common.hanger.dto.add.BirdStorageDetailsAddDto;
import com.cnatii.mom.common.hanger.dto.add.CarrierLogAddDto;
import com.cnatii.mom.common.hanger.dto.add.HangerCarrierAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCarrierModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerStationModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.StorageTaskDetileModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.ina.service.InaStorageService;
import com.cnatii.mom.hanger.ina.vo.*;
import com.cnatii.mom.hanger.properties.InaProperties;
import com.cnatii.mom.hanger.service.CarrierService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Field;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author zhangyu
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class InaStorageServiceImpl implements InaStorageService {

    private final InaProperties inaProperties;

    private final CarrierBiz carrierBiz;
    private final StationBiz stationBiz;
    private final StationOrbitBiz stationOrbitBiz;
    private final LineBiz lineBiz;
    private final CarrierLogBiz carrierLogBiz;
    private final StorageTaskBiz storageTaskBiz;
    private final WarehsRulesBiz warehsRulesBiz;
    private final StorageTaskDetileBiz storageTaskDetileBiz;

    private final CarrierService carrierService;

    private final BirdStorageBiz birdStorageBiz;
    private final BirdStorageDetailsBiz birdStorageDetailsBiz;


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void carrierIn(InaCarrierParam param) {
        Line line = lineBiz.queryByModel(HangerLineQueryDto.builder().eqLineCode(param.getLine_code()).build());
        if (Objects.isNull(line)) {
            throw new ServiceException("产线code不存在:" + param.getLine_code());
        }
        Station station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
        if (Objects.isNull(station)) {
            throw new InaException("站位编码不存在:" + param.getStation_code());
        }
        StationOrbit orbit = null;
        if (CommonStringUtils.isNotEmpty(param.getInfeed_code())) {
            orbit = stationOrbitBiz.queryByModel(StationOrbitQueryDto.builder().eqInOrbitCode(param.getInfeed_code()).build());
            if (Objects.isNull(orbit)) {
                throw new InaException("站位进轨号不存在:" + param.getInfeed_code());
            }
        }
        // 新增衣架
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            // 新增衣架
            this.addCarrier(param.getCarrier_code(), line.getId(), station.getId());
            return;
        }
        Date date = new Date();
        if (StationType.POSITION.getCode().equals(station.getStationTypeCode())) {
            // 更新衣架信息，新增队列序列号（时间戳+redis递增）
            String storageStationKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STORAGE_STATION_SORT + station.getStationCode();
            long increment = 1;
            if (RedisUtils.isExistsObject(storageStationKey)) {
                increment = RedisUtils.incrAtomicValue(storageStationKey);
            } else {
                increment = RedisUtils.incrAtomicValue(storageStationKey);
                RedisUtils.expire(storageStationKey, Duration.ofDays(1));
            }
            Long onlysort = date.getTime() + increment;
            /**
             * 新增鸟勾存储站位库存表
             */
            BirdStorage birdStorage = birdStorageBiz.queryByModel(BirdStorageQueryDto.builder().stationId(station.getId())
                    .eqCountryName(carrier.getCountryName()).eqStyle(carrier.getStyle())
                    .eqArticleNo(carrier.getArticleNo()).eqMeasures(carrier.getSingleFlowMeasures())
                    .lineCode(carrier.getSingleFlowLineName()).build());
            if (Objects.isNull(birdStorage)) {
                //新增主表
                birdStorage = this.addBirdStorage(station, carrier);
            } else {
                //修改衣架数
                birdStorage.setBridStorageSum(birdStorage.getBridStorageSum() + 1);
                birdStorageBiz.updateById(birdStorage);
            }
            //更新衣架信息
            carrier = this.updateCarrierInfo(line.getId(), station.getId(), carrier, orbit, onlysort, birdStorage.getId());
            //新增从表
            this.addBirdStorageDetails(station, carrier, birdStorage.getId(), onlysort);
        } else if (StationType.DRY_BIN.getCode().equals(station.getStationTypeCode())
                || StationType.PACKAGE.getCode().equals(station.getStationTypeCode())
                || StationType.RECYCLE_BIN.getCode().equals(station.getStationTypeCode())) {
            carrier = this.updateCarrierInfo(line.getId(), station.getId(), carrier, orbit);
        }
        /**
         * 更新站位衣架数
         */
        // 修改站位的当前衣架数量
        //this.updateStationVolumeAtIn(station);
        //呼叫任务标记完成
        if (!Objects.isNull(carrier.getHangerStorageTaskId())) {
            this.updateStorageTaskStatus(carrier);
        }
        //回收站清空衣架信息
        if (Objects.equals(station.getStationTypeCode(), StationType.RECYCLE_BIN.getCode())) {
            // 清除衣架的redis信息
            this.delRedisInfoByCarrierCode(param.getCarrier_code());
            // 清除衣架信息
            carrierService.storageRemoveCarrierSingleFlow(param.getCarrier_code());
            return;
        }
        // 新增衣架流水记录
        this.carrierLog(carrier);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Map<String, Object> carrierOut(InaCarrierParam param) {
        Station station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
        if (Objects.isNull(station)) {
            throw new InaException("站位编码不存在: " + param.getStation_code());
        }
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            throw new InaException("衣架编码不存在-out: " + param.getCarrier_code());
        }
        Station destination = null;
        if (StationType.POSITION.getCode().equals(station.getStationTypeCode())) {
            if (CommonStringUtils.isNotEmpty(carrier.getNextStationId())) {
                destination = stationBiz.queryById(carrier.getNextStationId());
            } else {
                //仓位出站（查找烘干/包装最优站）ruleDryerIds  rulePackgIds
                String hjtaskHeadId = carrier.getHangerStorageTaskId(); //主任务id
                if (CommonStringUtils.isNotEmpty(hjtaskHeadId)) {
                    StorageTask storageTask = storageTaskBiz.queryById(hjtaskHeadId);
                    List<String> stationidList = new ArrayList<>();
                    if (CommonStringUtils.isNotEmpty(storageTask.getRuleDryerIds())) {
                        //烘干工位
                        stationidList = Arrays.stream(storageTask.getRuleDryerIds().split(",")).map(String::valueOf).toList();
                    } else {
                        stationidList = Arrays.stream(storageTask.getRulePackgIds().split(",")).map(String::valueOf).toList();
                    }
                    List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(stationidList).build());
                    destination = this.calculateStation(carrier.getCode(), stationList);
                }
            }
            /**
             * 仓位出站鸟勾存储站位库存更新
             */
            if (CommonStringUtils.isNotEmpty(carrier.getBirdStorageId())) {
                String birdStorageId = carrier.getBirdStorageId();
                BirdStorageDetails birdStorageDetails = birdStorageDetailsBiz.queryByModel(BirdStorageDetailsQueryDto.builder().birdStorageId(birdStorageId).carrierCode(carrier.getCode()).build());
                if (!Objects.isNull(birdStorageDetails)) {
                    birdStorageDetails.setBridStorageDetailsStatus(1L);
                    birdStorageDetailsBiz.updateById(birdStorageDetails);
                    //修改衣架数
                    BirdStorage birdStorage = birdStorageBiz.queryById(birdStorageId);
                    birdStorage.setBridStorageSum(birdStorage.getBridStorageSum() - 1);
                    birdStorageBiz.updateById(birdStorage);
                }
            }
        } else if (StationType.DRY_BIN.getCode().equals(station.getStationTypeCode())) {
            //烘干站直接计算下一包装站
            String hjtaskHeadId = carrier.getHangerStorageTaskId(); //主任务id
            if (CommonStringUtils.isNotEmpty(hjtaskHeadId)) {
                StorageTask storageTask = storageTaskBiz.queryById(hjtaskHeadId);
                List<String> stationidList = Arrays.stream(storageTask.getRulePackgIds().split(",")).map(String::valueOf).toList();
                List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(stationidList).build());
                destination = this.calculateStation(carrier.getCode(), stationList);
            }
        } else {
            //直接返回下一站
            String nextstationid = carrier.getNextStationId();
            destination = stationBiz.queryById(nextstationid);
        }
        //呼叫任务标记完成
        if (!Objects.isNull(carrier.getHangerStorageTaskId())) {
            this.updateStorageTaskStatus(carrier);
        }
        if (Objects.isNull(destination)) { //随机去空余包装站
            HangerStationQueryDto queryStationDto = HangerStationQueryDto.builder().eqstationTypeCode(StationType.PACKAGE.getCode()).build();
            List<Station> packgstationList = stationBiz.queryList(queryStationDto);
            destination = this.calculateStation(carrier.getCode(), packgstationList);
        }
        return this.buildReturnInfo(carrier, destination, station);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public HangerStorageLocation carrierRelocation(InaCarrierParam param) {
        Line line = lineBiz.queryByModel(HangerLineQueryDto.builder().eqLineCode(param.getLine_code()).build());
        if (Objects.isNull(line)) {
            throw new ServiceException("产线code不存在:" + param.getLine_code());
        }
        Station station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
        if (Objects.isNull(station)) {
            throw new InaException("站位编码不存在: " + param.getStation_code());
        }
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            // 新增衣架
            this.addCarrier(param.getCarrier_code(), line.getId(), station.getId());
            //未绑定成功衣架是去异常站还是包装站
        }
        Station destination = null;
        if (StationType.POSITION_SHORE.getCode().equals(station.getStationTypeCode())) {
            //鸟勾衣架经过分配仓位重定位
            String countryid = carrier.getCountryName(); //国家
            WarehsRulesQueryDto queryDto = WarehsRulesQueryDto.builder().rulesCountry("countryName").build();
            List<WarehsRules> warehsrulesList = warehsRulesBiz.queryList(queryDto);
            String rulesgroup = getRulesgroup(countryid, warehsrulesList, carrier);
            List<String> fieldList = Arrays.stream(rulesgroup.split(",")).map(String::valueOf).toList();
            Map<String, String> ruleMap = getRuleMap(carrier, rulesgroup, fieldList);
            String rulevalues = getRulevalues(fieldList, ruleMap);
            List<Station> stationList = new ArrayList<>(); //可分配站
            List<Station> newstationList = new ArrayList<>(); //空站
            HangerStationQueryDto queryStationDto = HangerStationQueryDto.builder().eqstationTypeCode(StationType.POSITION.getCode()).build();
            List<Station> allstationList = stationBiz.queryList(queryStationDto);
            for (Station poststation : allstationList) {
                if (rulevalues.equals(poststation.getRuleValues())
                        && "1".equals(poststation.getStationStatus())) {
                    stationList.add(poststation);
                }
                if (CommonStringUtils.isEmpty(poststation.getRuleValues()) &&
                        "1".equals(poststation.getStationStatus())) {
                    newstationList.add(poststation);
                }
            }
            if (CollUtil.isNotEmpty(stationList)) {
                //进最大数杆
                destination = this.calculateStationMax(carrier.getCode(), stationList);
            } else {
                //寻找空杆
                if (!newstationList.isEmpty()) {
                    destination = newstationList.get(0);
                } else {
                    throw new InaException(carrier.getCode() + "没有可用的杆进异常站");
                }
            }
            return this.relocBuildReturnInfo(carrier, destination, station, rulevalues);
        } else if (StationType.ON_LINE.getCode().equals(station.getStationTypeCode())) {
            //鸟勾衣架出打包站统一下线点
            if (CommonStringUtils.isEmpty(carrier.getNextStationId())) {
                HangerStationQueryDto queryStationDto = HangerStationQueryDto.builder().eqstationTypeCode(StationType.RECYCLE_BIN.getCode()).build();
                List<Station> allstationList = stationBiz.queryList(queryStationDto);
                destination = this.calculateStation(carrier.getCode(), allstationList);
            } else {
                String nextstationid = carrier.getNextStationId();
                destination = stationBiz.queryById(nextstationid);
            }
            //上一打包站
            Station prevStation = stationBiz.queryById(carrier.getCurrentStationId());
            return this.relocBuildReturnInfo2(carrier, destination, prevStation, "");
        } else {
            //普通重定位直接返回下一站
            String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + param.getCarrier_code();
            destination = RedisUtils.getCacheObject(redisKey);
            if (Objects.isNull(destination) && CommonStringUtils.isNotEmpty(carrier.getNextStationId())) {
                destination = stationBiz.queryById(carrier.getNextStationId());
            }
            if (Objects.isNull(destination)) {
                log.error(carrier.getCode() + "在" + station.getStationCode() + "无下一站信息");
                throw new InaException(carrier.getCode() + "在" + station.getStationCode() + "无下一站信息");
            }
            return HangerStorageLocation.builder().carrier_code(param.getCarrier_code()).site(inaProperties.getSite())
                    .line_code(destination.getLineCode()).station_code(destination.getStationCode())
                    .infeed_code(destination.getInOrbitCode()).build();
        }
    }

    private static String getRulesgroup(String countryid, List<WarehsRules> warehsrulesList, Carrier carrier) {
        String rulesgroup = null;
        if ("中国".equals(countryid)) {
            for (WarehsRules warehsrules : warehsrulesList) {
                if (countryid.equals(warehsrules.getRulesName())) {
                    rulesgroup = warehsrules.getRulesGroup();
                }
            }
        } else {
            for (WarehsRules warehsrules : warehsrulesList) {
                if (!"中国".equals(warehsrules.getRulesName())) {
                    rulesgroup = warehsrules.getRulesGroup();
                }
            }
        }
        if (Objects.isNull(rulesgroup)) {
            throw new InaException(carrier.getCode() + "无匹配规则");
        }
        return rulesgroup;
    }

    private static Map<String, String> getRuleMap(Carrier carrier, String rulesgroup, List<String> fieldList) {
        Field[] fields = carrier.getClass().getDeclaredFields();
        Map<String, String> ruleMap = new HashMap<>();
        log.info("{}匹配规则：{}解析规则：{}", carrier.getCode(), rulesgroup, Arrays.toString(fields));
        try {
            for (Field field : fields) {
                field.setAccessible(true);
                String name = field.getName();
                if (fieldList.contains(name)) {
                    String fieldValue = (String) field.get(carrier);
                    ruleMap.put(name, fieldValue);
                }
            }
        } catch (Exception e) {
            throw new InaException(carrier.getCode() + "未知异常" + e);
        }
        return ruleMap;
    }

    private static String getRulevalues(List<String> fieldList, Map<String, String> ruleMap) {
        String rulevalues = "";
        for (int i = 0; i < fieldList.size(); i++) {
            String rulevalue = ruleMap.get(fieldList.get(i));
            if (i == fieldList.size() - 1) {
                rulevalues += rulevalue;
            } else {
                rulevalues += rulevalue + ",";
            }
        }
        return rulevalues;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public HangerStorageLocation compOperation(CompOperationParam param) {
        Line line = lineBiz.queryByModel(HangerLineQueryDto.builder().eqLineCode(param.getLine_code()).build());
        if (Objects.isNull(line)) {
            throw new ServiceException("产线code不存在:" + param.getLine_code());
        }
        Station station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
        if (Objects.isNull(station)) {
            throw new InaException("站位编码不存在: " + param.getStation_code());
        }
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            throw new InaException("衣架编码不存在-compOperation: " + param.getCarrier_code());
        }
        String operationCode = param.getOperation_code(); //补偿工序

        Station destination = null;
        String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + param.getCarrier_code();
        if (Objects.isNull(carrier.getNextStationId())) {
            destination = RedisUtils.getCacheObject(destinationRedisKey);
        } else {
            destination = stationBiz.queryById(carrier.getNextStationId());
            RedisUtils.setCacheObject(destinationRedisKey, destination, Duration.ofDays(20));
        }
        if (Objects.isNull(destination)) {
            log.error(carrier.getCode() + "在" + station.getStationCode() + "无下一站信息");
            throw new InaException(carrier.getCode() + "在" + station.getStationCode() + "无下一站信息");
        }
        return HangerStorageLocation.builder().carrier_code(param.getCarrier_code()).site(inaProperties.getSite())
                .line_code(destination.getLineCode()).station_code(destination.getStationCode())
                .infeed_code(destination.getInOrbitCode()).build();
    }

    @Override
    public void deviceAttribute(DeviceAttributeParam param) {
        log.info("设备属性更新传入值:" + param.getDdi_code() + ":" + param.getAttribute());
        String ddicode = param.getDdi_code();
        if (CommonStringUtils.isEmpty(ddicode)) {
            throw new ServiceException("设备属性更新传入编号为空!");
        }
        //属性值"True"  ||  "False"
        String attribute = param.getAttribute();
        if (CommonStringUtils.isEmpty(attribute)) {
            throw new ServiceException("设备属性更新传入属性值为空!");
        }
        if (!"True".equals(attribute) && !"False".equals(attribute)) {
            throw new ServiceException("设备属性更新传入属性值不规范!");
        }
        StationOrbit orbit = stationOrbitBiz.queryByModel(StationOrbitQueryDto.builder().eqInOrbitCode(ddicode).build());
        if (!Objects.isNull(orbit)) {
            String fullStatus = "0";
            if ("True".equals(attribute)) {
                fullStatus = "1";
            }
            stationOrbitBiz.stationOrbitUpHandfullstatus(ddicode, fullStatus);
        }
    }

    @Override
    public List<HangerQuery> carrierQuery(InaCarrierParam param) {
        //最终返回数据
        List<HangerQuery> list = new ArrayList<>();

        Line line = lineBiz.queryByModel(HangerLineQueryDto.builder().eqLineCode(param.getLine_code()).build());
        if (Objects.isNull(line)) {
            throw new ServiceException("产线code不存在");
        }
        //查询当前线所有衣架
        HangerCarrierQueryDto queryCarrierDto = HangerCarrierQueryDto.builder().eqCurrentLineId(line.getId()).build();
        List<Carrier> carrierList = carrierBiz.queryList(queryCarrierDto);

        Map<String, Station> currentStationMap = new HashMap<>();
        Map<String, Station> nextStationMap = new HashMap<>();
        for (Carrier carrier : carrierList) {
            //当前站
            String lineCode = "";
            String stationCode = "";
            String orbitCode = "";
            if (CommonStringUtils.isNotEmpty(carrier.getCurrentStationId())) {
                String stationid = carrier.getCurrentStationId();
                Station current = currentStationMap.get(stationid);
                if (Objects.isNull(current)) {
                    current = stationBiz.queryById(carrier.getCurrentStationId());
                    currentStationMap.put(stationid, current);
                }
                if (!Objects.isNull(current)) {
                    lineCode = current.getLineCode();
                    stationCode = current.getStationCode();
                    orbitCode = current.getInOrbitCode();
                }
            }
            Position currentPosition = Position.builder().site(inaProperties.getSite()).line_code(lineCode).station_code(stationCode)
                    .infeed_code(orbitCode).type(1).permission_in(true)
                    .build();
            //目的站
            String nextlineCode = "";
            String nextstationCode = "";
            String nextorbitCode = "";
            String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
            Station destination = RedisUtils.getCacheObject(redisKey);
            if (Objects.isNull(destination)) {
                if (CommonStringUtils.isNotEmpty(carrier.getNextStationId())) {
                    destination = nextStationMap.get(carrier.getNextStationId());
                    if (Objects.isNull(destination)) {
                        destination = stationBiz.queryById(carrier.getNextStationId());
                        nextStationMap.put(carrier.getNextStationId(), destination);
                    }
                }
            }
            if (!Objects.isNull(destination)) {
                nextlineCode = destination.getLineCode();
                nextstationCode = destination.getStationCode();
                nextorbitCode = destination.getInOrbitCode();
            }
            Position destinationPosition = Position.builder().site(inaProperties.getSite()).line_code(nextlineCode).station_code(nextstationCode)
                    .infeed_code(nextorbitCode).type(0).permission_in(true)
                    .build();
            HangerQuery hangerquery = HangerQuery.builder().carrier_code(carrier.getCode()).current_position(currentPosition).destination_position(destinationPosition).build();
            list.add(hangerquery);
        }
        return list;
    }

    @Override
    public HangerQuery carrierQuerySingle(String carrierCode) {
        //新增衣架
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(carrierCode).build());
        if (Objects.isNull(carrier)) {
            throw new InaException("衣架编码不存在-carrierQuerySingle:" + carrierCode);
        }
        if (CommonStringUtils.isEmpty(carrier.getCurrentStationId())) {
            throw new InaException("衣架当前站位信息为空: " + carrierCode);
        }
        //当前站
        String currentLineCode = "";
        String currentStationCode = "";
        String currentInOrbitCode = "";
        Station current = stationBiz.queryById(carrier.getCurrentStationId());
        if (!Objects.isNull(current)) {
            currentLineCode = current.getLineCode();
            currentStationCode = current.getStationCode();
            currentInOrbitCode = current.getInOrbitCode();
        }
        Position currentPosition = Position.builder().site(inaProperties.getSite()).line_code(currentLineCode).station_code(currentStationCode)
                .infeed_code(currentInOrbitCode).type(1).permission_in(true)
                .build();
        //目的站
        String nextlineCode = "";
        String nextstationCode = "";
        String nextorbitCode = "";
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
        Station destination = RedisUtils.getCacheObject(redisKey);
        if (Objects.isNull(destination)) {
            if (CommonStringUtils.isNotEmpty(carrier.getNextStationId())) {
                destination = stationBiz.queryById(carrier.getNextStationId());
            }
        }
        if (!Objects.isNull(destination)) {
            nextlineCode = destination.getLineCode();
            nextstationCode = destination.getStationCode();
            nextorbitCode = destination.getInOrbitCode();
        }
        Position destinationPosition = Position.builder().site(inaProperties.getSite()).line_code(nextlineCode).station_code(nextstationCode)
                .infeed_code(nextorbitCode).type(0).permission_in(true)
                .build();
        return HangerQuery.builder().carrier_code(carrierCode).current_position(currentPosition).destination_position(destinationPosition).build();
    }

    /**
     * 计算最优的站位(判断该站位是否可用, 该站位是否满站, 站位是否有员工登录)
     *
     * @param stationList
     * @param carrierCode 衣架编号
     * @return
     */
    private Station calculateStation(String carrierCode, List<Station> stationList) {
        log.info(carrierCode + "找到最优的站位");
        if (CollUtil.isEmpty(stationList)) {
            throw new InaException(carrierCode + "没有可用的站位");
        }
        log.info(carrierCode + "站位满站信息: {}", stationList);

        //排除已经停用的站位, 排除非登录的站位, 排除满站的站位
        List<Station> filterList = stationList.stream().filter(i -> CommonStringUtils.equals(i.getStationStatus(), "1")
                && !CommonStringUtils.equals(i.getStationHardFullStatus(), "1")).toList();
        if (CollUtil.isEmpty(filterList)) {
            String a = stationList.stream().map(Station::getStationCode).collect(Collectors.joining(","));
            throw new InaException(carrierCode + ":所有的站位都已经停用或者软满,满载.站位号:" + a);
        }
        return Collections.min(filterList, Comparator.comparingInt(Station::getCurrentVolume));
    }

    /**
     * 计算最优的站位(判断该站位是否可用, 该站位是否满站, 站位是否有员工登录)
     *
     * @param stationList
     * @param carrierCode 衣架编号
     * @return
     */
    private Station calculateStationMax(String carrierCode, List<Station> stationList) {
        log.info(carrierCode + "找到最优的站位");
        if (CollUtil.isEmpty(stationList)) {
            throw new InaException(carrierCode + "没有可用的站位");
        }
        log.info(carrierCode + "站位满站信息: {}", stationList);

        //排除已经停用的站位, 排除非登录的站位, 排除满站的站位
        List<Station> filterList = stationList.stream().filter(i -> CommonStringUtils.equals(i.getStationStatus(), "1")
                && !CommonStringUtils.equals(i.getStationHardFullStatus(), "1")).toList();
        if (CollUtil.isEmpty(filterList)) {
            String a = stationList.stream().map(Station::getStationCode).collect(Collectors.joining(","));
            throw new InaException(carrierCode + ":所有的站位都已经停用或者软满,满载.站位号:" + a);
        }
        return Collections.max(filterList, Comparator.comparingInt(Station::getCurrentVolume));
    }

    /**
     * 处理站位信息
     *
     * @param carrier
     * @param destination
     * @param current
     * @return
     */
    private Map<String, Object> buildReturnInfo(Carrier carrier, Station destination, Station current) {
        if (Objects.isNull(destination)) {
            throw new InaException(carrier.getCode() + "在" + current.getStationCode() + "站位计算下一站无可用站位");
        }
        String linecode = destination.getLineCode();
        String inorbitcode = destination.getInOrbitCode();
        // 更新衣架相关的信息 (出站把进轨编号清空,放入衣架的下一站)
        carrierService.removeCarrierOrbit(carrier, destination.getId(), inorbitcode);
        // 修改当前轨道号的衣架数量
        //this.updateStationOrbitVolumeAtOut(carrier, current, orbit, updateTime);
        // 修改当前站位的衣架数量
        this.updateStationVolumeAtOut(current, destination);

        Map<String, Object> map = new HashMap<>();
        map.put("carrier_code", carrier.getCode());
        map.put("site", inaProperties.getSite());
        map.put("line_code", linecode);
        map.put("station_code", destination.getStationCode());
        map.put("infeed_code", inorbitcode);
        //衣架目的站放入redis
        String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
        RedisUtils.setCacheObject(destinationRedisKey, destination, Duration.ofDays(20));
        return map;
    }

    /**
     * 处理站位信息
     *
     * @param carrier
     * @param destination
     * @param current
     * @return
     */
    private HangerStorageLocation relocBuildReturnInfo(Carrier carrier, Station destination, Station current, String ruleValues) {
        if (Objects.isNull(destination)) {
            throw new InaException(carrier.getCode() + "在" + current.getStationCode() + "站位计算下一站无可用站位");
        }
        String linecode = destination.getLineCode();
        String inorbitcode = destination.getInOrbitCode();
        // 更新衣架相关的信息 (出站把进轨编号清空,放入衣架的下一站)
        carrierService.removeCarrierOrbit(carrier, destination.getId(), inorbitcode);
        // 修改当前站位的衣架数量
        this.updateStationVolumeAtOut(destination, ruleValues);

        //衣架目的站放入redis
        String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
        RedisUtils.setCacheObject(destinationRedisKey, destination, Duration.ofDays(20));
        return HangerStorageLocation.builder().carrier_code(carrier.getCode()).site(inaProperties.getSite())
                .line_code(linecode).station_code(destination.getStationCode()).infeed_code(inorbitcode).build();
    }

    /**
     * 处理站位信息
     *
     * @param carrier
     * @param destination
     * @param current
     * @return
     */
    private HangerStorageLocation relocBuildReturnInfo2(Carrier carrier, Station destination, Station current, String ruleValues) {
        if (Objects.isNull(destination)) {
            throw new InaException(carrier.getCode() + "在" + current.getStationCode() + "站位计算下一站无可用站位");
        }
        String linecode = destination.getLineCode();
        String inorbitcode = destination.getInOrbitCode();
        // 更新衣架相关的信息 (出站把进轨编号清空,放入衣架的下一站)
        carrierService.removeCarrierOrbit(carrier, destination.getId(), inorbitcode);
        // 修改当前站位的衣架数量
        this.updateStationVolumeAtOut(current, destination);

        //衣架目的站放入redis
        String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
        RedisUtils.setCacheObject(destinationRedisKey, destination, Duration.ofDays(20));
        return HangerStorageLocation.builder().carrier_code(carrier.getCode()).site(inaProperties.getSite())
                .line_code(linecode).station_code(destination.getStationCode()).infeed_code(inorbitcode).build();
    }

    private void updateStorageTaskStatus(Carrier carrier) {
        StorageTaskDetile storageTaskDetile = storageTaskDetileBiz.queryByModel(StorageTaskDetileQueryDto.builder()
                .storageTaskId(carrier.getHangerStorageTaskId())
                .carrierCode(carrier.getCode())
                .build());
        if (!Objects.isNull(storageTaskDetile) && !storageTaskDetile.getFinshStatus()) {
            StorageTaskDetileModifyDto modifyStorageTaskDetileDto = new StorageTaskDetileModifyDto();
            modifyStorageTaskDetileDto.setId(storageTaskDetile.getId());
            modifyStorageTaskDetileDto.setFinshStatus(true);
            modifyStorageTaskDetileDto.setUpdateTime(LocalDateTime.now());
            storageTaskDetileBiz.update(modifyStorageTaskDetileDto);
        }
    }

    private Carrier updateCarrierInfo(String lineId, String stationId, Carrier carrier, StationOrbit orbit, Long onlysort, String birdStorageId) {
        // 更新衣架状态
        HangerCarrierModifyDto dto = new HangerCarrierModifyDto();
        dto.setCurrentLineId(lineId);
        dto.setStatus(CarrierStatus.CITY.getCode());
        dto.setCurrentStationId(stationId);
        dto.setPrevStationId(carrier.getCurrentStationId());
        dto.setUpdateTime(LocalDateTime.now());
        dto.setId(carrier.getId());
        if (!Objects.isNull(orbit)) {
            dto.setStationOrbitId(orbit.getId());
            dto.setInOrbitCode(orbit.getInOrbitCode());
        }
        //清空下一站
        dto.setNextStationId("");
        dto.setNextOrbitCode("");
        dto.setTrainSort(onlysort);
        dto.setBirdStorageId(birdStorageId);
        carrierBiz.update(dto);
        return carrierBiz.queryById(carrier.getId());
    }

    private Carrier updateCarrierInfo(String lineId, String stationId, Carrier carrier, StationOrbit orbit) {
        // 更新衣架状态
        HangerCarrierModifyDto dto = new HangerCarrierModifyDto();
        dto.setCurrentLineId(lineId);
        dto.setStatus(CarrierStatus.CITY.getCode());
        dto.setCurrentStationId(stationId);
        dto.setPrevStationId(carrier.getCurrentStationId());
        dto.setUpdateTime(LocalDateTime.now());
        dto.setId(carrier.getId());
        if (!Objects.isNull(orbit)) {
            dto.setStationOrbitId(orbit.getId());
            dto.setInOrbitCode(orbit.getInOrbitCode());
        }
        //清空下一站
        dto.setNextStationId("");
        dto.setNextOrbitCode("");
        carrierBiz.update(dto);
        return carrierBiz.queryById(carrier.getId());
    }

    private Carrier addCarrier(String carrierCode, String lineId, String stationId) {
        HangerCarrierAddDto addDto = new HangerCarrierAddDto();
        addDto.setTenantId(TenantEnum.CHANGTING.getCode());
        addDto.setCode(carrierCode);
        addDto.setCurrentLineId(lineId);
        addDto.setStatus(CarrierStatus.CITY.getCode());
        addDto.setCurrentStationId(stationId);
        addDto.setPrevStationId(null);
        addDto.setNextStationId(null);
        addDto.setIsAutoFillSpecial(true);
        String id = carrierBiz.add(addDto);
        if (CommonStringUtils.isEmpty(id)) {
            throw new InaException("新增衣架失败:" + carrierCode);
        }
        return carrierBiz.queryById(id);
    }

    private BirdStorage addBirdStorage(Station station, Carrier carrier) {

        BirdStorageAddDto addDto = new BirdStorageAddDto();
        addDto.setTenantId(TenantEnum.CHANGTING.getCode());
        addDto.setStationCode(station.getStationCode());
        addDto.setStationId(station.getId());
        addDto.setStationName(station.getStationName());
        addDto.setLineCode(carrier.getSingleFlowLineName());
        addDto.setLineName(carrier.getSingleFlowLineName());
        addDto.setBridStorageSum(1);
        addDto.setStyle(carrier.getStyle());
        addDto.setArticleNo(carrier.getArticleNo());
        addDto.setMeasures(carrier.getSingleFlowMeasures());
        addDto.setCountryName(carrier.getCountryName());
        addDto.setIsAutoFillSpecial(true);
        String id = birdStorageBiz.add(addDto);
        if (CommonStringUtils.isEmpty(id)) {
            throw new InaException("新增鸟勾存储站位库存失败:" + carrier.getCode());
        }
        return birdStorageBiz.queryById(id);
    }

    private void addBirdStorageDetails(Station station, Carrier carrier, String birdStorageId, Long onlysort) {
        BirdStorageDetailsAddDto addDto = new BirdStorageDetailsAddDto();
        addDto.setTenantId(TenantEnum.CHANGTING.getCode());
        addDto.setBirdStorageId(birdStorageId);
        addDto.setCarrierId(carrier.getId());
        addDto.setCarrierCode(carrier.getCode());
        addDto.setStationId(station.getId());
        addDto.setStationCode(station.getStationCode());
        addDto.setStationName(station.getStationName());
        addDto.setLineId(carrier.getCurrentLineId());
        addDto.setStyle(carrier.getStyle());
        addDto.setArticleNo(carrier.getArticleNo());
        addDto.setMeasures(carrier.getSingleFlowMeasures());
        addDto.setCountryName(carrier.getCountryName());
        addDto.setTrainSort(onlysort);
        addDto.setBridStorageDetailsStatus(0L);
        addDto.setBridStorageDetailsCreatTask(0);
        addDto.setSingleFlowId(carrier.getSingleFlowId());
        addDto.setSingleFlowCode(carrier.getSingleFlowCode());
        addDto.setIsAutoFillSpecial(true);
        String id = birdStorageDetailsBiz.add(addDto);
        if (CommonStringUtils.isEmpty(id)) {
            throw new InaException("新增鸟勾存储站位库存失败:" + carrier.getCode());
        }
        //return birdStorageDetailsBiz.queryById(id);
    }

    /**
     * in点更新站位的当前衣架数量
     *
     * @param station
     */
    @Lock4j
    private void updateStationVolumeAtIn(Station station) {
        int ontrckvolm = stationBiz.queryOntrckVolmNottime(station.getId());
        int ontransitvolm = stationBiz.queryOntransitVolmNottime(station.getId());
        HangerStationModifyDto dto = new HangerStationModifyDto();
        dto.setId(station.getId());
        dto.setOnTrackVolume(ontrckvolm);
        dto.setOnTransitVolume(ontransitvolm);
        dto.setCurrentVolume(ontrckvolm + ontransitvolm);
        if (dto.getCurrentVolume() >= station.getMaxVolume()) {
            dto.setStationStatus("2");
            dto.setStationStatusName("满站");
        } else {
            dto.setStationStatus("1");
            dto.setStationStatusName("正常");
        }
        dto.setUpdateTime(LocalDateTime.now());
        stationBiz.update(dto);
    }

    /**
     * in点更新站位的当前衣架数量
     *
     * @param station
     */
    @Lock4j
    private void updateStationVolumeAtOut(Station station, String ruleValues) {
        int ontrckvolm = stationBiz.queryOntrckVolmNottime(station.getId());
        int ontransitvolm = stationBiz.queryOntransitVolmNottime(station.getId());
        HangerStationModifyDto dto = new HangerStationModifyDto();
        dto.setId(station.getId());
        dto.setOnTrackVolume(ontrckvolm);
        dto.setOnTransitVolume(ontransitvolm);
        dto.setCurrentVolume(ontrckvolm + ontransitvolm);
        if (dto.getCurrentVolume() >= station.getMaxVolume()) {
            dto.setStationStatus("2");
            dto.setStationStatusName("满站");
        } else {
            dto.setStationStatus("1");
            dto.setStationStatusName("正常");
        }
        if (CommonStringUtils.isNotEmpty(ruleValues)) {
            dto.setRuleValues(ruleValues);
        }
        dto.setUpdateTime(LocalDateTime.now());
        stationBiz.update(dto);
    }

    @Lock4j
    private void updateStationVolumeAtOut(Station station, Station destination) {
        int ontrckvolm = stationBiz.queryOntrckVolmNottime(station.getId());
        int ontransitvolm = stationBiz.queryOntransitVolmNottime(station.getId());
        HangerStationModifyDto dto = new HangerStationModifyDto();
        dto.setId(station.getId());
        dto.setOnTrackVolume(ontrckvolm);
        dto.setOnTransitVolume(ontransitvolm);
        dto.setCurrentVolume(ontrckvolm + ontransitvolm);
        if (dto.getCurrentVolume() >= station.getMaxVolume()) {
            dto.setStationStatus("2");
            dto.setStationStatusName("满站");
        } else {
            dto.setStationStatus("1");
            dto.setStationStatusName("正常");
        }
        if (ontrckvolm + ontransitvolm == 0 &&
                StationType.POSITION.getCode().equals(station.getStationTypeCode())) {
            dto.setRuleValues("");
        }
        dto.setUpdateTime(LocalDateTime.now());
        stationBiz.update(dto);

        //同时刷新下一站总计衣架
        int nextontrckvolm = stationBiz.queryOntrckVolmNottime(destination.getId());
        int nextontransitvolm = stationBiz.queryOntransitVolmNottime(destination.getId());
        HangerStationModifyDto nextdto = new HangerStationModifyDto();
        nextdto.setId(destination.getId());
        nextdto.setOnTrackVolume(nextontrckvolm);
        nextdto.setOnTransitVolume(nextontransitvolm);
        nextdto.setCurrentVolume(nextontrckvolm + nextontransitvolm);
        if (nextdto.getCurrentVolume() >= destination.getMaxVolume()) {
            nextdto.setStationStatus("2");
            nextdto.setStationStatusName("满站");
        } else {
            nextdto.setStationStatus("1");
            nextdto.setStationStatusName("正常");
        }
        nextdto.setUpdateTime(LocalDateTime.now());
        stationBiz.update(nextdto);
    }

    private void carrierLog(Carrier r) {
        CarrierLogAddDto addDto = new CarrierLogAddDto();
        BeanUtils.copyProperties(r, addDto);
        addDto.setCarrierId(r.getId());
        addDto.setCarrierCode(r.getCode());
        addDto.setSingleFlowId(r.getSingleFlowId());
        String logId = carrierLogBiz.add(addDto);
        if (CommonStringUtils.isNotEmpty(logId)) {
            String carrierLogIdRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_LOG_ID + r.getCode();
            RedisUtils.setCacheObject(carrierLogIdRedis, logId, Duration.ofDays(20));
        }
    }

    private void delRedisInfoByCarrierCode(String carrierCode) {
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_LOG_ID + carrierCode);
        // 清除上一个流程的衣架目的站
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + carrierCode);
    }

}
