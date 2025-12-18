package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.PreMeetingParticipantsAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingParticipantsModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingParticipantsQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingParticipantsViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 产前会议-参会人员 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-16
 */
public interface PreMeetingParticipantsService {

    /**
     * 通过产前会议id查询参会人员详情
     * @param id
     * @return
     */
    List<PreMeetingParticipantsViewDto> queryByMeetingId(String id);
}
