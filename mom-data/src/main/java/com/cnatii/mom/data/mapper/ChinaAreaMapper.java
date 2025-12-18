package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataChinaAreaAddDto;
import com.cnatii.mom.common.data.dto.modify.DataChinaAreaModifyDto;
import com.cnatii.mom.common.data.dto.query.DataChinaAreaQueryDto;
import com.cnatii.mom.common.data.dto.view.DataChinaAreaViewDto;
import com.cnatii.mom.data.entity.ChinaArea;
import com.cnatii.mom.data.vo.input.ChinaAreaPostVo;
import com.cnatii.mom.data.vo.input.ChinaAreaPutVo;
import com.cnatii.mom.data.vo.output.ChinaAreaGetVo;
import com.cnatii.mom.data.vo.query.ChinaAreaQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 中国城市四级信息表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ChinaAreaMapper {

    ChinaAreaMapper INSTANCE = Mappers.getMapper(ChinaAreaMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataChinaAreaAddDto }
     */
    DataChinaAreaAddDto postVo2Dto(ChinaAreaPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ChinaArea }
     */
    ChinaArea addDto2Entity(DataChinaAreaAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ChinaArea }>
     */
    List<ChinaArea> addDtoList2Entity(List<DataChinaAreaAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataChinaAreaModifyDto }
     */
    DataChinaAreaModifyDto putVo2Dto(ChinaAreaPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ChinaArea }
     */
    ChinaArea modifyDto2Entity(DataChinaAreaModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataChinaAreaQueryDto }
     */
    DataChinaAreaQueryDto queryVo2Dto(ChinaAreaQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataChinaAreaViewDto }
     */
    DataChinaAreaViewDto entity2ViewDto(ChinaArea source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataChinaAreaViewDto }>
     */
    List<DataChinaAreaViewDto> entityList2ViewDtoList(List<ChinaArea> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ChinaAreaGetVo }
     */
    ChinaAreaGetVo entity2Vo(ChinaArea source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ChinaAreaGetVo }>
     */
    List<ChinaAreaGetVo> entityList2VoList(List<ChinaArea> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ChinaAreaGetVo }
     */
    ChinaAreaGetVo viewDto2Vo(DataChinaAreaViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ChinaAreaGetVo }>
     */
    List<ChinaAreaGetVo> viewDtoList2Vo(List<DataChinaAreaViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataChinaAreaViewDto }>
     */
    PageInfo<DataChinaAreaViewDto> entityPage2ViewPage(PageInfo<ChinaArea> source);
}
