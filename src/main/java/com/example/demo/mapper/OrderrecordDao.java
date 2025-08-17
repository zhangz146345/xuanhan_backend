package com.example.demo.mapper;

import com.example.demo.entity.Orderrecord;
import com.example.demo.entity.OrderrecordExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface OrderrecordDao {
    long countByExample(OrderrecordExample example);

    int deleteByExample(OrderrecordExample example);

    int deleteByPrimaryKey(Integer primarynum);

    int insert(Orderrecord record);

    int insertSelective(Orderrecord record);

    List<Orderrecord> selectByExample(OrderrecordExample example);

    Orderrecord selectByPrimaryKey(Integer primarynum);

    int updateByExampleSelective(@Param("record") Orderrecord record, @Param("example") OrderrecordExample example);

    int updateByExample(@Param("record") Orderrecord record, @Param("example") OrderrecordExample example);

    int updateByPrimaryKeySelective(Orderrecord record);

    int updateByPrimaryKey(Orderrecord record);
}