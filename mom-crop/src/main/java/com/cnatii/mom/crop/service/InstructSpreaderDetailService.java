package com.cnatii.mom.crop.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.entity.InstructFromAll;
import com.cnatii.mom.crop.entity.InstructSpreaderDetail;
import com.cnatii.mom.crop.vo.input.DeleteInfoVo;
import com.cnatii.mom.crop.vo.input.InstructSpreaderDetailFormAllPostVo;
import com.cnatii.mom.crop.vo.input.InstructSpreaderDetailPostIndexVo;
import com.cnatii.mom.crop.vo.input.InstructSpreaderDetailPostTimeVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailClothGetVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailGetVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailVo;
import com.cnatii.mom.crop.vo.query.InstructSpreaderDetailQueryCheckVo;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 拉布记录详情 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
public interface InstructSpreaderDetailService {

    /**
     * 查询物料是否存在
     * @param instructSpreaderDetailQueryCheckVo
     * @return
     */
    public boolean check(InstructSpreaderDetailQueryCheckVo instructSpreaderDetailQueryCheckVo);

    /**
     * 根据条件查询拉布信息详情
     * @param id
     * @return
     */
    public InstructSpreaderDetailVo querySpreaderDetailInput(String id);


    /**
     * 根据条件查询拉布信息详情
     * @param id
     * @return
     */
    public InstructSpreaderDetailVo querySpreaderDetail(String id);

    /**
     * 批量保存一个床次
     * @return
     */
    boolean batchAdd(List<InstructSpreaderDetailAddDto> instructSpreaderDetailAddDtoList);

    /**
     * 修改拉布开始时间
     * @param id
     * @return
     */
    boolean updateTime(String id);




    /**
     * 根据裁剪任务单主键查询拉床次
     * @param instructFormOrAllocationId
     * @return
     */
    List<Integer> queryTaskTimes(String instructFormOrAllocationId);

    /**
     * 根据裁剪单主键查询拉床次详情
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean modifyCropFlag(InstructSpreaderDetailModifyDto modifyDto);



    /**
     * 保存拉布详情,根据裁剪任务分配来进行，一个工作指令单对应的是多个裁剪任务分配数据
     *
     * @param spreaderDetailAddDtos
     * @return
     */
    JSONArray  saveAndCompleteByAllocationFromAll(List<InstructSpreaderDetailAddDto> spreaderDetailAddDtos);


    /**
     * 新-根据裁剪单主键查询拉布详情
     * @param formAllocationId 分配id
     * @return
     */
    InstructSpreaderDetailVo querySpreaderDetailInputByAllocationId(String formAllocationId);

    /**
     * 新-根据裁剪单主键查询拉布详情历史信息
     * @param formAllocationId 分配id
     * @return
     */
    InstructSpreaderDetailVo querySpreaderDetailInfoByAllocationId(String formAllocationId);

    /**
     * 删除裁剪拉布记录
     * @param deleteInfoVo
     * @return
     */
    boolean deleteSpreaderDetail(DeleteInfoVo deleteInfoVo);

    /**
     * 查询最新分配裁剪单
     * @param param
     * @return
     */
    JSONObject queryLastAllocationForm(String param);

    /**
     *  平板拉布-快速填充卷包拉布记录
     * @param param
     * @return
     */
    List<InstructSpreaderDetailClothGetVo> fastFillDetailCloth(String param);


    /**
     * 分配层数退回
     * @param param
     * @return
     */
    String returnAllocatedStorey(String param);

    /**
     * 新-拉布记录--保存/完成
     * @param postVo
     * @return
     */
    JSONArray saveAndCompleteByAllocationFromAllNew(@Valid InstructSpreaderDetailFormAllPostVo postVo);


}
