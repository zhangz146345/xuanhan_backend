package com.example.demo.entity;

import java.io.Serializable;
import java.util.Date;

/**
 * OrderRecord
 * @author 
 */
public class Orderrecord implements Serializable {
    private Integer primarynum;

    private String linenum;

    private String ordernum;

    private Date starttime;

    private Date endtime;

    private String modifynum;

    private Date recordtime;

    private static final long serialVersionUID = 1L;

    public Integer getPrimarynum() {
        return primarynum;
    }

    public void setPrimarynum(Integer primarynum) {
        this.primarynum = primarynum;
    }

    public String getLinenum() {
        return linenum;
    }

    public void setLinenum(String linenum) {
        this.linenum = linenum;
    }

    public String getOrdernum() {
        return ordernum;
    }

    public void setOrdernum(String ordernum) {
        this.ordernum = ordernum;
    }

    public Date getStarttime() {
        return starttime;
    }

    public void setStarttime(Date starttime) {
        this.starttime = starttime;
    }

    public Date getEndtime() {
        return endtime;
    }

    public void setEndtime(Date endtime) {
        this.endtime = endtime;
    }

    public String getModifynum() {
        return modifynum;
    }

    public void setModifynum(String modifynum) {
        this.modifynum = modifynum;
    }

    public Date getRecordtime() {
        return recordtime;
    }

    public void setRecordtime(Date recordtime) {
        this.recordtime = recordtime;
    }

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        Orderrecord other = (Orderrecord) that;
        return (this.getPrimarynum() == null ? other.getPrimarynum() == null : this.getPrimarynum().equals(other.getPrimarynum()))
            && (this.getLinenum() == null ? other.getLinenum() == null : this.getLinenum().equals(other.getLinenum()))
            && (this.getOrdernum() == null ? other.getOrdernum() == null : this.getOrdernum().equals(other.getOrdernum()))
            && (this.getStarttime() == null ? other.getStarttime() == null : this.getStarttime().equals(other.getStarttime()))
            && (this.getEndtime() == null ? other.getEndtime() == null : this.getEndtime().equals(other.getEndtime()))
            && (this.getModifynum() == null ? other.getModifynum() == null : this.getModifynum().equals(other.getModifynum()))
            && (this.getRecordtime() == null ? other.getRecordtime() == null : this.getRecordtime().equals(other.getRecordtime()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getPrimarynum() == null) ? 0 : getPrimarynum().hashCode());
        result = prime * result + ((getLinenum() == null) ? 0 : getLinenum().hashCode());
        result = prime * result + ((getOrdernum() == null) ? 0 : getOrdernum().hashCode());
        result = prime * result + ((getStarttime() == null) ? 0 : getStarttime().hashCode());
        result = prime * result + ((getEndtime() == null) ? 0 : getEndtime().hashCode());
        result = prime * result + ((getModifynum() == null) ? 0 : getModifynum().hashCode());
        result = prime * result + ((getRecordtime() == null) ? 0 : getRecordtime().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", primarynum=").append(primarynum);
        sb.append(", linenum=").append(linenum);
        sb.append(", ordernum=").append(ordernum);
        sb.append(", starttime=").append(starttime);
        sb.append(", endtime=").append(endtime);
        sb.append(", modifynum=").append(modifynum);
        sb.append(", recordtime=").append(recordtime);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}