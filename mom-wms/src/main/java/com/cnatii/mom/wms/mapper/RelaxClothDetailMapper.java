package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.RelaxClothDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothDetailViewDto;
import com.cnatii.mom.wms.entity.RelaxClothDetail;
import com.cnatii.mom.wms.vo.input.RelaxClothDetailPostVo;
import com.cnatii.mom.wms.vo.input.RelaxClothDetailPutVo;
import com.cnatii.mom.wms.vo.output.RelaxClothDetailGetVo;
import com.cnatii.mom.wms.vo.query.RelaxClothDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * WMS松布管理明细 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RelaxClothDetailMapper {

    RelaxClothDetailMapper INSTANCE = Mappers.getMapper(RelaxClothDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RelaxClothDetailAddDto }
     */
    RelaxClothDetailAddDto postVo2Dto(RelaxClothDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RelaxClothDetail }
     */
    RelaxClothDetail addDto2Entity(RelaxClothDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RelaxClothDetail }>
     */
    List<RelaxClothDetail> addDtoList2Entity(List<RelaxClothDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RelaxClothDetailModifyDto }
     */
    RelaxClothDetailModifyDto putVo2Dto(RelaxClothDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RelaxClothDetail }
     */
    RelaxClothDetail modifyDto2Entity(RelaxClothDetailModifyDto source);

    /**
     * 修改dto列表2 dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RelaxClothDetailAddDto }>
     */
    List<RelaxClothDetailAddDto> modifyDtoList2DtoList(List<RelaxClothDetailModifyDto> source);

    /**
     * 修改dto列表2实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link RelaxClothDetail }>
     */
    List<RelaxClothDetail> modifyDtoList2EntityList(List<RelaxClothDetailModifyDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RelaxClothDetailQueryDto }
     */
    RelaxClothDetailQueryDto queryVo2Dto(RelaxClothDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RelaxClothDetailViewDto }
     */
    RelaxClothDetailViewDto entity2ViewDto(RelaxClothDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RelaxClothDetailViewDto }>
     */
    List<RelaxClothDetailViewDto> entityList2ViewDtoList(List<RelaxClothDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RelaxClothDetailGetVo }
     */
    RelaxClothDetailGetVo entity2Vo(RelaxClothDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RelaxClothDetailGetVo }>
     */
    List<RelaxClothDetailGetVo> entityList2VoList(List<RelaxClothDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RelaxClothDetailGetVo }
     */
    RelaxClothDetailGetVo viewDto2Vo(RelaxClothDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RelaxClothDetailGetVo }>
     */
    List<RelaxClothDetailGetVo> viewDtoList2Vo(List<RelaxClothDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RelaxClothDetailViewDto }>
     */
    PageInfo<RelaxClothDetailViewDto> entityPage2ViewPage(PageInfo<RelaxClothDetail> source);
}
