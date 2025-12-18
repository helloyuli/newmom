package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.MaterialAddDto;
import com.cnatii.mom.common.pdm.dto.modify.MaterialModifyDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialViewDto;
import com.cnatii.mom.pdm.entity.Material;
import com.cnatii.mom.pdm.vo.input.MaterialPostVo;
import com.cnatii.mom.pdm.vo.input.MaterialPutVo;
import com.cnatii.mom.pdm.vo.output.MaterialGetVo;
import com.cnatii.mom.pdm.vo.query.MaterialQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * pdm物料档案 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MaterialMapper {

    MaterialMapper INSTANCE = Mappers.getMapper(MaterialMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MaterialAddDto }
     */
    MaterialAddDto postVo2Dto(MaterialPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Material }
     */
    Material addDto2Entity(MaterialAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Material }>
     */
    List<Material> addDtoList2Entity(List<MaterialAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MaterialModifyDto }
     */
    MaterialModifyDto putVo2Dto(MaterialPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Material }
     */
    Material modifyDto2Entity(MaterialModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MaterialQueryDto }
     */
    MaterialQueryDto queryVo2Dto(MaterialQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MaterialViewDto }
     */
    MaterialViewDto entity2ViewDto(Material source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MaterialViewDto }>
     */
    List<MaterialViewDto> entityList2ViewDtoList(List<Material> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MaterialGetVo }
     */
    MaterialGetVo entity2Vo(Material source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MaterialGetVo }>
     */
    List<MaterialGetVo> entityList2VoList(List<Material> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MaterialGetVo }
     */
    MaterialGetVo viewDto2Vo(MaterialViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MaterialGetVo }>
     */
    List<MaterialGetVo> viewDtoList2Vo(List<MaterialViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MaterialViewDto }>
     */
    PageInfo<MaterialViewDto> entityPage2ViewPage(PageInfo<Material> source);
}
