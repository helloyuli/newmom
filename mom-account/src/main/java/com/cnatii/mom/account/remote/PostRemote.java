package com.cnatii.mom.account.remote;


import com.cnatii.mom.account.biz.PostBiz;
import com.cnatii.mom.account.entity.Post;
import com.cnatii.mom.account.mapper.PostMapper;
import com.cnatii.mom.common.account.dto.query.AccountPostQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountPostViewDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/post")
public class PostRemote {

    private final PostBiz biz;

    /**
     * 查询岗位列表
     *
     * @param queryDto 查询参数
     * @return 岗位列表
     */
    @PostMapping("/queryList")
    List<AccountPostViewDto> queryList(@RequestBody AccountPostQueryDto queryDto){
        List<Post> postList = biz.queryList(queryDto);
        return PostMapper.INSTANCE.entityList2ViewDtoList(postList);
    }

}
