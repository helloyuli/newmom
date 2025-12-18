package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.data.entity.ProcessLib;
import com.cnatii.mom.data.vo.input.ProcessLibMatchVo;
import com.cnatii.mom.data.vo.input.ProcessLibPostVo;
import com.cnatii.mom.data.vo.input.ProcessLibPutVo;
import com.cnatii.mom.data.vo.output.ProcessLibGetVo;
import com.cnatii.mom.data.vo.output.ProcessLibImportGstVo;
import com.cnatii.mom.data.vo.output.ProcessLibImportVo;
import com.cnatii.mom.data.vo.output.TaProcessLibImportVo;
import com.cnatii.mom.data.vo.query.ProcessLibQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工序库 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProcessLibMapper {

    ProcessLibMapper INSTANCE = Mappers.getMapper(ProcessLibMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataProcessLibAddDto }
     */
    DataProcessLibAddDto postVo2Dto(ProcessLibPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessLib }
     */
    ProcessLib addDto2Entity(DataProcessLibAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessLib }>
     */
    List<ProcessLib> addDtoList2Entity(List<DataProcessLibAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataProcessLibModifyDto }
     */
    DataProcessLibModifyDto putVo2Dto(ProcessLibPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessLib }
     */
    ProcessLib modifyDto2Entity(DataProcessLibModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataProcessLibQueryDto }
     */
    DataProcessLibQueryDto queryVo2Dto(ProcessLibQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataProcessLibViewDto }
     */
    DataProcessLibViewDto entity2ViewDto(ProcessLib source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataProcessLibViewDto }>
     */
    List<DataProcessLibViewDto> entityList2ViewDtoList(List<ProcessLib> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProcessLibGetVo }
     */
    ProcessLibGetVo entity2Vo(ProcessLib source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessLibGetVo }>
     */
    List<ProcessLibGetVo> entityList2VoList(List<ProcessLib> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ProcessLibGetVo }
     */
    ProcessLibGetVo viewDto2Vo(DataProcessLibViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessLibGetVo }>
     */
    List<ProcessLibGetVo> viewDtoList2Vo(List<DataProcessLibViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataProcessLibViewDto }>
     */
    PageInfo<DataProcessLibViewDto> entityPage2ViewPage(PageInfo<ProcessLib> source);

    /**
     * import2添加dto
     *
     * @param source 来源
     * @return {@link List }<{@link DataProcessLibAddDto }>
     */
    DataProcessLibAddDto import2AddDto(ProcessLibImportVo source);

    DataProcessLibAddDto importGst2AddDto(ProcessLibImportGstVo source);

    List<DataProcessLibAddDto> import2AddDto(List<ProcessLibImportVo> source);

    List<DataProcessLibAddDto> taImport2AddDtoList(List<TaProcessLibImportVo> source);

    /**
     * 导入gst2添加dto
     *
     * @param source 来源
     * @return {@link List }<{@link DataProcessLibAddDto }>
     */

    List<DataProcessLibAddDto> importGst2AddDto(List<ProcessLibImportGstVo> source);

    /**
     * 匹配vo2添加dto
     *
     * @param source 来源
     * @return {@link DataProcessLibAddDto }
     */
    DataProcessLibAddDto matchVo2AddDto(ProcessLibMatchVo source);

    DataProcessLibViewDto addDto2ViewDto(DataProcessLibAddDto source);


    /**
     * 修改dto列表转换实体
     *
     * @param source  来源
     * @return {@link List }<{@link ProcessLib }>
     */
    List<ProcessLib> modifyDtoList2Entity(List<DataProcessLibModifyDto> source);
}
