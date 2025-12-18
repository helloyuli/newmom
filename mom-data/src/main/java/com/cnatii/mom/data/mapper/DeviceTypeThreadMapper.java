package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DeviceTypeThreadAddDto;
import com.cnatii.mom.common.data.dto.modify.DeviceTypeThreadModifyDto;
import com.cnatii.mom.common.data.dto.query.DeviceTypeThreadQueryDto;
import com.cnatii.mom.common.data.dto.view.DeviceTypeThreadViewDto;
import com.cnatii.mom.data.entity.DeviceTypeThread;
import com.cnatii.mom.data.vo.input.DeviceTypeThreadPostVo;
import com.cnatii.mom.data.vo.input.DeviceTypeThreadPutVo;
import com.cnatii.mom.data.vo.output.DeviceTypeThreadGetVo;
import com.cnatii.mom.data.vo.query.DeviceTypeThreadQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 设备类型线材配置表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-11-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DeviceTypeThreadMapper {


    DeviceTypeThreadMapper INSTANCE = Mappers.getMapper(DeviceTypeThreadMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DeviceTypeThreadAddDto }
     */
    DeviceTypeThreadAddDto postVo2Dto(DeviceTypeThreadPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link DeviceTypeThread }
     */
    DeviceTypeThread addDto2Entity(DeviceTypeThreadAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceTypeThread }>
     */
    List<DeviceTypeThread> addDtoList2Entity(List<DeviceTypeThreadAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DeviceTypeThreadModifyDto }
     */
    DeviceTypeThreadModifyDto putVo2Dto(DeviceTypeThreadPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link DeviceTypeThread }
     */
    DeviceTypeThread modifyDto2Entity(DeviceTypeThreadModifyDto source);

    /**
     * modifyDto列表转换实体列表
     *
     * @param deviceTypeThreadModifyDto 来源
     * @return {@link List }<{@link DeviceTypeThread }>
     */
    List<DeviceTypeThread> modifyDtoList2EntityList(List<DeviceTypeThreadModifyDto> deviceTypeThreadModifyDto);
    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DeviceTypeThreadQueryDto }
     */
    DeviceTypeThreadQueryDto queryVo2Dto(DeviceTypeThreadQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link DeviceTypeThreadViewDto }
     */
    DeviceTypeThreadViewDto entity2ViewDto(DeviceTypeThread source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceTypeThreadViewDto }>
     */
    List<DeviceTypeThreadViewDto> entityList2ViewDtoList(List<DeviceTypeThread> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DeviceTypeThreadGetVo }
     */
    DeviceTypeThreadGetVo entity2Vo(DeviceTypeThread source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceTypeThreadGetVo }>
     */
    List<DeviceTypeThreadGetVo> entityList2VoList(List<DeviceTypeThread> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link DeviceTypeThreadGetVo }
     */
    DeviceTypeThreadGetVo viewDto2Vo(DeviceTypeThreadViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceTypeThreadGetVo }>
     */
    List<DeviceTypeThreadGetVo> viewDtoList2Vo(List<DeviceTypeThreadViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DeviceTypeThreadViewDto }>
     */
    PageInfo<DeviceTypeThreadViewDto> entityPage2ViewPage(PageInfo<DeviceTypeThread> source);


}
