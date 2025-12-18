package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSizeGroupDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupDetailViewDto;
import com.cnatii.mom.pdm.entity.ModelSizeGroupDetail;
import com.cnatii.mom.pdm.vo.input.ModelSizeGroupDetailPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSizeGroupDetailPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSizeGroupDetailGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSizeGroupDetailVo;
import com.cnatii.mom.pdm.vo.query.ModelSizeGroupDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式尺寸详情表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSizeGroupDetailMapper {

    ModelSizeGroupDetailMapper INSTANCE = Mappers.getMapper(ModelSizeGroupDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSizeGroupDetailAddDto }
     */
    ModelSizeGroupDetailAddDto postVo2Dto(ModelSizeGroupDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSizeGroupDetail }
     */
    ModelSizeGroupDetail addDto2Entity(ModelSizeGroupDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeGroupDetail }>
     */
    List<ModelSizeGroupDetail> addDtoList2Entity(List<ModelSizeGroupDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSizeGroupDetailModifyDto }
     */
    ModelSizeGroupDetailModifyDto putVo2Dto(ModelSizeGroupDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSizeGroupDetail }
     */
    ModelSizeGroupDetail modifyDto2Entity(ModelSizeGroupDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSizeGroupDetailQueryDto }
     */
    ModelSizeGroupDetailQueryDto queryVo2Dto(ModelSizeGroupDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelSizeGroupDetailViewDto }
     */
    ModelSizeGroupDetailViewDto entity2ViewDto(ModelSizeGroupDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeGroupDetailViewDto }>
     */
    List<ModelSizeGroupDetailViewDto> entityList2ViewDtoList(List<ModelSizeGroupDetail> source);
    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeGroupDetailViewDto }>
     */
    List<ModelSizeGroupDetailVo> entityList2DetailVoList(List<ModelSizeGroupDetail> source);
    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelSizeGroupDetailGetVo }
     */
    ModelSizeGroupDetailGetVo entity2Vo(ModelSizeGroupDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeGroupDetailGetVo }>
     */
    List<ModelSizeGroupDetailGetVo> entityList2VoList(List<ModelSizeGroupDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelSizeGroupDetailGetVo }
     */
    ModelSizeGroupDetailGetVo viewDto2Vo(ModelSizeGroupDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeGroupDetailGetVo }>
     */
    List<ModelSizeGroupDetailGetVo> viewDtoList2Vo(List<ModelSizeGroupDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSizeGroupDetailViewDto }>
     */
    PageInfo<ModelSizeGroupDetailViewDto> entityPage2ViewPage(PageInfo<ModelSizeGroupDetail> source);
}
