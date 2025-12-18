package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.BirdStorageAddDto;
import com.cnatii.mom.common.hanger.dto.modify.BirdStorageModifyDto;
import com.cnatii.mom.common.hanger.dto.query.BirdStorageQueryDto;
import com.cnatii.mom.common.hanger.dto.view.BirdStorageViewDto;
import com.cnatii.mom.hanger.entity.BirdStorage;
import com.cnatii.mom.hanger.vo.input.BirdStoragePostVo;
import com.cnatii.mom.hanger.vo.input.BirdStoragePutVo;
import com.cnatii.mom.hanger.vo.output.BirdStorageGetVo;
import com.cnatii.mom.hanger.vo.output.BirdStorageOutPutExportGetVo;
import com.cnatii.mom.hanger.vo.query.BirdStorageQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 鸟勾存储站位库存 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BirdStorageMapper {

    BirdStorageMapper INSTANCE = Mappers.getMapper(BirdStorageMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link BirdStorageAddDto }
     */
    BirdStorageAddDto postVo2Dto(BirdStoragePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link BirdStorage }
     */
    BirdStorage addDto2Entity(BirdStorageAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link BirdStorage }>
     */
    List<BirdStorage> addDtoList2Entity(List<BirdStorageAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link BirdStorageModifyDto }
     */
    BirdStorageModifyDto putVo2Dto(BirdStoragePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link BirdStorage }
     */
    BirdStorage modifyDto2Entity(BirdStorageModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link BirdStorageQueryDto }
     */
    BirdStorageQueryDto queryVo2Dto(BirdStorageQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link BirdStorageViewDto }
     */
    BirdStorageViewDto entity2ViewDto(BirdStorage source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link BirdStorageViewDto }>
     */
    List<BirdStorageViewDto> entityList2ViewDtoList(List<BirdStorage> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link BirdStorageGetVo }
     */
    BirdStorageGetVo entity2Vo(BirdStorage source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BirdStorageGetVo }>
     */
    List<BirdStorageGetVo> entityList2VoList(List<BirdStorage> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link BirdStorageGetVo }
     */
    BirdStorageGetVo viewDto2Vo(BirdStorageViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BirdStorageGetVo }>
     */
    List<BirdStorageGetVo> viewDtoList2Vo(List<BirdStorageViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link BirdStorageViewDto }>
     */
    PageInfo<BirdStorageViewDto> entityPage2ViewPage(PageInfo<BirdStorage> source);

    /**
     * 查看dto列表输出输出2 vo
     *
     * @param source 来源
     * @return {@link List }<{@link BirdStorageOutPutExportGetVo }>
     */
    List<BirdStorageOutPutExportGetVo> viewDtoListOutPutExport2Vo(List<BirdStorageViewDto> source);
}
