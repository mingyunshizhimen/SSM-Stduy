package org.example.springmvcrestfulcrud.common;

import lombok.Data;
import org.springframework.data.relational.core.sql.In;

//返回给前端的提示信息
@Data
public class R<T> {
    private Integer code;//状态码,200成功，其余失败
    private String message;//提示信息
    private T data;// 数据
    public static<T> R<T> success(T data) {
        R<T> r = new R<>();
        r.setCode(200);
        r.setMessage("success");
        r.setData(data);
        return r;
    }
    public static R success() {
        R r = new R();
        r.setCode(200);
        r.setMessage("success");
        return r;
    }
    public static<T> R<T> error(Integer code, String message) {
        R<T> r = new R<>();
        r.setCode(code);
        r.setMessage(message);
        return r;
    }
    public static<T> R<T> error(Integer code, String message, T data) {
        R<T> r = new R<>();
        r.setCode(code);
        r.setMessage(message);
        r.setData(data);
        return r;
    }

}
