package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.OrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.product.biz.OrderDetailsBiz;
import com.cnatii.mom.product.dao.OrderDetailsDao;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.mapper.OrderDetailsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 销售订单详情表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Service
public class OrderDetailsBizImpl extends ServiceImpl<OrderDetailsDao, OrderDetails> implements OrderDetailsBiz {

    private final OrderDetailsDao dao;

    @Autowired(required = false)
    public OrderDetailsBizImpl(OrderDetailsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增销售订单详情表信息
     *
     * @param addOrderDetailsDto 新增销售订单详情表信息
     * @return 新增销售订单详情表信息
     */
    @Override
    public Boolean add(OrderDetailsAddDto addOrderDetailsDto) {
        OrderDetails info = OrderDetailsMapper.INSTANCE.addDto2Entity(addOrderDetailsDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setOrderId(StringUtils.defaultString(info.getOrderId()));
        info.setStyleId(StringUtils.defaultString(info.getStyleId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColour(StringUtils.defaultString(info.getColour()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增销售订单详情表信息
     *
     * @param addOrderDetailsDtoList 批量新增销售订单详情表信息
     * @return 批量新增销售订单详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<OrderDetails> batchAdd(List<OrderDetailsAddDto> addOrderDetailsDtoList) {
        List<OrderDetails> infoList = OrderDetailsMapper.INSTANCE.addDtoList2Entity(addOrderDetailsDtoList);

        for (OrderDetails info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setOrderId(StringUtils.defaultString(info.getOrderId()));
            info.setStyleId(StringUtils.defaultString(info.getStyleId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        }
        VOUtil.fillCreateList(infoList);
        if (saveBatch(infoList)) {
            return infoList;
        }
        return null;
    }


    /**
     * 更新销售订单详情表信息
     *
     * @param modifyOrderDetailsDto 更新销售订单详情表信息
     * @return 更新销售订单详情表信息
     */
    @Override
    public Boolean update(OrderDetailsModifyDto modifyOrderDetailsDto) {
        OrderDetails info = OrderDetailsMapper.INSTANCE.modifyDto2Entity(modifyOrderDetailsDto);


        UpdateWrapper<OrderDetails> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OrderDetails::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除销售订单详情表信息
     *
     * @param id 销售订单详情表Id
     * @return 删除销售订单详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OrderDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderDetails::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询销售订单详情表 信息
     *
     * @param queryOrderDetailsDto 查询销售订单详情表dto
     * @return 销售订单详情表 信息
     */
    @Override
    public OrderDetails queryByModel(OrderDetailsQueryDto queryOrderDetailsDto) {
        QueryWrapper<OrderDetails> queryWrapper = buildQueryWrapper(queryOrderDetailsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据销售订单详情表ID查询销售订单详情表信息
     *
     * @param id 销售订单详情表ID
     * @return 根据销售订单详情表ID查询销售订单详情表信息
     */
    @Override
    public OrderDetails queryById(String id) {
        QueryWrapper<OrderDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderDetails::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询销售订单详情表列表（不分页）
     *
     * @param queryOrderDetailsDto 查询销售订单详情表dto
     * @return 销售订单详情表列表
     */
    @Override
    public List<OrderDetails> queryList(OrderDetailsQueryDto queryOrderDetailsDto) {

        // 1、查询销售订单详情表列表信息

        List<OrderDetails> orderDetails = dao.selectList(buildQueryWrapper(queryOrderDetailsDto));
        if (CollUtil.isEmpty(orderDetails) && StrUtil.isNotBlank(queryOrderDetailsDto.getArticleNo())) {
            queryOrderDetailsDto.setArticleNoSuitJoint(queryOrderDetailsDto.getArticleNo());
            queryOrderDetailsDto.setArticleNo(null);
            orderDetails = dao.selectList(buildQueryWrapper(queryOrderDetailsDto));
        }
        return orderDetails;
    }


    @Override
    public List<OrderDetails> queryBatchList(List<OrderDetailsQueryDto> orderDetailsQueryDtoList) {
        return dao.selectBatchIds(orderDetailsQueryDtoList);
    }

    /**
     * 分页查询销售订单详情表列表
     *
     * @param queryOrderDetailsDto 查询销售订单详情表dto
     * @return 销售订单详情表列表
     */
    @Override
    public PageInfo<OrderDetailsViewDto> queryOrderDetailsPage(OrderDetailsQueryDto queryOrderDetailsDto) {
        if (queryOrderDetailsDto.getIndex() != null && queryOrderDetailsDto.getSize() != null) {
            PageHelper.startPage(queryOrderDetailsDto.getIndex(), queryOrderDetailsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询销售订单详情表列表信息
        List<OrderDetails> infoList = dao.selectList(buildQueryWrapper(queryOrderDetailsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OrderDetails> srcPageInfo = new PageInfo<>(infoList);

        return OrderDetailsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<OrderDetailsViewDto> selectOrderDetailNum(String styleId) {
        return dao.selectOrderDetailNum(styleId);
    }


    @Override
    public List<OrderDetailsViewDto> selectMeasureNum(String styleId) {
        return dao.selectMeasureNum(styleId);
    }

    @Override
    public List<OrderDetailsViewDto> selectOrderIdMeasureNum(String styleId) {
        return dao.selectOrderIdMeasureNum(styleId);
    }

    /**
     * 通过款式查询订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @Override
    public List<OrderDetailsViewDto> querySumCountByModelId(OrderDetailsQueryDto queryDto) {
        QueryWrapper<OrderDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("style_id", "sum(number) as number");
        if (CollUtil.isNotEmpty(queryDto.getStyleIdList())) {
            queryWrapper.in("style_id", queryDto.getStyleIdList());
        }
        if (StrUtil.isNotBlank(queryDto.getStyleId())) {
            queryWrapper.eq("style_id", queryDto.getStyleId());
        }
        queryWrapper.groupBy("style_id");
        List<OrderDetails> orderDetails = dao.selectList(queryWrapper);
        return OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(orderDetails);
    }

    /**
     * 通过款号查询各个款的订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @Override
    public List<OrderDetailsViewDto> querySumCountByModelCode(OrderDetailsQueryDto queryDto) {
        QueryWrapper<OrderDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", 0);
        if (CollUtil.isNotEmpty(queryDto.getModelCodeList())) {
            queryWrapper.in("a.model_code", queryDto.getModelCodeList());
        }
        return dao.querySumCountByModelCode(queryWrapper);
    }

    /**
     * 通过款式主键和货号来查询订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @Override
    public List<OrderDetailsViewDto> querySumCountByModelIdAndArticleNo(OrderDetailsQueryDto queryDto) {
        QueryWrapper<OrderDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", 0);
        if (CollUtil.isNotEmpty(queryDto.getStyleIdList())) {
            queryWrapper.in("a.style_id", queryDto.getStyleIdList());
        }
        if (StrUtil.isNotBlank(queryDto.getStyleId())) {
            queryWrapper.eq("a.style_id", queryDto.getStyleId());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelCodeList())) {
            queryWrapper.in("c.model_code", queryDto.getModelCodeList());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.eq("c.model_code", queryDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryDto.getArticleNo())) {
            queryWrapper.eq("a.article_no", queryDto.getArticleNo());
        }
        return dao.querySumCountByModelIdAndArticleNo(queryWrapper);
    }

    /**
     * 组装查询销售订单详情表条件信息
     *
     * @param queryOrderDetailsDto 查询销售订单详情表dto
     * @return 查询销售订单详情表条件
     */
    private QueryWrapper<OrderDetails> buildQueryWrapper(OrderDetailsQueryDto queryOrderDetailsDto) {
        QueryWrapper<OrderDetails> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryOrderDetailsDto);

        //查询指定字段
        if (CollUtil.isNotEmpty(queryOrderDetailsDto.getSelectColumns())) {
            queryWrapper.select(queryOrderDetailsDto.getSelectColumns());
        }
        //因为下面分组原因，这边排序就按照状态排序了
        if (queryOrderDetailsDto.getSortStatus() == null || queryOrderDetailsDto.getSortStatus()) {
            queryWrapper.orderByDesc("id");
        }
        //分组
        if (CollUtil.isNotEmpty(queryOrderDetailsDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryOrderDetailsDto.getGroupByColumns());
        }

        return queryWrapper;
    }
}
