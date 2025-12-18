package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelDetailBarcodeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailBarcodeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailBarcodeViewDto;
import com.cnatii.mom.pdm.entity.ModelDetailBarcode;
import com.cnatii.mom.pdm.vo.input.ModelDetailBarcodePostVo;
import com.cnatii.mom.pdm.vo.input.ModelDetailBarcodePutVo;
import com.cnatii.mom.pdm.vo.output.ModelDetailBarcodeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelDetailBarcodeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款详情条码详情表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelDetailBarcodeMapper {

    ModelDetailBarcodeMapper INSTANCE = Mappers.getMapper(ModelDetailBarcodeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDetailBarcodeAddDto }
     */
    ModelDetailBarcodeAddDto postVo2Dto(ModelDetailBarcodePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelDetailBarcode }
     */
    ModelDetailBarcode addDto2Entity(ModelDetailBarcodeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDetailBarcode }>
     */
    List<ModelDetailBarcode> addDtoList2Entity(List<ModelDetailBarcodeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDetailBarcodeModifyDto }
     */
    ModelDetailBarcodeModifyDto putVo2Dto(ModelDetailBarcodePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelDetailBarcode }
     */
    ModelDetailBarcode modifyDto2Entity(ModelDetailBarcodeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDetailBarcodeQueryDto }
     */
    ModelDetailBarcodeQueryDto queryVo2Dto(ModelDetailBarcodeQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelDetailBarcodeViewDto }
     */
    ModelDetailBarcodeViewDto entity2ViewDto(ModelDetailBarcode source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDetailBarcodeViewDto }>
     */
    List<ModelDetailBarcodeViewDto> entityList2ViewDtoList(List<ModelDetailBarcode> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelDetailBarcodeGetVo }
     */
    ModelDetailBarcodeGetVo entity2Vo(ModelDetailBarcode source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDetailBarcodeGetVo }>
     */
    List<ModelDetailBarcodeGetVo> entityList2VoList(List<ModelDetailBarcode> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelDetailBarcodeGetVo }
     */
    ModelDetailBarcodeGetVo viewDto2Vo(ModelDetailBarcodeViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDetailBarcodeGetVo }>
     */
    List<ModelDetailBarcodeGetVo> viewDtoList2Vo(List<ModelDetailBarcodeViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelDetailBarcodeViewDto }>
     */
    PageInfo<ModelDetailBarcodeViewDto> entityPage2ViewPage(PageInfo<ModelDetailBarcode> source);
}
