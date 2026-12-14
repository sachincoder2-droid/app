package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public abstract class G03 {
    public static final Ki3 a = new Ki3(26, 0);

    public static final void a(EnumC8815wn2 enumC8815wn2, C5533kZ0 c5533kZ0, C7639sQ c7639sQ, int i) {
        int i2;
        C4643hD0 c4643hD0 = C4643hD0.s0;
        c7639sQ.d0(1426466214);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC8815wn2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c5533kZ0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c4643hD0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (enumC8815wn2 == EnumC8815wn2.O) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C3651dX(enumC8815wn2, c5533kZ0, i, 0);
                    return;
                }
                return;
            }
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            C4506gi c4506gi = C4506gi.a;
            F91 f91C = C4506gi.c();
            c4506gi.a();
            long j = C4506gi.c().m;
            c4506gi.a();
            long jL = Qh3.l(f91C.t ? 0.22f : 0.16f, C4506gi.c().h, j);
            c4506gi.a();
            Z93.a(c4643hD0, new WZ(3), ZF2.m(-40309137, c7639sQ, new C3052bH(0.82f * ((Configuration) c7639sQ.l(AndroidCompositionLocals_androidKt.a)).screenHeightDp, RW1.b(C4506gi.b().P * 24), jL, j, f91C, context, c5533kZ0)), c7639sQ, ((i3 >> 6) & 14) | 432, 0);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C3651dX(enumC8815wn2, c5533kZ0, i, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x0112  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d0  */
    public static final void b(int i, String str, long j, C7639sQ c7639sQ, int i2) {
        int i3;
        float f;
        MP mp;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        c7639sQ.d0(1115968906);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i5 = i3;
        if ((i5 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f2 = AbstractC7156qc1.c;
            InterfaceC3170bi1 interfaceC3170bi1Q = a.q(c2527Yh1, 0.0f, 0.0f, 0.0f, f2, 7);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
            int i6 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp2 = C4962iQ.f;
            Ve3.g(c7639sQ, mp2, c3118bX1B);
            MP mp3 = C4962iQ.e;
            Ve3.g(c7639sQ, mp3, ab1N2);
            MP mp4 = C4962iQ.g;
            if (c7639sQ.O) {
                f = f2;
            } else {
                f = f2;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                }
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.l(c2527Yh1, 22), RW1.a), C8427vM.b(0.2f, j), AbstractC5416k63.a);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
                if (z) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, mp3, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                DA2.b(String.valueOf(i), null, j, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, i5 & 896, 0, 65018);
                c7639sQ.r(true);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                C4506gi.a.a();
                DA2.b(str, null, C8427vM.b(0.92f, C4506gi.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, (i5 >> 3) & 14, 0, 65530);
                c7639sQ.r(true);
            }
            AbstractC6494o8.n(i6, c7639sQ, i6, mp4);
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
            InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.l(c2527Yh1, 22), RW1.a), C8427vM.b(0.2f, j), AbstractC5416k63.a);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i4 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
            if (z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp3, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
            DA2.b(String.valueOf(i), null, j, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, i5 & 896, 0, 65018);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            C4506gi.a.a();
            DA2.b(str, null, C8427vM.b(0.92f, C4506gi.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, (i5 >> 3) & 14, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0122Be(i, i2, 1, j, str);
        }
    }
}
