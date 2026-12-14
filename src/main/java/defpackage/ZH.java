package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZH {
    public static final long a = Qh3.d(4294956367L);
    public static final long b = Qh3.d(4282199552L);

    public static final void a(int i, C7639sQ c7639sQ, String str, boolean z) {
        int i2;
        c7639sQ.d0(1929696213);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            KH kh = z ? KH.Y : KH.Z;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(AbstractC6647oh3.f(C2527Yh1.b, kh, 999), 10, 3);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            DA2.b(str, null, kh.a().d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, C8289uq0.G(11.5f, C1794Rg0.X, 0.3f), c7639sQ, i2 & 14, 3072, 57338);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new QH(i, 0, str, z);
        }
    }

    public static final void b(int i, C7639sQ c7639sQ, InterfaceC0035Ai0 interfaceC0035Ai0, C6986pz0 c6986pz0, InterfaceC3170bi1 interfaceC3170bi1, String str, boolean z) {
        int i2;
        c7639sQ.d0(-658691570);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(c6986pz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 46811) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            float f = 28;
            InterfaceC3170bi1 interfaceC3170bi1F = AbstractC6647oh3.f(d.f(interfaceC3170bi1, 118), z ? KH.S : KH.R, f);
            c7639sQ.b0(1606621360);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            float f2 = 16;
            float f3 = 14;
            InterfaceC3170bi1 interfaceC3170bi1P = a.p(androidx.compose.foundation.a.d(interfaceC3170bi1F, (C1703Qj1) objQ, null, false, null, new C6058mW1(3), interfaceC0035Ai0, 12), f2, f3, f3, f2);
            C6648oi c6648oi = AbstractC8255ui.g;
            MM mmA = KM.a(c6648oi, C8289uq0.a0, c7639sQ, 6);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P);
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
            Ve3.g(c7639sQ, mp, mmA);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(C2527Yh1.b, 1.0f);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(c6648oi, C8289uq0.X, c7639sQ, 54);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            Ve3.g(c7639sQ, mp, c3118bX1B);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            c(c6986pz0, 42, 15, z, false, 21, c7639sQ, ((i3 >> 3) & 14) | 197040 | ((i3 << 3) & 7168), 16);
            h(z, f, null, c7639sQ, ((i3 >> 6) & 14) | 48, 4);
            c7639sQ.r(true);
            ZA2 za2G = C8289uq0.G(17.0f, C1794Rg0.X, 0.0f);
            long j = C8289uq0.G(17.0f, C1794Rg0.X, 0.0f).a.b;
            Xa3.j(j);
            DA2.b(str, null, z ? KH.S.a().d : AbstractC8407vH.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ZA2.b(za2G, 0L, 0L, null, null, null, null, 0L, null, 0, Xa3.p(C3298cB2.c(j) * 1.15f, 1095216660480L & j), null, null, 16646143), c7639sQ, i3 & 14, 3072, 57338);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new RH(str, c6986pz0, z, interfaceC3170bi1, interfaceC0035Ai0, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:79:0x0100  */
    /* JADX WARN: Code duplicated, block: B:82:0x0113  */
    /* JADX WARN: Code duplicated, block: B:84:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:0x015b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0170  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void c(C6986pz0 c6986pz0, float f, float f2, boolean z, boolean z2, float f3, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        boolean z6;
        KH kh;
        C2527Yh1 c2527Yh1;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i6;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        boolean z7;
        boolean z8;
        BO1 bo1V;
        int i7;
        c7639sQ.d0(381584702);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.d(f) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.d(f2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 7168) == 0) {
                z3 = z;
                i3 |= c7639sQ.h(z3) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((57344 & i) == 0) {
                    z4 = z2;
                    if (c7639sQ.h(z4)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((458752 & i) == 0) {
                    if (c7639sQ.d(f3)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((374491 & i3) == 74898 || !c7639sQ.F()) {
                    c7639sQ.X();
                    if ((i & 1) != 0 || c7639sQ.D()) {
                        if (i8 != 0) {
                            z3 = false;
                        }
                        if (i4 != 0) {
                            z4 = false;
                        }
                    } else {
                        c7639sQ.V();
                    }
                    z5 = z3;
                    z6 = z4;
                    c7639sQ.s();
                    if (z5) {
                        kh = KH.V;
                    } else {
                        kh = KH.U;
                    }
                    c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1F = AbstractC6647oh3.f(l(d.l(c2527Yh1, f), z6), kh, f2);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    i6 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ.b0(938117062);
                    AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, f3), kh.a().d, c7639sQ, (i3 & 14) | 48, 0);
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                    z7 = z6;
                    z8 = z5;
                } else {
                    c7639sQ.V();
                    z8 = z3;
                    z7 = z4;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new SH(c6986pz0, f, f2, z8, z7, f3, i, i2);
                }
            }
            i3 |= 24576;
            z4 = z2;
            if ((458752 & i) == 0) {
                if (c7639sQ.d(f3)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((374491 & i3) == 74898) {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                } else {
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                }
                z5 = z3;
                z6 = z4;
                c7639sQ.s();
                if (z5) {
                    kh = KH.V;
                } else {
                    kh = KH.U;
                }
                c2527Yh1 = C2527Yh1.b;
                InterfaceC3170bi1 interfaceC3170bi1F2 = AbstractC6647oh3.f(l(d.l(c2527Yh1, f), z6), kh, f2);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i6 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F2);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.b0(938117062);
                AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, f3), kh.a().d, c7639sQ, (i3 & 14) | 48, 0);
                c7639sQ.r(false);
                c7639sQ.r(true);
                z7 = z6;
                z8 = z5;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                } else {
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                }
                z5 = z3;
                z6 = z4;
                c7639sQ.s();
                if (z5) {
                    kh = KH.V;
                } else {
                    kh = KH.U;
                }
                c2527Yh1 = C2527Yh1.b;
                InterfaceC3170bi1 interfaceC3170bi1F3 = AbstractC6647oh3.f(l(d.l(c2527Yh1, f), z6), kh, f2);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i6 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F3);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.b0(938117062);
                AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, f3), kh.a().d, c7639sQ, (i3 & 14) | 48, 0);
                c7639sQ.r(false);
                c7639sQ.r(true);
                z7 = z6;
                z8 = z5;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new SH(c6986pz0, f, f2, z8, z7, f3, i, i2);
            }
        }
        i3 |= 3072;
        z3 = z;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((57344 & i) == 0) {
                z4 = z2;
                if (c7639sQ.h(z4)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((458752 & i) == 0) {
                if (c7639sQ.d(f3)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((374491 & i3) == 74898) {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                } else {
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                }
                z5 = z3;
                z6 = z4;
                c7639sQ.s();
                if (z5) {
                    kh = KH.V;
                } else {
                    kh = KH.U;
                }
                c2527Yh1 = C2527Yh1.b;
                InterfaceC3170bi1 interfaceC3170bi1F4 = AbstractC6647oh3.f(l(d.l(c2527Yh1, f), z6), kh, f2);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i6 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F4);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.b0(938117062);
                AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, f3), kh.a().d, c7639sQ, (i3 & 14) | 48, 0);
                c7639sQ.r(false);
                c7639sQ.r(true);
                z7 = z6;
                z8 = z5;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                } else {
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                }
                z5 = z3;
                z6 = z4;
                c7639sQ.s();
                if (z5) {
                    kh = KH.V;
                } else {
                    kh = KH.U;
                }
                c2527Yh1 = C2527Yh1.b;
                InterfaceC3170bi1 interfaceC3170bi1F5 = AbstractC6647oh3.f(l(d.l(c2527Yh1, f), z6), kh, f2);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i6 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F5);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.b0(938117062);
                AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, f3), kh.a().d, c7639sQ, (i3 & 14) | 48, 0);
                c7639sQ.r(false);
                c7639sQ.r(true);
                z7 = z6;
                z8 = z5;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new SH(c6986pz0, f, f2, z8, z7, f3, i, i2);
            }
        }
        i3 |= 24576;
        z4 = z2;
        if ((458752 & i) == 0) {
            if (c7639sQ.d(f3)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i3 |= i7;
        }
        if ((374491 & i3) == 74898) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    z3 = false;
                }
                if (i4 != 0) {
                    z4 = false;
                }
            } else {
                if (i8 != 0) {
                    z3 = false;
                }
                if (i4 != 0) {
                    z4 = false;
                }
            }
            z5 = z3;
            z6 = z4;
            c7639sQ.s();
            if (z5) {
                kh = KH.V;
            } else {
                kh = KH.U;
            }
            c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1F6 = AbstractC6647oh3.f(l(d.l(c2527Yh1, f), z6), kh, f2);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i6 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F6);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp);
            } else {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(938117062);
            AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, f3), kh.a().d, c7639sQ, (i3 & 14) | 48, 0);
            c7639sQ.r(false);
            c7639sQ.r(true);
            z7 = z6;
            z8 = z5;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    z3 = false;
                }
                if (i4 != 0) {
                    z4 = false;
                }
            } else {
                if (i8 != 0) {
                    z3 = false;
                }
                if (i4 != 0) {
                    z4 = false;
                }
            }
            z5 = z3;
            z6 = z4;
            c7639sQ.s();
            if (z5) {
                kh = KH.V;
            } else {
                kh = KH.U;
            }
            c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1F7 = AbstractC6647oh3.f(l(d.l(c2527Yh1, f), z6), kh, f2);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i6 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F7);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp);
            } else {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(938117062);
            AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, f3), kh.a().d, c7639sQ, (i3 & 14) | 48, 0);
            c7639sQ.r(false);
            c7639sQ.r(true);
            z7 = z6;
            z8 = z5;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new SH(c6986pz0, f, f2, z8, z7, f3, i, i2);
        }
    }

    public static final void d(C6986pz0 c6986pz0, String str, float f, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        float f2;
        c7639sQ.d0(2046261410);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 7168) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        if ((i3 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
            f2 = f;
        } else {
            float f3 = 46;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1F = AbstractC6647oh3.f(d.l(c2527Yh1, f3), KH.R, f3);
            c7639sQ.b0(1980502945);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1D = androidx.compose.foundation.a.d(interfaceC3170bi1F, (C1703Qj1) objQ, null, false, str, new C6058mW1(0), interfaceC0035Ai0, 4);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC3760dw0.a(c6986pz0, str, d.l(c2527Yh1, 0.48f * f3), AbstractC8407vH.d(), c7639sQ, i3 & 126, 0);
            c7639sQ.r(true);
            f2 = f3;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new TH(c6986pz0, str, f2, interfaceC0035Ai0, i);
        }
    }

    public static final void e(int i, C7639sQ c7639sQ, boolean z) {
        int i2;
        c7639sQ.d0(-404825074);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(C2527Yh1.b, 11);
            c7639sQ.b0(-1422954037);
            boolean z2 = (i2 & 14) == 4;
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new UH(z, 0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC1837Rr.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1L, (InterfaceC0139Bi0) objQ), c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3(i, 1, z);
        }
    }

    public static final void f(int i, C7639sQ c7639sQ, String str, boolean z) {
        int i2;
        boolean z2;
        c7639sQ.d0(-1144186815);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            z2 = z;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 9;
            InterfaceC3170bi1 interfaceC3170bi1P = a.p(AbstractC6647oh3.f(c2527Yh1, KH.R, 999), 12, f, 16, f);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            e((i3 >> 3) & 14, c7639sQ, true);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            DA2.b(str, null, AbstractC8407vH.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(13.0f, C1794Rg0.W, 0.0f), c7639sQ, i3 & 14, 0, 65530);
            z2 = true;
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new QH(i, 1, str, z2);
        }
    }

    public static final void g(float f, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        c7639sQ.d0(-1073738457);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.d(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (i4 != 0) {
                interfaceC3170bi1 = C2527Yh1.b;
            }
            AbstractC3692df3.a(a.m(AbstractC6647oh3.f(d.f(d.d(interfaceC3170bi1, 1.0f), 18), KH.b0, 999), 4), null, false, ZF2.m(-1322108419, c7639sQ, new VH(f, 0)), c7639sQ, 3072);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new WH(f, interfaceC3170bi1, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:27:0x0044  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:61:0x0103  */
    /* JADX WARN: Code duplicated, block: B:63:0x012c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0133  */
    /* JADX WARN: Code duplicated, block: B:66:0x0137  */
    /* JADX WARN: Code duplicated, block: B:69:0x014a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0158  */
    /* JADX WARN: Code duplicated, block: B:74:0x0168  */
    /* JADX WARN: Code duplicated, block: B:79:0x0190  */
    /* JADX WARN: Code duplicated, block: B:81:0x019f  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void h(boolean z, float f, C8427vM c8427vM, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        float f2;
        int i4;
        C8427vM c8427vM2;
        int i5;
        float f3;
        C8427vM c8427vM3;
        C1413Np c1413Np;
        C2527Yh1 c2527Yh1;
        InterfaceC5041ii interfaceC5041ii;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i6;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        float f4;
        C8427vM c8427vM4;
        KH kh;
        InterfaceC2611Zc1 interfaceC2611Zc1E2;
        int i7;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        C4643hD0 c4643hD1;
        MP mp2;
        BO1 bo1V;
        c7639sQ.d0(-421074601);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 112) == 0) {
                f2 = f;
                i3 |= c7639sQ.d(f2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 896) == 0) {
                    c8427vM2 = c8427vM;
                    if (c7639sQ.g(c8427vM2)) {
                        i5 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 731) == 146 || !c7639sQ.F()) {
                    if (i8 != 0) {
                        f3 = 30;
                    } else {
                        f3 = f2;
                    }
                    if (i4 != 0) {
                        c8427vM3 = null;
                    } else {
                        c8427vM3 = c8427vM2;
                    }
                    c1413Np = C8289uq0.S;
                    c2527Yh1 = C2527Yh1.b;
                    interfaceC5041ii = c7639sQ.a;
                    if (z) {
                        c7639sQ.b0(672819529);
                        InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f3);
                        kh = KH.W;
                        InterfaceC3170bi1 interfaceC3170bi1F = AbstractC6647oh3.f(interfaceC3170bi1L, kh, f3);
                        interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                        i7 = c7639sQ.P;
                        ab1N2 = c7639sQ.n();
                        interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD1 = C4962iQ.b;
                        if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD1);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E2);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                        mp2 = C4962iQ.g;
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                            AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                        AbstractC3760dw0.a(AbstractC6726p03.n(), null, d.l(c2527Yh1, 0.55f * f3), kh.a().d, c7639sQ, 48, 0);
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(673069792);
                        InterfaceC3170bi1 interfaceC3170bi1F2 = AbstractC6647oh3.f(d.l(c2527Yh1, f3), KH.T, f3);
                        interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                        i6 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F2);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        mp = C4962iQ.g;
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        c7639sQ.b0(1354499169);
                        if (c8427vM3 != null) {
                            AbstractC3760dw0.a(AbstractC3707di3.d(), null, d.l(c2527Yh1, 0.5f * f3), c8427vM3.a, c7639sQ, ((i3 << 3) & 7168) | 48, 0);
                        }
                        AbstractC9355yo2.l(c7639sQ, false, true, false);
                    }
                    f4 = f3;
                    c8427vM4 = c8427vM3;
                } else {
                    c7639sQ.V();
                    f4 = f2;
                    c8427vM4 = c8427vM2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new XH(z, f4, c8427vM4, i, i2);
                }
            }
            i3 |= 384;
            c8427vM2 = c8427vM;
            if ((i3 & 731) == 146) {
                if (i8 != 0) {
                    f3 = 30;
                } else {
                    f3 = f2;
                }
                if (i4 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                c1413Np = C8289uq0.S;
                c2527Yh1 = C2527Yh1.b;
                interfaceC5041ii = c7639sQ.a;
                if (z) {
                    c7639sQ.b0(672819529);
                    InterfaceC3170bi1 interfaceC3170bi1L2 = d.l(c2527Yh1, f3);
                    kh = KH.W;
                    InterfaceC3170bi1 interfaceC3170bi1F3 = AbstractC6647oh3.f(interfaceC3170bi1L2, kh, f3);
                    interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                    i7 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F3);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD1 = C4962iQ.b;
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                    mp2 = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                    } else {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                    AbstractC3760dw0.a(AbstractC6726p03.n(), null, d.l(c2527Yh1, 0.55f * f3), kh.a().d, c7639sQ, 48, 0);
                    c7639sQ.r(true);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(673069792);
                    InterfaceC3170bi1 interfaceC3170bi1F4 = AbstractC6647oh3.f(d.l(c2527Yh1, f3), KH.T, f3);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                    i6 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F4);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                    } else {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ.b0(1354499169);
                    if (c8427vM3 != null) {
                        AbstractC3760dw0.a(AbstractC3707di3.d(), null, d.l(c2527Yh1, 0.5f * f3), c8427vM3.a, c7639sQ, ((i3 << 3) & 7168) | 48, 0);
                    }
                    AbstractC9355yo2.l(c7639sQ, false, true, false);
                }
                f4 = f3;
                c8427vM4 = c8427vM3;
            } else {
                if (i8 != 0) {
                    f3 = 30;
                } else {
                    f3 = f2;
                }
                if (i4 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                c1413Np = C8289uq0.S;
                c2527Yh1 = C2527Yh1.b;
                interfaceC5041ii = c7639sQ.a;
                if (z) {
                    c7639sQ.b0(672819529);
                    InterfaceC3170bi1 interfaceC3170bi1L3 = d.l(c2527Yh1, f3);
                    kh = KH.W;
                    InterfaceC3170bi1 interfaceC3170bi1F5 = AbstractC6647oh3.f(interfaceC3170bi1L3, kh, f3);
                    interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                    i7 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F5);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD1 = C4962iQ.b;
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                    mp2 = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                    } else {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                    AbstractC3760dw0.a(AbstractC6726p03.n(), null, d.l(c2527Yh1, 0.55f * f3), kh.a().d, c7639sQ, 48, 0);
                    c7639sQ.r(true);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(673069792);
                    InterfaceC3170bi1 interfaceC3170bi1F6 = AbstractC6647oh3.f(d.l(c2527Yh1, f3), KH.T, f3);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                    i6 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F6);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                    } else {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ.b0(1354499169);
                    if (c8427vM3 != null) {
                        AbstractC3760dw0.a(AbstractC3707di3.d(), null, d.l(c2527Yh1, 0.5f * f3), c8427vM3.a, c7639sQ, ((i3 << 3) & 7168) | 48, 0);
                    }
                    AbstractC9355yo2.l(c7639sQ, false, true, false);
                }
                f4 = f3;
                c8427vM4 = c8427vM3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new XH(z, f4, c8427vM4, i, i2);
            }
        }
        i3 |= 48;
        f2 = f;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 896) == 0) {
                c8427vM2 = c8427vM;
                if (c7639sQ.g(c8427vM2)) {
                    i5 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 731) == 146) {
                if (i8 != 0) {
                    f3 = 30;
                } else {
                    f3 = f2;
                }
                if (i4 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                c1413Np = C8289uq0.S;
                c2527Yh1 = C2527Yh1.b;
                interfaceC5041ii = c7639sQ.a;
                if (z) {
                    c7639sQ.b0(672819529);
                    InterfaceC3170bi1 interfaceC3170bi1L4 = d.l(c2527Yh1, f3);
                    kh = KH.W;
                    InterfaceC3170bi1 interfaceC3170bi1F7 = AbstractC6647oh3.f(interfaceC3170bi1L4, kh, f3);
                    interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                    i7 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F7);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD1 = C4962iQ.b;
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                    mp2 = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                    } else {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                    AbstractC3760dw0.a(AbstractC6726p03.n(), null, d.l(c2527Yh1, 0.55f * f3), kh.a().d, c7639sQ, 48, 0);
                    c7639sQ.r(true);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(673069792);
                    InterfaceC3170bi1 interfaceC3170bi1F8 = AbstractC6647oh3.f(d.l(c2527Yh1, f3), KH.T, f3);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                    i6 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F8);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                    } else {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ.b0(1354499169);
                    if (c8427vM3 != null) {
                        AbstractC3760dw0.a(AbstractC3707di3.d(), null, d.l(c2527Yh1, 0.5f * f3), c8427vM3.a, c7639sQ, ((i3 << 3) & 7168) | 48, 0);
                    }
                    AbstractC9355yo2.l(c7639sQ, false, true, false);
                }
                f4 = f3;
                c8427vM4 = c8427vM3;
            } else {
                if (i8 != 0) {
                    f3 = 30;
                } else {
                    f3 = f2;
                }
                if (i4 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                c1413Np = C8289uq0.S;
                c2527Yh1 = C2527Yh1.b;
                interfaceC5041ii = c7639sQ.a;
                if (z) {
                    c7639sQ.b0(672819529);
                    InterfaceC3170bi1 interfaceC3170bi1L5 = d.l(c2527Yh1, f3);
                    kh = KH.W;
                    InterfaceC3170bi1 interfaceC3170bi1F9 = AbstractC6647oh3.f(interfaceC3170bi1L5, kh, f3);
                    interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                    i7 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F9);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD1 = C4962iQ.b;
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                    mp2 = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                    } else {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                    AbstractC3760dw0.a(AbstractC6726p03.n(), null, d.l(c2527Yh1, 0.55f * f3), kh.a().d, c7639sQ, 48, 0);
                    c7639sQ.r(true);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(673069792);
                    InterfaceC3170bi1 interfaceC3170bi1F10 = AbstractC6647oh3.f(d.l(c2527Yh1, f3), KH.T, f3);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                    i6 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F10);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                    } else {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ.b0(1354499169);
                    if (c8427vM3 != null) {
                        AbstractC3760dw0.a(AbstractC3707di3.d(), null, d.l(c2527Yh1, 0.5f * f3), c8427vM3.a, c7639sQ, ((i3 << 3) & 7168) | 48, 0);
                    }
                    AbstractC9355yo2.l(c7639sQ, false, true, false);
                }
                f4 = f3;
                c8427vM4 = c8427vM3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new XH(z, f4, c8427vM4, i, i2);
            }
        }
        i3 |= 384;
        c8427vM2 = c8427vM;
        if ((i3 & 731) == 146) {
            if (i8 != 0) {
                f3 = 30;
            } else {
                f3 = f2;
            }
            if (i4 != 0) {
                c8427vM3 = null;
            } else {
                c8427vM3 = c8427vM2;
            }
            c1413Np = C8289uq0.S;
            c2527Yh1 = C2527Yh1.b;
            interfaceC5041ii = c7639sQ.a;
            if (z) {
                c7639sQ.b0(672819529);
                InterfaceC3170bi1 interfaceC3170bi1L6 = d.l(c2527Yh1, f3);
                kh = KH.W;
                InterfaceC3170bi1 interfaceC3170bi1F11 = AbstractC6647oh3.f(interfaceC3170bi1L6, kh, f3);
                interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                i7 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F11);
                InterfaceC5228jQ.g.getClass();
                c4643hD1 = C4962iQ.b;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                mp2 = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                AbstractC3760dw0.a(AbstractC6726p03.n(), null, d.l(c2527Yh1, 0.55f * f3), kh.a().d, c7639sQ, 48, 0);
                c7639sQ.r(true);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(673069792);
                InterfaceC3170bi1 interfaceC3170bi1F12 = AbstractC6647oh3.f(d.l(c2527Yh1, f3), KH.T, f3);
                interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                i6 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F12);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.b0(1354499169);
                if (c8427vM3 != null) {
                    AbstractC3760dw0.a(AbstractC3707di3.d(), null, d.l(c2527Yh1, 0.5f * f3), c8427vM3.a, c7639sQ, ((i3 << 3) & 7168) | 48, 0);
                }
                AbstractC9355yo2.l(c7639sQ, false, true, false);
            }
            f4 = f3;
            c8427vM4 = c8427vM3;
        } else {
            if (i8 != 0) {
                f3 = 30;
            } else {
                f3 = f2;
            }
            if (i4 != 0) {
                c8427vM3 = null;
            } else {
                c8427vM3 = c8427vM2;
            }
            c1413Np = C8289uq0.S;
            c2527Yh1 = C2527Yh1.b;
            interfaceC5041ii = c7639sQ.a;
            if (z) {
                c7639sQ.b0(672819529);
                InterfaceC3170bi1 interfaceC3170bi1L7 = d.l(c2527Yh1, f3);
                kh = KH.W;
                InterfaceC3170bi1 interfaceC3170bi1F13 = AbstractC6647oh3.f(interfaceC3170bi1L7, kh, f3);
                interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                i7 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F13);
                InterfaceC5228jQ.g.getClass();
                c4643hD1 = C4962iQ.b;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                mp2 = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                AbstractC3760dw0.a(AbstractC6726p03.n(), null, d.l(c2527Yh1, 0.55f * f3), kh.a().d, c7639sQ, 48, 0);
                c7639sQ.r(true);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(673069792);
                InterfaceC3170bi1 interfaceC3170bi1F14 = AbstractC6647oh3.f(d.l(c2527Yh1, f3), KH.T, f3);
                interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                i6 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F14);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.b0(1354499169);
                if (c8427vM3 != null) {
                    AbstractC3760dw0.a(AbstractC3707di3.d(), null, d.l(c2527Yh1, 0.5f * f3), c8427vM3.a, c7639sQ, ((i3 << 3) & 7168) | 48, 0);
                }
                AbstractC9355yo2.l(c7639sQ, false, true, false);
            }
            f4 = f3;
            c8427vM4 = c8427vM3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new XH(z, f4, c8427vM4, i, i2);
        }
    }

    public static final void i(List list, Enum r46, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(1744416510);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        float f = 1.0f;
        InterfaceC3170bi1 interfaceC3170bi1M = a.m(AbstractC6647oh3.f(d.d(c2527Yh1, 1.0f), KH.T, 18), 5);
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(6), C8289uq0.X, c7639sQ2, 6);
        int i2 = c7639sQ2.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1M);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
        if (!z) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ2.O) {
            c7639sQ2.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B);
        Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ2, i2, mp);
        }
        Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
        c7639sQ2.b0(802060879);
        for (Object obj : list) {
            boolean zB = AbstractC2894ag3.b(obj, r46);
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            InterfaceC3170bi1 interfaceC3170bi1K = d.f(new LayoutWeightElement(AbstractC9316yf3.e(f, Float.MAX_VALUE), true), 42).k(zB ? AbstractC6647oh3.f(c2527Yh1, KH.X, 14) : c2527Yh1);
            c7639sQ2.b0(-1474485219);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ2.r(false);
            InterfaceC3170bi1 interfaceC3170bi1D = androidx.compose.foundation.a.d(interfaceC3170bi1K, (C1703Qj1) objQ, null, false, null, null, new D1(19, interfaceC0139Bi1, obj), 28);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ2.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD1 = C4962iQ.b;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
            MP mp2 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ2, i3, mp2);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
            String str = (String) interfaceC0139Bi0.k(obj);
            C1794Rg0 c1794Rg0 = C1794Rg0.W;
            ZA2 za2G = C8289uq0.G(15.0f, c1794Rg0, 0.0f);
            if (zB) {
                c1794Rg0 = C1794Rg0.X;
            }
            DA2.b(str, null, zB ? KH.X.a().d : AbstractC8407vH.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(za2G, 0L, C8289uq0.G(14.0f, C1794Rg0.W, 0.0f).a.b, c1794Rg0, null, null, null, 0L, null, 0, 0L, null, null, 16777209), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            c7639sQ2 = c7639sQ;
            z = z;
            f = f;
            c2527Yh1 = c2527Yh1;
        }
        C2527Yh1 c2527Yh2 = c2527Yh1;
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ2, false, true);
        if (bo1G != null) {
            bo1G.d = new C1881Sc(list, r46, interfaceC0139Bi0, interfaceC0139Bi1, c2527Yh2, i);
        }
    }

    public static final void j(boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z2, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi1D;
        c7639sQ.d0(-1613487712);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC2232Vl2 interfaceC2232Vl2B = AbstractC3143bd.b(z ? 1.0f : 0.0f, null, "claySwitch", null, c7639sQ, 3072, 22);
            c7639sQ.b0(614739635);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            C1703Qj1 c1703Qj1 = (C1703Qj1) objQ;
            c7639sQ.r(false);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1F = AbstractC6647oh3.f(l(d.m(c2527Yh1, 62, 34), !z2), z ? KH.S : KH.T, 999);
            c7639sQ.b0(614747329);
            if (interfaceC0139Bi0 == null || !z2) {
                interfaceC3170bi1D = c2527Yh1;
            } else {
                C6058mW1 c6058mW1 = new C6058mW1(2);
                c7639sQ.b0(614752585);
                boolean z3 = ((i3 & 112) == 32) | ((i3 & 14) == 4);
                Object objQ2 = c7639sQ.Q();
                if (z3 || objQ2 == c6536oI) {
                    objQ2 = new C7056qE(interfaceC0139Bi0, z, 1);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                interfaceC3170bi1D = androidx.compose.foundation.a.d(c2527Yh1, c1703Qj1, null, false, null, c6058mW1, (InterfaceC0035Ai0) objQ2, 12);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1M = a.m(interfaceC3170bi1F.k(interfaceC3170bi1D), 4);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            float f = 26;
            AbstractC1837Rr.a(AbstractC6647oh3.f(d.l(a.k(c2527Yh1, ((Number) interfaceC2232Vl2B.getValue()).floatValue() * 28, 0.0f, 2), f), z ? KH.W : KH.U, f), c7639sQ, 0);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new YH(z, interfaceC0139Bi0, z2, i, 0);
        }
    }

    public static final void k(int i, C7639sQ c7639sQ, String str) {
        int i2;
        c7639sQ.d0(993041991);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.b(C2527Yh1.b, a, RW1.b(999)), 7, 1);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            DA2.b(str, null, b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, C8289uq0.G(11.5f, C1794Rg0.X, 0.3f), c7639sQ, (i2 & 14) | 384, 3072, 57338);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 4);
        }
    }

    public static final InterfaceC3170bi1 l(InterfaceC3170bi1 interfaceC3170bi1, boolean z) {
        return !z ? interfaceC3170bi1 : androidx.compose.ui.graphics.a.a(interfaceC3170bi1, DG.U);
    }
}
