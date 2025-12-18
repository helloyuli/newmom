package com.cnatii.mom.product.mapper;


import com.cnatii.mom.common.product.dto.view.other.ModelTemplateDto;
import com.cnatii.mom.product.vo.output.other.ModelTemplateVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;



/**
 * <p>
 * 裁剪计划主表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OtherMapper {

    OtherMapper INSTANCE = Mappers.getMapper(OtherMapper.class);

    /**
     * 模型模板dto2 vo
     *
     * @param source 来源
     * @return {@link ModelTemplateVo }
     */
    ModelTemplateVo modelTemplateDto2Vo(ModelTemplateDto source);
}
