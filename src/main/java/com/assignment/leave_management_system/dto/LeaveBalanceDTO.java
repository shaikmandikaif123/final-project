package com.assignment.leave_management_system.dto;

public class LeaveBalanceDTO {

    private Integer annualLeaves;
    private Integer usedLeaves;
    private Integer remainingLeaves;

    public LeaveBalanceDTO() {
    }

    public LeaveBalanceDTO(Integer annualLeaves, Integer usedLeaves, Integer remainingLeaves) {
        this.annualLeaves = annualLeaves;
        this.usedLeaves = usedLeaves;
        this.remainingLeaves = remainingLeaves;
    }

    public Integer getAnnualLeaves() {
        return annualLeaves;
    }

    public void setAnnualLeaves(Integer annualLeaves) {
        this.annualLeaves = annualLeaves;
    }

    public Integer getUsedLeaves() {
        return usedLeaves;
    }

    public void setUsedLeaves(Integer usedLeaves) {
        this.usedLeaves = usedLeaves;
    }

    public Integer getRemainingLeaves() {
        return remainingLeaves;
    }

    public void setRemainingLeaves(Integer remainingLeaves) {
        this.remainingLeaves = remainingLeaves;
    }
}
