package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelProcessLibAddDto;
import com.cnatii.mom.common.product.dto.add.ModelProcessLibDeleteLineViewDto;
import com.cnatii.mom.common.product.dto.add.ModelProcessLibLineToAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelProcessLibModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelProcessLibQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibShowViewDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import com.cnatii.mom.product.entity.ModelProcessLib;
import com.cnatii.mom.product.vo.input.ModelProcessLibDeleteLinePostVo;
import com.cnatii.mom.product.vo.input.ModelProcessLibLineToPostVo;
import com.cnatii.mom.product.vo.input.ModelProcessLibPostVo;
import com.cnatii.mom.product.vo.input.ModelProcessLibPutVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibExportVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibGetVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibShowGetVo;
import com.cnatii.mom.product.vo.query.ModelProcessLibQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式信息-工序表 转换器
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelProcessLibMapper {

    ModelProcessLibMapper INSTANCE = Mappers.getMapper(ModelProcessLibMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelProcessLibAddDto }
     */
    ModelProcessLibAddDto postVo2Dto(ModelProcessLibPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelProcessLib }
     */
    ModelProcessLib addDto2Entity(ModelProcessLibAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelProcessLib }>
     */
    List<ModelProcessLib> addDtoList2Entity(List<ModelProcessLibAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelProcessLibModifyDto }
     */
    ModelProcessLibModifyDto putVo2Dto(ModelProcessLibPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelProcessLib }
     */
    ModelProcessLib modifyDto2Entity(ModelProcessLibModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelProcessLibQueryDto }
     */
    ModelProcessLibQueryDto queryVo2Dto(ModelProcessLibQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelProcessLibViewDto }
     */
    ModelProcessLibViewDto entity2ViewDto(ModelProcessLib source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelProcessLibViewDto }>
     */
    List<ModelProcessLibViewDto> entityList2ViewDtoList(List<ModelProcessLib> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelProcessLibGetVo }
     */
    ModelProcessLibGetVo entity2Vo(ModelProcessLib source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelProcessLibGetVo }>
     */
    List<ModelProcessLibGetVo> entityList2VoList(List<ModelProcessLib> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelProcessLibGetVo }
     */
    ModelProcessLibGetVo viewDto2Vo(ModelProcessLibViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelProcessLibGetVo }>
     */
    List<ModelProcessLibGetVo> viewDtoList2Vo(List<ModelProcessLibViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelProcessLibViewDto }>
     */
    PageInfo<ModelProcessLibViewDto> entityPage2ViewPage(PageInfo<ModelProcessLib> source);

    /**
     * 实体2添加数据到
     *
     * @param source 来源
     * @return {@link ModelProcessLibAddDto }
     */
    ModelProcessLibAddDto entity2AddDto(ModelProcessLib source);

    /**
     * 显示视图2显示vo
     *
     * @param source 来源
     * @return {@link List }<{@link ModelProcessLibShowGetVo }>
     */
    List<ModelProcessLibShowGetVo> showView2ShowVo(List<ModelProcessLibShowViewDto> source);

    /**
     * 线路至vo2 dto
     *
     * @param source 来源
     * @return {@link ModelProcessLibLineToAddDto }
     */
    ModelProcessLibLineToAddDto lineToVo2Dto(ModelProcessLibLineToPostVo source);

    /**
     * 删除vo2 dto
     *
     * @param source 来源
     * @return {@link ModelProcessLibDeleteLineViewDto }
     */
    ModelProcessLibDeleteLineViewDto deleteVo2Dto(ModelProcessLibDeleteLinePostVo source);

    /**
     * 实体列表2导出列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelProcessLibExportVo }>
     */
    List<ModelProcessLibExportVo> entityList2ExportList(List<ModelProcessLib> source);
}
