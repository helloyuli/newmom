package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.SalesOrderHisAddDto;
import com.cnatii.mom.common.product.dto.modify.SalesOrderHisModifyDto;
import com.cnatii.mom.common.product.dto.query.SalesOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.view.SalesOrderHisViewDto;
import com.cnatii.mom.product.entity.SalesOrderHis;
import com.cnatii.mom.product.vo.input.SalesOrderHisPostVo;
import com.cnatii.mom.product.vo.input.SalesOrderHisPutVo;
import com.cnatii.mom.product.vo.output.SalesOrderHisGetVo;
import com.cnatii.mom.product.vo.query.SalesOrderHisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 销售订单变更记录 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SalesOrderHisMapper {


    SalesOrderHisMapper INSTANCE = Mappers.getMapper(SalesOrderHisMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SalesOrderHisAddDto }
     */
    SalesOrderHisAddDto postVo2Dto(SalesOrderHisPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SalesOrderHis }
     */
    SalesOrderHis addDto2Entity(SalesOrderHisAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SalesOrderHis }>
     */
    List<SalesOrderHis> addDtoList2Entity(List<SalesOrderHisAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SalesOrderHisModifyDto }
     */
    SalesOrderHisModifyDto putVo2Dto(SalesOrderHisPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SalesOrderHis }
     */
    SalesOrderHis modifyDto2Entity(SalesOrderHisModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SalesOrderHisQueryDto }
     */
    SalesOrderHisQueryDto queryVo2Dto(SalesOrderHisQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link SalesOrderHisViewDto }
     */
    SalesOrderHisViewDto entity2ViewDto(SalesOrderHis source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SalesOrderHisViewDto }>
     */
    List<SalesOrderHisViewDto> entityList2ViewDtoList(List<SalesOrderHis> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SalesOrderHisGetVo }
     */
    SalesOrderHisGetVo entity2Vo(SalesOrderHis source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SalesOrderHisGetVo }>
     */
    List<SalesOrderHisGetVo> entityList2VoList(List<SalesOrderHis> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link SalesOrderHisGetVo }
     */
    SalesOrderHisGetVo viewDto2Vo(SalesOrderHisViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SalesOrderHisGetVo }>
     */
    List<SalesOrderHisGetVo> viewDtoList2Vo(List<SalesOrderHisViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SalesOrderHisViewDto }>
     */
    PageInfo<SalesOrderHisViewDto> entityPage2ViewPage(PageInfo<SalesOrderHis> source);
}
