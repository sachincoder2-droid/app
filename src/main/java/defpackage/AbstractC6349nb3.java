package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import java.util.List;

/* JADX INFO: renamed from: nb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6349nb3 {
    public static C6986pz0 a;
    public static C6986pz0 b;

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:67:0x011f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0126  */
    /* JADX WARN: Code duplicated, block: B:70:0x012a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0139  */
    /* JADX WARN: Code duplicated, block: B:75:0x0147  */
    /* JADX WARN: Code duplicated, block: B:78:0x019c  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:99:0x0203  */
    public static final void a(String str, long j, long j2, EnumC2550Yn0 enumC2550Yn0, InterfaceC3170bi1 interfaceC3170bi1, EnumC8689wK1 enumC8689wK1, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        EnumC8689wK1 enumC8689wK2;
        C2527Yh1 c2527Yh1;
        EnumC8689wK1 enumC8689wK3;
        float f;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        boolean z;
        EnumC8689wK1 enumC8689wK4;
        MP mp;
        MP mp2;
        MP mp3;
        int i5;
        MP mp4;
        MP mp5;
        b bVar;
        QW1 qw1;
        InterfaceC2611Zc1 interfaceC2611Zc1E2;
        int i6;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        long j3;
        C2527Yh1 c2527Yh2;
        boolean z2;
        EnumC8689wK1 enumC8689wK5;
        InterfaceC3170bi1 interfaceC3170bi2;
        boolean z3;
        long j4;
        BO1 bo1V;
        c7639sQ.d0(-1958829103);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.f(j2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= c7639sQ.g(enumC2550Yn0) ? 2048 : 1024;
        }
        int i7 = i3 | 24576;
        int i8 = i2 & 32;
        if (i8 == 0) {
            if ((458752 & i) == 0) {
                enumC8689wK2 = enumC8689wK1;
                i7 |= c7639sQ.g(enumC8689wK2) ? 131072 : 65536;
            }
            if ((374491 & i7) == 74898 || !c7639sQ.F()) {
                c2527Yh1 = C2527Yh1.b;
                if (i8 != 0) {
                    enumC8689wK3 = null;
                } else {
                    enumC8689wK3 = enumC8689wK2;
                }
                f = enumC2550Yn0.O;
                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC5673l42.a(d.l(c2527Yh1, f), C3169bi0.q0);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                enumC8689wK4 = enumC8689wK3;
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                i5 = i7;
                if (c7639sQ.O) {
                    mp4 = mp2;
                } else {
                    mp4 = mp2;
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    }
                    mp5 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                    bVar = b.a;
                    InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f);
                    qw1 = RW1.a;
                    InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(enumC2550Yn0.P, j2, a.b(interfaceC3170bi1L, j, qw1), qw1);
                    interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
                    i6 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
                    Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ, mp4, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                    }
                    Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                    ZA2 za2H = AbstractC9564zb3.h(enumC2550Yn0.Q, c7639sQ);
                    j3 = C0247Cj0.a;
                    DA2.b(str, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2H, c7639sQ, i5 & 14, 3072, 57338);
                    c7639sQ.r(true);
                    c7639sQ.b0(1921768303);
                    if (enumC8689wK4 != null) {
                        if (enumC8689wK4 != EnumC8689wK1.ONLINE || enumC8689wK4 == EnumC8689wK1.PLAYING) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        c2527Yh2 = c2527Yh1;
                        InterfaceC3170bi1 interfaceC3170bi1B2 = bVar.b(c2527Yh2, C8289uq0.W);
                        float f2 = -AbstractC0039Aj0.X;
                        InterfaceC3170bi1 interfaceC3170bi1L2 = d.l(androidx.compose.foundation.layout.a.j(interfaceC3170bi1B2, f2, f2), AbstractC0039Aj0.V);
                        if (z3) {
                            j4 = C0247Cj0.A;
                        } else {
                            j4 = C0247Cj0.l;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1B3 = C4401gJ2.b(AbstractC0039Aj0.W, j3, a.b(interfaceC3170bi1L2, j4, qw1), qw1);
                        z2 = false;
                        AbstractC1837Rr.a(interfaceC3170bi1B3, c7639sQ, 0);
                    } else {
                        c2527Yh2 = c2527Yh1;
                        z2 = false;
                    }
                    c7639sQ.r(z2);
                    c7639sQ.r(true);
                    enumC8689wK5 = enumC8689wK4;
                    interfaceC3170bi2 = c2527Yh2;
                }
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                mp5 = C4962iQ.d;
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                bVar = b.a;
                InterfaceC3170bi1 interfaceC3170bi1L3 = d.l(c2527Yh1, f);
                qw1 = RW1.a;
                InterfaceC3170bi1 interfaceC3170bi1B4 = C4401gJ2.b(enumC2550Yn0.P, j2, a.b(interfaceC3170bi1L3, j, qw1), qw1);
                interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
                i6 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B4);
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
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ, mp4, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                ZA2 za2H2 = AbstractC9564zb3.h(enumC2550Yn0.Q, c7639sQ);
                j3 = C0247Cj0.a;
                DA2.b(str, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2H2, c7639sQ, i5 & 14, 3072, 57338);
                c7639sQ.r(true);
                c7639sQ.b0(1921768303);
                if (enumC8689wK4 != null) {
                    if (enumC8689wK4 != EnumC8689wK1.ONLINE) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    c2527Yh2 = c2527Yh1;
                    InterfaceC3170bi1 interfaceC3170bi1B5 = bVar.b(c2527Yh2, C8289uq0.W);
                    float f3 = -AbstractC0039Aj0.X;
                    InterfaceC3170bi1 interfaceC3170bi1L4 = d.l(androidx.compose.foundation.layout.a.j(interfaceC3170bi1B5, f3, f3), AbstractC0039Aj0.V);
                    if (z3) {
                        j4 = C0247Cj0.A;
                    } else {
                        j4 = C0247Cj0.l;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1B6 = C4401gJ2.b(AbstractC0039Aj0.W, j3, a.b(interfaceC3170bi1L4, j4, qw1), qw1);
                    z2 = false;
                    AbstractC1837Rr.a(interfaceC3170bi1B6, c7639sQ, 0);
                } else {
                    c2527Yh2 = c2527Yh1;
                    z2 = false;
                }
                c7639sQ.r(z2);
                c7639sQ.r(true);
                enumC8689wK5 = enumC8689wK4;
                interfaceC3170bi2 = c2527Yh2;
            } else {
                c7639sQ.V();
                enumC8689wK5 = enumC8689wK2;
                interfaceC3170bi2 = interfaceC3170bi1;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C2446Xn0(str, j, j2, enumC2550Yn0, interfaceC3170bi2, enumC8689wK5, i, i2);
            }
        }
        i7 = 221184 | i3;
        enumC8689wK2 = enumC8689wK1;
        if ((374491 & i7) == 74898) {
            c2527Yh1 = C2527Yh1.b;
            if (i8 != 0) {
                enumC8689wK3 = null;
            } else {
                enumC8689wK3 = enumC8689wK2;
            }
            f = enumC2550Yn0.O;
            InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC5673l42.a(d.l(c2527Yh1, f), C3169bi0.q0);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            i4 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A2);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            enumC8689wK4 = enumC8689wK3;
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            i5 = i7;
            if (c7639sQ.O) {
                mp4 = mp2;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                }
                mp5 = C4962iQ.d;
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                bVar = b.a;
                InterfaceC3170bi1 interfaceC3170bi1L5 = d.l(c2527Yh1, f);
                qw1 = RW1.a;
                InterfaceC3170bi1 interfaceC3170bi1B7 = C4401gJ2.b(enumC2550Yn0.P, j2, a.b(interfaceC3170bi1L5, j, qw1), qw1);
                interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
                i6 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B7);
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
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ, mp4, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                ZA2 za2H3 = AbstractC9564zb3.h(enumC2550Yn0.Q, c7639sQ);
                j3 = C0247Cj0.a;
                DA2.b(str, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2H3, c7639sQ, i5 & 14, 3072, 57338);
                c7639sQ.r(true);
                c7639sQ.b0(1921768303);
                if (enumC8689wK4 != null) {
                    if (enumC8689wK4 != EnumC8689wK1.ONLINE) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    c2527Yh2 = c2527Yh1;
                    InterfaceC3170bi1 interfaceC3170bi1B8 = bVar.b(c2527Yh2, C8289uq0.W);
                    float f4 = -AbstractC0039Aj0.X;
                    InterfaceC3170bi1 interfaceC3170bi1L6 = d.l(androidx.compose.foundation.layout.a.j(interfaceC3170bi1B8, f4, f4), AbstractC0039Aj0.V);
                    if (z3) {
                        j4 = C0247Cj0.A;
                    } else {
                        j4 = C0247Cj0.l;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1B9 = C4401gJ2.b(AbstractC0039Aj0.W, j3, a.b(interfaceC3170bi1L6, j4, qw1), qw1);
                    z2 = false;
                    AbstractC1837Rr.a(interfaceC3170bi1B9, c7639sQ, 0);
                } else {
                    c2527Yh2 = c2527Yh1;
                    z2 = false;
                }
                c7639sQ.r(z2);
                c7639sQ.r(true);
                enumC8689wK5 = enumC8689wK4;
                interfaceC3170bi2 = c2527Yh2;
            } else {
                mp4 = mp2;
            }
            AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            mp5 = C4962iQ.d;
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
            bVar = b.a;
            InterfaceC3170bi1 interfaceC3170bi1L7 = d.l(c2527Yh1, f);
            qw1 = RW1.a;
            InterfaceC3170bi1 interfaceC3170bi1B10 = C4401gJ2.b(enumC2550Yn0.P, j2, a.b(interfaceC3170bi1L7, j, qw1), qw1);
            interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
            i6 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B10);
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
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
            Ve3.g(c7639sQ, mp4, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            } else {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
            ZA2 za2H4 = AbstractC9564zb3.h(enumC2550Yn0.Q, c7639sQ);
            j3 = C0247Cj0.a;
            DA2.b(str, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2H4, c7639sQ, i5 & 14, 3072, 57338);
            c7639sQ.r(true);
            c7639sQ.b0(1921768303);
            if (enumC8689wK4 != null) {
                if (enumC8689wK4 != EnumC8689wK1.ONLINE) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                c2527Yh2 = c2527Yh1;
                InterfaceC3170bi1 interfaceC3170bi1B11 = bVar.b(c2527Yh2, C8289uq0.W);
                float f5 = -AbstractC0039Aj0.X;
                InterfaceC3170bi1 interfaceC3170bi1L8 = d.l(androidx.compose.foundation.layout.a.j(interfaceC3170bi1B11, f5, f5), AbstractC0039Aj0.V);
                if (z3) {
                    j4 = C0247Cj0.A;
                } else {
                    j4 = C0247Cj0.l;
                }
                InterfaceC3170bi1 interfaceC3170bi1B12 = C4401gJ2.b(AbstractC0039Aj0.W, j3, a.b(interfaceC3170bi1L8, j4, qw1), qw1);
                z2 = false;
                AbstractC1837Rr.a(interfaceC3170bi1B12, c7639sQ, 0);
            } else {
                c2527Yh2 = c2527Yh1;
                z2 = false;
            }
            c7639sQ.r(z2);
            c7639sQ.r(true);
            enumC8689wK5 = enumC8689wK4;
            interfaceC3170bi2 = c2527Yh2;
        } else {
            c2527Yh1 = C2527Yh1.b;
            if (i8 != 0) {
                enumC8689wK3 = null;
            } else {
                enumC8689wK3 = enumC8689wK2;
            }
            f = enumC2550Yn0.O;
            InterfaceC3170bi1 interfaceC3170bi1A3 = AbstractC5673l42.a(d.l(c2527Yh1, f), C3169bi0.q0);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            i4 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A3);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            enumC8689wK4 = enumC8689wK3;
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            i5 = i7;
            if (c7639sQ.O) {
                mp4 = mp2;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                }
                mp5 = C4962iQ.d;
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                bVar = b.a;
                InterfaceC3170bi1 interfaceC3170bi1L9 = d.l(c2527Yh1, f);
                qw1 = RW1.a;
                InterfaceC3170bi1 interfaceC3170bi1B13 = C4401gJ2.b(enumC2550Yn0.P, j2, a.b(interfaceC3170bi1L9, j, qw1), qw1);
                interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
                i6 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B13);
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
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ, mp4, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                ZA2 za2H5 = AbstractC9564zb3.h(enumC2550Yn0.Q, c7639sQ);
                j3 = C0247Cj0.a;
                DA2.b(str, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2H5, c7639sQ, i5 & 14, 3072, 57338);
                c7639sQ.r(true);
                c7639sQ.b0(1921768303);
                if (enumC8689wK4 != null) {
                    if (enumC8689wK4 != EnumC8689wK1.ONLINE) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    c2527Yh2 = c2527Yh1;
                    InterfaceC3170bi1 interfaceC3170bi1B14 = bVar.b(c2527Yh2, C8289uq0.W);
                    float f6 = -AbstractC0039Aj0.X;
                    InterfaceC3170bi1 interfaceC3170bi1L10 = d.l(androidx.compose.foundation.layout.a.j(interfaceC3170bi1B14, f6, f6), AbstractC0039Aj0.V);
                    if (z3) {
                        j4 = C0247Cj0.A;
                    } else {
                        j4 = C0247Cj0.l;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1B15 = C4401gJ2.b(AbstractC0039Aj0.W, j3, a.b(interfaceC3170bi1L10, j4, qw1), qw1);
                    z2 = false;
                    AbstractC1837Rr.a(interfaceC3170bi1B15, c7639sQ, 0);
                } else {
                    c2527Yh2 = c2527Yh1;
                    z2 = false;
                }
                c7639sQ.r(z2);
                c7639sQ.r(true);
                enumC8689wK5 = enumC8689wK4;
                interfaceC3170bi2 = c2527Yh2;
            } else {
                mp4 = mp2;
            }
            AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            mp5 = C4962iQ.d;
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
            bVar = b.a;
            InterfaceC3170bi1 interfaceC3170bi1L11 = d.l(c2527Yh1, f);
            qw1 = RW1.a;
            InterfaceC3170bi1 interfaceC3170bi1B16 = C4401gJ2.b(enumC2550Yn0.P, j2, a.b(interfaceC3170bi1L11, j, qw1), qw1);
            interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
            i6 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B16);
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
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
            Ve3.g(c7639sQ, mp4, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            } else {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
            ZA2 za2H6 = AbstractC9564zb3.h(enumC2550Yn0.Q, c7639sQ);
            j3 = C0247Cj0.a;
            DA2.b(str, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2H6, c7639sQ, i5 & 14, 3072, 57338);
            c7639sQ.r(true);
            c7639sQ.b0(1921768303);
            if (enumC8689wK4 != null) {
                if (enumC8689wK4 != EnumC8689wK1.ONLINE) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                c2527Yh2 = c2527Yh1;
                InterfaceC3170bi1 interfaceC3170bi1B17 = bVar.b(c2527Yh2, C8289uq0.W);
                float f7 = -AbstractC0039Aj0.X;
                InterfaceC3170bi1 interfaceC3170bi1L12 = d.l(androidx.compose.foundation.layout.a.j(interfaceC3170bi1B17, f7, f7), AbstractC0039Aj0.V);
                if (z3) {
                    j4 = C0247Cj0.A;
                } else {
                    j4 = C0247Cj0.l;
                }
                InterfaceC3170bi1 interfaceC3170bi1B18 = C4401gJ2.b(AbstractC0039Aj0.W, j3, a.b(interfaceC3170bi1L12, j4, qw1), qw1);
                z2 = false;
                AbstractC1837Rr.a(interfaceC3170bi1B18, c7639sQ, 0);
            } else {
                c2527Yh2 = c2527Yh1;
                z2 = false;
            }
            c7639sQ.r(z2);
            c7639sQ.r(true);
            enumC8689wK5 = enumC8689wK4;
            interfaceC3170bi2 = c2527Yh2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2446Xn0(str, j, j2, enumC2550Yn0, interfaceC3170bi2, enumC8689wK5, i, i2);
        }
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public static final long c(EnumC8689wK1 enumC8689wK1) {
        if (enumC8689wK1 == EnumC8689wK1.ONLINE || enumC8689wK1 == EnumC8689wK1.PLAYING) {
            List list = C0247Cj0.H;
            return C0247Cj0.A;
        }
        List list2 = C0247Cj0.H;
        return C0247Cj0.h;
    }

    public static String d(int i) {
        if (b(i, 0)) {
            return "Clamp";
        }
        if (b(i, 1)) {
            return "Repeated";
        }
        if (b(i, 2)) {
            return "Mirror";
        }
        return b(i, 3) ? "Decal" : "Unknown";
    }
}
