package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.SupermarketStockAddDto;
import com.cnatii.mom.common.crop.dto.modify.SupermarketStockModifyDto;
import com.cnatii.mom.common.crop.dto.query.SupermarketStockQueryDto;
import com.cnatii.mom.common.crop.dto.view.SupermarketStockViewDto;
import com.cnatii.mom.crop.entity.SupermarketStock;
import com.cnatii.mom.crop.vo.input.SupermarketStockPostVo;
import com.cnatii.mom.crop.vo.input.SupermarketStockPutVo;
import com.cnatii.mom.crop.vo.output.SupermarketStockGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketStockQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁片库存表 转换器
 * </p>
 *
 * @author csy
 * @since 2023-11-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SupermarketStockMapper {

    SupermarketStockMapper INSTANCE = Mappers.getMapper(SupermarketStockMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SupermarketStockAddDto }
     */
    SupermarketStockAddDto postVo2Dto(SupermarketStockPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SupermarketStock }
     */
    SupermarketStock addDto2Entity(SupermarketStockAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketStock }>
     */
    List<SupermarketStock> addDtoList2Entity(List<SupermarketStockAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SupermarketStockModifyDto }
     */
    SupermarketStockModifyDto putVo2Dto(SupermarketStockPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SupermarketStock }
     */
    SupermarketStock modifyDto2Entity(SupermarketStockModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SupermarketStockQueryDto }
     */
    SupermarketStockQueryDto queryVo2Dto(SupermarketStockQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SupermarketStockViewDto }
     */
    SupermarketStockViewDto entity2ViewDto(SupermarketStock source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketStockViewDto }>
     */
    List<SupermarketStockViewDto> entityList2ViewDtoList(List<SupermarketStock> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SupermarketStockGetVo }
     */
    SupermarketStockGetVo entity2Vo(SupermarketStock source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketStockGetVo }>
     */
    List<SupermarketStockGetVo> entityList2VoList(List<SupermarketStock> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SupermarketStockGetVo }
     */
    SupermarketStockGetVo viewDto2Vo(SupermarketStockViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketStockGetVo }>
     */
    List<SupermarketStockGetVo> viewDtoList2Vo(List<SupermarketStockViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SupermarketStockViewDto }>
     */
    PageInfo<SupermarketStockViewDto> entityPage2ViewPage(PageInfo<SupermarketStock> source);

    /**
     * 查询dto2添加dto
     *
     * @param stockAddDto 库存添加dto
     * @return {@link SupermarketStockQueryDto }
     */
    SupermarketStockQueryDto queryDto2AddDto(SupermarketStockAddDto stockAddDto);

    /**
     * 修改实体2 dto
     *
     * @param supermarketStock 超市存货
     * @return {@link SupermarketStockModifyDto }
     */
    SupermarketStockModifyDto modifyEntity2Dto(SupermarketStock supermarketStock);

    /**
     * 修改dto-list2实体
     *
     * @param updateStockDtoList 更新库存dto列表
     * @return {@link List }<{@link SupermarketStock }>
     */
    List<SupermarketStock> modifyDtoList2Entity(List<SupermarketStockModifyDto> updateStockDtoList);
}
