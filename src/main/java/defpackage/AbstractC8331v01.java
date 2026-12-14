package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: v01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8331v01 {
    public static final Set a = B52.i("home", "scanner", "yaadein", "chat");

    public static final void a(S72 s72, WM0 wm0, C7121qU0 c7121qU0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(674454876);
        AbstractC7959tc1.a(ZF2.m(1657327802, c7639sQ, new U7(wm0, s72, c7121qU0, 7)), c7639sQ, 6);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(s72, wm0, c7121qU0, i, 0);
        }
    }

    public static final void b(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-1359815217);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(d.d(c2527Yh1, 1.0f), AbstractC7156qc1.e, AbstractC7156qc1.f);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i2 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            AbstractC5375jy1 abstractC5375jy1D = AbstractC9291ya3.d(R.drawable.maya_logo, c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 44);
            float f = AbstractC7156qc1.c;
            AbstractC5030if3.a(abstractC5375jy1D, null, AbstractC7183qh3.a(interfaceC3170bi1L, RW1.b(f)), null, null, 0.0f, null, c7639sQ, 56, 120);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i3 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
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
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            String strI = AbstractC5952m63.i(R.string.shell_app_brand_maya, c7639sQ);
            ZA2 za2N = C6536oI.N();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
            String strI2 = AbstractC5952m63.i(R.string.shell_app_by_hunter, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0262  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x0122  */
    /* JADX WARN: Code duplicated, block: B:86:0x0174  */
    /* JADX WARN: Code duplicated, block: B:87:0x0179  */
    /* JADX WARN: Code duplicated, block: B:89:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x017f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0182  */
    /* JADX WARN: Code duplicated, block: B:93:0x0190  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c4  */
    public static final void c(String str, C6986pz0 c6986pz0, boolean z, boolean z2, long j, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z3;
        long j2;
        boolean z4;
        JN jn;
        C4722hX c4722hXA;
        InterfaceC3170bi1 interfaceC3170bi1N;
        C4506gi c4506gi;
        EnumC7423rc1 enumC7423rc1D;
        F91 f91C;
        long jA;
        InterfaceC3170bi1 interfaceC3170bi1D;
        float f;
        KH kh;
        long j3;
        boolean z5;
        BO1 bo1V;
        int i4;
        c7639sQ.d0(1248902471);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(c6986pz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 7168) == 0) {
                z3 = z2;
                i3 |= c7639sQ.h(z3) ? 2048 : 1024;
            }
            if ((57344 & i) == 0) {
                if ((i2 & 16) == 0) {
                    j2 = j;
                    int i6 = c7639sQ.f(j2) ? 16384 : 8192;
                    i3 |= i6;
                } else {
                    j2 = j;
                }
                i3 |= i6;
            } else {
                j2 = j;
            }
            if ((458752 & i) != 0) {
                if (c7639sQ.i(interfaceC0035Ai0)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                i3 |= i4;
            }
            if ((i3 & 374491) == 74898 || !c7639sQ.F()) {
                c7639sQ.X();
                if ((i & 1) != 0 || c7639sQ.D()) {
                    if (i5 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        i3 &= -57345;
                        j2 = C4506gi.c().k;
                    }
                } else {
                    c7639sQ.V();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                }
                z4 = z3;
                c7639sQ.s();
                if (z4) {
                    jn = PO.C;
                } else {
                    jn = null;
                }
                JN jn2 = jn;
                if (AbstractC6647oh3.g()) {
                    c7639sQ.b0(1981950594);
                    int i7 = AbstractC5327jm1.a;
                    long j4 = C8427vM.g;
                    KH kh2 = KH.S;
                    c4722hXA = AbstractC5327jm1.a(j4, j4, kh2.a().d, AbstractC8407vH.a(), kh2.a().d, AbstractC8407vH.d(), c7639sQ, 192);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1982559620);
                    int i8 = AbstractC5327jm1.a;
                    long jB = C8427vM.b(0.12f, j2);
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    long j5 = C4506gi.c().p;
                    c4506gi2.a();
                    c4722hXA = AbstractC5327jm1.a(jB, C8427vM.g, j2, C4506gi.c().q, j2, j5, c7639sQ, 192);
                    c7639sQ.r(false);
                }
                C4722hX c4722hX = c4722hXA;
                interfaceC3170bi1N = a.n(C2527Yh1.b, AbstractC7156qc1.c, 3);
                c4506gi = C4506gi.a;
                enumC7423rc1D = C4506gi.d();
                f91C = C4506gi.c();
                int i9 = AbstractC9582zf1.a;
                if (enumC7423rc1D == EnumC7423rc1.T) {
                    interfaceC3170bi1D = interfaceC3170bi1N;
                } else if (enumC7423rc1D == EnumC7423rc1.V) {
                    if (z) {
                        kh = KH.S;
                    } else {
                        kh = KH.R;
                    }
                    interfaceC3170bi1D = AbstractC6647oh3.f(interfaceC3170bi1N, kh, 20);
                } else {
                    c4506gi.a();
                    float f2 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 26), new K10(14))).O;
                    QW1 qw1B = RW1.b(f2);
                    jA = f91C.i;
                    if (z) {
                        if (f91C.t) {
                            f = 0.14f;
                        } else {
                            f = 0.22f;
                        }
                        jA = Qh3.a(((C8427vM.h(j2) - C8427vM.h(jA)) * f) + C8427vM.h(jA), ((C8427vM.g(j2) - C8427vM.g(jA)) * f) + C8427vM.g(jA), ((C8427vM.e(j2) - C8427vM.e(jA)) * f) + C8427vM.e(jA), 1.0f, GM.c);
                    }
                    interfaceC3170bi1D = Va3.d(interfaceC3170bi1N, qw1B, jA, new C8427vM(f91C.j), 2, enumC7423rc1D, f91C, f2, false);
                }
                AbstractC7203qm1.d(ZF2.m(958539884, c7639sQ, new C2237Vn(str, 6)), z, interfaceC0035Ai0, interfaceC3170bi1D, ZF2.m(646578800, c7639sQ, new C2465Xs(c6986pz0, 1)), jn2, null, c4722hX, null, c7639sQ, ((i3 >> 3) & 112) | 24582 | ((i3 >> 9) & 896));
                j3 = j2;
                z5 = z4;
            } else {
                c7639sQ.V();
                z5 = z3;
                j3 = j2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new VD(str, c6986pz0, z, z5, j3, interfaceC0035Ai0, i, i2);
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((57344 & i) == 0) {
            if ((i2 & 16) == 0) {
                j2 = j;
                if (c7639sQ.f(j2)) {
                }
                i3 |= i6;
            } else {
                j2 = j;
            }
            i3 |= i6;
        } else {
            j2 = j;
        }
        if ((458752 & i) != 0) {
            if (c7639sQ.i(interfaceC0035Ai0)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i3 |= i4;
        }
        if ((i3 & 374491) == 74898) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    i3 &= -57345;
                    j2 = C4506gi.c().k;
                }
            } else {
                if (i5 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    i3 &= -57345;
                    j2 = C4506gi.c().k;
                }
            }
            z4 = z3;
            c7639sQ.s();
            if (z4) {
                jn = PO.C;
            } else {
                jn = null;
            }
            JN jn3 = jn;
            if (AbstractC6647oh3.g()) {
                c7639sQ.b0(1981950594);
                int i10 = AbstractC5327jm1.a;
                long j6 = C8427vM.g;
                KH kh3 = KH.S;
                c4722hXA = AbstractC5327jm1.a(j6, j6, kh3.a().d, AbstractC8407vH.a(), kh3.a().d, AbstractC8407vH.d(), c7639sQ, 192);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1982559620);
                int i11 = AbstractC5327jm1.a;
                long jB2 = C8427vM.b(0.12f, j2);
                C4506gi c4506gi3 = C4506gi.a;
                c4506gi3.a();
                long j7 = C4506gi.c().p;
                c4506gi3.a();
                c4722hXA = AbstractC5327jm1.a(jB2, C8427vM.g, j2, C4506gi.c().q, j2, j7, c7639sQ, 192);
                c7639sQ.r(false);
            }
            C4722hX c4722hX2 = c4722hXA;
            interfaceC3170bi1N = a.n(C2527Yh1.b, AbstractC7156qc1.c, 3);
            c4506gi = C4506gi.a;
            enumC7423rc1D = C4506gi.d();
            f91C = C4506gi.c();
            int i12 = AbstractC9582zf1.a;
            if (enumC7423rc1D == EnumC7423rc1.T) {
                interfaceC3170bi1D = interfaceC3170bi1N;
            } else if (enumC7423rc1D == EnumC7423rc1.V) {
                if (z) {
                    kh = KH.S;
                } else {
                    kh = KH.R;
                }
                interfaceC3170bi1D = AbstractC6647oh3.f(interfaceC3170bi1N, kh, 20);
            } else {
                c4506gi.a();
                float f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 26), new K10(14))).O;
                QW1 qw1B2 = RW1.b(f3);
                jA = f91C.i;
                if (z) {
                    if (f91C.t) {
                        f = 0.14f;
                    } else {
                        f = 0.22f;
                    }
                    jA = Qh3.a(((C8427vM.h(j2) - C8427vM.h(jA)) * f) + C8427vM.h(jA), ((C8427vM.g(j2) - C8427vM.g(jA)) * f) + C8427vM.g(jA), ((C8427vM.e(j2) - C8427vM.e(jA)) * f) + C8427vM.e(jA), 1.0f, GM.c);
                }
                interfaceC3170bi1D = Va3.d(interfaceC3170bi1N, qw1B2, jA, new C8427vM(f91C.j), 2, enumC7423rc1D, f91C, f3, false);
            }
            AbstractC7203qm1.d(ZF2.m(958539884, c7639sQ, new C2237Vn(str, 6)), z, interfaceC0035Ai0, interfaceC3170bi1D, ZF2.m(646578800, c7639sQ, new C2465Xs(c6986pz0, 1)), jn3, null, c4722hX2, null, c7639sQ, ((i3 >> 3) & 112) | 24582 | ((i3 >> 9) & 896));
            j3 = j2;
            z5 = z4;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    i3 &= -57345;
                    j2 = C4506gi.c().k;
                }
            } else {
                if (i5 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    i3 &= -57345;
                    j2 = C4506gi.c().k;
                }
            }
            z4 = z3;
            c7639sQ.s();
            if (z4) {
                jn = PO.C;
            } else {
                jn = null;
            }
            JN jn4 = jn;
            if (AbstractC6647oh3.g()) {
                c7639sQ.b0(1981950594);
                int i13 = AbstractC5327jm1.a;
                long j8 = C8427vM.g;
                KH kh4 = KH.S;
                c4722hXA = AbstractC5327jm1.a(j8, j8, kh4.a().d, AbstractC8407vH.a(), kh4.a().d, AbstractC8407vH.d(), c7639sQ, 192);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1982559620);
                int i14 = AbstractC5327jm1.a;
                long jB3 = C8427vM.b(0.12f, j2);
                C4506gi c4506gi4 = C4506gi.a;
                c4506gi4.a();
                long j9 = C4506gi.c().p;
                c4506gi4.a();
                c4722hXA = AbstractC5327jm1.a(jB3, C8427vM.g, j2, C4506gi.c().q, j2, j9, c7639sQ, 192);
                c7639sQ.r(false);
            }
            C4722hX c4722hX3 = c4722hXA;
            interfaceC3170bi1N = a.n(C2527Yh1.b, AbstractC7156qc1.c, 3);
            c4506gi = C4506gi.a;
            enumC7423rc1D = C4506gi.d();
            f91C = C4506gi.c();
            int i15 = AbstractC9582zf1.a;
            if (enumC7423rc1D == EnumC7423rc1.T) {
                interfaceC3170bi1D = interfaceC3170bi1N;
            } else if (enumC7423rc1D == EnumC7423rc1.V) {
                if (z) {
                    kh = KH.S;
                } else {
                    kh = KH.R;
                }
                interfaceC3170bi1D = AbstractC6647oh3.f(interfaceC3170bi1N, kh, 20);
            } else {
                c4506gi.a();
                float f4 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 26), new K10(14))).O;
                QW1 qw1B3 = RW1.b(f4);
                jA = f91C.i;
                if (z) {
                    if (f91C.t) {
                        f = 0.14f;
                    } else {
                        f = 0.22f;
                    }
                    jA = Qh3.a(((C8427vM.h(j2) - C8427vM.h(jA)) * f) + C8427vM.h(jA), ((C8427vM.g(j2) - C8427vM.g(jA)) * f) + C8427vM.g(jA), ((C8427vM.e(j2) - C8427vM.e(jA)) * f) + C8427vM.e(jA), 1.0f, GM.c);
                }
                interfaceC3170bi1D = Va3.d(interfaceC3170bi1N, qw1B3, jA, new C8427vM(f91C.j), 2, enumC7423rc1D, f91C, f4, false);
            }
            AbstractC7203qm1.d(ZF2.m(958539884, c7639sQ, new C2237Vn(str, 6)), z, interfaceC0035Ai0, interfaceC3170bi1D, ZF2.m(646578800, c7639sQ, new C2465Xs(c6986pz0, 1)), jn4, null, c4722hX3, null, c7639sQ, ((i3 >> 3) & 112) | 24582 | ((i3 >> 9) & 896));
            j3 = j2;
            z5 = z4;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new VD(str, c6986pz0, z, z5, j3, interfaceC0035Ai0, i, i2);
        }
    }

    public static final void d(int i, C7639sQ c7639sQ, String str) {
        int i2;
        c7639sQ.d0(-780188282);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String upperCase = str.toUpperCase(Locale.ROOT);
            ZA2 za2P = C6536oI.P();
            C4506gi.a.a();
            long j = C4506gi.c().q;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC7156qc1.e;
            float f2 = AbstractC7156qc1.b;
            DA2.b(upperCase, a.q(c2527Yh1, f + f2, AbstractC7156qc1.d, 0.0f, f2, 4), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 48, 0, 65528);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 7);
        }
    }

    public static final void e(long j, C5533kZ0 c5533kZ0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1157430427);
        if ((i & 14) == 0) {
            i2 = i | (c7639sQ.f(j) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c5533kZ0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            long jC = AbstractC9316yf3.c((j < 0 ? 600000L : j) / 1000, 0L);
            long j2 = 60;
            String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jC / j2), Long.valueOf(jC % j2)}, 2));
            C4506gi.a.a();
            AbstractC0169Bp2.a(a.n(d.d(C2527Yh1.b, 1.0f), 12, 6), RW1.b(14), C8427vM.b(0.12f, C4506gi.c().k), 0L, 0.0f, 0.0f, null, ZF2.m(2016481462, c7639sQ, new C2138Uo0(1, c5533kZ0, str)), c7639sQ, 12582918, 120);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new U60(i, 1, j, c5533kZ0);
        }
    }

    public static final void f(String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1717478638);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = a.m(d.c, 28);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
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
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C6986pz0 c6986pz0B = AbstractC3974ei3.b();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0B, null, d.l(c2527Yh1, 48), C4506gi.c().k, c7639sQ, 432, 0);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 14));
            String strJ = AbstractC5952m63.j(R.string.shell_app_locked_title, new Object[]{str}, c7639sQ);
            c4506gi.a();
            DA2.b(strJ, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
            String strD = PU1.d(c2527Yh1, 8, c7639sQ, R.string.shell_app_locked_body, c7639sQ);
            c4506gi.a();
            DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 18));
            C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
            c4506gi.a();
            IH.c(interfaceC0035Ai0, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, PO.E, c7639sQ, ((i3 >> 3) & 14) | 805306368, 494);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new MY0(str, interfaceC0035Ai0, i, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:101:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:126:0x0395  */
    /* JADX WARN: Code duplicated, block: B:128:0x039a  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ac A[DONT_INVERT] */
    public static final void g(String str, boolean z, C5801lZ0 c5801lZ0, C7639sQ c7639sQ, int i) {
        int i2;
        char c;
        char c2;
        int i3;
        int i4;
        int i5;
        int iOrdinal;
        int i6;
        int i7;
        int i8;
        c7639sQ.d0(-73025259);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c5801lZ0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i9 = i2;
        if ((i9 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = a.m(androidx.compose.foundation.a.a(d.c, AbstractC5386k03.e(), null, 6), 30);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i10 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i10))) {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i11 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i11))) {
                AbstractC6494o8.n(i11, c7639sQ, i11, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C6986pz0 c6986pz0B = Nf3.b;
            if (c6986pz0B == null) {
                C6450nz0 c6450nz0 = new C6450nz0("Filled.Warning", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i12 = ZJ2.a;
                C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                C0724Gy1 c0724Gy1 = new C0724Gy1();
                c0724Gy1.i(1.0f, 21.0f);
                c0724Gy1.f(22.0f);
                c0724Gy1.g(12.0f, 2.0f);
                c0724Gy1.g(1.0f, 21.0f);
                c0724Gy1.b();
                c0724Gy1.i(13.0f, 18.0f);
                c0724Gy1.f(-2.0f);
                c0724Gy1.m(-2.0f);
                c0724Gy1.f(2.0f);
                c0724Gy1.m(2.0f);
                c0724Gy1.b();
                c0724Gy1.i(13.0f, 14.0f);
                c0724Gy1.f(-2.0f);
                c0724Gy1.m(-4.0f);
                c0724Gy1.f(2.0f);
                c0724Gy1.m(4.0f);
                c0724Gy1.b();
                C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c6986pz0B = c6450nz0.b();
                Nf3.b = c6986pz0B;
            }
            AbstractC3760dw0.a(c6986pz0B, null, d.l(c2527Yh1, 48), AbstractC5386k03.f().k, c7639sQ, 432, 0);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 16));
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            int iOrdinal2 = Bf3.q(context).ordinal();
            if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                c = 4;
                c2 = 2;
                i3 = R.string.system_offline_title_no_internet;
            } else {
                c2 = 2;
                if (iOrdinal2 == 2 || iOrdinal2 == 3) {
                    c = 4;
                } else {
                    c = 4;
                    if (iOrdinal2 != 4) {
                        throw new C6288nN();
                    }
                }
                i3 = R.string.system_offline_title_unreachable;
            }
            DA2.b(AbstractC8765wc3.h(context, i3, Arrays.copyOf(new Object[0], 0)), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 10));
            EnumC0871Ij0 enumC0871Ij0Q = Bf3.q(context);
            if (str.equals("dns")) {
                i5 = 1;
            } else if (str.equals("blocked")) {
                i5 = 2;
            } else {
                if (str.equals("pin") || str.equals("tls_cert") || str.equals("portal")) {
                    i4 = 0;
                    i5 = 3;
                } else if (str.equals("http_429")) {
                    i5 = 5;
                } else {
                    i4 = 0;
                    i5 = (AbstractC8011tn2.u(str, "http_5", false) || str.equals("not_ok")) ? 4 : 6;
                }
                if (i5 == 4) {
                    i7 = R.string.system_offline_ours;
                } else {
                    if (i5 == 5) {
                        i7 = R.string.system_offline_busy;
                    } else {
                        iOrdinal = enumC0871Ij0Q.ordinal();
                        if (iOrdinal != 0 || iOrdinal == 1) {
                            i7 = R.string.system_offline_no_network;
                        } else if (iOrdinal != 2) {
                            i6 = 3;
                            if (iOrdinal != 3) {
                                if (iOrdinal != 4) {
                                    throw new C6288nN();
                                }
                                i7 = R.string.system_offline_blocked;
                            } else {
                                i7 = R.string.system_offline_vpn;
                            }
                        } else {
                            i6 = 3;
                            int iC = AbstractC0094Ax.C(i5);
                            if (iC == 0) {
                                i7 = R.string.system_offline_dns;
                            } else if (iC != 1) {
                                i7 = iC != 2 ? R.string.system_offline_unknown : R.string.system_offline_intercepted;
                            } else {
                                i7 = R.string.system_offline_blocked;
                            }
                        }
                    }
                    DA2.b(AbstractC8765wc3.h(context, i7, Arrays.copyOf(new Object[i4], i4)), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, new C9131xz2(i6), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 20));
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    IH.c(c5801lZ0, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, PO.L, c7639sQ, ((i9 >> 6) & 14) | 805306368, 494);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 12));
                    if (z) {
                        i8 = R.string.system_offline_status_retrying;
                    } else {
                        i8 = R.string.system_offline_status_auto;
                    }
                    DA2.b(AbstractC8765wc3.h(context, i8, Arrays.copyOf(new Object[0], 0)), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                }
                i6 = 3;
                DA2.b(AbstractC8765wc3.h(context, i7, Arrays.copyOf(new Object[i4], i4)), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, new C9131xz2(i6), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 20));
                C2175Ux1 c2175Ux2 = AbstractC0186Bu.a;
                IH.c(c5801lZ0, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, PO.L, c7639sQ, ((i9 >> 6) & 14) | 805306368, 494);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 12));
                if (z) {
                    i8 = R.string.system_offline_status_retrying;
                } else {
                    i8 = R.string.system_offline_status_auto;
                }
                DA2.b(AbstractC8765wc3.h(context, i8, Arrays.copyOf(new Object[0], 0)), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                c7639sQ.r(true);
                c7639sQ.r(true);
            }
            i4 = 0;
            if (i5 == 4) {
                i7 = R.string.system_offline_ours;
            } else {
                if (i5 == 5) {
                    i7 = R.string.system_offline_busy;
                } else {
                    iOrdinal = enumC0871Ij0Q.ordinal();
                    i6 = iOrdinal != 0 ? 3 : 3;
                    i7 = R.string.system_offline_no_network;
                }
                DA2.b(AbstractC8765wc3.h(context, i7, Arrays.copyOf(new Object[i4], i4)), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, new C9131xz2(i6), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 20));
                C2175Ux1 c2175Ux3 = AbstractC0186Bu.a;
                IH.c(c5801lZ0, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, PO.L, c7639sQ, ((i9 >> 6) & 14) | 805306368, 494);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 12));
                if (z) {
                    i8 = R.string.system_offline_status_retrying;
                } else {
                    i8 = R.string.system_offline_status_auto;
                }
                DA2.b(AbstractC8765wc3.h(context, i8, Arrays.copyOf(new Object[0], 0)), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                c7639sQ.r(true);
                c7639sQ.r(true);
            }
            i6 = 3;
            DA2.b(AbstractC8765wc3.h(context, i7, Arrays.copyOf(new Object[i4], i4)), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, new C9131xz2(i6), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 20));
            C2175Ux1 c2175Ux4 = AbstractC0186Bu.a;
            IH.c(c5801lZ0, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, PO.L, c7639sQ, ((i9 >> 6) & 14) | 805306368, 494);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 12));
            if (z) {
                i8 = R.string.system_offline_status_retrying;
            } else {
                i8 = R.string.system_offline_status_auto;
            }
            DA2.b(AbstractC8765wc3.h(context, i8, Arrays.copyOf(new Object[0], 0)), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new AR(str, z, c5801lZ0, i, 2);
        }
    }

    public static final void h(InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        c7639sQ.d0(-536781423);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i3 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (i4 != 0) {
                interfaceC3170bi1 = C2527Yh1.b;
            }
            AbstractC1299Mm1.b(interfaceC3170bi1, c7639sQ, i3 & 14);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1769Ra(interfaceC3170bi1, i, i2, 1);
        }
    }

    public static final void i(String str, C5801lZ0 c5801lZ0, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        c7639sQ.d0(321425343);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c5801lZ0) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            i3 = 1;
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = a.m(androidx.compose.foundation.a.a(d.c, AbstractC5386k03.e(), null, 6), 30);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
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
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i6 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            AbstractC3760dw0.a(AbstractC3974ei3.b(), null, d.l(c2527Yh1, 52), AbstractC5386k03.f().k, c7639sQ, 432, 0);
            DA2.b(PU1.d(c2527Yh1, 16, c7639sQ, R.string.shell_app_blocked_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 10));
            c7639sQ.b0(-1211888591);
            String strI = AbstractC8011tn2.o(str) ? AbstractC5952m63.i(R.string.shell_app_blocked_default, c7639sQ) : str;
            c7639sQ.r(false);
            DA2.b(strI, null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 20));
            C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
            IH.c(c5801lZ0, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, PO.F, c7639sQ, ((i4 >> 3) & 14) | 805306368, 494);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
            AbstractC6905pf3.c(new DV0(context, 11), null, false, null, null, null, null, null, null, PO.G, c7639sQ, 805306368, 510);
            i3 = 1;
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new MY0(str, c5801lZ0, i, i3);
        }
    }

    public static final void j(C4665hI2 c4665hI2, C1591Ph1 c1591Ph1, TW0 tw0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1561642198);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c4665hI2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c1591Ph1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(tw0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j = C4506gi.c().h;
            c4506gi.a();
            long j2 = C4506gi.c().p;
            c4506gi.a();
            Q93.a(tw0, ZF2.m(1459957022, c7639sQ, new C5933m3(14, c1591Ph1)), null, ZF2.m(177784736, c7639sQ, new C5933m3(15, tw0)), PO.J, ZF2.m(-1104387550, c7639sQ, new K(c4665hI2, 21)), PO.K, null, j, 0L, j2, C4506gi.c().q, 0.0f, null, c7639sQ, ((i2 >> 6) & 14) | 1797168, 0, 12932);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01((Object) c4665hI2, (InterfaceC0035Ai0) c1591Ph1, (InterfaceC0347Di0) tw0, i, 1);
        }
    }

    public static final void k(C4665hI2 c4665hI2, String str, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-991423733);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c4665hI2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC7693sc3.a(true, EZ0.V, c7639sQ, 54, 0);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = a.m(AbstractC2456Xp2.a(androidx.compose.foundation.a.b(d.c, C8427vM.b(0.72f, C8427vM.b), AbstractC5416k63.a), UG2.a, new C7795t01(2, null)), 24);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ.P;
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC4743hb3.b(d.d(c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(814881345, c7639sQ, new C8063u01(((Configuration) c7639sQ.l(AndroidCompositionLocals_androidKt.a)).screenHeightDp * 0.82f, str, c4665hI2)), c7639sQ, 12582918, 126);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(c4665hI2, str, i, 28);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:257:0x03b2 A[RETURN, SYNTHETIC] */
    public static final int l(String str) {
        switch (str) {
            case "play_room":
                return R.string.toolsui_play_room_title;
            case "key_setup":
                return R.string.shell_app_title_gemini_key;
            case "settings_email":
                return R.string.shell_app_title_email;
            case "settings_faces":
                return R.string.shell_app_title_faces;
            case "settings_theme":
                return R.string.shell_app_title_theme;
            case "yaadein":
                return R.string.shell_common_memories;
            case "carrom":
                return R.string.toolsui_carrom_title;
            case "settings_backup":
                return R.string.shell_app_title_backup;
            case "settings_battery":
                return R.string.shell_app_title_battery;
            case "settings_appearance":
                return R.string.shell_app_title_appearance;
            case "my_pictures":
                return R.string.toolsui_images_menu;
            case "settings_behaviour":
                return R.string.shell_app_title_behaviour;
            case "terminal":
                return R.string.toolsui_term_title;
            case "settings_accessibility":
                return R.string.a11y_menu;
            case "settings_guardian":
                return R.string.shell_app_title_guardian;
            case "marketing":
                return R.string.shell_app_marketing;
            case "snakes":
                return R.string.toolsui_snakes_title;
            case "photos_of":
                return R.string.shell_app_title_photos;
            case "settings_screen_lock":
                return R.string.shell_app_title_screen_lock;
            case "settings_search":
                return R.string.settings_core_search_title;
            case "settings_secret":
                return R.string.shell_app_title_secret;
            case "settings_social":
                return R.string.shell_app_title_social;
            case "settings_subagents":
                return R.string.shell_app_title_subagents;
            case "settings_typing":
                return R.string.shell_app_title_typing;
            case "settings_face_attempts":
                return R.string.shell_app_title_face_attempts;
            case "advanced":
                return R.string.shell_app_title_advanced;
            case "settings_maya":
                return R.string.shell_app_brand_maya;
            case "code_projects":
                return R.string.shell_app_coding;
            case "privacy":
                return R.string.shell_app_privacy;
            case "awareness_log":
                return R.string.shell_app_title_decision_log;
            case "settings_faces_capture":
                return R.string.shell_app_title_faces;
            case "maya_rules":
                return R.string.shell_app_maya_rules;
            case "chat":
                return R.string.shell_common_chat;
            case "ludo":
                return R.string.toolsui_ludo_title;
            case "about":
                return R.string.shell_app_about;
            case "chess":
                return R.string.toolsui_chess_title;
            case "games":
                return R.string.toolsui_games_title;
            case "vibes":
                return R.string.shell_app_title_vibes;
            case "license":
                return R.string.shell_app_title_license;
            case "settings_whatsapp_groups":
                return R.string.shell_app_title_groups;
            case "whiteboard":
                return R.string.shell_app_title_whiteboard;
            case "settings_optional":
                return R.string.shell_app_title_optional;
            case "settings_connectors":
                return R.string.shell_app_title_connectors;
            case "settings_awareness":
                return R.string.shell_app_title_awareness;
            case "settings_sos":
                return R.string.shell_app_title_sos;
            case "event_triggers":
                return R.string.shell_app_title_events;
            case "settings_lock_credentials":
                return R.string.shell_app_title_pattern_pin;
            case "maya_home":
                return R.string.shell_app_maya_home;
            case "settings_personal":
                return R.string.shell_app_title_personal;
            case "markets":
                return R.string.shell_app_markets;
            case "settings_autoreply":
                return R.string.shell_app_title_messages;
            case "documents":
                return R.string.shell_app_documents;
            case "play_friends":
                return R.string.toolsui_play_friends_title;
            case "play_match/{game}":
                return R.string.toolsui_pmatch_title;
            case "permissions":
                return R.string.shell_app_title_permissions;
            case "settings_touch_guard":
                return R.string.shell_app_title_touch_guard;
            case "settings":
                return R.string.shell_common_settings;
            case "settings_app_lock":
                return R.string.settings_safety_applock_title;
            case "play_chat/{peer}":
                return R.string.toolsui_play_chat_title;
            case "settings_voice_engine":
                return R.string.shell_app_title_voice_engine;
            case "settings_face_lock":
                return R.string.shell_app_title_face_lock;
            case "scanner":
                return R.string.shell_app_title_scanner;
            case "selfie_coach":
                return R.string.shell_app_title_selfie;
            case "notices":
                return R.string.shell_common_notifications;
            default:
                return R.string.shell_app_title_fallback;
        }
    }
}
