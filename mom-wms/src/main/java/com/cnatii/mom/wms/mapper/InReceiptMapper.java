package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.InReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.InReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.InReceiptViewDto;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.vo.input.InReceiptPostVo;
import com.cnatii.mom.wms.vo.input.InReceiptPutVo;
import com.cnatii.mom.wms.vo.output.InReceiptGetVo;
import com.cnatii.mom.wms.vo.query.InReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * WMS入库单主表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InReceiptMapper {

    InReceiptMapper INSTANCE = Mappers.getMapper(InReceiptMapper.class);

    InReceiptAddDto postVo2Dto(InReceiptPostVo source);

    InReceipt addDto2Entity(InReceiptAddDto source);

    List<InReceipt> addDtoList2Entity(List<InReceiptAddDto> source);

    List<InReceipt> addModifyDtoList2Entity(List<InReceiptModifyDto> source);

    InReceiptModifyDto putVo2Dto(InReceiptPutVo source);

    List<InReceiptModifyDto> putVoList2DtoList(List<InReceiptPutVo> source);

    InReceipt modifyDto2Entity(InReceiptModifyDto source);

    InReceiptQueryDto queryVo2Dto(InReceiptQueryVo source);

    InReceiptViewDto entity2ViewDto(InReceipt source);

    List<InReceiptViewDto> entityList2ViewDtoList(List<InReceipt> source);

    InReceiptGetVo entity2Vo(InReceipt source);

    List<InReceiptGetVo> entityList2VoList(List<InReceipt> source);

    InReceiptGetVo viewDto2Vo(InReceiptViewDto source);

    List<InReceiptGetVo> viewDtoList2Vo(List<InReceiptViewDto> source);

    PageInfo<InReceiptViewDto> entityPage2ViewPage(PageInfo<InReceipt> source);
}
