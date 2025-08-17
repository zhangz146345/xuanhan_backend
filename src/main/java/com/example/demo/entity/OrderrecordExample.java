package com.example.demo.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrderrecordExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    private Integer limit;

    private Long offset;

    public OrderrecordExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setOffset(Long offset) {
        this.offset = offset;
    }

    public Long getOffset() {
        return offset;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        public Criteria andPrimarynumIsNull() {
            addCriterion("PrimaryNum is null");
            return (Criteria) this;
        }

        public Criteria andPrimarynumIsNotNull() {
            addCriterion("PrimaryNum is not null");
            return (Criteria) this;
        }

        public Criteria andPrimarynumEqualTo(Integer value) {
            addCriterion("PrimaryNum =", value, "primarynum");
            return (Criteria) this;
        }

        public Criteria andPrimarynumNotEqualTo(Integer value) {
            addCriterion("PrimaryNum <>", value, "primarynum");
            return (Criteria) this;
        }

        public Criteria andPrimarynumGreaterThan(Integer value) {
            addCriterion("PrimaryNum >", value, "primarynum");
            return (Criteria) this;
        }

        public Criteria andPrimarynumGreaterThanOrEqualTo(Integer value) {
            addCriterion("PrimaryNum >=", value, "primarynum");
            return (Criteria) this;
        }

        public Criteria andPrimarynumLessThan(Integer value) {
            addCriterion("PrimaryNum <", value, "primarynum");
            return (Criteria) this;
        }

        public Criteria andPrimarynumLessThanOrEqualTo(Integer value) {
            addCriterion("PrimaryNum <=", value, "primarynum");
            return (Criteria) this;
        }

        public Criteria andPrimarynumIn(List<Integer> values) {
            addCriterion("PrimaryNum in", values, "primarynum");
            return (Criteria) this;
        }

        public Criteria andPrimarynumNotIn(List<Integer> values) {
            addCriterion("PrimaryNum not in", values, "primarynum");
            return (Criteria) this;
        }

        public Criteria andPrimarynumBetween(Integer value1, Integer value2) {
            addCriterion("PrimaryNum between", value1, value2, "primarynum");
            return (Criteria) this;
        }

        public Criteria andPrimarynumNotBetween(Integer value1, Integer value2) {
            addCriterion("PrimaryNum not between", value1, value2, "primarynum");
            return (Criteria) this;
        }

        public Criteria andLinenumIsNull() {
            addCriterion("LineNum is null");
            return (Criteria) this;
        }

        public Criteria andLinenumIsNotNull() {
            addCriterion("LineNum is not null");
            return (Criteria) this;
        }

        public Criteria andLinenumEqualTo(String value) {
            addCriterion("LineNum =", value, "linenum");
            return (Criteria) this;
        }

        public Criteria andLinenumNotEqualTo(String value) {
            addCriterion("LineNum <>", value, "linenum");
            return (Criteria) this;
        }

        public Criteria andLinenumGreaterThan(String value) {
            addCriterion("LineNum >", value, "linenum");
            return (Criteria) this;
        }

        public Criteria andLinenumGreaterThanOrEqualTo(String value) {
            addCriterion("LineNum >=", value, "linenum");
            return (Criteria) this;
        }

        public Criteria andLinenumLessThan(String value) {
            addCriterion("LineNum <", value, "linenum");
            return (Criteria) this;
        }

        public Criteria andLinenumLessThanOrEqualTo(String value) {
            addCriterion("LineNum <=", value, "linenum");
            return (Criteria) this;
        }

        public Criteria andLinenumLike(String value) {
            addCriterion("LineNum like", value, "linenum");
            return (Criteria) this;
        }

        public Criteria andLinenumNotLike(String value) {
            addCriterion("LineNum not like", value, "linenum");
            return (Criteria) this;
        }

        public Criteria andLinenumIn(List<String> values) {
            addCriterion("LineNum in", values, "linenum");
            return (Criteria) this;
        }

        public Criteria andLinenumNotIn(List<String> values) {
            addCriterion("LineNum not in", values, "linenum");
            return (Criteria) this;
        }

        public Criteria andLinenumBetween(String value1, String value2) {
            addCriterion("LineNum between", value1, value2, "linenum");
            return (Criteria) this;
        }

        public Criteria andLinenumNotBetween(String value1, String value2) {
            addCriterion("LineNum not between", value1, value2, "linenum");
            return (Criteria) this;
        }

        public Criteria andOrdernumIsNull() {
            addCriterion("OrderNum is null");
            return (Criteria) this;
        }

        public Criteria andOrdernumIsNotNull() {
            addCriterion("OrderNum is not null");
            return (Criteria) this;
        }

        public Criteria andOrdernumEqualTo(String value) {
            addCriterion("OrderNum =", value, "ordernum");
            return (Criteria) this;
        }

        public Criteria andOrdernumNotEqualTo(String value) {
            addCriterion("OrderNum <>", value, "ordernum");
            return (Criteria) this;
        }

        public Criteria andOrdernumGreaterThan(String value) {
            addCriterion("OrderNum >", value, "ordernum");
            return (Criteria) this;
        }

        public Criteria andOrdernumGreaterThanOrEqualTo(String value) {
            addCriterion("OrderNum >=", value, "ordernum");
            return (Criteria) this;
        }

        public Criteria andOrdernumLessThan(String value) {
            addCriterion("OrderNum <", value, "ordernum");
            return (Criteria) this;
        }

        public Criteria andOrdernumLessThanOrEqualTo(String value) {
            addCriterion("OrderNum <=", value, "ordernum");
            return (Criteria) this;
        }

        public Criteria andOrdernumLike(String value) {
            addCriterion("OrderNum like", value, "ordernum");
            return (Criteria) this;
        }

        public Criteria andOrdernumNotLike(String value) {
            addCriterion("OrderNum not like", value, "ordernum");
            return (Criteria) this;
        }

        public Criteria andOrdernumIn(List<String> values) {
            addCriterion("OrderNum in", values, "ordernum");
            return (Criteria) this;
        }

        public Criteria andOrdernumNotIn(List<String> values) {
            addCriterion("OrderNum not in", values, "ordernum");
            return (Criteria) this;
        }

        public Criteria andOrdernumBetween(String value1, String value2) {
            addCriterion("OrderNum between", value1, value2, "ordernum");
            return (Criteria) this;
        }

        public Criteria andOrdernumNotBetween(String value1, String value2) {
            addCriterion("OrderNum not between", value1, value2, "ordernum");
            return (Criteria) this;
        }

        public Criteria andStarttimeIsNull() {
            addCriterion("StartTime is null");
            return (Criteria) this;
        }

        public Criteria andStarttimeIsNotNull() {
            addCriterion("StartTime is not null");
            return (Criteria) this;
        }

        public Criteria andStarttimeEqualTo(Date value) {
            addCriterion("StartTime =", value, "starttime");
            return (Criteria) this;
        }

        public Criteria andStarttimeNotEqualTo(Date value) {
            addCriterion("StartTime <>", value, "starttime");
            return (Criteria) this;
        }

        public Criteria andStarttimeGreaterThan(Date value) {
            addCriterion("StartTime >", value, "starttime");
            return (Criteria) this;
        }

        public Criteria andStarttimeGreaterThanOrEqualTo(Date value) {
            addCriterion("StartTime >=", value, "starttime");
            return (Criteria) this;
        }

        public Criteria andStarttimeLessThan(Date value) {
            addCriterion("StartTime <", value, "starttime");
            return (Criteria) this;
        }

        public Criteria andStarttimeLessThanOrEqualTo(Date value) {
            addCriterion("StartTime <=", value, "starttime");
            return (Criteria) this;
        }

        public Criteria andStarttimeIn(List<Date> values) {
            addCriterion("StartTime in", values, "starttime");
            return (Criteria) this;
        }

        public Criteria andStarttimeNotIn(List<Date> values) {
            addCriterion("StartTime not in", values, "starttime");
            return (Criteria) this;
        }

        public Criteria andStarttimeBetween(Date value1, Date value2) {
            addCriterion("StartTime between", value1, value2, "starttime");
            return (Criteria) this;
        }

        public Criteria andStarttimeNotBetween(Date value1, Date value2) {
            addCriterion("StartTime not between", value1, value2, "starttime");
            return (Criteria) this;
        }

        public Criteria andEndtimeIsNull() {
            addCriterion("EndTime is null");
            return (Criteria) this;
        }

        public Criteria andEndtimeIsNotNull() {
            addCriterion("EndTime is not null");
            return (Criteria) this;
        }

        public Criteria andEndtimeEqualTo(Date value) {
            addCriterion("EndTime =", value, "endtime");
            return (Criteria) this;
        }

        public Criteria andEndtimeNotEqualTo(Date value) {
            addCriterion("EndTime <>", value, "endtime");
            return (Criteria) this;
        }

        public Criteria andEndtimeGreaterThan(Date value) {
            addCriterion("EndTime >", value, "endtime");
            return (Criteria) this;
        }

        public Criteria andEndtimeGreaterThanOrEqualTo(Date value) {
            addCriterion("EndTime >=", value, "endtime");
            return (Criteria) this;
        }

        public Criteria andEndtimeLessThan(Date value) {
            addCriterion("EndTime <", value, "endtime");
            return (Criteria) this;
        }

        public Criteria andEndtimeLessThanOrEqualTo(Date value) {
            addCriterion("EndTime <=", value, "endtime");
            return (Criteria) this;
        }

        public Criteria andEndtimeIn(List<Date> values) {
            addCriterion("EndTime in", values, "endtime");
            return (Criteria) this;
        }

        public Criteria andEndtimeNotIn(List<Date> values) {
            addCriterion("EndTime not in", values, "endtime");
            return (Criteria) this;
        }

        public Criteria andEndtimeBetween(Date value1, Date value2) {
            addCriterion("EndTime between", value1, value2, "endtime");
            return (Criteria) this;
        }

        public Criteria andEndtimeNotBetween(Date value1, Date value2) {
            addCriterion("EndTime not between", value1, value2, "endtime");
            return (Criteria) this;
        }

        public Criteria andModifynumIsNull() {
            addCriterion("ModifyNum is null");
            return (Criteria) this;
        }

        public Criteria andModifynumIsNotNull() {
            addCriterion("ModifyNum is not null");
            return (Criteria) this;
        }

        public Criteria andModifynumEqualTo(String value) {
            addCriterion("ModifyNum =", value, "modifynum");
            return (Criteria) this;
        }

        public Criteria andModifynumNotEqualTo(String value) {
            addCriterion("ModifyNum <>", value, "modifynum");
            return (Criteria) this;
        }

        public Criteria andModifynumGreaterThan(String value) {
            addCriterion("ModifyNum >", value, "modifynum");
            return (Criteria) this;
        }

        public Criteria andModifynumGreaterThanOrEqualTo(String value) {
            addCriterion("ModifyNum >=", value, "modifynum");
            return (Criteria) this;
        }

        public Criteria andModifynumLessThan(String value) {
            addCriterion("ModifyNum <", value, "modifynum");
            return (Criteria) this;
        }

        public Criteria andModifynumLessThanOrEqualTo(String value) {
            addCriterion("ModifyNum <=", value, "modifynum");
            return (Criteria) this;
        }

        public Criteria andModifynumLike(String value) {
            addCriterion("ModifyNum like", value, "modifynum");
            return (Criteria) this;
        }

        public Criteria andModifynumNotLike(String value) {
            addCriterion("ModifyNum not like", value, "modifynum");
            return (Criteria) this;
        }

        public Criteria andModifynumIn(List<String> values) {
            addCriterion("ModifyNum in", values, "modifynum");
            return (Criteria) this;
        }

        public Criteria andModifynumNotIn(List<String> values) {
            addCriterion("ModifyNum not in", values, "modifynum");
            return (Criteria) this;
        }

        public Criteria andModifynumBetween(String value1, String value2) {
            addCriterion("ModifyNum between", value1, value2, "modifynum");
            return (Criteria) this;
        }

        public Criteria andModifynumNotBetween(String value1, String value2) {
            addCriterion("ModifyNum not between", value1, value2, "modifynum");
            return (Criteria) this;
        }

        public Criteria andRecordtimeIsNull() {
            addCriterion("RecordTime is null");
            return (Criteria) this;
        }

        public Criteria andRecordtimeIsNotNull() {
            addCriterion("RecordTime is not null");
            return (Criteria) this;
        }

        public Criteria andRecordtimeEqualTo(Date value) {
            addCriterion("RecordTime =", value, "recordtime");
            return (Criteria) this;
        }

        public Criteria andRecordtimeNotEqualTo(Date value) {
            addCriterion("RecordTime <>", value, "recordtime");
            return (Criteria) this;
        }

        public Criteria andRecordtimeGreaterThan(Date value) {
            addCriterion("RecordTime >", value, "recordtime");
            return (Criteria) this;
        }

        public Criteria andRecordtimeGreaterThanOrEqualTo(Date value) {
            addCriterion("RecordTime >=", value, "recordtime");
            return (Criteria) this;
        }

        public Criteria andRecordtimeLessThan(Date value) {
            addCriterion("RecordTime <", value, "recordtime");
            return (Criteria) this;
        }

        public Criteria andRecordtimeLessThanOrEqualTo(Date value) {
            addCriterion("RecordTime <=", value, "recordtime");
            return (Criteria) this;
        }

        public Criteria andRecordtimeIn(List<Date> values) {
            addCriterion("RecordTime in", values, "recordtime");
            return (Criteria) this;
        }

        public Criteria andRecordtimeNotIn(List<Date> values) {
            addCriterion("RecordTime not in", values, "recordtime");
            return (Criteria) this;
        }

        public Criteria andRecordtimeBetween(Date value1, Date value2) {
            addCriterion("RecordTime between", value1, value2, "recordtime");
            return (Criteria) this;
        }

        public Criteria andRecordtimeNotBetween(Date value1, Date value2) {
            addCriterion("RecordTime not between", value1, value2, "recordtime");
            return (Criteria) this;
        }
    }

    /**
     */
    public static class Criteria extends GeneratedCriteria {

        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}