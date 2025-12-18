package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PreSampleMaterialManagementAddDto;
import com.cnatii.mom.common.product.dto.modify.PreSampleMaterialManagementModifyDto;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.cnatii.mom.product.entity.PreSampleMaterialManagement;
import com.cnatii.mom.product.vo.input.PreSampleMaterialManagementPostVo;
import com.cnatii.mom.product.vo.input.PreSampleMaterialManagementPutVo;
import com.cnatii.mom.product.vo.output.PreSampleMaterialManagementGetVo;
import com.cnatii.mom.product.vo.query.PreSampleMaterialManagementQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 封样物料管理 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PreSampleMaterialManagementMapper {


    PreSampleMaterialManagementMapper INSTANCE = Mappers.getMapper(PreSampleMaterialManagementMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PreSampleMaterialManagementAddDto }
     */
    PreSampleMaterialManagementAddDto postVo2Dto(PreSampleMaterialManagementPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PreSampleMaterialManagement }
     */
    PreSampleMaterialManagement addDto2Entity(PreSampleMaterialManagementAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PreSampleMaterialManagement }>
     */
    List<PreSampleMaterialManagement> addDtoList2Entity(List<PreSampleMaterialManagementAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PreSampleMaterialManagementModifyDto }
     */
    PreSampleMaterialManagementModifyDto putVo2Dto(PreSampleMaterialManagementPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PreSampleMaterialManagement }
     */
    PreSampleMaterialManagement modifyDto2Entity(PreSampleMaterialManagementModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PreSampleMaterialManagementQueryDto }
     */
    PreSampleMaterialManagementQueryDto queryVo2Dto(PreSampleMaterialManagementQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link PreSampleMaterialManagementViewDto }
     */
    PreSampleMaterialManagementViewDto entity2ViewDto(PreSampleMaterialManagement source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreSampleMaterialManagementViewDto }>
     */
    List<PreSampleMaterialManagementViewDto> entityList2ViewDtoList(List<PreSampleMaterialManagement> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PreSampleMaterialManagementGetVo }
     */
    PreSampleMaterialManagementGetVo entity2Vo(PreSampleMaterialManagement source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreSampleMaterialManagementGetVo }>
     */
    List<PreSampleMaterialManagementGetVo> entityList2VoList(List<PreSampleMaterialManagement> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link PreSampleMaterialManagementGetVo }
     */
    PreSampleMaterialManagementGetVo viewDto2Vo(PreSampleMaterialManagementViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreSampleMaterialManagementGetVo }>
     */
    List<PreSampleMaterialManagementGetVo> viewDtoList2Vo(List<PreSampleMaterialManagementViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PreSampleMaterialManagementViewDto }>
     */
    PageInfo<PreSampleMaterialManagementViewDto> entityPage2ViewPage(PageInfo<PreSampleMaterialManagement> source);
}
