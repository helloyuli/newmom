package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.DeliveryReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.vo.input.DeliveryReceiptPostVo;
import com.cnatii.mom.wms.vo.input.DeliveryReceiptPutVo;
import com.cnatii.mom.wms.vo.output.DeliveryReceiptGetVo;
import com.cnatii.mom.wms.vo.query.DeliveryReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * WMS收货单主表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DeliveryReceiptMapper {

    DeliveryReceiptMapper INSTANCE = Mappers.getMapper(DeliveryReceiptMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DeliveryReceiptAddDto }
     */
    DeliveryReceiptAddDto postVo2Dto(DeliveryReceiptPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link DeliveryReceipt }
     */
    DeliveryReceipt addDto2Entity(DeliveryReceiptAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link DeliveryReceipt }>
     */
    List<DeliveryReceipt> addDtoList2Entity(List<DeliveryReceiptAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DeliveryReceiptModifyDto }
     */
    DeliveryReceiptModifyDto putVo2Dto(DeliveryReceiptPutVo source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DeliveryReceiptModifyDto }
     */
    List<DeliveryReceiptModifyDto> putVoList2DtoList(List<DeliveryReceiptPutVo> source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link DeliveryReceipt }
     */
    DeliveryReceipt modifyDto2Entity(DeliveryReceiptModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DeliveryReceiptQueryDto }
     */
    DeliveryReceiptQueryDto queryVo2Dto(DeliveryReceiptQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DeliveryReceiptViewDto }
     */
    DeliveryReceiptViewDto entity2ViewDto(DeliveryReceipt source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeliveryReceiptViewDto }>
     */
    List<DeliveryReceiptViewDto> entityList2ViewDtoList(List<DeliveryReceipt> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DeliveryReceiptGetVo }
     */
    DeliveryReceiptGetVo entity2Vo(DeliveryReceipt source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeliveryReceiptGetVo }>
     */
    List<DeliveryReceiptGetVo> entityList2VoList(List<DeliveryReceipt> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DeliveryReceiptGetVo }
     */
    DeliveryReceiptGetVo viewDto2Vo(DeliveryReceiptViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeliveryReceiptGetVo }>
     */
    List<DeliveryReceiptGetVo> viewDtoList2Vo(List<DeliveryReceiptViewDto> source);

    /**
     * 查看dto列表2实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeliveryReceipt }>
     */
    List<DeliveryReceipt> viewDtoList2EntityList(List<DeliveryReceiptViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DeliveryReceiptViewDto }>
     */
    PageInfo<DeliveryReceiptViewDto> entityPage2ViewPage(PageInfo<DeliveryReceipt> source);
}
