package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataProcessLibClient;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.hanger.YieldApproveReportType;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.report.dto.add.YieldApproveAddDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.report.biz.YieldApproveBiz;
import com.cnatii.mom.report.dao.YieldApproveDao;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.mapper.YieldApproveMapper;
import com.cnatii.mom.report.service.BasicInfoConfigService;
import com.cnatii.mom.report.vo.output.YieldApproveSummaryReportVo;
import com.cnatii.mom.report.vo.query.YieldApproveSummaryReportQueryVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * <p>
 * 吊挂产量上报表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Service
public class YieldApproveBizImpl extends ServiceImpl<YieldApproveDao, YieldApprove> implements YieldApproveBiz {

    private static DateTimeFormatter DATE_TTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final YieldApproveDao dao;
    @Resource
    private BasicInfoConfigService basicInfoConfigService;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private DataProcessLibClient processLibClient;

    @Autowired(required = false)
    public YieldApproveBizImpl(YieldApproveDao dao) {
        this.dao = dao;
    }


    /**
     * 批量新增吊挂产量上报表信息
     *
     * @param addYieldApproveDtoList 批量新增吊挂产量上报表信息
     * @return 批量新增吊挂产量上报表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<YieldApproveAddDto> addYieldApproveDtoList) {
        List<YieldApprove> infoList = initAddList(addYieldApproveDtoList);
        VOUtil.fillCreateList(infoList);
        saveBatch(infoList);
        return true;
    }

    private List<YieldApprove> initAddList(List<YieldApproveAddDto> addYieldApproveDtoList) {
        List<YieldApprove> infoList = YieldApproveMapper.INSTANCE.addDtoList2Entity(addYieldApproveDtoList);
        for (YieldApprove info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
            info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
            info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineCode(StringUtils.defaultString(info.getLineCode()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setRenderUserId(StringUtils.defaultString(info.getRenderUserId()));
            info.setRenderUserName(StringUtils.defaultString(info.getRenderUserName()));
            info.setApproveUserId(StringUtils.defaultString(info.getApproveUserId()));
            info.setApproveUserName(StringUtils.defaultString(info.getApproveUserName()));
            info.setPresentNum(info.getPresentNum() == null ? info.getDayNum() : info.getPresentNum());
            info.setBillDate(info.getBillDate() == null ? info.getPresentDate() : info.getBillDate());
        }
        try {
            //初始化账单日期
            basicInfoConfigService.initBillData(infoList);
            //货号变更
            basicInfoConfigService.handArticleNoChange(infoList);
        } catch (Exception e) {
            log.error("批量新增吊挂产量上报表信息异常", e);
        }
        return infoList;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAddBySpecial(List<YieldApproveAddDto> addYieldApproveDtoList) {
        List<YieldApprove> infoList = initAddList(addYieldApproveDtoList);
        VOUtil.fillCreateListSpecial(infoList);
        saveBatch(infoList);
        return true;
    }


    /**
     * 删除吊挂产量上报表信息
     *
     * @param id 吊挂产量上报表Id
     * @return 删除吊挂产量上报表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<YieldApprove> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YieldApprove::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂产量上报表 信息
     *
     * @param queryYieldApproveDto 查询吊挂产量上报表dto
     * @return 吊挂产量上报表 信息
     */
    @Override
    public YieldApprove queryByModel(YieldApproveQueryDto queryYieldApproveDto) {
        QueryWrapper<YieldApprove> queryWrapper = buildQueryWrapper(queryYieldApproveDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂产量上报表ID查询吊挂产量上报表信息
     *
     * @param id 吊挂产量上报表ID
     * @return 根据吊挂产量上报表ID查询吊挂产量上报表信息
     */
    @Override
    public YieldApprove queryById(String id) {
        QueryWrapper<YieldApprove> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YieldApprove::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂产量上报表列表（不分页）
     *
     * @param queryYieldApproveDto 查询吊挂产量上报表dto
     * @return 吊挂产量上报表列表
     */
    @Override
    public List<YieldApprove> queryList(YieldApproveQueryDto queryYieldApproveDto) {

        // 1、查询吊挂产量上报表列表信息
        return dao.selectList(buildQueryWrapper(queryYieldApproveDto));
    }


    /**
     * 分页查询吊挂产量上报表列表
     *
     * @param queryYieldApproveDto 查询吊挂产量上报表dto
     * @return 吊挂产量上报表列表
     */
    @Override
    public PageInfo<YieldApproveViewDto> queryYieldApprovePage(YieldApproveQueryDto queryYieldApproveDto) {
        if (queryYieldApproveDto.getIndex() != null && queryYieldApproveDto.getSize() != null) {
            PageHelper.startPage(queryYieldApproveDto.getIndex(), queryYieldApproveDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂产量上报表列表信息
        List<YieldApprove> infoList = dao.selectList(buildQueryWrapper(queryYieldApproveDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<YieldApprove> srcPageInfo = new PageInfo<>(infoList);

        return YieldApproveMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     *  吊挂产量上报汇总查询
     *
     * @param queryYieldApproveDto 查询吊挂产量上报表dto
     * @return {@link List }<{@link YieldApproveSummaryReportVo }>
     */
    @Override
    public List<YieldApproveSummaryReportVo> querySummaryReport(YieldApproveSummaryReportQueryVo queryYieldApproveDto) {
        if (CollUtil.isEmpty(queryYieldApproveDto.getPresentDates())) {
            throw new ServiceException("查询日期不能为空");
        }
        String startDayDate = queryYieldApproveDto.getPresentDates().get(0);
        String endDayDate = queryYieldApproveDto.getPresentDates().get(1);

        if (StrUtil.isNotBlank(startDayDate)) {
            queryYieldApproveDto.setStartPresentDate(LocalDate.parse(startDayDate, DATE_TTER));
        }

        if (StrUtil.isNotBlank(endDayDate)) {
            queryYieldApproveDto.setEndPresentDate(LocalDate.parse(endDayDate, DATE_TTER));
        }
        return dao.querySummaryReport(queryYieldApproveDto);
    }

    /**
     *  分页查询吊挂产量上报汇总查询
     *
     * @param queryYieldApproveDto 查询吊挂产量上报表dto
     * @return {@link PageInfo }<{@link YieldApproveSummaryReportVo }>
     */
    @Override
    public PageInfo<YieldApproveSummaryReportVo> querySummaryReportPage(YieldApproveSummaryReportQueryVo queryYieldApproveDto) {
        if (queryYieldApproveDto.getIndex() != null && queryYieldApproveDto.getSize() != null) {
            PageHelper.startPage(queryYieldApproveDto.getIndex(), queryYieldApproveDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        if (CollUtil.isEmpty(queryYieldApproveDto.getPresentDates())) {
            throw new ServiceException("查询日期不能为空");
        }

        if (CollUtil.isEmpty(queryYieldApproveDto.getPresentDates())) {
            throw new ServiceException("查询日期不能为空");
        }
        String startDayDate = queryYieldApproveDto.getPresentDates().get(0);
        String endDayDate = queryYieldApproveDto.getPresentDates().get(1);

        if (StrUtil.isNotBlank(startDayDate)) {
            queryYieldApproveDto.setStartPresentDate(LocalDate.parse(startDayDate, DATE_TTER));
        }

        if (StrUtil.isNotBlank(endDayDate)) {
            queryYieldApproveDto.setEndPresentDate(LocalDate.parse(endDayDate, DATE_TTER));
        }
        List<YieldApproveSummaryReportVo> reportVos = dao.querySummaryReport(queryYieldApproveDto);

        return new PageInfo<>(reportVos);
    }

    /**
     * 根据款式ID查询每个款的报工汇总
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldApproveViewDto }>
     */
    @Override
    public PageInfo<YieldApproveViewDto> querySumByModelId(YieldApproveQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        if (CollUtil.isNotEmpty(queryDto.getPresentDates())) {
            queryDto.setStartPresentDate(LocalDateTimeUtil.parseDate(queryDto.getPresentDates().get(0), "yyyy-MM-dd"));
            queryDto.setEndPresentDate(LocalDateTimeUtil.parseDate(queryDto.getPresentDates().get(1), "yyyy-MM-dd"));
        }
        if (CollUtil.isNotEmpty(queryDto.getBillDates())) {
            queryDto.setStartBillDate(LocalDateTimeUtil.parseDate(queryDto.getBillDates().get(0), "yyyy-MM-dd"));
            queryDto.setEndBillDate(LocalDateTimeUtil.parseDate(queryDto.getBillDates().get(1), "yyyy-MM-dd"));
        }

        QueryWrapper<YieldApprove> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("model_code, line_name,sum(day_num) AS dayNum,sum(present_num) AS presentNum");
        if (queryDto.getStartPresentDate() != null) {
            queryWrapper.ge("present_date", queryDto.getStartPresentDate());
        }
        if (queryDto.getEndPresentDate() != null) {
            queryWrapper.le("present_date", queryDto.getEndPresentDate());
        }
        if (queryDto.getStartBillDate() != null) {
            queryWrapper.ge("bill_date", queryDto.getStartBillDate());
        }
        if (queryDto.getEndBillDate() != null) {
            queryWrapper.le("bill_date", queryDto.getEndBillDate());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.like("model_code", queryDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryDto.getUserId())) {
            queryWrapper.eq("user_id", queryDto.getUserId());
        }
        if (queryDto.getApproveStatus() != null) {
            queryWrapper.eq("approve_status", queryDto.getApproveStatus());
        }
        queryWrapper.groupBy("model_code, line_name");
        List<YieldApprove> yieldApproves = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(yieldApproves)) {
            return null;
        }
        PageInfo<YieldApprove> srcPageInfo = new PageInfo<>(yieldApproves);
        return YieldApproveMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 按流程代码查询总和
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldApproveViewDto }>
     */
    @Override
    public List<YieldApproveViewDto> querySumByProcessCode(YieldApproveQueryDto queryDto) {
        QueryWrapper<YieldApprove> queryWrapper = new QueryWrapper<>();
        queryWrapper.select(" model_code, article_no ,user_id, process_lib_code, process_lib_name,  " +
                "sum( day_num ) AS dayNum, sum( present_num ) AS presentNum ");
        if (queryDto.getStartPresentDate() != null) {
            queryWrapper.ge("present_date", queryDto.getStartPresentDate());
        }
        if (queryDto.getEndPresentDate() != null) {
            queryWrapper.le("present_date", queryDto.getEndPresentDate());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.like("model_code", queryDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryDto.getUserId())) {
            queryWrapper.eq("user_id", queryDto.getUserId());
        }
        if (queryDto.getApproveStatus() != null) {
            queryWrapper.eq("approve_status", queryDto.getApproveStatus());
        }
        queryWrapper.groupBy(" model_code, article_no ,user_id, process_lib_code, process_lib_name ");
        List<YieldApprove> yieldApproves = dao.selectList(queryWrapper);
        return YieldApproveMapper.INSTANCE.entityList2ViewDtoList(yieldApproves);
    }

    /**
     * 查询没有报工的顺序号
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link Integer }>
     */
    @Override
    public List<YieldApprove> queryNotReportNextId(YieldApproveQueryDto queryDto) {
        QueryWrapper<YieldApprove> queryWrapper = new QueryWrapper<>();
        queryWrapper.select(" distinct print_next_id  ");
        queryWrapper.eq("report_type", YieldApproveReportType.OFF_LINE.getCode());
        queryWrapper.eq("del_flag", Boolean.FALSE);
        queryWrapper.eq("approve_status", YieldApproveStatus.INIT.getCode());
        queryWrapper.isNotNull("print_next_id");
        if (StrUtil.isNotBlank(queryDto.getArticleNo())) {
            queryWrapper.eq("article_no", queryDto.getArticleNo());
        }
        return dao.selectList(queryWrapper);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryYieldApproveDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<YieldApprove> buildQueryWrapper(YieldApproveQueryDto queryYieldApproveDto) {
//        initModelQuery(queryYieldApproveDto);
//        initProcessLibQuery(queryYieldApproveDto);
        QueryWrapper<YieldApprove> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryYieldApproveDto);

        if (StrUtil.isBlank(queryYieldApproveDto.getSortColumn())) {
            queryWrapper.orderByAsc("present_date", "article_no", "process_lib_code", "user_work_code");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryYieldApproveDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void initModelQuery(YieldApproveQueryDto queryYieldApproveDto) {
        if (StringUtils.isNotBlank(queryYieldApproveDto.getModelCode())) {
            List<String> modelIdList = productModelClient.queryIdList(ModelQueryDto.builder()
                    .likeModelCode(queryYieldApproveDto.getModelCode())
                    .build());
            if (CollUtil.isEmpty(modelIdList)) {
                throw new ServiceException("查询的款号不存在");
            }
            queryYieldApproveDto.setModelIdList(modelIdList);
        }
    }

    private void initProcessLibQuery(YieldApproveQueryDto queryYieldApproveDto) {
        if (StringUtils.isNotBlank(queryYieldApproveDto.getLikeProcessLibName())
                || StringUtils.isNotBlank(queryYieldApproveDto.getEqProcessLibName())
                || StringUtils.isNotBlank(queryYieldApproveDto.getProcessLibCode())
                || StringUtils.isNotBlank(queryYieldApproveDto.getEqProcessLibCode())) {
            List<String> processLibIdList = processLibClient.queryIdList(DataProcessLibQueryDto.builder()
                    .likeCode(queryYieldApproveDto.getProcessLibCode())
                    .code(queryYieldApproveDto.getEqProcessLibCode())
                    .processName(queryYieldApproveDto.getLikeProcessLibName())
                    .eqProcessName(queryYieldApproveDto.getEqProcessLibName())
                    .build());
            if (CollUtil.isEmpty(processLibIdList)) {
                throw new ServiceException("查询的工序不存在");
            }
            queryYieldApproveDto.setProcessLibIdList(processLibIdList);
        }
    }

}
