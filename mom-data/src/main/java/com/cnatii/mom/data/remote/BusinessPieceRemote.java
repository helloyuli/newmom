package com.cnatii.mom.data.remote;

import com.cnatii.mom.common.data.dto.add.DataBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.query.DataBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBusinessPieceViewDto;
import com.cnatii.mom.data.biz.BusinessPieceBiz;
import com.cnatii.mom.data.entity.BusinessPiece;
import com.cnatii.mom.data.mapper.BusinessPieceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 业务板块库 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@RestController
@RequestMapping("/remote/businessPiece")
public class BusinessPieceRemote {
    private final BusinessPieceBiz businessPieceBiz;

    @Autowired
    public BusinessPieceRemote(BusinessPieceBiz businessPieceBiz) {
        this.businessPieceBiz = businessPieceBiz;
    }

    /**
     * 根据id查询品牌详情
     *
     * @param id 品牌id
     * @return 品牌信息
     */
    @GetMapping(value = "/queryById")
    public DataBusinessPieceViewDto queryById(@RequestParam("id") String id) {
        BusinessPiece businessPiece = businessPieceBiz.queryById(id);
        if (businessPiece == null) {
            return null;
        }
        return BusinessPieceMapper.INSTANCE.entity2ViewDto(businessPiece);
    }

    /**
     * 新增
     *
     * @param addDto 查询dto
     * @return 业务系列信息详情
     */
    @PostMapping(value = "/add")
    public String add(@RequestBody DataBusinessPieceAddDto addDto) {
        return businessPieceBiz.add(addDto);
    }

    /**
     * 根据条件查询业务系列信息
     *
     * @param queryDto 查询dto
     * @return 业务系列信息详情
     */
    @PostMapping(value = "/queryByModel")
    public DataBusinessPieceViewDto queryByModel(@RequestBody DataBusinessPieceQueryDto queryDto) {
        BusinessPiece businessPiece = businessPieceBiz.queryByModel(queryDto);
        if (businessPiece == null) {
            return null;
        }
        return BusinessPieceMapper.INSTANCE.entity2ViewDto(businessPiece);
    }


    /**
     * 查询业务系列列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataBusinessPieceViewDto }>
     */
    @PostMapping(value = "/queryList")
    public List<DataBusinessPieceViewDto> queryList(@RequestBody DataBusinessPieceQueryDto queryDto){
        List<BusinessPiece> businessPieces = businessPieceBiz.queryList(queryDto);
        return BusinessPieceMapper.INSTANCE.entityList2ViewDtoList(businessPieces);
    }
}
