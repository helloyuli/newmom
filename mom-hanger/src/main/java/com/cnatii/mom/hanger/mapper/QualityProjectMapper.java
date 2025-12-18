package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.QualityProjectAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityProjectModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityProjectQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityProjectViewDto;
import com.cnatii.mom.hanger.entity.QualityProject;
import com.cnatii.mom.hanger.vo.input.QualityProjectPostVo;
import com.cnatii.mom.hanger.vo.input.QualityProjectPutVo;
import com.cnatii.mom.hanger.vo.output.QualityProjectGetVo;
import com.cnatii.mom.hanger.vo.query.QualityProjectQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂检验项目 转换器
 * </p>
 *
 * @author liyang
 * @since 2024-04-28
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface QualityProjectMapper {

    QualityProjectMapper INSTANCE = Mappers.getMapper(QualityProjectMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link QualityProjectAddDto }
     */
    QualityProjectAddDto postVo2Dto(QualityProjectPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link QualityProject }
     */
    QualityProject addDto2Entity(QualityProjectAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link QualityProject }>
     */
    List<QualityProject> addDtoList2Entity(List<QualityProjectAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link QualityProjectModifyDto }
     */
    QualityProjectModifyDto putVo2Dto(QualityProjectPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link QualityProject }
     */
    QualityProject modifyDto2Entity(QualityProjectModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link QualityProjectQueryDto }
     */
    QualityProjectQueryDto queryVo2Dto(QualityProjectQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link QualityProjectViewDto }
     */
    QualityProjectViewDto entity2ViewDto(QualityProject source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityProjectViewDto }>
     */
    List<QualityProjectViewDto> entityList2ViewDtoList(List<QualityProject> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link QualityProjectGetVo }
     */
    QualityProjectGetVo entity2Vo(QualityProject source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityProjectGetVo }>
     */
    List<QualityProjectGetVo> entityList2VoList(List<QualityProject> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link QualityProjectGetVo }
     */
    QualityProjectGetVo viewDto2Vo(QualityProjectViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityProjectGetVo }>
     */
    List<QualityProjectGetVo> viewDtoList2Vo(List<QualityProjectViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link QualityProjectViewDto }>
     */
    PageInfo<QualityProjectViewDto> entityPage2ViewPage(PageInfo<QualityProject> source);
}
