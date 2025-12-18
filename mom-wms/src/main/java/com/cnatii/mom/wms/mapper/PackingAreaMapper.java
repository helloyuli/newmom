package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.PackingAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.PackingAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.PackingAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.PackingAreaViewDto;
import com.cnatii.mom.wms.entity.PackingArea;
import com.cnatii.mom.wms.vo.input.EasyPoiPackingAreaVo;
import com.cnatii.mom.wms.vo.input.PackingAreaPostVo;
import com.cnatii.mom.wms.vo.input.PackingAreaPutVo;
import com.cnatii.mom.wms.vo.output.PackingAreaGetVo;
import com.cnatii.mom.wms.vo.query.PackingAreaQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 成品仓装箱区表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PackingAreaMapper {


    PackingAreaMapper INSTANCE = Mappers.getMapper(PackingAreaMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PackingAreaAddDto }
     */
    PackingAreaAddDto postVo2Dto(PackingAreaPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PackingArea }
     */
    PackingArea addDto2Entity(PackingAreaAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PackingArea }>
     */
    List<PackingArea> addDtoList2Entity(List<PackingAreaAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PackingAreaModifyDto }
     */
    PackingAreaModifyDto putVo2Dto(PackingAreaPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PackingArea }
     */
    PackingArea modifyDto2Entity(PackingAreaModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PackingAreaQueryDto }
     */
    PackingAreaQueryDto queryVo2Dto(PackingAreaQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link PackingAreaViewDto }
     */
    PackingAreaViewDto entity2ViewDto(PackingArea source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PackingAreaViewDto }>
     */
    List<PackingAreaViewDto> entityList2ViewDtoList(List<PackingArea> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PackingAreaGetVo }
     */
    PackingAreaGetVo entity2Vo(PackingArea source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PackingAreaGetVo }>
     */
    List<PackingAreaGetVo> entityList2VoList(List<PackingArea> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link PackingAreaGetVo }
     */
    PackingAreaGetVo viewDto2Vo(PackingAreaViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PackingAreaGetVo }>
     */
    List<PackingAreaGetVo> viewDtoList2Vo(List<PackingAreaViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PackingAreaViewDto }>
     */
    PageInfo<PackingAreaViewDto> entityPage2ViewPage(PageInfo<PackingArea> source);

    /**
     *  easyPoiVo转换dto
     *
     * @param source  来源
     * @return {@link PackingAreaAddDto }
     */
    PackingAreaAddDto entity2EasyPoiVo(EasyPoiPackingAreaVo source);


    /**
     *  easyPoiVo列表转换dto列表
     *
     * @param source  来源
     * @return {@link List }<{@link EasyPoiPackingAreaVo }>
     */
    List<EasyPoiPackingAreaVo> entityList2EasyPoiVoList(List<PackingAreaViewDto> source);
}
