package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: h01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4582h01 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ EnumC4104fC1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C5398k30 T;
    public final /* synthetic */ WU U;
    public final /* synthetic */ C3454cm1 V;
    public final /* synthetic */ InterfaceC2232Vl2 W;
    public final /* synthetic */ long X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ InterfaceC0139Bi0 Z;
    public final /* synthetic */ S72 a0;
    public final /* synthetic */ InterfaceC0035Ai0 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ Context f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;
    public final /* synthetic */ WM0 h0;
    public final /* synthetic */ boolean i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4582h01(boolean z, String str, EnumC4104fC1 enumC4104fC1, boolean z2, C5398k30 c5398k30, WU wu, C3454cm1 c3454cm1, InterfaceC6123mk1 interfaceC6123mk1, long j, boolean z3, InterfaceC0139Bi0 interfaceC0139Bi0, S72 s72, C7121qU0 c7121qU0, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, Context context, InterfaceC6123mk1 interfaceC6123mk5, WM0 wm0, boolean z4) {
        super(2);
        this.P = z;
        this.Q = str;
        this.R = enumC4104fC1;
        this.S = z2;
        this.T = c5398k30;
        this.U = wu;
        this.V = c3454cm1;
        this.W = interfaceC6123mk1;
        this.X = j;
        this.Y = z3;
        this.Z = interfaceC0139Bi0;
        this.a0 = s72;
        this.b0 = c7121qU0;
        this.c0 = interfaceC6123mk2;
        this.d0 = interfaceC6123mk3;
        this.e0 = interfaceC6123mk4;
        this.f0 = context;
        this.g0 = interfaceC6123mk5;
        this.h0 = wm0;
        this.i0 = z4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        b bVar;
        C2527Yh1 c2527Yh1;
        Throwable th;
        boolean z;
        C7639sQ c7639sQ = (C7639sQ) obj;
        int iIntValue = ((Number) obj2).intValue() & 11;
        UG2 ug2 = UG2.a;
        if (iIntValue == 2 && c7639sQ.F()) {
            c7639sQ.V();
            return ug2;
        }
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1K = d.c.k((this.P && Nh3.d(this.Q)) ? a.b(c2527Yh2, C0247Cj0.a, AbstractC5416k63.a) : a.a(c2527Yh2, AbstractC4743hb3.d(this.R).a(), null, 6));
        C1413Np c1413Np = C8289uq0.O;
        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
        int i = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z2) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp = C4962iQ.f;
        Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
        MP mp2 = C4962iQ.e;
        Ve3.g(c7639sQ, mp2, ab1N);
        MP mp3 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
            AbstractC6494o8.n(i, c7639sQ, i, mp3);
        }
        MP mp4 = C4962iQ.d;
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
        b bVar2 = b.a;
        long j = C8427vM.g;
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.W;
        boolean z3 = this.P;
        String str = this.Q;
        boolean z4 = this.S;
        EnumC4104fC1 enumC4104fC1 = this.R;
        WU wu = this.U;
        C3454cm1 c3454cm1 = this.V;
        C5398k30 c5398k30 = this.T;
        JN jnM = ZF2.m(506702296, c7639sQ, new C7077qJ0(z3, str, z4, enumC4104fC1, wu, c3454cm1, c5398k30, interfaceC6123mk1));
        long j2 = this.X;
        JN jnM2 = ZF2.m(919608503, c7639sQ, new CZ0(z4, str, j2, wu, c3454cm1, c5398k30));
        C7121qU0 c7121qU0 = (C7121qU0) this.b0;
        AbstractC4996iY1.a(null, jnM, jnM2, null, null, 0, j, 0L, null, ZF2.m(-1010385747, c7639sQ, new C3243c01(z3, str, wu, c3454cm1, c5398k30, this.Y, this.Z, this.a0, enumC4104fC1, c7121qU0, this.c0, this.d0, this.e0, j2, this.f0, this.g0, this.h0)), c7639sQ, 806879664);
        c7639sQ.b0(-1510920364);
        if (z4 && ((EnumC5666l30) ((C9126xy1) c5398k30.a.g).getValue()) == EnumC5666l30.O) {
            bVar = bVar2;
            c2527Yh1 = c2527Yh2;
            th = null;
            z = false;
            AbstractC1837Rr.a(AbstractC2456Xp2.a(d.p(bVar.b(c2527Yh1, C8289uq0.R).k(d.b), 18), ug2, new C4314g01(((GY) c7639sQ.l(CQ.f)).C(56), wu, c5398k30, null)), c7639sQ, 0);
        } else {
            bVar = bVar2;
            c2527Yh1 = c2527Yh2;
            th = null;
            z = false;
        }
        c7639sQ.r(z);
        c7639sQ.b0(-1510873190);
        if (z4) {
            InterfaceC3170bi1 interfaceC3170bi1K2 = androidx.compose.foundation.layout.a.k(Dg3.i(bVar.b(c2527Yh1, C8289uq0.V)), 0.0f, -10, 1);
            InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, z);
            int i2 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K2);
            if (!z2) {
                AbstractC2904ai3.m();
                throw th;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            AbstractC2670Zr0.h(this.i0, j2, c7121qU0, c7639sQ, 0);
            c7639sQ.r(true);
        }
        c7639sQ.r(z);
        c7639sQ.r(true);
        return ug2;
    }
}
