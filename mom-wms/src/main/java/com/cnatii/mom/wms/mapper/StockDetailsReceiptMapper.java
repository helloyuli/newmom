package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.StockDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.StockDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.StockDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.wms.entity.StockDetailsReceipt;
import com.cnatii.mom.wms.vo.input.StockDetailsReceiptPostVo;
import com.cnatii.mom.wms.vo.input.StockDetailsReceiptPutVo;
import com.cnatii.mom.wms.vo.output.StockDetailsReceiptGetVo;
import com.cnatii.mom.wms.vo.query.StockDetailsReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 库存详情表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StockDetailsReceiptMapper {

    StockDetailsReceiptMapper INSTANCE = Mappers.getMapper(StockDetailsReceiptMapper.class);

    StockDetailsReceiptAddDto postVo2Dto(StockDetailsReceiptPostVo source);

    StockDetailsReceipt addDto2Entity(StockDetailsReceiptAddDto source);

    List<StockDetailsReceipt> addDtoList2Entity(List<StockDetailsReceiptAddDto> source);

    StockDetailsReceiptModifyDto putVo2Dto(StockDetailsReceiptPutVo source);

    List<StockDetailsReceiptModifyDto> putVoList2DtoList(List<StockDetailsReceiptViewDto> source);

    StockDetailsReceipt modifyDto2Entity(StockDetailsReceiptModifyDto source);

    List<StockDetailsReceipt> modifyDtoList2EntityList(List<StockDetailsReceiptModifyDto> source);

    StockDetailsReceiptQueryDto queryVo2Dto(StockDetailsReceiptQueryVo source);

    StockDetailsReceiptViewDto entity2ViewDto(StockDetailsReceipt source);

    List<StockDetailsReceiptViewDto> entityList2ViewDtoList(List<StockDetailsReceipt> source);

    StockDetailsReceiptGetVo entity2Vo(StockDetailsReceipt source);

    List<StockDetailsReceiptGetVo> entityList2VoList(List<StockDetailsReceipt> source);

    StockDetailsReceiptGetVo viewDto2Vo(StockDetailsReceiptViewDto source);

    List<StockDetailsReceiptGetVo> viewDtoList2Vo(List<StockDetailsReceiptViewDto> source);

    PageInfo<StockDetailsReceiptViewDto> entityPage2ViewPage(PageInfo<StockDetailsReceipt> source);
}
