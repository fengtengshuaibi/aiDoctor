package com.ft.aidoctor.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ft.aidoctor.entity.Appointment;
import com.ft.aidoctor.entity.AppointmentExample;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.session.RowBounds;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentMapper extends BaseMapper<Appointment> {
    /**
     * @mbg.generated generated automatically, do not modify!
     */
    long countByExample(AppointmentExample example);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    int deleteByExample(AppointmentExample example);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    int deleteByPrimaryKey(Long id);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    int insert(Appointment row);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    int insertSelective(Appointment row);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    List<Appointment> selectByExample(AppointmentExample example, RowBounds rowBounds);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    List<Appointment> selectByExampleWithLock(AppointmentExample example);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    List<Appointment> selectByExample(AppointmentExample example);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    Appointment selectByPrimaryKeyWithLock(Long id);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    Appointment selectByPrimaryKey(Long id);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    int updateByExampleSelective(@Param("row") Appointment row, @Param("example") AppointmentExample example);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    int updateByExample(@Param("row") Appointment row, @Param("example") AppointmentExample example);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    int updateByPrimaryKeySelective(Appointment row);

    /**
     * @mbg.generated generated automatically, do not modify!
     */
    int updateByPrimaryKey(Appointment row);
}