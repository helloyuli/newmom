package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.TransferReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.TransferReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.TransferReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.TransferReceiptViewDto;
import com.cnatii.mom.wms.entity.TransferReceipt;
import com.cnatii.mom.wms.vo.input.TransferReceiptPostVo;
import com.cnatii.mom.wms.vo.input.TransferReceiptPutVo;
import com.cnatii.mom.wms.vo.output.TransferReceiptGetVo;
import com.cnatii.mom.wms.vo.query.TransferReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 物料调拨单 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface TransferReceiptMapper {

    TransferReceiptMapper INSTANCE = Mappers.getMapper(TransferReceiptMapper.class);

    TransferReceiptAddDto postVo2Dto(TransferReceiptPostVo source);

    TransferReceipt addDto2Entity(TransferReceiptAddDto source);

    TransferReceiptQueryDto queryDto2Entity(TransferReceiptAddDto source);

    TransferReceiptQueryDto queryDto2EntityTo(TransferReceipt source);

    List<TransferReceipt> addDtoList2Entity(List<TransferReceiptAddDto> source);

    TransferReceiptModifyDto putVo2Dto(TransferReceiptPutVo source);

    TransferReceipt modifyDto2Entity(TransferReceiptModifyDto source);

    TransferReceiptQueryDto queryVo2Dto(TransferReceiptQueryVo source);

    TransferReceiptViewDto entity2ViewDto(TransferReceipt source);

    List<TransferReceiptViewDto> entityList2ViewDtoList(List<TransferReceipt> source);

    TransferReceiptGetVo entity2Vo(TransferReceipt source);

    List<TransferReceiptGetVo> entityList2VoList(List<TransferReceipt> source);

    TransferReceiptGetVo viewDto2Vo(TransferReceiptViewDto source);

    List<TransferReceiptGetVo> viewDtoList2Vo(List<TransferReceiptViewDto> source);

    PageInfo<TransferReceiptViewDto> entityPage2ViewPage(PageInfo<TransferReceipt> source);
}
