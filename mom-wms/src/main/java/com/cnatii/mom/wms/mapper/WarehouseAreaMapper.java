package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.WarehouseAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseAreaViewDto;
import com.cnatii.mom.wms.entity.WarehouseArea;
import com.cnatii.mom.wms.vo.input.WarehouseAreaPostVo;
import com.cnatii.mom.wms.vo.input.WarehouseAreaPutVo;
import com.cnatii.mom.wms.vo.output.WarehouseAreaGetVo;
import com.cnatii.mom.wms.vo.query.WarehouseAreaQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * WMS仓储库区表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WarehouseAreaMapper {

    WarehouseAreaMapper INSTANCE = Mappers.getMapper(WarehouseAreaMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseAreaAddDto }
     */
    WarehouseAreaAddDto postVo2Dto(WarehouseAreaPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link WarehouseArea }
     */
    WarehouseArea addDto2Entity(WarehouseAreaAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseArea }>
     */
    List<WarehouseArea> addDtoList2Entity(List<WarehouseAreaAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseAreaModifyDto }
     */
    WarehouseAreaModifyDto putVo2Dto(WarehouseAreaPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link WarehouseArea }
     */
    WarehouseArea modifyDto2Entity(WarehouseAreaModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseAreaQueryDto }
     */
    WarehouseAreaQueryDto queryVo2Dto(WarehouseAreaQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link WarehouseAreaViewDto }
     */
    WarehouseAreaViewDto entity2ViewDto(WarehouseArea source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseAreaViewDto }>
     */
    List<WarehouseAreaViewDto> entityList2ViewDtoList(List<WarehouseArea> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WarehouseAreaGetVo }
     */
    WarehouseAreaGetVo entity2Vo(WarehouseArea source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseAreaGetVo }>
     */
    List<WarehouseAreaGetVo> entityList2VoList(List<WarehouseArea> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WarehouseAreaGetVo }
     */
    WarehouseAreaGetVo viewDto2Vo(WarehouseAreaViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseAreaGetVo }>
     */
    List<WarehouseAreaGetVo> viewDtoList2Vo(List<WarehouseAreaViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link WarehouseAreaViewDto }>
     */
    PageInfo<WarehouseAreaViewDto> entityPage2ViewPage(PageInfo<WarehouseArea> source);
}
