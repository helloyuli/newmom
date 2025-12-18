package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.hanger.dto.modify.OutlineSumModifyDto;
import com.cnatii.mom.common.hanger.dto.view.OutlineSumViewDto;
import com.cnatii.mom.common.product.dto.add.ReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.product.entity.ReportRecord;
import com.cnatii.mom.product.vo.input.ReportRecordPostVo;
import com.cnatii.mom.product.vo.input.ReportRecordPutVo;
import com.cnatii.mom.product.vo.output.ReportRecordGetVo;
import com.cnatii.mom.product.vo.query.ReportRecordQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 报工记录表 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ReportRecordMapper {

    ReportRecordMapper INSTANCE = Mappers.getMapper(ReportRecordMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ReportRecordAddDto }
     */
    ReportRecordAddDto postVo2Dto(ReportRecordPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ReportRecord }
     */
    ReportRecord addDto2Entity(ReportRecordAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecord }>
     */
    List<ReportRecord> addDtoList2Entity(List<ReportRecordAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ReportRecordModifyDto }
     */
    ReportRecordModifyDto putVo2Dto(ReportRecordPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ReportRecord }
     */
    ReportRecord modifyDto2Entity(ReportRecordModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ReportRecordQueryDto }
     */
    ReportRecordQueryDto queryVo2Dto(ReportRecordQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ReportRecordViewDto }
     */
    ReportRecordViewDto entity2ViewDto(ReportRecord source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordViewDto }>
     */
    List<ReportRecordViewDto> entityList2ViewDtoList(List<ReportRecord> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ReportRecordGetVo }
     */
    ReportRecordGetVo entity2Vo(ReportRecord source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordGetVo }>
     */
    List<ReportRecordGetVo> entityList2VoList(List<ReportRecord> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ReportRecordGetVo }
     */
    ReportRecordGetVo viewDto2Vo(ReportRecordViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordGetVo }>
     */
    List<ReportRecordGetVo> viewDtoList2Vo(List<ReportRecordViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ReportRecordViewDto }>
     */
    PageInfo<ReportRecordViewDto> entityPage2ViewPage(PageInfo<ReportRecord> source);

    OutlineSumModifyDto outLineSumViewDto2ModifyDto(OutlineSumViewDto source);

    PageInfo<ReportRecordGetVo> viewDtoList2VoPage(PageInfo<ReportRecordViewDto> source);
}
