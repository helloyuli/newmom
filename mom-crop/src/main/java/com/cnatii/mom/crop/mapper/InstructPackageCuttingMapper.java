package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructPackageCuttingAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructPackageCuttingModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructPackageCuttingQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructPackageCuttingViewDto;
import com.cnatii.mom.crop.entity.InstructPackageCutting;
import com.cnatii.mom.crop.vo.input.InstructPackageCuttingPostVo;
import com.cnatii.mom.crop.vo.input.InstructPackageCuttingPutVo;
import com.cnatii.mom.crop.vo.output.InstructPackageCuttingGetVo;
import com.cnatii.mom.crop.vo.query.InstructPackageCuttingQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 包次部位 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-10-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructPackageCuttingMapper {

    InstructPackageCuttingMapper INSTANCE = Mappers.getMapper(InstructPackageCuttingMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructPackageCuttingAddDto }
     */
    InstructPackageCuttingAddDto postVo2Dto(InstructPackageCuttingPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructPackageCutting }
     */
    InstructPackageCutting addDto2Entity(InstructPackageCuttingAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructPackageCutting }>
     */
    List<InstructPackageCutting> addDtoList2Entity(List<InstructPackageCuttingAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructPackageCuttingModifyDto }
     */
    InstructPackageCuttingModifyDto putVo2Dto(InstructPackageCuttingPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructPackageCutting }
     */
    InstructPackageCutting modifyDto2Entity(InstructPackageCuttingModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructPackageCuttingQueryDto }
     */
    InstructPackageCuttingQueryDto queryVo2Dto(InstructPackageCuttingQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructPackageCuttingViewDto }
     */
    InstructPackageCuttingViewDto entity2ViewDto(InstructPackageCutting source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructPackageCuttingViewDto }>
     */
    List<InstructPackageCuttingViewDto> entityList2ViewDtoList(List<InstructPackageCutting> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructPackageCuttingGetVo }
     */
    InstructPackageCuttingGetVo entity2Vo(InstructPackageCutting source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructPackageCuttingGetVo }>
     */
    List<InstructPackageCuttingGetVo> entityList2VoList(List<InstructPackageCutting> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructPackageCuttingGetVo }
     */
    InstructPackageCuttingGetVo viewDto2Vo(InstructPackageCuttingViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructPackageCuttingGetVo }>
     */
    List<InstructPackageCuttingGetVo> viewDtoList2Vo(List<InstructPackageCuttingViewDto> source);

    /**
     * 实体page转换viewpage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructPackageCuttingViewDto }>
     */
    PageInfo<InstructPackageCuttingViewDto> entityPage2ViewPage(PageInfo<InstructPackageCutting> source);
}
