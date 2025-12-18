package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupViewDto;
import com.cnatii.mom.pdm.entity.SizeGroup;
import com.cnatii.mom.pdm.vo.input.SizeGroupPostVo;
import com.cnatii.mom.pdm.vo.input.SizeGroupPutVo;
import com.cnatii.mom.pdm.vo.output.SizeGroupGetVo;
import com.cnatii.mom.pdm.vo.query.SizeGroupQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式尺寸库 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SizeGroupMapper {

    SizeGroupMapper INSTANCE = Mappers.getMapper(SizeGroupMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SizeGroupAddDto }
     */
    SizeGroupAddDto postVo2Dto(SizeGroupPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SizeGroup }
     */
    SizeGroup addDto2Entity(SizeGroupAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroup }>
     */
    List<SizeGroup> addDtoList2Entity(List<SizeGroupAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SizeGroupModifyDto }
     */
    SizeGroupModifyDto putVo2Dto(SizeGroupPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SizeGroup }
     */
    SizeGroup modifyDto2Entity(SizeGroupModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SizeGroupQueryDto }
     */
    SizeGroupQueryDto queryVo2Dto(SizeGroupQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SizeGroupViewDto }
     */
    SizeGroupViewDto entity2ViewDto(SizeGroup source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroupViewDto }>
     */
    List<SizeGroupViewDto> entityList2ViewDtoList(List<SizeGroup> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SizeGroupGetVo }
     */
    SizeGroupGetVo entity2Vo(SizeGroup source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroupGetVo }>
     */
    List<SizeGroupGetVo> entityList2VoList(List<SizeGroup> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SizeGroupGetVo }
     */
    SizeGroupGetVo viewDto2Vo(SizeGroupViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroupGetVo }>
     */
    List<SizeGroupGetVo> viewDtoList2Vo(List<SizeGroupViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SizeGroupViewDto }>
     */
    PageInfo<SizeGroupViewDto> entityPage2ViewPage(PageInfo<SizeGroup> source);
}
