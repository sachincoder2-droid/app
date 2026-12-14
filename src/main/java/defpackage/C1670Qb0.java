package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Qb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1670Qb0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C1404Nm2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1670Qb0(C1404Nm2 c1404Nm2, int i) {
        super(3);
        this.P = i;
        this.Q = c1404Nm2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        long j2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C6986pz0 c6986pz0H = AbstractC6726p03.H();
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC3760dw0.a(c6986pz0H, null, d.l(c2527Yh1, 18), 0L, c7639sQ, 432, 8);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 6));
                    DA2.b(AbstractC5952m63.i(this.Q != null ? R.string.settings_safety_faces_rescan_mine : R.string.settings_safety_faces_add_mine, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
                    int i = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ2, mp, c3118bX1B);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ2, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
                    C6986pz0 c6986pz0E = AbstractC6726p03.e();
                    C1404Nm2 c1404Nm2 = this.Q;
                    if (c1404Nm2 != null) {
                        C4506gi.a.a();
                        j = C4506gi.c().k;
                    } else {
                        C4506gi.a.a();
                        j = C4506gi.c().r;
                    }
                    AbstractC3760dw0.a(c6986pz0E, null, null, j, c7639sQ2, 48, 4);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh2, 10));
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh2);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp, mmA);
                    Ve3.g(c7639sQ2, mp2, ab1N2);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
                    }
                    Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
                    String strI = AbstractC5952m63.i(R.string.settings_safety_faces_add_person, c7639sQ2);
                    if (c1404Nm2 != null) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().p;
                    } else {
                        C4506gi.a.a();
                        j2 = C4506gi.c().r;
                    }
                    DA2.b(strI, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ2, 0, 0, 65530);
                    String strI2 = AbstractC5952m63.i(c1404Nm2 != null ? R.string.settings_safety_faces_add_person_sub : R.string.settings_safety_faces_add_person_need_owner, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                    c7639sQ2.r(true);
                    c7639sQ2.r(true);
                }
                return UG2.a;
        }
    }
}
