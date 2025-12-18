package com.cnatii.mom.crop.es.mapper;

import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.cnatii.mom.crop.es.entity.PackagePrint;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @ClassName PackagePrintMapper
 * @Description
 * @Author fyname
 * @Date 2023-11-05 10:51
 * @Version 1.0
 */
@Mapper
public interface PackagePrintMapper {

    PackagePrintMapper INSTANCE = Mappers.getMapper(PackagePrintMapper.class);

    PackagePrint dto2Entity(InstructFormPrint instructFormPrint);

    List<PackagePrint> dto2Entity(List<InstructFormPrint> instructFormPrint);

    InstructFormPrint entity2Dto(PackagePrint packagePrint);

    List<InstructFormPrint> entity2Dto(List<PackagePrint> packagePrint);

}


