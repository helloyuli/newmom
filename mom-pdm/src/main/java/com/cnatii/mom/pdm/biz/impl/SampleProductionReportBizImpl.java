package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SampleProductionReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleProductionReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleProductionReportViewDto;
import com.cnatii.mom.pdm.biz.SampleProductionReportBiz;
import com.cnatii.mom.pdm.dao.SampleProductionReportDao;
import com.cnatii.mom.pdm.entity.SampleProductionReport;
import com.cnatii.mom.pdm.mapper.SampleProductionReportMapper;
import com.cnatii.mom.pdm.service.SampleProductionReportService;
import com.cnatii.mom.pdm.vo.output.SampleProductionReportExportGetVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 样衣产量报表表 服务实现类
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
@Service
public class SampleProductionReportBizImpl extends ServiceImpl<SampleProductionReportDao, SampleProductionReport> implements SampleProductionReportBiz {

    private final SampleProductionReportDao dao;

    @Autowired(required = false)
    public SampleProductionReportBizImpl(SampleProductionReportDao dao) {
        this.dao = dao;
    }

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private DataBrandClient dataBrandClient;


    /**
     * 新增样衣产量报表表信息
     *
     * @param addSampleProductionReportDto 新增样衣产量报表表信息
     * @return 新增样衣产量报表表信息
     */
    @Override
    public Boolean add(SampleProductionReportAddDto addSampleProductionReportDto) {
        SampleProductionReport info = SampleProductionReportMapper.INSTANCE.addDto2Entity(addSampleProductionReportDto);
        if (addSampleProductionReportDto.getIsAutoFillSpecial() != null && addSampleProductionReportDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setReportMonth(StringUtils.defaultString(info.getReportMonth()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增样衣产量报表表信息
     *
     * @param addSampleProductionReportDtoList 批量新增样衣产量报表表信息
     * @return 批量新增样衣产量报表表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SampleProductionReportAddDto> addSampleProductionReportDtoList) {
        List<SampleProductionReport> infoList = SampleProductionReportMapper.INSTANCE.addDtoList2Entity(addSampleProductionReportDtoList);
        if (addSampleProductionReportDtoList.get(0).getIsAutoFillSpecial() != null && addSampleProductionReportDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (SampleProductionReport info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setReportMonth(StringUtils.defaultString(info.getReportMonth()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新样衣产量报表表信息
     *
     * @param modifySampleProductionReportDto 更新样衣产量报表表信息
     * @return 更新样衣产量报表表信息
     */
    @Override
    public Boolean update(SampleProductionReportModifyDto modifySampleProductionReportDto) {
        SampleProductionReport info = SampleProductionReportMapper.INSTANCE.modifyDto2Entity(modifySampleProductionReportDto);
        if (modifySampleProductionReportDto.getIsAutoFillSpecial() != null && modifySampleProductionReportDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SampleProductionReport> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SampleProductionReport::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除样衣产量报表表信息
     *
     * @param id 样衣产量报表表Id
     * @return 删除样衣产量报表表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SampleProductionReport> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleProductionReport::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询样衣产量报表表 信息
     *
     * @param querySampleProductionReportDto 查询样衣产量报表表dto
     * @return 样衣产量报表表 信息
     */
    @Override
    public SampleProductionReport queryByModel(SampleProductionReportQueryDto querySampleProductionReportDto) {
        QueryWrapper<SampleProductionReport> queryWrapper = buildQueryWrapper(querySampleProductionReportDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据样衣产量报表表ID查询样衣产量报表表信息
     *
     * @param id 样衣产量报表表ID
     * @return 根据样衣产量报表表ID查询样衣产量报表表信息
     */
    @Override
    public SampleProductionReport queryById(String id) {
        QueryWrapper<SampleProductionReport> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleProductionReport::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询样衣产量报表表列表（不分页）
     *
     * @param querySampleProductionReportDto 查询样衣产量报表表dto
     * @return 样衣产量报表表列表
     */
    @Override
    public List<SampleProductionReport> queryList(SampleProductionReportQueryDto querySampleProductionReportDto) {

        // 1、查询样衣产量报表表列表信息
        return dao.selectList(buildQueryWrapper(querySampleProductionReportDto));
    }


    /**
     * 分页查询样衣产量报表表列表
     *
     * @param querySampleProductionReportDto 查询样衣产量报表表dto
     * @return 样衣产量报表表列表
     */
    @Override
    public PageInfo<SampleProductionReportViewDto> querySampleProductionReportPage(SampleProductionReportQueryDto querySampleProductionReportDto) {
        if (querySampleProductionReportDto.getIndex() != null && querySampleProductionReportDto.getSize() != null) {
            PageHelper.startPage(querySampleProductionReportDto.getIndex(), querySampleProductionReportDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 获取品牌、季度、阶段的字典数据
        // 获取品牌数据
        List<DataBrandViewDto> dataBrandViewDtos = dataBrandClient.queryList(DataBrandQueryDto.builder().build());
        List<DataDictionaryDetailViewDto> quarterDictList = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.QUARTER.getCode()).build());
        List<DataDictionaryDetailViewDto> stageDictList = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).build());

        // 转换品牌 CODE 到 NAME
        if (querySampleProductionReportDto.getBrandIdList() != null) {
            List<String> brandNameList = dataBrandViewDtos.stream()
                    .filter(brand -> querySampleProductionReportDto.getBrandIdList().contains(brand.getBrandCode()))
                    .map(DataBrandViewDto::getBrandName)
                    .collect(Collectors.toList());
            querySampleProductionReportDto.setBrandNameList(brandNameList);
        }


        // 转换季度 CODE 到 NAME
        if (querySampleProductionReportDto.getQuarterDictionaryDetailCodeList() != null) {
            List<String> quarterNameList = quarterDictList.stream()
                    .filter(dict -> querySampleProductionReportDto.getQuarterDictionaryDetailCodeList().contains(dict.getDictCode()))
                    .map(DataDictionaryDetailViewDto::getDictName)
                    .collect(Collectors.toList());
            querySampleProductionReportDto.setQuarterDictionaryDetailNameList(quarterNameList);
        }

        // 转换阶段 CODE 到 NAME
        if (querySampleProductionReportDto.getStageDictionaryDetailCodeList() != null) {
            List<String> stageNameList = stageDictList.stream()
                    .filter(dict -> querySampleProductionReportDto.getStageDictionaryDetailCodeList().contains(dict.getDictCode()))
                    .map(DataDictionaryDetailViewDto::getDictName)
                    .collect(Collectors.toList());
            querySampleProductionReportDto.setStageDictionaryDetailNameList(stageNameList);
        }


        // 1、查询样衣产量报表表列表信息
        List<SampleProductionReport> infoList = dao.selectList(buildQueryWrapper(querySampleProductionReportDto));

        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        // 数据处理：处理小数点后全为0的情况
        infoList.forEach(report -> {
            handleDecimalFields(report);
        });

        PageInfo<SampleProductionReport> srcPageInfo = new PageInfo<>(infoList);

        return SampleProductionReportMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询样衣产量报表表条件信息
     *
     * @param querySampleProductionReportDto 查询样衣产量报表表dto
     * @return 查询样衣产量报表表条件
     */
    private QueryWrapper<SampleProductionReport> buildQueryWrapper(SampleProductionReportQueryDto querySampleProductionReportDto) {
        QueryWrapper<SampleProductionReport> queryWrapper = QueryWrapperUtil.buildQueryWrapper(querySampleProductionReportDto);

        if (CollUtil.isNotEmpty(querySampleProductionReportDto.getReportMonthList())) {
            List<String> reportMonths = querySampleProductionReportDto.getReportMonthList();
            if (reportMonths.size() == 2) {
                String start = reportMonths.get(0);
                String end = reportMonths.get(1);
                queryWrapper.lambda()
                        .ge(SampleProductionReport::getReportMonth, start)
                        .le(SampleProductionReport::getReportMonth, end);
            }
        }
        return queryWrapper;
    }

    private void handleDecimalFields(SampleProductionReport report) {
        // 处理车缝单价
        BigDecimal sewingUnitPrice = report.getSewingUnitPrice();
        if (sewingUnitPrice != null && sewingUnitPrice.stripTrailingZeros().scale() <= 0) {
            report.setSewingUnitPrice(new BigDecimal(sewingUnitPrice.toBigIntegerExact()));
        }

        // 处理样品单价
        BigDecimal sampleUnitPrice = report.getSampleUnitPrice();
        if (sampleUnitPrice != null && sampleUnitPrice.stripTrailingZeros().scale() <= 0) {
            report.setSampleUnitPrice(new BigDecimal(sampleUnitPrice.toBigIntegerExact()));
        }

        // 处理总工价
        BigDecimal totalCost = report.getTotalCost();
        if (totalCost != null && totalCost.stripTrailingZeros().scale() <= 0) {
            report.setTotalCost(new BigDecimal(totalCost.toBigIntegerExact()));
        }
    }
}
