package com.getmaya.android.termux;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import defpackage.BG2;
import defpackage.C0409Dx2;
import defpackage.C0617Fx2;
import defpackage.C4682hN;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/termux/TermuxPermissionActivity;", "Landroid/app/Activity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class TermuxPermissionActivity extends Activity {
    public boolean O;
    public long P;
    public boolean Q;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (checkSelfPermission("com.termux.permission.RUN_COMMAND") != 0) {
            C0409Dx2 c0409Dx2 = C0409Dx2.a;
            this.Q = C0409Dx2.e(this);
            this.P = SystemClock.elapsedRealtime();
            requestPermissions(new String[]{"com.termux.permission.RUN_COMMAND"}, 4107);
            return;
        }
        C0617Fx2 c0617Fx2 = new C0617Fx2(true, 0L, false, false, 0);
        this.O = true;
        C0409Dx2 c0409Dx3 = C0409Dx2.a;
        C4682hN c4682hN = C0409Dx2.c;
        if (c4682hN != null) {
            c4682hN.j0(c0617Fx2);
        }
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (!this.O) {
            C0409Dx2 c0409Dx2 = C0409Dx2.a;
            C4682hN c4682hN = C0409Dx2.c;
            if (c4682hN != null) {
                c4682hN.j0(null);
            }
        }
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 4107) {
            return;
        }
        if (iArr.length == 0) {
            this.O = true;
            C0409Dx2 c0409Dx2 = C0409Dx2.a;
            C4682hN c4682hN = C0409Dx2.c;
            if (c4682hN != null) {
                c4682hN.j0(null);
            }
            finish();
            overridePendingTransition(0, 0);
            return;
        }
        boolean z2 = iArr[0] == 0;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.P;
        boolean z3 = this.Q;
        if (z2) {
            z = false;
        } else {
            C0409Dx2 c0409Dx3 = C0409Dx2.a;
            if (C0409Dx2.e(this)) {
                z = true;
            } else {
                z = false;
            }
        }
        C0617Fx2 c0617Fx2 = new C0617Fx2(z2, jElapsedRealtime, z3, z, 0);
        this.O = true;
        C0409Dx2 c0409Dx4 = C0409Dx2.a;
        C4682hN c4682hN2 = C0409Dx2.c;
        if (c4682hN2 != null) {
            c4682hN2.j0(c0617Fx2);
        }
        finish();
        overridePendingTransition(0, 0);
    }
}
