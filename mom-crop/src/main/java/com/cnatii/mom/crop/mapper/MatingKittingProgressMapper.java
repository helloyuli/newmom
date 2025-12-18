package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.MatingKittingProgressAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingKittingProgressQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingKittingProgressViewDto;
import com.cnatii.mom.crop.entity.MatingKittingProgress;
import com.cnatii.mom.crop.vo.input.MatingKittingProgressPostVo;
import com.cnatii.mom.crop.vo.input.MatingKittingProgressPutVo;
import com.cnatii.mom.crop.vo.output.MatingKittingProgressGetVo;
import com.cnatii.mom.crop.vo.query.MatingKittingProgressQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 配套齐套进度记录表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MatingKittingProgressMapper {


    MatingKittingProgressMapper INSTANCE = Mappers.getMapper(MatingKittingProgressMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MatingKittingProgressAddDto }
     */
    MatingKittingProgressAddDto postVo2Dto(MatingKittingProgressPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MatingKittingProgress }
     */
    MatingKittingProgress addDto2Entity(MatingKittingProgressAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MatingKittingProgress }>
     */
    List<MatingKittingProgress> addDtoList2Entity(List<MatingKittingProgressAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MatingKittingProgressModifyDto }
     */
    MatingKittingProgressModifyDto putVo2Dto(MatingKittingProgressPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MatingKittingProgress }
     */
    MatingKittingProgress modifyDto2Entity(MatingKittingProgressModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MatingKittingProgressQueryDto }
     */
    MatingKittingProgressQueryDto queryVo2Dto(MatingKittingProgressQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MatingKittingProgressViewDto }
     */
    MatingKittingProgressViewDto entity2ViewDto(MatingKittingProgress source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingKittingProgressViewDto }>
     */
    List<MatingKittingProgressViewDto> entityList2ViewDtoList(List<MatingKittingProgress> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MatingKittingProgressGetVo }
     */
    MatingKittingProgressGetVo entity2Vo(MatingKittingProgress source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingKittingProgressGetVo }>
     */
    List<MatingKittingProgressGetVo> entityList2VoList(List<MatingKittingProgress> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MatingKittingProgressGetVo }
     */
    MatingKittingProgressGetVo viewDto2Vo(MatingKittingProgressViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingKittingProgressGetVo }>
     */
    List<MatingKittingProgressGetVo> viewDtoList2Vo(List<MatingKittingProgressViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MatingKittingProgressViewDto }>
     */
    PageInfo<MatingKittingProgressViewDto> entityPage2ViewPage(PageInfo<MatingKittingProgress> source);
}
