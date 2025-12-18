package com.cnatii.mom.crop.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.InstructFormMarkerPropAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.crop.biz.InstructFormBedBiz;
import com.cnatii.mom.crop.biz.InstructFormBedNumBiz;
import com.cnatii.mom.crop.biz.InstructFormMarkerPropBiz;
import com.cnatii.mom.crop.entity.InstructFormBed;
import com.cnatii.mom.crop.entity.InstructFormBedNum;
import com.cnatii.mom.crop.entity.InstructFormMarkerProp;
import com.cnatii.mom.crop.mapper.InstructFormMarkerPropMapper;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * <p>
 * 裁剪任务主表(布种) 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/crop_instruct_form_marker_prop")
//@AllArgsConstructor
public class InstructFormMarkerPropRemote {

    private final InstructFormMarkerPropBiz instructFormMarkerPropBiz;
    private final InstructFormBedBiz instructFormBedBiz;
    private final InstructFormBedNumBiz instructFormBedNumBiz;
    private final ProductModelClient productModelClient;
    private final AccountDeptClient accountDeptClient;

    /**
     * 查询任务列表
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    public List<InstructFormMarkerPropViewDto> queryList(@RequestBody InstructFormMarkerPropQueryDto queryDto){
        //查询任务列表
        List<InstructFormMarkerProp> instructFormMarkerProps = instructFormMarkerPropBiz.queryList(queryDto);
        if (CollUtil.isEmpty(instructFormMarkerProps)){
            return null;
        }
        return InstructFormMarkerPropMapper.INSTANCE.entityList2ViewDtoList(instructFormMarkerProps);
    }

    /**
     * 删除任务数据
     * @param modifyDto
     * @return
     */
    @PostMapping("/delete")
    public Boolean delete(@RequestBody InstructFormMarkerPropModifyDto modifyDto){

        String productInstructCropId = modifyDto.getProductInstructCropId();
        if (StrUtil.isBlank(productInstructCropId)){
            throw new ServiceException("裁剪指令单参数错误");
        }

        //删除任务
        instructFormMarkerPropBiz.remove(new LambdaQueryWrapper<InstructFormMarkerProp>().eq(InstructFormMarkerProp::getProductInstructCropId, productInstructCropId));
        //删除任务床次
        instructFormBedBiz.remove(new LambdaQueryWrapper<InstructFormBed>().eq(InstructFormBed::getProductInstructCropId, productInstructCropId));
        //删除任务床次明细
        instructFormBedNumBiz.remove(new LambdaQueryWrapper<InstructFormBedNum>().eq(InstructFormBedNum::getProductInstructCropId, productInstructCropId));

        return true;
    }


    /**
     * 批量添加任务数据(按照款维度来)
     * @param formMarkerPropAddDto
     * @return
     */
    @PostMapping("/batchAddByModel")
    public Boolean batchAddByModel(@RequestBody InstructFormMarkerPropAddDto formMarkerPropAddDto){
        if (CollUtil.isEmpty(formMarkerPropAddDto.getMarkerPropAddDtoList())
                || CollUtil.isEmpty(formMarkerPropAddDto.getBedAddDtoList())
                || CollUtil.isEmpty(formMarkerPropAddDto.getBedNumAddDtoList())){
            throw new ServiceException("裁剪任务新增参数错误");
        }
        //批量处理裁剪任务单号\任务id
        List<InstructFormMarkerPropAddDto> markerPropAddDtoList = formMarkerPropAddDto.getMarkerPropAddDtoList();

        //查询统计(自定义统计)
        //任务id
        String modelId = markerPropAddDtoList.get(0).getModelId();
        int flowingCount =instructFormMarkerPropBiz.countCustomize(InstructFormMarkerPropQueryDto.builder().modelId(modelId).build()) + 1;
        AtomicInteger flowingCountAtomic = new AtomicInteger(flowingCount);
        //任务单号统计
        InstructFormMarkerPropQueryDto formMarkerProp = InstructFormMarkerPropQueryDto
                .builder()
                .startCreateTime(LocalDateTime.of(LocalDate.from(LocalDateTime.now()),LocalDateTime.MIN.toLocalTime()))
                .endCreateTime(LocalDateTime.of(LocalDate.from(LocalDateTime.now()),LocalDateTime.MAX.toLocalTime()))
                .build();
        int taskCodeCount =instructFormMarkerPropBiz.countCustomize(formMarkerProp) + 1;
        AtomicInteger taskCodeCountAtomic = new AtomicInteger(taskCodeCount);


        //前缀拼接
        String taskCodePrefix  = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        markerPropAddDtoList.forEach(markerPropAddDto -> {
            //获取并增加
            markerPropAddDto.setFlowingId(flowingCountAtomic.getAndIncrement());
            //任务单号 (2025062200001)
            markerPropAddDto.setCropMarkerPropTaskCode( taskCodePrefix +  String.format("%05d", taskCodeCountAtomic.getAndIncrement()));
        });


        String deptName = "";
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);
        if (modelViewDto.getBrandName().equals("赞助")){
            deptName = "户外裁剪组";
        }else if (modelViewDto.getBrandName().equals("安踏") && modelViewDto.getBusinessPieceName().equals("冠军业务")){
            deptName = "户外裁剪组";
        }else if (modelViewDto.getKnitWovenDictionaryDetailName().equals("针织")){
            deptName = "针织裁剪组";
        }else if (modelViewDto.getKnitWovenDictionaryDetailName().equals("梭织")){
            deptName = "梭织裁剪组";
        }

        //获取部门自动分配
        if (StrUtil.isNotBlank(deptName)){
            AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().name(deptName).build());
            if (Objects.nonNull(accountDept)){
                markerPropAddDtoList.forEach(f ->{
                    f.setDeptId(accountDept.getId());
                    f.setDeptName(accountDept.getName());
                    f.setIsClassMete(Boolean.TRUE);
                });
            }
        }

        //新增任务唛架
        instructFormMarkerPropBiz.batchAdd(markerPropAddDtoList);
        //新增任务床次
        instructFormBedBiz.batchAdd(formMarkerPropAddDto.getBedAddDtoList());
        //新增任务床次明细
        instructFormBedNumBiz.batchAdd(formMarkerPropAddDto.getBedNumAddDtoList());

        return true;
    }

}
