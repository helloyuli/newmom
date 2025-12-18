package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ReportRecordCropAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropViewDto;
import com.cnatii.mom.product.entity.ReportRecordCrop;
import com.cnatii.mom.product.vo.input.ReportRecordCropPostVo;
import com.cnatii.mom.product.vo.input.ReportRecordCropPutVo;
import com.cnatii.mom.product.vo.output.ReportRecordCropGetVo;
import com.cnatii.mom.product.vo.query.ReportRecordCropQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 配套线外报工记录表 转换器
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ReportRecordCropMapper {

    ReportRecordCropMapper INSTANCE = Mappers.getMapper(ReportRecordCropMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ReportRecordCropAddDto }
     */
    ReportRecordCropAddDto postVo2Dto(ReportRecordCropPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ReportRecordCrop }
     */
    ReportRecordCrop addDto2Entity(ReportRecordCropAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordCrop }>
     */
    List<ReportRecordCrop> addDtoList2Entity(List<ReportRecordCropAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ReportRecordCropModifyDto }
     */
    ReportRecordCropModifyDto putVo2Dto(ReportRecordCropPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ReportRecordCrop }
     */
    ReportRecordCrop modifyDto2Entity(ReportRecordCropModifyDto source);
    List<ReportRecordCrop> modifyDtoList2EntityList(List<ReportRecordCropModifyDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ReportRecordCropQueryDto }
     */
    ReportRecordCropQueryDto queryVo2Dto(ReportRecordCropQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ReportRecordCropViewDto }
     */
    ReportRecordCropViewDto entity2ViewDto(ReportRecordCrop source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    List<ReportRecordCropViewDto> entityList2ViewDtoList(List<ReportRecordCrop> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ReportRecordCropGetVo }
     */
    ReportRecordCropGetVo entity2Vo(ReportRecordCrop source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordCropGetVo }>
     */
    List<ReportRecordCropGetVo> entityList2VoList(List<ReportRecordCrop> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ReportRecordCropGetVo }
     */
    ReportRecordCropGetVo viewDto2Vo(ReportRecordCropViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordCropGetVo }>
     */
    List<ReportRecordCropGetVo> viewDtoList2Vo(List<ReportRecordCropViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ReportRecordCropViewDto }>
     */
    PageInfo<ReportRecordCropViewDto> entityPage2ViewPage(PageInfo<ReportRecordCrop> source);
}
