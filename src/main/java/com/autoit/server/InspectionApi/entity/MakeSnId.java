package com.autoit.server.InspectionApi.entity;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class MakeSnId implements Serializable {
    private String date;

    private String models;
}
