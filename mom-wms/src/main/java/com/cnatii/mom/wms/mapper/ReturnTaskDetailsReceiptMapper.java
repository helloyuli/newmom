package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.ReturnTaskDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.ReturnTaskDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskDetailsReceiptViewDto;
import com.cnatii.mom.wms.entity.ReturnTaskDetailsReceipt;
import com.cnatii.mom.wms.vo.input.ReturnTaskDetailsReceiptPostVo;
import com.cnatii.mom.wms.vo.input.ReturnTaskDetailsReceiptPutVo;
import com.cnatii.mom.wms.vo.output.ReturnTaskDetailsReceiptGetVo;
import com.cnatii.mom.wms.vo.query.ReturnTaskDetailsReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 退货任务明细(退货单) 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ReturnTaskDetailsReceiptMapper {

    ReturnTaskDetailsReceiptMapper INSTANCE = Mappers.getMapper(ReturnTaskDetailsReceiptMapper.class);

    ReturnTaskDetailsReceiptAddDto postVo2Dto(ReturnTaskDetailsReceiptPostVo source);

    ReturnTaskDetailsReceipt addDto2Entity(ReturnTaskDetailsReceiptAddDto source);

    List<ReturnTaskDetailsReceipt> addDtoList2Entity(List<ReturnTaskDetailsReceiptAddDto> source);

    ReturnTaskDetailsReceiptModifyDto putVo2Dto(ReturnTaskDetailsReceiptPutVo source);

    ReturnTaskDetailsReceipt modifyDto2Entity(ReturnTaskDetailsReceiptModifyDto source);

    ReturnTaskDetailsReceiptQueryDto queryVo2Dto(ReturnTaskDetailsReceiptQueryVo source);

    ReturnTaskDetailsReceiptViewDto entity2ViewDto(ReturnTaskDetailsReceipt source);

    List<ReturnTaskDetailsReceiptViewDto> entityList2ViewDtoList(List<ReturnTaskDetailsReceipt> source);

    ReturnTaskDetailsReceiptGetVo entity2Vo(ReturnTaskDetailsReceipt source);

    List<ReturnTaskDetailsReceiptGetVo> entityList2VoList(List<ReturnTaskDetailsReceipt> source);

    ReturnTaskDetailsReceiptGetVo viewDto2Vo(ReturnTaskDetailsReceiptViewDto source);

    List<ReturnTaskDetailsReceiptGetVo> viewDtoList2Vo(List<ReturnTaskDetailsReceiptViewDto> source);

    PageInfo<ReturnTaskDetailsReceiptViewDto> entityPage2ViewPage(PageInfo<ReturnTaskDetailsReceipt> source);
}
