package com.garden.bean;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "PLOT_TASK_TBL")
public class PlotTaskRow {
 
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "plot_task_seq_gen")
	@SequenceGenerator(
	        name = "plot_task_seq_gen",
	        sequenceName = "PLOT_TASK_SEQ",
	        allocationSize = 1)
	@Column(name = "ROW_ID")
	private int rowId;
    @ManyToOne
    @JoinColumn(name = "GARDENER_ID", nullable = false)
    private Gardener gardener;

    @Column(name = "SERVICE_TYPE")
    private String serviceType;

    @Column(name = "PLOT_NO")
    private String plotNo;

    @Column(name = "SEASON_NAME")
    private String seasonName;

    @Column(name = "ALLOCATION_START_DATE")
    private LocalDate allocationStartDate;

    @Column(name = "ALLOCATION_END_DATE")
    private LocalDate allocationEndDate;

    @Column(name = "TASK_DATE")
    private LocalDate taskDate;

    @Column(name = "TASK_TYPE")
    private String taskType;

    @Column(name = "TASK_NOTES")
    private String taskNotes;

    @Column(name = "TASK_STATUS")
    private String taskStatus;

    public PlotTaskRow() {
    }

    // Getters and Setters

    public int getRowId() {
        return rowId;
    }

    public void setRowId(int rowId) {
        this.rowId = rowId;
    }

    public Gardener getGardener() {
        return gardener;
    }

    public void setGardener(Gardener gardener) {
        this.gardener = gardener;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getPlotNo() {
        return plotNo;
    }

    public void setPlotNo(String plotNo) {
        this.plotNo = plotNo;
    }

    public String getSeasonName() {
        return seasonName;
    }

    public void setSeasonName(String seasonName) {
        this.seasonName = seasonName;
    }

    public LocalDate getAllocationStartDate() {
        return allocationStartDate;
    }

    public void setAllocationStartDate(LocalDate allocationStartDate) {
        this.allocationStartDate = allocationStartDate;
    }

    public LocalDate getAllocationEndDate() {
        return allocationEndDate;
    }

    public void setAllocationEndDate(LocalDate allocationEndDate) {
        this.allocationEndDate = allocationEndDate;
    }

    public LocalDate getTaskDate() {
        return taskDate;
    }

    public void setTaskDate(LocalDate taskDate) {
        this.taskDate = taskDate;
    }

    public String getTaskType() {
        return taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public String getTaskNotes() {
        return taskNotes;
    }

    public void setTaskNotes(String taskNotes) {
        this.taskNotes = taskNotes;
    }

    public String getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
    }
}