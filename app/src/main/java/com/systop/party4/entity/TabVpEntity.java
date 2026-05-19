package com.systop.party4.entity;


import androidx.fragment.app.Fragment;

/**
 * @创建者 gqf
 * @创建时间 2019/5/9
 * @描述 ${}
 */
public class TabVpEntity {
    private String str;
    private Fragment fragment;

    public TabVpEntity(String str, Fragment fragment) {
        this.str = str;
        this.fragment = fragment;
    }

    public String getStr() {
        return str;
    }


    public Fragment getFragment() {
        return fragment;
    }

    public void setFragment(Fragment fragment) {
        this.fragment = fragment;
    }
}
