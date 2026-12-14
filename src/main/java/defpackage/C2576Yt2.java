package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import com.getmaya.android.tapsend.TapTransferService;

/* JADX INFO: renamed from: Yt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2576Yt2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3487cu2 S;
    public final /* synthetic */ C2056Tt2 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2576Yt2(C3487cu2 c3487cu2, C2056Tt2 c2056Tt2, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c3487cu2;
        this.T = c2056Tt2;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2576Yt2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2576Yt2(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object c1848Rt2;
        Object nu1;
        ZN1 zn1;
        AbstractC6168mv2 abstractC6168mv2;
        Gg3.i(obj);
        C1852Ru2 c1852Ru2 = C1852Ru2.j;
        AbstractC0493Es2 abstractC0493Es2F = (c1852Ru2 == null || (zn1 = c1852Ru2.c) == null || (abstractC6168mv2 = (AbstractC6168mv2) zn1.O.getValue()) == null || !abstractC6168mv2.a()) ? null : C5888ls2.b;
        if (abstractC0493Es2F == null) {
            Context context = this.S.a;
            abstractC0493Es2F = AbstractC8368v73.f(context, AbstractC8368v73.g(context));
            if (abstractC0493Es2F == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    String str = C0016Ad1.e;
                    try {
                        nu1 = Boolean.valueOf(new StatFs(Environment.getExternalStorageDirectory().getPath()).getAvailableBytes() >= ((C0584Fp1) this.T.b.Q).c + 52428800);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Object obj2 = Boolean.TRUE;
                    if (nu1 instanceof NU1) {
                        nu1 = obj2;
                    }
                    if (((Boolean) nu1).booleanValue()) {
                        abstractC0493Es2F = null;
                    } else {
                        abstractC0493Es2F = C0181Bs2.b;
                    }
                } else {
                    abstractC0493Es2F = null;
                }
            }
        }
        if (abstractC0493Es2F != null) {
            AbstractC9172y73.d("recv accept not_ready why=" + abstractC0493Es2F.a);
            C3487cu2 c3487cu2 = this.S;
            C5092iu2 c5092iu2 = new C5092iu2(abstractC0493Es2F, this.U, ((C0584Fp1) this.T.b.Q).b);
            GD0 gd0 = C3487cu2.m;
            c3487cu2.d(c5092iu2);
            return UG2.a;
        }
        FA fa = this.S.d;
        String str2 = this.U;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (fa) {
            try {
                C2056Tt2 c2056Tt2 = (C2056Tt2) fa.c;
                if (c2056Tt2 == null || !AbstractC2894ag3.b(c2056Tt2.a, str2)) {
                    c1848Rt2 = C1952St2.a;
                } else {
                    int iC = AbstractC0094Ax.C(c2056Tt2.f);
                    if (iC != 0) {
                        if (iC == 1) {
                            c1848Rt2 = new C1640Pt2();
                        } else {
                            if (iC != 2) {
                                throw new C6288nN();
                            }
                            c1848Rt2 = C1952St2.a;
                        }
                    } else if (jCurrentTimeMillis - c2056Tt2.d >= fa.a) {
                        fa.c = null;
                        c1848Rt2 = C1744Qt2.a;
                    } else {
                        c2056Tt2.f = 2;
                        c2056Tt2.g = jCurrentTimeMillis;
                        c1848Rt2 = new C1848Rt2();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!(c1848Rt2 instanceof C1848Rt2)) {
            if (c1848Rt2 instanceof C1640Pt2) {
                return UG2.a;
            }
            AbstractC9172y73.d("recv accept late ".concat(c1848Rt2.equals(C1744Qt2.a) ? "expired" : "unknown"));
            if (!((AbstractC8575vu2) this.S.b.getValue()).a()) {
                C2544Yl2 c2544Yl2 = this.S.b;
                C6968pu2 c6968pu2 = new C6968pu2(C5085is2.b, 0, ((C0584Fp1) this.T.b.Q).b, 8);
                c2544Yl2.getClass();
                c2544Yl2.j(null, c6968pu2);
            }
            return UG2.a;
        }
        C2020Tk2 c2020Tk2 = this.S.h;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        try {
            Object systemService = this.S.a.getSystemService("notification");
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            if (notificationManager != null) {
                notificationManager.cancel(62100001);
            }
        } catch (Throwable unused) {
        }
        this.S.i.set(false);
        this.S.j.clear();
        this.S.l = Q50.O;
        this.S.k = SystemClock.elapsedRealtime();
        this.S.d(new C3754du2((C0584Fp1) this.T.b.Q));
        AbstractC9172y73.d("recv accepted");
        int i = TapTransferService.T;
        AbstractC8373v83.g(this.S.a);
        C3487cu2 c3487cu3 = this.S;
        c3487cu3.g = AbstractC5030if3.f(c3487cu3.e, null, 0, new C2472Xt2(c3487cu3, this.T, null), 3);
        return UG2.a;
    }
}
