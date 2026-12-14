package com.getmaya.android.ui;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import defpackage.AbstractC1743Qt1;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC5651l00;
import defpackage.AbstractC8746wY2;
import defpackage.AbstractC9162y53;
import defpackage.BG2;
import defpackage.C0772Hk1;
import defpackage.C3639dU;
import defpackage.C4682hN;
import defpackage.C5731lH2;
import defpackage.F63;
import defpackage.InterfaceC4414gN;
import defpackage.KeyguardManagerKeyguardDismissCallbackC5999mH2;
import defpackage.RunnableC1963Sw1;
import defpackage.VX;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/ui/UnlockActivity;", "Landroid/app/Activity;", "<init>", "()V", "lH2", "app_release"}, k = 1, mv = {1, 9, 0})
public final class UnlockActivity extends Activity {
    public static volatile InterfaceC4414gN Q;
    public static volatile boolean S;
    public static volatile VX T;
    public InterfaceC4414gN O;
    public static final C5731lH2 P = new C5731lH2();
    public static final C0772Hk1 R = AbstractC9162y53.a();
    public static final C3639dU U = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));

    public final void a(String str) {
        boolean z;
        if (isFinishing()) {
            return;
        }
        try {
            Object systemService = getSystemService("keyguard");
            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            z = keyguardManager != null && keyguardManager.isKeyguardLocked();
        } catch (Exception unused) {
        }
        boolean z2 = true ^ z;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("UNLOCK result=" + z2 + " (" + str + ")");
        InterfaceC4414gN interfaceC4414gN = this.O;
        if (interfaceC4414gN != null) {
            ((C4682hN) interfaceC4414gN).j0(Boolean.valueOf(z2));
        }
        if (Q == this.O) {
            Q = null;
        }
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O = Q;
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        }
        getWindow().addFlags(2621568);
        try {
            PowerManager powerManager = (PowerManager) getSystemService("power");
            if (!powerManager.isInteractive()) {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(805306394, "maya:unlock");
                wakeLockNewWakeLock.acquire(10000L);
                wakeLockNewWakeLock.release();
            }
        } catch (Throwable unused) {
        }
        Object systemService = getSystemService("keyguard");
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        if (keyguardManager == null || !keyguardManager.isKeyguardLocked()) {
            a("already unlocked");
            return;
        }
        boolean z = S;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("UNLOCK requested (secure=" + keyguardManager.isDeviceSecure() + ", standAside=" + z + ")");
        keyguardManager.requestDismissKeyguard(this, new KeyguardManagerKeyguardDismissCallbackC5999mH2(this));
        if (z) {
            getWindow().getDecorView().postDelayed(new RunnableC1963Sw1(this, 19), 600L);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        boolean z = false;
        try {
            Object systemService = getSystemService("keyguard");
            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                z = true;
            }
        } catch (Exception unused) {
        }
        boolean z2 = true ^ z;
        InterfaceC4414gN interfaceC4414gN = this.O;
        if (interfaceC4414gN != null) {
            ((C4682hN) interfaceC4414gN).j0(Boolean.valueOf(z2));
        }
        if (Q == this.O) {
            Q = null;
        }
        super.onDestroy();
    }
}
