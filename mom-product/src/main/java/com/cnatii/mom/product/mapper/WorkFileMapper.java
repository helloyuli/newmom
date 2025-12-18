package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.product.dto.modify.WorkFileModifyDto;
import com.cnatii.mom.common.product.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.product.dto.view.WorkFileViewDto;
import com.cnatii.mom.product.entity.WorkFile;
import com.cnatii.mom.product.vo.input.WorkFilePostVo;
import com.cnatii.mom.product.vo.input.WorkFilePutVo;
import com.cnatii.mom.product.vo.output.WorkFileGetVo;
import com.cnatii.mom.product.vo.query.WorkFileQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 生产文件库 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WorkFileMapper {

    WorkFileMapper INSTANCE = Mappers.getMapper(WorkFileMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link WorkFileAddDto }
     */
    WorkFileAddDto postVo2Dto(WorkFilePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link WorkFile }
     */
    WorkFile addDto2Entity(WorkFileAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link WorkFile }>
     */
    List<WorkFile> addDtoList2Entity(List<WorkFileAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link WorkFileModifyDto }
     */
    WorkFileModifyDto putVo2Dto(WorkFilePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link WorkFile }
     */
    WorkFile modifyDto2Entity(WorkFileModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link WorkFileQueryDto }
     */
    WorkFileQueryDto queryVo2Dto(WorkFileQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link WorkFileViewDto }
     */
    WorkFileViewDto entity2ViewDto(WorkFile source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkFileViewDto }>
     */
    List<WorkFileViewDto> entityList2ViewDtoList(List<WorkFile> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WorkFileGetVo }
     */
    WorkFileGetVo entity2Vo(WorkFile source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkFileGetVo }>
     */
    List<WorkFileGetVo> entityList2VoList(List<WorkFile> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WorkFileGetVo }
     */
    WorkFileGetVo viewDto2Vo(WorkFileViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkFileGetVo }>
     */
    List<WorkFileGetVo> viewDtoList2Vo(List<WorkFileViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link WorkFileViewDto }>
     */
    PageInfo<WorkFileViewDto> entityPage2ViewPage(PageInfo<WorkFile> source);
}
