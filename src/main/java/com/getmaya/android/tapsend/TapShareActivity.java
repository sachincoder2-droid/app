package com.getmaya.android.tapsend;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import defpackage.AN;
import defpackage.AbstractActivityC9503zN;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC6885pb3;
import defpackage.AbstractC8790wh3;
import defpackage.BG2;
import defpackage.C7507rv2;
import defpackage.C8043tv2;
import defpackage.C8311uv2;
import defpackage.C8579vv2;
import defpackage.C9126xy1;
import defpackage.Gg3;
import defpackage.H53;
import defpackage.InterfaceC4174fU;
import defpackage.JN;
import defpackage.Q50;
import defpackage.S92;
import defpackage.T03;
import defpackage.U92;
import defpackage.WM0;
import defpackage.XU;
import defpackage.Y92;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/tapsend/TapShareActivity;", "LzN;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class TapShareActivity extends AbstractActivityC9503zN {
    public static final /* synthetic */ int n0 = 0;
    public final C9126xy1 i0 = T03.h(S92.a, H53.Y);
    public final AtomicBoolean j0 = new AtomicBoolean(false);
    public List k0;
    public List l0;
    public List m0;

    public TapShareActivity() {
        Q50 q50 = Q50.O;
        this.k0 = q50;
        this.l0 = q50;
        this.m0 = q50;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object l(InterfaceC4174fU interfaceC4174fU, Context context, TapShareActivity tapShareActivity) {
        C8311uv2 c8311uv2;
        WM0 wm0V;
        tapShareActivity.getClass();
        if (interfaceC4174fU instanceof C8311uv2) {
            c8311uv2 = (C8311uv2) interfaceC4174fU;
            int i = c8311uv2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8311uv2.U = i - Integer.MIN_VALUE;
            } else {
                c8311uv2 = new C8311uv2(tapShareActivity, interfaceC4174fU);
            }
        } else {
            c8311uv2 = new C8311uv2(tapShareActivity, interfaceC4174fU);
        }
        Object objQ = c8311uv2.S;
        XU xu = XU.O;
        int i2 = c8311uv2.U;
        if (i2 == 0) {
            Gg3.i(objQ);
            wm0V = WM0.w.v(context);
            C8579vv2 c8579vv2 = new C8579vv2(wm0V, null);
            c8311uv2.R = wm0V;
            c8311uv2.U = 1;
            objQ = AbstractC6885pb3.q(4000L, c8579vv2, c8311uv2);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wm0V = c8311uv2.R;
            Gg3.i(objQ);
        }
        Boolean bool = (Boolean) objQ;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : wm0V.s());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    public final void m(Y92 y92) {
        this.i0.setValue(y92);
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String action;
        super.onCreate(bundle);
        Intent intent = getIntent();
        List listJ = Q50.O;
        if (intent != null && (action = intent.getAction()) != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1173264947) {
                if (iHashCode == -58484670 && action.equals("android.intent.action.SEND_MULTIPLE")) {
                    ArrayList parcelableArrayListExtra = Build.VERSION.SDK_INT >= 33 ? intent.getParcelableArrayListExtra("android.intent.extra.STREAM", Uri.class) : intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
                    if (parcelableArrayListExtra != null) {
                        listJ = parcelableArrayListExtra;
                    }
                }
            } else if (action.equals("android.intent.action.SEND")) {
                listJ = AbstractC6820pM.j(Build.VERSION.SDK_INT >= 33 ? (Uri) intent.getParcelableExtra("android.intent.extra.STREAM", Uri.class) : (Uri) intent.getParcelableExtra("android.intent.extra.STREAM"));
            }
        }
        this.k0 = listJ;
        AN.a(this, new JN(new C8043tv2(this, 1), true, -481057169));
        if (this.k0.isEmpty()) {
            m(U92.a);
        } else {
            AbstractC5030if3.f(AbstractC8790wh3.a(this), null, 0, new C7507rv2(this, getApplicationContext(), getIntent().getType(), null), 3);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.j0.set(true);
        super.onDestroy();
    }
}
