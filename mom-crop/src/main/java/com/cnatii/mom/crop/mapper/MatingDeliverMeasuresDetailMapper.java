package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.MatingDeliverMeasuresDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverMeasuresDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverMeasuresDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverMeasuresDetailViewDto;
import com.cnatii.mom.crop.entity.MatingDeliverMeasuresDetail;
import com.cnatii.mom.crop.vo.input.MatingDeliverMeasuresDetailPostVo;
import com.cnatii.mom.crop.vo.input.MatingDeliverMeasuresDetailPutVo;
import com.cnatii.mom.crop.vo.output.MatingDeliverMeasuresDetailGetVo;
import com.cnatii.mom.crop.vo.query.MatingDeliverMeasuresDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 配套交接尺码配套明细 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-08-20
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MatingDeliverMeasuresDetailMapper {


    MatingDeliverMeasuresDetailMapper INSTANCE = Mappers.getMapper(MatingDeliverMeasuresDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresDetailAddDto }
     */
    MatingDeliverMeasuresDetailAddDto postVo2Dto(MatingDeliverMeasuresDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresDetail }
     */
    MatingDeliverMeasuresDetail addDto2Entity(MatingDeliverMeasuresDetailAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliverMeasuresDetail }>
     */
    List<MatingDeliverMeasuresDetail> addDtoList2Entity(List<MatingDeliverMeasuresDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresDetailModifyDto }
     */
    MatingDeliverMeasuresDetailModifyDto putVo2Dto(MatingDeliverMeasuresDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresDetail }
     */
    MatingDeliverMeasuresDetail modifyDto2Entity(MatingDeliverMeasuresDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresDetailQueryDto }
     */
    MatingDeliverMeasuresDetailQueryDto queryVo2Dto(MatingDeliverMeasuresDetailQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresDetailViewDto }
     */
    MatingDeliverMeasuresDetailViewDto entity2ViewDto(MatingDeliverMeasuresDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliverMeasuresDetailViewDto }>
     */
    List<MatingDeliverMeasuresDetailViewDto> entityList2ViewDtoList(List<MatingDeliverMeasuresDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresDetailGetVo }
     */
    MatingDeliverMeasuresDetailGetVo entity2Vo(MatingDeliverMeasuresDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliverMeasuresDetailGetVo }>
     */
    List<MatingDeliverMeasuresDetailGetVo> entityList2VoList(List<MatingDeliverMeasuresDetail> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresDetailGetVo }
     */
    MatingDeliverMeasuresDetailGetVo viewDto2Vo(MatingDeliverMeasuresDetailViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliverMeasuresDetailGetVo }>
     */
    List<MatingDeliverMeasuresDetailGetVo> viewDtoList2Vo(List<MatingDeliverMeasuresDetailViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MatingDeliverMeasuresDetailViewDto }>
     */
    PageInfo<MatingDeliverMeasuresDetailViewDto> entityPage2ViewPage(PageInfo<MatingDeliverMeasuresDetail> source);
}
