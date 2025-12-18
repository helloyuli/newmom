package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataProcessLibClient;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.dto.add.OverhaulStatisticsAddDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulStatisticsQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulStatisticsViewDto;
import com.cnatii.mom.hanger.biz.LineBiz;
import com.cnatii.mom.hanger.biz.OverhaulStatisticsBiz;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.entity.OverhaulStatistics;
import com.cnatii.mom.hanger.service.OverhaulStatisticsService;
import com.cnatii.mom.hanger.vo.poi.EasyPoiOverhaulStatistics;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * <p>
 * 吊挂返修处理统计表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-19
 */
@Service
public class OverhaulStatisticsServiceImpl implements OverhaulStatisticsService {

    @Resource
    private OverhaulStatisticsBiz overhaulStatisticsBiz;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private DataProcessLibClient dataProcessLibClient;

    /**
     * 新增记录
     *
     * @param addDto 添加dto
     */
    @Override
    public void create(OverhaulStatisticsAddDto addDto) {
        if (addDto.getHandleOverhaulNum() == null) {
            throw new CheckedException("处理次数不能为空");
        }
        if (addDto.getSumOverhaulNum() == null) {
            throw new CheckedException("总返修次数不能为空");
        }
        if (addDto.getHandleOverhaulNum() > addDto.getSumOverhaulNum()) {
            throw new CheckedException("处理次数不能大于总返修次数");
        }
        //查询产线
        if (StrUtil.isNotBlank(addDto.getLineId())) {
            Line line = lineBiz.queryById(addDto.getLineId());
            if (line == null) {
                throw new CheckedException("对应产线不存在");
            }
            addDto.setLineCode(line.getLineCode());
            addDto.setLineName(line.getLineName());
        }
        //查询工序数据
//        if (StrUtil.isNotBlank(addDto.getProcessId())) {
//            DataProcessLibViewDto dataProcessLibViewDto = dataProcessLibClient.queryById(addDto.getProcessId());
//            if (dataProcessLibViewDto == null) {
//                throw new CheckedException("对应工序不存在");
//            }
//            addDto.setProcessCode(dataProcessLibViewDto.getProcessCode());
//            addDto.setProcessName(dataProcessLibViewDto.getProcessName());
//        }
        overhaulStatisticsBiz.add(addDto);
    }

    /**
     * 吊挂返修处理统计表(分页)
     * @param queryOverhaulStatisticsDto
     * @return
     */
    @Override
    public PageInfo<OverhaulStatisticsViewDto> queryOverhaulStatisticsPage(OverhaulStatisticsQueryDto queryOverhaulStatisticsDto) {
        if (queryOverhaulStatisticsDto.getIndex() == null && queryOverhaulStatisticsDto.getSize() == null) {
            queryOverhaulStatisticsDto.setIndex(1);
            queryOverhaulStatisticsDto.setSize(20);
        }

        PageInfo<OverhaulStatisticsViewDto> overhaulStatisticsPageInfo = overhaulStatisticsBiz.queryOverhaulStatisticsPage(queryOverhaulStatisticsDto);
        if (overhaulStatisticsPageInfo ==null || CollUtil.isEmpty(overhaulStatisticsPageInfo.getList())) {
            return  null;
        }

        return overhaulStatisticsPageInfo;
    }

    /**
     * 导出吊挂返修处理统计表
     * @param overhaulStatisticsQueryDto
     * @param response
     */
    @Override
    public void export(OverhaulStatisticsQueryDto overhaulStatisticsQueryDto, HttpServletResponse response) {
        List<OverhaulStatistics> overhaulStatistics = overhaulStatisticsBiz.queryList(overhaulStatisticsQueryDto);
        overhaulStatisticsQueryDto.setSortColumn("+reportDate");
        if (CollUtil.isEmpty(overhaulStatistics)) {
            throw new ServiceException("无数据导出");
        }
        List<EasyPoiOverhaulStatistics> easyPoiOverhaulStatistics = BeanUtil.copyToList(overhaulStatistics, EasyPoiOverhaulStatistics.class);
        ExcelUtil.exportExcel(easyPoiOverhaulStatistics, "吊挂返修处理统计表" , EasyPoiOverhaulStatistics.class, response);
    }
}
