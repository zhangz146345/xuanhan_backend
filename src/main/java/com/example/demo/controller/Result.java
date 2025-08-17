package com.example.demo.controller;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public  class Result<T> {
    private int    code;        // 0=成功，非0=失败
    private String msg;         // 返回信息
    private T      data;        // 业务数据

    public static <T> Result<T> ok()          { return new Result<>(0, "success", null); }
    public static <T> Result<T> ok(T data)    { return new Result<>(0, "success", data); }
    public static <T> Result<T> fail(String m){ return new Result<>(-1, m, null); }
}
