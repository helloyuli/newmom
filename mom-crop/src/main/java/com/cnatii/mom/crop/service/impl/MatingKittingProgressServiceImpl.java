package com.cnatii.mom.crop.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.MatingKittingProgressAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingKittingProgressQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingKittingProgressViewDto;
import com.cnatii.mom.common.enums.product.DefaultWorkShop;
import com.cnatii.mom.common.product.client.ModelAnalysisProcessClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.crop.biz.MatingKittingProgressBiz;
import com.cnatii.mom.crop.entity.MatingKittingProgress;
import com.cnatii.mom.crop.service.MatingKittingProgressService;
import com.cnatii.mom.crop.vo.output.SupermarketMatingDeliverGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 配套齐套进度记录表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@Service
public class MatingKittingProgressServiceImpl implements MatingKittingProgressService {

    @Resource
    private MatingKittingProgressBiz matingKittingProgressBiz;
    @Resource
    private ProductModelColourGroupClient modelColourGroupClient;
    @Resource
    private ModelAnalysisProcessClient modelAnalysisProcessClient;
    @Resource
    private ProductModelClient productModelClient;

    /**
     * 批量添加
     * 从裁剪指令单那边过来
     * @param batchAdd
     * @return
     */
    @Override
    public Boolean batchAdd(List<MatingKittingProgressAddDto> batchAdd) {
        //校验空数据
        if (CollUtil.isEmpty(batchAdd)){
            return false;
        }

        Map<String, String> articleNoAndColourMap;
        List<String> articleNoList = batchAdd.stream().map(MatingKittingProgressAddDto::getArticleNo).distinct().toList();
        List<ModelColourGroupViewDto> colourGroupViewDtos = modelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelId(batchAdd.get(0).getModelId()).colourArticleNoList(articleNoList).build());
        if (CollUtil.isNotEmpty(colourGroupViewDtos)){
            articleNoAndColourMap = colourGroupViewDtos.stream().collect(Collectors.toMap(ModelColourGroupViewDto::getColourArticleNo, ModelColourGroupViewDto::getColourDetails));
        }else {
            articleNoAndColourMap = new HashMap<>();
        }
        batchAdd.forEach(addDto -> addDto.setColor(articleNoAndColourMap.get(addDto.getArticleNo())));
        //新增插入配套进度订单
        return matingKittingProgressBiz.batchAdd(batchAdd);
    }

    /**
     * 修改订单数量
     * @param batchModify
     * @return
     */
    @Override
    public Boolean batchModifyOrderNum(List<MatingKittingProgressModifyDto> batchModify) {

        //查询配套进度订单
        List<MatingKittingProgress> matingKittingProgresses = matingKittingProgressBiz.queryList(MatingKittingProgressQueryDto.builder().productInstructCropId(batchModify.get(0).getProductInstructCropId()).build());
        if (CollUtil.isEmpty(matingKittingProgresses)){
            return false;
        }
        Map<String, MatingKittingProgress> articleNoAndSIzeAndIdMap = matingKittingProgresses.stream().collect(Collectors.toMap(m -> m.getArticleNo() + "_" + m.getMeasures(), Function.identity(), (m1, m2) -> m1));

        List<MatingKittingProgress> progressModifyDtos = new ArrayList<>();
        List<MatingKittingProgressAddDto> progressAddDtos = new ArrayList<>();

        for (MatingKittingProgressModifyDto matingKittingProgressModifyDto : batchModify) {

            MatingKittingProgress matingKittingProgress = articleNoAndSIzeAndIdMap.get(matingKittingProgressModifyDto.getArticleNo() + "_" + matingKittingProgressModifyDto.getMeasures());
            if (matingKittingProgress != null){
                progressModifyDtos.add(MatingKittingProgress.builder().id(matingKittingProgress.getId()).orderNum(matingKittingProgressModifyDto.getOrderNum()).modelId(matingKittingProgressModifyDto.getModelId()).build());
                articleNoAndSIzeAndIdMap.remove(matingKittingProgress.getArticleNo() + "_" + matingKittingProgress.getMeasures());
            }else {
                MatingKittingProgress copyMatingKittingProgress = matingKittingProgresses.get(0);
                MatingKittingProgressAddDto matingKittingProgressAddDto = BeanUtil.copyProperties(matingKittingProgressModifyDto, MatingKittingProgressAddDto.class);
                matingKittingProgressAddDto.setColor(copyMatingKittingProgress.getColor());
                progressAddDtos.add(matingKittingProgressAddDto);
            }
        }

        Boolean result = true;
        if (CollUtil.isNotEmpty(progressModifyDtos)){
            result = matingKittingProgressBiz.updateBatchById(progressModifyDtos);
        }
        if (CollUtil.isNotEmpty(progressAddDtos)){
            result = matingKittingProgressBiz.batchAdd(progressAddDtos);
        }
        if (CollUtil.isNotEmpty(articleNoAndSIzeAndIdMap)){
            result = matingKittingProgressBiz.removeBatchByIds(articleNoAndSIzeAndIdMap.values().stream().map(MatingKittingProgress::getId).toList());
        }
        return result;
    }

    /**
     * 批量修改数量
     * @param batchModify
     * @return
     */
    @Override
    public Boolean batchModifyNum(List<MatingKittingProgressModifyDto> batchModify) {

        //存在工序
        boolean existProcess = false;
        //配套工序
        List<ModelAnalysisProcessViewDto> cropProcessList = null;
        //查询工序编排
        List<ModelAnalysisProcessViewDto> processViewDtos = modelAnalysisProcessClient.queryProcessList(ModelAnalysisProcessQueryDto.builder()
                .eqModelId(batchModify.get(0).getModelId()).build());
        if (CollUtil.isNotEmpty(processViewDtos)){
            existProcess = true;
            //非吊挂，配套工序
            cropProcessList = processViewDtos.stream().filter(f -> !f.getWorkshopName().equals(DefaultWorkShop.DG.getName())).toList();
        }

        //查询配套进度订单(匹配)
        List<MatingKittingProgress> matingKittingProgresses = matingKittingProgressBiz.queryList(MatingKittingProgressQueryDto.builder().productInstructCropId(batchModify.get(0).getProductInstructCropId()).build());
        Map<String, MatingKittingProgress> articleNoAndSIzeAndIdMap = matingKittingProgresses.stream().collect(Collectors.toMap(m -> m.getArticleNo() + "_" + m.getMeasures(), Function.identity(), (m1, m2) -> m1));
        Map<String, MatingKittingProgress> progressIdAndMap = matingKittingProgresses.stream().collect(Collectors.toMap(MatingKittingProgress::getId, Function.identity()));

        //更新配套进度数据
        List<MatingKittingProgress> progressModifyDtos = new ArrayList<>();
        for (MatingKittingProgressModifyDto matingKittingProgressModifyDto : batchModify) {

            if (StrUtil.isNotBlank(matingKittingProgressModifyDto.getId())){
                //更新配套数量
                MatingKittingProgress matingKittingProgress = progressIdAndMap.get(matingKittingProgressModifyDto.getId());
                matingKittingProgress.setCropReportRecordNum(matingKittingProgressModifyDto.getCropReportRecordNum());
                matingKittingProgress.setCropReportRecordStatus(Boolean.TRUE);
                progressModifyDtos.add(matingKittingProgress);
                handleMatingKittingProgressKittingNum(existProcess, cropProcessList, matingKittingProgress);
            }else {
                //更新数量
                MatingKittingProgress matingKittingProgress = articleNoAndSIzeAndIdMap.get(matingKittingProgressModifyDto.getArticleNo() + "_" + matingKittingProgressModifyDto.getMeasures());
                if (matingKittingProgress != null){

                    matingKittingProgress
                            .setCropReportNum(matingKittingProgressModifyDto.getCropReportNum() != null ? matingKittingProgressModifyDto.getCropReportNum() : matingKittingProgress.getCropReportNum())
                            .setBianhaoReportNum(matingKittingProgressModifyDto.getBianhaoReportNum() != null ? matingKittingProgressModifyDto.getBianhaoReportNum() : matingKittingProgress.getBianhaoReportNum())
                            .setInspectNum(matingKittingProgressModifyDto.getInspectNum() != null ? matingKittingProgressModifyDto.getInspectNum() : matingKittingProgress.getInspectNum())
                            .setDispatchOutNum(matingKittingProgressModifyDto.getDispatchOutNum() != null ? matingKittingProgressModifyDto.getDispatchOutNum() : matingKittingProgress.getDispatchOutNum())
                            .setDispatchInNum(matingKittingProgressModifyDto.getDispatchInNum() != null ? matingKittingProgressModifyDto.getDispatchInNum() : matingKittingProgress.getDispatchInNum())
                            .setDispatchInspectNum(matingKittingProgressModifyDto.getDispatchInspectNum() != null ? matingKittingProgressModifyDto.getDispatchInspectNum() : matingKittingProgress.getDispatchInspectNum())
                            .setCropReportRecordNum(matingKittingProgressModifyDto.getCropReportRecordNum() != null ? matingKittingProgressModifyDto.getCropReportRecordNum() : matingKittingProgress.getCropReportRecordNum())
                            .setDispatchStatus(matingKittingProgressModifyDto.getDispatchStatus() != null ? matingKittingProgressModifyDto.getDispatchStatus() : matingKittingProgress.getDispatchStatus());

                    //更新配套进度数
                    progressModifyDtos.add(matingKittingProgress);
                    //插入更新数量
                    articleNoAndSIzeAndIdMap.remove(matingKittingProgress.getArticleNo() + "_" + matingKittingProgress.getMeasures());

                    handleMatingKittingProgressKittingNum(existProcess, cropProcessList, matingKittingProgress);
                }
            }
        }
        //更新数量
        return matingKittingProgressBiz.updateBatchById(progressModifyDtos);
    }

    private static void handleMatingKittingProgressKittingNum(boolean existProcess, List<ModelAnalysisProcessViewDto> cropProcessList, MatingKittingProgress matingKittingProgress) {
        //外发、配套
        //外发、不配套
        //不外发、配套
        //1、查询工序
        if (existProcess){
            //2、过滤配套报工
            //存在工序
            if (CollUtil.isEmpty(cropProcessList)){
                //2.1 无配套工序( 校验裁片验片、外发回收验片)
                if (matingKittingProgress.getInspectNum() != null && matingKittingProgress.getDispatchInspectNum() != null){
                    matingKittingProgress.setCropReportRecordStatus(Boolean.FALSE);
                    //取最小值
//                    int min = Math.min(matingKittingProgress.getInspectNum() == null ? matingKittingProgress.getDispatchInspectNum() : matingKittingProgress.getInspectNum(), matingKittingProgress.getDispatchInspectNum() == null ? matingKittingProgress.getInspectNum() : matingKittingProgress.getDispatchInspectNum());
                    matingKittingProgress.setKittingNum(Math.min(matingKittingProgress.getInspectNum(), matingKittingProgress.getDispatchInspectNum()));

                    int minKittingNum = Math.min(matingKittingProgress.getInspectNum(), matingKittingProgress.getDispatchInspectNum());
                    handleSetKittingNum(matingKittingProgress, minKittingNum);
                }
            }else {
                //有报工数据
                matingKittingProgress.setCropReportRecordStatus(Boolean.TRUE);
                //2.2 存在配套工序
                if (matingKittingProgress.getDispatchStatus()){
                    //2.2.1 外发(验片、回收验片、配套报工)
                    if (matingKittingProgress.getInspectNum() != null && matingKittingProgress.getDispatchInspectNum() != null && matingKittingProgress.getCropReportRecordNum() != null){
                        //取三个里面最小值
                        int minKittingNum = Math.min(Math.min(matingKittingProgress.getInspectNum(), matingKittingProgress.getDispatchInspectNum()), matingKittingProgress.getCropReportRecordNum());
                        handleSetKittingNum(matingKittingProgress, minKittingNum);
                    }
                }else {
                    //2.2.2 不外发(验片、配套报工)
                    if (matingKittingProgress.getInspectNum() != null && matingKittingProgress.getCropReportRecordNum() != null){
                        //取两个里面最小值
                        int minKittingNum = Math.min(matingKittingProgress.getInspectNum(), matingKittingProgress.getCropReportRecordNum());
                        handleSetKittingNum(matingKittingProgress, minKittingNum);
                    }
                }
            }
        }else {
            //2.1 无配套工序( 校验裁片验片、外发回收验片)
            if (matingKittingProgress.getInspectNum() != null && matingKittingProgress.getDispatchInspectNum() != null){
                matingKittingProgress.setCropReportRecordStatus(Boolean.FALSE);
                //取最小值
                //无报工数据
                int minKittingNum = Math.min(matingKittingProgress.getInspectNum(), matingKittingProgress.getDispatchInspectNum());
                handleSetKittingNum(matingKittingProgress, minKittingNum);

            }
        }
    }

    private static void handleSetKittingNum(MatingKittingProgress matingKittingProgress, int minKittingNum) {
        //累计总数量
        matingKittingProgress.setAccumulateKittingNum(minKittingNum);
        //没有配套数直接设置
        if (matingKittingProgress.getKittingDeliverNum() == null){
            matingKittingProgress.setKittingNum(minKittingNum);
            matingKittingProgress.setAccumulateKittingNum(minKittingNum);
        }else {
            //历史已经有了(应该齐套减去已配套)
            matingKittingProgress.setKittingNum(minKittingNum - matingKittingProgress.getKittingDeliverNum());
        }
    }

    /**
     * 查询配套齐套进度分页
     * @param progressDto
     * @return
     */
    @Override
    public PageInfo<MatingKittingProgressViewDto> queryMatingKittingProgressPage(MatingKittingProgressQueryDto progressDto) {

        PageInfo<MatingKittingProgressViewDto> pageInfo = matingKittingProgressBiz.queryMatingKittingProgressPage(progressDto);
        if (pageInfo == null){
            return null;
        }

        //查询款式
        List<String> modelIdList = pageInfo.getList().stream().map(MatingKittingProgressViewDto::getModelId).toList();
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));

        pageInfo.getList().forEach(progress -> {

            if (modelViewDtoMap.containsKey(progress.getModelId())){
                ModelViewDto modelViewDto = modelViewDtoMap.get(progress.getModelId());
                progress.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                progress.setBrandName(modelViewDto.getBrandName());
                progress.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
            }

        });

        return pageInfo;
    }

    /**
     * 校验配套齐套
     * @param supermarketSummaryList
     * @return
     */
    @Override
    public List<String> checkSupermarket(List<SupermarketMatingDeliverGetVo.SupermarketSummaryInfo> supermarketSummaryList) {
        
        //汇总尺码
        Map<String, List<SupermarketMatingDeliverGetVo.SupermarketSummaryInfo>> matingKittingKeyGroup = supermarketSummaryList.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "," + g.getArticleNo() + "," + g.getCountryId() + "," + g.getMeasures()));

        List<String> checkErrList = new ArrayList<>();
        //按照条件查询是否齐套
        matingKittingKeyGroup.forEach((matingKittingKey, matingKittingSummaryList) -> {

            SupermarketMatingDeliverGetVo.SupermarketSummaryInfo summaryInfo = matingKittingSummaryList.get(0);
            //查询校验齐套数据
            MatingKittingProgressQueryDto progressQueryDto = MatingKittingProgressQueryDto
                    .builder()
                    .modelId(summaryInfo.getModelId())
                    .articleNo(summaryInfo.getArticleNo())
                    .countryId(summaryInfo.getCountryId())
                    .measures(summaryInfo.getMeasures())
                    .build();
            List<MatingKittingProgress> progresses = matingKittingProgressBiz.queryList(progressQueryDto);
            if(CollUtil.isEmpty(progresses)){
                checkErrList.add(summaryInfo.getModelCode() + "款" + summaryInfo.getArticleNo() + "货号" + summaryInfo.getCountryName() + "国家" + summaryInfo.getMeasures() + "尺码未找到匹配的配套齐套进度");
                return;
            }

            //校验是否有齐套数据
            boolean anyMatch = progresses.stream().anyMatch(progress -> progress.getKittingNum() != null && progress.getKittingNum() > 0);
            if (!anyMatch){
                checkErrList.add(summaryInfo.getModelCode() + "款" + summaryInfo.getArticleNo() + "货号" + summaryInfo.getCountryName() + "国家" + summaryInfo.getMeasures() + "尺码未找到匹配的配套齐套进度");
            }
        });

        return checkErrList;
    }

}
