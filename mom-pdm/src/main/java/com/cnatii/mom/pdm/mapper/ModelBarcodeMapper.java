package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelBarcodeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelBarcodeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelBarcodeViewDto;
import com.cnatii.mom.pdm.entity.ModelBarcode;
import com.cnatii.mom.pdm.vo.input.ModelBarcodePostVo;
import com.cnatii.mom.pdm.vo.input.ModelBarcodePutVo;
import com.cnatii.mom.pdm.vo.output.ModelBarcodeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelBarcodeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款条码码表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelBarcodeMapper {

    ModelBarcodeMapper INSTANCE = Mappers.getMapper(ModelBarcodeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelBarcodeAddDto }
     */
    ModelBarcodeAddDto postVo2Dto(ModelBarcodePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelBarcode }
     */
    ModelBarcode addDto2Entity(ModelBarcodeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBarcode }>
     */
    List<ModelBarcode> addDtoList2Entity(List<ModelBarcodeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelBarcodeModifyDto }
     */
    ModelBarcodeModifyDto putVo2Dto(ModelBarcodePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelBarcode }
     */
    ModelBarcode modifyDto2Entity(ModelBarcodeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelBarcodeQueryDto }
     */
    ModelBarcodeQueryDto queryVo2Dto(ModelBarcodeQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelBarcodeViewDto }
     */
    ModelBarcodeViewDto entity2ViewDto(ModelBarcode source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBarcodeViewDto }>
     */
    List<ModelBarcodeViewDto> entityList2ViewDtoList(List<ModelBarcode> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelBarcodeGetVo }
     */
    ModelBarcodeGetVo entity2Vo(ModelBarcode source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBarcodeGetVo }>
     */
    List<ModelBarcodeGetVo> entityList2VoList(List<ModelBarcode> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelBarcodeGetVo }
     */
    ModelBarcodeGetVo viewDto2Vo(ModelBarcodeViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBarcodeGetVo }>
     */
    List<ModelBarcodeGetVo> viewDtoList2Vo(List<ModelBarcodeViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelBarcodeViewDto }>
     */
    PageInfo<ModelBarcodeViewDto> entityPage2ViewPage(PageInfo<ModelBarcode> source);
}
