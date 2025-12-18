package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.ReturnTaskReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.ReturnTaskReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskReceiptViewDto;
import com.cnatii.mom.wms.entity.ReturnTaskReceipt;
import com.cnatii.mom.wms.vo.input.ReturnTaskReceiptPostVo;
import com.cnatii.mom.wms.vo.input.ReturnTaskReceiptPutVo;
import com.cnatii.mom.wms.vo.output.ReturnTaskReceiptGetVo;
import com.cnatii.mom.wms.vo.query.ReturnTaskReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 退货任务 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ReturnTaskReceiptMapper {

    ReturnTaskReceiptMapper INSTANCE = Mappers.getMapper(ReturnTaskReceiptMapper.class);

    ReturnTaskReceiptAddDto postVo2Dto(ReturnTaskReceiptPostVo source);

    ReturnTaskReceipt addDto2Entity(ReturnTaskReceiptAddDto source);

    List<ReturnTaskReceipt> addDtoList2Entity(List<ReturnTaskReceiptAddDto> source);

    ReturnTaskReceiptModifyDto putVo2Dto(ReturnTaskReceiptPutVo source);

    ReturnTaskReceipt modifyDto2Entity(ReturnTaskReceiptModifyDto source);

    ReturnTaskReceiptQueryDto queryVo2Dto(ReturnTaskReceiptQueryVo source);

    ReturnTaskReceiptViewDto entity2ViewDto(ReturnTaskReceipt source);

    List<ReturnTaskReceiptViewDto> entityList2ViewDtoList(List<ReturnTaskReceipt> source);

    ReturnTaskReceiptGetVo entity2Vo(ReturnTaskReceipt source);

    List<ReturnTaskReceiptGetVo> entityList2VoList(List<ReturnTaskReceipt> source);

    ReturnTaskReceiptGetVo viewDto2Vo(ReturnTaskReceiptViewDto source);

    List<ReturnTaskReceiptGetVo> viewDtoList2Vo(List<ReturnTaskReceiptViewDto> source);

    PageInfo<ReturnTaskReceiptViewDto> entityPage2ViewPage(PageInfo<ReturnTaskReceipt> source);
}
