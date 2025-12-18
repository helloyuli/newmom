package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.data.entity.BasicInfoConfig;
import com.cnatii.mom.data.vo.output.BasicInfoConfigTreeVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 基础信息配置
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BasicInfoConfigMapper {

    BasicInfoConfigMapper INSTANCE = Mappers.getMapper(BasicInfoConfigMapper.class);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link BasicInfoConfigDto }
     */
    BasicInfoConfigDto entity2ViewDto(BasicInfoConfig source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link BasicInfoConfigDto }>
     */
    List<BasicInfoConfigDto> entityList2ViewDtoList(List<BasicInfoConfig> source);

    /**
     * 实体列表2视图树列表
     *
     * @param source 来源
     * @return {@link List }<{@link BasicInfoConfigTreeVo }>
     */
    List<BasicInfoConfigTreeVo> entityList2ViewTreeList(List<BasicInfoConfig> source);

    /**
     * 查看dto2实体
     *
     * @param source 来源
     * @return {@link BasicInfoConfig }
     */
    BasicInfoConfig viewDto2Entity(BasicInfoConfigDto source);
}
