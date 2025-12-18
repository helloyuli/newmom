package com.cnatii.mom.third.dao.iot;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
@InterceptorIgnore(tenantLine = "true")
public interface IIotDao {

    /**
     * 获取每日电表数据
     *
     * @param monitorName
     * @param namePath
     * @param year
     * @param month
     * @return
     */
    List<IotDeviceEnergyDto> getIotDeviceEnergy(@Param("monitorName") String monitorName, @Param("namePath") String namePath,
                                                @Param("year") Integer year, @Param("month") Integer month, @Param("monitorIds") List<String> monitorIds);

    /**
     * 获取每日电表数据
     *
     */
    List<IotDeviceEnergyDto> getIotDeviceNowTotalEnergy(@Param("monitorName") String monitorName, @Param("namePath") String namePath);


}
