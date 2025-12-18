package com.cnatii.mom.hanger.mapper;


import com.cnatii.mom.common.hanger.dto.add.DoneLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DoneLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DoneLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DoneLogViewDto;
import com.cnatii.mom.hanger.entity.DoneLog;
import com.cnatii.mom.hanger.vo.input.DoneLogPostVo;
import com.cnatii.mom.hanger.vo.input.DoneLogPutVo;
import com.cnatii.mom.hanger.vo.output.DoneLogGetVo;
import com.cnatii.mom.hanger.vo.query.DoneLogQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂完工流水表信息 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-12-02
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DoneLogMapper {

    DoneLogMapper INSTANCE = Mappers.getMapper(DoneLogMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DoneLogAddDto }
     */
    DoneLogAddDto postVo2Dto(DoneLogPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link DoneLog }
     */
    DoneLog addDto2Entity(DoneLogAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link DoneLog }>
     */
    List<DoneLog> addDtoList2Entity(List<DoneLogAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DoneLogModifyDto }
     */
    DoneLogModifyDto putVo2Dto(DoneLogPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link DoneLog }
     */
    DoneLog modifyDto2Entity(DoneLogModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DoneLogQueryDto }
     */
    DoneLogQueryDto queryVo2Dto(DoneLogQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DoneLogViewDto }
     */
    DoneLogViewDto entity2ViewDto(DoneLog source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DoneLogViewDto }>
     */
    List<DoneLogViewDto> entityList2ViewDtoList(List<DoneLog> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DoneLogGetVo }
     */
    DoneLogGetVo entity2Vo(DoneLog source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DoneLogGetVo }>
     */
    List<DoneLogGetVo> entityList2VoList(List<DoneLog> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DoneLogGetVo }
     */
    DoneLogGetVo viewDto2Vo(DoneLogViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DoneLogGetVo }>
     */
    List<DoneLogGetVo> viewDtoList2Vo(List<DoneLogViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DoneLogViewDto }>
     */
    PageInfo<DoneLogViewDto> entityPage2ViewPage(PageInfo<DoneLog> source);
}
