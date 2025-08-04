package com.ft.aidoctor.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ft.aidoctor.entity.Appointment;

public interface IAppointmentService extends IService<Appointment> {
    Appointment getOne(Appointment appointment);
}
