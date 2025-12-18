package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.EmailRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.EmailRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.EmailRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.EmailRecordViewDto;
import com.cnatii.mom.product.entity.EmailRecord;
import com.cnatii.mom.product.vo.input.EmailRecordPostVo;
import com.cnatii.mom.product.vo.input.EmailRecordPutVo;
import com.cnatii.mom.product.vo.output.EmailRecordGetVo;
import com.cnatii.mom.product.vo.query.EmailRecordQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 采购订单邮件记录表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface EmailRecordMapper {

    EmailRecordMapper INSTANCE = Mappers.getMapper(EmailRecordMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link EmailRecordAddDto }
     */
    EmailRecordAddDto postVo2Dto(EmailRecordPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link EmailRecord }
     */
    EmailRecord addDto2Entity(EmailRecordAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link EmailRecord }>
     */
    List<EmailRecord> addDtoList2Entity(List<EmailRecordAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link EmailRecordModifyDto }
     */
    EmailRecordModifyDto putVo2Dto(EmailRecordPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link EmailRecord }
     */
    EmailRecord modifyDto2Entity(EmailRecordModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link EmailRecordQueryDto }
     */
    EmailRecordQueryDto queryVo2Dto(EmailRecordQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link EmailRecordViewDto }
     */
    EmailRecordViewDto entity2ViewDto(EmailRecord source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link EmailRecordViewDto }>
     */
    List<EmailRecordViewDto> entityList2ViewDtoList(List<EmailRecord> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link EmailRecordGetVo }
     */
    EmailRecordGetVo entity2Vo(EmailRecord source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link EmailRecordGetVo }>
     */
    List<EmailRecordGetVo> entityList2VoList(List<EmailRecord> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link EmailRecordGetVo }
     */
    EmailRecordGetVo viewDto2Vo(EmailRecordViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link EmailRecordGetVo }>
     */
    List<EmailRecordGetVo> viewDtoList2Vo(List<EmailRecordViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link EmailRecordViewDto }>
     */
    PageInfo<EmailRecordViewDto> entityPage2ViewPage(PageInfo<EmailRecord> source);
}
