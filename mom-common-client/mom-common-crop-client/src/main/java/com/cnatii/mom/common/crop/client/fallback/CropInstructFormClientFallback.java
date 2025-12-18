package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.CropInstructFormClient;
import com.cnatii.mom.common.crop.dto.add.CropInstructFormAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropMatingStatisticQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.crop.dto.view.MatingStatisticViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 裁剪任务单 服务类 (0.3优化 裁剪指令单功能改成裁剪任务单)
 * <p>
 * *******废弃: 裁剪指令单 服务类 ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
@Component
public class CropInstructFormClientFallback implements CropInstructFormClient {

    @Override
    public List<MatingStatisticViewDto> matingStatisticCJ(CropMatingStatisticQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public CropInstructFormViewDto queryByModel(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<CropInstructFormViewDto> queryList(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<CropInstructFormViewDto> queryInitList(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<CropInstructFormViewDto> addBatch(List<CropInstructFormAddDto> cropInstructFormAddDtoList) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean deleteByCropCode(String id) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public void updateUsage(CropInstructFormModifyDto instructFormModifyDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public void updateUsageBatch(List<CropInstructFormModifyDto> instructFormModifyDtos) {
        throw new RuntimeException();
    }

    @Override
    public Boolean update(CropInstructFormModifyDto cropInstructFormModifyDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean updateBatch(List<CropInstructFormModifyDto> cropInstructFormModifyDtoList) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean deleteBatch(List<String> instructFormIdList) {
        throw new RuntimeException("访问接口异常");
    }


}
