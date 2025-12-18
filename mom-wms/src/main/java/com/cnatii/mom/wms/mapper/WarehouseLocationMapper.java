package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.WarehouseLocationAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseLocationModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseLocationQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseLocationViewDto;
import com.cnatii.mom.wms.entity.WarehouseLocation;
import com.cnatii.mom.wms.vo.input.WarehouseLocationPostVo;
import com.cnatii.mom.wms.vo.input.WarehouseLocationPutVo;
import com.cnatii.mom.wms.vo.output.WarehouseLocationGetVo;
import com.cnatii.mom.wms.vo.query.WarehouseLocationQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * WMS仓储库位表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WarehouseLocationMapper {

    WarehouseLocationMapper INSTANCE = Mappers.getMapper(WarehouseLocationMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseLocationAddDto }
     */
    WarehouseLocationAddDto postVo2Dto(WarehouseLocationPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link WarehouseLocation }
     */
    WarehouseLocation addDto2Entity(WarehouseLocationAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseLocation }>
     */
    List<WarehouseLocation> addDtoList2Entity(List<WarehouseLocationAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseLocationModifyDto }
     */
    WarehouseLocationModifyDto putVo2Dto(WarehouseLocationPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link WarehouseLocation }
     */
    WarehouseLocation modifyDto2Entity(WarehouseLocationModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseLocationQueryDto }
     */
    WarehouseLocationQueryDto queryVo2Dto(WarehouseLocationQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link WarehouseLocationViewDto }
     */
    WarehouseLocationViewDto entity2ViewDto(WarehouseLocation source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseLocationViewDto }>
     */
    List<WarehouseLocationViewDto> entityList2ViewDtoList(List<WarehouseLocation> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WarehouseLocationGetVo }
     */
    WarehouseLocationGetVo entity2Vo(WarehouseLocation source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseLocationGetVo }>
     */
    List<WarehouseLocationGetVo> entityList2VoList(List<WarehouseLocation> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WarehouseLocationGetVo }
     */
    WarehouseLocationGetVo viewDto2Vo(WarehouseLocationViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseLocationGetVo }>
     */
    List<WarehouseLocationGetVo> viewDtoList2Vo(List<WarehouseLocationViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link WarehouseLocationViewDto }>
     */
    PageInfo<WarehouseLocationViewDto> entityPage2ViewPage(PageInfo<WarehouseLocation> source);
}
