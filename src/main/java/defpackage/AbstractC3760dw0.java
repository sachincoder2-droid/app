package defpackage;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.draw.a;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: dw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3760dw0 {
    public static final InterfaceC3170bi1 a;

    static {
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        float f = AbstractC2478Xv0.a;
        a = d.l(c2527Yh1, AbstractC2478Xv0.a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004b  */
    /* JADX WARN: Code duplicated, block: B:32:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0060  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x0094  */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void a(C6986pz0 c6986pz0, String str, InterfaceC3170bi1 interfaceC3170bi1, long j, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        long j2;
        InterfaceC3170bi1 interfaceC3170bi3;
        InterfaceC3170bi1 interfaceC3170bi4;
        long j3;
        InterfaceC3170bi1 interfaceC3170bi5;
        long j4;
        BO1 bo1V;
        c7639sQ.d0(-126890956);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c7639sQ.g(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                interfaceC3170bi2 = interfaceC3170bi1;
                i3 |= c7639sQ.g(interfaceC3170bi2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    j2 = j;
                    int i5 = c7639sQ.f(j2) ? 2048 : 1024;
                    i3 |= i5;
                } else {
                    j2 = j;
                }
                i3 |= i5;
            } else {
                j2 = j;
            }
            if ((i3 & 1171) == 1170 || !c7639sQ.F()) {
                c7639sQ.X();
                if ((i & 1) != 0 || c7639sQ.D()) {
                    if (i4 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        interfaceC3170bi4 = interfaceC3170bi3;
                        j3 = ((C8427vM) c7639sQ.l(RS.a)).a;
                    } else {
                        interfaceC3170bi4 = interfaceC3170bi3;
                    }
                    c7639sQ.s();
                    b(AbstractC3959ef3.d(c6986pz0, c7639sQ), str, interfaceC3170bi4, j3, c7639sQ, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168));
                    interfaceC3170bi5 = interfaceC3170bi4;
                    j4 = j3;
                } else {
                    c7639sQ.V();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    interfaceC3170bi4 = interfaceC3170bi2;
                }
                j3 = j2;
                c7639sQ.s();
                b(AbstractC3959ef3.d(c6986pz0, c7639sQ), str, interfaceC3170bi4, j3, c7639sQ, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168));
                interfaceC3170bi5 = interfaceC3170bi4;
                j4 = j3;
            } else {
                c7639sQ.V();
                interfaceC3170bi5 = interfaceC3170bi2;
                j4 = j2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3493cw0(c6986pz0, str, interfaceC3170bi5, j4, i, i2);
            }
        }
        i3 |= 384;
        interfaceC3170bi2 = interfaceC3170bi1;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                j2 = j;
                if (c7639sQ.f(j2)) {
                }
                i3 |= i5;
            } else {
                j2 = j;
            }
            i3 |= i5;
        } else {
            j2 = j;
        }
        if ((i3 & 1171) == 1170) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    j3 = ((C8427vM) c7639sQ.l(RS.a)).a;
                } else {
                    interfaceC3170bi4 = interfaceC3170bi3;
                    j3 = j2;
                }
            } else {
                if (i4 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    j3 = ((C8427vM) c7639sQ.l(RS.a)).a;
                } else {
                    interfaceC3170bi4 = interfaceC3170bi3;
                    j3 = j2;
                }
            }
            c7639sQ.s();
            b(AbstractC3959ef3.d(c6986pz0, c7639sQ), str, interfaceC3170bi4, j3, c7639sQ, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168));
            interfaceC3170bi5 = interfaceC3170bi4;
            j4 = j3;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    j3 = ((C8427vM) c7639sQ.l(RS.a)).a;
                } else {
                    interfaceC3170bi4 = interfaceC3170bi3;
                    j3 = j2;
                }
            } else {
                if (i4 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    j3 = ((C8427vM) c7639sQ.l(RS.a)).a;
                } else {
                    interfaceC3170bi4 = interfaceC3170bi3;
                    j3 = j2;
                }
            }
            c7639sQ.s();
            b(AbstractC3959ef3.d(c6986pz0, c7639sQ), str, interfaceC3170bi4, j3, c7639sQ, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168));
            interfaceC3170bi5 = interfaceC3170bi4;
            j4 = j3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3493cw0(c6986pz0, str, interfaceC3170bi5, j4, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0123  */
    public static final void b(C3334cK2 c3334cK2, String str, InterfaceC3170bi1 interfaceC3170bi1, long j, C7639sQ c7639sQ, int i) {
        int i2;
        C0482Eq c0482Eq;
        boolean z;
        InterfaceC3170bi1 interfaceC3170bi1B;
        c7639sQ.d0(-2142239481);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(c3334cK2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.f(j) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            boolean z2 = (((i2 & 7168) ^ 3072) > 2048 && c7639sQ.f(j)) || (i2 & 3072) == 2048;
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (z2 || objQ == c6536oI) {
                if (C8427vM.c(j, C8427vM.h)) {
                    c0482Eq = null;
                } else {
                    c0482Eq = new C0482Eq(j, 5, Build.VERSION.SDK_INT >= 29 ? C0586Fq.a.a(j, 5) : new PorterDuffColorFilter(Qh3.n(j), T93.d(5)));
                }
                objQ = c0482Eq;
                c7639sQ.l0(objQ);
            }
            C0482Eq c0482Eq2 = (C0482Eq) objQ;
            c7639sQ.b0(-2144891392);
            InterfaceC3170bi1 interfaceC3170bi2 = C2527Yh1.b;
            if (str != null) {
                boolean z3 = (i2 & 112) == 32;
                Object objQ2 = c7639sQ.Q();
                if (z3 || objQ2 == c6536oI) {
                    objQ2 = new R8(str, 21);
                    c7639sQ.l0(objQ2);
                }
                z = false;
                interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi2, false, (InterfaceC0139Bi0) objQ2);
            } else {
                z = false;
                interfaceC3170bi1B = interfaceC3170bi2;
            }
            c7639sQ.r(z);
            if (C2088Ub2.a(c3334cK2.d(), 9205357640488583168L)) {
                interfaceC3170bi2 = a;
            } else {
                long jD = c3334cK2.d();
                if (Float.isInfinite(C2088Ub2.d(jD)) && Float.isInfinite(C2088Ub2.b(jD))) {
                    interfaceC3170bi2 = a;
                }
            }
            AbstractC1837Rr.a(a.d(interfaceC3170bi1.k(interfaceC3170bi2), c3334cK2, null, C6044mT.b, 0.0f, c0482Eq2, 22).k(interfaceC3170bi1B), c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5448kE(c3334cK2, str, interfaceC3170bi1, j, i);
        }
    }
}
