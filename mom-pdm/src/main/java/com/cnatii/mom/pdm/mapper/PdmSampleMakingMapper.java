package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.PdmSampleMakingAddDto;
import com.cnatii.mom.common.pdm.dto.modify.PdmSampleMakingModifyDto;
import com.cnatii.mom.common.pdm.dto.query.PdmSampleMakingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.PdmSampleMakingViewDto;
import com.cnatii.mom.pdm.entity.PdmSampleMaking;
import com.cnatii.mom.pdm.vo.input.PdmSampleMakingPostVo;
import com.cnatii.mom.pdm.vo.input.PdmSampleMakingPutVo;
import com.cnatii.mom.pdm.vo.output.PdmSampleMakingGetVo;
import com.cnatii.mom.pdm.vo.query.PdmSampleMakingQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 样衣打样管理 转换器
 * </p>
 *
 * @author csy
 * @since 2024-06-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PdmSampleMakingMapper {

    PdmSampleMakingMapper INSTANCE = Mappers.getMapper(PdmSampleMakingMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PdmSampleMakingAddDto }
     */
    PdmSampleMakingAddDto postVo2Dto(PdmSampleMakingPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PdmSampleMaking }
     */
    PdmSampleMaking addDto2Entity(PdmSampleMakingAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PdmSampleMaking }>
     */
    List<PdmSampleMaking> addDtoList2Entity(List<PdmSampleMakingAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PdmSampleMakingModifyDto }
     */
    PdmSampleMakingModifyDto putVo2Dto(PdmSampleMakingPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PdmSampleMaking }
     */
    PdmSampleMaking modifyDto2Entity(PdmSampleMakingModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PdmSampleMakingQueryDto }
     */
    PdmSampleMakingQueryDto queryVo2Dto(PdmSampleMakingQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link PdmSampleMakingViewDto }
     */
    PdmSampleMakingViewDto entity2ViewDto(PdmSampleMaking source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PdmSampleMakingViewDto }>
     */
    List<PdmSampleMakingViewDto> entityList2ViewDtoList(List<PdmSampleMaking> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PdmSampleMakingGetVo }
     */
    PdmSampleMakingGetVo entity2Vo(PdmSampleMaking source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PdmSampleMakingGetVo }>
     */
    List<PdmSampleMakingGetVo> entityList2VoList(List<PdmSampleMaking> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link PdmSampleMakingGetVo }
     */
    PdmSampleMakingGetVo viewDto2Vo(PdmSampleMakingViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PdmSampleMakingGetVo }>
     */
    List<PdmSampleMakingGetVo> viewDtoList2Vo(List<PdmSampleMakingViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PdmSampleMakingViewDto }>
     */
    PageInfo<PdmSampleMakingViewDto> entityPage2ViewPage(PageInfo<PdmSampleMaking> source);
}
