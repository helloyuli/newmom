package com.cnatii.mom.crop.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.InstructFormClothBindAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormAllocationQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormClothBindQueryDto;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.crop.biz.CropInstructFormBiz;
import com.cnatii.mom.crop.biz.InstructFormAllocationBiz;
import com.cnatii.mom.crop.biz.InstructFormClothBindBiz;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.entity.InstructFormAllocation;
import com.cnatii.mom.crop.entity.InstructFormClothBind;
import com.cnatii.mom.crop.service.InstructFormClothBindService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * <p>
 * 菲票打印卷包绑定表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-03-23
 */
@Service
public class InstructFormClothBindServiceImpl implements InstructFormClothBindService {

    private final InstructFormClothBindBiz biz;
    private final CropInstructFormBiz instructFormBiz;
    private final InstructFormAllocationBiz instructFormAllocationBiz;

    @Autowired
    public InstructFormClothBindServiceImpl(InstructFormClothBindBiz biz, CropInstructFormBiz instructFormBiz, InstructFormAllocationBiz instructFormAllocationBiz) {
        this.biz = biz;
        this.instructFormBiz = instructFormBiz;
        this.instructFormAllocationBiz = instructFormAllocationBiz;
    }

    @Override
    public Boolean batchAdd(InstructFormClothBindAddDto formClothBindAddDto) {

        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(formClothBindAddDto.getCropInstructFormAllocationId());
        if (ObjectUtil.isEmpty(formAllocation)){
            throw new ServiceException("裁剪任务分配为空");
        }
        if (CollUtil.isEmpty(formClothBindAddDto.getInstructFormClothBindList())){
            throw new ServiceException("数据不能为空");
        }

        //查询裁剪任务
        CropInstructForm instructForm = instructFormBiz.queryById(formAllocation.getInstructFormId());
        if (ObjectUtil.isEmpty(instructForm)){
            throw new ServiceException("裁剪任务为空");
        }

        //数据解析处理
        List<InstructFormClothBindAddDto> formClothBindList = formClothBindAddDto.getInstructFormClothBindList();

        InstructFormClothBindAddDto clothBindAddDto = formClothBindList.get(0);

        //先查询出来如果有删除一遍(因为防止有人保持之后又取消了)
        InstructFormClothBindQueryDto clothBindQueryDto = InstructFormClothBindQueryDto.builder().build();
        clothBindQueryDto.setBedNumber(formClothBindAddDto.getBedNumber());
        clothBindQueryDto.setEqModelId(formClothBindAddDto.getModelId());
        clothBindQueryDto.setNextId(clothBindAddDto.getNextId());
        clothBindQueryDto.setEqMeasures(formClothBindAddDto.getMeasures());
        clothBindQueryDto.setEqInstructSpreaderDetailId(formClothBindAddDto.getInstructSpreaderDetailId());
        List<InstructFormClothBind> formClothBinds = biz.queryList(clothBindQueryDto);
        if (CollUtil.isNotEmpty(formClothBinds)){
            List<String> instructFormClothBindIdList = formClothBinds.stream().map(InstructFormClothBind::getId).toList();
            biz.removeBatchByIds(instructFormClothBindIdList);
        }


        int instructFormClothBindSum = 0;
        int historyPgNumber = 0;
        int allPgNumber = formClothBindList.size();

        //更改说明:菲票打印卷包绑定表，如果多任务合并打印，且相同顺序号的时候，编号code需要递增
        if (instructForm.getPartCode().equals(PartCodeStatus.INDEX.getValue())){
            List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllId(formAllocation.getCropInstructFormAllId()).build());
            //获取当前裁剪任务下所有裁剪单（A布种生成卷包布种的时候，相同顺序号，编号需要递增）
            List<InstructFormClothBind> instructFormClothBinds = biz.queryList(InstructFormClothBindQueryDto.builder().nextId(clothBindAddDto.getNextId()).instructFormIdList(instructFormAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList()).bedNumber(formClothBindAddDto.getBedNumber()).build());
            if (CollUtil.isNotEmpty(instructFormClothBinds)){
                instructFormClothBindSum = instructFormClothBinds.stream().mapToInt(InstructFormClothBind::getNumber).sum();
                historyPgNumber = instructFormClothBinds.size();

                allPgNumber = instructFormClothBinds.size() + formClothBindList.size();


                //历史的件数更新
                int finalAllPgNumber = allPgNumber;
                instructFormClothBinds.forEach(f  -> f.setPgNumberCode(finalAllPgNumber + "/" + f.getNumber()));
            }

        }



        String piecesCopy = formClothBindAddDto.getBedNumber() + "/" + formClothBindAddDto.getBedNumber();

        //保存数据
        int finalInstructFormClothBindSum = instructFormClothBindSum;
        int finalPistoryPgNumber = historyPgNumber;
        int finalAllPgNumber = allPgNumber;
        formClothBindList.forEach(f -> {
            f.setInstructSpreaderDetailId(formClothBindAddDto.getInstructSpreaderDetailId());
            f.setBedNumber(formClothBindAddDto.getBedNumber());
            f.setInstructFormId(instructForm.getId());
            f.setMeasures(formClothBindAddDto.getMeasures());
            f.setModelId(instructForm.getModelId());
            f.setCropPlanTimesId(instructForm.getCropPlanTimesId());
            f.setColor(instructForm.getColourDetails());
            f.setPiecesCopy(piecesCopy);

            //如果多任务合并打印，且有相同顺序号的时候，编号code需要递增
            if (finalInstructFormClothBindSum > 0){
                String code = f.getCode();
                String[] split = code.split("-");

                String startCode = split[0];
                String endCode = split[1];

                String newCode = (Integer.parseInt(startCode) + finalInstructFormClothBindSum) + "-" + (Integer.parseInt(endCode) + finalInstructFormClothBindSum);
                f.setCode(newCode);
            }

            //件份新增
            if (finalPistoryPgNumber > 0){
                f.setPgNumber(String.valueOf(Integer.parseInt(f.getPgNumber()) + finalPistoryPgNumber));
            }

            //件份编码
            f.setPgNumberCode(finalAllPgNumber + "/" + f.getPgNumber());

        });


        return biz.batchAdd(formClothBindList);
    }


    @Override
    public Boolean clearClothBind(InstructFormClothBindQueryDto bindQueryDto) {

        if (bindQueryDto.getBedNumber() == null || StrUtil.isBlank(bindQueryDto.getInstructSpreaderDetailId())){
            throw new ServiceException("床次和拉布id必填");
        }

        List<InstructFormClothBind> instructFormClothBinds = biz.queryList(bindQueryDto);
        if (CollUtil.isEmpty(instructFormClothBinds)){
            return true;
        }

        List<String> instructFormClothBindIdList = instructFormClothBinds.stream().map(InstructFormClothBind::getId).toList();

        return biz.removeBatchByIds(instructFormClothBindIdList);
    }
}
