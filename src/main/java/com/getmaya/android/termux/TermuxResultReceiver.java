package com.getmaya.android.termux;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import defpackage.AbstractC0094Ax;
import defpackage.AbstractC3806e6;
import defpackage.C1556Oy2;
import defpackage.C7519ry2;
import defpackage.C7787sy2;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/termux/TermuxResultReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class TermuxResultReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C7787sy2 c7787sy2;
        C7787sy2 c7787sy3;
        int intExtra = intent.getIntExtra("maya_exec_id", -1);
        if (intExtra < 0) {
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("result");
        LinkedHashMap linkedHashMap = C1556Oy2.e;
        synchronized (linkedHashMap) {
            c7787sy2 = (C7787sy2) linkedHashMap.get(Integer.valueOf(intExtra));
        }
        if (c7787sy2 != null) {
            c7787sy2.f = SystemClock.elapsedRealtime();
            C7519ry2 c7519ry2 = new C7519ry2(bundleExtra);
            c7787sy2.g = c7519ry2;
            c7787sy2.e.j0(c7519ry2);
            return;
        }
        LinkedHashMap linkedHashMap2 = C1556Oy2.d;
        synchronized (linkedHashMap2) {
            c7787sy3 = (C7787sy2) linkedHashMap2.get(Integer.valueOf(intExtra));
        }
        if (c7787sy3 == null) {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.u("TERMUX result for ", intExtra, " with nobody waiting");
        } else {
            c7787sy3.f = SystemClock.elapsedRealtime();
            C7519ry2 c7519ry3 = new C7519ry2(bundleExtra);
            c7787sy3.g = c7519ry3;
            c7787sy3.e.j0(c7519ry3);
        }
    }
}
