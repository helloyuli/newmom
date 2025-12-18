package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.OutInReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutInReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutInReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutInReceiptViewDto;
import com.cnatii.mom.wms.entity.OutInReceipt;
import com.cnatii.mom.wms.vo.input.OutInReceiptPostVo;
import com.cnatii.mom.wms.vo.input.OutInReceiptPutVo;
import com.cnatii.mom.wms.vo.output.OutInReceiptGetVo;
import com.cnatii.mom.wms.vo.query.OutInReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * WMS出入库汇总 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-06-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OutInReceiptMapper {

    OutInReceiptMapper INSTANCE = Mappers.getMapper(OutInReceiptMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OutInReceiptAddDto }
     */
    OutInReceiptAddDto postVo2Dto(OutInReceiptPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OutInReceipt }
     */
    OutInReceipt addDto2Entity(OutInReceiptAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OutInReceipt }>
     */
    List<OutInReceipt> addDtoList2Entity(List<OutInReceiptAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OutInReceiptModifyDto }
     */
    OutInReceiptModifyDto putVo2Dto(OutInReceiptPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OutInReceipt }
     */
    OutInReceipt modifyDto2Entity(OutInReceiptModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OutInReceiptQueryDto }
     */
    OutInReceiptQueryDto queryVo2Dto(OutInReceiptQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OutInReceiptViewDto }
     */
    OutInReceiptViewDto entity2ViewDto(OutInReceipt source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutInReceiptViewDto }>
     */
    List<OutInReceiptViewDto> entityList2ViewDtoList(List<OutInReceipt> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OutInReceiptGetVo }
     */
    OutInReceiptGetVo entity2Vo(OutInReceipt source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutInReceiptGetVo }>
     */
    List<OutInReceiptGetVo> entityList2VoList(List<OutInReceipt> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OutInReceiptGetVo }
     */
    OutInReceiptGetVo viewDto2Vo(OutInReceiptViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutInReceiptGetVo }>
     */
    List<OutInReceiptGetVo> viewDtoList2Vo(List<OutInReceiptViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OutInReceiptViewDto }>
     */
    PageInfo<OutInReceiptViewDto> entityPage2ViewPage(PageInfo<OutInReceipt> source);
}
