package com.getmaya.android.ring;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.getmaya.android.core.MayaForegroundService;
import defpackage.AN;
import defpackage.AbstractActivityC9503zN;
import defpackage.AbstractC0094Ax;
import defpackage.AbstractC1258Mc0;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC9537zV1;
import defpackage.BG2;
import defpackage.BV1;
import defpackage.C2544Yl2;
import defpackage.C5518kV1;
import defpackage.C8465vV1;
import defpackage.C9269yV1;
import defpackage.GD0;
import defpackage.JN;
import defpackage.LT;
import defpackage.NU1;
import defpackage.OU1;
import defpackage.UF0;
import defpackage.UG2;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, d2 = {"Lcom/getmaya/android/ring/RingActivity;", "LzN;", "<init>", "()V", "UF0", "LzV1;", "ui", "", "speaker", "muted", "app_release"}, k = 1, mv = {1, 9, 0})
public final class RingActivity extends AbstractActivityC9503zN {
    public static final /* synthetic */ int j0 = 0;
    public String i0 = "";

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    public final void l() {
        Object nu1;
        C2544Yl2 c2544Yl2 = BV1.c;
        String strI = UF0.i((AbstractC9537zV1) c2544Yl2.getValue());
        if (strI.length() == 0) {
            strI = this.i0;
        }
        AbstractC9537zV1 abstractC9537zV1 = (AbstractC9537zV1) c2544Yl2.getValue();
        if (strI.length() == 0) {
            return;
        }
        if ((abstractC9537zV1 instanceof C9269yV1) || (abstractC9537zV1 instanceof C8465vV1)) {
            GD0 gd0 = MayaForegroundService.T5;
            try {
                LT.b(this, new Intent(this, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.RING_ACCEPT").putExtra("ring_call_id", strI));
                nu1 = UG2.a;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Throwable thA = OU1.a(nu1);
            if (thA != null) {
                File file = AbstractC3806e6.a;
                AbstractC1258Mc0.m("SERVICE start refused by OS (ring accept): ", thA);
            }
            if (!(nu1 instanceof NU1)) {
                return;
            }
            File file2 = AbstractC3806e6.a;
            AbstractC0094Ax.v("RING accept without the service id=", strI, ": not connected");
            BV1.a.f(this, strI, "mic");
        }
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        } else {
            getWindow().addFlags(2621440);
        }
        getWindow().addFlags(128);
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("ring_call_id") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.i0 = stringExtra;
        AN.a(this, new JN(new C5518kV1(this, 1), true, -218903382));
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        String stringExtra = intent.getStringExtra("ring_call_id");
        if (stringExtra != null) {
            if (stringExtra.length() <= 0) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                this.i0 = stringExtra;
            }
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        Intent intent = getIntent();
        if (intent == null || !intent.getBooleanExtra("ring_accept", false)) {
            return;
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            intent2.removeExtra("ring_accept");
        }
        l();
    }
}
