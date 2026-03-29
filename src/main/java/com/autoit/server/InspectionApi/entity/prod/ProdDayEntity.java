package com.autoit.server.InspectionApi.entity.prod;

import java.sql.Date;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Entity
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tbl_prod_day")
public class ProdDayEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;

    @Column
    private Date date;

    @Column
    private int targetQty;

    @Column
    private int testedQty;

    @Column
    private int passQty;

    @Column
    private int failQty;

    @Column
    private Timestamp insertTime;

    @Column
    private Timestamp updateTime;

    @ManyToOne
    @JoinColumn(name = "prod_main_id")
    private ProdMainEntity prodMainId;

    @Column
    private Boolean isDelete;

    @Column
    private String note;

}
