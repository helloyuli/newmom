package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataMaterialClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialClassifyViewDto;
import com.cnatii.mom.data.entity.MaterialClassify;
import com.cnatii.mom.data.vo.input.MaterialClassifyPostVo;
import com.cnatii.mom.data.vo.input.MaterialClassifyPutVo;
import com.cnatii.mom.data.vo.output.MaterialClassifyGetVo;
import com.cnatii.mom.data.vo.query.MaterialClassifyQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 面辅料分类 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MaterialClassifyMapper {

    MaterialClassifyMapper INSTANCE = Mappers.getMapper(MaterialClassifyMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataMaterialClassifyAddDto }
     */
    DataMaterialClassifyAddDto postVo2Dto(MaterialClassifyPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MaterialClassify }
     */
    MaterialClassify addDto2Entity(DataMaterialClassifyAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MaterialClassify }>
     */
    List<MaterialClassify> addDtoList2Entity(List<DataMaterialClassifyAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataMaterialClassifyModifyDto }
     */
    DataMaterialClassifyModifyDto putVo2Dto(MaterialClassifyPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MaterialClassify }
     */
    MaterialClassify modifyDto2Entity(DataMaterialClassifyModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataMaterialClassifyQueryDto }
     */
    DataMaterialClassifyQueryDto queryVo2Dto(MaterialClassifyQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataMaterialClassifyViewDto }
     */
    DataMaterialClassifyViewDto entity2ViewDto(MaterialClassify source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataMaterialClassifyViewDto }>
     */
    List<DataMaterialClassifyViewDto> entityList2ViewDtoList(List<MaterialClassify> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MaterialClassifyGetVo }
     */
    MaterialClassifyGetVo entity2Vo(MaterialClassify source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MaterialClassifyGetVo }>
     */
    List<MaterialClassifyGetVo> entityList2VoList(List<MaterialClassify> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MaterialClassifyGetVo }
     */
    MaterialClassifyGetVo viewDto2Vo(DataMaterialClassifyViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MaterialClassifyGetVo }>
     */
    List<MaterialClassifyGetVo> viewDtoList2Vo(List<DataMaterialClassifyViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataMaterialClassifyViewDto }>
     */
    PageInfo<DataMaterialClassifyViewDto> entityPage2ViewPage(PageInfo<MaterialClassify> source);
}
