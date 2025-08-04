package com.ft.aidoctor.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ft.aidoctor.entity.Appointment;
import com.ft.aidoctor.entity.AppointmentExample;
import com.ft.aidoctor.mapper.AppointmentMapper;
import com.ft.aidoctor.service.IAppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApointmentServiceImpl extends ServiceImpl<AppointmentMapper, Appointment> implements IAppointmentService {
    @Autowired
    private AppointmentMapper appointmentMapper;
    @Override
    public Appointment getOne(Appointment appointment) {
        AppointmentExample example = new AppointmentExample();
        AppointmentExample.Criteria criteria = example.createCriteria();
        criteria.andUsernameEqualTo(appointment.getUsername());
        criteria.andIdCardEqualTo(appointment.getIdCard());
        criteria.andDateEqualTo(appointment.getDate());
        criteria.andTimeEqualTo(appointment.getTime());
        criteria.andDepartmentEqualTo(appointment.getDepartment());
        List<Appointment> appointments = appointmentMapper.selectByExample(example);
        if (appointments.size() > 0){
            return appointments.get(0);
        }
        return null;
    }
}
