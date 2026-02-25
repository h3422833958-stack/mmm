package com.hupi.hrms.common;

import lombok.Data;

// 通用响应类：后端给前端返回数据时，都用这个格式
@Data
public class Result<T> {
    private Integer code;  // 状态码：0=成功，1=失败
    private String msg;    // 提示信息
    private T data;        // 返回的数据（泛型，可放任何类型）

    // 成功：无数据返回
    public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.code = 0;
        result.msg = "操作成功";
        return result;
    }

    // 成功：有数据返回（如员工列表）
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.code = 0;
        result.msg = "操作成功";
        result.data = data;
        return result;
    }

    // 失败：返回错误信息
    public static <T> Result<T> error(String msg) {
        Result<T> result = new Result<>();
        result.code = 1;
        result.msg = msg;
        return result;
    }
    //gai
    public static <T> Result<T> erro(String msg) {
        Result<T> result = new Result<>();
        result.code = 1;
        result.msg = msg;
        return result;
    }
}