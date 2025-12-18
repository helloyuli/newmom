package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.ShippingOrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.product.entity.ShippingOrderDetails;
import com.cnatii.mom.product.vo.input.ShippingOrderDetailsExcelPutVo;
import com.cnatii.mom.product.vo.input.ShippingOrderDetailsPostVo;
import com.cnatii.mom.product.vo.input.ShippingOrderDetailsPutVo;
import com.cnatii.mom.product.vo.output.ShippingOrderDetailsGetVo;
import com.cnatii.mom.product.vo.query.ShippingOrderDetailsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 发货单详情 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ShippingOrderDetailsMapper {

    ShippingOrderDetailsMapper INSTANCE = Mappers.getMapper(ShippingOrderDetailsMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ShippingOrderDetailsAddDto }
     */
    ShippingOrderDetailsAddDto postVo2Dto(ShippingOrderDetailsPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ShippingOrderDetails }
     */
    List<ShippingOrderDetailsAddDto> postVoList2DtoList(List<ShippingOrderDetailsPostVo> source);

    ShippingOrderDetails addDto2Entity(ShippingOrderDetailsAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ShippingOrderDetails }>
     */
    List<ShippingOrderDetails> addDtoList2Entity(List<ShippingOrderDetailsAddDto> source);

    List<ShippingOrderDetailsModifyDto> addDtoList2ModifyDtoList(List<ShippingOrderDetailsAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ShippingOrderDetailsModifyDto }
     */
    ShippingOrderDetailsModifyDto putVo2Dto(ShippingOrderDetailsPutVo source);

    /**
     * 查看dto2 dto
     *
     * @param source 来源
     * @return {@link ShippingOrderDetailsModifyDto }
     */
    ShippingOrderDetailsModifyDto viewDto2Dto(ShippingOrderDetailsViewDto source);

    List<ShippingOrderDetailsModifyDto> viewDtoList2DtoList(List<ShippingOrderDetailsViewDto> source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ShippingOrderDetails }
     */
    ShippingOrderDetails modifyDto2Entity(ShippingOrderDetailsModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ShippingOrderDetailsQueryDto }
     */
    ShippingOrderDetailsQueryDto queryVo2Dto(ShippingOrderDetailsQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ShippingOrderDetailsViewDto }
     */
    ShippingOrderDetailsViewDto entity2ViewDto(ShippingOrderDetails source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ShippingOrderDetailsViewDto }>
     */
    List<ShippingOrderDetailsViewDto> entityList2ViewDtoList(List<ShippingOrderDetails> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ShippingOrderDetailsGetVo }
     */
    ShippingOrderDetailsGetVo entity2Vo(ShippingOrderDetails source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ShippingOrderDetailsGetVo }>
     */
    List<ShippingOrderDetailsGetVo> entityList2VoList(List<ShippingOrderDetails> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ShippingOrderDetailsGetVo }
     */
    ShippingOrderDetailsGetVo viewDto2Vo(ShippingOrderDetailsViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ShippingOrderDetailsGetVo }>
     */
    List<ShippingOrderDetailsGetVo> viewDtoList2Vo(List<ShippingOrderDetailsViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ShippingOrderDetailsViewDto }>
     */
    PageInfo<ShippingOrderDetailsViewDto> entityPage2ViewPage(PageInfo<ShippingOrderDetails> source);

    /**
     * 将dto添加到excel列表2实体
     *
     * @param importList 导入列表
     * @return {@link List }<{@link ShippingOrderDetailsAddDto }>
     */
    List<ShippingOrderDetailsAddDto> addDtoExcelList2Entity(List<ShippingOrderDetailsExcelPutVo> importList);
}
