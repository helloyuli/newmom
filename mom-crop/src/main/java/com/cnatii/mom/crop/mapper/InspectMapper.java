package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InspectAddDto;
import com.cnatii.mom.common.crop.dto.modify.InspectModifyDto;
import com.cnatii.mom.common.crop.dto.query.InspectQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectViewDto;
import com.cnatii.mom.crop.entity.Inspect;
import com.cnatii.mom.crop.vo.input.InspectPostVo;
import com.cnatii.mom.crop.vo.input.InspectPutVo;
import com.cnatii.mom.crop.vo.output.InspectGetVo;
import com.cnatii.mom.crop.vo.output.InspectReportVo;
import com.cnatii.mom.crop.vo.query.InspectQueryReportVo;
import com.cnatii.mom.crop.vo.query.InspectQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪检验 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InspectMapper {

    InspectMapper INSTANCE = Mappers.getMapper(InspectMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InspectAddDto }
     */
    InspectAddDto postVo2Dto(InspectPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Inspect }
     */
    Inspect addDto2Entity(InspectAddDto source);

    /**
     * dto列表转换实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link Inspect }>
     */
    List<Inspect> addDtoList2Entity(List<InspectAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InspectModifyDto }
     */
    InspectModifyDto putVo2Dto(InspectPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Inspect }
     */
    Inspect modifyDto2Entity(InspectModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InspectQueryDto }
     */
    InspectQueryDto queryVo2Dto(InspectQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InspectViewDto }
     */
    InspectViewDto entity2ViewDto(Inspect source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InspectViewDto }>
     */
    List<InspectViewDto> entityList2ViewDtoList(List<Inspect> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InspectGetVo }
     */
    InspectGetVo entity2Vo(Inspect source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InspectGetVo }>
     */
    List<InspectGetVo> entityList2VoList(List<Inspect> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link InspectGetVo }
     */
    InspectGetVo viewDto2Vo(InspectViewDto source);

    /**
     * vo转dto
     *
     * @param source 来源
     * @return {@link InspectQueryDto }
     */
    InspectQueryDto vo2Dto(InspectQueryReportVo source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InspectGetVo }>
     */
    List<InspectGetVo> viewDtoList2Vo(List<InspectViewDto> source);


    /**
     * 实体分页转换viewDto分页
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InspectViewDto }>
     */
    PageInfo<InspectViewDto> entityPage2ViewPage(PageInfo<Inspect> source);

    /**
     * viewDto分页转报告分页
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InspectReportVo }>
     */
    PageInfo<InspectReportVo> inspectViewPage2ReportPage(PageInfo<InspectViewDto> source);

    /**
     * 实体列表转报告列表
     *
     * @param source 来源
     * @return {@link List }<{@link InspectReportVo }>
     */
    List<InspectReportVo> entityList2ReportList(List<Inspect> source);

}
