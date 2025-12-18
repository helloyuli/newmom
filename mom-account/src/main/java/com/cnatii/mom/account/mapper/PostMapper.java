package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.Post;
import com.cnatii.mom.account.vo.input.PostPostVo;
import com.cnatii.mom.account.vo.input.PostPutVo;
import com.cnatii.mom.account.vo.output.PostGetVo;
import com.cnatii.mom.account.vo.query.PostQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountPostAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountPostModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountPostQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountPostViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 岗位 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PostMapper {

    PostMapper INSTANCE = Mappers.getMapper(PostMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AccountPostAddDto }
     */
    AccountPostAddDto postVo2Dto(PostPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Post }
     */
    Post addDto2Entity(AccountPostAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Post }>
     */
    List<Post> addDtoList2Entity(List<AccountPostAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AccountPostModifyDto }
     */
    AccountPostModifyDto putVo2Dto(PostPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Post }
     */
    Post modifyDto2Entity(AccountPostModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AccountPostQueryDto }
     */
    AccountPostQueryDto queryVo2Dto(PostQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link AccountPostViewDto }
     */
    AccountPostViewDto entity2ViewDto(Post source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AccountPostViewDto }>
     */
    List<AccountPostViewDto> entityList2ViewDtoList(List<Post> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PostGetVo }
     */
    PostGetVo entity2Vo(Post source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PostGetVo }>
     */
    List<PostGetVo> entityList2VoList(List<Post> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link PostGetVo }
     */
    PostGetVo viewDto2Vo(AccountPostViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PostGetVo }>
     */
    List<PostGetVo> viewDtoList2Vo(List<AccountPostViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AccountPostViewDto }>
     */
    PageInfo<AccountPostViewDto> entityPage2ViewPage(PageInfo<Post> source);
}
