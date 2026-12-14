package com.getmaya.android.tapsend;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import defpackage.AX;
import defpackage.AbstractC1743Qt1;
import defpackage.AbstractC4876i52;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5142j52;
import defpackage.AbstractC5651l00;
import defpackage.AbstractC6168mv2;
import defpackage.AbstractC8575vu2;
import defpackage.AbstractC8746wY2;
import defpackage.AbstractC8996xU0;
import defpackage.AbstractC9172y73;
import defpackage.C0921Iv2;
import defpackage.C1852Ru2;
import defpackage.C2020Tk2;
import defpackage.C3487cu2;
import defpackage.C3639dU;
import defpackage.C7747so2;
import defpackage.F63;
import defpackage.I73;
import defpackage.NU1;
import defpackage.OU1;
import defpackage.UG2;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/tapsend/TapTransferService;", "Landroid/app/Service;", "<init>", "()V", "v83", "app_release"}, k = 1, mv = {1, 9, 0})
public final class TapTransferService extends Service {
    public static final /* synthetic */ int T = 0;
    public final C3639dU O;
    public C2020Tk2 P;
    public long Q;
    public String R;
    public int S;

    public TapTransferService() {
        C7747so2 c7747so2B = F63.b();
        AX ax = AbstractC5651l00.a;
        this.O = AbstractC8746wY2.d(AbstractC1743Qt1.b(c7747so2B, AbstractC8996xU0.a.S));
        this.R = "";
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        AbstractC8746wY2.f(this.O, null);
        this.P = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Object nu1;
        this.S = i2;
        C1852Ru2 c1852Ru2R = C1852Ru2.i.r(this);
        C3487cu2 c3487cu2Q = C3487cu2.m.q(this);
        try {
            Notification notificationF = I73.f(this, (AbstractC6168mv2) c1852Ru2R.c.O.getValue(), (AbstractC8575vu2) c3487cu2Q.c.O.getValue());
            int i3 = Build.VERSION.SDK_INT;
            int i4 = i3 >= 29 ? 1 : 0;
            if (i3 >= 34) {
                AbstractC5142j52.a(this, 62100002, notificationF, i4);
            } else if (i3 >= 29) {
                AbstractC4876i52.a(this, 62100002, notificationF, i4);
            } else {
                startForeground(62100002, notificationF);
            }
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (!(nu1 instanceof NU1)) {
            if (this.P == null) {
                this.P = AbstractC5030if3.f(this.O, null, 0, new C0921Iv2(c1852Ru2R, c3487cu2Q, this, null), 3);
            }
            return 2;
        }
        Throwable thA = OU1.a(nu1);
        AbstractC9172y73.d("fgs promote_failed " + (thA != null ? thA.getClass().getSimpleName() : null));
        stopSelf();
        return 2;
    }
}
