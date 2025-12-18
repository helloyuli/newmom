package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.StorageTaskAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StorageTaskModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StorageTaskQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StorageTaskViewDto;
import com.cnatii.mom.hanger.entity.StorageTask;
import com.cnatii.mom.hanger.vo.input.StorageTaskPostVo;
import com.cnatii.mom.hanger.vo.input.StorageTaskPutVo;
import com.cnatii.mom.hanger.vo.output.StorageTaskGetVo;
import com.cnatii.mom.hanger.vo.query.StorageTaskQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 存储杆呼叫任务主表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StorageTaskMapper {

    StorageTaskMapper INSTANCE = Mappers.getMapper(StorageTaskMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link StorageTaskAddDto }
     */
    StorageTaskAddDto postVo2Dto(StorageTaskPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link StorageTask }
     */
    StorageTask addDto2Entity(StorageTaskAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link StorageTask }>
     */
    List<StorageTask> addDtoList2Entity(List<StorageTaskAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link StorageTaskModifyDto }
     */
    StorageTaskModifyDto putVo2Dto(StorageTaskPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link StorageTask }
     */
    StorageTask modifyDto2Entity(StorageTaskModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link StorageTaskQueryDto }
     */
    StorageTaskQueryDto queryVo2Dto(StorageTaskQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link StorageTaskViewDto }
     */
    StorageTaskViewDto entity2ViewDto(StorageTask source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link StorageTaskViewDto }>
     */
    List<StorageTaskViewDto> entityList2ViewDtoList(List<StorageTask> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link StorageTaskGetVo }
     */
    StorageTaskGetVo entity2Vo(StorageTask source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StorageTaskGetVo }>
     */
    List<StorageTaskGetVo> entityList2VoList(List<StorageTask> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link StorageTaskGetVo }
     */
    StorageTaskGetVo viewDto2Vo(StorageTaskViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StorageTaskGetVo }>
     */
    List<StorageTaskGetVo> viewDtoList2Vo(List<StorageTaskViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link StorageTaskViewDto }>
     */
    PageInfo<StorageTaskViewDto> entityPage2ViewPage(PageInfo<StorageTask> source);
}
