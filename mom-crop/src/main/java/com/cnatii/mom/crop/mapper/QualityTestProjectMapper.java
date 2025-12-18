package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.QualityTestProjectAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestProjectModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import com.cnatii.mom.crop.entity.QualityTestProject;
import com.cnatii.mom.crop.vo.input.QualityTestProjectPostVo;
import com.cnatii.mom.crop.vo.input.QualityTestProjectPutVo;
import com.cnatii.mom.crop.vo.output.QualityTestProjectGetVo;
import com.cnatii.mom.crop.vo.query.QualityTestProjectQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 检验项目 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface QualityTestProjectMapper {

    QualityTestProjectMapper INSTANCE = Mappers.getMapper(QualityTestProjectMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link QualityTestProjectAddDto }
     */
    QualityTestProjectAddDto postVo2Dto(QualityTestProjectPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link QualityTestProject }
     */
    QualityTestProject addDto2Entity(QualityTestProjectAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link QualityTestProject }>
     */
    List<QualityTestProject> addDtoList2Entity(List<QualityTestProjectAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link QualityTestProjectModifyDto }
     */
    QualityTestProjectModifyDto putVo2Dto(QualityTestProjectPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link QualityTestProject }
     */
    QualityTestProject modifyDto2Entity(QualityTestProjectModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link QualityTestProjectQueryDto }
     */
    QualityTestProjectQueryDto queryVo2Dto(QualityTestProjectQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link QualityTestProjectViewDto }
     */
    QualityTestProjectViewDto entity2ViewDto(QualityTestProject source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityTestProjectViewDto }>
     */
    List<QualityTestProjectViewDto> entityList2ViewDtoList(List<QualityTestProject> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link QualityTestProjectGetVo }
     */
    QualityTestProjectGetVo entity2Vo(QualityTestProject source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityTestProjectGetVo }>
     */
    List<QualityTestProjectGetVo> entityList2VoList(List<QualityTestProject> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link QualityTestProjectGetVo }
     */
    QualityTestProjectGetVo viewDto2Vo(QualityTestProjectViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityTestProjectGetVo }>
     */
    List<QualityTestProjectGetVo> viewDtoList2Vo(List<QualityTestProjectViewDto> source);

    /**
     * 实体page转换viewDto page
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link QualityTestProjectViewDto }>
     */
    PageInfo<QualityTestProjectViewDto> entityPage2ViewPage(PageInfo<QualityTestProject> source);
}
