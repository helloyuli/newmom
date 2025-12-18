package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.HangerLineAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.vo.input.LinePostVo;
import com.cnatii.mom.hanger.vo.input.LinePutVo;
import com.cnatii.mom.hanger.vo.output.LineGetVo;
import com.cnatii.mom.hanger.vo.query.LineQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂产线管理 转换器
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LineMapper {

    LineMapper INSTANCE = Mappers.getMapper(LineMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link HangerLineAddDto }
     */
    HangerLineAddDto postVo2Dto(LinePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Line }
     */
    Line addDto2Entity(HangerLineAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Line }>
     */
    List<Line> addDtoList2Entity(List<HangerLineAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link HangerLineModifyDto }
     */
    HangerLineModifyDto putVo2Dto(LinePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Line }
     */
    Line modifyDto2Entity(HangerLineModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link HangerLineQueryDto }
     */
    HangerLineQueryDto queryVo2Dto(LineQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link HangerLineViewDto }
     */
    HangerLineViewDto entity2ViewDto(Line source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link HangerLineViewDto }>
     */
    List<HangerLineViewDto> entityList2ViewDtoList(List<Line> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link LineGetVo }
     */
    LineGetVo entity2Vo(Line source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineGetVo }>
     */
    List<LineGetVo> entityList2VoList(List<Line> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link LineGetVo }
     */
    LineGetVo viewDto2Vo(HangerLineViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineGetVo }>
     */
    List<LineGetVo> viewDtoList2Vo(List<HangerLineViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link HangerLineViewDto }>
     */
    PageInfo<HangerLineViewDto> entityPage2ViewPage(PageInfo<Line> source);
}
