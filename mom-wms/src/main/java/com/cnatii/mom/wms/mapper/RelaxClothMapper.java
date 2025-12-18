package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.RelaxClothAddDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothModifyDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothQueryDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothViewDto;
import com.cnatii.mom.wms.entity.RelaxCloth;
import com.cnatii.mom.wms.vo.input.RelaxClothPostVo;
import com.cnatii.mom.wms.vo.input.RelaxClothPutVo;
import com.cnatii.mom.wms.vo.output.RelaxClothGetVo;
import com.cnatii.mom.wms.vo.query.RelaxClothQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * WMS松布管理 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RelaxClothMapper {

    RelaxClothMapper INSTANCE = Mappers.getMapper(RelaxClothMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RelaxClothAddDto }
     */
    RelaxClothAddDto postVo2Dto(RelaxClothPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RelaxCloth }
     */
    RelaxCloth addDto2Entity(RelaxClothAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RelaxCloth }>
     */
    List<RelaxCloth> addDtoList2Entity(List<RelaxClothAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RelaxClothModifyDto }
     */
    RelaxClothModifyDto putVo2Dto(RelaxClothPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RelaxCloth }
     */
    RelaxCloth modifyDto2Entity(RelaxClothModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RelaxClothQueryDto }
     */
    RelaxClothQueryDto queryVo2Dto(RelaxClothQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RelaxClothViewDto }
     */
    RelaxClothViewDto entity2ViewDto(RelaxCloth source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RelaxClothViewDto }>
     */
    List<RelaxClothViewDto> entityList2ViewDtoList(List<RelaxCloth> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RelaxClothGetVo }
     */
    RelaxClothGetVo entity2Vo(RelaxCloth source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RelaxClothGetVo }>
     */
    List<RelaxClothGetVo> entityList2VoList(List<RelaxCloth> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RelaxClothGetVo }
     */
    RelaxClothGetVo viewDto2Vo(RelaxClothViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RelaxClothGetVo }>
     */
    List<RelaxClothGetVo> viewDtoList2Vo(List<RelaxClothViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RelaxClothViewDto }>
     */
    PageInfo<RelaxClothViewDto> entityPage2ViewPage(PageInfo<RelaxCloth> source);
}
