package com.cnatii.mom.report.service.impl;

import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.enmus.ExcelType;
import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.entity.vo.ColumnsDTO;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.entity.vo.TableConfigDTO;
import com.cnatii.mom.common.excel.utils.EasyPoiExcelUtil;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdIotClient;
import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyDto;
import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyParam;
import com.cnatii.mom.report.mapper.IotMapper;
import com.cnatii.mom.report.service.IotReportService;
import com.cnatii.mom.report.vo.export.IotDeviceEnergyExportVo;
import com.cnatii.mom.report.vo.output.IotDeviceEnergyVo;
import com.cnatii.mom.report.vo.output.IotDeviceNewTotalEnergyVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * IOT报表 服务类
 *
 * @author zhuangwj
 * @since 2025-11-21
 */
@Service
public class IotReportServiceImpl implements IotReportService {

    @Resource
    private ThirdIotClient iotClient;
    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public List<IotDeviceEnergyVo> getIotDeviceEnergyDetail(IotDeviceEnergyParam queryDto) {
        List<IotDeviceEnergyDto> dataList = getIotDeviceEnergyDtoList(queryDto);
        return IotMapper.INSTANCE.dtoList2VoList(dataList);
    }

    public DynamicTableTitleVo getIotDeviceEnergyTotal(IotDeviceEnergyParam queryDto) {
        List<IotDeviceEnergyDto> dataList = getIotDeviceEnergyDtoList(queryDto);
        DynamicTableTitleVo result = new DynamicTableTitleVo();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isShowIndex(true)
                .isHideOperation(true)
                .isHidePagination(true)
                .isDynamicOperation(true)
                .leftFixedColNum(6)
                .rowKey("assetsCode")
                .build();
        int dayCount = YearMonth.of(queryDto.getQueryDate().getYear(), queryDto.getQueryDate().getMonthValue()).lengthOfMonth();
        LocalDate firtDayOfMonth = LocalDate.of(queryDto.getQueryDate().getYear(), queryDto.getQueryDate().getMonthValue(), 1);
        List<ColumnsDTO> columnsList = new ArrayList<>();
        columnsList.add(ColumnsDTO.builder().title("用能单位").dataIndex("groupName").fixed("left").build());
        columnsList.add(ColumnsDTO.builder().title("资产编码").dataIndex("assetsCode").fixed("left").build());
        //monitor_name(0-4)
        columnsList.add(ColumnsDTO.builder().title("使用地点").dataIndex("facName").fixed("left").build());
        //名称括号
        columnsList.add(ColumnsDTO.builder().title("表号").dataIndex("num").fixed("left").build());
        columnsList.add(ColumnsDTO.builder().title("设备名称").dataIndex("monitorName").fixed("left").build());
        columnsList.add(ColumnsDTO.builder().title("合计").dataIndex("total").fixed("left").build());
        columnsList.addAll(getDynamicColumnsList(dayCount));
        vo.setColumns(columnsList);

        List<JSONObject> dataSource = getDataSource(dataList, dayCount, firtDayOfMonth);
        vo.setDataSource(dataSource);
        result.setTableConfig(vo);
        return result;
    }

    private static List<JSONObject> getDataSource(List<IotDeviceEnergyDto> dataList, int dayCount, LocalDate firtDayOfMonth) {
        List<JSONObject> dataSource = new ArrayList<>();
        //按照设备分组
        dataList.stream().collect(java.util.stream.Collectors.groupingBy(IotDeviceEnergyDto::getAssetsCode))
                .forEach((deviceId, deviceList) -> {
                    JSONObject node = new JSONObject();
                    IotDeviceEnergyDto device = deviceList.get(0);
                    node.put("groupName", device.getGroupName());
                    node.put("assetsCode", device.getAssetsCode());
                    node.put("facName", device.getMonitorName().substring(0, 4));
                    //食堂用电回路1(94) 提取括号内的
                    node.put("num", getNum(device.getMonitorName()));
                    node.put("monitorName", device.getMonitorName());
                    //计算总和
                    BigDecimal totalUsed = deviceList.stream()
                            .map(item -> item.getUsed() != null ? item.getUsed() : BigDecimal.ZERO)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    node.put("total", totalUsed);
                    for (int i = 1; i <= dayCount; i++) {
                        String dayStr = firtDayOfMonth.plusDays(i - 1).format(DATE_FMT);
                        IotDeviceEnergyDto iotDeviceEnergyDto = deviceList.stream()
                                .filter(s -> s.getDay().equals(dayStr))
                                .findFirst()
                                .orElse(null);
                        if (iotDeviceEnergyDto != null) {
                            node.put("day" + i, iotDeviceEnergyDto.getUsed());
                        } else {
                            node.put("day" + i, 0);
                        }
                    }
                    dataSource.add(node);
                });
        return dataSource;
    }

    private static int getNum(String monitorName) {
        String str = monitorName.replace("（", "(").replace("）", ")");
        if (str.contains("(") && str.contains(")")) {
            try {
                String subStr = str.substring(str.indexOf("(") + 1, str.indexOf(")"));
                return Integer.parseInt(subStr);
            } catch (NumberFormatException e) {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private static List<ColumnsDTO> getDynamicColumnsList(int dayCount) {
        List<ColumnsDTO> columnsList = new ArrayList<>();
        for (int i = 1; i <= dayCount; i++) {
            columnsList.add(ColumnsDTO.builder().title(String.valueOf(i)).dataIndex("day" + i).build());
        }
        return columnsList;
    }

    @Override
    public DynamicTableTitleVo getIotDeviceEnergyGroupTotal(IotDeviceEnergyParam queryDto) {
        if (queryDto.getGroupLevel() == null) {
            throw new ServiceException("分组层级不能为空");
        }
        List<IotDeviceEnergyDto> dataList = getIotDeviceEnergyDtoList(queryDto);
        //根据分组层级，设置分组名称
        for (IotDeviceEnergyDto iotDeviceEnergyDto : dataList) {
            //@同安园区能源@T1同安园区总用电@T1.2_2号厂房用电@T1.2.4_4层@ 按照groupLevel截取
            //去除第一位和最后一位的@
            String namePath = iotDeviceEnergyDto.getNamePath();
            if (namePath.startsWith("@")) {
                namePath = namePath.substring(1);
            }
            if (namePath.endsWith("@")) {
                namePath = namePath.substring(0, namePath.length() - 1);
            }
            String[] split = namePath.split("@");
            if (split.length > queryDto.getGroupLevel()) {
                iotDeviceEnergyDto.setGroupName(split[queryDto.getGroupLevel()]);
            }
        }


        DynamicTableTitleVo result = new DynamicTableTitleVo();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isShowIndex(true)
                .isHideOperation(true)
                .isHidePagination(true)
                .isDynamicOperation(true)
                .leftFixedColNum(6)
                .rowKey("assetsCode")
                .build();
        int dayCount = YearMonth.of(queryDto.getQueryDate().getYear(), queryDto.getQueryDate().getMonthValue()).lengthOfMonth();
        LocalDate firtDayOfMonth = LocalDate.of(queryDto.getQueryDate().getYear(), queryDto.getQueryDate().getMonthValue(), 1);
        List<ColumnsDTO> columnsList = new ArrayList<>();
        columnsList.add(ColumnsDTO.builder().title("用能单位").dataIndex("groupName").fixed("left").build());
        columnsList.add(ColumnsDTO.builder().title("合计").dataIndex("total").fixed("left").build());
        columnsList.addAll(getDynamicColumnsList(dayCount));
        vo.setColumns(columnsList);

        List<JSONObject> dataSource = getGroupNameDataSource(dataList, dayCount, firtDayOfMonth);
        vo.setDataSource(dataSource);
        result.setTableConfig(vo);
        return result;
    }

    private static List<JSONObject> getGroupNameDataSource(List<IotDeviceEnergyDto> dataList, int dayCount, LocalDate firtDayOfMonth) {
        List<JSONObject> dataSource = new ArrayList<>();
        //按照设备分组
        dataList.stream().collect(java.util.stream.Collectors.groupingBy(IotDeviceEnergyDto::getGroupName))
                .forEach((groupName, deviceList) -> {
                    JSONObject node = new JSONObject();
                    node.put("groupName", groupName);
                    //计算总和
                    BigDecimal totalUsed = deviceList.stream()
                            .map(item -> item.getUsed() != null ? item.getUsed() : BigDecimal.ZERO)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    node.put("total", totalUsed);
                    for (int i = 1; i <= dayCount; i++) {
                        String dayStr = firtDayOfMonth.plusDays(i - 1).format(DATE_FMT);
                        BigDecimal totalDay = deviceList.stream().filter(s -> s.getDay().equals(dayStr))
                                .map(item -> item.getUsed() != null ? item.getUsed() : BigDecimal.ZERO)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);
                        node.put("day" + i, totalDay);
                    }
                    dataSource.add(node);
                });
        return dataSource;
    }

    @Override
    public List<IotDeviceNewTotalEnergyVo> getIotDeviceNowTotalEnergy(IotDeviceEnergyParam queryDto) {
        if (StringUtils.isBlank(queryDto.getNamePath())) {
            throw new ServiceException("园区不能为空");
        }
        List<IotDeviceEnergyDto> iotDeviceNowTotalEnergy = iotClient.getIotDeviceNowTotalEnergy(queryDto);
        List<IotDeviceNewTotalEnergyVo> list = new ArrayList<>(iotDeviceNowTotalEnergy.size());
        for (IotDeviceEnergyDto iotDeviceEnergyDto : iotDeviceNowTotalEnergy) {
            IotDeviceNewTotalEnergyVo vo = new IotDeviceNewTotalEnergyVo();
            vo.setMonitorName(iotDeviceEnergyDto.getMonitorName());
            vo.setMaxUsed(iotDeviceEnergyDto.getMaxUsed());
            vo.setNum(getNum(iotDeviceEnergyDto.getMonitorName()));
            list.add(vo);
        }
        return list;
    }

    @Override
    public void exportIotDeviceEnergy(IotDeviceEnergyParam queryDto, HttpServletResponse response) {
        List<IotDeviceEnergyDto> dataList = getIotDeviceEnergyDtoList(queryDto);
        List<IotDeviceEnergyExportVo> exportList = IotMapper.INSTANCE.entityList2ExportList(dataList);
        try {
            ExportParams exportParams = new ExportParams();
            exportParams.setType(ExcelType.XSSF);
            EasyPoiExcelUtil.exportExcel(exportList, IotDeviceEnergyExportVo.class, "能耗数据表", exportParams, response);
        } catch (IOException e) {
            throw new CheckedException("导出失败");
        }
    }

    private List<IotDeviceEnergyDto> getIotDeviceEnergyDtoList(IotDeviceEnergyParam queryDto) {
        if (queryDto.getQueryDate() == null) {
            throw new ServiceException("查询时间不能为空");
        }
        if (StringUtils.isNotBlank(queryDto.getGroupCode())) {
            List<BasicInfoConfigDto> basicInfoConfigDtos = dataBasicInfoConfigClient.queryListByParentCode(LoginHelper.getTenantId(), queryDto.getGroupCode());
            if (CollUtil.isEmpty(basicInfoConfigDtos)) {
                throw new CheckedException("IOT分组不存在");
            }
            List<String> monitorIds = new ArrayList<>();
            basicInfoConfigDtos.forEach(item -> {
                monitorIds.addAll(Arrays.stream(item.getExdStr1().split(";")).toList());
            });
            queryDto.setMonitorIds(monitorIds);
        }
        List<IotDeviceEnergyDto> dataList = iotClient.getIotDeviceEnergy(queryDto);
        if (CollUtil.isEmpty(dataList)) {
            throw new CheckedException("查询条件获取不到数据");
        }
        return dataList;
    }
}
