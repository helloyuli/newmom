package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.PreMeetingParticipantsQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingParticipantsViewDto;
import com.cnatii.mom.product.biz.PreMeetingParticipantsBiz;
import com.cnatii.mom.product.entity.PreMeetingParticipants;
import com.cnatii.mom.product.mapper.PreMeetingParticipantsMapper;
import com.cnatii.mom.product.service.PreMeetingParticipantsService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 产前会议-参会人员 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-10-16
 */
@Service
public class PreMeetingParticipantsServiceImpl implements PreMeetingParticipantsService {

    private final PreMeetingParticipantsBiz biz;

    public PreMeetingParticipantsServiceImpl(PreMeetingParticipantsBiz biz) {
        this.biz = biz;
    }

    /**
     * 通过产前会议id查询参会人员详情
     * @param id
     * @return
     */
    @Override
    public List<PreMeetingParticipantsViewDto> queryByMeetingId(String id) {
        List<PreMeetingParticipants> preMeetingParticipants = biz.queryList(PreMeetingParticipantsQueryDto.builder().prePlanMeetingId(id).build());
        if (CollUtil.isEmpty(preMeetingParticipants)){
            return null;
        }
        return PreMeetingParticipantsMapper.INSTANCE.entityList2ViewDtoList(preMeetingParticipants);
    }
}
