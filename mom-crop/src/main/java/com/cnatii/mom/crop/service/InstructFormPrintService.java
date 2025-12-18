package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.crop.vo.input.DeleteInfoVo;
import com.cnatii.mom.crop.vo.output.Column;
import com.cnatii.mom.crop.vo.output.InstructFormPrintNewGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪指令单打印记录 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-16
 */
public interface InstructFormPrintService {


    /**
     * 查询列表包括包次对应的部位信息
     *
     * @param id
     * @return
     */
    public InstructFormPrintViewDto queryById(String id);


    /**
     * 根据小包id查询所属大包码
     *
     * @param id
     * @return
     */
    public List<InstructFormPrintViewDto> queryMinById(String id);


    /**
     * 根据大包id查询包含小包码
     *
     * @param id
     * @return
     */
    public List<InstructFormPrintViewDto> queryMaxById(String id);

    /**
     * 查询列表包括包次对应的部位信息
     *
     * @param queryInstructFormPrintDto
     * @return
     */
    List<InstructFormPrintViewDto> queryList(InstructFormPrintQueryDto queryInstructFormPrintDto);

    /**
     * 查询列表包括包次对应的部位信息
     * @param id 菲票主键
     * @return
     */
    List<InstructFormPrintViewDto> queryListMinCodeNew(String id);

    /**
     * 分页查询列表包括包次对应的部位信息
     *
     * @param queryInstructFormPrintDto
     * @return
     */
    PageInfo<InstructFormPrintViewDto> queryInstructFormPrintPage(InstructFormPrintQueryDto queryInstructFormPrintDto);
    PageInfo<InstructFormRelationViewDto> queryListFenbao(InstructFormRelationQueryDto queryDto);


    /**
     * 获取裁片信息
     *
     * @return
     */
    public List<ObjectNode> listOptionsPartName(String instructFormOrAllocationId);


    /**
     * 顺序号信息
     *
     * @return
     */
    public List<Column> listOptionsNextCode(String instructFormId);

    List<Column> optionsNextId(String instructFormOrAllocationId, Integer bedNumber);

    /**
     * 颜色信息
     *
     * @return
     */
    public List<Column> listOptionsColor(String instructFormOrAllocationId);


    /**
     * 尺码信息
     *
     * @return
     */
    public List<Column> listOptionsMeasure(String instructFormOrAllocationId);


    /**
     * 包次信息
     *
     * @return
     */
    public List<Column> listOptionsPackageTime(String instructFormOrAllocationId);

    List<InstructFormPrintViewDto> queryPrintPartList(InstructFormPrintQueryDto printQueryDto);


    ObjectNode queryCropPopUpPrompt(InstructFormRelationQueryDto instructFormRelationQueryDto);

    List<InstructFormRelationViewDto> fenbaoBySameParam(InstructFormRelationQueryDto instructFormRelationQueryDto);

    /**
     * 分页查询菲票
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link InstructFormPrintViewDto }>
     * @author lifuhao
     * @date 2025/07/08 17:18:02
     */
    PageInfo<InstructFormPrintViewDto> page(InstructFormPrintQueryDto queryDto);

    /**
     * 查询裁剪任务床次菲票列表(同安)
     * @param queryDto
     * @return
     */
    PageInfo<InstructFormPrintNewGetVo> queryBedPage(InstructFormPrintQueryDto queryDto);

    /**
     * 查询打印裁剪任务床次菲票列表(同安)
     * @param formPrintDto
     * @return
     */
    List<InstructFormPrintNewGetVo> queryBedPrintList(InstructFormPrintQueryDto formPrintDto);
    /**
     * 查询款式任务编号报工编号数据
     * @param queryDto
     * @return
     */
    List<InstructFormPrintViewDto> queryRecordBianHaoList(InstructFormPrintQueryDto queryDto);






    /**
     * 批量修改打印次数
     *
     * @param modifyDto
     * @return
     */
    public boolean updatePrintNumberBatchByIds(List<InstructFormPrintModifyDto> modifyDto);

    /**
     * 删除
     * @return
     */
    boolean delete(DeleteInfoVo deleteInfoVo);
    /**
     * 更新裁剪指令单打印次数
     * @param modifyDto
     * @return
     */
    Boolean taUpdatePrintNumberBatch(List<InstructFormPrintModifyDto> modifyDto);

    /**
     * 菲票更新数量/外发厂
     * @param printModifyDto
     * @return
     */
    Boolean taUpdatePrint(InstructFormPrintModifyDto printModifyDto);

    /**
     * 批量更新裁剪菲票备注
     * @param printModifyDto
     * @return
     */
    Boolean batchUpdatePrintMemo(InstructFormPrintModifyDto printModifyDto);

    /**
     * 批量更新裁剪菲票颜色备注
     * @param printModifyDto
     * @return
     */
    Boolean batchUpdatePrintItemColourMemo(InstructFormPrintModifyDto printModifyDto);

    /**
     * 批量修改打印展示款式
     * @param printModifyDto
     * @return
     */
    Boolean batchUpdatePrintArticleNo(InstructFormPrintModifyDto printModifyDto);


    /**
     * 批量修改菲票顺序号
     * @param printModifyDto
     * @return
     */
    Boolean batchUpdatePrintNextId(InstructFormPrintModifyDto printModifyDto);
}
