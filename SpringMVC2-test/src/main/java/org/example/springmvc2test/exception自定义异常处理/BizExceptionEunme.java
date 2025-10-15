package org.example.springmvc2test.exception自定义异常处理;

import lombok.Getter;

//此枚举类用来定义业务异常的枚举类，枚举类中包含了异常的code和msg，方便业务层调用。
//可以有商品模块，用户模块，订单模块等等，每个模块都有自己的异常枚举类
//并非能一次性定义所有业务异常，而是根据实际情况定义，比如用户模块中，可以定义用户不存在，密码错误等等，订单模块中可以定义订单不存在等等。
public enum BizExceptionEunme {
    User_NOT_EXIST(1001,"用户不存在"),
    User_PASSWORD_ERROR(1002,"用户密码错误"),
    USER_NOT_LOGIN(1003,"用户未登录"),
    USER_NOT_ADMIN(1004,"用户不是管理员"),
    USER_NOT_EXIST_OR_PASSWORD_ERROR(1005,"用户不存在或密码错误"),
    USER_ALREADY_EXIST(1006,"用户已存在"),
    USER_NOT_ACTIVE(1007,"用户未激活"),
    USER_NOT_PERMISSION(1008,"用户没有权限"),
    USER_NOT_LOGIN_OR_SESSION_TIMEOUT(1009,"用户未登录或会话超时"),


    ORDER_NOT_EXIST(2001,"订单不存在"),
    ORDER_NOT_PAY(2002,"订单未支付"),
    ORDER_ALREADY_PAY(2003,"订单已支付"),
    ORDER_NOT_CANCEL(2004,"订单不能取消"),

    PRODUCT_NOT_EXIST(3001,"商品不存在"),
    PRODUCT_NOT_ENOUGH(3002,"商品库存不足"),
    PRODUCT_NOT_ON_SALE(3003,"商品已下架"),
    PRODUCT_NOT_EXIST_OR_NOT_ON_SALE(3004,"商品不存在或已下架"),
    PRODUCT_NOT_EXIST_OR_NOT_ENOUGH(3005,"商品不存在或库存不足"),

    CART_NOT_EXIST(4001,"购物车不存在"),
    CART_NOT_ENOUGH(4002,"购物车商品库存不足"),
    CART_NOT_EXIST_OR_NOT_ENOUGH(4003,"购物车不存在或商品库存不足"),
    CART_ALREADY_EXIST(4004,"购物车已存在");
    @Getter
    private Integer code;
    @Getter
    private String msg;
    private BizExceptionEunme(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
