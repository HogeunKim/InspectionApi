package com.autoit.server.InspectionApi.entity.prod;

import java.sql.Date;

import com.autoit.server.InspectionApi.entity.ModelEntity;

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
@Table(name = "tbl_prod_main")
public class ProdMainEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;

    @Column
    private String name;

    @Column
    private Boolean isFinished;

    @Column
    private Date targetDate;

    @Column
    private Date startDate;

    @Column
    private Date curDate;

    @Column
    private int targetQty;

    @Column
    private int testedQty;

    @Column
    private int passQty;

    @Column
    private int failQty;

    @ManyToOne
    @JoinColumn(name = "model_id")
    private ModelEntity modelId;

    @Column
    private Boolean isDelete;
}
