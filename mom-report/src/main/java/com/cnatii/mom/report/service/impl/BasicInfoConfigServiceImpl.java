package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.service.BasicInfoConfigService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BasicInfoConfigServiceImpl implements BasicInfoConfigService {

    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;

    @Override
    public int billData(LocalDate date) {
        List<BasicInfoConfigDto> billList = dataBasicInfoConfigClient.queryListByParentCode(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.BILLDATA.getCode());
        BasicInfoConfigDto configDto = billList.stream()
                .filter(billDate -> billDate.getCode().equals(String.valueOf(date.getMonthValue())))
                .findFirst()
                .orElse(null);
        if (configDto != null) {
            int dayNum = Integer.parseInt(configDto.getName());
            if (date.getDayOfMonth() > dayNum) {
                return dayNum;
            }
        }
        return 0;
    }

    /**
     * 获取真实的货号
     *
     * @param articleNo 文章编号
     * @return {@link String }
     */
    @Override
    public String getRealArticleNo(String articleNo) {
        //{"code":"旧货号","name":"新货号"}
        //备用方案  返单货号
        List<BasicInfoConfigDto> articleNoChangeList = dataBasicInfoConfigClient.queryListByParentCode(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.HANGERARTICLENOCHANGE.getCode());
        //处理翻单货号
        if (CollUtil.isNotEmpty(articleNoChangeList)) {
            for (BasicInfoConfigDto configDto : articleNoChangeList) {
                if (configDto.getName().equals(articleNo)) {
                    return configDto.getCode();
                }
            }
        }
        return articleNo;
    }


    @Override
    public void initBillData(List<YieldApprove> list) {
        //按照租户ID分组
        list.stream().collect(Collectors.groupingBy(YieldApprove::getTenantId)).forEach((tenantId, yieldApproves) -> {
            //按照租户ID分组
            List<BasicInfoConfigDto> billList = dataBasicInfoConfigClient.queryListByParentCode(tenantId, BasicInfoConfigCodeEnum.BILLDATA.getCode());


            for (YieldApprove info : yieldApproves) {
                BasicInfoConfigDto configDto = billList.stream()
                        .filter(billDate -> billDate.getCode().equals(String.valueOf(info.getBillDate().getMonthValue())))
                        .findFirst()
                        .orElse(null);
                if (configDto != null) {
                    int dayNum = Integer.parseInt(configDto.getName());
                    if (info.getBillDate().getDayOfMonth() > dayNum) {
                        LocalDate date = LocalDate.of(info.getBillDate().getYear(), info.getBillDate().getMonthValue(), 1);
                        info.setBillDate(date.plusMonths(1));
                    }
                }
            }
        });
    }


    /**
     * 手工制品无变化
     *
     * @param approveAddList 批准添加数据
     */
    @Override
    public void handArticleNoChange(List<YieldApprove> approveAddList) {

        //按照租户ID分组
        approveAddList.stream().collect(Collectors.groupingBy(YieldApprove::getTenantId)).forEach((tenantId, yieldApproves) -> {
            //{"code":"旧货号","name":"新货号"}
            //备用方案  返单货号
            List<BasicInfoConfigDto> articleNoChangeList = dataBasicInfoConfigClient.queryListByParentCode(tenantId, BasicInfoConfigCodeEnum.HANGERARTICLENOCHANGE.getCode());
            //处理翻单货号
            if (CollUtil.isNotEmpty(articleNoChangeList)) {
                for (BasicInfoConfigDto configDto : articleNoChangeList) {
                    List<YieldApprove> list = yieldApproves.stream()
                            .filter(f -> f.getArticleNo().equals(configDto.getCode()))
                            .collect(Collectors.toList());
                    if (CollUtil.isNotEmpty(list)) {
                        for (YieldApprove data : list) {
                            data.setArticleNo(configDto.getName());
                        }
                    }
                }
            }
        });


    }

}
