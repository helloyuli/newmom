package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainAddDto;
import com.cnatii.mom.common.hanger.dto.modify.KanbanMaintainModifyDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 看板数据维护 服务类
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
public interface KanbanMaintainService {

    PageInfo<KanbanMaintainViewDto> queryKanbanMaintainPage(KanbanMaintainQueryDto queryKanbanMaintainDto);

    List<KanbanMaintainViewDto> queryList(KanbanMaintainQueryDto dto);

    Boolean update(KanbanMaintainModifyDto modifyDto);

    Boolean save(List<KanbanMaintainAddDto> addDtoList);

    void fixHistoryData();

    void importKanbanData(MultipartFile file);
}
