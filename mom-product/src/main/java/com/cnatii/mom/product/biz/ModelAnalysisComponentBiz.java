package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelAnalysisComponent;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisComponentAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisComponentModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisComponentQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisComponentViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式工序法分析部件表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
public interface ModelAnalysisComponentBiz extends IService<ModelAnalysisComponent> {

        /**
         * 新增款式工序法分析部件表信息
         *
         * @param addModelAnalysisComponentDto 新增款式工序法分析部件表信息
         * @return 新增款式工序法分析部件表信息
         */
        Boolean add(ModelAnalysisComponentAddDto addModelAnalysisComponentDto);


        /**
         * 批量新增款式工序法分析部件表信息
         *
         * @param addModelAnalysisComponentDtoList 批量新增款式工序法分析部件表信息
         * @return 批量新增款式工序法分析部件表信息
         */
        Boolean batchAdd(List<ModelAnalysisComponentAddDto> addModelAnalysisComponentDtoList);


        /**
         * 更新款式工序法分析部件表信息
         *
         * @param modifyModelAnalysisComponentDto 更新款式工序法分析部件表信息
         * @return 更新款式工序法分析部件表信息
         */
        Boolean update(ModelAnalysisComponentModifyDto modifyModelAnalysisComponentDto);


        /**
         * 删除款式工序法分析部件表信息
         *
         * @param id 款式工序法分析部件表Id
         * @return 删除款式工序法分析部件表信息
         */
        Boolean delete(String id);


        /**
         * 根据款式工序法分析部件表ID查询款式工序法分析部件表信息
         *
         * @param id 款式工序法分析部件表ID
         * @return 根据款式工序法分析部件表ID查询款式工序法分析部件表信息
         */
    ModelAnalysisComponent queryById(String id);


        /**
         * 根据条件查询款式工序法分析部件表 信息
         *
         * @param queryModelAnalysisComponentDto 查询款式工序法分析部件表dto
         * @return 款式工序法分析部件表 信息
         */
    ModelAnalysisComponent queryByModel(ModelAnalysisComponentQueryDto queryModelAnalysisComponentDto);


        /**
         * 查询款式工序法分析部件表列表（不分页）
         *
         * @param queryModelAnalysisComponentDto 查询款式工序法分析部件表dto
         * @return 款式工序法分析部件表列表
         */
        List<ModelAnalysisComponent> queryList(ModelAnalysisComponentQueryDto queryModelAnalysisComponentDto);


        /**
         * 分页查询款式工序法分析部件表列表
         *
         * @param queryModelAnalysisComponentDto 查询款式工序法分析部件表dto
         * @return 款式工序法分析部件表列表
         */
        PageInfo<ModelAnalysisComponentViewDto> queryModelAnalysisComponentPage(ModelAnalysisComponentQueryDto queryModelAnalysisComponentDto);

        }
