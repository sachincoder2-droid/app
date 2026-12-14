package com.getmaya.android.tapsend;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import defpackage.AN;
import defpackage.AbstractActivityC9503zN;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC3672db3;
import defpackage.BG2;
import defpackage.C1017Jt2;
import defpackage.C1224Lt2;
import defpackage.C3208br2;
import defpackage.C3487cu2;
import defpackage.C8019tp2;
import defpackage.I2;
import defpackage.JN;
import defpackage.N2;
import defpackage.NU1;
import defpackage.OU1;
import defpackage.UG2;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/getmaya/android/tapsend/TapReceiveActivity;", "LzN;", "<init>", "()V", "Lvu2;", "state", "app_release"}, k = 1, mv = {1, 9, 0})
public final class TapReceiveActivity extends AbstractActivityC9503zN {
    public static final /* synthetic */ int l0 = 0;
    public String j0;
    public final C3208br2 i0 = new C3208br2(new C1017Jt2(this, 0));
    public final N2 k0 = k(new C8019tp2(this, 4), new I2(6));

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    public final C3487cu2 l() {
        return (C3487cu2) this.i0.getValue();
    }

    public final void m(Intent intent) {
        String stringExtra;
        if (!AbstractC2894ag3.b(intent != null ? intent.getAction() : null, "com.getmaya.android.tapsend.ACCEPT") || (stringExtra = intent.getStringExtra("tapsend_offer_id")) == null) {
            return;
        }
        l().a(stringExtra);
    }

    public final void n(Intent intent) {
        Object nu1;
        try {
            startActivity(intent);
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            try {
                startActivity(new Intent("android.settings.SETTINGS"));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            m(getIntent());
        }
        try {
            AbstractC3672db3.c(this, null);
        } catch (Throwable unused) {
        }
        AN.a(this, new JN(new C1224Lt2(this, 2), true, 325672039));
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        m(intent);
    }
}
