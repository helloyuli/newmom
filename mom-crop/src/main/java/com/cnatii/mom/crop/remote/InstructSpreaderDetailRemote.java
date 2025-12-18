package com.cnatii.mom.crop.remote;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailViewDto;
import com.cnatii.mom.crop.biz.InstructSpreaderDetailBiz;
import com.cnatii.mom.crop.entity.InstructSpreaderDetail;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailMapper;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


/**
 * @Description: 拉布记录
 * @Author: sxm
 * @Date: 2024/4/10 15:35
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/crop_instruct_spreader_detail")
public class InstructSpreaderDetailRemote {

    @Resource
    InstructSpreaderDetailBiz biz;

    /**
     * @Description:
     * @Author: sxm
     * @Date: 2024/4/10 15:30
     */
    @PostMapping("/queryList")
    List<InstructSpreaderDetailViewDto> queryList(@RequestBody InstructSpreaderDetailQueryDto build) {
        List<InstructSpreaderDetail> spreaderDetailList = biz.queryList(build);
        return InstructSpreaderDetailMapper.INSTANCE.entityList2ViewDtoList(spreaderDetailList);
    }

    @PostMapping("/updateReportStatus")
    public Boolean updateReportStatus(@RequestBody List<String> spreaderDetailIdList) {
        if (CollUtil.isEmpty(spreaderDetailIdList)) {
            return false;
        }

        List<InstructSpreaderDetail> spreaderDetails = new ArrayList<>();
        spreaderDetailIdList.forEach(f -> {
            InstructSpreaderDetail spreaderDetail = InstructSpreaderDetail.builder()
                    .id(f)
                    .reportStatus(Boolean.TRUE)
                    .build();
            spreaderDetail.setUpdateTime(LocalDateTime.now());
            spreaderDetails.add(spreaderDetail);
        });
        return biz.updateBatchById(spreaderDetails);

//
//        LambdaUpdateWrapper<InstructSpreaderDetail> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
//        lambdaUpdateWrapper.in(InstructSpreaderDetail::getId, spreaderDetailIdList)
//                .set(InstructSpreaderDetail::getReportStatus, Boolean.TRUE)
//                .set(InstructSpreaderDetail::getUpdateTime, LocalDateTime.now());
//        return biz.update(lambdaUpdateWrapper);
    }


}
