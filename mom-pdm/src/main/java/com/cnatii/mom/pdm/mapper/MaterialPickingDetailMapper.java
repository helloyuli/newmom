package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.MaterialPickingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.MaterialPickingDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialPickingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialPickingDetailViewDto;
import com.cnatii.mom.pdm.entity.MaterialPickingDetail;
import com.cnatii.mom.pdm.vo.input.MaterialPickingDetailPostVo;
import com.cnatii.mom.pdm.vo.input.MaterialPickingDetailPutVo;
import com.cnatii.mom.pdm.vo.output.MaterialPickingDetailGetVo;
import com.cnatii.mom.pdm.vo.query.MaterialPickingDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 物料领料明细 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MaterialPickingDetailMapper {

    MaterialPickingDetailMapper INSTANCE = Mappers.getMapper(MaterialPickingDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MaterialPickingDetailAddDto }
     */
    MaterialPickingDetailAddDto postVo2Dto(MaterialPickingDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MaterialPickingDetail }
     */
    MaterialPickingDetail addDto2Entity(MaterialPickingDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MaterialPickingDetail }>
     */
    List<MaterialPickingDetail> addDtoList2Entity(List<MaterialPickingDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MaterialPickingDetailModifyDto }
     */
    MaterialPickingDetailModifyDto putVo2Dto(MaterialPickingDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MaterialPickingDetail }
     */
    MaterialPickingDetail modifyDto2Entity(MaterialPickingDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MaterialPickingDetailQueryDto }
     */
    MaterialPickingDetailQueryDto queryVo2Dto(MaterialPickingDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MaterialPickingDetailViewDto }
     */
    MaterialPickingDetailViewDto entity2ViewDto(MaterialPickingDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MaterialPickingDetailViewDto }>
     */
    List<MaterialPickingDetailViewDto> entityList2ViewDtoList(List<MaterialPickingDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MaterialPickingDetailGetVo }
     */
    MaterialPickingDetailGetVo entity2Vo(MaterialPickingDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MaterialPickingDetailGetVo }>
     */
    List<MaterialPickingDetailGetVo> entityList2VoList(List<MaterialPickingDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MaterialPickingDetailGetVo }
     */
    MaterialPickingDetailGetVo viewDto2Vo(MaterialPickingDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MaterialPickingDetailGetVo }>
     */
    List<MaterialPickingDetailGetVo> viewDtoList2Vo(List<MaterialPickingDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MaterialPickingDetailViewDto }>
     */
    PageInfo<MaterialPickingDetailViewDto> entityPage2ViewPage(PageInfo<MaterialPickingDetail> source);
}
