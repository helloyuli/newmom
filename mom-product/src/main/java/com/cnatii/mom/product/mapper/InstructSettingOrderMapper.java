package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.InstructSettingOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingOrderViewDto;
import com.cnatii.mom.product.entity.InstructSettingOrder;
import com.cnatii.mom.product.vo.input.InstructSettingOrderPostVo;
import com.cnatii.mom.product.vo.input.InstructSettingOrderPutVo;
import com.cnatii.mom.product.vo.output.InstructSettingOrderGetVo;
import com.cnatii.mom.product.vo.query.InstructSettingOrderQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工作指令单裁款式国家订单 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructSettingOrderMapper {

    InstructSettingOrderMapper INSTANCE = Mappers.getMapper(InstructSettingOrderMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSettingOrderAddDto }
     */
    InstructSettingOrderAddDto postVo2Dto(InstructSettingOrderPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructSettingOrder }
     */
    InstructSettingOrder addDto2Entity(InstructSettingOrderAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSettingOrder }>
     */
    List<InstructSettingOrder> addDtoList2Entity(List<InstructSettingOrderAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSettingOrderModifyDto }
     */
    InstructSettingOrderModifyDto putVo2Dto(InstructSettingOrderPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructSettingOrder }
     */
    InstructSettingOrder modifyDto2Entity(InstructSettingOrderModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSettingOrderQueryDto }
     */
    InstructSettingOrderQueryDto queryVo2Dto(InstructSettingOrderQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructSettingOrderViewDto }
     */
    InstructSettingOrderViewDto entity2ViewDto(InstructSettingOrder source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSettingOrderViewDto }>
     */
    List<InstructSettingOrderViewDto> entityList2ViewDtoList(List<InstructSettingOrder> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructSettingOrderGetVo }
     */
    InstructSettingOrderGetVo entity2Vo(InstructSettingOrder source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSettingOrderGetVo }>
     */
    List<InstructSettingOrderGetVo> entityList2VoList(List<InstructSettingOrder> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructSettingOrderGetVo }
     */
    InstructSettingOrderGetVo viewDto2Vo(InstructSettingOrderViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSettingOrderGetVo }>
     */
    List<InstructSettingOrderGetVo> viewDtoList2Vo(List<InstructSettingOrderViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructSettingOrderViewDto }>
     */
    PageInfo<InstructSettingOrderViewDto> entityPage2ViewPage(PageInfo<InstructSettingOrder> source);
}
