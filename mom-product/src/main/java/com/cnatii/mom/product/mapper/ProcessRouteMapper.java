package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProcessRouteAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcessRouteModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcessRouteQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcessRouteViewDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncProcessRouteItemParam;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncProcessRouteParam;
import com.cnatii.mom.product.entity.ProcessRoute;
import com.cnatii.mom.product.vo.input.ProcessRoutePostVo;
import com.cnatii.mom.product.vo.input.ProcessRoutePutVo;
import com.cnatii.mom.product.vo.output.ProcessRouteGetVo;
import com.cnatii.mom.product.vo.output.ProcessRouteImportVo;
import com.cnatii.mom.product.vo.query.ProcessRouteQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工艺路线表 转换器
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProcessRouteMapper {


    ProcessRouteMapper INSTANCE = Mappers.getMapper(ProcessRouteMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessRouteAddDto }
     */
    ProcessRouteAddDto postVo2Dto(ProcessRoutePostVo source);

    /**
     * putVo列表转换dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessRouteAddDto }>
     */
    List<ProcessRouteAddDto> postListVo2DtoList(List<ProcessRoutePostVo> source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessRoute }
     */
    ProcessRoute addDto2Entity(ProcessRouteAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessRoute }>
     */
    List<ProcessRoute> addDtoList2Entity(List<ProcessRouteAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessRouteModifyDto }
     */
    ProcessRouteModifyDto putVo2Dto(ProcessRoutePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessRoute }
     */
    ProcessRoute modifyDto2Entity(ProcessRouteModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessRouteQueryDto }
     */
    ProcessRouteQueryDto queryVo2Dto(ProcessRouteQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ProcessRouteViewDto }
     */
    ProcessRouteViewDto entity2ViewDto(ProcessRoute source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessRouteViewDto }>
     */
    List<ProcessRouteViewDto> entityList2ViewDtoList(List<ProcessRoute> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProcessRouteGetVo }
     */
    ProcessRouteGetVo entity2Vo(ProcessRoute source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessRouteGetVo }>
     */
    List<ProcessRouteGetVo> entityList2VoList(List<ProcessRoute> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ProcessRouteGetVo }
     */
    ProcessRouteGetVo viewDto2Vo(ProcessRouteViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessRouteGetVo }>
     */
    List<ProcessRouteGetVo> viewDtoList2Vo(List<ProcessRouteViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProcessRouteViewDto }>
     */
    PageInfo<ProcessRouteViewDto> entityPage2ViewPage(PageInfo<ProcessRoute> source);

    /**
     * 导入vo列表转addDto列表
     *
     * @param importList 导入列表
     * @return {@link List }<{@link ProcessRouteAddDto }>
     */
    List<ProcessRouteAddDto> importVoList2AddDtoList(List<ProcessRouteImportVo> importList);


    /**
     * importVo换addDto
     *
     * @param source 来源
     * @return {@link ProcessRoute }
     */
    ProcessRouteAddDto entity2AddDto(ProcessRouteImportVo source);

    /**
     * 转换为sap同步参数
     *
     * @param source  来源
     * @return {@link List }<{@link ThirdSapSyncProcessRouteItemParam }>
     */
    List<ThirdSapSyncProcessRouteItemParam> entityList2SapSyncList(List<ProcessRoute> source);
}
