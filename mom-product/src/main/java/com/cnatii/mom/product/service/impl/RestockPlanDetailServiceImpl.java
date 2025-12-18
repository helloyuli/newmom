package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.query.RestockPlanDetailQueryDto;
import com.cnatii.mom.product.biz.CropPlanBiz;
import com.cnatii.mom.product.biz.RestockPlanDetailBiz;
import com.cnatii.mom.product.entity.CropPlan;
import com.cnatii.mom.product.entity.RestockPlanDetail;
import com.cnatii.mom.product.mapper.RestockPlanDetailMapper;
import com.cnatii.mom.product.service.RestockPlanDetailService;
import com.cnatii.mom.product.vo.output.CropPlanRestockDetailsGetVo;
import com.cnatii.mom.product.vo.output.CropPlanRestockGetVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 补裁计划明细表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
@Service
public class RestockPlanDetailServiceImpl implements RestockPlanDetailService {

    @Resource
    private RestockPlanDetailBiz biz;

    @Resource
    private CropPlanBiz planBiz;

    /**
     * @param cropPlanId 裁剪计划id
     * @return {@link CropPlanRestockGetVo }
     */
    @Override
    public CropPlanRestockGetVo queryByDetail(String cropPlanId) {
        // 查询对应裁剪计划
        CropPlan cropPlan = planBiz.queryById(cropPlanId);
        if (cropPlan == null) {
            throw new ServiceException("裁剪计划不存在");
        }

        // 查询明细数据
        RestockPlanDetailQueryDto detailQueryDto = RestockPlanDetailQueryDto.builder().cropPlanId(cropPlanId).build();
        detailQueryDto.setSortColumn("+article_no,+sort_number");
        List<RestockPlanDetail> list = biz.queryList(detailQueryDto);
        if (CollUtil.isEmpty(list)) {
            return null;
        }

        // 判断部分补裁还是全部补裁
        CropPlanRestockGetVo restockGetVo = new CropPlanRestockGetVo();
        restockGetVo.setId(cropPlanId);
        restockGetVo.setRestockStatus(cropPlan.getRestockStatus());

        List<CropPlanRestockDetailsGetVo> restockDetailsPostVoList = new ArrayList<>();
        if (cropPlan.getRestockStatus()) {
            // 按照顺序号 + 货号+ 尺码 + 数量 + 编号，进行分组
            Map<GroupingKey, List<RestockPlanDetail>> restockPlanDetailGroup = list.stream().collect(Collectors
                    .groupingBy(rest -> new GroupingKey(rest.getSortNumber(), rest.getArticleNo(), rest.getMeasures(), rest.getCode())));
            for (Map.Entry<GroupingKey, List<RestockPlanDetail>> entry : restockPlanDetailGroup.entrySet()) {
                // 获取第一个列表
                RestockPlanDetail restockPlanDetail = entry.getValue().stream().findFirst().orElse(null);
                if (restockPlanDetail == null) {
                    continue;
                }
                CropPlanRestockDetailsGetVo restockDetailsPostVo = CropPlanRestockDetailsGetVo.builder()
                        .serialNumber(restockPlanDetail.getSortNumber())
                        .articleNo(restockPlanDetail.getArticleNo())
                        .measures(restockPlanDetail.getMeasures())
                        .restockNum(restockPlanDetail.getRestockNum())
                        .code(restockPlanDetail.getCode())
                        .deptId(restockPlanDetail.getDeptId())
                        .deptName(restockPlanDetail.getDeptName())
                        .responsiblePersonName(restockPlanDetail.getResponsiblePersonName())
                        .remark(restockPlanDetail.getRemark())
                        .isAddAccessory(restockPlanDetail.getIsAddAccessory())
                        .build();
                // 截取开始数量和结束数量
                splitCode(restockPlanDetail, restockDetailsPostVo);
                restockDetailsPostVoList.add(restockDetailsPostVo);

            }
        } else {
            for (RestockPlanDetail planDetail : list) {
                CropPlanRestockDetailsGetVo detailsGetVo = RestockPlanDetailMapper.INSTANCE.entity2restockGetVo(planDetail);
                detailsGetVo.setSerialNumber(planDetail.getSortNumber());
                splitCode(planDetail, detailsGetVo);
                restockDetailsPostVoList.add(detailsGetVo);
            }
        }
        restockGetVo.setRestockDetailsPostVoList(restockDetailsPostVoList);

        return restockGetVo;
    }

    private record GroupingKey(Integer sortNumber, String articleNo, String measures, String code) {

    }

    /**
     *  截取补裁数量
     *
     * @param restockPlanDetail 补裁计划明细
     * @param restockDetailsPostVo 补裁计划明细返回
     */
    private void splitCode(RestockPlanDetail restockPlanDetail, CropPlanRestockDetailsGetVo restockDetailsPostVo) {
        String detailCode = restockPlanDetail.getCode();
        if (StrUtil.isNotBlank(detailCode)) {
            String[] split = detailCode.split("-");
            if (split.length > 1) {
                restockDetailsPostVo.setStartNum(Integer.parseInt(split[0]));
                restockDetailsPostVo.setEndNum(Integer.parseInt(split[1]));

            }
        }
    }
}
