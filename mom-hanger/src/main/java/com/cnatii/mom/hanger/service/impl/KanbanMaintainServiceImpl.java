package com.cnatii.mom.hanger.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataCalendarSettingClient;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.product.WorkTimeEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainAddDto;
import com.cnatii.mom.common.hanger.dto.modify.KanbanMaintainDetailModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.KanbanMaintainModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.cnatii.mom.common.product.client.ProductCalendarSettingDeptClient;
import com.cnatii.mom.common.product.dto.add.CalendarSettingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.CalendarSettingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import com.cnatii.mom.hanger.biz.KanbanMaintainBiz;
import com.cnatii.mom.hanger.biz.KanbanMaintainDetailBiz;
import com.cnatii.mom.hanger.biz.LineBiz;
import com.cnatii.mom.hanger.biz.LineDeptBiz;
import com.cnatii.mom.hanger.entity.KanbanMaintain;
import com.cnatii.mom.hanger.entity.KanbanMaintainDetail;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.entity.LineDept;
import com.cnatii.mom.hanger.mapper.KanbanMaintainDetailMapper;
import com.cnatii.mom.hanger.mapper.KanbanMaintainMapper;
import com.cnatii.mom.hanger.service.KanbanMaintainService;
import com.cnatii.mom.hanger.vo.output.KanBanMaintainDataExportVo;
import com.cnatii.mom.hanger.vo.output.RankProcessFlowExportVo;
import com.cnatii.mom.hanger.vo.poi.EasyPoiProcessFlow;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 看板数据维护 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Service
public class KanbanMaintainServiceImpl implements KanbanMaintainService {

    @Resource
    KanbanMaintainBiz biz;
    @Resource
    KanbanMaintainDetailBiz detailBiz;
    @Resource
    ProductCalendarSettingDeptClient calendarSettingDeptClient;
    @Resource
    DataCalendarSettingClient dataCalendarSettingClient;
    @Resource
    private LineDeptBiz lineDeptBiz;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private AccountDeptClient accountDeptClient;

    @Override
    public PageInfo<KanbanMaintainViewDto> queryKanbanMaintainPage(KanbanMaintainQueryDto queryKanbanMaintainDto) {
        PageInfo<KanbanMaintainViewDto> pageInfo = biz.queryKanbanMaintainPage(queryKanbanMaintainDto);
        if (pageInfo == null) {
            return null;
        }
        Map<LocalDate, List<CalendarSettingDeptViewDto>> calendarSettingDeptViewDtoMap = new HashMap<>();
        List<CalendarSettingDeptViewDto> calendarSettingDeptViewDtos = calendarSettingDeptClient.queryList(CalendarSettingDeptQueryDto.builder()
                .accountDeptIdList(List.of(queryKanbanMaintainDto.getDeptId().split(","))).build());
        if (CollUtil.isNotEmpty(calendarSettingDeptViewDtos)){
            calendarSettingDeptViewDtoMap = calendarSettingDeptViewDtos.stream().collect(Collectors.groupingBy(CalendarSettingDeptViewDto::getSolarCalendarTime));
        }

        List<KanbanMaintainViewDto> list = pageInfo.getList();
        List<String> lineIdList = list.stream().map(KanbanMaintainViewDto::getLineId).collect(Collectors.toList());

        Map<String, Line> lineMap = new HashMap<>();
        List<Line> lines = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
        if (CollUtil.isNotEmpty(lines)){
           lineMap = lines.stream().collect(Collectors.toMap(Line::getId, Function.identity()));
        }

        List<KanbanMaintainDetail> maintainDetailList = detailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).build());
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtos = KanbanMaintainDetailMapper.INSTANCE.entityList2ViewDtoList(maintainDetailList);
            // 判断上班开始时间和上班结束时间是否为空 为空则取前一天相同款的数据
//            for (KanbanMaintainDetailViewDto detail : kanbanMaintainDetailViewDtos) {
//                 if (detail.getWorkStartTime() != null && detail.getWorkEndTime() != null) {
//                     detail.setTimeCode(WorkTimeEnum.getWorkTimeCodeByTime(detail.getWorkStartTime(),detail.getWorkEndTime()));
//                 }
//            }
//            // 根据时间倒叙排序
//            kanbanMaintainDetailViewDtos.sort((o1, o2) -> o2.getMaintainDate().compareTo(o1.getMaintainDate()));
//            // 数据为空的默认显示前一天的数据
//            for (int i = 0; i < kanbanMaintainDetailViewDtos.size(); i++) {
//                if (kanbanMaintainDetailViewDtos.get(i).getTimeCode() == null && i+1<kanbanMaintainDetailViewDtos.size()) {
//                    kanbanMaintainDetailViewDtos.get(i).setTimeCode(kanbanMaintainDetailViewDtos.get(i+1).getTimeCode());
//                }
//                if (kanbanMaintainDetailViewDtos.get(i).getAttendance() == null && i+1<kanbanMaintainDetailViewDtos.size()) {
//                    kanbanMaintainDetailViewDtos.get(i).setAttendance(kanbanMaintainDetailViewDtos.get(i+1).getAttendance());
//                }
//            }
            for (KanbanMaintainDetailViewDto kanbanMaintainDetailViewDto : kanbanMaintainDetailViewDtos) {
                if (StrUtil.isBlank(kanbanMaintainDetailViewDto.getDeptId())){
                    if (lineMap.containsKey(kanbanMaintainDetailViewDto.getLineId())){
                        Line line = lineMap.get(kanbanMaintainDetailViewDto.getLineId());
                        if (StrUtil.isNotBlank(line.getDeptId())){
                            String[] split = line.getDeptId().split(",");
                            kanbanMaintainDetailViewDto.setDeptId(split[0]);
                        }
                    }
                }
            }

            Map<String, List<KanbanMaintainDetailViewDto>> map = kanbanMaintainDetailViewDtos.stream().collect(Collectors.groupingBy(item -> item.getLineId()+item.getMaintainDate()));
            Map<LocalDate, List<CalendarSettingDeptViewDto>> finalCalendarSettingDeptViewDtoMap = calendarSettingDeptViewDtoMap;
            Map<LocalDate, List<KanbanMaintainViewDto>> localDateListMap = list.stream().collect(Collectors.groupingBy(KanbanMaintainViewDto::getMaintainDate));
            list.forEach(item -> {
                if (map.containsKey(item.getLineId()+item.getMaintainDate())){
                    item.setDetailList(map.get(item.getLineId()+item.getMaintainDate()));
                }
                item.setStatusName(item.getStatus() ? "已维护" : "未维护");

                // 未维护
                if (!item.getStatus()){
                    defaultToDayBefore(item, localDateListMap, map);
                }else {
                    item.setTimeCode(WorkTimeEnum.getWorkTimeCodeByTime(item.getWorkStartTime(),item.getWorkEndTime()));
//                    if (finalCalendarSettingDeptViewDtoMap.containsKey(item.getMaintainDate())){
//                        List<CalendarSettingDeptViewDto> deptViewDtos = finalCalendarSettingDeptViewDtoMap.get(item.getMaintainDate());
//                        CalendarSettingDeptViewDto calendarSettingDeptViewDto = deptViewDtos.get(0);
//                        item.setTimeCode(WorkTimeEnum.getWorkTimeCodeByTime(calendarSettingDeptViewDto.getWorkStartTime(),calendarSettingDeptViewDto.getWorkEndTime()));
//                    }
                    for (KanbanMaintainDetailViewDto k : item.getDetailList()) {
                        if (k.getWorkStartTime() != null && k.getWorkEndTime() != null) {
                            k.setTimeCode(WorkTimeEnum.getWorkTimeCodeByTime(k.getWorkStartTime(),k.getWorkEndTime()));
                        }

                    }
                }

            });
        }
        return pageInfo;
    }

    /**
     * 默认为前一天
     *
     * @param item             项目
     * @param localDateListMap 本地日期列表图
     * @param map              地图
     * @author lifuhao
     * @date 2025/03/16 10:30:23
     */
    private static void defaultToDayBefore(KanbanMaintainViewDto item, Map<LocalDate, List<KanbanMaintainViewDto>> localDateListMap, Map<String, List<KanbanMaintainDetailViewDto>> map) {
        // 未维护的状态下 默认展示前一天的出勤人数数据
        if (localDateListMap.containsKey(item.getMaintainDate().minusDays(1))){
            KanbanMaintainViewDto kanbanMaintainViewDto = localDateListMap.get(item.getMaintainDate().minusDays(1)).get(0);
            item.setAttendance(kanbanMaintainViewDto.getAttendance());
            item.setWorkEndTime(kanbanMaintainViewDto.getWorkEndTime());
            item.setWorkStartTime(kanbanMaintainViewDto.getWorkStartTime());
            if (kanbanMaintainViewDto.getWorkStartTime() != null && kanbanMaintainViewDto.getWorkEndTime() != null) {
                item.setTimeCode(WorkTimeEnum.getWorkTimeCodeByTime(kanbanMaintainViewDto.getWorkStartTime(),kanbanMaintainViewDto.getWorkEndTime()));
            }
        }
        // 款明细的数据 也默认取前一天的数据
        List<KanbanMaintainDetailViewDto> modelKanbanMaintainDetailViewDtos = map.get(item.getLineId() + item.getMaintainDate().minusDays(1));
        if (CollUtil.isNotEmpty(modelKanbanMaintainDetailViewDtos) && CollUtil.isNotEmpty(item.getDetailList())){
            Map<String, List<KanbanMaintainDetailViewDto>> modelKanbanMap = modelKanbanMaintainDetailViewDtos.stream().collect(Collectors.groupingBy(KanbanMaintainDetailViewDto::getModelCode));
            for (KanbanMaintainDetailViewDto kanbanMaintainDetailViewDto : item.getDetailList()) {
                if (modelKanbanMap.containsKey(kanbanMaintainDetailViewDto.getModelCode())) {
                    KanbanMaintainDetailViewDto k = modelKanbanMap.get(kanbanMaintainDetailViewDto.getModelCode()).get(0);
                    kanbanMaintainDetailViewDto.setWorkEndTime(k.getWorkEndTime());
                    kanbanMaintainDetailViewDto.setWorkStartTime(k.getWorkStartTime());
                    if (k.getWorkStartTime() != null && k.getWorkEndTime() != null) {
                        kanbanMaintainDetailViewDto.setTimeCode(WorkTimeEnum.getWorkTimeCodeByTime(k.getWorkStartTime(),k.getWorkEndTime()));
                    }
                    kanbanMaintainDetailViewDto.setPieceMinute(k.getPieceMinute());
                    kanbanMaintainDetailViewDto.setAllotmentQuantity(k.getAllotmentQuantity());
                    kanbanMaintainDetailViewDto.setPlannedQuantity(k.getPlannedQuantity());
                    kanbanMaintainDetailViewDto.setDailyTargetQuantity(k.getDailyTargetQuantity());
                    kanbanMaintainDetailViewDto.setAttendance(k.getAttendance());
                    kanbanMaintainDetailViewDto.setAfterStorageQuantity(k.getAfterStorageQuantity());
                }
            }
        }
    }

    @Override
    public List<KanbanMaintainViewDto> queryList(KanbanMaintainQueryDto dto) {
        List<KanbanMaintain> kanbanMaintains = biz.queryList(dto);
        return KanbanMaintainMapper.INSTANCE.entityList2ViewDtoList(kanbanMaintains);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(KanbanMaintainModifyDto modifyDto) {
        if (modifyDto.getTimeCode()!=null){
            WorkTimeEnum workTimeByCode = WorkTimeEnum.getWorkTimeByCode(modifyDto.getTimeCode());
            if (workTimeByCode == null) {
                throw new CheckedException("获取对应的上班时间失败");
            }
            // 看板数据维护冗余上下班时间信息
            modifyDto.setWorkStartTime(workTimeByCode.getStartTime());
            modifyDto.setWorkEndTime(workTimeByCode.getEndTime());
        }

        List<KanbanMaintainDetailModifyDto> detailList = modifyDto.getDetailList();
        if (CollUtil.isEmpty(detailList)) {
            throw new CheckedException("没有提交对应的看板明细，请查验");
        }
        List<String> deptIdList = modifyDto.getDetailList().stream().filter(d -> StrUtil.isNotBlank(d.getDeptId())).map(KanbanMaintainDetailModifyDto::getDeptId).distinct().toList();
        List<AccountDeptViewDto> accountDeptViewDtoList = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(deptIdList).build());
        Map<String, AccountDeptViewDto> accountDeptViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(accountDeptViewDtoList)){
            accountDeptViewDtoMap = accountDeptViewDtoList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity()));
        }

        for (KanbanMaintainDetailModifyDto k : detailList) {
            Integer workTime = 0;
            if (k.getTimeCode() != null) {
                WorkTimeEnum workTimeByCode = WorkTimeEnum.getWorkTimeByCode(k.getTimeCode());
                k.setWorkStartTime(workTimeByCode.getStartTime());
                k.setWorkEndTime(workTimeByCode.getEndTime());
                workTime = workTimeByCode.getWorkTime();
            }else {
                if (k.getWorkStartTime() == null && k.getWorkEndTime() == null) {
                    throw new CheckedException("明细数据请选择上班时间");
                }
                workTime = WorkTimeEnum.getWorkTimeByTime(k.getWorkStartTime(), k.getWorkEndTime());
            }
            if (workTime == 0){
                throw new CheckedException("获取对应的上班时间失败");
            }
            List<CalendarSettingDeptViewDto> calendarSettingDeptViewDtos = calendarSettingDeptClient.queryList(CalendarSettingDeptQueryDto.builder().accountDeptId(k.getDeptId()).solarCalendarTime(modifyDto.getMaintainDate()).build());
            if (CollUtil.isNotEmpty(calendarSettingDeptViewDtos)){
                CalendarSettingDeptModifyDto calendarSettingDeptModifyDto = new CalendarSettingDeptModifyDto();
                calendarSettingDeptModifyDto.setId(calendarSettingDeptViewDtos.get(0).getId());
                calendarSettingDeptModifyDto.setWorkStartTime(k.getWorkStartTime());
                calendarSettingDeptModifyDto.setWorkEndTime(k.getWorkEndTime());
                calendarSettingDeptModifyDto.setWorkTime(workTime);
                calendarSettingDeptClient.update(calendarSettingDeptModifyDto);
            }else {
                List<CalendarSettingViewDto> calendarSettingViewDtos = dataCalendarSettingClient.queryList(CalendarSettingQueryDto.builder().solarCalendarTime(modifyDto.getMaintainDate()).build());
                if (CollUtil.isNotEmpty(calendarSettingViewDtos)){
                    CalendarSettingDeptAddDto addDto = new CalendarSettingDeptAddDto();
                    addDto.setAccountDeptId(k.getDeptId());
                    addDto.setTenantId(TenantEnum.CHANGTING.getCode());
                    addDto.setDataCalendarSettingId(calendarSettingViewDtos.get(0).getId());
                    addDto.setSolarCalendarTime(modifyDto.getMaintainDate());
                    addDto.setWorkStartTime(k.getWorkStartTime());
                    addDto.setWorkEndTime(k.getWorkEndTime());
                    addDto.setWorkTime(workTime);
                    calendarSettingDeptClient.add(addDto);
                }
            }

            WorkTimeEnum workTimeByCode = WorkTimeEnum.getWorkTimeByCode(k.getTimeCode());
            if (workTimeByCode!= null){
                k.setWorkStartTime(workTimeByCode.getStartTime());
                k.setWorkEndTime(workTimeByCode.getEndTime());
            }
            if (accountDeptViewDtoMap.containsKey(k.getDeptId())){
                k.setDeptName(accountDeptViewDtoMap.get(k.getDeptId()).getName());
            }
        }
        detailList.forEach(detailBiz::update);
        modifyDto.setStatus(Boolean.TRUE);
        return biz.update(modifyDto);
    }

    @Override
    public Boolean save(List<KanbanMaintainAddDto> addDtoList) {
        return biz.batchAdd(addDtoList);
    }

    @Override
    public void fixHistoryData() {
        List<KanbanMaintain> kanbanMaintains = biz.queryList(KanbanMaintainQueryDto.builder().build());
        //获取产线
        if (CollUtil.isNotEmpty(kanbanMaintains)) {
            List<String> lineIdList = kanbanMaintains.stream().map(KanbanMaintain::getLineId).distinct().toList();
            //获取产线对应的部门
            Map<String, List<CalendarSettingDeptViewDto>> calendarMap = null;
            List<LineDept> lineDeptList = lineDeptBiz.queryList(LineDeptQueryDto.builder().tenantId(TenantEnum.CHANGTING.getCode()).hangerLineIdList(lineIdList).build());
            if (CollUtil.isNotEmpty(lineDeptList)) {
                List<String> deptIdList = lineDeptList.stream().map(LineDept::getDeptId).distinct().toList();
                Map<String, List<LineDept>> deptMap = lineDeptList.stream().collect(Collectors.groupingBy(LineDept::getDeptId));
                List<CalendarSettingDeptViewDto> calendarList = calendarSettingDeptClient.queryList(CalendarSettingDeptQueryDto.builder().accountDeptIdList(deptIdList).build());
                if (CollUtil.isNotEmpty(calendarList)) {
                    for (CalendarSettingDeptViewDto tmpCalendar : calendarList) {
                        if (CollUtil.isNotEmpty(deptMap) && deptMap.containsKey(tmpCalendar.getAccountDeptId())) {
                            tmpCalendar.setLineId(deptMap.get(tmpCalendar.getAccountDeptId()).get(0).getHangerLineId());
                        }
                    }
                    calendarMap = calendarList.stream().filter(i -> StrUtil.isNotBlank(i.getLineId())).collect(Collectors.groupingBy(CalendarSettingDeptViewDto::getLineId));
                }
            }
            List<KanbanMaintain> updateList = new ArrayList<>();
            for (KanbanMaintain kanbanMaintain : kanbanMaintains) {
                if (CollUtil.isNotEmpty(calendarMap) && calendarMap.containsKey(kanbanMaintain.getLineId())) {
                    List<CalendarSettingDeptViewDto> tmpCalendar = calendarMap.get(kanbanMaintain.getLineId());
                    kanbanMaintain.setWorkStartTime(tmpCalendar.get(0).getWorkStartTime());
                    kanbanMaintain.setWorkEndTime(tmpCalendar.get(0).getWorkEndTime());
                }
            }
            if (CollUtil.isNotEmpty(updateList)) {
                biz.updateBatchById(updateList);
            }
        }
    }

    /**
     * 导入看板数据
     *
     * @param file 文件
     * @author lifuhao
     * @date 2025/05/08 16:18:22
     */
    @Override
    public void importKanbanData(MultipartFile file) {
        InputStream inputStream;
        ImportParams params = new ImportParams();
        List<KanBanMaintainDataExportVo> kanBanMaintainDataExportVos = new ArrayList<>();
        try {
            inputStream = file.getInputStream();
            kanBanMaintainDataExportVos = ExcelImportUtil.importExcel(inputStream, KanBanMaintainDataExportVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("文件导入失败，文件错误");
        }
        if (CollUtil.isEmpty(kanBanMaintainDataExportVos)) {
            throw new CheckedException("导入数据为空，请查验");
        }

        // 业务要求 导入的时候组别不带“组”字样 后台要进行拼接“组”后在查询数据库
        kanBanMaintainDataExportVos.stream().filter(k -> StrUtil.isNotBlank(k.getDeptName())).forEach(k -> {
            if (!k.getDeptName().contains("组")){
                k.setDeptName(k.getDeptName() + "组");
            }
        });

        List<String> deptNameList = kanBanMaintainDataExportVos.stream().map(KanBanMaintainDataExportVo::getDeptName).filter(StrUtil::isNotBlank).distinct().toList();
        List<LocalDate> maintainDateList = kanBanMaintainDataExportVos.stream().map(KanBanMaintainDataExportVo::getMaintainDate).distinct().toList();
        if (CollUtil.isEmpty(deptNameList)){
            throw new CheckedException("没有找到对应的部门，请查验");
        }
        Map<String, List<KanbanMaintainDetail>> kanbanDetailMap = new HashMap<>();
        Map<String, List<AccountDeptViewDto>> accountDeptMap = new HashMap<>();
        List<AccountDeptViewDto> accountDeptViewDtos = accountDeptClient.queryListByLineId(AccountDeptQueryDto.builder().nameList(deptNameList).build());
        if (CollUtil.isEmpty(accountDeptViewDtos)){
            throw new ServiceException("组别查询不存在 请检查组别数据");
        }

        accountDeptMap = accountDeptViewDtos.stream().collect(Collectors.groupingBy(AccountDeptViewDto::getName));
        List<String> idList = accountDeptViewDtos.stream().map(AccountDeptViewDto::getId).toList();
        List<KanbanMaintainDetail> kanbanMaintainDetails = detailBiz.queryList(KanbanMaintainDetailQueryDto.builder().deptIdList(idList).maintainDateList(maintainDateList).build());
        if (CollUtil.isNotEmpty(kanbanMaintainDetails)){
            kanbanDetailMap = kanbanMaintainDetails.stream().collect(Collectors.groupingBy(s -> s.getDeptId() + "-" + s.getMaintainDate()));
        }

        List<KanbanMaintainDetail> updateList = new ArrayList<>();
        for (KanBanMaintainDataExportVo kanBanMaintainDataExportVo : kanBanMaintainDataExportVos) {
            String deptName = kanBanMaintainDataExportVo.getDeptName();
            if (accountDeptMap.containsKey(deptName)) {
                String deptId = accountDeptMap.get(deptName).get(0).getId();
                if (kanbanDetailMap.containsKey(deptId + "-" + kanBanMaintainDataExportVo.getMaintainDate())) {
                    for (KanbanMaintainDetail kanbanMaintainDetail : kanbanDetailMap.get(deptId + "-" + kanBanMaintainDataExportVo.getMaintainDate())) {
                        kanbanMaintainDetail.setActualArrivalsPersonnel(kanBanMaintainDataExportVo.getActualArrivalsPersonnel());
                        kanbanMaintainDetail.setArrivePersonnel(kanBanMaintainDataExportVo.getArrivePersonnel());
                        kanbanMaintainDetail.setEfficiencyPersonnel(kanBanMaintainDataExportVo.getEfficiencyPersonnel());
                        updateList.add(kanbanMaintainDetail);
                    }
                }
            }
        }

        if (CollUtil.isNotEmpty(updateList)){
            detailBiz.updateBatchById(updateList);
        }
    }
}
