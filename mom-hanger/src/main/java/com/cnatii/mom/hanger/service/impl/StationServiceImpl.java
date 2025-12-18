package com.cnatii.mom.hanger.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.constant.UserConstants;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.InaException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.SystemUtils;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.enums.hanger.StationType;
import com.cnatii.mom.common.enums.wms.Coefficient;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.dto.add.HangerStationAddDto;
import com.cnatii.mom.common.hanger.dto.add.StationOrbitAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerStationModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.StationOrbitModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.HangerStationViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.mapper.StationMapper;
import com.cnatii.mom.hanger.mapper.StationOrbitMapper;
import com.cnatii.mom.hanger.service.StationService;
import com.cnatii.mom.hanger.vo.output.BirdStorageExportGetVo;
import com.cnatii.mom.hanger.vo.output.StationExportGetVo;
import com.cnatii.mom.hanger.vo.output.StationGetVo;
import com.cnatii.mom.hanger.vo.poi.EasyPoiDispatchProcessVo;
import com.cnatii.mom.hanger.vo.poi.EasyPoiStationVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.cnatii.mom.common.mybatis.core.mapper.BaseMapperPlus.log;

/**
 * <p>
 * 吊挂站位管理 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Service
public class StationServiceImpl implements StationService {

    private final StationBiz biz;

    private final LineBiz lineBiz;

    private final CarrierBiz carrierBiz;

    @Resource
    private WorktionBiz worktionBiz;

    @Resource
    private MesApi mesApi;

    @Resource
    private StationOrbitBiz stationOrbitBiz;

    @Autowired
    public StationServiceImpl(StationBiz biz, LineBiz lineBiz, CarrierBiz carrierBiz) {
        this.biz = biz;
        this.lineBiz = lineBiz;
        this.carrierBiz = carrierBiz;
    }

    /**
     * 新增吊挂站位
     *
     * @param addDto 新增dto
     * @return 处理结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean add(HangerStationAddDto addDto) {
        // 处理新增初始化数据
        handleAddDto(addDto);

        // 保存站位信息
        String id = biz.add(addDto);

        if (CommonStringUtils.isEmpty(id)) {
            throw new ServiceException("新增站位信息失败");
        }

        Station station = biz.queryById(id);
        List<StationOrbit> orbitList = StationOrbitMapper.INSTANCE.addDtoList2Entity(addDto.getStationOrbitList());
        // 新增轨道编号信息
        List<StationOrbit> list = this.buildStationOrbit(orbitList, station);

        List<StationOrbitAddDto> addDtoList = StationOrbitMapper.INSTANCE.entityList2AddDtoList(list);
        if (!stationOrbitBiz.batchAdd(addDtoList)) {
            throw new ServiceException("新增站位轨道信息失败");
        }
        //当前登录用户
        LoginUser loginUser = LoginHelper.getLoginUser();

        // 根据轨道数据信息更新站位信息
        HangerStationModifyDto stationModifyDto = HangerStationModifyDto.builder()
                .id(id)
                .maxVolume(station.getMaxVolume())
                .onTrackVolume(station.getOnTrackVolume())
                .onTransitVolume(station.getOnTransitVolume())
                .currentVolume(station.getCurrentVolume())
                .stationStatus(station.getStationStatus())
                .stationStatusName(station.getStationStatusName())
                .pcUpdater(loginUser.getUserId())
                .pcUpdateName(loginUser.getNickname())
                .pcUpdateTime(LocalDateTime.now())
                .build();

        return biz.update(stationModifyDto);
    }

    /**
     * 初始化逻辑满战信息
     *
     * @param stationOrbitList
     * @param station
     * @return
     */
    private List<StationOrbit> buildStationOrbit(List<StationOrbit> stationOrbitList, Station station) {
        // 逻辑满战数
        AtomicInteger maxVolume = new AtomicInteger(0);

        // 在轨衣架数
        AtomicInteger onTrackVolume = new AtomicInteger(0);

        // 在途衣架数
        AtomicInteger onTransitVolume = new AtomicInteger(0);

        // 当前衣架数
        AtomicInteger currentVolume = new AtomicInteger(0);

        // 双轨满战逻辑状态控制(如果是多轨道一个满战就算满战)
        stationOrbitList.forEach(i -> {
            i.setOrbitStatus(station.getStationStatus());
            i.setOrbitStatusName(station.getStationStatusName());
            i.setStationId(station.getId());
            i.setStationCode(station.getStationCode());
            i.setOnTransitVolume(i.getOnTransitVolume() == null || i.getOnTransitVolume() < 0 ? 0 : i.getOnTransitVolume());

            // 轨道当前衣架数(先不计算在途数量)
            // int currentOrbitVolume = i.getOnTransitVolume() + i.getOnTrackVolume();
            int currentOrbitVolume = i.getCurrentVolume() < 0 ? 0 : i.getCurrentVolume();
            i.setCurrentVolume(currentOrbitVolume);

            // 如果当前衣架数>=最大衣架数,轨道状态为2(满战),反之为正常状态1
            if (Objects.equals(i.getOrbitStatus(), "0")) {
                i.setOrbitStatus("0");
                i.setOrbitStatus("停用");
            }else if (currentOrbitVolume >= i.getMaxVolume() || Objects.equals(i.getOrbitStatus(), "2")) {
                i.setOrbitStatus("2");
                i.setOrbitStatusName("满站");
            } else {
                i.setOrbitStatus("1");
                i.setOrbitStatusName("正常");
            }

            maxVolume.addAndGet(i.getMaxVolume());
            onTrackVolume.addAndGet(i.getOnTrackVolume());
            onTransitVolume.addAndGet(i.getOnTransitVolume());
            currentVolume.addAndGet(currentOrbitVolume);
        });

        // 初始化站位变更信息
        station.setMaxVolume(maxVolume.get());
        station.setOnTrackVolume(onTrackVolume.get());
        station.setOnTransitVolume(onTransitVolume.get());
        station.setCurrentVolume(currentVolume.get());

        // 判断当前站位状态(如果当前衣架数>=最大衣架数,轨道满战状态为2,反之为正常状态1)
        if (Objects.equals(station.getStationStatus(), "0")) {
            station.setStationStatus("0");
            station.setStationStatusName("停用");
        } else if (station.getCurrentVolume() >= station.getMaxVolume() || Objects.equals(station.getStationStatus(), "2")) {
            station.setStationStatus("2");
            station.setStationStatusName("满站");
        } else {
            station.setStationStatus("1");
            station.setStationStatusName("正常");
        }

        // 返回初始化数据信息
        return stationOrbitList;
    }


    /**
     * 修改吊挂站位
     *
     * @param modifyDto 修改dto
     * @return 处理结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean update(HangerStationModifyDto modifyDto) {
        // 处理吊挂站位修改
        handleModifyDto(modifyDto);

        if (!biz.update(modifyDto)) {
            throw new ServiceException("更新站位信息失败");
        }

        Station station = biz.queryById(modifyDto.getId());

        List<StationOrbit> orbitList = StationOrbitMapper.INSTANCE.modifyDtoList2EntityList(modifyDto.getStationOrbitList());
        // 新增轨道编号信息
        List<StationOrbit> list = this.buildStationOrbit(orbitList, station);

        List<StationOrbitModifyDto> modifyDtoList = StationOrbitMapper.INSTANCE.entityList2ModifyList(list);
        modifyDtoList.forEach(i -> {
            if (!stationOrbitBiz.update(i)) {
                throw new ServiceException("更新站位轨道信息失败");
            }
        });

        //当前登录用户
        LoginUser loginUser = LoginHelper.getLoginUser();

        // 根据轨道数据信息更新站位信息
        HangerStationModifyDto stationModifyDto = HangerStationModifyDto.builder()
                .id(station.getId())
                .maxVolume(station.getMaxVolume())
                .onTrackVolume(station.getOnTrackVolume())
                .onTransitVolume(station.getOnTransitVolume())
                .currentVolume(station.getCurrentVolume())
                .stationStatus(station.getStationStatus())
                .stationStatusName(station.getStationStatusName())
                .pcUpdater(loginUser.getUserId())
                .pcUpdateName(loginUser.getNickname())
                .pcUpdateTime(LocalDateTime.now())
                .build();

        // 更新站位信息
        return biz.update(stationModifyDto);
    }


    /**
     * 按照条件查询站位列表
     *
     * @param queryDto 查询dto
     * @return 返回列表
     */
    @Override
    public PageInfo<HangerStationViewDto> queryStationPage(HangerStationQueryDto queryDto) {

        queryInit(queryDto);

        PageInfo<HangerStationViewDto> pageInfo = biz.queryStationPage(queryDto);
        if (pageInfo == null) {
            return pageInfo;
        }

        initResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     *  初始化结果
     *
     * @param list 列表
     */
    private void initResult(List<HangerStationViewDto> list) {
        Map<String, Line> lineMap = new HashMap<>();
        List<String> lineIdList = list.stream().map(HangerStationViewDto::getLineId).distinct().toList();
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
        if (CollUtil.isNotEmpty(lineList)) {
            lineMap = lineList.stream().collect(Collectors.toMap(Line::getId, Function.identity()));
        }
        //处理产线名称
        for (HangerStationViewDto dto : list) {
            Line line = lineMap.get(dto.getLineId());
            if (line != null) {
                dto.setLineName(line.getLineName());
                dto.setLineCode(line.getLineCode());
                dto.setDeptName(line.getDeptName());
            }
            List<StationOrbit> orbitList = stationOrbitBiz.queryList(StationOrbitQueryDto.builder().stationId(dto.getId()).build());
            dto.setStationOrbitList(StationOrbitMapper.INSTANCE.entityList2ViewDtoList(orbitList));
        }
    }


    /**
     * 导出吊挂站位管理列表
     *
     * @param queryStationDto 查询参数
     * @param response 响应
     */
    @Override
    public void exportStation(HangerStationQueryDto queryStationDto, HttpServletResponse response) {
        queryInit(queryStationDto);
        List<Station> stations = biz.queryList(queryStationDto);
        if (CollUtil.isEmpty(stations)) {
            throw new ServiceException("没有查询到对应的站位数据");
        }
        List<HangerStationViewDto> list = StationMapper.INSTANCE.entityList2ViewDtoList(stations);
        // 初始化结果列表
        initResult(list);

        // 导出转换
        List<EasyPoiStationVo> easyPoiStationVos = StationMapper.INSTANCE.viewDtoLisEasyPoi2Vo(list);

        ExcelUtil.exportExcel(easyPoiStationVos, "站位配置", EasyPoiStationVo.class, response);
    }

    /**
     * 吊挂工位机登录成功回写当前用户信息
     *
     * @param stationId       站位ID
     * @param currentUserId   用户ID
     * @param currentUserName 用户名称
     * @return
     */
    @Override
    public Boolean backStationCurrentUser(String stationId, String currentUserId, String currentUserName, String currentWorkNo, String currentPresentNum) {
        if (StrUtil.isBlank(stationId) || StrUtil.isBlank(currentUserId) || StrUtil.isBlank(currentUserName)) {
            return Boolean.FALSE;
        }

        // 1.根据吊挂站位ID查询对应站位信息
        Station station = biz.queryById(stationId);

        // 站位信息不存在直接返回false
        if (!Optional.ofNullable(station).isPresent()) {
            return Boolean.FALSE;
        }

        // 2.更新当前站位对应的用户信息
        station.setCurrentUserId(currentUserId);
        station.setCurrentUserName(currentUserName);
        station.setCurrentWorkNo(currentWorkNo);
        station.setCurrentPresentNum(currentPresentNum);

        // 更新站位对应的当前用户信息
        Boolean flag = biz.updateById(station);

        if (flag) {
            return Boolean.TRUE;
        }

        return Boolean.FALSE;
    }

    @Override
    public Boolean removeStationCurrentUser(String stationId) {
        LambdaUpdateWrapper<Station> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(Station::getId, stationId)
                .set(Station::getCurrentUserId, "")
                .set(Station::getCurrentUserName, "")
                .set(Station::getCurrentWorkNo, "")
                .set(Station::getCurrentPresentNum, "");
        return biz.update(lambdaUpdateWrapper);
    }

    /**
     * 查询吊挂站位管理列表（不分页）
     *
     * @param queryStationDto 查询吊挂站位管理vo
     * @return 吊挂站位管理列表
     */
    @Override
    public List<HangerStationViewDto> queryList(HangerStationQueryDto queryStationDto) {
        // 初始化查询字段
        queryInit(queryStationDto);

        // 查询站位列表信息
        List<Station> stationList = biz.queryList(queryStationDto);

        if (CollUtil.isEmpty(stationList)) {
            return null;
        }

        // 实体数据结构转换
        List<HangerStationViewDto> list = StationMapper.INSTANCE.entityList2ViewDtoList(stationList);

        Map<String, Line> lineMap = new HashMap<>();
        List<String> lineIdList = list.stream().map(HangerStationViewDto::getLineId).distinct().toList();
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
        if (CollUtil.isNotEmpty(lineList)) {
            lineMap = lineList.stream().collect(Collectors.toMap(Line::getId, Function.identity()));
        }
        //处理产线名称
        for (HangerStationViewDto dto : list) {
            Line line = lineMap.get(dto.getLineId());
            if (line != null) {
                dto.setLineName(line.getLineName());
                dto.setLineCode(line.getLineCode());
                dto.setDeptName(line.getDeptName());
            }
        }

        return list;
    }

    /**
     * 查询吊挂站位管理列表
     *
     * @param lineId 查询吊挂站位管理vo
     * @return 吊挂站位管理列表
     */
    @Override
    public List<Station> queryListByLine(String lineId) {
        // 1.根据产线查询站位信息
        HangerStationQueryDto queryDto = HangerStationQueryDto.builder()
                .eqLineId(lineId).build();
        queryDto.setSortColumn("+sortNum");

        List<Station> stationList = biz.queryList(queryDto);

        if (CollUtil.isEmpty(stationList)) {
            return stationList;
        }

        // 2.排除上裁站和返修站位
        stationList = stationList.stream().filter(station -> !Objects.equals(station.getStationTypeCode(), StationType.BIAN_GUI.getCode())
                        && !Objects.equals(station.getStationTypeCode(), StationType.WEI_XIU.getCode())
                        && !Objects.equals(station.getStationTypeCode(), StationType.SHANG_CAI.getCode())
                        && !Objects.equals(station.getStationTypeCode(), StationType.QIAO_JIE.getCode()))
                .collect(Collectors.toList());

        return stationList;
    }

    /**
     * 根据ID查下衣架信息
     *
     * @param id
     * @return
     */
    @Override
    public HangerStationViewDto queryById(String id) {
        Station station = biz.queryById(id);
        List<StationOrbit> list = stationOrbitBiz.queryList(StationOrbitQueryDto.builder().stationId(id).build());
        HangerStationViewDto dto = StationMapper.INSTANCE.entity2ViewDto(station);
        dto.setStationOrbitList(StationOrbitMapper.INSTANCE.entityList2ViewDtoList(list));
        return dto;
    }

    /**
     * 删除吊挂站位管理
     *
     * @param id 吊挂站位管理Id
     * @return 删除结果
     */
    @Override
    public Boolean delete(String id) {
        // 1.删除站位信息
        Boolean flag = biz.delete(id);

        // 2.删除站位对应的轨道信息
        if (flag) {
            flag = stationOrbitBiz.deleteByStationId(id);
        }

        return flag;
    }

    @Override
    public void clearStationCurrentUser(String stationCode) {
        // 如果有参数就只删除指定站位, 没有参数就删除所有站位的用户
        if (CommonStringUtils.isNotEmpty(stationCode)) {
            Station station = biz.queryByModel(HangerStationQueryDto.builder()
                    .eqStationCode(stationCode)
                    .nonStationTypeCode(StationType.CHU_CHEN.getCode())
                    .build());
            if (Objects.isNull(station) || CommonStringUtils.isEmpty(station.getCurrentUserId())) {
                return;
            }
            if (CommonStringUtils.isEmpty(station.getCurrentUserId())) {
                return;
            }
            LambdaUpdateWrapper<Station> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
            lambdaUpdateWrapper.eq(Station::getId, station.getId())
                    .set(Station::getCurrentUserId, "")
                    .set(Station::getCurrentUserName, "")
                    .set(Station::getCurrentWorkNo, "")
                    .set(Station::getCurrentPresentNum, "");
            biz.update(lambdaUpdateWrapper);
            String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INFO + station.getCurrentUserId();
            RedisUtils.deleteObject(redisKey);
            RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INA_TOKEN
                    + station.getCurrentUserId() + ":" + station.getStationCode());
            String loginId = UserConstants.SYS_USER_TYPE + ":" + station.getCurrentUserId();
            StpUtil.logout(loginId, "ina");
            return;
        }
        List<Station> stationList = biz.queryList(HangerStationQueryDto.builder()
                .currentUserIdNotNull(Boolean.TRUE)
                .nonStationTypeCode(StationType.CHU_CHEN.getCode())
                .build());
        if (CollUtil.isEmpty(stationList)) {
            return;
        }
        List<String> stationIdList = stationList.stream().map(Station::getId).toList();
        LambdaUpdateWrapper<Station> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.in(Station::getId, stationIdList)
                .set(Station::getCurrentUserId, "")
                .set(Station::getCurrentUserName, "")
                .set(Station::getCurrentWorkNo, "")
                .set(Station::getCurrentPresentNum, "");
        biz.update(lambdaUpdateWrapper);
        stationList.forEach(i -> {
            String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INFO + i.getCurrentUserId();
            RedisUtils.deleteObject(redisKey);
            RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INA_TOKEN
                    + i.getCurrentUserId() + ":" + i.getStationCode());
            String loginId = UserConstants.SYS_USER_TYPE + ":" + i.getCurrentUserId();
            StpUtil.logout(loginId, "ina");
        });

    }

    /**
     * 查询鸟勾库区容量
     *
     * @param queryStationDto 查询鸟勾库区容量Dto
     * @return
     */
    @Override
    public PageInfo<HangerStationViewDto> queryStationCapacityPage(HangerStationQueryDto queryStationDto) {


        PageInfo<HangerStationViewDto> pageInfo = biz.queryStationPage(queryStationDto.setStationTypeCode(StationType.POSITION.getCode()));

        if (pageInfo == null) {
            return pageInfo;
        }

        for (HangerStationViewDto hangerStationViewDto : pageInfo.getList()) {
            if (!Objects.isNull(hangerStationViewDto.getMaxVolume())
                    && !Objects.isNull(hangerStationViewDto.getCurrentVolume())) {
                //剩余数量
                hangerStationViewDto.setResidue(hangerStationViewDto.getMaxVolume() - hangerStationViewDto.getCurrentVolume());

                BigDecimal maxVolume = new BigDecimal(hangerStationViewDto.getMaxVolume());
                BigDecimal currentVolume = new BigDecimal(hangerStationViewDto.getCurrentVolume());

                //[已入库数量/总数量]*100%，单位为：%
                if (currentVolume.compareTo(BigDecimal.ZERO) > 0) {
                    Integer proportion = currentVolume.divide(maxVolume,2, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).intValue();
                    //占用比例
                    hangerStationViewDto.setProPortion(proportion);
                }
            }

        }
        return pageInfo;
    }

    /**
     * 库区容量导出
     *
     * @param queryStationDto
     * @param response
     */
    @Override
    public void exportReport(HangerStationQueryDto queryStationDto, HttpServletResponse response) {
        //导出的数据
        List<HangerStationViewDto> hangerStationViewDtos = queryStationCapacityPage(queryStationDto).getList();

        List<StationExportGetVo> getVoList = new ArrayList<>();
        if (hangerStationViewDtos != null) {
            getVoList = StationMapper.INSTANCE.viewDtoListExport2Vo(hangerStationViewDtos);
        }

        try {
            String path = getPath("/xls");
            //将Excel写到服务器本地
            String fileNamea = (path + "/stationCapacity.xls").toString();
            String fileName = "stationCapacity.xls";
            fileName = new String(fileName.getBytes("gbk"), "iso8859-1");
            ExcelWriter excelWriter = EasyExcel.write(fileNamea).build();
            WriteSheet mainSheet = EasyExcel.writerSheet(0, "库区容量").head(StationExportGetVo.class).build();
            excelWriter.write(getVoList, mainSheet);
            excelWriter.finish();
            // 下载本地文件
            // 读到流中
            InputStream inStream = new FileInputStream(fileNamea);
            // 文件的存放路径
            // 设置输出的格式
            response.reset();
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.addHeader("Content-Disposition", "attachment; filename=" + fileName);
            // 循环取出流中的数据
            byte[] b = new byte[100];
            int len;

            while ((len = inStream.read(b)) > 0) {
                response.getOutputStream().write(b, 0, len);
            }
            inStream.close();
        } catch (Exception e) {
            log.error("库区容量信息列表导出失败:", e);
            throw new CheckedException("库区容量信息列表导出失败");
        }
    }

    public String getPath(String ph) {
        String path = null;
        if (SystemUtils.isWindows()) {

            path = Coefficient.WPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }

        }
        if (SystemUtils.isLinux()) {
            path = Coefficient.LPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }
        }
        return path;
    }

    /**
     * 查询条件初始化
     *
     * @param queryDto 查询dto
     */
    private void queryInit(HangerStationQueryDto queryDto) {

        if (StrUtil.isNotBlank(queryDto.getLineCode()) || StrUtil.isNotBlank(queryDto.getLineName())) {
            List<Line> lineList = lineBiz.queryList(
                    HangerLineQueryDto.builder()
                            .lineCode(queryDto.getLineCode())
                            .lineName(queryDto.getLineName())
                            .build()
            );

            if (CollUtil.isNotEmpty(lineList)) {
                List<String> lineIdList = lineList.stream().map(Line::getId).toList();
                queryDto.setLineIdList(lineIdList);
            } else {
                //随便给一个不存在的数字,就查不到了
                queryDto.setEqLineId("0");
            }
        }
        if (StrUtil.isNotBlank(queryDto.getStationTypeCode())) {
            queryDto.setEqstationTypeCode(queryDto.getStationTypeCode());
        }
    }


    /**
     * 处理吊挂站位修改
     *
     * @param modifyDto
     */
    private void handleModifyDto(HangerStationModifyDto modifyDto) {
        // 1、校验编号是否重复
        HangerStationQueryDto queryStationDto = HangerStationQueryDto.builder()
                .eqStationCode(modifyDto.getStationCode()).build();
        List<Station> viewDtoList = biz.queryList(queryStationDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.stream()
                .filter(station -> !StrUtil.equals(station.getId(), modifyDto.getId()))
                .anyMatch(station -> StrUtil.equals(station.getStationCode(), modifyDto.getStationCode()))) {
            throw new ServiceException("吊挂站位编号已经存在");
        }

        // 2、处理修改数据
        // 站位状态
        Map<String, Object> stationStatusMap = new HashMap<>();
        stationStatusMap.put("dictionaryCode", SelectDataSource.HANGER_STATION_STATUS.getCode());
        stationStatusMap.put("dictCode", modifyDto.getStationStatus().toString());

        DataDictionaryDetailViewDto hangingStationStatusViewDto = mesApi.queryDictionDetailByModel(stationStatusMap);

        if (ObjectUtil.isNotEmpty(hangingStationStatusViewDto)) {
            modifyDto.setStationStatusName(hangingStationStatusViewDto.getDictName());
        }

        // 站位类型-字典表详情-name
        Map<String, Object> stationTypeMap = new HashMap<>();
        stationTypeMap.put("dictionaryCode", SelectDataSource.HANGER_STATION_TYPE.getCode());
        stationTypeMap.put("dictCode", modifyDto.getStationTypeCode());

        DataDictionaryDetailViewDto hangingStationTypeViewDto = mesApi.queryDictionDetailByModel(stationTypeMap);

        if (ObjectUtil.isNotEmpty(hangingStationTypeViewDto)) {
            modifyDto.setStationTypeName(hangingStationTypeViewDto.getDictName());
        }

        // 吊挂品牌-字典表详情-name
        if (StrUtil.isNotBlank(modifyDto.getHangerBrandCode())) {
            Map<String, Object> stationBrandMap = new HashMap<>();
            stationBrandMap.put("dictionaryCode", SelectDataSource.HANGER_BRAND.getCode());
            stationBrandMap.put("dictCode", modifyDto.getStationTypeCode());

            DataDictionaryDetailViewDto hangingBrandViewDto = mesApi.queryDictionDetailByModel(stationBrandMap);

            if (ObjectUtil.isNotEmpty(hangingBrandViewDto)) {
                modifyDto.setHangerBrandName(hangingBrandViewDto.getDictName());
            }
        }

        // 站位类型id
        if (StrUtil.isNotBlank(modifyDto.getWorktionId())) {
            Worktion worktion = worktionBiz.getById(modifyDto.getWorktionId());

            if (Optional.ofNullable(worktion).isPresent()) {
                modifyDto.setWorktionCode(worktion.getWorktionCode());
                modifyDto.setWorktionName(worktion.getWorktionName());
            }
        }

        // 当前员工
        if (StrUtil.isNotBlank(modifyDto.getCurrentUserId())) {
            Map<String, Object> userMap = new HashMap<>();
            userMap.put("idList", Collections.singletonList(modifyDto.getCurrentUserId()));

            List<AccountUserViewDto> allInfo = mesApi.getAccountUserAllInfo(userMap);
            if (CollUtil.isNotEmpty(allInfo)) {
                modifyDto.setCurrentUserName(allInfo.get(0).getName());
            }
        }
    }


    /**
     * 处理吊挂站位新增
     *
     * @param addDto
     */
    private void handleAddDto(HangerStationAddDto addDto) {
        // 1、校验编号是否重复
        HangerStationQueryDto queryStationDto = HangerStationQueryDto.builder()
                .eqStationCode(addDto.getStationCode()).build();
        List<Station> viewDtoList = biz.queryList(queryStationDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.size() > 0) {
            throw new ServiceException("吊挂站位编号已经存在");
        }

        // 2、处理新增数据
        // 站位状态
        Map<String, Object> stationStatusMap = new HashMap<>();
        stationStatusMap.put("dictionaryCode", SelectDataSource.HANGER_STATION_STATUS.getCode());
        stationStatusMap.put("dictCode", addDto.getStationStatus().toString());

        DataDictionaryDetailViewDto hangingStationStatusViewDto = mesApi.queryDictionDetailByModel(stationStatusMap);
        if (ObjectUtil.isNotEmpty(hangingStationStatusViewDto)) {
            addDto.setStationStatusName(hangingStationStatusViewDto.getDictName());
        }

        // 站位类型-字典表详情-name
        Map<String, Object> stationTypeMap = new HashMap<>();
        stationTypeMap.put("dictionaryCode", SelectDataSource.HANGER_STATION_TYPE.getCode());
        stationTypeMap.put("dictCode", addDto.getStationTypeCode());

        DataDictionaryDetailViewDto hangingStationTypeViewDto = mesApi.queryDictionDetailByModel(stationTypeMap);

        if (ObjectUtil.isNotEmpty(hangingStationTypeViewDto)) {
            addDto.setStationTypeName(hangingStationTypeViewDto.getDictName());
        }

        // 吊挂品牌-字典表详情-name
        if (StrUtil.isNotBlank(addDto.getHangerBrandCode())) {
            Map<String, Object> stationBrandMap = new HashMap<>();
            stationBrandMap.put("dictionaryCode", SelectDataSource.HANGER_BRAND.getCode());
            stationBrandMap.put("dictCode", addDto.getStationTypeCode());

            DataDictionaryDetailViewDto hangingBrandViewDto = mesApi.queryDictionDetailByModel(stationBrandMap);

            if (ObjectUtil.isNotEmpty(hangingBrandViewDto)) {
                addDto.setHangerBrandName(hangingBrandViewDto.getDictName());
            }
        }

        // 站位类型id
        if (StrUtil.isNotBlank(addDto.getWorktionId())) {
            Worktion worktion = worktionBiz.getById(addDto.getWorktionId());

            if (Optional.ofNullable(worktion).isPresent()) {
                addDto.setWorktionCode(worktion.getWorktionCode());
                addDto.setWorktionName(worktion.getWorktionName());
            }
        }

        // 当前员工
        if (StrUtil.isNotBlank(addDto.getCurrentUserId())) {
            Map<String, Object> userMap = new HashMap<>();
            userMap.put("idList", Collections.singletonList(addDto.getCurrentUserId()));
            userMap.put("tenantId", TenantEnum.CHANGTING.getCode());

            List<AccountUserViewDto> allInfo = mesApi.getAccountUserAllInfo(userMap);
            if (CollUtil.isNotEmpty(allInfo)) {
                addDto.setCurrentUserName(allInfo.get(0).getName());
            }
        }
    }
}
