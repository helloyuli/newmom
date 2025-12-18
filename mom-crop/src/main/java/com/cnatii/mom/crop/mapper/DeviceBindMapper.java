package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.DeviceBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.DeviceBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.DeviceBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.DeviceBindViewDto;
import com.cnatii.mom.crop.entity.DeviceBind;
import com.cnatii.mom.crop.vo.input.DeviceBindPostVo;
import com.cnatii.mom.crop.vo.input.DeviceBindPutVo;
import com.cnatii.mom.crop.vo.output.DeviceBindGetVo;
import com.cnatii.mom.crop.vo.query.DeviceBindQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 设备绑定明细表 转换器
 * </p>
 *
 * @author sxm
 * @since 2023-12-01
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DeviceBindMapper {

    DeviceBindMapper INSTANCE = Mappers.getMapper(DeviceBindMapper.class);

    /**
     * 新增对象转换成dto对象
     *
     * @param source 来源
     * @return {@link DeviceBindAddDto }
     */
    DeviceBindAddDto postVo2Dto(DeviceBindPostVo source);

    /**
     * 新增dto对象转换成实体
     *
     * @param source 来源
     * @return {@link DeviceBind }
     */
    DeviceBind addDto2Entity(DeviceBindAddDto source);

    /**
     * 新增dto对象列表转换成实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceBind }>
     */
    List<DeviceBind> addDtoList2Entity(List<DeviceBindAddDto> source);

    /**
     * 修改对象转换成dto对象
     *
     * @param source 来源
     * @return {@link DeviceBindModifyDto }
     */
    DeviceBindModifyDto putVo2Dto(DeviceBindPutVo source);

    /**
     * 修改dto对象转换成实体
     *
     * @param source 来源
     * @return {@link DeviceBind }
     */
    DeviceBind modifyDto2Entity(DeviceBindModifyDto source);

    /**
     * 查询对象转换成dto对象
     *
     * @param source 来源
     * @return {@link DeviceBindQueryDto }
     */
    DeviceBindQueryDto queryVo2Dto(DeviceBindQueryVo source);

    /**
     * 实体对象转换视图dto
     *
     * @param source 来源
     * @return {@link DeviceBindViewDto }
     */
    DeviceBindViewDto entity2ViewDto(DeviceBind source);

    /**
     * 实体对象列表转换视图dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceBindViewDto }>
     */
    List<DeviceBindViewDto> entityList2ViewDtoList(List<DeviceBind> source);

    /**
     * 实体对象转换视图vo
     *
     * @param source 来源
     * @return {@link DeviceBindGetVo }
     */
    DeviceBindGetVo entity2Vo(DeviceBind source);

    /**
     * 实体对象列表转换视图vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceBindGetVo }>
     */
    List<DeviceBindGetVo> entityList2VoList(List<DeviceBind> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DeviceBindGetVo }
     */
    DeviceBindGetVo viewDto2Vo(DeviceBindViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceBindGetVo }>
     */
    List<DeviceBindGetVo> viewDtoList2Vo(List<DeviceBindViewDto> source);

    /**
     * 实体分页转换视图分页
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DeviceBindViewDto }>
     */
    PageInfo<DeviceBindViewDto> entityPage2ViewPage(PageInfo<DeviceBind> source);

    /**
     * postVo列表转换dto列表
     *
     * @param postDeviceBindVoList 后设备绑定vo列表
     * @return {@link List }<{@link DeviceBindAddDto }>
     */
    List<DeviceBindAddDto> postListVo2DtoList(List<DeviceBindPostVo> postDeviceBindVoList);
}
