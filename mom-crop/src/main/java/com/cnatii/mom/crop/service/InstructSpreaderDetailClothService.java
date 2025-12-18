package com.cnatii.mom.crop.service;


import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailClothAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailClothModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailClothQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailClothGetVo;

import java.util.List;

/**
 * <p>
 * 拉布记录卷包明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
public interface InstructSpreaderDetailClothService {

    List<Object> queryMarkerClothList(InstructSpreaderDetailClothQueryDto queryDto);

    Boolean splitCloth(List<InstructSpreaderDetailClothAddDto> addDtoList);

    List<InstructSpreaderDetailClothViewDto> querySpreaderDetailClothList(InstructSpreaderDetailClothQueryDto queryInstructSpreaderDetailClothDto);

    /**
     * 根据条件查询唛架床次任务->拉布记录卷包明细表列表
     * @param queryDto
     * @return
     */
    List<InstructSpreaderDetailClothViewDto> markerPropBedQueryList(InstructSpreaderDetailClothQueryDto queryDto);

    /**
     * 床次卷包详情新增、编辑保存
     * @param detailClothModifyDto
     * @return
     */
    Boolean saveOrUpdate(InstructSpreaderDetailClothModifyDto detailClothModifyDto);


    /**
     * 移除行数据(删除)
     * @param id 行id
     * @return
     */
    Boolean taDelete(String id);
}
