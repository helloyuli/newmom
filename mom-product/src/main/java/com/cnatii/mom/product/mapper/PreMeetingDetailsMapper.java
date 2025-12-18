package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PreMeetingDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingDetailsViewDto;
import com.cnatii.mom.product.entity.PreMeetingDetails;
import com.cnatii.mom.product.vo.input.PreMeetingDetailsPostVo;
import com.cnatii.mom.product.vo.input.PreMeetingDetailsPutVo;
import com.cnatii.mom.product.vo.output.PreMeetingDetailsGetVo;
import com.cnatii.mom.product.vo.query.PreMeetingDetailsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前会议记录-会议记录明细 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PreMeetingDetailsMapper {


    PreMeetingDetailsMapper INSTANCE = Mappers.getMapper(PreMeetingDetailsMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PreMeetingDetailsAddDto }
     */
    PreMeetingDetailsAddDto postVo2Dto(PreMeetingDetailsPostVo source);

    /**
     * postListVo转换dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingDetailsAddDto }>
     */
    List<PreMeetingDetailsAddDto> postListVo2DtoList(List<PreMeetingDetailsPostVo> source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PreMeetingDetails }
     */
    PreMeetingDetails addDto2Entity(PreMeetingDetailsAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingDetails }>
     */
    List<PreMeetingDetails> addDtoList2Entity(List<PreMeetingDetailsAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PreMeetingDetailsModifyDto }
     */
    PreMeetingDetailsModifyDto putVo2Dto(PreMeetingDetailsPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PreMeetingDetails }
     */
    PreMeetingDetails modifyDto2Entity(PreMeetingDetailsModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PreMeetingDetailsQueryDto }
     */
    PreMeetingDetailsQueryDto queryVo2Dto(PreMeetingDetailsQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link PreMeetingDetailsViewDto }
     */
    PreMeetingDetailsViewDto entity2ViewDto(PreMeetingDetails source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingDetailsViewDto }>
     */
    List<PreMeetingDetailsViewDto> entityList2ViewDtoList(List<PreMeetingDetails> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PreMeetingDetailsGetVo }
     */
    PreMeetingDetailsGetVo entity2Vo(PreMeetingDetails source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingDetailsGetVo }>
     */
    List<PreMeetingDetailsGetVo> entityList2VoList(List<PreMeetingDetails> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link PreMeetingDetailsGetVo }
     */
    PreMeetingDetailsGetVo viewDto2Vo(PreMeetingDetailsViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingDetailsGetVo }>
     */
    List<PreMeetingDetailsGetVo> viewDtoList2Vo(List<PreMeetingDetailsViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PreMeetingDetailsViewDto }>
     */
    PageInfo<PreMeetingDetailsViewDto> entityPage2ViewPage(PageInfo<PreMeetingDetails> source);
}
