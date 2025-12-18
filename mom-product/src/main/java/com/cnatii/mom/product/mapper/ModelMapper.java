package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.vo.input.ModelPdmInsPostVo;
import com.cnatii.mom.product.vo.input.ModelPdmPostVo;
import com.cnatii.mom.product.vo.input.ModelPostVo;
import com.cnatii.mom.product.vo.input.ModelPutVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiPdmModel;
import com.cnatii.mom.product.vo.output.ModelExportVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式基础信息 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelMapper {

    ModelMapper INSTANCE = Mappers.getMapper(ModelMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAddDto }
     */
    ModelAddDto postVo2Dto(ModelPostVo source);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAddDto }
     */
    ModelAddDto postVo2Dto(ModelPdmInsPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Model }
     */
    ModelAddDto entity2Dto(Model source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Model }
     */
    Model addDto2Entity(ModelAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Model }>
     */
    List<Model> addDtoList2Entity(List<ModelAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelModifyDto }
     */
    ModelModifyDto putVo2Dto(ModelPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Model }
     */
    Model modifyDto2Entity(ModelModifyDto source);

    List<Model> modifyDtoList2EntityList(List<ModelModifyDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelQueryDto }
     */
    ModelQueryDto queryVo2Dto(ModelQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelViewDto }
     */
    ModelViewDto entity2ViewDto(Model source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelViewDto }>
     */
    List<ModelViewDto> entityList2ViewDtoList(List<Model> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelGetVo }
     */
    ModelGetVo entity2Vo(Model source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelGetVo }>
     */
    List<ModelGetVo> entityList2VoList(List<Model> source);

    List<ModelExportVo> getVoList2ExportVoList(List<ModelGetVo> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelGetVo }
     */
    ModelGetVo viewDto2Vo(ModelViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelGetVo }>
     */
    List<ModelGetVo> viewDtoList2Vo(List<ModelViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelViewDto }>
     */
    PageInfo<ModelViewDto> entityPage2ViewPage(PageInfo<Model> source);

    List<ModelAddDto> pdmModelImportVoList2AddDto(List<EasyPoiPdmModel> source);

    ModelAddDto pdmPostVo2AddDto(ModelPdmPostVo source);

    @Mappings({
            @Mapping(target = "id", ignore = true)
    })
    ModelAddDto entity2AddDto(Model source);

}
