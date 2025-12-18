package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.OutReceiptDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutReceiptDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptDetailViewDto;
import com.cnatii.mom.wms.entity.OutReceiptDetail;
import com.cnatii.mom.wms.vo.input.OutReceiptDetailPostVo;
import com.cnatii.mom.wms.vo.input.OutReceiptDetailPutVo;
import com.cnatii.mom.wms.vo.output.OutReceiptDetailGetVo;
import com.cnatii.mom.wms.vo.query.OutReceiptDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 出库单明细 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OutReceiptDetailMapper {

    OutReceiptDetailMapper INSTANCE = Mappers.getMapper(OutReceiptDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OutReceiptDetailAddDto }
     */
    OutReceiptDetailAddDto postVo2Dto(OutReceiptDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OutReceiptDetail }
     */
    OutReceiptDetail addDto2Entity(OutReceiptDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OutReceiptDetail }>
     */
    List<OutReceiptDetail> addDtoList2Entity(List<OutReceiptDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OutReceiptDetailModifyDto }
     */
    OutReceiptDetailModifyDto putVo2Dto(OutReceiptDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OutReceiptDetail }
     */
    OutReceiptDetail modifyDto2Entity(OutReceiptDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OutReceiptDetailQueryDto }
     */
    OutReceiptDetailQueryDto queryVo2Dto(OutReceiptDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OutReceiptDetailViewDto }
     */
    OutReceiptDetailViewDto entity2ViewDto(OutReceiptDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutReceiptDetailViewDto }>
     */
    List<OutReceiptDetailViewDto> entityList2ViewDtoList(List<OutReceiptDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OutReceiptDetailGetVo }
     */
    OutReceiptDetailGetVo entity2Vo(OutReceiptDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutReceiptDetailGetVo }>
     */
    List<OutReceiptDetailGetVo> entityList2VoList(List<OutReceiptDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OutReceiptDetailGetVo }
     */
    OutReceiptDetailGetVo viewDto2Vo(OutReceiptDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutReceiptDetailGetVo }>
     */
    List<OutReceiptDetailGetVo> viewDtoList2Vo(List<OutReceiptDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OutReceiptDetailViewDto }>
     */
    PageInfo<OutReceiptDetailViewDto> entityPage2ViewPage(PageInfo<OutReceiptDetail> source);
}
