package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: jC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5174jC1 {
    public static final List a = AbstractC6820pM.i(AbstractC6820pM.i(new C1935Sp1(R73.a(0.5f, 0.22f)), new C1935Sp1(R73.a(0.47f, 0.4f)), new C1935Sp1(R73.a(0.54f, 0.52f)), new C1935Sp1(R73.a(0.49f, 0.74f))), AbstractC6820pM.i(new C1935Sp1(R73.a(0.47f, 0.4f)), new C1935Sp1(R73.a(0.3f, 0.44f)), new C1935Sp1(R73.a(0.22f, 0.36f))), AbstractC6820pM.i(new C1935Sp1(R73.a(0.54f, 0.52f)), new C1935Sp1(R73.a(0.7f, 0.5f)), new C1935Sp1(R73.a(0.78f, 0.38f))), AbstractC6820pM.i(new C1935Sp1(R73.a(0.49f, 0.62f)), new C1935Sp1(R73.a(0.36f, 0.68f))));

    public static final void a(EnumC6382ni1 enumC6382ni1, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        long jD;
        c7639sQ.d0(900661381);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC6382ni1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "heart"), 0.55f, 1.0f, Ea3.d(Ea3.h(1600, 0, null, 6), 2, 4), "beat", c7639sQ, 29112, 0);
            int iOrdinal = enumC6382ni1.ordinal();
            if (iOrdinal == 0) {
                jD = Qh3.d(4294921613L);
            } else if (iOrdinal == 1) {
                jD = Qh3.d(4294947133L);
            } else if (iOrdinal == 2) {
                jD = Qh3.d(4294920732L);
            } else {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                jD = Qh3.d(4283279103L);
            }
            c7639sQ.b0(-1608205042);
            boolean zF = c7639sQ.f(jD) | c7639sQ.g(c9184yA0C);
            Object objQ = c7639sQ.Q();
            if (zF || objQ == C6300nQ.a) {
                objQ = new C1072Kh1(jD, c9184yA0C, 1);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC6106mg3.a(interfaceC3170bi1, (InterfaceC0139Bi0) objQ, c7639sQ, (i3 >> 3) & 14);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1395Nk1(enumC6382ni1, interfaceC3170bi1, i, 6);
        }
    }

    public static final void b(EnumC4104fC1 enumC4104fC1, long j, boolean z, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(882895847);
        int i2 = (i & 14) == 0 ? (c7639sQ.g(enumC4104fC1) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1970898453);
            int i3 = 0;
            boolean z2 = (i2 & 14) == 4;
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                XW2 xw2A = AbstractC9048xf3.a((enumC4104fC1.ordinal() * 7919) + 13);
                List listI = AbstractC6820pM.i(new MY1((xw2A.d() * 0.06f) + 0.3f, xw2A.d(), 24, R73.a(0.93f, 0.22f)), new MY1((xw2A.d() * 0.05f) + 0.24f, xw2A.d(), 18, R73.a(0.06f, 0.55f)), new MY1((xw2A.d() * 0.05f) + 0.18f, xw2A.d(), 12, R73.a(0.78f, 0.88f)));
                C3348cO0 c3348cO0 = new C3348cO0();
                int i4 = 0;
                while (i4 < 5) {
                    int i5 = i4 % 2 == 0 ? 1 : i3;
                    float fD = i5 != 0 ? -0.02f : 1.02f;
                    float fD2 = (xw2A.d() * 0.84f) + 0.08f;
                    List list = listI;
                    ArrayList arrayListK = AbstractC6820pM.k(new C1935Sp1(R73.a(fD, fD2)));
                    int i6 = i3;
                    for (int iG = xw2A.g(i3, 3) + 4; i6 < iG; iG = iG) {
                        fD = (((xw2A.d() * 0.07f) + 0.05f) * (i5 != 0 ? 1.0f : -1.0f)) + fD;
                        float fD3 = ((xw2A.d() - 0.5f) * 0.16f) + fD2;
                        arrayListK.add(new C1935Sp1(R73.a(fD, AbstractC9316yf3.h(fD3, -0.05f, 1.05f))));
                        i6++;
                        fD2 = fD3;
                        xw2A = xw2A;
                    }
                    c3348cO0.add(arrayListK);
                    i4++;
                    listI = list;
                    i3 = 0;
                }
                objQ = new NY1(listI, AbstractC6820pM.c(c3348cO0));
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC6106mg3.a(d.c, new C4908iC1(z, (NY1) objQ, j, AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "scenery"), 0.7f, 1.0f, Ea3.d(Ea3.h(6000, 0, null, 6), 2, 4), "breath", c7639sQ, 29112, 0)), c7639sQ, 6);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2307We1(enumC4104fC1, j, z, i);
        }
    }
}
