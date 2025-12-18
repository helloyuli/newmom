package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.report.entity.ReceiveLog;
import com.cnatii.mom.report.vo.input.poi.EasyReceiveLogViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 领裁日志 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ReceiveLogMapper {

    ReceiveLogMapper INSTANCE = Mappers.getMapper(ReceiveLogMapper.class);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ReceiveLogViewDto }>
     */
    PageInfo<ReceiveLogViewDto> entityPage2ViewPage(PageInfo<ReceiveLog> source);

    /**
     * view2实体dto
     *
     * @param source 来源
     * @return {@link ReceiveLog }
     */
    ReceiveLog view2EntityDto(ReceiveLogViewDto source);

    /**
     * 查看列表2实体列表dto
     *
     * @param source 来源
     * @return {@link List }<{@link ReceiveLog }>
     */
    @Mapping(target = "stringValue", source = "intValue")
    List<ReceiveLog> viewList2EntityListDto(List<EasyReceiveLogViewDto> source);

    List<ReceiveLogViewDto> entityList2ViewList(List<ReceiveLog> source);
}
