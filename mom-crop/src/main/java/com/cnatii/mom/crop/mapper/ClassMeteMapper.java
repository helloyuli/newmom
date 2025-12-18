package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.ClassMeteAddDto;
import com.cnatii.mom.common.crop.dto.modify.ClassMeteModifyDto;
import com.cnatii.mom.common.crop.dto.query.ClassMeteQueryDto;
import com.cnatii.mom.common.crop.dto.view.ClassMeteViewDto;
import com.cnatii.mom.crop.entity.ClassMete;
import com.cnatii.mom.crop.vo.input.ClassMetePostVo;
import com.cnatii.mom.crop.vo.input.ClassMetePutVo;
import com.cnatii.mom.crop.vo.output.ClassMeteGetVo;
import com.cnatii.mom.crop.vo.query.ClassMeteQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪班组分配 转换器
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ClassMeteMapper {

    ClassMeteMapper INSTANCE = Mappers.getMapper(ClassMeteMapper.class);

    /**
     * 新增对象转换为新增dto
     *
     * @param source 来源
     * @return {@link ClassMeteAddDto }
     */
    ClassMeteAddDto postVo2Dto(ClassMetePostVo source);

    /**
     * 新增dto转换为实体
     *
     * @param source 来源
     * @return {@link ClassMete }
     */
    ClassMete addDto2Entity(ClassMeteAddDto source);

    /**
     * 新增dto列表转换为实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link ClassMete }>
     */
    List<ClassMete> addDtoList2Entity(List<ClassMeteAddDto> source);


    /**
     * 将ClassMetePutVo对象转换为ClassMeteModifyDto对象。
     * 此方法用于处理业务逻辑中针对类元数据更新场景下的对象转换工作，确保数据模型的正确性和一致性。
     *
     * @param source ClassMetePutVo类型的参数，代表需要更新的类元数据的信息。
     * @return 返回ClassMeteModifyDto类型的对象，包含从源对象转换而来的类元数据更新信息。
     */
    ClassMeteModifyDto putVo2Dto(ClassMetePutVo source);


    /**
     * 将数据传输对象(DTO)转换为实体类(Entity)。
     * 此方法用于将来自外部系统的数据表示转换为应用程序内部使用的实体类实例。
     * 这种转换是数据访问层和业务逻辑层之间解耦的关键，允许两者独立变化。
     *
     * @param source ClassMeteModifyDto类型的参数，表示待转换的DTO对象。
     *               DTO（Data Transfer Object）充当了数据库实体类和外部系统之间的数据传递媒介。
     * @return 返回转换后的ClassMete实体类对象。
     *         实体类在应用程序中通常用于表示数据库中的记录，提供了一种面向对象的访问和操作数据库数据的方式。
     */
    ClassMete modifyDto2Entity(ClassMeteModifyDto source);

    /**
     * 查询vo转换为dto
     *
     * @param source 来源
     * @return {@link ClassMeteQueryDto }
     */
    ClassMeteQueryDto queryVo2Dto(ClassMeteQueryVo source);

    /**
     * 实体对象转换为视图dto
     *
     * @param source 来源
     * @return {@link ClassMeteViewDto }
     */
    ClassMeteViewDto entity2ViewDto(ClassMete source);

    /**
     * 实体列表转换为视图dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ClassMeteViewDto }>
     */
    List<ClassMeteViewDto> entityList2ViewDtoList(List<ClassMete> source);

    /**
     * 实体转换为视图vo
     *
     * @param source 来源
     * @return {@link ClassMeteGetVo }
     */
    ClassMeteGetVo entity2Vo(ClassMete source);

    /**
     * 实体列表转换为视图vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ClassMeteGetVo }>
     */
    List<ClassMeteGetVo> entityList2VoList(List<ClassMete> source);

    /**
     * dto对象转换为视图vo
     *
     * @param source 来源
     * @return {@link ClassMeteGetVo }
     */
    ClassMeteGetVo viewDto2Vo(ClassMeteViewDto source);

    /**
     * 视图dto列表转换为视图vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ClassMeteGetVo }>
     */
    List<ClassMeteGetVo> viewDtoList2Vo(List<ClassMeteViewDto> source);

    /**
     * 实体分页对象转换为视图分页对象
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ClassMeteViewDto }>
     */
    PageInfo<ClassMeteViewDto> entityPage2ViewPage(PageInfo<ClassMete> source);
}
