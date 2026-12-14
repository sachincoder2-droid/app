package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Set;

/* JADX INFO: renamed from: h83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4624h83 {
    public static C6986pz0 a;

    /* JADX WARN: Code duplicated, block: B:100:0x0180  */
    /* JADX WARN: Code duplicated, block: B:103:0x0193  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:114:0x01db  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:124:0x0224  */
    /* JADX WARN: Code duplicated, block: B:128:0x0272  */
    /* JADX WARN: Code duplicated, block: B:130:0x0287  */
    /* JADX WARN: Code duplicated, block: B:132:0x028c  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:86:0x0104  */
    /* JADX WARN: Code duplicated, block: B:87:0x0106  */
    /* JADX WARN: Code duplicated, block: B:90:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:97:0x0175  */
    /* JADX WARN: Code duplicated, block: B:99:0x017c  */
    public static final void a(String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, C6986pz0 c6986pz0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        boolean z5;
        long jB;
        long jB2;
        boolean z6;
        long j;
        float f;
        float f2;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objQ;
        boolean z10;
        float f3;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i7;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        boolean z11;
        MP mp;
        MP mp2;
        MP mp3;
        MP mp4;
        C2527Yh1 c2527Yh1;
        boolean z12;
        C3118bX1 c3118bX1B;
        int i8;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        boolean z13;
        boolean z14;
        boolean z15;
        long j2;
        BO1 bo1V;
        int i9;
        c7639sQ.d0(1023723951);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i10 = i2 & 8;
        if (i10 == 0) {
            if ((i & 7168) == 0) {
                z3 = z;
                i3 |= c7639sQ.h(z3) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 57344) == 0) {
                    z4 = z2;
                    if (c7639sQ.h(z4)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((458752 & i) == 0) {
                    if (c7639sQ.g(c6986pz0)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                i6 = i3;
                if ((374491 & i6) == 74898 || !c7639sQ.F()) {
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    QW1 qw1A = RW1.a();
                    if (z5) {
                        jB = C8427vM.b(0.65f, AbstractC7766st1.c);
                    } else {
                        jB = AbstractC7766st1.m;
                    }
                    if (z5) {
                        jB2 = C8427vM.b(0.12f, AbstractC7766st1.c);
                    } else {
                        jB2 = AbstractC7766st1.l;
                    }
                    z6 = z3;
                    j = AbstractC7766st1.c;
                    float f4 = AbstractC7231qt1.a;
                    if (z5) {
                        f = AbstractC7231qt1.c;
                    } else {
                        f = AbstractC7231qt1.d;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1H = d.h(interfaceC3170bi1, f, 0.0f, 2);
                    if (z6) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.38f;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1A = O93.a(interfaceC3170bi1H, f2);
                    c7639sQ.b0(548785116);
                    if ((57344 & i6) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if ((i6 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z7;
                    objQ = c7639sQ.Q();
                    if (!z9 || objQ == C6300nQ.a) {
                        z10 = z6;
                        objQ = new C3482ct1(j, z5, z10);
                        c7639sQ.l0(objQ);
                    } else {
                        z10 = z6;
                    }
                    c7639sQ.r(false);
                    f3 = 10;
                    InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(C4401gJ2.b(1, jB, androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1A, (InterfaceC0139Bi0) objQ), qw1A), jB2, AbstractC5416k63.a), qw1A), z10, null, new C6058mW1(0), interfaceC0035Ai0, 2), AbstractC7231qt1.e, f3);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    i7 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    z11 = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z11) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                    }
                    mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C6648oi c6648oi = AbstractC8255ui.e;
                    c2527Yh1 = C2527Yh1.b;
                    z12 = z10;
                    c3118bX1B = AbstractC2850aX1.b(c6648oi, c1309Mp, c7639sQ, 54);
                    i8 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                    if (!z11) {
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                        AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    c7639sQ.b0(2141883099);
                    if (c6986pz0 != null) {
                        if (z5) {
                            j2 = AbstractC7766st1.d;
                        } else {
                            j2 = AbstractC7766st1.i;
                        }
                        z13 = false;
                        AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 18), j2, c7639sQ, ((i6 >> 15) & 14) | 432, 0);
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
                    } else {
                        z13 = false;
                    }
                    c7639sQ.r(z13);
                    DA2.b(str, null, AbstractC7766st1.f, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC7766st1.v, c7639sQ, (i6 & 14) | 384, 1572864, 65018);
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    z14 = z5;
                    z15 = z12;
                } else {
                    c7639sQ.V();
                    z15 = z3;
                    z14 = z4;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C9353yo0(str, interfaceC0035Ai0, interfaceC3170bi1, z15, z14, c6986pz0, i, i2);
                }
            }
            i3 |= 24576;
            z4 = z2;
            if ((458752 & i) == 0) {
                if (c7639sQ.g(c6986pz0)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            i6 = i3;
            if ((374491 & i6) == 74898) {
                if (i10 != 0) {
                    z3 = true;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                QW1 qw1A2 = RW1.a();
                if (z5) {
                    jB = C8427vM.b(0.65f, AbstractC7766st1.c);
                } else {
                    jB = AbstractC7766st1.m;
                }
                if (z5) {
                    jB2 = C8427vM.b(0.12f, AbstractC7766st1.c);
                } else {
                    jB2 = AbstractC7766st1.l;
                }
                z6 = z3;
                j = AbstractC7766st1.c;
                float f5 = AbstractC7231qt1.a;
                if (z5) {
                    f = AbstractC7231qt1.c;
                } else {
                    f = AbstractC7231qt1.d;
                }
                InterfaceC3170bi1 interfaceC3170bi1H2 = d.h(interfaceC3170bi1, f, 0.0f, 2);
                if (z6) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.38f;
                }
                InterfaceC3170bi1 interfaceC3170bi1A2 = O93.a(interfaceC3170bi1H2, f2);
                c7639sQ.b0(548785116);
                if ((57344 & i6) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((i6 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z8 | z7;
                objQ = c7639sQ.Q();
                if (z9) {
                    z10 = z6;
                    objQ = new C3482ct1(j, z5, z10);
                    c7639sQ.l0(objQ);
                } else {
                    z10 = z6;
                    objQ = new C3482ct1(j, z5, z10);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                f3 = 10;
                InterfaceC3170bi1 interfaceC3170bi1N2 = a.n(androidx.compose.foundation.a.e(C4401gJ2.b(1, jB, androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1A2, (InterfaceC0139Bi0) objQ), qw1A2), jB2, AbstractC5416k63.a), qw1A2), z10, null, new C6058mW1(0), interfaceC0035Ai0, 2), AbstractC7231qt1.e, f3);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N2);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z11 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z11) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                C1309Mp c1309Mp2 = C8289uq0.Y;
                C6648oi c6648oi2 = AbstractC8255ui.e;
                c2527Yh1 = C2527Yh1.b;
                z12 = z10;
                c3118bX1B = AbstractC2850aX1.b(c6648oi2, c1309Mp2, c7639sQ, 54);
                i8 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z11) {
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                c7639sQ.b0(2141883099);
                if (c6986pz0 != null) {
                    if (z5) {
                        j2 = AbstractC7766st1.d;
                    } else {
                        j2 = AbstractC7766st1.i;
                    }
                    z13 = false;
                    AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 18), j2, c7639sQ, ((i6 >> 15) & 14) | 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
                } else {
                    z13 = false;
                }
                c7639sQ.r(z13);
                DA2.b(str, null, AbstractC7766st1.f, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC7766st1.v, c7639sQ, (i6 & 14) | 384, 1572864, 65018);
                c7639sQ.r(true);
                c7639sQ.r(true);
                z14 = z5;
                z15 = z12;
            } else {
                if (i10 != 0) {
                    z3 = true;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                QW1 qw1A3 = RW1.a();
                if (z5) {
                    jB = C8427vM.b(0.65f, AbstractC7766st1.c);
                } else {
                    jB = AbstractC7766st1.m;
                }
                if (z5) {
                    jB2 = C8427vM.b(0.12f, AbstractC7766st1.c);
                } else {
                    jB2 = AbstractC7766st1.l;
                }
                z6 = z3;
                j = AbstractC7766st1.c;
                float f6 = AbstractC7231qt1.a;
                if (z5) {
                    f = AbstractC7231qt1.c;
                } else {
                    f = AbstractC7231qt1.d;
                }
                InterfaceC3170bi1 interfaceC3170bi1H3 = d.h(interfaceC3170bi1, f, 0.0f, 2);
                if (z6) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.38f;
                }
                InterfaceC3170bi1 interfaceC3170bi1A3 = O93.a(interfaceC3170bi1H3, f2);
                c7639sQ.b0(548785116);
                if ((57344 & i6) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((i6 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z8 | z7;
                objQ = c7639sQ.Q();
                if (z9) {
                    z10 = z6;
                    objQ = new C3482ct1(j, z5, z10);
                    c7639sQ.l0(objQ);
                } else {
                    z10 = z6;
                    objQ = new C3482ct1(j, z5, z10);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                f3 = 10;
                InterfaceC3170bi1 interfaceC3170bi1N3 = a.n(androidx.compose.foundation.a.e(C4401gJ2.b(1, jB, androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1A3, (InterfaceC0139Bi0) objQ), qw1A3), jB2, AbstractC5416k63.a), qw1A3), z10, null, new C6058mW1(0), interfaceC0035Ai0, 2), AbstractC7231qt1.e, f3);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N3);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z11 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z11) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                C1309Mp c1309Mp3 = C8289uq0.Y;
                C6648oi c6648oi3 = AbstractC8255ui.e;
                c2527Yh1 = C2527Yh1.b;
                z12 = z10;
                c3118bX1B = AbstractC2850aX1.b(c6648oi3, c1309Mp3, c7639sQ, 54);
                i8 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z11) {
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                c7639sQ.b0(2141883099);
                if (c6986pz0 != null) {
                    if (z5) {
                        j2 = AbstractC7766st1.d;
                    } else {
                        j2 = AbstractC7766st1.i;
                    }
                    z13 = false;
                    AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 18), j2, c7639sQ, ((i6 >> 15) & 14) | 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
                } else {
                    z13 = false;
                }
                c7639sQ.r(z13);
                DA2.b(str, null, AbstractC7766st1.f, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC7766st1.v, c7639sQ, (i6 & 14) | 384, 1572864, 65018);
                c7639sQ.r(true);
                c7639sQ.r(true);
                z14 = z5;
                z15 = z12;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9353yo0(str, interfaceC0035Ai0, interfaceC3170bi1, z15, z14, c6986pz0, i, i2);
            }
        }
        i3 |= 3072;
        z3 = z;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 57344) == 0) {
                z4 = z2;
                if (c7639sQ.h(z4)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((458752 & i) == 0) {
                if (c7639sQ.g(c6986pz0)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            i6 = i3;
            if ((374491 & i6) == 74898) {
                if (i10 != 0) {
                    z3 = true;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                QW1 qw1A4 = RW1.a();
                if (z5) {
                    jB = C8427vM.b(0.65f, AbstractC7766st1.c);
                } else {
                    jB = AbstractC7766st1.m;
                }
                if (z5) {
                    jB2 = C8427vM.b(0.12f, AbstractC7766st1.c);
                } else {
                    jB2 = AbstractC7766st1.l;
                }
                z6 = z3;
                j = AbstractC7766st1.c;
                float f7 = AbstractC7231qt1.a;
                if (z5) {
                    f = AbstractC7231qt1.c;
                } else {
                    f = AbstractC7231qt1.d;
                }
                InterfaceC3170bi1 interfaceC3170bi1H4 = d.h(interfaceC3170bi1, f, 0.0f, 2);
                if (z6) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.38f;
                }
                InterfaceC3170bi1 interfaceC3170bi1A4 = O93.a(interfaceC3170bi1H4, f2);
                c7639sQ.b0(548785116);
                if ((57344 & i6) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((i6 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z8 | z7;
                objQ = c7639sQ.Q();
                if (z9) {
                    z10 = z6;
                    objQ = new C3482ct1(j, z5, z10);
                    c7639sQ.l0(objQ);
                } else {
                    z10 = z6;
                    objQ = new C3482ct1(j, z5, z10);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                f3 = 10;
                InterfaceC3170bi1 interfaceC3170bi1N4 = a.n(androidx.compose.foundation.a.e(C4401gJ2.b(1, jB, androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1A4, (InterfaceC0139Bi0) objQ), qw1A4), jB2, AbstractC5416k63.a), qw1A4), z10, null, new C6058mW1(0), interfaceC0035Ai0, 2), AbstractC7231qt1.e, f3);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N4);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z11 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z11) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                C1309Mp c1309Mp4 = C8289uq0.Y;
                C6648oi c6648oi4 = AbstractC8255ui.e;
                c2527Yh1 = C2527Yh1.b;
                z12 = z10;
                c3118bX1B = AbstractC2850aX1.b(c6648oi4, c1309Mp4, c7639sQ, 54);
                i8 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z11) {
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                c7639sQ.b0(2141883099);
                if (c6986pz0 != null) {
                    if (z5) {
                        j2 = AbstractC7766st1.d;
                    } else {
                        j2 = AbstractC7766st1.i;
                    }
                    z13 = false;
                    AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 18), j2, c7639sQ, ((i6 >> 15) & 14) | 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
                } else {
                    z13 = false;
                }
                c7639sQ.r(z13);
                DA2.b(str, null, AbstractC7766st1.f, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC7766st1.v, c7639sQ, (i6 & 14) | 384, 1572864, 65018);
                c7639sQ.r(true);
                c7639sQ.r(true);
                z14 = z5;
                z15 = z12;
            } else {
                if (i10 != 0) {
                    z3 = true;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                QW1 qw1A5 = RW1.a();
                if (z5) {
                    jB = C8427vM.b(0.65f, AbstractC7766st1.c);
                } else {
                    jB = AbstractC7766st1.m;
                }
                if (z5) {
                    jB2 = C8427vM.b(0.12f, AbstractC7766st1.c);
                } else {
                    jB2 = AbstractC7766st1.l;
                }
                z6 = z3;
                j = AbstractC7766st1.c;
                float f8 = AbstractC7231qt1.a;
                if (z5) {
                    f = AbstractC7231qt1.c;
                } else {
                    f = AbstractC7231qt1.d;
                }
                InterfaceC3170bi1 interfaceC3170bi1H5 = d.h(interfaceC3170bi1, f, 0.0f, 2);
                if (z6) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.38f;
                }
                InterfaceC3170bi1 interfaceC3170bi1A5 = O93.a(interfaceC3170bi1H5, f2);
                c7639sQ.b0(548785116);
                if ((57344 & i6) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((i6 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z8 | z7;
                objQ = c7639sQ.Q();
                if (z9) {
                    z10 = z6;
                    objQ = new C3482ct1(j, z5, z10);
                    c7639sQ.l0(objQ);
                } else {
                    z10 = z6;
                    objQ = new C3482ct1(j, z5, z10);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                f3 = 10;
                InterfaceC3170bi1 interfaceC3170bi1N5 = a.n(androidx.compose.foundation.a.e(C4401gJ2.b(1, jB, androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1A5, (InterfaceC0139Bi0) objQ), qw1A5), jB2, AbstractC5416k63.a), qw1A5), z10, null, new C6058mW1(0), interfaceC0035Ai0, 2), AbstractC7231qt1.e, f3);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N5);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z11 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z11) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                C1309Mp c1309Mp5 = C8289uq0.Y;
                C6648oi c6648oi5 = AbstractC8255ui.e;
                c2527Yh1 = C2527Yh1.b;
                z12 = z10;
                c3118bX1B = AbstractC2850aX1.b(c6648oi5, c1309Mp5, c7639sQ, 54);
                i8 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z11) {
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                c7639sQ.b0(2141883099);
                if (c6986pz0 != null) {
                    if (z5) {
                        j2 = AbstractC7766st1.d;
                    } else {
                        j2 = AbstractC7766st1.i;
                    }
                    z13 = false;
                    AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 18), j2, c7639sQ, ((i6 >> 15) & 14) | 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
                } else {
                    z13 = false;
                }
                c7639sQ.r(z13);
                DA2.b(str, null, AbstractC7766st1.f, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC7766st1.v, c7639sQ, (i6 & 14) | 384, 1572864, 65018);
                c7639sQ.r(true);
                c7639sQ.r(true);
                z14 = z5;
                z15 = z12;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9353yo0(str, interfaceC0035Ai0, interfaceC3170bi1, z15, z14, c6986pz0, i, i2);
            }
        }
        i3 |= 24576;
        z4 = z2;
        if ((458752 & i) == 0) {
            if (c7639sQ.g(c6986pz0)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i3 |= i9;
        }
        i6 = i3;
        if ((374491 & i6) == 74898) {
            if (i10 != 0) {
                z3 = true;
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            QW1 qw1A6 = RW1.a();
            if (z5) {
                jB = C8427vM.b(0.65f, AbstractC7766st1.c);
            } else {
                jB = AbstractC7766st1.m;
            }
            if (z5) {
                jB2 = C8427vM.b(0.12f, AbstractC7766st1.c);
            } else {
                jB2 = AbstractC7766st1.l;
            }
            z6 = z3;
            j = AbstractC7766st1.c;
            float f9 = AbstractC7231qt1.a;
            if (z5) {
                f = AbstractC7231qt1.c;
            } else {
                f = AbstractC7231qt1.d;
            }
            InterfaceC3170bi1 interfaceC3170bi1H6 = d.h(interfaceC3170bi1, f, 0.0f, 2);
            if (z6) {
                f2 = 1.0f;
            } else {
                f2 = 0.38f;
            }
            InterfaceC3170bi1 interfaceC3170bi1A6 = O93.a(interfaceC3170bi1H6, f2);
            c7639sQ.b0(548785116);
            if ((57344 & i6) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            if ((i6 & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z8 | z7;
            objQ = c7639sQ.Q();
            if (z9) {
                z10 = z6;
                objQ = new C3482ct1(j, z5, z10);
                c7639sQ.l0(objQ);
            } else {
                z10 = z6;
                objQ = new C3482ct1(j, z5, z10);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            f3 = 10;
            InterfaceC3170bi1 interfaceC3170bi1N6 = a.n(androidx.compose.foundation.a.e(C4401gJ2.b(1, jB, androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1A6, (InterfaceC0139Bi0) objQ), qw1A6), jB2, AbstractC5416k63.a), qw1A6), z10, null, new C6058mW1(0), interfaceC0035Ai0, 2), AbstractC7231qt1.e, f3);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N6);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z11 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z11) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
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
            if (c7639sQ.O) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
            }
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            C1309Mp c1309Mp6 = C8289uq0.Y;
            C6648oi c6648oi6 = AbstractC8255ui.e;
            c2527Yh1 = C2527Yh1.b;
            z12 = z10;
            c3118bX1B = AbstractC2850aX1.b(c6648oi6, c1309Mp6, c7639sQ, 54);
            i8 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (!z11) {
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
            if (c7639sQ.O) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
            } else {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            c7639sQ.b0(2141883099);
            if (c6986pz0 != null) {
                if (z5) {
                    j2 = AbstractC7766st1.d;
                } else {
                    j2 = AbstractC7766st1.i;
                }
                z13 = false;
                AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 18), j2, c7639sQ, ((i6 >> 15) & 14) | 432, 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
            } else {
                z13 = false;
            }
            c7639sQ.r(z13);
            DA2.b(str, null, AbstractC7766st1.f, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC7766st1.v, c7639sQ, (i6 & 14) | 384, 1572864, 65018);
            c7639sQ.r(true);
            c7639sQ.r(true);
            z14 = z5;
            z15 = z12;
        } else {
            if (i10 != 0) {
                z3 = true;
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            QW1 qw1A7 = RW1.a();
            if (z5) {
                jB = C8427vM.b(0.65f, AbstractC7766st1.c);
            } else {
                jB = AbstractC7766st1.m;
            }
            if (z5) {
                jB2 = C8427vM.b(0.12f, AbstractC7766st1.c);
            } else {
                jB2 = AbstractC7766st1.l;
            }
            z6 = z3;
            j = AbstractC7766st1.c;
            float f10 = AbstractC7231qt1.a;
            if (z5) {
                f = AbstractC7231qt1.c;
            } else {
                f = AbstractC7231qt1.d;
            }
            InterfaceC3170bi1 interfaceC3170bi1H7 = d.h(interfaceC3170bi1, f, 0.0f, 2);
            if (z6) {
                f2 = 1.0f;
            } else {
                f2 = 0.38f;
            }
            InterfaceC3170bi1 interfaceC3170bi1A7 = O93.a(interfaceC3170bi1H7, f2);
            c7639sQ.b0(548785116);
            if ((57344 & i6) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            if ((i6 & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z8 | z7;
            objQ = c7639sQ.Q();
            if (z9) {
                z10 = z6;
                objQ = new C3482ct1(j, z5, z10);
                c7639sQ.l0(objQ);
            } else {
                z10 = z6;
                objQ = new C3482ct1(j, z5, z10);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            f3 = 10;
            InterfaceC3170bi1 interfaceC3170bi1N7 = a.n(androidx.compose.foundation.a.e(C4401gJ2.b(1, jB, androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1A7, (InterfaceC0139Bi0) objQ), qw1A7), jB2, AbstractC5416k63.a), qw1A7), z10, null, new C6058mW1(0), interfaceC0035Ai0, 2), AbstractC7231qt1.e, f3);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N7);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z11 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z11) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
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
            if (c7639sQ.O) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
            }
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            C1309Mp c1309Mp7 = C8289uq0.Y;
            C6648oi c6648oi7 = AbstractC8255ui.e;
            c2527Yh1 = C2527Yh1.b;
            z12 = z10;
            c3118bX1B = AbstractC2850aX1.b(c6648oi7, c1309Mp7, c7639sQ, 54);
            i8 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (!z11) {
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
            if (c7639sQ.O) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
            } else {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            c7639sQ.b0(2141883099);
            if (c6986pz0 != null) {
                if (z5) {
                    j2 = AbstractC7766st1.d;
                } else {
                    j2 = AbstractC7766st1.i;
                }
                z13 = false;
                AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 18), j2, c7639sQ, ((i6 >> 15) & 14) | 432, 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
            } else {
                z13 = false;
            }
            c7639sQ.r(z13);
            DA2.b(str, null, AbstractC7766st1.f, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC7766st1.v, c7639sQ, (i6 & 14) | 384, 1572864, 65018);
            c7639sQ.r(true);
            c7639sQ.r(true);
            z14 = z5;
            z15 = z12;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9353yo0(str, interfaceC0035Ai0, interfaceC3170bi1, z15, z14, c6986pz0, i, i2);
        }
    }

    public static final void b(int i, int i2, C7639sQ c7639sQ, InterfaceC3170bi1 interfaceC3170bi1, String str) {
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(223528663);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.g(str) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i4 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 12;
            InterfaceC3170bi1 interfaceC3170bi1Q = a.q(c2527Yh1, 0.0f, 0.0f, 0.0f, f, 7);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 48);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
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
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, AbstractC7231qt1.f);
            QW1 qw1 = RW1.a;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1L, qw1);
            long j = AbstractC7766st1.e;
            InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(1, C8427vM.b(0.6f, j), androidx.compose.foundation.a.b(interfaceC3170bi1A, C8427vM.b(0.07f, j), AbstractC5416k63.a), qw1);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i6 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            DA2.b(String.valueOf(i), null, j, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC7766st1.w, c7639sQ, 384, 1572864, 65018);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            DA2.b(str, a.q(c2527Yh1, 0.0f, 2, 0.0f, 0.0f, 13), C8427vM.b(0.92f, AbstractC7766st1.f), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC7766st1.s, c7639sQ, ((i4 >> 3) & 14) | 432, 1572864, 65528);
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7210qo0(i, i2, interfaceC3170bi2, str);
        }
    }

    public static final void c(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-997102896);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC3760dw0.a(AbstractC6726p03.n(), AbstractC5952m63.i(R.string.shell_setup_allowed, c7639sQ), d.l(C2527Yh1.b, 22), AbstractC7766st1.e, c7639sQ, 3456, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 6);
        }
    }

    public static final void d(String str, C7081qK0 c7081qK0, String str2, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, String str3, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-1615582032);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c7081qK0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.g(str3) ? 131072 : 65536;
        }
        int i3 = i2 | 1572864;
        if ((2995931 & i3) == 599186 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            c7639sQ.b0(1176802947);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            C1703Qj1 c1703Qj1 = (C1703Qj1) objQ;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1I = G83.i(c1703Qj1, c7639sQ, 6);
            ZA2 za2B = ZA2.b(AbstractC7766st1.x, AbstractC7766st1.f, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            C0453Ei2 c0453Ei2 = new C0453Ei2(AbstractC7766st1.e);
            AbstractC7213qp.a(str, c7081qK0, d.d(c2527Yh1, 1.0f), false, false, za2B, new C9476zG0(0, null, 7, 0, 123), null, true, 0, 0, z ? Rg3.e0 : new C0412Dy1(), null, c1703Qj1, c0453Ei2, ZF2.m(1802876090, c7639sQ, new C6780pC(str3, interfaceC0035Ai0, str, str2, z, interfaceC6123mk1I)), c7639sQ, 102236160 | (i3 & 14) | (i3 & 112), 224256, 5784);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7426rd(str, c7081qK0, str2, z, interfaceC0035Ai0, str3, interfaceC3170bi2, i);
        }
    }

    public static final void e(InterfaceC6289nN0 interfaceC6289nN0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1868327245);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(interfaceC6289nN0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean zI = ((i2 & 112) == 32) | c7639sQ.i(interfaceC6289nN0) | ((i2 & 896) == 256);
            Object objQ = c7639sQ.Q();
            if (zI || objQ == C6300nQ.a) {
                objQ = new A1(interfaceC6289nN0, interfaceC0139Bi0, interfaceC0035Ai0, 0);
                c7639sQ.l0(objQ);
            }
            A03.a(interfaceC6289nN0, (InterfaceC0139Bi0) objQ, c7639sQ);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) interfaceC6289nN0, (Object) interfaceC0139Bi0, (Object) interfaceC0035Ai0, i, 0);
        }
    }

    public static final void f(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(1076199852);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            QW1 qw1 = RW1.a;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, qw1);
            long j = AbstractC7766st1.k;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(C4401gJ2.b(1, C8427vM.b(0.55f, j), interfaceC3170bi1A, qw1), 10, 3);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i2 = c7639sQ.P;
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            DA2.b(AbstractC5952m63.i(R.string.shell_common_pending, c7639sQ), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC7766st1.u, c7639sQ, 384, 1572864, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 7);
        }
    }

    public static final void g(String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1619190212);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(AbstractC7183qh3.a(d.h(interfaceC3170bi1, AbstractC7231qt1.d, 0.0f, 2), RW1.a()), false, null, new C6058mW1(0), interfaceC0035Ai0, 3), 12, 6);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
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
            DA2.b(str, null, AbstractC7766st1.i, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC7766st1.u, c7639sQ, (i2 & 14) | 384, 1572864, 65018);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6138mo0(str, interfaceC0035Ai0, interfaceC3170bi1, i, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x039c  */
    /* JADX WARN: Code duplicated, block: B:106:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:108:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:114:0x041d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0422  */
    /* JADX WARN: Code duplicated, block: B:118:0x042e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0184  */
    /* JADX WARN: Code duplicated, block: B:55:0x018b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0191  */
    /* JADX WARN: Code duplicated, block: B:62:0x01af  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:69:0x0216  */
    /* JADX WARN: Code duplicated, block: B:71:0x021d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0221  */
    /* JADX WARN: Code duplicated, block: B:77:0x023e  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:84:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:87:0x0320  */
    /* JADX WARN: Code duplicated, block: B:88:0x0325  */
    /* JADX WARN: Code duplicated, block: B:91:0x0349  */
    /* JADX WARN: Code duplicated, block: B:93:0x036b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0372  */
    /* JADX WARN: Code duplicated, block: B:97:0x037a  */
    public static final void h(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        MP mp;
        MP mp2;
        MP mp3;
        float f;
        C3118bX1 c3118bX1B;
        int i3;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        MP mp4;
        MM mmA;
        int i4;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        boolean z2;
        int i5;
        C6986pz0 c6986pz0G;
        boolean z3;
        InterfaceC3170bi1 interfaceC3170bi2;
        MM mmA2;
        int i6;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        c7639sQ.d0(-1445096852);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i7 = i2 | 3072;
        if ((i7 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f2 = 18;
            QW1 qw1B = RW1.b(f2);
            c7639sQ.b0(-62342415);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = new C0490Es();
                c7639sQ.l0(objQ);
            }
            C0490Es c0490Es = (C0490Es) objQ;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C3749dt1(z, c0490Es, null), Boolean.valueOf(z));
            float f3 = 10;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(a.q(d.d(androidx.compose.foundation.relocation.a.a(c2527Yh1, c0490Es), 1.0f), 0.0f, 0.0f, 0.0f, f3, 7), qw1B);
            long j = AbstractC7766st1.e;
            InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(1, C8427vM.b(z ? 0.45f : 0.25f, j), androidx.compose.foundation.a.b(interfaceC3170bi1A, C8427vM.b(0.05f, j), AbstractC5416k63.a), qw1B);
            C6536oI c6536oI = AbstractC8255ui.c;
            C1206Lp c1206Lp = C8289uq0.a0;
            MM mmA3 = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
            int i8 = c7639sQ.P;
            AB1 ab1N4 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z4 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp5 = C4962iQ.f;
            Ve3.g(c7639sQ, mp5, mmA3);
            MP mp6 = C4962iQ.e;
            Ve3.g(c7639sQ, mp6, ab1N4);
            MP mp7 = C4962iQ.g;
            if (c7639sQ.O) {
                mp = mp6;
            } else {
                mp = mp6;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                }
                mp2 = C4962iQ.d;
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C4);
                mp3 = mp;
                f = 14;
                InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(d.h(d.d(c2527Yh1, 1.0f), 48, 0.0f, 2), false, null, new C6058mW1(0), interfaceC0035Ai0, 3), f, f3);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i3 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                if (z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp5, c3118bX1B);
                Ve3.g(c7639sQ, mp3, ab1N);
                if (c7639sQ.O && AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                    mp4 = mp7;
                } else {
                    mp4 = mp7;
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp4);
                }
                Ve3.g(c7639sQ, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01bc: INVOKE (r48v0 'c7639sQ' sQ), (r31v0 ?? I:??[OBJECT, ARRAY]), (r4v7 'interfaceC3170bi1C' bi1) STATIC call: Ve3.g(sQ, Fi0, java.lang.Object):void A[MD:(sQ, Fi0, java.lang.Object):void (m)] in method: h83.h(boolean, Ai0, Ai0, bi1, sQ, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r31v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 1080
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC4624h83.h(boolean, Ai0, Ai0, bi1, sQ, int):void");
            }

            public static final void i(int i, C7639sQ c7639sQ, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z) {
                int i2;
                c7639sQ.d0(1546709292);
                if ((i & 14) == 0) {
                    i2 = (c7639sQ.h(z) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 112) == 0) {
                    i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
                }
                if ((i & 896) == 0) {
                    i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                }
                if ((i2 & 731) == 146 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strI = AbstractC5952m63.i(z ? R.string.shell_intro_unmute : R.string.shell_intro_mute, c7639sQ);
                    InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(AbstractC7183qh3.a(d.l(interfaceC3170bi1, AbstractC7231qt1.h), RW1.a), false, strI, new C6058mW1(0), interfaceC0035Ai0, 1);
                    c7639sQ.b0(1640518960);
                    boolean zG = c7639sQ.g(strI);
                    Object objQ = c7639sQ.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new BY0(strI, 10);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1E, false, (InterfaceC0139Bi0) objQ);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i3 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
                    InterfaceC5228jQ.g.getClass();
                    InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai1);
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
                    AbstractC3760dw0.a(z ? AbstractC6726p03.p0() : AbstractC6726p03.q0(), null, d.l(C2527Yh1.b, AbstractC7231qt1.i), z ? AbstractC7766st1.i : AbstractC7766st1.d, c7639sQ, 432, 0);
                    c7639sQ.r(true);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C6886pc(z, interfaceC0035Ai0, interfaceC3170bi1, i);
                }
            }

            public static final void j(String str, EnumC4533go1 enumC4533go1, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
                int i2;
                long j;
                InterfaceC3170bi1 interfaceC3170bi2;
                c7639sQ.d0(1587159156);
                if ((i & 14) == 0) {
                    i2 = i | (c7639sQ.g(str) ? 4 : 2);
                } else {
                    i2 = i;
                }
                if ((i & 112) == 0) {
                    i2 |= c7639sQ.g(enumC4533go1) ? 32 : 16;
                }
                int i3 = i2 | 384;
                if ((i3 & 731) == 146 && c7639sQ.F()) {
                    c7639sQ.V();
                    interfaceC3170bi2 = interfaceC3170bi1;
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    int iOrdinal = enumC4533go1.ordinal();
                    if (iOrdinal == 0) {
                        j = AbstractC7766st1.e;
                    } else if (iOrdinal == 1) {
                        j = AbstractC7766st1.j;
                    } else if (iOrdinal == 2) {
                        j = AbstractC7766st1.k;
                    } else {
                        if (iOrdinal != 3) {
                            throw new C6288nN();
                        }
                        j = AbstractC7766st1.d;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.d(c2527Yh1, 1.0f), RW1.b(14)), C8427vM.b(0.08f, j), AbstractC5416k63.a);
                    c7639sQ.b0(-142228040);
                    boolean zF = c7639sQ.f(j);
                    Object objQ = c7639sQ.Q();
                    if (zF || objQ == C6300nQ.a) {
                        objQ = new C1873Sa(12, j);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    float f = 10;
                    InterfaceC3170bi1 interfaceC3170bi1P = a.p(androidx.compose.ui.draw.a.a(interfaceC3170bi1B, (InterfaceC0139Bi0) objQ), 15, f, 12, f);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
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
                    DA2.b(str, null, AbstractC7766st1.f, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC7766st1.s, c7639sQ, (i3 & 14) | 384, 1572864, 65530);
                    c7639sQ.r(true);
                    interfaceC3170bi2 = c2527Yh1;
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7259r01(str, enumC4533go1, interfaceC3170bi2, i, 10);
                }
            }

            public static final void k(C6986pz0 c6986pz0, String str, String str2, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, JN jn, C7639sQ c7639sQ, int i) {
                int i2;
                C2527Yh1 c2527Yh1;
                InterfaceC3170bi1 interfaceC3170bi1E;
                c7639sQ.d0(-433504502);
                if ((i & 14) == 0) {
                    i2 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 112) == 0) {
                    i2 |= c7639sQ.g(str) ? 32 : 16;
                }
                if ((i & 896) == 0) {
                    i2 |= c7639sQ.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                }
                if ((i & 7168) == 0) {
                    i2 |= c7639sQ.h(z) ? 2048 : 1024;
                }
                if ((57344 & i) == 0) {
                    i2 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
                }
                if ((458752 & i) == 0) {
                    i2 |= c7639sQ.i(jn) ? 131072 : 65536;
                }
                if ((374491 & i2) == 74898 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    float f = 18;
                    QW1 qw1B = RW1.b(f);
                    long j = z ? AbstractC7766st1.e : AbstractC7766st1.d;
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(a.q(d.d(c2527Yh2, 1.0f), 0.0f, 0.0f, 0.0f, 10, 7), qw1B);
                    long j2 = AbstractC7766st1.l;
                    GD0 gd0 = AbstractC5416k63.a;
                    InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(1, z ? C8427vM.b(0.32f, AbstractC7766st1.e) : AbstractC7766st1.m, androidx.compose.foundation.a.b(interfaceC3170bi1A, j2, gd0), qw1B);
                    if (interfaceC0035Ai0 != null) {
                        c2527Yh1 = c2527Yh2;
                        interfaceC3170bi1E = androidx.compose.foundation.a.e(c2527Yh2, false, null, new C6058mW1(0), interfaceC0035Ai0, 3);
                    } else {
                        c2527Yh1 = c2527Yh2;
                        interfaceC3170bi1E = c2527Yh1;
                    }
                    float f2 = 12;
                    InterfaceC3170bi1 interfaceC3170bi1N = a.n(interfaceC3170bi1B.k(interfaceC3170bi1E), 14, f2);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    int i3 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
                    Ve3.g(c7639sQ, mp, c3118bX1B);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    C2527Yh1 c2527Yh3 = c2527Yh1;
                    InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.l(c2527Yh1, AbstractC7231qt1.g), RW1.a), C8427vM.b(0.12f, j), gd0);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i4 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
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
                    Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh3, f), j, c7639sQ, (i2 & 14) | 432, 0);
                    c7639sQ.r(true);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh3, f2));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    int i5 = c7639sQ.P;
                    AB1 ab1N3 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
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
                    Ve3.g(c7639sQ, mp, mmA);
                    Ve3.g(c7639sQ, mp2, ab1N3);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                    DA2.b(str, null, AbstractC7766st1.f, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC7766st1.t, c7639sQ, ((i2 >> 3) & 14) | 384, 1572864, 65530);
                    DA2.b(str2, null, AbstractC7766st1.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC7766st1.u, c7639sQ, ((i2 >> 6) & 14) | 384, 1572864, 65530);
                    c7639sQ.r(true);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh3, 8));
                    AbstractC1258Mc0.l((i2 >> 15) & 14, jn, c7639sQ, true);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0798Hr(c6986pz0, str, str2, z, interfaceC0035Ai0, jn, i);
                }
            }

            /* JADX WARN: Code duplicated, block: B:35:0x005c  */
            /* JADX WARN: Code duplicated, block: B:37:0x0060  */
            /* JADX WARN: Code duplicated, block: B:40:0x0064  */
            /* JADX WARN: Code duplicated, block: B:42:0x006a  */
            /* JADX WARN: Code duplicated, block: B:44:0x007e  */
            /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
            /* JADX WARN: Code duplicated, block: B:50:0x00dc  */
            /* JADX WARN: Code duplicated, block: B:52:0x00e3  */
            /* JADX WARN: Code duplicated, block: B:53:0x00e7  */
            /* JADX WARN: Code duplicated, block: B:56:0x00fa  */
            /* JADX WARN: Code duplicated, block: B:58:0x0108  */
            /* JADX WARN: Code duplicated, block: B:61:0x0119  */
            /* JADX WARN: Code duplicated, block: B:63:0x0123  */
            /* JADX WARN: Code duplicated, block: B:65:0x0132  */
            /* JADX WARN: Code duplicated, block: B:66:0x0136  */
            /* JADX WARN: Code duplicated, block: B:70:0x0149  */
            /* JADX WARN: Code duplicated, block: B:71:0x014b  */
            /* JADX WARN: Code duplicated, block: B:73:0x014e  */
            /* JADX WARN: Code duplicated, block: B:74:0x0151  */
            /* JADX WARN: Code duplicated, block: B:76:0x0155  */
            /* JADX WARN: Code duplicated, block: B:77:0x0158 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:78:0x015a  */
            /* JADX WARN: Code duplicated, block: B:79:0x0163  */
            /* JADX WARN: Code duplicated, block: B:82:0x0180 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:83:0x0182  */
            /* JADX WARN: Code duplicated, block: B:88:0x01b5  */
            /* JADX WARN: Code duplicated, block: B:90:0x01c7  */
            /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Multi-variable type inference failed */
            public static final void l(int i, int i2, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i3, int i4) {
                int i5;
                InterfaceC3170bi1 interfaceC3170bi2;
                C2527Yh1 c2527Yh1;
                int i6;
                String strJ;
                boolean zG;
                Object objQ;
                C3118bX1 c3118bX1B;
                int i7;
                AB1 ab1N;
                InterfaceC3170bi1 interfaceC3170bi1C;
                InterfaceC0035Ai0 interfaceC0035Ai0;
                MP mp;
                int i8;
                GD0 gd0;
                boolean z;
                float f;
                long jB;
                boolean zH;
                Object objQ2;
                float f2;
                BO1 bo1V;
                InterfaceC3170bi1 interfaceC3170bi3;
                BO1 bo1V2;
                c7639sQ.d0(-2067100055);
                if ((i3 & 14) == 0) {
                    i5 = (c7639sQ.e(i) ? 4 : 2) | i3;
                } else {
                    i5 = i3;
                }
                if ((i3 & 112) == 0) {
                    i5 |= c7639sQ.e(i2) ? 32 : 16;
                }
                int i9 = i4 & 4;
                if (i9 == 0) {
                    if ((i3 & 896) == 0) {
                        interfaceC3170bi2 = interfaceC3170bi1;
                        i5 |= c7639sQ.g(interfaceC3170bi2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    }
                    if ((i5 & 731) == 146 || !c7639sQ.F()) {
                        c2527Yh1 = C2527Yh1.b;
                        if (i9 != 0) {
                            interfaceC3170bi2 = c2527Yh1;
                        }
                        i6 = 1;
                        if (i <= 1) {
                            bo1V = c7639sQ.v();
                            if (bo1V != null) {
                                bo1V.d = new C4017et1(i, i2, interfaceC3170bi2, i3, i4, 0);
                                return;
                            }
                            return;
                        }
                        strJ = AbstractC5952m63.j(R.string.shell_setup_step_of, new Object[]{String.valueOf(i2 + 1), String.valueOf(i)}, c7639sQ);
                        c7639sQ.b0(-368378379);
                        zG = c7639sQ.g(strJ);
                        objQ = c7639sQ.Q();
                        Object obj = C6300nQ.a;
                        if (zG || objQ == obj) {
                            objQ = new BY0(strJ, 11);
                            c7639sQ.l0(objQ);
                        }
                        c7639sQ.r(false);
                        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi2, false, (InterfaceC0139Bi0) objQ);
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                        i7 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
                        InterfaceC5228jQ.g.getClass();
                        interfaceC0035Ai0 = C4962iQ.b;
                        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(interfaceC0035Ai0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        mp = C4962iQ.g;
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                            AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        c7639sQ.b0(2141660757);
                        i8 = 0;
                        while (i8 < i) {
                            c7639sQ.b0(2141661281);
                            gd0 = AbstractC5416k63.a;
                            if (i8 > 0) {
                                InterfaceC3170bi1 interfaceC3170bi1F = d.f(d.p(c2527Yh1, AbstractC7231qt1.m), i6);
                                long j = AbstractC7766st1.i;
                                if (i8 <= i2) {
                                    f2 = 0.55f;
                                } else {
                                    f2 = 0.22f;
                                }
                                AbstractC1837Rr.a(androidx.compose.foundation.a.b(interfaceC3170bi1F, C8427vM.b(f2, j), gd0), c7639sQ, 0);
                            }
                            c7639sQ.r(false);
                            if (i8 == i2) {
                                z = i6;
                            } else {
                                z = 0;
                            }
                            if (z != 0) {
                                f = AbstractC7231qt1.l;
                            } else {
                                f = AbstractC7231qt1.k;
                            }
                            if (z != 0) {
                                jB = AbstractC7766st1.e;
                            } else if (i8 < i2) {
                                jB = C8427vM.b(0.75f, AbstractC7766st1.c);
                            } else {
                                jB = C8427vM.b(0.35f, AbstractC7766st1.i);
                            }
                            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f);
                            c7639sQ.b0(2141685055);
                            zH = c7639sQ.h(z);
                            objQ2 = c7639sQ.Q();
                            if (zH || objQ2 == obj) {
                                objQ2 = new UH(z, 2);
                                c7639sQ.l0(objQ2);
                            }
                            c7639sQ.r(false);
                            AbstractC1837Rr.a(androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1L, (InterfaceC0139Bi0) objQ2), RW1.a), jB, gd0), c7639sQ, 0);
                            i8++;
                            i6 = 1;
                        }
                        c7639sQ.r(false);
                        c7639sQ.r(true);
                    } else {
                        c7639sQ.V();
                    }
                    interfaceC3170bi3 = interfaceC3170bi2;
                    bo1V2 = c7639sQ.v();
                    if (bo1V2 != null) {
                        bo1V2.d = new C4017et1(i, i2, interfaceC3170bi3, i3, i4, 1);
                    }
                }
                i5 |= 384;
                interfaceC3170bi2 = interfaceC3170bi1;
                if ((i5 & 731) == 146) {
                    c2527Yh1 = C2527Yh1.b;
                    if (i9 != 0) {
                        interfaceC3170bi2 = c2527Yh1;
                    }
                    i6 = 1;
                    if (i <= 1) {
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C4017et1(i, i2, interfaceC3170bi2, i3, i4, 0);
                            return;
                        }
                        return;
                    }
                    strJ = AbstractC5952m63.j(R.string.shell_setup_step_of, new Object[]{String.valueOf(i2 + 1), String.valueOf(i)}, c7639sQ);
                    c7639sQ.b0(-368378379);
                    zG = c7639sQ.g(strJ);
                    objQ = c7639sQ.Q();
                    Object obj2 = C6300nQ.a;
                    if (zG) {
                        objQ = new BY0(strJ, 11);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new BY0(strJ, 11);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1B2 = AbstractC5673l42.b(interfaceC3170bi2, false, (InterfaceC0139Bi0) objQ);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    i7 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
                    InterfaceC5228jQ.g.getClass();
                    interfaceC0035Ai0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                    } else {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ.b0(2141660757);
                    i8 = 0;
                    while (i8 < i) {
                        c7639sQ.b0(2141661281);
                        gd0 = AbstractC5416k63.a;
                        if (i8 > 0) {
                            InterfaceC3170bi1 interfaceC3170bi1F2 = d.f(d.p(c2527Yh1, AbstractC7231qt1.m), i6);
                            long j2 = AbstractC7766st1.i;
                            if (i8 <= i2) {
                                f2 = 0.55f;
                            } else {
                                f2 = 0.22f;
                            }
                            AbstractC1837Rr.a(androidx.compose.foundation.a.b(interfaceC3170bi1F2, C8427vM.b(f2, j2), gd0), c7639sQ, 0);
                        }
                        c7639sQ.r(false);
                        if (i8 == i2) {
                            z = i6;
                        } else {
                            z = 0;
                        }
                        if (z != 0) {
                            f = AbstractC7231qt1.l;
                        } else {
                            f = AbstractC7231qt1.k;
                        }
                        if (z != 0) {
                            jB = AbstractC7766st1.e;
                        } else if (i8 < i2) {
                            jB = C8427vM.b(0.75f, AbstractC7766st1.c);
                        } else {
                            jB = C8427vM.b(0.35f, AbstractC7766st1.i);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1L2 = d.l(c2527Yh1, f);
                        c7639sQ.b0(2141685055);
                        zH = c7639sQ.h(z);
                        objQ2 = c7639sQ.Q();
                        if (zH) {
                            objQ2 = new UH(z, 2);
                            c7639sQ.l0(objQ2);
                        } else {
                            objQ2 = new UH(z, 2);
                            c7639sQ.l0(objQ2);
                        }
                        c7639sQ.r(false);
                        AbstractC1837Rr.a(androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1L2, (InterfaceC0139Bi0) objQ2), RW1.a), jB, gd0), c7639sQ, 0);
                        i8++;
                        i6 = 1;
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                } else {
                    c2527Yh1 = C2527Yh1.b;
                    if (i9 != 0) {
                        interfaceC3170bi2 = c2527Yh1;
                    }
                    i6 = 1;
                    if (i <= 1) {
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C4017et1(i, i2, interfaceC3170bi2, i3, i4, 0);
                            return;
                        }
                        return;
                    }
                    strJ = AbstractC5952m63.j(R.string.shell_setup_step_of, new Object[]{String.valueOf(i2 + 1), String.valueOf(i)}, c7639sQ);
                    c7639sQ.b0(-368378379);
                    zG = c7639sQ.g(strJ);
                    objQ = c7639sQ.Q();
                    Object obj3 = C6300nQ.a;
                    if (zG) {
                        objQ = new BY0(strJ, 11);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new BY0(strJ, 11);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1B3 = AbstractC5673l42.b(interfaceC3170bi2, false, (InterfaceC0139Bi0) objQ);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    i7 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B3);
                    InterfaceC5228jQ.g.getClass();
                    interfaceC0035Ai0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                    } else {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ.b0(2141660757);
                    i8 = 0;
                    while (i8 < i) {
                        c7639sQ.b0(2141661281);
                        gd0 = AbstractC5416k63.a;
                        if (i8 > 0) {
                            InterfaceC3170bi1 interfaceC3170bi1F3 = d.f(d.p(c2527Yh1, AbstractC7231qt1.m), i6);
                            long j3 = AbstractC7766st1.i;
                            if (i8 <= i2) {
                                f2 = 0.55f;
                            } else {
                                f2 = 0.22f;
                            }
                            AbstractC1837Rr.a(androidx.compose.foundation.a.b(interfaceC3170bi1F3, C8427vM.b(f2, j3), gd0), c7639sQ, 0);
                        }
                        c7639sQ.r(false);
                        if (i8 == i2) {
                            z = i6;
                        } else {
                            z = 0;
                        }
                        if (z != 0) {
                            f = AbstractC7231qt1.l;
                        } else {
                            f = AbstractC7231qt1.k;
                        }
                        if (z != 0) {
                            jB = AbstractC7766st1.e;
                        } else if (i8 < i2) {
                            jB = C8427vM.b(0.75f, AbstractC7766st1.c);
                        } else {
                            jB = C8427vM.b(0.35f, AbstractC7766st1.i);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1L3 = d.l(c2527Yh1, f);
                        c7639sQ.b0(2141685055);
                        zH = c7639sQ.h(z);
                        objQ2 = c7639sQ.Q();
                        if (zH) {
                            objQ2 = new UH(z, 2);
                            c7639sQ.l0(objQ2);
                        } else {
                            objQ2 = new UH(z, 2);
                            c7639sQ.l0(objQ2);
                        }
                        c7639sQ.r(false);
                        AbstractC1837Rr.a(androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1L3, (InterfaceC0139Bi0) objQ2), RW1.a), jB, gd0), c7639sQ, 0);
                        i8++;
                        i6 = 1;
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                }
                interfaceC3170bi3 = interfaceC3170bi2;
                bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C4017et1(i, i2, interfaceC3170bi3, i3, i4, 1);
                }
            }

            public static final int m(EnumC9374yt1 enumC9374yt1) {
                switch (enumC9374yt1.ordinal()) {
                    case 0:
                        return R.string.shell_onb_line_key_say;
                    case 1:
                        return R.string.shell_onb_line_key_ok;
                    case 2:
                        return R.string.shell_onb_line_key_bad;
                    case 3:
                        return R.string.shell_onb_line_key_have;
                    case 4:
                        return R.string.shell_onb_line_key_skip;
                    case 5:
                        return R.string.shell_onb_line_perm_say;
                    case 6:
                        return R.string.shell_onb_line_perm_trust;
                    case 7:
                        return R.string.shell_onb_line_perm_mic_no;
                    case 8:
                        return R.string.shell_onb_line_perm_done;
                    case 9:
                        return R.string.shell_onb_line_restricted_help;
                    case 10:
                        return R.string.shell_onb_line_access_say;
                    case 11:
                        return R.string.shell_onb_line_access_trust;
                    case 12:
                        return R.string.shell_onb_line_access_battery;
                    case TYPE_UINT32_VALUE:
                        return R.string.shell_onb_line_access_done;
                    case TYPE_ENUM_VALUE:
                        return R.string.shell_onb_line_home_hello;
                    default:
                        throw new C6288nN();
                }
            }

            /* JADX WARN: Code duplicated, block: B:67:0x016a  */
            /* JADX WARN: Code duplicated, block: B:69:0x016e  */
            /* JADX WARN: Code duplicated, block: B:70:0x017f  */
            /* JADX WARN: Code duplicated, block: B:72:0x0185  */
            /* JADX WARN: Code duplicated, block: B:73:0x0188  */
            /* JADX WARN: Code duplicated, block: B:77:0x0199  */
            public static final C6956pr2 n(int i, EnumC9374yt1 enumC9374yt1, EnumC9374yt1 enumC9374yt2, boolean z, C7639sQ c7639sQ, int i2, int i3) {
                RU1 ru1;
                Object obj;
                C5911ly1 c5911ly1;
                Object tu1;
                EnumC9374yt1 enumC9374yt3;
                int i4;
                c7639sQ.b0(-1348352531);
                boolean z2 = (i3 & 8) != 0 ? true : z;
                C2544Yl2 c2544Yl2 = C9106xt1.d;
                InterfaceC6123mk1 interfaceC6123mk1B = T03.b(c2544Yl2, c7639sQ);
                InterfaceC6123mk1 interfaceC6123mk1B2 = T03.b(C9106xt1.i, c7639sQ);
                InterfaceC6123mk1 interfaceC6123mk1B3 = T03.b(C9106xt1.j, c7639sQ);
                c7639sQ.b0(1588259475);
                Object objQ = c7639sQ.Q();
                C6536oI c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    C8838wt1 c8838wt1 = (C8838wt1) c2544Yl2.getValue();
                    objQ = Integer.valueOf(c8838wt1 != null ? c8838wt1.b : 0);
                    c7639sQ.l0(objQ);
                }
                int iIntValue = ((Number) objQ).intValue();
                c7639sQ.r(false);
                c7639sQ.b0(1588264612);
                Object objQ2 = c7639sQ.Q();
                H53 h53 = H53.Y;
                if (objQ2 == c6536oI) {
                    objQ2 = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(objQ2);
                }
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
                Object objI = AbstractC9355yo2.i(1588266308, c7639sQ, false);
                if (objI == c6536oI) {
                    objI = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(objI);
                }
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
                Object objI2 = AbstractC9355yo2.i(1588268090, c7639sQ, false);
                if (objI2 == c6536oI) {
                    objI2 = T03.h(null, h53);
                    c7639sQ.l0(objI2);
                }
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
                Object objI3 = AbstractC9355yo2.i(1588270522, c7639sQ, false);
                if (objI3 == c6536oI) {
                    objI3 = T03.h(null, h53);
                    c7639sQ.l0(objI3);
                }
                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
                c7639sQ.r(false);
                UG2 ug2 = UG2.a;
                c7639sQ.b0(1588273146);
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == c6536oI) {
                    objQ3 = new C4285ft1(interfaceC6123mk2, null);
                    c7639sQ.l0(objQ3);
                }
                c7639sQ.r(false);
                A03.e(c7639sQ, (InterfaceC0555Fi0) objQ3, ug2);
                Boolean boolValueOf = Boolean.valueOf(z2);
                c7639sQ.b0(1588275872);
                boolean z3 = (((i2 & 7168) ^ 3072) > 2048 && c7639sQ.h(z2)) || (i2 & 3072) == 2048;
                Object objQ4 = c7639sQ.Q();
                if (z3 || objQ4 == c6536oI) {
                    objQ4 = new C4553gt1(z2, interfaceC6123mk1, null);
                    c7639sQ.l0(objQ4);
                }
                c7639sQ.r(false);
                A03.e(c7639sQ, (InterfaceC0555Fi0) objQ4, boolValueOf);
                C8838wt1 c8838wt2 = (C8838wt1) interfaceC6123mk1B.getValue();
                if (c8838wt2 != null && c8838wt2.b > iIntValue && ((i4 = (enumC9374yt3 = c8838wt2.a).P) == i || i4 == 5)) {
                    if (enumC9374yt3.S == 2 && ((C8838wt1) interfaceC6123mk4.getValue()) != c8838wt2) {
                        interfaceC6123mk4.setValue(c8838wt2);
                    }
                    if (enumC9374yt3.S == 1 && ((C8838wt1) interfaceC6123mk3.getValue()) != c8838wt2) {
                        interfaceC6123mk3.setValue(c8838wt2);
                    }
                }
                C8838wt1 c8838wt3 = (C8838wt1) interfaceC6123mk3.getValue();
                RU1 ru2 = RU1.a;
                SU1 su1 = SU1.a;
                if (c8838wt2 != null) {
                    EnumC9374yt1 enumC9374yt4 = (EnumC9374yt1) interfaceC6123mk1B2.getValue();
                    EnumC9374yt1 enumC9374yt5 = c8838wt2.a;
                    if (enumC9374yt4 == enumC9374yt5 && enumC9374yt5.Q == 3 && c8838wt2.b <= iIntValue) {
                        ru1 = ru2;
                        c5911ly1 = new C5911ly1(enumC9374yt5, new TU1(c8838wt2.d, c8838wt2.c));
                    } else {
                        ru1 = ru2;
                        if (c8838wt3 != null) {
                            c5911ly1 = new C5911ly1(c8838wt3.a, new TU1(c8838wt3.d, c8838wt3.c));
                        } else {
                            if (o(interfaceC6123mk1B2, interfaceC6123mk1B3, interfaceC6123mk1, interfaceC6123mk2, enumC9374yt1)) {
                                obj = ru1;
                            } else {
                                obj = su1;
                            }
                            c5911ly1 = new C5911ly1(enumC9374yt1, obj);
                        }
                    }
                } else {
                    ru1 = ru2;
                    if (c8838wt3 != null) {
                        c5911ly1 = new C5911ly1(c8838wt3.a, new TU1(c8838wt3.d, c8838wt3.c));
                    } else {
                        if (o(interfaceC6123mk1B2, interfaceC6123mk1B3, interfaceC6123mk1, interfaceC6123mk2, enumC9374yt1)) {
                            obj = ru1;
                        } else {
                            obj = su1;
                        }
                        c5911ly1 = new C5911ly1(enumC9374yt1, obj);
                    }
                }
                C8838wt1 c8838wt4 = (C8838wt1) interfaceC6123mk4.getValue();
                if (enumC9374yt2 == null) {
                    tu1 = su1;
                } else if (c8838wt4 != null && c8838wt4.a == enumC9374yt2) {
                    tu1 = new TU1(c8838wt4.d, c8838wt4.c);
                } else if (o(interfaceC6123mk1B2, interfaceC6123mk1B3, interfaceC6123mk1, interfaceC6123mk2, enumC9374yt2)) {
                    tu1 = ru1;
                } else {
                    tu1 = su1;
                }
                C6956pr2 c6956pr2 = new C6956pr2((EnumC9374yt1) c5911ly1.O, (UU1) c5911ly1.P, enumC9374yt2, tu1, 9);
                c7639sQ.r(false);
                return c6956pr2;
            }

            public static final boolean o(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, EnumC9374yt1 enumC9374yt1) {
                return ((EnumC9374yt1) interfaceC6123mk1.getValue()) == enumC9374yt1 || ((Set) interfaceC6123mk2.getValue()).contains(enumC9374yt1) || !(((Boolean) interfaceC6123mk3.getValue()).booleanValue() || ((Boolean) interfaceC6123mk4.getValue()).booleanValue());
            }
        }
