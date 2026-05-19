package com.systop.party4.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;


import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.UUID;


/**
 * Created by Administrator on 2016/7/13.
 */
public class GeneralTools {

    //设备ID 获取 android7.0关于TelephonyManager.getDeviceId()返回null的问题
    public static String getDeviceId(Context context) {
        String id="";
        //android.telephony.TelephonyManager
        try {
            // 优先使用 ANDROID_ID，不需要特殊权限
            id = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), Settings.Secure.ANDROID_ID);
            if (id != null && !id.isEmpty() && !id.equals("9774d56d682e549c")) {
                return id;
            }
            
            // 如果 ANDROID_ID 不可用，尝试获取 TelephonyManager 的 DeviceId
            TelephonyManager mTelephony = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
            if (mTelephony != null) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    // Android 10+ 使用 getImei() 或 getMeid()
                    id = mTelephony.getImei();
                    if (id == null) {
                        id = mTelephony.getMeid();
                    }
                } else {
                    // Android 9 及以下使用 getDeviceId()
                    id = mTelephony.getDeviceId();
                }
            }
            
            if (id != null && !id.isEmpty()) {
                return id;
            }
            
            // 最后的备选方案：生成一个唯一的 UUID
            id = UUID.randomUUID().toString();
            
        }catch (SecurityException e){
            e.printStackTrace();
            // 权限不足时返回 UUID
            id = UUID.randomUUID().toString();
        }
        return id;
    }
}
