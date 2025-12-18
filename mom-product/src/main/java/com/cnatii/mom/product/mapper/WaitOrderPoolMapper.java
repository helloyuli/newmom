package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.WaitOrderPoolAddDto;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolQueryDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolViewDto;
import com.cnatii.mom.product.entity.WaitOrderPool;
import com.cnatii.mom.product.vo.input.WaitOrderPoolPostVo;
import com.cnatii.mom.product.vo.input.WaitOrderPoolPutVo;
import com.cnatii.mom.product.vo.output.WaitOrderPoolGetVo;
import com.cnatii.mom.product.vo.query.WaitOrderPoolQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 待排产订单池主表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WaitOrderPoolMapper {

    WaitOrderPoolMapper INSTANCE = Mappers.getMapper(WaitOrderPoolMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link WaitOrderPoolAddDto }
     */
    WaitOrderPoolAddDto postVo2Dto(WaitOrderPoolPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link WaitOrderPool }
     */
    WaitOrderPool addDto2Entity(WaitOrderPoolAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link WaitOrderPool }>
     */
    List<WaitOrderPool> addDtoList2Entity(List<WaitOrderPoolAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link WaitOrderPoolModifyDto }
     */
    WaitOrderPoolModifyDto putVo2Dto(WaitOrderPoolPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link WaitOrderPool }
     */
    WaitOrderPool modifyDto2Entity(WaitOrderPoolModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link WaitOrderPoolQueryDto }
     */
    WaitOrderPoolQueryDto queryVo2Dto(WaitOrderPoolQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link WaitOrderPoolViewDto }
     */
    WaitOrderPoolViewDto entity2ViewDto(WaitOrderPool source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WaitOrderPoolViewDto }>
     */
    List<WaitOrderPoolViewDto> entityList2ViewDtoList(List<WaitOrderPool> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WaitOrderPoolGetVo }
     */
    WaitOrderPoolGetVo entity2Vo(WaitOrderPool source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WaitOrderPoolGetVo }>
     */
    List<WaitOrderPoolGetVo> entityList2VoList(List<WaitOrderPool> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WaitOrderPoolGetVo }
     */
    WaitOrderPoolGetVo viewDto2Vo(WaitOrderPoolViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WaitOrderPoolGetVo }>
     */
    List<WaitOrderPoolGetVo> viewDtoList2Vo(List<WaitOrderPoolViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link WaitOrderPoolViewDto }>
     */
    PageInfo<WaitOrderPoolViewDto> entityPage2ViewPage(PageInfo<WaitOrderPool> source);
}
