package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.data.entity.Material;
import com.cnatii.mom.data.vo.input.MaterialPostVo;
import com.cnatii.mom.data.vo.input.MaterialPutVo;
import com.cnatii.mom.data.vo.output.MaterialGetVo;
import com.cnatii.mom.data.vo.query.MaterialQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 物料档案 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MaterialMapper {

    MaterialMapper INSTANCE = Mappers.getMapper(MaterialMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataMaterialAddDto }
     */
    DataMaterialAddDto postVo2Dto(MaterialPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Material }
     */
    Material addDto2Entity(DataMaterialAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Material }>
     */
    List<Material> addDtoList2Entity(List<DataMaterialAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataMaterialModifyDto }
     */
    DataMaterialModifyDto putVo2Dto(MaterialPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Material }
     */
    Material modifyDto2Entity(DataMaterialModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataMaterialQueryDto }
     */
    DataMaterialQueryDto queryVo2Dto(MaterialQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataMaterialViewDto }
     */
    DataMaterialViewDto entity2ViewDto(Material source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataMaterialViewDto }>
     */
    List<DataMaterialViewDto> entityList2ViewDtoList(List<Material> source);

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
    MaterialGetVo viewDto2Vo(DataMaterialViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MaterialGetVo }>
     */
    List<MaterialGetVo> viewDtoList2Vo(List<DataMaterialViewDto> source);
    List<Material> viewDtoList2EntityList(List<DataMaterialViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataMaterialViewDto }>
     */
    PageInfo<DataMaterialViewDto> entityPage2ViewPage(PageInfo<Material> source);
}
