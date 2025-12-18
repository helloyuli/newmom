package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.AccountingDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.AccountingDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.AccountingDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.AccountingDetailViewDto;
import com.cnatii.mom.report.entity.AccountingDetail;
import com.cnatii.mom.report.vo.input.AccountingDetailPostVo;
import com.cnatii.mom.report.vo.input.AccountingDetailPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiAccountingDetailVo;
import com.cnatii.mom.report.vo.output.AccountingDetailGetVo;
import com.cnatii.mom.report.vo.query.AccountingDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 核算明细表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AccountingDetailMapper {

    AccountingDetailMapper INSTANCE = Mappers.getMapper(AccountingDetailMapper.class);

    AccountingDetailAddDto postVo2Dto(AccountingDetailPostVo source);

    AccountingDetail addDto2Entity(AccountingDetailAddDto source);

    List<AccountingDetail> addDtoList2Entity(List<AccountingDetailAddDto> source);

    AccountingDetailModifyDto putVo2Dto(AccountingDetailPutVo source);

    AccountingDetail modifyDto2Entity(AccountingDetailModifyDto source);

    AccountingDetailQueryDto queryVo2Dto(AccountingDetailQueryVo source);

    AccountingDetailViewDto entity2ViewDto(AccountingDetail source);

    List<AccountingDetailViewDto> entityList2ViewDtoList(List<AccountingDetail> source);

    AccountingDetailGetVo entity2Vo(AccountingDetail source);

    List<AccountingDetailGetVo> entityList2VoList(List<AccountingDetail> source);

    AccountingDetailGetVo viewDto2Vo(AccountingDetailViewDto source);

    List<AccountingDetailGetVo> viewDtoList2Vo(List<AccountingDetailViewDto> source);

    PageInfo<AccountingDetailViewDto> entityPage2ViewPage(PageInfo<AccountingDetail> source);

    List<AccountingDetailAddDto> easyPoiList2AddList(List<EasyPoiAccountingDetailVo> source);

    List<EasyPoiAccountingDetailVo> entityList2PoiList(List<AccountingDetail> source);

}
