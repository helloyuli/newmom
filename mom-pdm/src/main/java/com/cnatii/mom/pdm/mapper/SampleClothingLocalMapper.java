package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SampleClothingLocalAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingLocalViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingLocal;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPutVo;
import com.cnatii.mom.pdm.vo.output.EasyPoiSampleClothingLocalVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingLocalGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingLocalQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 样衣库位表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SampleClothingLocalMapper {

    SampleClothingLocalMapper INSTANCE = Mappers.getMapper(SampleClothingLocalMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SampleClothingLocalAddDto }
     */
    SampleClothingLocalAddDto postVo2Dto(SampleClothingLocalPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SampleClothingLocal }
     */
    SampleClothingLocal addDto2Entity(SampleClothingLocalAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLocal }>
     */
    List<SampleClothingLocal> addDtoList2Entity(List<SampleClothingLocalAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SampleClothingLocalModifyDto }
     */
    SampleClothingLocalModifyDto putVo2Dto(SampleClothingLocalPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SampleClothingLocal }
     */
    SampleClothingLocal modifyDto2Entity(SampleClothingLocalModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SampleClothingLocalQueryDto }
     */
    SampleClothingLocalQueryDto queryVo2Dto(SampleClothingLocalQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SampleClothingLocalViewDto }
     */
    SampleClothingLocalViewDto entity2ViewDto(SampleClothingLocal source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLocalViewDto }>
     */
    List<SampleClothingLocalViewDto> entityList2ViewDtoList(List<SampleClothingLocal> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SampleClothingLocalGetVo }
     */
    SampleClothingLocalGetVo entity2Vo(SampleClothingLocal source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLocalGetVo }>
     */
    List<SampleClothingLocalGetVo> entityList2VoList(List<SampleClothingLocal> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SampleClothingLocalGetVo }
     */
    SampleClothingLocalGetVo viewDto2Vo(SampleClothingLocalViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLocalGetVo }>
     */
    List<SampleClothingLocalGetVo> viewDtoList2Vo(List<SampleClothingLocalViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SampleClothingLocalViewDto }>
     */
    PageInfo<SampleClothingLocalViewDto> entityPage2ViewPage(PageInfo<SampleClothingLocal> source);

    /**
     * 后vo列表2 dto
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLocalAddDto }>
     */
    List<SampleClothingLocalAddDto> postVoList2Dto(List<SampleClothingLocalPostVo> source);

    /**
     * 将vo列表2 dto
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLocalModifyDto }>
     */
    List<SampleClothingLocalModifyDto> putVoList2Dto(List<SampleClothingLocalPutVo> source);

    /**
     * 将vo列表2 dto
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLocal }>
     */
    SampleClothingLocal postVo2entity(SampleClothingLocalPostVo source);

    /**
     * 修改dto-list2实体
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLocal }>
     */
    List<SampleClothingLocal> modifyDtoList2Entity(List<SampleClothingLocalModifyDto> source);

    /**
     * 实体转换
     *
     * @param source
     * @return
     */
    List<EasyPoiSampleClothingLocalVo> getVoList2EasyPoiVoList(List<SampleClothingLocalGetVo> source);
}
