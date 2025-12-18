package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataComponentClient;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.AnalysisStatus;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisComponentAddDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisComponentQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisComponentViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisBiz;
import com.cnatii.mom.product.biz.ModelAnalysisComponentBiz;
import com.cnatii.mom.product.biz.ModelAnalysisProcessBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.cnatii.mom.product.entity.ModelAnalysisComponent;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.service.ModelAnalysisComponentService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 款式工序法分析部件表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Service
public class ModelAnalysisComponentServiceImpl implements ModelAnalysisComponentService {

    private final ModelAnalysisComponentBiz biz;

    private final ModelAnalysisBiz analysisBiz;

    private final ModelAnalysisProcessBiz processBiz;

    private final CommonLogic commonLogic;

    private final DataComponentClient dataComponentClient;

    @Autowired
    public ModelAnalysisComponentServiceImpl(ModelAnalysisComponentBiz biz, ModelAnalysisBiz analysisBiz, ModelAnalysisProcessBiz processBiz, CommonLogic commonLogic, DataComponentClient dataComponentClient) {
        this.biz = biz;
        this.analysisBiz = analysisBiz;
        this.processBiz = processBiz;
        this.commonLogic = commonLogic;
        this.dataComponentClient = dataComponentClient;
    }

    /**
     * 分页查询款式工序分页部件数据
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link ModelAnalysisComponentViewDto}>
     */
    @Override
    public PageInfo<ModelAnalysisComponentViewDto> queryPage(ModelAnalysisComponentQueryDto queryDto) {

        PageInfo<ModelAnalysisComponentViewDto> pageInfo = biz.queryModelAnalysisComponentPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 新增部件
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean addComponent(ModelAnalysisComponentAddDto addDto) {
        //1. 查询主表信息
        ModelAnalysis modelAnalysis = analysisBiz.queryById(addDto.getAnalysisId());

        int start = 1;
        List<ModelAnalysisComponent> analysisComponents = biz.queryList(ModelAnalysisComponentQueryDto.builder().eqAnalysisId(modelAnalysis.getId()).build());
        if (CollUtil.isNotEmpty(analysisComponents)){
            start = start + analysisComponents.size();
        }

        //2. 查询部件信息
        List<DataComponentViewDto> componentViewDtoList = dataComponentClient.queryList(DataComponentQueryDto.builder().idList(addDto.getComponentIdList()).build());
        List<ModelAnalysisComponentAddDto> addList = new ArrayList<>();
        if (CollUtil.isNotEmpty(componentViewDtoList)) {
            for (DataComponentViewDto dataComponentViewDto : componentViewDtoList) {
                ModelAnalysisComponentAddDto analysisComponentAddDto = getAnalysisComponentAddVo(dataComponentViewDto, modelAnalysis);
                analysisComponentAddDto.setSortNumber(start);

                addList.add(analysisComponentAddDto);

                start++;
            }
        }
        if (CollUtil.isNotEmpty(addList)) {
            return biz.batchAdd(addList);
        }
        return true;
    }

    /**
     * 删除款式工序分析部件
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean removeComponent(String id) {
        ModelAnalysisComponent modelAnalysisComponent = biz.queryById(id);
        if (modelAnalysisComponent == null) {
            throw new ServiceException("数据异常，找不到请求的数据");
        }
        //删除关联的工序   暂时先删除，排查错误
//        processBiz.remove(new LambdaQueryWrapper<ModelAnalysisProcess>().eq(ModelAnalysisProcess::getComponent, modelAnalysisComponent.getComponentId()));
        //删除部件数据
        return biz.delete(id);
    }

    /**
     * 填充款式工序分析部件存储的对象
     *
     * @param dataComponentViewDto 数据组件视图dto
     * @param modelAnalysis        模型分析
     * @return {@link ModelAnalysisComponentAddDto}
     */
    private ModelAnalysisComponentAddDto getAnalysisComponentAddVo(DataComponentViewDto dataComponentViewDto, ModelAnalysis modelAnalysis) {
        ModelAnalysisComponentAddDto tmpAdd = new ModelAnalysisComponentAddDto();
        tmpAdd.setModelId(modelAnalysis.getModelId());
        tmpAdd.setAnalysisId(modelAnalysis.getId());
        tmpAdd.setComponentId(dataComponentViewDto.getId());
        tmpAdd.setComponentCode(dataComponentViewDto.getCode());
        tmpAdd.setComponentName(dataComponentViewDto.getName());
        tmpAdd.setComponentExplain(dataComponentViewDto.getExplain());
        tmpAdd.setComponentType(dataComponentViewDto.getType());
        //序号默认为0
        tmpAdd.setSortNumber(0);
        return tmpAdd;
    }


    /**
     * 初始化列表查询结果
     *
     * @param list 列表
     */
    private void initListResult(List<ModelAnalysisComponentViewDto> list) {
        if (CollUtil.isNotEmpty(list)) {
            List<String> modelIdList = list.stream().map(ModelAnalysisComponentViewDto::getModelId).distinct().toList();
            Map<String, Model> modelMap = commonLogic.getModelMap(modelIdList);
            for (ModelAnalysisComponentViewDto componentViewDto : list) {
                if (CollUtil.isNotEmpty(modelMap)) {
                    Model model = modelMap.get(componentViewDto.getModelId());
                    if (model != null) {
                        componentViewDto.setModelType(model.getStyleClassifyName());
                    }
                }
                ModelAnalysisProcess modelAnalysisProcess = processBiz.queryByModel(ModelAnalysisProcessQueryDto.builder().analysisId(componentViewDto.getAnalysisId()).component(componentViewDto.getComponentId()).build());
                // 删除时 0：未关联工序不弹窗提醒;1：已关联工序则弹窗提醒
                componentViewDto.setIsShowPopups(modelAnalysisProcess != null ? 1 : 0);
                // 工序创建阶段提交审核后，删除按钮隐藏不展示
                ModelAnalysis modelAnalysis = analysisBiz.queryById(componentViewDto.getAnalysisId());
                if (AnalysisStage.WAGES_CREATE.getCode().equals(modelAnalysis.getStage())
                        && (AnalysisStatus.WAIT_EXAMINE.getCode().equals(modelAnalysis.getStatus()) || AnalysisStatus.APPROVED.getCode().equals(modelAnalysis.getStatus()))) {
                    componentViewDto.setBtnsStatus(0);
                } else {
                    componentViewDto.setBtnsStatus(1);
                }
            }
        }
    }
}
