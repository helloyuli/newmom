package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.InstructSettingSortAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingSortModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.cnatii.mom.product.entity.InstructSettingSort;
import com.cnatii.mom.product.vo.input.InstructSettingSortPostVo;
import com.cnatii.mom.product.vo.input.InstructSettingSortPutVo;
import com.cnatii.mom.product.vo.output.InstructSettingSortGetVo;
import com.cnatii.mom.product.vo.query.InstructSettingSortQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工作指令单裁款式设置 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructSettingSortMapper {

    InstructSettingSortMapper INSTANCE = Mappers.getMapper(InstructSettingSortMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSettingSortAddDto }
     */
    InstructSettingSortAddDto postVo2Dto(InstructSettingSortPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructSettingSort }
     */
    InstructSettingSort addDto2Entity(InstructSettingSortAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSettingSort }>
     */
    List<InstructSettingSort> addDtoList2Entity(List<InstructSettingSortAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSettingSortModifyDto }
     */
    InstructSettingSortModifyDto putVo2Dto(InstructSettingSortPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructSettingSort }
     */
    InstructSettingSort modifyDto2Entity(InstructSettingSortModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSettingSortQueryDto }
     */
    InstructSettingSortQueryDto queryVo2Dto(InstructSettingSortQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructSettingSortViewDto }
     */
    InstructSettingSortViewDto entity2ViewDto(InstructSettingSort source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSettingSortViewDto }>
     */
    List<InstructSettingSortViewDto> entityList2ViewDtoList(List<InstructSettingSort> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructSettingSortGetVo }
     */
    InstructSettingSortGetVo entity2Vo(InstructSettingSort source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSettingSortGetVo }>
     */
    List<InstructSettingSortGetVo> entityList2VoList(List<InstructSettingSort> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructSettingSortGetVo }
     */
    InstructSettingSortGetVo viewDto2Vo(InstructSettingSortViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSettingSortGetVo }>
     */
    List<InstructSettingSortGetVo> viewDtoList2Vo(List<InstructSettingSortViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructSettingSortViewDto }>
     */
    PageInfo<InstructSettingSortViewDto> entityPage2ViewPage(PageInfo<InstructSettingSort> source);
}
