package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.hanger.dto.add.YieldDayAddDto;
import com.cnatii.mom.common.hanger.dto.modify.YieldDayModifyDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.hanger.biz.YieldDayBiz;
import com.cnatii.mom.hanger.dao.YieldDayDao;
import com.cnatii.mom.hanger.entity.YieldDay;
import com.cnatii.mom.hanger.mapper.YieldDayMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 日产量汇总表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Service
public class YieldDayBizImpl extends ServiceImpl<YieldDayDao, YieldDay> implements YieldDayBiz {

    private static DateTimeFormatter DATE_TTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final YieldDayDao dao;

    @Autowired(required = false)
    public YieldDayBizImpl(YieldDayDao dao) {
        this.dao = dao;
    }


    /**
     * 新增日产量汇总表信息
     *
     * @param addYieldDayDto 新增日产量汇总表信息
     * @return 新增日产量汇总表信息
     */
    @Override
    public Boolean add(YieldDayAddDto addYieldDayDto) {
        YieldDay info = YieldDayMapper.INSTANCE.addDto2Entity(addYieldDayDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setUserPresentNum(StringUtils.defaultString(info.getUserPresentNum()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineCode(StringUtils.defaultString(info.getLineCode()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setStationId(StringUtils.defaultString(info.getStationId()));
        info.setStationCode(StringUtils.defaultString(info.getStationCode()));
        info.setStationName(StringUtils.defaultString(info.getStationName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
        info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
        info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
        info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增日产量汇总表信息
     *
     * @param addYieldDayDtoList 批量新增日产量汇总表信息
     * @return 批量新增日产量汇总表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<YieldDayAddDto> addYieldDayDtoList) {
        List<YieldDay> infoList = YieldDayMapper.INSTANCE.addDtoList2Entity(addYieldDayDtoList);

        int size = infoList.size();
        int count = 0;
        for (YieldDay info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserPresentNum(StringUtils.defaultString(info.getUserPresentNum()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineCode(StringUtils.defaultString(info.getLineCode()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setStationId(StringUtils.defaultString(info.getStationId()));
            info.setStationCode(StringUtils.defaultString(info.getStationCode()));
            info.setStationName(StringUtils.defaultString(info.getStationName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
            info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
            info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
            info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
            info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新日产量汇总表信息
     *
     * @param modifyYieldDayDto 更新日产量汇总表信息
     * @return 更新日产量汇总表信息
     */
    @Override
    public Boolean update(YieldDayModifyDto modifyYieldDayDto) {
        YieldDay info = YieldDayMapper.INSTANCE.modifyDto2Entity(modifyYieldDayDto);

        UpdateWrapper<YieldDay> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(YieldDay::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除日产量汇总表信息
     *
     * @param id 日产量汇总表Id
     * @return 删除日产量汇总表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YieldDay::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询日产量汇总表 信息
     *
     * @param queryYieldDayDto 查询日产量汇总表dto
     * @return 日产量汇总表 信息
     */
    @Override
    public YieldDay queryByModel(YieldDayQueryDto queryYieldDayDto) {
        QueryWrapper<YieldDay> queryWrapper = buildQueryWrapper(queryYieldDayDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据日产量汇总表ID查询日产量汇总表信息
     *
     * @param id 日产量汇总表ID
     * @return 根据日产量汇总表ID查询日产量汇总表信息
     */
    @Override
    public YieldDay queryById(String id) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YieldDay::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询日产量汇总表列表（不分页）
     *
     * @param queryYieldDayDto 查询日产量汇总表dto
     * @return 日产量汇总表列表
     */
    @Override
    public List<YieldDay> queryList(YieldDayQueryDto queryYieldDayDto) {
        // 1.处理前端时间组查询(如果为空默认查询当天)
        if (queryYieldDayDto.getIsDateSearch() != null && !queryYieldDayDto.getIsDateSearch()) {
            // 是否需要时间条件
        } else if (CollUtil.isNotEmpty(queryYieldDayDto.getDayDates())) {
            String startDayDate = queryYieldDayDto.getDayDates().get(0);
            String endDayDate = queryYieldDayDto.getDayDates().get(1);

            if (StrUtil.isNotBlank(startDayDate)) {
                queryYieldDayDto.setStartDayDate(LocalDate.parse(startDayDate, DATE_TTER));
            }

            if (StrUtil.isNotBlank(endDayDate)) {
                queryYieldDayDto.setEndDayDate(LocalDate.parse(endDayDate, DATE_TTER));
            }
        } else if (queryYieldDayDto.getStartDayDate() != null || queryYieldDayDto.getEndDayDate() != null) {
            queryYieldDayDto.setStartDayDate(queryYieldDayDto.getStartDayDate());
            queryYieldDayDto.setEndDayDate(queryYieldDayDto.getEndDayDate());
        } else if (CollUtil.isNotEmpty(queryYieldDayDto.getDayDateList())) {
            // 如果日期集合不为空，则查询这些日期条件的数据
        } else {
            queryYieldDayDto.setStartDayDate(LocalDate.now());
            queryYieldDayDto.setEndDayDate(LocalDate.now());
        }

        // 2、查询日产量汇总表列表信息
        return dao.selectList(buildQueryWrapper(queryYieldDayDto));
    }


    /**
     * 分页查询日产量汇总表列表
     *
     * @param queryYieldDayDto 查询日产量汇总表dto
     * @return 日产量汇总表列表
     */
    @Override
    public PageInfo<YieldDayViewDto> queryYieldDayPage(YieldDayQueryDto queryYieldDayDto) {
        if (queryYieldDayDto.getIndex() != null && queryYieldDayDto.getSize() != null) {
            PageHelper.startPage(queryYieldDayDto.getIndex(), queryYieldDayDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1.处理前端时间组查询(如果为空默认查询当天)
        if (CollUtil.isNotEmpty(queryYieldDayDto.getDayDates())) {
            String startDayDate = queryYieldDayDto.getDayDates().get(0);
            String endDayDate = queryYieldDayDto.getDayDates().get(1);

            if (StrUtil.isNotBlank(startDayDate)) {
                queryYieldDayDto.setStartDayDate(LocalDate.parse(startDayDate, DATE_TTER));
            }

            if (StrUtil.isNotBlank(endDayDate)) {
                queryYieldDayDto.setEndDayDate(LocalDate.parse(endDayDate, DATE_TTER));
            }
        } else {
            queryYieldDayDto.setStartDayDate(LocalDate.now());
            queryYieldDayDto.setEndDayDate(LocalDate.now());
        }

        // 2、查询日产量汇总表列表信息
        List<YieldDay> infoList = dao.selectList(buildQueryWrapper(queryYieldDayDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<YieldDay> srcPageInfo = new PageInfo<>(infoList);

        return YieldDayMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<YieldDay> queryLineListAudit(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        if (queryDto.getNeDayDate() != null) {
            queryWrapper.ne("day_date", queryDto.getNeDayDate());
        }
        if (queryDto.getDayDate() != null) {
            queryWrapper.eq("day_date", queryDto.getDayDate());
        }
//        if (queryDto.getSummaryStatus() != null){
//            queryWrapper.eq("summary_status", queryDto.getSummaryStatus());
//        }
        List<YieldDay> infoList = dao.selectList(queryWrapper);


        return infoList;
    }

    /**
     * 根据当前手机登录用户查询产线日产量 (不带分页)
     *
     * @param queryYieldDayDto
     * @return
     */
    @Override
    public List<YieldDay> queryLineList(YieldDayQueryDto queryYieldDayDto) {
        return this.getYieldDaysLine(queryYieldDayDto);
    }

    /**
     * 手机端分页查询站位明细日产量汇总表列表 (不带分页)
     *
     * @param queryYieldDayDto
     * @return
     */
    @Override
    public List<YieldDay> queryStationList(YieldDayQueryDto queryYieldDayDto) {
        return this.getYieldDaysStation(queryYieldDayDto);
    }

    /**
     * 根据当前手机登录用户查询产线日产量(带分页)
     *
     * @param queryYieldDayDto
     * @return
     */
    @Override
    public List<YieldDay> queryWrapperLineList(YieldDayQueryDto queryYieldDayDto) {
        if (queryYieldDayDto.getIndex() != null && queryYieldDayDto.getSize() != null) {
            PageHelper.startPage(queryYieldDayDto.getIndex(), queryYieldDayDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        List<YieldDay> infoList = getYieldDaysLine(queryYieldDayDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<YieldDay> srcPageInfo = new PageInfo<>(infoList);
        return srcPageInfo.getList();
    }

    /**
     * 手机端分页查询站位明细日产量汇总表列表(带分页)
     *
     * @param queryYieldDayDto
     * @return
     */
    @Override
    public List<YieldDay> queryWrapperStationList(YieldDayQueryDto queryYieldDayDto) {
        if (queryYieldDayDto.getIndex() != null && queryYieldDayDto.getSize() != null) {
            PageHelper.startPage(queryYieldDayDto.getIndex(), queryYieldDayDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        List<YieldDay> infoList = getYieldDaysStation(queryYieldDayDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<YieldDay> srcPageInfo = new PageInfo<>(infoList);
        return srcPageInfo.getList();
    }

    /**
     * 手机端分页查询站位明细日产量汇总表列表
     *
     * @param queryYieldDayDto
     * @return
     */
    private List<YieldDay> getYieldDaysStation(YieldDayQueryDto queryYieldDayDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();

        //产线数据校验
        if (StrUtil.isBlank(queryYieldDayDto.getLineId())
                || StrUtil.isBlank(queryYieldDayDto.getModelCode()) || StrUtil.isBlank(queryYieldDayDto.getArticleNo())
                || StrUtil.isBlankIfStr(queryYieldDayDto.getDayDate())) {
            return null;
        }

        //获取当前用户id
        if (StrUtil.isNotBlank(queryYieldDayDto.getUserId())) {
            queryWrapper.eq("user_id", queryYieldDayDto.getUserId());
        }

        queryWrapper.eq("line_id", queryYieldDayDto.getLineId());
        queryWrapper.eq("model_code", queryYieldDayDto.getModelCode());
        queryWrapper.eq("article_no", queryYieldDayDto.getArticleNo());
        queryWrapper.eq("day_date", queryYieldDayDto.getDayDate());

        if (StrUtil.isNotBlank(queryYieldDayDto.getColor())) {
            queryWrapper.eq("color", queryYieldDayDto.getColor());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getMeasures())) {
            queryWrapper.eq("measures", queryYieldDayDto.getMeasures());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getProcessLibName())) {
            queryWrapper.eq("process_lib_name", queryYieldDayDto.getProcessLibName());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getProcessLibCode())) {
            queryWrapper.eq("process_lib_code", queryYieldDayDto.getProcessLibCode());
        }

        queryWrapper.groupBy("station_code", "measures", "color", "process_lib_name", "process_lib_code");
        queryWrapper.select("station_code", "measures", "color", "process_lib_name", "process_lib_code", "sum(day_num) as day_num");

        return dao.selectList(queryWrapper);
    }

    /**
     * 根据当前手机登录用户查询产线日产量
     *
     * @param queryYieldDayDto
     * @return
     */
    private List<YieldDay> getYieldDaysLine(YieldDayQueryDto queryYieldDayDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();

        //获取当前用户id
        if (StrUtil.isNotBlank(queryYieldDayDto.getUserId())) {
            queryWrapper.eq("user_id", queryYieldDayDto.getUserId());
        }

        //货号
        if (StrUtil.isNotBlank(queryYieldDayDto.getArticleNo())) {
            queryWrapper.eq("article_no", queryYieldDayDto.getArticleNo());
        }

        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryYieldDayDto.getDayDates())) {
            List<String> dayDates = queryYieldDayDto.getDayDates();
            queryWrapper.between("day_date", LocalDate.parse(dayDates.get(0).toString(), DATE_TTER),
                    LocalDate.parse(dayDates.get(1).toString(), DATE_TTER));
        } else {
            //无时间区间 默认查询七天内
            queryWrapper.between("day_date", LocalDate.now().minusDays(7), LocalDate.now());
        }

        queryWrapper.groupBy("line_id", "line_name", "day_date", "model_code", "article_no", "user_id", "user_name");
        queryWrapper.select("line_id", "line_name", "day_date", "model_code", "article_no", "user_id", "user_name", "sum(day_num) as day_num");

        //执行结果查询
        return dao.selectList(queryWrapper);
    }

    /**
     * @describe 最近有组检产量的7天，包含今日
     * @author sxm
     * @date 2024/3/14 15:21
     **/
    @Override
    public List<LocalDate> queryLastYieldDay(String lineId) {
        return dao.queryLastYieldDay(lineId);
    }

    @Override
    public void updateDayNumPlusById(String id) {
        UpdateWrapper<YieldDay> wrapper = new UpdateWrapper<>();
        wrapper.eq("id", id);
        wrapper.setSql("day_num = day_num + 1, update_time = now()");
        dao.update(null, wrapper);
    }

    @Override
    public List<YieldDay> queryGroupList(String date) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        if (StringUtils.isNotEmpty(date)) {
            queryWrapper.eq("day_date", date);
        }

        List<String> goupList = new ArrayList<>(List.of("tenant_id", "model_id", "model_code",
                "article_no", "color", "process_lib_id", "process_lib_code", "process_lib_name",
                "line_id", "line_name", "user_id", "work_no", "user_name", "day_date", "measures"));
        List<String> list = new ArrayList<>(goupList);
        list.add("sum(day_num) as day_num");
        queryWrapper.select(list);
        queryWrapper.groupBy(goupList);
        return dao.selectList(queryWrapper);
    }

    @Override
    public PageInfo<YieldDayViewDto> queryProductionModelPage(YieldDayQueryDto yieldDayQueryDto) {
        PageHelper.startPage(yieldDayQueryDto.getIndex(), yieldDayQueryDto.getSize());
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("model_id", "MIN( line_code ) as line_code", "sum(day_num) day_num", "GROUP_CONCAT(DISTINCT line_name SEPARATOR '、') as line_name");
        queryWrapper.eq("process_lib_code", "J01");
        if (CollUtil.isNotEmpty(yieldDayQueryDto.getModelIdList())) {
            queryWrapper.in("model_id", yieldDayQueryDto.getModelIdList());
        }
        queryWrapper.groupBy("model_id");
        queryWrapper.orderByAsc("line_code");
        List<YieldDay> yieldDays = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(yieldDays)) {
            return null;
        }
        PageInfo<YieldDay> srcPageInfo = new PageInfo<>(yieldDays);
        return YieldDayMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<YieldDay> queryModelTransferEfficiency(YieldDayQueryDto queryYieldDayDto) {
        return dao.queryModelTransferEfficiency(queryYieldDayDto);
    }

    /**
     * 查询款式上线的最大天数和最小天数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryUploadDayList(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("process_lib_code", DefaultProcess.GROUP_CHECK.getCode());
        queryWrapper.eq("del_flag", 0);
        if (CollUtil.isNotEmpty(queryDto.getRankLineIdList())) {
            queryWrapper.in("rank_line_id", queryDto.getRankLineIdList());
        }
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("line_id", queryDto.getLineIdList());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelCodeList())) {
            queryWrapper.in("model_code", queryDto.getModelCodeList());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }
        return dao.queryUploadDayList(queryWrapper);
    }

    /**
     * 根据款式查询不同的报工数据
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> querySumCountByModelId(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        if (queryDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getStartDayDate());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.like("model_code", queryDto.getModelCode());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelIdList())){
            queryWrapper.in("model_id", queryDto.getModelIdList());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelCodeList())){
            queryWrapper.in("model_code", queryDto.getModelCodeList());
        }

        return dao.querySumCountByModelId(queryWrapper);
    }

    /**
     * 按天查询每日产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryDayNumByDay(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("day_date", "sum(day_num) day_num");
        queryWrapper.eq("process_lib_code", DefaultProcess.GROUP_CHECK.getCode());
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("rank_line_id", queryDto.getLineIdList());
        }
        if (queryDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getStartDayDate());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }
        if (CollUtil.isNotEmpty(queryDto.getDayDateList())) {
            queryWrapper.in("day_date", queryDto.getDayDateList());
        }
        if (StrUtil.isNotBlank(queryDto.getEqProcessLibCode())) {
            queryWrapper.eq("process_lib_code", queryDto.getEqProcessLibCode());
        }
        queryWrapper.groupBy("day_date");
        List<YieldDay> yieldDays = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(yieldDays)) {
            return null;
        }
        return YieldDayMapper.INSTANCE.entityList2ViewDtoList(yieldDays);
    }

    /**
     * 按天查询每日产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryDayNumAndModelByDay(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("rank_line_id as line_id", "model_id", "model_code", "day_date", "sum(day_num) day_num");
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("rank_line_id", queryDto.getLineIdList());
        }
        if (StrUtil.isNotEmpty(queryDto.getLineId())) {
            queryWrapper.eq("rank_line_id", queryDto.getLineId());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelCodeList())) {
            queryWrapper.in("model_code", queryDto.getModelCodeList());
        }
        if (queryDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getStartDayDate());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }
        if (StrUtil.isNotBlank(queryDto.getEqProcessLibCode())) {
            queryWrapper.eq("process_lib_code", queryDto.getEqProcessLibCode());
        }
        if (StrUtil.isNotBlank(queryDto.getEqModelCode())) {
            queryWrapper.eq("model_code", queryDto.getEqModelCode());
        }
        queryWrapper.groupBy("rank_line_id", "model_id", "model_code", "day_date");
        List<YieldDay> yieldDays = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(yieldDays)) {
            return null;
        }
        return YieldDayMapper.INSTANCE.entityList2ViewDtoList(yieldDays);
    }

    /**
     * 查询月份按月份查询总投入和总产出
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public YieldDayViewDto queryMonthPushAndProduct(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("rank_line_id", queryDto.getLineIdList());
        }
        if (queryDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getStartDayDate());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }
        return dao.queryMonthPushAndProduct(queryWrapper);
    }

    /**
     * 查询产量合计
     *
     * @param queryDto 查询dto
     * @return {@link Integer }
     */
    @Override
    public Integer querySumDayNum(YieldDayQueryDto queryDto) {
        return dao.querySumDayNum(buildQueryWrapper(queryDto));
    }

    /**
     * 查询第一个报工时间列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryFirstReportDate(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("rank_line_id , article_no , MIN(day_date) as day_date");
        queryWrapper.isNotNull("rank_line_id");
        if (StrUtil.isNotBlank(queryDto.getProcessLibCode())) {
            queryWrapper.eq("process_lib_code", queryDto.getProcessLibCode());
        }
        queryWrapper.groupBy("rank_line_id , article_no");
        List<YieldDay> yieldDays = dao.selectList(queryWrapper);
        return YieldDayMapper.INSTANCE.entityList2ViewDtoList(yieldDays);
    }

    /**
     * 查询各个产线的投入和产出
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryPushAndProductByLine(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("rank_line_id", queryDto.getLineIdList());
        }
        if (queryDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getStartDayDate());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }
        return dao.queryPushAndProductByLine(queryWrapper);
    }


    /**
     * 查询各个产线的投入和产出 产线 款
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryPushAndDayNumByLine(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("rank_line_id", queryDto.getLineIdList());
        }
        if (queryDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getStartDayDate());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }
        return dao.queryPushAndDayNumByLine(queryWrapper);
    }

    /**
     * 通过用户维度查询各工序的产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDay }>
     */
    @Override
    public List<YieldDay> querySumCountByUserId(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        queryWrapper.select(" article_no, user_id, process_lib_code, process_lib_id, process_lib_name, sum(day_num) as day_num ");
        if (queryDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getStartDayDate());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }
        if (CollUtil.isNotEmpty(queryDto.getUserIdList())) {
            queryWrapper.in("user_id", queryDto.getUserIdList());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelIdList())) {
            queryWrapper.in("model_id", queryDto.getModelIdList());
        }
        queryWrapper.groupBy(" article_no, user_id, process_lib_code, process_lib_id, process_lib_name ");
        return dao.selectList(queryWrapper);
    }

    /**
     * 通过款号和产线主键分组获取产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDay }>
     */
    @Override
    public List<YieldDay> querySumCountByModelCodeAndLineId(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("rank_line_id as line_id", "model_code", "sum(day_num) day_num");
        queryWrapper.eq("process_lib_code", DefaultProcess.GROUP_CHECK.getCode());
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("rank_line_id", queryDto.getLineIdList());
        }
        if (StrUtil.isNotBlank(queryDto.getEqModelCode())) {
            queryWrapper.eq("model_code", queryDto.getEqModelCode());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelCodeList())) {
            queryWrapper.in("model_code", queryDto.getModelCodeList());
        }
        if (queryDto.getDayDate() != null) {
            queryWrapper.eq("day_date", queryDto.getDayDate());
        }
        if (queryDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getStartDayDate());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }
        if (StrUtil.isNotBlank(queryDto.getEqProcessLibCode())) {
            queryWrapper.eq("process_lib_code", queryDto.getEqProcessLibCode());
        }
        queryWrapper.groupBy("rank_line_id", "model_code");
        return dao.selectList(queryWrapper);
    }

    /**
     * 按照尺码查询产量及刮片数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryDayNumBySize(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("model_id", queryDto.getModelId());
        }
        return dao.queryDayNumBySize(queryWrapper);
    }

    @Override
    public List<YieldDayViewDto> queryDailyProductionList(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.eq("y.model_code", queryDto.getModelCode());
        }
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("y.line_id", queryDto.getLineIdList());
        }
        if (queryDto.getDayDate() != null) {
            queryWrapper.eq("y.day_date", queryDto.getDayDate());
        }
        if (StrUtil.isNotBlank(queryDto.getProcessLibCode())) {
            queryWrapper.eq("y.process_lib_code", queryDto.getProcessLibCode());
        }
        return dao.queryDailyProductionList(queryWrapper);
    }

    @Override
    public List<YieldDay> querySumCountByModelIdAndLineId(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("rank_line_id as line_id", "model_id", "sum(day_num) day_num");
        queryWrapper.eq("process_lib_code", DefaultProcess.GROUP_CHECK.getCode());
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("rank_line_id", queryDto.getLineIdList());
        }
        if (StrUtil.isNotBlank(queryDto.getEqModelCode())) {
            queryWrapper.eq("model_id", queryDto.getModelId());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelCodeList())) {
            queryWrapper.in("model_id", queryDto.getModelIdList());
        }
        if (queryDto.getDayDate() != null) {
            queryWrapper.eq("day_date", queryDto.getDayDate());
        }
        if (queryDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getStartDayDate());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }
        if (StrUtil.isNotBlank(queryDto.getEqProcessLibCode())) {
            queryWrapper.eq("process_lib_code", queryDto.getEqProcessLibCode());
        }
        queryWrapper.groupBy("rank_line_id", "model_id");
        return dao.selectList(queryWrapper);
    }

    /**
     * 日产量统计报表查询累计产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryAllDayNumList(YieldDayQueryDto queryDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("line_id , model_code , sum(day_num) as day_num");
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("line_id", queryDto.getLineIdList());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelCodeList())) {
            queryWrapper.in("model_code", queryDto.getModelCodeList());
        }
        queryWrapper.groupBy("line_id , model_code");
        List<YieldDay> yieldDays = dao.selectList(queryWrapper);
        return YieldDayMapper.INSTANCE.entityList2ViewDtoList(yieldDays);
    }

    /**
     * 日产量统计报表查询累计参数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryAvgDayNumHasUser(YieldDayQueryDto queryDto) {
        if (CollUtil.isNotEmpty(queryDto.getDayDates())) {
            String startDayDate = queryDto.getDayDates().get(0);
            String endDayDate = queryDto.getDayDates().get(1);

            if (StrUtil.isNotBlank(startDayDate)) {
                queryDto.setStartDayDate(LocalDate.parse(startDayDate, DATE_TTER));
            }

            if (StrUtil.isNotBlank(endDayDate)) {
                queryDto.setEndDayDate(LocalDate.parse(endDayDate, DATE_TTER));
            }
        }
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("line_id", queryDto.getLineIdList());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelCodeList())) {
            queryWrapper.in("model_code", queryDto.getModelCodeList());
        }
        if (queryDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getStartDayDate());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }
        return dao.queryAvgDayNumHasUser(queryWrapper);
    }

    /**
     * 组装查询日产量汇总表条件信息
     *
     * @param queryYieldDayDto 查询日产量汇总表dto
     * @return 查询日产量汇总表条件
     */
    private QueryWrapper<YieldDay> buildQueryWrapper(YieldDayQueryDto queryYieldDayDto) {
        QueryWrapper<YieldDay> queryWrapper = new QueryWrapper<>();

        //查询指定字段
        extracted(queryYieldDayDto, queryWrapper);

        if (StrUtil.isNotBlank(queryYieldDayDto.getLineCode())) {
            queryWrapper.like("line_code", queryYieldDayDto.getLineCode());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqLineCode())) {
            queryWrapper.eq("line_code", queryYieldDayDto.getEqLineCode());
        }

        extracted1(queryYieldDayDto, queryWrapper);

        if (StrUtil.isNotBlank(queryYieldDayDto.getArticleNo())) {
            queryWrapper.like("article_no", queryYieldDayDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryYieldDayDto.getEqArticleNo());
        }
        if (CollUtil.isNotEmpty(queryYieldDayDto.getArticleNoList())) {
            queryWrapper.in("article_no", queryYieldDayDto.getArticleNoList());
        }

        extracted2(queryYieldDayDto, queryWrapper);

        if (StrUtil.isNotBlank(queryYieldDayDto.getProcessLibCode())) {
            queryWrapper.like("process_lib_code", queryYieldDayDto.getProcessLibCode());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqProcessLibCode())) {
            queryWrapper.eq("process_lib_code", queryYieldDayDto.getEqProcessLibCode());
        }
        if (CollUtil.isNotEmpty(queryYieldDayDto.getProcessLibCodeList())) {
            queryWrapper.in("process_lib_code", queryYieldDayDto.getProcessLibCodeList());
        }
        if (CollUtil.isNotEmpty(queryYieldDayDto.getNeProcessLibCodeList())) {
            queryWrapper.notIn("process_lib_code", queryYieldDayDto.getNeProcessLibCodeList());
        }
        extracted3(queryYieldDayDto, queryWrapper);

        extracted4(queryYieldDayDto, queryWrapper);

        //因为下面分组原因，这边排序就按照状态排序了
        extracted5(queryYieldDayDto, queryWrapper);

        return queryWrapper;
    }

    private void extracted5(YieldDayQueryDto queryYieldDayDto, QueryWrapper<YieldDay> queryWrapper) {
        if (queryYieldDayDto.getSortStatus() == null || queryYieldDayDto.getSortStatus()) {
            if (StrUtil.isBlank(queryYieldDayDto.getSortColumn())) {
                queryWrapper.orderByDesc("create_time");
            } else {
                List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryYieldDayDto.getSortColumn());
                if (CollUtil.isNotEmpty(commonSortDtoList)) {
                    for (CommonSortDto sortDto : commonSortDtoList) {
                        queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                    }
                }
            }
        }

        //分组
        if (CollUtil.isNotEmpty(queryYieldDayDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryYieldDayDto.getGroupByColumns());
        }
    }

    private void extracted4(YieldDayQueryDto queryYieldDayDto, QueryWrapper<YieldDay> queryWrapper) {
        if (StrUtil.isNotBlank(queryYieldDayDto.getUpdateName())) {
            queryWrapper.like("update_name", queryYieldDayDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryYieldDayDto.getEqUpdateName());
        }


        if (queryYieldDayDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryYieldDayDto.getUpdateTime());
        }


        if (queryYieldDayDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryYieldDayDto.getDelFlag());
        }

        if (queryYieldDayDto.getDayDate() != null) {
            queryWrapper.eq("day_date", queryYieldDayDto.getStartDayDate());
        }

        if (CollUtil.isNotEmpty(queryYieldDayDto.getDayDateList())) {
            queryWrapper.in("day_date", queryYieldDayDto.getDayDateList());
        }

        if (queryYieldDayDto.getNeDayDate() != null) {
            queryWrapper.ne("day_date", queryYieldDayDto.getNeDayDate());
        }

        if (queryYieldDayDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryYieldDayDto.getStartDayDate());
        }
        if (queryYieldDayDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryYieldDayDto.getEndDayDate());
        }
    }

    private void extracted3(YieldDayQueryDto queryYieldDayDto, QueryWrapper<YieldDay> queryWrapper) {
        if (StrUtil.isNotBlank(queryYieldDayDto.getProcessLibName())) {
            queryWrapper.like("process_lib_name", queryYieldDayDto.getProcessLibName());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqProcessLibName())) {
            queryWrapper.eq("process_lib_name", queryYieldDayDto.getEqProcessLibName());
        }
        if (CollUtil.isNotEmpty(queryYieldDayDto.getProcessLibNameList())) {
            queryWrapper.in("process_lib_name", queryYieldDayDto.getProcessLibNameList());
        }

        if (queryYieldDayDto.getDayNum() != null) {
            queryWrapper.eq("day_num", queryYieldDayDto.getDayNum());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getRankId())) {
            queryWrapper.eq("rank_id", queryYieldDayDto.getRankId());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getCreator())) {
            queryWrapper.like("creator", queryYieldDayDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqCreator())) {
            queryWrapper.eq("creator", queryYieldDayDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryYieldDayDto.getCreateName())) {
            queryWrapper.like("create_name", queryYieldDayDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryYieldDayDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryYieldDayDto.getUpdater())) {
            queryWrapper.like("updater", queryYieldDayDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryYieldDayDto.getEqUpdater());
        }
    }

    private void extracted2(YieldDayQueryDto queryYieldDayDto, QueryWrapper<YieldDay> queryWrapper) {
        if (StrUtil.isNotBlank(queryYieldDayDto.getColor())) {
            queryWrapper.like("color", queryYieldDayDto.getColor());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqColor())) {
            queryWrapper.eq("color", queryYieldDayDto.getEqColor());
        }


        if (StrUtil.isNotBlank(queryYieldDayDto.getMeasures())) {
            queryWrapper.like("measures", queryYieldDayDto.getMeasures());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqMeasures())) {
            queryWrapper.eq("measures", queryYieldDayDto.getEqMeasures());
        }
        if (CollUtil.isNotEmpty(queryYieldDayDto.getMeasuresList())) {
            queryWrapper.in("measures", queryYieldDayDto.getMeasuresList());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getModelPartId())) {
            queryWrapper.eq("model_part_id", queryYieldDayDto.getModelPartId());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getModelPartCode())) {
            queryWrapper.like("model_part_code", queryYieldDayDto.getModelPartCode());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqModelPartCode())) {
            queryWrapper.eq("model_part_code", queryYieldDayDto.getEqModelPartCode());
        }


        if (StrUtil.isNotBlank(queryYieldDayDto.getModelPartName())) {
            queryWrapper.like("model_part_name", queryYieldDayDto.getModelPartName());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqModelPartName())) {
            queryWrapper.eq("model_part_name", queryYieldDayDto.getEqModelPartName());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getProcessLibId())) {
            queryWrapper.eq("process_lib_id", queryYieldDayDto.getProcessLibId());
        }
    }

    private void extracted1(YieldDayQueryDto queryYieldDayDto, QueryWrapper<YieldDay> queryWrapper) {
        if (StrUtil.isNotBlank(queryYieldDayDto.getLineName())) {
            queryWrapper.like("line_name", queryYieldDayDto.getLineName());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqLineName())) {
            queryWrapper.eq("line_name", queryYieldDayDto.getEqLineName());
        }


        if (StrUtil.isNotBlank(queryYieldDayDto.getStationId())) {
            queryWrapper.eq("station_id", queryYieldDayDto.getStationId());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getStationCode())) {
            queryWrapper.like("station_code", queryYieldDayDto.getStationCode());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqStationCode())) {
            queryWrapper.eq("station_code", queryYieldDayDto.getEqStationCode());
        }


        if (StrUtil.isNotBlank(queryYieldDayDto.getStationName())) {
            queryWrapper.like("station_name", queryYieldDayDto.getStationName());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqStationName())) {
            queryWrapper.eq("station_name", queryYieldDayDto.getEqStationName());
        }


        if (StrUtil.isNotBlank(queryYieldDayDto.getModelId())) {
            queryWrapper.eq("model_id", queryYieldDayDto.getModelId());
        }
        if (CollUtil.isNotEmpty(queryYieldDayDto.getModelIdList())) {
            queryWrapper.in("model_id", queryYieldDayDto.getModelIdList());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getModelCode())) {
            queryWrapper.like("model_code", queryYieldDayDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqModelCode())) {
            queryWrapper.eq("model_code", queryYieldDayDto.getEqModelCode());
        }
        if (CollUtil.isNotEmpty(queryYieldDayDto.getModelCodeList())) {
            queryWrapper.in("model_code", queryYieldDayDto.getModelCodeList());
        }
    }

    private void extracted(YieldDayQueryDto queryYieldDayDto, QueryWrapper<YieldDay> queryWrapper) {
        if (CollUtil.isNotEmpty(queryYieldDayDto.getSelectColumns())) {
            queryWrapper.select(queryYieldDayDto.getSelectColumns());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getId())) {
            queryWrapper.eq("id", queryYieldDayDto.getId());
        }

        if (CollUtil.isNotEmpty(queryYieldDayDto.getIdList())) {
            queryWrapper.in("id", queryYieldDayDto.getIdList());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryYieldDayDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getRankLineId())) {
            queryWrapper.eq("rank_line_id", queryYieldDayDto.getRankLineId());
        }
        if (CollUtil.isNotEmpty(queryYieldDayDto.getRankLineIdList())) {
            queryWrapper.in("rank_line_id", queryYieldDayDto.getRankLineIdList());
        }


        if (StrUtil.isNotBlank(queryYieldDayDto.getUserId())) {
            queryWrapper.eq("user_id", queryYieldDayDto.getUserId());
        }
        if (CollUtil.isNotEmpty(queryYieldDayDto.getUserIdList())) {
            queryWrapper.in("user_id", queryYieldDayDto.getUserIdList());
        }

        if (StrUtil.isNotBlank(queryYieldDayDto.getUserPresentNum())) {
            queryWrapper.like("user_present_num", queryYieldDayDto.getUserPresentNum());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqUserPresentNum())) {
            queryWrapper.eq("user_present_num", queryYieldDayDto.getEqUserPresentNum());
        }


        if (StrUtil.isNotBlank(queryYieldDayDto.getUserName())) {
            queryWrapper.like("user_name", queryYieldDayDto.getUserName());
        }
        if (StrUtil.isNotBlank(queryYieldDayDto.getEqUserName())) {
            queryWrapper.eq("user_name", queryYieldDayDto.getEqUserName());
        }


        if (StrUtil.isNotBlank(queryYieldDayDto.getLineId())) {
            queryWrapper.eq("line_id", queryYieldDayDto.getLineId());
        }
        if (CollUtil.isNotEmpty(queryYieldDayDto.getLineIdList())) {
            queryWrapper.in("line_id", queryYieldDayDto.getLineIdList());
        }
    }
}
