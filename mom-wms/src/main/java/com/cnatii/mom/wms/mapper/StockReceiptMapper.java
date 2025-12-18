package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.StockReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.StockReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import com.cnatii.mom.wms.entity.StockReceipt;
import com.cnatii.mom.wms.vo.input.StockReceiptPostVo;
import com.cnatii.mom.wms.vo.input.StockReceiptPutVo;
import com.cnatii.mom.wms.vo.output.StockReceiptGetVo;
import com.cnatii.mom.wms.vo.query.StockReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * WMS库存表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StockReceiptMapper {

    StockReceiptMapper INSTANCE = Mappers.getMapper(StockReceiptMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link StockReceiptAddDto }
     */
    StockReceiptAddDto postVo2Dto(StockReceiptPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link StockReceipt }
     */
    StockReceipt addDto2Entity(StockReceiptAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link StockReceipt }>
     */
    List<StockReceipt> addDtoList2Entity(List<StockReceiptAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link StockReceiptModifyDto }
     */
    StockReceiptModifyDto putVo2Dto(StockReceiptPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link StockReceipt }
     */
    StockReceipt modifyDto2Entity(StockReceiptModifyDto source);

    /**
     * 修改dto列表2实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link StockReceipt }>
     */
    List<StockReceipt> modifyDtoList2EntityList(List<StockReceiptModifyDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link StockReceiptQueryDto }
     */
    StockReceiptQueryDto queryVo2Dto(StockReceiptQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link StockReceiptViewDto }
     */
    StockReceiptViewDto entity2ViewDto(StockReceipt source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link StockReceiptViewDto }>
     */
    List<StockReceiptViewDto> entityList2ViewDtoList(List<StockReceipt> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link StockReceiptGetVo }
     */
    StockReceiptGetVo entity2Vo(StockReceipt source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StockReceiptGetVo }>
     */
    List<StockReceiptGetVo> entityList2VoList(List<StockReceipt> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link StockReceiptGetVo }
     */
    StockReceiptGetVo viewDto2Vo(StockReceiptViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StockReceiptGetVo }>
     */
    List<StockReceiptGetVo> viewDtoList2Vo(List<StockReceiptViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link StockReceiptViewDto }>
     */
    PageInfo<StockReceiptViewDto> entityPage2ViewPage(PageInfo<StockReceipt> source);
}
