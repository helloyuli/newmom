package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.OverhaulFlawAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulFlawModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlawViewDto;
import com.cnatii.mom.hanger.entity.OverhaulFlaw;
import com.cnatii.mom.hanger.vo.input.OverhaulFlawPostVo;
import com.cnatii.mom.hanger.vo.input.OverhaulFlawPutVo;
import com.cnatii.mom.hanger.vo.output.OverhaulFlawGetVo;
import com.cnatii.mom.hanger.vo.query.OverhaulFlawQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 检修疵点记录表 转换器
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OverhaulFlawMapper {

    OverhaulFlawMapper INSTANCE = Mappers.getMapper(OverhaulFlawMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OverhaulFlawAddDto }
     */
    OverhaulFlawAddDto postVo2Dto(OverhaulFlawPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OverhaulFlaw }
     */
    OverhaulFlaw addDto2Entity(OverhaulFlawAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OverhaulFlaw }>
     */
    List<OverhaulFlaw> addDtoList2Entity(List<OverhaulFlawAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OverhaulFlawModifyDto }
     */
    OverhaulFlawModifyDto putVo2Dto(OverhaulFlawPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OverhaulFlaw }
     */
    OverhaulFlaw modifyDto2Entity(OverhaulFlawModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OverhaulFlawQueryDto }
     */
    OverhaulFlawQueryDto queryVo2Dto(OverhaulFlawQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OverhaulFlawViewDto }
     */
    OverhaulFlawViewDto entity2ViewDto(OverhaulFlaw source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OverhaulFlawViewDto }>
     */
    List<OverhaulFlawViewDto> entityList2ViewDtoList(List<OverhaulFlaw> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OverhaulFlawGetVo }
     */
    OverhaulFlawGetVo entity2Vo(OverhaulFlaw source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OverhaulFlawGetVo }>
     */
    List<OverhaulFlawGetVo> entityList2VoList(List<OverhaulFlaw> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OverhaulFlawGetVo }
     */
    OverhaulFlawGetVo viewDto2Vo(OverhaulFlawViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OverhaulFlawGetVo }>
     */
    List<OverhaulFlawGetVo> viewDtoList2Vo(List<OverhaulFlawViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OverhaulFlawViewDto }>
     */
    PageInfo<OverhaulFlawViewDto> entityPage2ViewPage(PageInfo<OverhaulFlaw> source);
}
