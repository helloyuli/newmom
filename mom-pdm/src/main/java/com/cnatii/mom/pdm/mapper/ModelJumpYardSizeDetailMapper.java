package com.cnatii.mom.pdm.mapper;


import com.cnatii.mom.pdm.dto.add.ModelJumpYardSizeDetailAddDto;
import com.cnatii.mom.pdm.dto.modify.ModelJumpYardSizeDetailModifyDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardSizeDetailQueryDto;
import com.cnatii.mom.pdm.dto.view.ModelJumpYardSizeDetailViewDto;
import com.cnatii.mom.pdm.entity.ModelJumpYardSizeDetail;
import com.cnatii.mom.pdm.vo.input.ModelJumpYardSizeDetailPostVo;
import com.cnatii.mom.pdm.vo.input.ModelJumpYardSizeDetailPutVo;
import com.cnatii.mom.pdm.vo.output.ModelJumpYardSizeDetailGetVo;
import com.cnatii.mom.pdm.vo.query.ModelJumpYardSizeDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 跳码配置基础码详情表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelJumpYardSizeDetailMapper {


    ModelJumpYardSizeDetailMapper INSTANCE = Mappers.getMapper(ModelJumpYardSizeDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeDetailAddDto }
     */
    ModelJumpYardSizeDetailAddDto postVo2Dto(ModelJumpYardSizeDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeDetail }
     */
    ModelJumpYardSizeDetail addDto2Entity(ModelJumpYardSizeDetailAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYardSizeDetail }>
     */
    List<ModelJumpYardSizeDetail> addDtoList2Entity(List<ModelJumpYardSizeDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeDetailModifyDto }
     */
    ModelJumpYardSizeDetailModifyDto putVo2Dto(ModelJumpYardSizeDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeDetail }
     */
    ModelJumpYardSizeDetail modifyDto2Entity(ModelJumpYardSizeDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeDetailQueryDto }
     */
    ModelJumpYardSizeDetailQueryDto queryVo2Dto(ModelJumpYardSizeDetailQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeDetailViewDto }
     */
    ModelJumpYardSizeDetailViewDto entity2ViewDto(ModelJumpYardSizeDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYardSizeDetailViewDto }>
     */
    List<ModelJumpYardSizeDetailViewDto> entityList2ViewDtoList(List<ModelJumpYardSizeDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeDetailGetVo }
     */
    ModelJumpYardSizeDetailGetVo entity2Vo(ModelJumpYardSizeDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYardSizeDetailGetVo }>
     */
    List<ModelJumpYardSizeDetailGetVo> entityList2VoList(List<ModelJumpYardSizeDetail> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeDetailGetVo }
     */
    ModelJumpYardSizeDetailGetVo viewDto2Vo(ModelJumpYardSizeDetailViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYardSizeDetailGetVo }>
     */
    List<ModelJumpYardSizeDetailGetVo> viewDtoList2Vo(List<ModelJumpYardSizeDetailViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelJumpYardSizeDetailViewDto }>
     */
    PageInfo<ModelJumpYardSizeDetailViewDto> entityPage2ViewPage(PageInfo<ModelJumpYardSizeDetail> source);
}
