package com.systop.party4.entity;

/**
 * @创建者 gqf
 * @创建时间 2020/9/9
 * @描述 ${}
 */
public class LoginEntity {

    /**
     * msg : 登录成功
     * access_token : eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJleHQiOjE2MDAyNDc2MTY3ODksImlhdCI6MTU5OTY0MjgxNjc4OSwieWh4eF9pZCI6NTcyNDEsImNsaWVudF9pZCI6Ijg2NTE2NjAyMzkwODY2MSJ9.0c0Ra399Ii7yDteSsez28PTT4JuLeANko2wYoJ4LXwc
     * refresh_token : null
     * invalid_time : 604800
     * status : 200
     * dyId : 57241
     */

    private String msg;
    private String access_token;
    private Object refresh_token;
    private int invalid_time;
    private int status;
    private int dyId;

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getAccess_token() {
        return access_token;
    }

    public void setAccess_token(String access_token) {
        this.access_token = access_token;
    }

    public Object getRefresh_token() {
        return refresh_token;
    }

    public void setRefresh_token(Object refresh_token) {
        this.refresh_token = refresh_token;
    }

    public int getInvalid_time() {
        return invalid_time;
    }

    public void setInvalid_time(int invalid_time) {
        this.invalid_time = invalid_time;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getDyId() {
        return dyId;
    }

    public void setDyId(int dyId) {
        this.dyId = dyId;
    }
}
