package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.add.TransferTimeRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.TransferTimeRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.TransferTimeRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.TransferTimeRuleViewDto;
import com.cnatii.mom.product.biz.TransferTimeRuleBiz;
import com.cnatii.mom.product.entity.TransferTimeRule;
import com.cnatii.mom.product.mapper.TransferTimeRuleMapper;
import com.cnatii.mom.product.service.TransferTimeRuleService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 转款时间规则 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Service
public class TransferTimeRuleServiceImpl implements TransferTimeRuleService {

    @Resource
    private TransferTimeRuleBiz biz;

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 14:12:18
     */
    @Override
    public Boolean add(TransferTimeRuleAddDto addDto) {
        if (addDto == null) {
            return false;
        }
        // 查询是否存在相同的转款时间特殊工艺
        List<TransferTimeRule> transferTimeRules = biz.queryList(TransferTimeRuleQueryDto.builder().specialCraftsmanship(addDto.getSpecialCraftsmanship()).build());

        // 统一数值校验
        TransferTimeRuleModifyDto transferTimeRuleModifyDto = TransferTimeRuleMapper.INSTANCE.addDto2Dto(addDto);
        verified(transferTimeRuleModifyDto);

        if (CollUtil.isNotEmpty(transferTimeRules)){
            throw new IllegalArgumentException("特殊工艺已存在,请勿重复添加");
        }
        return biz.add(addDto);
    }

    /**
     * 修改
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 14:19:46
     */
    @Override
    public Boolean update(TransferTimeRuleModifyDto modifyDto) {
        TransferTimeRule transferTimeRule = biz.queryById(modifyDto.getId());
        if (transferTimeRule == null) {
            throw new ServiceException("转款时间规则不存在");
        }
        // 统一数值校验
        verified(modifyDto);
        return biz.update(modifyDto);
    }


    /**
     * 查询时间规则页面  分页查询
     *
     * @param queryTransferTimeRuleDto 查询传输时间规则dto
     * @return {@link PageInfo }<{@link TransferTimeRuleViewDto }>
     * @author lifuhao
     * @date 2024/05/26 11:20:20
     */
    @Override
    public PageInfo<TransferTimeRuleViewDto> queryTransferTimeRulePage(TransferTimeRuleQueryDto queryTransferTimeRuleDto) {
        PageInfo<TransferTimeRuleViewDto> transferTimeRuleViewDtoPageInfo = biz.queryTransferTimeRulePage(queryTransferTimeRuleDto.setDelFlag(Boolean.FALSE));

        if (transferTimeRuleViewDtoPageInfo == null){
            return null;
        }
        for (TransferTimeRuleViewDto transferTimeRuleViewDto : transferTimeRuleViewDtoPageInfo.getList()) {

            if ("默认规则".equals(transferTimeRuleViewDto.getRuleName())){
                transferTimeRuleViewDto.setBtnsStatus(0);
            }else{
                transferTimeRuleViewDto.setBtnsStatus(1);
            }


            if (transferTimeRuleViewDto.getTrainingTime() !=null ) {
                transferTimeRuleViewDto.setTrainingTimeName("新款上线日期提前"+transferTimeRuleViewDto.getTrainingTime()+"天");
            }
            if (transferTimeRuleViewDto.getCropMatchingDate() !=null ) {
                transferTimeRuleViewDto.setCropMatchingDateName("培训时间提前"+transferTimeRuleViewDto.getCropMatchingDate()+"天");
            }
            if (transferTimeRuleViewDto.getPrenatalSampleDate() !=null ) {
                transferTimeRuleViewDto.setPrenatalSampleDateName("新款上线日期提前"+transferTimeRuleViewDto.getPrenatalSampleDate()+"天");
            }
            if (transferTimeRuleViewDto.getTrimmingMatchingDate() !=null ) {
                transferTimeRuleViewDto.setTrimmingMatchingDateName("新款上线日期提前"+transferTimeRuleViewDto.getTrimmingMatchingDate()+"天");
            }
        }
        return transferTimeRuleViewDtoPageInfo;

    }

    private static void verified(TransferTimeRuleModifyDto modifyDto) {
        if (modifyDto.getTrainingTime() != null) {
            if (modifyDto.getTrainingTime() < 0) {
                throw new ServiceException("培训时间不能为负数");
            }
        }
        if (modifyDto.getCropMatchingDate() != null) {
            if (modifyDto.getCropMatchingDate() < 0) {
                throw new ServiceException("裁剪配套日期不能为负数");
            }
        }
        if (modifyDto.getPrenatalSampleDate() != null) {
            if (modifyDto.getPrenatalSampleDate() < 0) {
                throw new ServiceException("产前样/报补裁日期不能为负数");
            }
        }
    }
}
