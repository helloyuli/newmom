package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PreMeetingParticipantsAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingParticipantsModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingParticipantsQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingParticipantsViewDto;
import com.cnatii.mom.product.entity.PreMeetingParticipants;
import com.cnatii.mom.product.vo.input.PreMeetingParticipantsPostVo;
import com.cnatii.mom.product.vo.input.PreMeetingParticipantsPutVo;
import com.cnatii.mom.product.vo.output.PreMeetingParticipantsGetVo;
import com.cnatii.mom.product.vo.query.PreMeetingParticipantsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前会议-参会人员 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-10-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PreMeetingParticipantsMapper {


    PreMeetingParticipantsMapper INSTANCE = Mappers.getMapper(PreMeetingParticipantsMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PreMeetingParticipantsAddDto }
     */
    PreMeetingParticipantsAddDto postVo2Dto(PreMeetingParticipantsPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PreMeetingParticipants }
     */
    PreMeetingParticipants addDto2Entity(PreMeetingParticipantsAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingParticipants }>
     */
    List<PreMeetingParticipants> addDtoList2Entity(List<PreMeetingParticipantsAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PreMeetingParticipantsModifyDto }
     */
    PreMeetingParticipantsModifyDto putVo2Dto(PreMeetingParticipantsPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PreMeetingParticipants }
     */
    PreMeetingParticipants modifyDto2Entity(PreMeetingParticipantsModifyDto source);

    /**
     * modifyDtoList转换实体List
     *
     * @param source 来源
     * @return {@link PreMeetingParticipants }
     */
    List<PreMeetingParticipants> modifyDtoList2EntityList(List<PreMeetingParticipantsModifyDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PreMeetingParticipantsQueryDto }
     */
    PreMeetingParticipantsQueryDto queryVo2Dto(PreMeetingParticipantsQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link PreMeetingParticipantsViewDto }
     */
    PreMeetingParticipantsViewDto entity2ViewDto(PreMeetingParticipants source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingParticipantsViewDto }>
     */
    List<PreMeetingParticipantsViewDto> entityList2ViewDtoList(List<PreMeetingParticipants> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PreMeetingParticipantsGetVo }
     */
    PreMeetingParticipantsGetVo entity2Vo(PreMeetingParticipants source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingParticipantsGetVo }>
     */
    List<PreMeetingParticipantsGetVo> entityList2VoList(List<PreMeetingParticipants> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link PreMeetingParticipantsGetVo }
     */
    PreMeetingParticipantsGetVo viewDto2Vo(PreMeetingParticipantsViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingParticipantsGetVo }>
     */
    List<PreMeetingParticipantsGetVo> viewDtoList2Vo(List<PreMeetingParticipantsViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PreMeetingParticipantsViewDto }>
     */
    PageInfo<PreMeetingParticipantsViewDto> entityPage2ViewPage(PageInfo<PreMeetingParticipants> source);
}
