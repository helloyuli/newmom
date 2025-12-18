package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.HangerCrossLineAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCrossLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCrossLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCrossLineViewDto;
import com.cnatii.mom.hanger.entity.CrossLine;
import com.cnatii.mom.hanger.vo.input.CrossLinePostVo;
import com.cnatii.mom.hanger.vo.input.CrossLinePutVo;
import com.cnatii.mom.hanger.vo.output.CrossLineGetVo;
import com.cnatii.mom.hanger.vo.query.CrossLineQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂跨线配置 转换器
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CrossLineMapper {

    CrossLineMapper INSTANCE = Mappers.getMapper(CrossLineMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link HangerCrossLineAddDto }
     */
    HangerCrossLineAddDto postVo2Dto(CrossLinePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CrossLine }
     */
    CrossLine addDto2Entity(HangerCrossLineAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CrossLine }>
     */
    List<CrossLine> addDtoList2Entity(List<HangerCrossLineAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link HangerCrossLineModifyDto }
     */
    HangerCrossLineModifyDto putVo2Dto(CrossLinePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CrossLine }
     */
    CrossLine modifyDto2Entity(HangerCrossLineModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link HangerCrossLineQueryDto }
     */
    HangerCrossLineQueryDto queryVo2Dto(CrossLineQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link HangerCrossLineViewDto }
     */
    HangerCrossLineViewDto entity2ViewDto(CrossLine source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link HangerCrossLineViewDto }>
     */
    List<HangerCrossLineViewDto> entityList2ViewDtoList(List<CrossLine> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CrossLineGetVo }
     */
    CrossLineGetVo entity2Vo(CrossLine source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CrossLineGetVo }>
     */
    List<CrossLineGetVo> entityList2VoList(List<CrossLine> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CrossLineGetVo }
     */
    CrossLineGetVo viewDto2Vo(HangerCrossLineViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CrossLineGetVo }>
     */
    List<CrossLineGetVo> viewDtoList2Vo(List<HangerCrossLineViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link HangerCrossLineViewDto }>
     */
    PageInfo<HangerCrossLineViewDto> entityPage2ViewPage(PageInfo<CrossLine> source);
}
