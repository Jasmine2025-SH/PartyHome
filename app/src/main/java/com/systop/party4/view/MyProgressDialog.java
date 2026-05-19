package com.systop.party4.view;

import android.app.Dialog;
import android.content.Context;

import com.systop.party4.R;


/**
 * @创建者 gqf
 * @创建时间 2020/9/8
 * @描述 ${}
 */
public class MyProgressDialog extends Dialog {

    public MyProgressDialog(Context context) {
        super(context, android.R.style.ThemeOverlay_Material_Dialog);
        setContentView(R.layout.dialog_progress);
        this.setCancelable(false);
    }
}
