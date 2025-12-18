package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.NumberUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.product.LendType;
import com.cnatii.mom.common.enums.product.ReceiveType;
import com.cnatii.mom.common.enums.product.TemplateApplyStatusEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.product.dto.query.ModelTemplateDetailQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendDetailQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import com.cnatii.mom.product.biz.ModelTemplateBiz;
import com.cnatii.mom.product.biz.ModelTemplateDetailBiz;
import com.cnatii.mom.product.biz.ModelTemplateLendBiz;
import com.cnatii.mom.product.biz.ModelTemplateLendDetailBiz;
import com.cnatii.mom.product.entity.ModelTemplate;
import com.cnatii.mom.product.entity.ModelTemplateDetail;
import com.cnatii.mom.product.entity.ModelTemplateLend;
import com.cnatii.mom.product.entity.ModelTemplateLendDetail;
import com.cnatii.mom.product.mapper.ModelTemplateDetailMapper;
import com.cnatii.mom.product.service.ModelTemplateDetailService;
import com.cnatii.mom.product.vo.output.EasyPoiTemplateDetailVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 模板管理明细表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Service
public class ModelTemplateDetailServiceImpl implements ModelTemplateDetailService {

    @Resource
    private ModelTemplateDetailBiz biz;

    @Resource
    private ModelTemplateLendDetailBiz lendDetailBiz;

    @Resource
    private ModelTemplateLendBiz lendBiz;

    @Resource
    private ModelTemplateBiz templateBiz;

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateDetailViewDto }>
     */
    @Override
    public List<ModelTemplateDetailViewDto> queryList(ModelTemplateDetailQueryDto queryDto) {
        List<ModelTemplateDetail> modelTemplateDetails = biz.queryList(queryDto);
        List<ModelTemplateDetailViewDto> viewDtoList = ModelTemplateDetailMapper.INSTANCE.entityList2ViewDtoList(modelTemplateDetails);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 模板报表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelTemplateDetailViewDto }>
     */
    @Override
    public PageInfo<ModelTemplateDetailViewDto> queryReportPage(ModelTemplateDetailQueryDto queryDto) {
        if (CollUtil.isNotEmpty(queryDto.getPlanFinishDateList())) {
            queryDto.setPlanFinishDateStart(LocalDateTimeUtil.parseDate(queryDto.getPlanFinishDateList().get(0)));
            queryDto.setPlanFinishDateEnd(LocalDateTimeUtil.parseDate(queryDto.getPlanFinishDateList().get(1)));
        }

        PageInfo<ModelTemplateDetailViewDto> pageInfo = biz.queryReportPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initReportListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 查询报表列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    @Override
    public List<ModelTemplateDetailViewDto> queryReportList(ModelTemplateDetailQueryDto queryDto) {
        if (CollUtil.isNotEmpty(queryDto.getPlanFinishDateList())) {
            queryDto.setPlanFinishDateStart(LocalDateTimeUtil.parseDate(queryDto.getPlanFinishDateList().get(0)));
            queryDto.setPlanFinishDateEnd(LocalDateTimeUtil.parseDate(queryDto.getPlanFinishDateList().get(1)));
        }

        List<ModelTemplateDetailViewDto> viewDtoList = biz.queryReportList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }
        initReportListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 导出报表
     *
     * @param queryDto 查询dto
     */
    @Override
    public void exportReportExcel(ModelTemplateDetailQueryDto queryDto, HttpServletResponse response) {
        List<ModelTemplateDetailViewDto> viewDtoList = this.queryReportList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            throw new CheckedException("没有可以导出的数据");
        }
        List<EasyPoiTemplateDetailVo> exportList = ModelTemplateDetailMapper.INSTANCE.viewDtoList2EasyPoiList(viewDtoList);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "模板明细报表", EasyPoiTemplateDetailVo.class, response);
    }


    /**
     * 初始化报表查询列表
     *
     * @param list 列表
     */
    private void initReportListResult(List<ModelTemplateDetailViewDto> list){
        if (CollUtil.isNotEmpty(list)) {

            List<String> templateIdList = list.stream().map(ModelTemplateDetailViewDto::getTemplateId).distinct().toList();
            Map<String, ModelTemplate> templateMap = null;
            Map<String, List<ModelTemplateLend>> lenMap = null;
            if (CollUtil.isNotEmpty(templateIdList)) {
                List<ModelTemplate> modelTemplates = templateBiz.queryList(ModelTemplateQueryDto.builder().idList(templateIdList).build());
                if (CollUtil.isNotEmpty(modelTemplates)) {
                    templateMap = modelTemplates.stream().collect(Collectors.toMap(ModelTemplate::getId, Function.identity()));
                }
                List<ModelTemplateLend> modelTemplateLends = lendBiz.queryList(ModelTemplateLendQueryDto.builder()
                        .templateIdList(templateIdList).lendType(LendType.LEND.getCode()).build());
                if (CollUtil.isNotEmpty(modelTemplateLends)) {
                    lenMap = modelTemplateLends.stream().collect(Collectors.groupingBy(ModelTemplateLend::getTemplateId));
                }
            }


            for (ModelTemplateDetailViewDto viewDto : list) {
                viewDto.setApplyTypeName(TemplateApplyStatusEnum.getNameByCode(viewDto.getApplyType()));
                viewDto.setReceiveType(ReceiveType.getNameByCode(viewDto.getReceiveType()));
                viewDto.setBoardTonQuantity(viewDto.getBoardQuantity() == null?BigDecimal.ZERO:NumberUtil.div(new BigDecimal(viewDto.getBoardQuantity()), 320, 2));
                if (CollUtil.isNotEmpty(lenMap) && lenMap.containsKey(viewDto.getTemplateId())) {
                    List<ModelTemplateLend> modelTemplateLends = lenMap.get(viewDto.getTemplateId());
                    modelTemplateLends.sort(Comparator.comparing(BaseEntity::getCreateTime).reversed());
                    viewDto.setLendDate(modelTemplateLends.get(0).getLendDate());
                    viewDto.setLendPersonName(modelTemplateLends.get(0).getLendPersonName());
                }
            }
        }
    }


    /**
     * 初始化列表查询
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<ModelTemplateDetailViewDto> viewDtoList){
        if (CollUtil.isNotEmpty(viewDtoList)) {
            List<String> templateDetailIdList = viewDtoList.stream().map(ModelTemplateDetailViewDto::getId).toList();
            List<ModelTemplateLendDetail> lendDetailList = lendDetailBiz.queryList(ModelTemplateLendDetailQueryDto.builder().templateDetailIdList(templateDetailIdList).build());
            Map<String, List<ModelTemplateLendDetail>> lendMap = null;
            Map<String, List<ModelTemplateLendDetail>> returnMap = null;
            if (CollUtil.isNotEmpty(lendDetailList)) {
                lendMap = lendDetailList.stream().filter(i -> LendType.LEND.getCode().equals(i.getLendType())).collect(Collectors.groupingBy(ModelTemplateLendDetail::getTemplateDetailId));
                returnMap = lendDetailList.stream().filter(i -> LendType.RETURN.getCode().equals(i.getLendType())).collect(Collectors.groupingBy(ModelTemplateLendDetail::getTemplateDetailId));
            }

            for (ModelTemplateDetailViewDto viewDto : viewDtoList) {
                if (CollUtil.isNotEmpty(lendMap) && lendMap.containsKey(viewDto.getId())) {
                    //出借数量
                    long lendNumber = lendMap.get(viewDto.getId()).stream().mapToLong(ModelTemplateLendDetail::getLendNumber).sum();
                    viewDto.setStockNumber(viewDto.getFinishNumber() - lendNumber);
                }
                if (CollUtil.isNotEmpty(returnMap) && returnMap.containsKey(viewDto.getId())) {
                    //待归还数量
                    long returnNumber = returnMap.get(viewDto.getId()).stream().mapToLong(ModelTemplateLendDetail::getLendNumber).sum();
                    viewDto.setReturnNumber(viewDto.getFinishNumber() - returnNumber);
                }
            }
        }
    }

}
