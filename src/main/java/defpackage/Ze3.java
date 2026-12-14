package defpackage;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.security.crypto.MasterKey;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ze3 {
    public static C6986pz0 a;
    public static String b;
    public static int c;

    /* JADX WARN: Code duplicated, block: B:100:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:106:0x0206  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x010d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0111  */
    /* JADX WARN: Code duplicated, block: B:80:0x012c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0150  */
    /* JADX WARN: Code duplicated, block: B:85:0x0153  */
    /* JADX WARN: Code duplicated, block: B:88:0x019e  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d4  */
    public static final void a(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, C2374Wv0 c2374Wv0, C1703Qj1 c1703Qj1, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        int i4;
        boolean z2;
        int i5;
        C2374Wv0 c2374Wv1;
        int i6;
        InterfaceC3170bi1 interfaceC3170bi3;
        C2374Wv0 c2374Wv2;
        int i7;
        InterfaceC3170bi1 interfaceC3170bi4;
        C2374Wv0 c2374Wv3;
        boolean z3;
        C1703Qj1 c1703Qj2;
        long j;
        AM am;
        long j2;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i8;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        long j3;
        boolean z4;
        InterfaceC3170bi1 interfaceC3170bi5;
        BO1 bo1V;
        int i9;
        c7639sQ.d0(-1142896114);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                interfaceC3170bi2 = interfaceC3170bi1;
                i3 |= c7639sQ.g(interfaceC3170bi2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (c7639sQ.h(z2)) {
                        i5 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        c2374Wv1 = c2374Wv0;
                        int i11 = c7639sQ.g(c2374Wv1) ? 2048 : 1024;
                        i3 |= i11;
                    } else {
                        c2374Wv1 = c2374Wv0;
                    }
                    i3 |= i11;
                } else {
                    c2374Wv1 = c2374Wv0;
                }
                i6 = i3 | 24576;
                if ((196608 & i) == 0) {
                    if (c7639sQ.i(interfaceC0555Fi0)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i6 |= i9;
                }
                if ((74899 & i6) == 74898 || !c7639sQ.F()) {
                    c7639sQ.X();
                    if ((i & 1) != 0 || c7639sQ.D()) {
                        if (i10 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 8) != 0) {
                            c7639sQ.b0(-1519621781);
                            j = ((C8427vM) c7639sQ.l(RS.a)).a;
                            am = (AM) c7639sQ.l(BM.a);
                            c2374Wv2 = am.R;
                            if (c2374Wv2 == null) {
                                long j4 = C8427vM.g;
                                c2374Wv2 = new C2374Wv0(j4, j, j4, C8427vM.b(0.38f, j));
                                am.R = c2374Wv2;
                            }
                            if (C8427vM.c(c2374Wv2.b, j)) {
                                c7639sQ.r(false);
                            } else {
                                C2374Wv0 c2374Wv0A = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                                c7639sQ.r(false);
                                c2374Wv2 = c2374Wv0A;
                            }
                            i6 &= -7169;
                        } else {
                            c2374Wv2 = c2374Wv1;
                        }
                        i7 = i6;
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c2374Wv3 = c2374Wv2;
                        z3 = z2;
                        c1703Qj2 = null;
                    } else {
                        c7639sQ.V();
                        if ((i2 & 8) != 0) {
                            i6 &= -7169;
                        }
                        c1703Qj2 = c1703Qj1;
                        i7 = i6;
                        interfaceC3170bi4 = interfaceC3170bi2;
                        z3 = z2;
                        c2374Wv3 = c2374Wv1;
                    }
                    c7639sQ.s();
                    C7204qm2 c7204qm2 = AbstractC5709lC0.a;
                    InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi4.k(MinimumInteractiveModifier.b);
                    float f = AbstractC2478Xv0.b;
                    InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(interfaceC3170bi1K, f), I92.a(5, c7639sQ));
                    if (z3) {
                        j2 = c2374Wv3.a;
                    } else {
                        j2 = c2374Wv3.c;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D = a.d(a.b(interfaceC3170bi1A, j2, AbstractC5416k63.a), c1703Qj2, AbstractC3649dW1.b(false, f / 2, 0L, c7639sQ, 54, 4), z3, null, new C6058mW1(0), interfaceC0035Ai0, 8);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    i8 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                        AbstractC6494o8.n(i8, c7639sQ, i8, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    if (z3) {
                        j3 = c2374Wv3.b;
                    } else {
                        j3 = c2374Wv3.d;
                    }
                    AbstractC4242fi3.a(AbstractC6494o8.e(j3, RS.a), interfaceC0555Fi0, c7639sQ, ((i7 >> 12) & 112) | 8);
                    c7639sQ.r(true);
                    z4 = z3;
                    interfaceC3170bi5 = interfaceC3170bi4;
                } else {
                    c7639sQ.V();
                    c1703Qj2 = c1703Qj1;
                    interfaceC3170bi5 = interfaceC3170bi2;
                    z4 = z2;
                    c2374Wv3 = c2374Wv1;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7159qd(interfaceC0035Ai0, interfaceC3170bi5, z4, c2374Wv3, c1703Qj2, interfaceC0555Fi0, i, i2);
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    c2374Wv1 = c2374Wv0;
                    if (c7639sQ.g(c2374Wv1)) {
                    }
                    i3 |= i11;
                } else {
                    c2374Wv1 = c2374Wv0;
                }
                i3 |= i11;
            } else {
                c2374Wv1 = c2374Wv0;
            }
            i6 = i3 | 24576;
            if ((196608 & i) == 0) {
                if (c7639sQ.i(interfaceC0555Fi0)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i6 |= i9;
            }
            if ((74899 & i6) == 74898) {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        c7639sQ.b0(-1519621781);
                        j = ((C8427vM) c7639sQ.l(RS.a)).a;
                        am = (AM) c7639sQ.l(BM.a);
                        c2374Wv2 = am.R;
                        if (c2374Wv2 == null) {
                            long j5 = C8427vM.g;
                            c2374Wv2 = new C2374Wv0(j5, j, j5, C8427vM.b(0.38f, j));
                            am.R = c2374Wv2;
                        }
                        if (C8427vM.c(c2374Wv2.b, j)) {
                            c7639sQ.r(false);
                        } else {
                            C2374Wv0 c2374Wv0A2 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                            c7639sQ.r(false);
                            c2374Wv2 = c2374Wv0A2;
                        }
                        i6 &= -7169;
                    } else {
                        c2374Wv2 = c2374Wv1;
                    }
                    i7 = i6;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c2374Wv3 = c2374Wv2;
                    z3 = z2;
                    c1703Qj2 = null;
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        c7639sQ.b0(-1519621781);
                        j = ((C8427vM) c7639sQ.l(RS.a)).a;
                        am = (AM) c7639sQ.l(BM.a);
                        c2374Wv2 = am.R;
                        if (c2374Wv2 == null) {
                            long j6 = C8427vM.g;
                            c2374Wv2 = new C2374Wv0(j6, j, j6, C8427vM.b(0.38f, j));
                            am.R = c2374Wv2;
                        }
                        if (C8427vM.c(c2374Wv2.b, j)) {
                            c7639sQ.r(false);
                        } else {
                            C2374Wv0 c2374Wv0A3 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                            c7639sQ.r(false);
                            c2374Wv2 = c2374Wv0A3;
                        }
                        i6 &= -7169;
                    } else {
                        c2374Wv2 = c2374Wv1;
                    }
                    i7 = i6;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c2374Wv3 = c2374Wv2;
                    z3 = z2;
                    c1703Qj2 = null;
                }
                c7639sQ.s();
                C7204qm2 c7204qm3 = AbstractC5709lC0.a;
                InterfaceC3170bi1 interfaceC3170bi1K2 = interfaceC3170bi4.k(MinimumInteractiveModifier.b);
                float f2 = AbstractC2478Xv0.b;
                InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(d.l(interfaceC3170bi1K2, f2), I92.a(5, c7639sQ));
                if (z3) {
                    j2 = c2374Wv3.a;
                } else {
                    j2 = c2374Wv3.c;
                }
                InterfaceC3170bi1 interfaceC3170bi1D2 = a.d(a.b(interfaceC3170bi1A2, j2, AbstractC5416k63.a), c1703Qj2, AbstractC3649dW1.b(false, f2 / 2, 0L, c7639sQ, 54, 4), z3, null, new C6058mW1(0), interfaceC0035Ai0, 8);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i8 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D2);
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
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                if (z3) {
                    j3 = c2374Wv3.b;
                } else {
                    j3 = c2374Wv3.d;
                }
                AbstractC4242fi3.a(AbstractC6494o8.e(j3, RS.a), interfaceC0555Fi0, c7639sQ, ((i7 >> 12) & 112) | 8);
                c7639sQ.r(true);
                z4 = z3;
                interfaceC3170bi5 = interfaceC3170bi4;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        c7639sQ.b0(-1519621781);
                        j = ((C8427vM) c7639sQ.l(RS.a)).a;
                        am = (AM) c7639sQ.l(BM.a);
                        c2374Wv2 = am.R;
                        if (c2374Wv2 == null) {
                            long j7 = C8427vM.g;
                            c2374Wv2 = new C2374Wv0(j7, j, j7, C8427vM.b(0.38f, j));
                            am.R = c2374Wv2;
                        }
                        if (C8427vM.c(c2374Wv2.b, j)) {
                            c7639sQ.r(false);
                        } else {
                            C2374Wv0 c2374Wv0A4 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                            c7639sQ.r(false);
                            c2374Wv2 = c2374Wv0A4;
                        }
                        i6 &= -7169;
                    } else {
                        c2374Wv2 = c2374Wv1;
                    }
                    i7 = i6;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c2374Wv3 = c2374Wv2;
                    z3 = z2;
                    c1703Qj2 = null;
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        c7639sQ.b0(-1519621781);
                        j = ((C8427vM) c7639sQ.l(RS.a)).a;
                        am = (AM) c7639sQ.l(BM.a);
                        c2374Wv2 = am.R;
                        if (c2374Wv2 == null) {
                            long j8 = C8427vM.g;
                            c2374Wv2 = new C2374Wv0(j8, j, j8, C8427vM.b(0.38f, j));
                            am.R = c2374Wv2;
                        }
                        if (C8427vM.c(c2374Wv2.b, j)) {
                            c7639sQ.r(false);
                        } else {
                            C2374Wv0 c2374Wv0A5 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                            c7639sQ.r(false);
                            c2374Wv2 = c2374Wv0A5;
                        }
                        i6 &= -7169;
                    } else {
                        c2374Wv2 = c2374Wv1;
                    }
                    i7 = i6;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c2374Wv3 = c2374Wv2;
                    z3 = z2;
                    c1703Qj2 = null;
                }
                c7639sQ.s();
                C7204qm2 c7204qm4 = AbstractC5709lC0.a;
                InterfaceC3170bi1 interfaceC3170bi1K3 = interfaceC3170bi4.k(MinimumInteractiveModifier.b);
                float f3 = AbstractC2478Xv0.b;
                InterfaceC3170bi1 interfaceC3170bi1A3 = AbstractC7183qh3.a(d.l(interfaceC3170bi1K3, f3), I92.a(5, c7639sQ));
                if (z3) {
                    j2 = c2374Wv3.a;
                } else {
                    j2 = c2374Wv3.c;
                }
                InterfaceC3170bi1 interfaceC3170bi1D3 = a.d(a.b(interfaceC3170bi1A3, j2, AbstractC5416k63.a), c1703Qj2, AbstractC3649dW1.b(false, f3 / 2, 0L, c7639sQ, 54, 4), z3, null, new C6058mW1(0), interfaceC0035Ai0, 8);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i8 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D3);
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
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                if (z3) {
                    j3 = c2374Wv3.b;
                } else {
                    j3 = c2374Wv3.d;
                }
                AbstractC4242fi3.a(AbstractC6494o8.e(j3, RS.a), interfaceC0555Fi0, c7639sQ, ((i7 >> 12) & 112) | 8);
                c7639sQ.r(true);
                z4 = z3;
                interfaceC3170bi5 = interfaceC3170bi4;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(interfaceC0035Ai0, interfaceC3170bi5, z4, c2374Wv3, c1703Qj2, interfaceC0555Fi0, i, i2);
            }
        }
        i3 |= 48;
        interfaceC3170bi2 = interfaceC3170bi1;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (c7639sQ.h(z2)) {
                    i5 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    c2374Wv1 = c2374Wv0;
                    if (c7639sQ.g(c2374Wv1)) {
                    }
                    i3 |= i11;
                } else {
                    c2374Wv1 = c2374Wv0;
                }
                i3 |= i11;
            } else {
                c2374Wv1 = c2374Wv0;
            }
            i6 = i3 | 24576;
            if ((196608 & i) == 0) {
                if (c7639sQ.i(interfaceC0555Fi0)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i6 |= i9;
            }
            if ((74899 & i6) == 74898) {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        c7639sQ.b0(-1519621781);
                        j = ((C8427vM) c7639sQ.l(RS.a)).a;
                        am = (AM) c7639sQ.l(BM.a);
                        c2374Wv2 = am.R;
                        if (c2374Wv2 == null) {
                            long j9 = C8427vM.g;
                            c2374Wv2 = new C2374Wv0(j9, j, j9, C8427vM.b(0.38f, j));
                            am.R = c2374Wv2;
                        }
                        if (C8427vM.c(c2374Wv2.b, j)) {
                            c7639sQ.r(false);
                        } else {
                            C2374Wv0 c2374Wv0A6 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                            c7639sQ.r(false);
                            c2374Wv2 = c2374Wv0A6;
                        }
                        i6 &= -7169;
                    } else {
                        c2374Wv2 = c2374Wv1;
                    }
                    i7 = i6;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c2374Wv3 = c2374Wv2;
                    z3 = z2;
                    c1703Qj2 = null;
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        c7639sQ.b0(-1519621781);
                        j = ((C8427vM) c7639sQ.l(RS.a)).a;
                        am = (AM) c7639sQ.l(BM.a);
                        c2374Wv2 = am.R;
                        if (c2374Wv2 == null) {
                            long j10 = C8427vM.g;
                            c2374Wv2 = new C2374Wv0(j10, j, j10, C8427vM.b(0.38f, j));
                            am.R = c2374Wv2;
                        }
                        if (C8427vM.c(c2374Wv2.b, j)) {
                            c7639sQ.r(false);
                        } else {
                            C2374Wv0 c2374Wv0A7 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                            c7639sQ.r(false);
                            c2374Wv2 = c2374Wv0A7;
                        }
                        i6 &= -7169;
                    } else {
                        c2374Wv2 = c2374Wv1;
                    }
                    i7 = i6;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c2374Wv3 = c2374Wv2;
                    z3 = z2;
                    c1703Qj2 = null;
                }
                c7639sQ.s();
                C7204qm2 c7204qm5 = AbstractC5709lC0.a;
                InterfaceC3170bi1 interfaceC3170bi1K4 = interfaceC3170bi4.k(MinimumInteractiveModifier.b);
                float f4 = AbstractC2478Xv0.b;
                InterfaceC3170bi1 interfaceC3170bi1A4 = AbstractC7183qh3.a(d.l(interfaceC3170bi1K4, f4), I92.a(5, c7639sQ));
                if (z3) {
                    j2 = c2374Wv3.a;
                } else {
                    j2 = c2374Wv3.c;
                }
                InterfaceC3170bi1 interfaceC3170bi1D4 = a.d(a.b(interfaceC3170bi1A4, j2, AbstractC5416k63.a), c1703Qj2, AbstractC3649dW1.b(false, f4 / 2, 0L, c7639sQ, 54, 4), z3, null, new C6058mW1(0), interfaceC0035Ai0, 8);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i8 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D4);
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
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                if (z3) {
                    j3 = c2374Wv3.b;
                } else {
                    j3 = c2374Wv3.d;
                }
                AbstractC4242fi3.a(AbstractC6494o8.e(j3, RS.a), interfaceC0555Fi0, c7639sQ, ((i7 >> 12) & 112) | 8);
                c7639sQ.r(true);
                z4 = z3;
                interfaceC3170bi5 = interfaceC3170bi4;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        c7639sQ.b0(-1519621781);
                        j = ((C8427vM) c7639sQ.l(RS.a)).a;
                        am = (AM) c7639sQ.l(BM.a);
                        c2374Wv2 = am.R;
                        if (c2374Wv2 == null) {
                            long j11 = C8427vM.g;
                            c2374Wv2 = new C2374Wv0(j11, j, j11, C8427vM.b(0.38f, j));
                            am.R = c2374Wv2;
                        }
                        if (C8427vM.c(c2374Wv2.b, j)) {
                            c7639sQ.r(false);
                        } else {
                            C2374Wv0 c2374Wv0A8 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                            c7639sQ.r(false);
                            c2374Wv2 = c2374Wv0A8;
                        }
                        i6 &= -7169;
                    } else {
                        c2374Wv2 = c2374Wv1;
                    }
                    i7 = i6;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c2374Wv3 = c2374Wv2;
                    z3 = z2;
                    c1703Qj2 = null;
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        c7639sQ.b0(-1519621781);
                        j = ((C8427vM) c7639sQ.l(RS.a)).a;
                        am = (AM) c7639sQ.l(BM.a);
                        c2374Wv2 = am.R;
                        if (c2374Wv2 == null) {
                            long j12 = C8427vM.g;
                            c2374Wv2 = new C2374Wv0(j12, j, j12, C8427vM.b(0.38f, j));
                            am.R = c2374Wv2;
                        }
                        if (C8427vM.c(c2374Wv2.b, j)) {
                            c7639sQ.r(false);
                        } else {
                            C2374Wv0 c2374Wv0A9 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                            c7639sQ.r(false);
                            c2374Wv2 = c2374Wv0A9;
                        }
                        i6 &= -7169;
                    } else {
                        c2374Wv2 = c2374Wv1;
                    }
                    i7 = i6;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c2374Wv3 = c2374Wv2;
                    z3 = z2;
                    c1703Qj2 = null;
                }
                c7639sQ.s();
                C7204qm2 c7204qm6 = AbstractC5709lC0.a;
                InterfaceC3170bi1 interfaceC3170bi1K5 = interfaceC3170bi4.k(MinimumInteractiveModifier.b);
                float f5 = AbstractC2478Xv0.b;
                InterfaceC3170bi1 interfaceC3170bi1A5 = AbstractC7183qh3.a(d.l(interfaceC3170bi1K5, f5), I92.a(5, c7639sQ));
                if (z3) {
                    j2 = c2374Wv3.a;
                } else {
                    j2 = c2374Wv3.c;
                }
                InterfaceC3170bi1 interfaceC3170bi1D5 = a.d(a.b(interfaceC3170bi1A5, j2, AbstractC5416k63.a), c1703Qj2, AbstractC3649dW1.b(false, f5 / 2, 0L, c7639sQ, 54, 4), z3, null, new C6058mW1(0), interfaceC0035Ai0, 8);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i8 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D5);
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
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                if (z3) {
                    j3 = c2374Wv3.b;
                } else {
                    j3 = c2374Wv3.d;
                }
                AbstractC4242fi3.a(AbstractC6494o8.e(j3, RS.a), interfaceC0555Fi0, c7639sQ, ((i7 >> 12) & 112) | 8);
                c7639sQ.r(true);
                z4 = z3;
                interfaceC3170bi5 = interfaceC3170bi4;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(interfaceC0035Ai0, interfaceC3170bi5, z4, c2374Wv3, c1703Qj2, interfaceC0555Fi0, i, i2);
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                c2374Wv1 = c2374Wv0;
                if (c7639sQ.g(c2374Wv1)) {
                }
                i3 |= i11;
            } else {
                c2374Wv1 = c2374Wv0;
            }
            i3 |= i11;
        } else {
            c2374Wv1 = c2374Wv0;
        }
        i6 = i3 | 24576;
        if ((196608 & i) == 0) {
            if (c7639sQ.i(interfaceC0555Fi0)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i6 |= i9;
        }
        if ((74899 & i6) == 74898) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if ((i2 & 8) != 0) {
                    c7639sQ.b0(-1519621781);
                    j = ((C8427vM) c7639sQ.l(RS.a)).a;
                    am = (AM) c7639sQ.l(BM.a);
                    c2374Wv2 = am.R;
                    if (c2374Wv2 == null) {
                        long j13 = C8427vM.g;
                        c2374Wv2 = new C2374Wv0(j13, j, j13, C8427vM.b(0.38f, j));
                        am.R = c2374Wv2;
                    }
                    if (C8427vM.c(c2374Wv2.b, j)) {
                        c7639sQ.r(false);
                    } else {
                        C2374Wv0 c2374Wv0A10 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                        c7639sQ.r(false);
                        c2374Wv2 = c2374Wv0A10;
                    }
                    i6 &= -7169;
                } else {
                    c2374Wv2 = c2374Wv1;
                }
                i7 = i6;
                interfaceC3170bi4 = interfaceC3170bi3;
                c2374Wv3 = c2374Wv2;
                z3 = z2;
                c1703Qj2 = null;
            } else {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if ((i2 & 8) != 0) {
                    c7639sQ.b0(-1519621781);
                    j = ((C8427vM) c7639sQ.l(RS.a)).a;
                    am = (AM) c7639sQ.l(BM.a);
                    c2374Wv2 = am.R;
                    if (c2374Wv2 == null) {
                        long j14 = C8427vM.g;
                        c2374Wv2 = new C2374Wv0(j14, j, j14, C8427vM.b(0.38f, j));
                        am.R = c2374Wv2;
                    }
                    if (C8427vM.c(c2374Wv2.b, j)) {
                        c7639sQ.r(false);
                    } else {
                        C2374Wv0 c2374Wv0A11 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                        c7639sQ.r(false);
                        c2374Wv2 = c2374Wv0A11;
                    }
                    i6 &= -7169;
                } else {
                    c2374Wv2 = c2374Wv1;
                }
                i7 = i6;
                interfaceC3170bi4 = interfaceC3170bi3;
                c2374Wv3 = c2374Wv2;
                z3 = z2;
                c1703Qj2 = null;
            }
            c7639sQ.s();
            C7204qm2 c7204qm7 = AbstractC5709lC0.a;
            InterfaceC3170bi1 interfaceC3170bi1K6 = interfaceC3170bi4.k(MinimumInteractiveModifier.b);
            float f6 = AbstractC2478Xv0.b;
            InterfaceC3170bi1 interfaceC3170bi1A6 = AbstractC7183qh3.a(d.l(interfaceC3170bi1K6, f6), I92.a(5, c7639sQ));
            if (z3) {
                j2 = c2374Wv3.a;
            } else {
                j2 = c2374Wv3.c;
            }
            InterfaceC3170bi1 interfaceC3170bi1D6 = a.d(a.b(interfaceC3170bi1A6, j2, AbstractC5416k63.a), c1703Qj2, AbstractC3649dW1.b(false, f6 / 2, 0L, c7639sQ, 54, 4), z3, null, new C6058mW1(0), interfaceC0035Ai0, 8);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i8 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D6);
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
                AbstractC6494o8.n(i8, c7639sQ, i8, mp);
            } else {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            if (z3) {
                j3 = c2374Wv3.b;
            } else {
                j3 = c2374Wv3.d;
            }
            AbstractC4242fi3.a(AbstractC6494o8.e(j3, RS.a), interfaceC0555Fi0, c7639sQ, ((i7 >> 12) & 112) | 8);
            c7639sQ.r(true);
            z4 = z3;
            interfaceC3170bi5 = interfaceC3170bi4;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if ((i2 & 8) != 0) {
                    c7639sQ.b0(-1519621781);
                    j = ((C8427vM) c7639sQ.l(RS.a)).a;
                    am = (AM) c7639sQ.l(BM.a);
                    c2374Wv2 = am.R;
                    if (c2374Wv2 == null) {
                        long j15 = C8427vM.g;
                        c2374Wv2 = new C2374Wv0(j15, j, j15, C8427vM.b(0.38f, j));
                        am.R = c2374Wv2;
                    }
                    if (C8427vM.c(c2374Wv2.b, j)) {
                        c7639sQ.r(false);
                    } else {
                        C2374Wv0 c2374Wv0A12 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                        c7639sQ.r(false);
                        c2374Wv2 = c2374Wv0A12;
                    }
                    i6 &= -7169;
                } else {
                    c2374Wv2 = c2374Wv1;
                }
                i7 = i6;
                interfaceC3170bi4 = interfaceC3170bi3;
                c2374Wv3 = c2374Wv2;
                z3 = z2;
                c1703Qj2 = null;
            } else {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if ((i2 & 8) != 0) {
                    c7639sQ.b0(-1519621781);
                    j = ((C8427vM) c7639sQ.l(RS.a)).a;
                    am = (AM) c7639sQ.l(BM.a);
                    c2374Wv2 = am.R;
                    if (c2374Wv2 == null) {
                        long j16 = C8427vM.g;
                        c2374Wv2 = new C2374Wv0(j16, j, j16, C8427vM.b(0.38f, j));
                        am.R = c2374Wv2;
                    }
                    if (C8427vM.c(c2374Wv2.b, j)) {
                        c7639sQ.r(false);
                    } else {
                        C2374Wv0 c2374Wv0A13 = c2374Wv2.a(c2374Wv2.a, j, c2374Wv2.c, C8427vM.b(0.38f, j));
                        c7639sQ.r(false);
                        c2374Wv2 = c2374Wv0A13;
                    }
                    i6 &= -7169;
                } else {
                    c2374Wv2 = c2374Wv1;
                }
                i7 = i6;
                interfaceC3170bi4 = interfaceC3170bi3;
                c2374Wv3 = c2374Wv2;
                z3 = z2;
                c1703Qj2 = null;
            }
            c7639sQ.s();
            C7204qm2 c7204qm8 = AbstractC5709lC0.a;
            InterfaceC3170bi1 interfaceC3170bi1K7 = interfaceC3170bi4.k(MinimumInteractiveModifier.b);
            float f7 = AbstractC2478Xv0.b;
            InterfaceC3170bi1 interfaceC3170bi1A7 = AbstractC7183qh3.a(d.l(interfaceC3170bi1K7, f7), I92.a(5, c7639sQ));
            if (z3) {
                j2 = c2374Wv3.a;
            } else {
                j2 = c2374Wv3.c;
            }
            InterfaceC3170bi1 interfaceC3170bi1D7 = a.d(a.b(interfaceC3170bi1A7, j2, AbstractC5416k63.a), c1703Qj2, AbstractC3649dW1.b(false, f7 / 2, 0L, c7639sQ, 54, 4), z3, null, new C6058mW1(0), interfaceC0035Ai0, 8);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i8 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D7);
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
                AbstractC6494o8.n(i8, c7639sQ, i8, mp);
            } else {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            if (z3) {
                j3 = c2374Wv3.b;
            } else {
                j3 = c2374Wv3.d;
            }
            AbstractC4242fi3.a(AbstractC6494o8.e(j3, RS.a), interfaceC0555Fi0, c7639sQ, ((i7 >> 12) & 112) | 8);
            c7639sQ.r(true);
            z4 = z3;
            interfaceC3170bi5 = interfaceC3170bi4;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7159qd(interfaceC0035Ai0, interfaceC3170bi5, z4, c2374Wv3, c1703Qj2, interfaceC0555Fi0, i, i2);
        }
    }

    public static final C6986pz0 b() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Bolt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1G = AbstractC3708dj.g(10.67f, 21.0f, 10.67f, 21.0f);
        c0724Gy1G.d(-0.35f, 0.0f, -0.62f, -0.31f, -0.57f, -0.66f);
        c0724Gy1G.g(11.0f, 14.0f);
        c0724Gy1G.e(7.5f);
        c0724Gy1G.d(-0.88f, 0.0f, -0.33f, -0.75f, -0.31f, -0.78f);
        c0724Gy1G.d(1.26f, -2.23f, 3.15f, -5.53f, 5.65f, -9.93f);
        c0724Gy1G.d(0.1f, -0.18f, 0.3f, -0.29f, 0.5f, -0.29f);
        c0724Gy1G.f(0.0f);
        c0724Gy1G.d(0.35f, 0.0f, 0.62f, 0.31f, 0.57f, 0.66f);
        c0724Gy1G.g(13.01f, 10.0f);
        c0724Gy1G.f(3.51f);
        c0724Gy1G.d(0.4f, 0.0f, 0.62f, 0.19f, 0.4f, 0.66f);
        c0724Gy1G.d(-3.29f, 5.74f, -5.2f, 9.09f, -5.75f, 10.05f);
        c0724Gy1G.c(11.07f, 20.89f, 10.88f, 21.0f, 10.67f, 21.0f);
        c0724Gy1G.b();
        C6450nz0.a(c6450nz0, c0724Gy1G.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    public static String c() throws Throwable {
        BufferedReader bufferedReader;
        if (b == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                b = Application.getProcessName();
            } else {
                int iMyPid = c;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    c = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                strTrim = null;
                try {
                    if (iMyPid > 0) {
                        try {
                            String str = "/proc/" + iMyPid + "/cmdline";
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                bufferedReader = new BufferedReader(new FileReader(str));
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                try {
                                    String line = bufferedReader.readLine();
                                    Je3.h(line);
                                    strTrim = line.trim();
                                    bufferedReader.close();
                                } catch (IOException unused) {
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    b = strTrim;
                                    return b;
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedReader2 = bufferedReader;
                                    if (bufferedReader2 != null) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                throw th2;
                            }
                        } catch (IOException unused3) {
                            bufferedReader = null;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (IOException unused4) {
                }
                b = strTrim;
            }
        }
        return b;
    }

    public static boolean d(byte b2) {
        return b2 > -65;
    }
}
