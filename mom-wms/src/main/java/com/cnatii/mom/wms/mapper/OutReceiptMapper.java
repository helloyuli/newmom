package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.OutReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptViewDto;
import com.cnatii.mom.wms.entity.OutReceipt;
import com.cnatii.mom.wms.vo.input.OutReceiptPostVo;
import com.cnatii.mom.wms.vo.input.OutReceiptPutVo;
import com.cnatii.mom.wms.vo.output.OutReceiptGetVo;
import com.cnatii.mom.wms.vo.query.OutReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * WMS出库单 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OutReceiptMapper {

    OutReceiptMapper INSTANCE = Mappers.getMapper(OutReceiptMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OutReceiptAddDto }
     */
    OutReceiptAddDto postVo2Dto(OutReceiptPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OutReceipt }
     */
    OutReceipt addDto2Entity(OutReceiptAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OutReceipt }>
     */
    List<OutReceipt> addDtoList2Entity(List<OutReceiptAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OutReceiptModifyDto }
     */
    OutReceiptModifyDto putVo2Dto(OutReceiptPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OutReceipt }
     */
    OutReceipt modifyDto2Entity(OutReceiptModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OutReceiptQueryDto }
     */
    OutReceiptQueryDto queryVo2Dto(OutReceiptQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OutReceiptViewDto }
     */
    OutReceiptViewDto entity2ViewDto(OutReceipt source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutReceiptViewDto }>
     */
    List<OutReceiptViewDto> entityList2ViewDtoList(List<OutReceipt> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OutReceiptGetVo }
     */
    OutReceiptGetVo entity2Vo(OutReceipt source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutReceiptGetVo }>
     */
    List<OutReceiptGetVo> entityList2VoList(List<OutReceipt> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OutReceiptGetVo }
     */
    OutReceiptGetVo viewDto2Vo(OutReceiptViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutReceiptGetVo }>
     */
    List<OutReceiptGetVo> viewDtoList2Vo(List<OutReceiptViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OutReceiptViewDto }>
     */
    PageInfo<OutReceiptViewDto> entityPage2ViewPage(PageInfo<OutReceipt> source);
}
