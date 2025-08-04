package com.ft.aidoctor.entity;

import lombok.Data;

/**
 * Table: appointment
 */
@Data
public class Appointment {
    /**
     * Column: id
     * Type: BIGINT
     */
    private Long id;

    /**
     * Column: username
     * Type: VARCHAR(50)
     */
    private String username;

    /**
     * Column: id_card
     * Type: VARCHAR(18)
     */
    private String idCard;

    /**
     * Column: department
     * Type: VARCHAR(50)
     */
    private String department;

    /**
     * Column: date
     * Type: VARCHAR(10)
     */
    private String date;

    /**
     * Column: time
     * Type: VARCHAR(10)
     */
    private String time;

    /**
     * Column: doctor_name
     * Type: VARCHAR(50)
     */
    private String doctorName;
}