package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBusinessPieceViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 业务板块库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@RestController
@RequestMapping("/remote/momBusinessPiece")
public interface BusinessPieceService {

    /**
     * 新增业务板块库
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertBusinessPiece(DataBusinessPieceAddDto addDto);

    /**
     * 更新业务板块库
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateBusinessPiece(DataBusinessPieceModifyDto modifyDto);


    /**
     * 删除业务板块
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean deleteBusinessPiece(String id);


    /**
     * 列表查询业务板块
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataBusinessPieceViewDto}>
     */
    List<DataBusinessPieceViewDto> queryList(DataBusinessPieceQueryDto queryDto);


    /**
     * 分页查询业务板块
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataBusinessPieceViewDto}>
     */
    PageInfo<DataBusinessPieceViewDto> queryPage(DataBusinessPieceQueryDto queryDto);


    /**
     * 根据主键查询业务板块
     *
     * @param id id
     * @return {@link DataBusinessPieceViewDto}
     */
    @GetMapping(value = "/queryById")
    DataBusinessPieceViewDto queryById(@RequestParam("id") String id);

    /**
     * 根据条件查询业务板块信息
     * @param queryDto 查询dto
     * @return 业务板块详情
     */
    @PostMapping(value = "/queryByModel")
    DataBusinessPieceViewDto queryByModel(@RequestBody DataBusinessPieceQueryDto queryDto);

}
