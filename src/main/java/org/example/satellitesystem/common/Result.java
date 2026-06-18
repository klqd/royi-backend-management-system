package org.example.satellitesystem.common;

import lombok.Data;
import org.example.satellitesystem.entity.Satellite;

/**
 * 统一返回结果
 *
 * 前端收到的数据格式：
 * {
 *     "code": 200,
 *     "message": "操作成功",
 *     "data": {}
 * }
 */
@Data
public class Result<T> {

    /**
     * 状态码
     * 200：成功
     * 500：失败
     */
    private Integer code;

    /**
     * 提示信息
     */
    private String message;

    /**
     * 返回数据
     */
    private T data;

    public Result() {
    }

    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /**
     * 成功返回
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    /**
     * 成功返回（无数据）
     */
    public static Result<Void> success() {
        return new Result<>(200, "操作成功", null);
    }

    /**
     * 失败返回
     */
    public static Result<Satellite> error(String message) {
        return new Result<>(500, message, null);
    }
}