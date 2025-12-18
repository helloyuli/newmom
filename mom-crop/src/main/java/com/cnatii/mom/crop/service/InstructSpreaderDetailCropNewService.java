package com.cnatii.mom.crop.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.crop.vo.input.DeleteInfoVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailClothGetVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailVo;
import com.cnatii.mom.crop.vo.query.InstructSpreaderDetailQueryCheckVo;

import java.util.List;

/**
 * <p>
 * 拉布记录详情 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
public interface InstructSpreaderDetailCropNewService {


    /**
     * 开始拉布|拉布详情 查询裁剪数据
     * @param detailQueryDto
     * @return
     */
    InstructSpreaderDetailVo queryDetailByFormMarkerProp(InstructSpreaderDetailQueryDto detailQueryDto);

    /**
     * 保存拉布记录
     * @param spreaderDetailAddDtos
     * @return
     */
    Boolean saveAndCompleteByFormMarkerProp(List<InstructSpreaderDetailAddDto> spreaderDetailAddDtos);

    /**
     * 添加卷包行数计算
     * @param clothGetVo
     * @return
     */
    InstructSpreaderDetailClothGetVo calculateSpreaderDetailCloth(InstructSpreaderDetailClothGetVo clothGetVo);
}
