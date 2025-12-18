package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataSizeAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSizeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.data.entity.Size;
import com.cnatii.mom.data.vo.input.SizePostVo;
import com.cnatii.mom.data.vo.input.SizePutVo;
import com.cnatii.mom.data.vo.output.SizeGetVo;
import com.cnatii.mom.data.vo.query.SizeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 尺码表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SizeMapper {

    SizeMapper INSTANCE = Mappers.getMapper(SizeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataSizeAddDto }
     */
    DataSizeAddDto postVo2Dto(SizePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Size }
     */
    Size addDto2Entity(DataSizeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Size }>
     */
    List<Size> addDtoList2Entity(List<DataSizeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataSizeModifyDto }
     */
    DataSizeModifyDto putVo2Dto(SizePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Size }
     */
    Size modifyDto2Entity(DataSizeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataSizeQueryDto }
     */
    DataSizeQueryDto queryVo2Dto(SizeQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataSizeViewDto }
     */
    DataSizeViewDto entity2ViewDto(Size source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataSizeViewDto }>
     */
    List<DataSizeViewDto> entityList2ViewDtoList(List<Size> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SizeGetVo }
     */
    SizeGetVo entity2Vo(Size source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGetVo }>
     */
    List<SizeGetVo> entityList2VoList(List<Size> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SizeGetVo }
     */
    SizeGetVo viewDto2Vo(DataSizeViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SizeGetVo }>
     */
    List<SizeGetVo> viewDtoList2Vo(List<DataSizeViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataSizeViewDto }>
     */
    PageInfo<DataSizeViewDto> entityPage2ViewPage(PageInfo<Size> source);
}
