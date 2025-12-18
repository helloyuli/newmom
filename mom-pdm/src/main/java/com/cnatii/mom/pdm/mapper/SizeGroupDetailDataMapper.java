package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SizeGroupDetailDataAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupDetailDataModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailDataQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupDetailDataViewDto;
import com.cnatii.mom.pdm.entity.SizeGroupDetailData;
import com.cnatii.mom.pdm.vo.input.SizeGroupDetailDataPostVo;
import com.cnatii.mom.pdm.vo.input.SizeGroupDetailDataPutVo;
import com.cnatii.mom.pdm.vo.output.SizeGroupDetailDataGetVo;
import com.cnatii.mom.pdm.vo.query.SizeGroupDetailDataQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式尺寸库尺寸详情数据表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SizeGroupDetailDataMapper {

    SizeGroupDetailDataMapper INSTANCE = Mappers.getMapper(SizeGroupDetailDataMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SizeGroupDetailDataAddDto }
     */
    SizeGroupDetailDataAddDto postVo2Dto(SizeGroupDetailDataPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SizeGroupDetailData }
     */
    SizeGroupDetailData addDto2Entity(SizeGroupDetailDataAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroupDetailData }>
     */
    List<SizeGroupDetailData> addDtoList2Entity(List<SizeGroupDetailDataAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SizeGroupDetailDataModifyDto }
     */
    SizeGroupDetailDataModifyDto putVo2Dto(SizeGroupDetailDataPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SizeGroupDetailData }
     */
    SizeGroupDetailData modifyDto2Entity(SizeGroupDetailDataModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SizeGroupDetailDataQueryDto }
     */
    SizeGroupDetailDataQueryDto queryVo2Dto(SizeGroupDetailDataQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SizeGroupDetailDataViewDto }
     */
    SizeGroupDetailDataViewDto entity2ViewDto(SizeGroupDetailData source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroupDetailDataViewDto }>
     */
    List<SizeGroupDetailDataViewDto> entityList2ViewDtoList(List<SizeGroupDetailData> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SizeGroupDetailDataGetVo }
     */
    SizeGroupDetailDataGetVo entity2Vo(SizeGroupDetailData source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroupDetailDataGetVo }>
     */
    List<SizeGroupDetailDataGetVo> entityList2VoList(List<SizeGroupDetailData> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SizeGroupDetailDataGetVo }
     */
    SizeGroupDetailDataGetVo viewDto2Vo(SizeGroupDetailDataViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroupDetailDataGetVo }>
     */
    List<SizeGroupDetailDataGetVo> viewDtoList2Vo(List<SizeGroupDetailDataViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SizeGroupDetailDataViewDto }>
     */
    PageInfo<SizeGroupDetailDataViewDto> entityPage2ViewPage(PageInfo<SizeGroupDetailData> source);
}
