package com.getmaya.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC8011tn2;
import defpackage.C6288nN;
import defpackage.C9112xv;
import defpackage.C9380yv;
import defpackage.C9648zv;
import defpackage.Df3;
import defpackage.GD0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/core/PhoneStateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class PhoneStateReceiver extends BroadcastReceiver {
    public static volatile C9112xv a = new C9112xv(null, null);
    public static volatile boolean b;

    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        Df3 c9380yv;
        C9112xv c9112xv;
        if (AbstractC2894ag3.b(intent.getAction(), "android.intent.action.PHONE_STATE") && (stringExtra = intent.getStringExtra("state")) != null) {
            String stringExtra2 = intent.getStringExtra("incoming_number");
            C9112xv c9112xv2 = a;
            if (stringExtra2 == null || !(!AbstractC8011tn2.o(stringExtra2))) {
                stringExtra2 = null;
            }
            if (!stringExtra.equals(c9112xv2.a)) {
                c9380yv = new C9648zv(stringExtra2, new C9112xv(stringExtra, stringExtra2));
            } else if (stringExtra2 == null) {
                c9380yv = new C9380yv(c9112xv2);
            } else {
                String str = c9112xv2.b;
                if (!(str == null || AbstractC8011tn2.o(str))) {
                    c9380yv = new C9380yv(c9112xv2);
                } else {
                    c9380yv = new C9648zv(stringExtra2, new C9112xv(stringExtra, stringExtra2));
                }
            }
            boolean z = c9380yv instanceof C9648zv;
            if (z) {
                c9112xv = ((C9648zv) c9380yv).c;
            } else {
                if (!(c9380yv instanceof C9380yv)) {
                    throw new C6288nN();
                }
                c9112xv = ((C9380yv) c9380yv).b;
            }
            a = c9112xv;
            C9648zv c9648zv = z ? (C9648zv) c9380yv : null;
            if (c9648zv == null) {
                return;
            }
            String str2 = c9648zv.b;
            if (stringExtra.equals(TelephonyManager.EXTRA_STATE_RINGING)) {
                b = true;
            } else if (stringExtra.equals(TelephonyManager.EXTRA_STATE_OFFHOOK)) {
                if (!b) {
                    return;
                }
            } else if (!stringExtra.equals(TelephonyManager.EXTRA_STATE_IDLE) || !b) {
                return;
            } else {
                b = false;
            }
            try {
                GD0 gd0 = MayaForegroundService.T5;
                GD0.G(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.INCOMING_CALL").putExtra("extra_call_state", stringExtra).putExtra("extra_call_number", str2));
            } catch (Exception unused) {
            }
        }
    }
}
