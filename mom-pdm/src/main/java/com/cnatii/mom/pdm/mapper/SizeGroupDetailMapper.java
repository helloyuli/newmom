package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupDetailViewDto;
import com.cnatii.mom.pdm.entity.SizeGroupDetail;
import com.cnatii.mom.pdm.vo.input.SizeGroupDetailPostVo;
import com.cnatii.mom.pdm.vo.input.SizeGroupDetailPutVo;
import com.cnatii.mom.pdm.vo.output.SizeGroupDetailGetVo;
import com.cnatii.mom.pdm.vo.query.SizeGroupDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式尺寸库详情表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SizeGroupDetailMapper {

    SizeGroupDetailMapper INSTANCE = Mappers.getMapper(SizeGroupDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SizeGroupDetailAddDto }
     */
    SizeGroupDetailAddDto postVo2Dto(SizeGroupDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SizeGroupDetail }
     */
    SizeGroupDetail addDto2Entity(SizeGroupDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroupDetail }>
     */
    List<SizeGroupDetail> addDtoList2Entity(List<SizeGroupDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SizeGroupDetailModifyDto }
     */
    SizeGroupDetailModifyDto putVo2Dto(SizeGroupDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SizeGroupDetail }
     */
    SizeGroupDetail modifyDto2Entity(SizeGroupDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SizeGroupDetailQueryDto }
     */
    SizeGroupDetailQueryDto queryVo2Dto(SizeGroupDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SizeGroupDetailViewDto }
     */
    SizeGroupDetailViewDto entity2ViewDto(SizeGroupDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroupDetailViewDto }>
     */
    List<SizeGroupDetailViewDto> entityList2ViewDtoList(List<SizeGroupDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SizeGroupDetailGetVo }
     */
    SizeGroupDetailGetVo entity2Vo(SizeGroupDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroupDetailGetVo }>
     */
    List<SizeGroupDetailGetVo> entityList2VoList(List<SizeGroupDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SizeGroupDetailGetVo }
     */
    SizeGroupDetailGetVo viewDto2Vo(SizeGroupDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGroupDetailGetVo }>
     */
    List<SizeGroupDetailGetVo> viewDtoList2Vo(List<SizeGroupDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SizeGroupDetailViewDto }>
     */
    PageInfo<SizeGroupDetailViewDto> entityPage2ViewPage(PageInfo<SizeGroupDetail> source);
}
