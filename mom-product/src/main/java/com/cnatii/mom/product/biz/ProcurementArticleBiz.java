package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ProcurementArticle;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProcurementArticleAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcurementArticleModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcurementArticleQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcurementArticleViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 待采购订单货号表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-05-14
 */
public interface ProcurementArticleBiz extends IService<ProcurementArticle> {

        /**
         * 新增待采购订单货号表信息
         *
         * @param addProcurementArticleDto 新增待采购订单货号表信息
         * @return 新增待采购订单货号表信息
         */
        Boolean add(ProcurementArticleAddDto addProcurementArticleDto);


        /**
         * 批量新增待采购订单货号表信息
         *
         * @param addProcurementArticleDtoList 批量新增待采购订单货号表信息
         * @return 批量新增待采购订单货号表信息
         */
        Boolean batchAdd(List<ProcurementArticleAddDto> addProcurementArticleDtoList);


        /**
         * 更新待采购订单货号表信息
         *
         * @param modifyProcurementArticleDto 更新待采购订单货号表信息
         * @return 更新待采购订单货号表信息
         */
        Boolean update(ProcurementArticleModifyDto modifyProcurementArticleDto);


        /**
         * 删除待采购订单货号表信息
         *
         * @param id 待采购订单货号表Id
         * @return 删除待采购订单货号表信息
         */
        Boolean delete(String id);


        /**
         * 根据待采购订单货号表ID查询待采购订单货号表信息
         *
         * @param id 待采购订单货号表ID
         * @return 根据待采购订单货号表ID查询待采购订单货号表信息
         */
    ProcurementArticle queryById(String id);


        /**
         * 根据条件查询待采购订单货号表 信息
         *
         * @param queryProcurementArticleDto 查询待采购订单货号表dto
         * @return 待采购订单货号表 信息
         */
    ProcurementArticle queryByModel(ProcurementArticleQueryDto queryProcurementArticleDto);


        /**
         * 查询待采购订单货号表列表（不分页）
         *
         * @param queryProcurementArticleDto 查询待采购订单货号表dto
         * @return 待采购订单货号表列表
         */
        List<ProcurementArticle> queryList(ProcurementArticleQueryDto queryProcurementArticleDto);


        /**
         * 分页查询待采购订单货号表列表
         *
         * @param queryProcurementArticleDto 查询待采购订单货号表dto
         * @return 待采购订单货号表列表
         */
        PageInfo<ProcurementArticleViewDto> queryProcurementArticlePage(ProcurementArticleQueryDto queryProcurementArticleDto);

        }
