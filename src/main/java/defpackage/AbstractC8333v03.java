package defpackage;

import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: v03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8333v03 {
    public static final Class[] a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX WARN: Code duplicated, block: B:102:0x0213  */
    /* JADX WARN: Code duplicated, block: B:104:0x0221  */
    /* JADX WARN: Code duplicated, block: B:107:0x0279  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:115:0x02db  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x0106  */
    /* JADX WARN: Code duplicated, block: B:78:0x0110  */
    /* JADX WARN: Code duplicated, block: B:81:0x0137  */
    /* JADX WARN: Code duplicated, block: B:82:0x0148  */
    /* JADX WARN: Code duplicated, block: B:85:0x0176  */
    /* JADX WARN: Code duplicated, block: B:87:0x017d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0181  */
    /* JADX WARN: Code duplicated, block: B:91:0x0194  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:99:0x0204  */
    public static final void a(C6986pz0 c6986pz0, String str, InterfaceC3170bi1 interfaceC3170bi1, String str2, long j, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        String str3;
        long j2;
        int i4;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        int i5;
        int i6;
        C2527Yh1 c2527Yh1;
        long j3;
        String str4;
        int i7;
        long j4;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        InterfaceC3170bi1 interfaceC3170bi2;
        C4506gi c4506gi;
        QW1 qw1B;
        InterfaceC3170bi1 interfaceC3170bi1B;
        InterfaceC3170bi1 interfaceC3170bi1E;
        float f;
        C3118bX1 c3118bX1B;
        int i8;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        boolean z;
        MP mp;
        MP mp2;
        MP mp3;
        MP mp4;
        int i9;
        MM mmA;
        int i10;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        String str5;
        long j5;
        InterfaceC3170bi1 interfaceC3170bi3;
        BO1 bo1V;
        c7639sQ.d0(-1117438532);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(str) ? 32 : 16;
        }
        int i11 = i3 | 384;
        int i12 = i2 & 8;
        if (i12 == 0) {
            if ((i & 7168) == 0) {
                str3 = str2;
                i11 |= c7639sQ.g(str3) ? 2048 : 1024;
            }
            if ((57344 & i) == 0) {
                if ((i2 & 16) == 0) {
                    j2 = j;
                    int i13 = c7639sQ.f(j2) ? 16384 : 8192;
                    i11 |= i13;
                } else {
                    j2 = j;
                }
                i11 |= i13;
            } else {
                j2 = j;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((458752 & i) == 0) {
                    interfaceC0035Ai1 = interfaceC0035Ai0;
                    if (c7639sQ.i(interfaceC0035Ai1)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i11 |= i5;
                }
                if ((374491 & i11) == 74898 || !c7639sQ.F()) {
                    c7639sQ.X();
                    i6 = i & 1;
                    c2527Yh1 = C2527Yh1.b;
                    if (i6 != 0 || c7639sQ.D()) {
                        if (i12 != 0) {
                            str3 = null;
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().q;
                            i11 &= -57345;
                        } else {
                            j3 = j2;
                        }
                        str4 = str3;
                        i7 = i11;
                        j4 = j3;
                        if (i4 != 0) {
                            interfaceC3170bi2 = c2527Yh1;
                            interfaceC0035Ai2 = null;
                        } else {
                            interfaceC0035Ai2 = interfaceC0035Ai1;
                            interfaceC3170bi2 = c2527Yh1;
                        }
                    } else {
                        c7639sQ.V();
                        if ((i2 & 16) != 0) {
                            i11 &= -57345;
                        }
                        interfaceC3170bi2 = interfaceC3170bi1;
                        str4 = str3;
                        i7 = i11;
                        j4 = j2;
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                    }
                    c7639sQ.s();
                    c4506gi = C4506gi.a;
                    c4506gi.a();
                    qw1B = RW1.b(C4506gi.b().P * 14);
                    if (AbstractC6647oh3.g()) {
                        interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.R, 18);
                    } else {
                        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, qw1B);
                        c4506gi.a();
                        InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a);
                        c4506gi.a();
                        interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B2, qw1B);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi2.k(interfaceC3170bi1B);
                    if (interfaceC0035Ai2 != null) {
                        interfaceC3170bi1E = a.e(c2527Yh1, false, null, null, interfaceC0035Ai2, 7);
                    } else {
                        interfaceC3170bi1E = c2527Yh1;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1K2 = interfaceC3170bi1K.k(interfaceC3170bi1E);
                    float f2 = AbstractC7156qc1.c;
                    f = AbstractC7156qc1.b;
                    InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(interfaceC3170bi1K2, f2, f);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    i8 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    z = c7639sQ.a instanceof InterfaceC5041ii;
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
                    mp = C4962iQ.f;
                    Ve3.g(c7639sQ, mp, c3118bX1B);
                    mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp2, ab1N);
                    mp3 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                        AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                    }
                    mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    i9 = i7 >> 3;
                    AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 16), j4, c7639sQ, (i7 & 14) | 432 | (i9 & 7168), 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                    mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    i10 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i10))) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    InterfaceC3170bi1 interfaceC3170bi4 = interfaceC3170bi2;
                    DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B0, c7639sQ, i9 & 14, 3072, 57338);
                    c7639sQ.b0(-1844344795);
                    if (str4 != null) {
                        ZA2 za2R = C6536oI.R();
                        c4506gi.a();
                        DA2.b(str4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2R, c7639sQ, (i7 >> 9) & 14, 3072, 57338);
                    }
                    AbstractC9355yo2.l(c7639sQ, false, true, true);
                    str5 = str4;
                    j5 = j4;
                    interfaceC0035Ai1 = interfaceC0035Ai2;
                    interfaceC3170bi3 = interfaceC3170bi4;
                } else {
                    c7639sQ.V();
                    interfaceC3170bi3 = interfaceC3170bi1;
                    j5 = j2;
                    str5 = str3;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new G91(c6986pz0, str, interfaceC3170bi3, str5, j5, interfaceC0035Ai1, i, i2);
                }
            }
            i11 |= 196608;
            interfaceC0035Ai1 = interfaceC0035Ai0;
            if ((374491 & i11) == 74898) {
                c7639sQ.X();
                i6 = i & 1;
                c2527Yh1 = C2527Yh1.b;
                if (i6 != 0) {
                    if (i12 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().q;
                        i11 &= -57345;
                    } else {
                        j3 = j2;
                    }
                    str4 = str3;
                    i7 = i11;
                    j4 = j3;
                    if (i4 != 0) {
                        interfaceC3170bi2 = c2527Yh1;
                        interfaceC0035Ai2 = null;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        interfaceC3170bi2 = c2527Yh1;
                    }
                } else {
                    if (i12 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().q;
                        i11 &= -57345;
                    } else {
                        j3 = j2;
                    }
                    str4 = str3;
                    i7 = i11;
                    j4 = j3;
                    if (i4 != 0) {
                        interfaceC3170bi2 = c2527Yh1;
                        interfaceC0035Ai2 = null;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        interfaceC3170bi2 = c2527Yh1;
                    }
                }
                c7639sQ.s();
                c4506gi = C4506gi.a;
                c4506gi.a();
                qw1B = RW1.b(C4506gi.b().P * 14);
                if (AbstractC6647oh3.g()) {
                    interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.R, 18);
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(c2527Yh1, qw1B);
                    c4506gi.a();
                    InterfaceC3170bi1 interfaceC3170bi1B3 = a.b(interfaceC3170bi1A2, C4506gi.c().i, AbstractC5416k63.a);
                    c4506gi.a();
                    interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B3, qw1B);
                }
                InterfaceC3170bi1 interfaceC3170bi1K3 = interfaceC3170bi2.k(interfaceC3170bi1B);
                if (interfaceC0035Ai2 != null) {
                    interfaceC3170bi1E = a.e(c2527Yh1, false, null, null, interfaceC0035Ai2, 7);
                } else {
                    interfaceC3170bi1E = c2527Yh1;
                }
                InterfaceC3170bi1 interfaceC3170bi1K4 = interfaceC3170bi1K3.k(interfaceC3170bi1E);
                float f3 = AbstractC7156qc1.c;
                f = AbstractC7156qc1.b;
                InterfaceC3170bi1 interfaceC3170bi1N2 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1K4, f3, f);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i8 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N2);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z = c7639sQ.a instanceof InterfaceC5041ii;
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
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, c3118bX1B);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                i9 = i7 >> 3;
                AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 16), j4, c7639sQ, (i7 & 14) | 432 | (i9 & 7168), 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i10 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi5 = interfaceC3170bi2;
                DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B1, c7639sQ, i9 & 14, 3072, 57338);
                c7639sQ.b0(-1844344795);
                if (str4 != null) {
                    ZA2 za2R2 = C6536oI.R();
                    c4506gi.a();
                    DA2.b(str4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2R2, c7639sQ, (i7 >> 9) & 14, 3072, 57338);
                }
                AbstractC9355yo2.l(c7639sQ, false, true, true);
                str5 = str4;
                j5 = j4;
                interfaceC0035Ai1 = interfaceC0035Ai2;
                interfaceC3170bi3 = interfaceC3170bi5;
            } else {
                c7639sQ.X();
                i6 = i & 1;
                c2527Yh1 = C2527Yh1.b;
                if (i6 != 0) {
                    if (i12 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().q;
                        i11 &= -57345;
                    } else {
                        j3 = j2;
                    }
                    str4 = str3;
                    i7 = i11;
                    j4 = j3;
                    if (i4 != 0) {
                        interfaceC3170bi2 = c2527Yh1;
                        interfaceC0035Ai2 = null;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        interfaceC3170bi2 = c2527Yh1;
                    }
                } else {
                    if (i12 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().q;
                        i11 &= -57345;
                    } else {
                        j3 = j2;
                    }
                    str4 = str3;
                    i7 = i11;
                    j4 = j3;
                    if (i4 != 0) {
                        interfaceC3170bi2 = c2527Yh1;
                        interfaceC0035Ai2 = null;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        interfaceC3170bi2 = c2527Yh1;
                    }
                }
                c7639sQ.s();
                c4506gi = C4506gi.a;
                c4506gi.a();
                qw1B = RW1.b(C4506gi.b().P * 14);
                if (AbstractC6647oh3.g()) {
                    interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.R, 18);
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1A3 = AbstractC7183qh3.a(c2527Yh1, qw1B);
                    c4506gi.a();
                    InterfaceC3170bi1 interfaceC3170bi1B4 = a.b(interfaceC3170bi1A3, C4506gi.c().i, AbstractC5416k63.a);
                    c4506gi.a();
                    interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B4, qw1B);
                }
                InterfaceC3170bi1 interfaceC3170bi1K5 = interfaceC3170bi2.k(interfaceC3170bi1B);
                if (interfaceC0035Ai2 != null) {
                    interfaceC3170bi1E = a.e(c2527Yh1, false, null, null, interfaceC0035Ai2, 7);
                } else {
                    interfaceC3170bi1E = c2527Yh1;
                }
                InterfaceC3170bi1 interfaceC3170bi1K6 = interfaceC3170bi1K5.k(interfaceC3170bi1E);
                float f4 = AbstractC7156qc1.c;
                f = AbstractC7156qc1.b;
                InterfaceC3170bi1 interfaceC3170bi1N3 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1K6, f4, f);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i8 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N3);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z = c7639sQ.a instanceof InterfaceC5041ii;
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
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, c3118bX1B);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                i9 = i7 >> 3;
                AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 16), j4, c7639sQ, (i7 & 14) | 432 | (i9 & 7168), 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i10 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi6 = interfaceC3170bi2;
                DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B2, c7639sQ, i9 & 14, 3072, 57338);
                c7639sQ.b0(-1844344795);
                if (str4 != null) {
                    ZA2 za2R3 = C6536oI.R();
                    c4506gi.a();
                    DA2.b(str4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2R3, c7639sQ, (i7 >> 9) & 14, 3072, 57338);
                }
                AbstractC9355yo2.l(c7639sQ, false, true, true);
                str5 = str4;
                j5 = j4;
                interfaceC0035Ai1 = interfaceC0035Ai2;
                interfaceC3170bi3 = interfaceC3170bi6;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new G91(c6986pz0, str, interfaceC3170bi3, str5, j5, interfaceC0035Ai1, i, i2);
            }
        }
        i11 = i3 | 3456;
        str3 = str2;
        if ((57344 & i) == 0) {
            if ((i2 & 16) == 0) {
                j2 = j;
                if (c7639sQ.f(j2)) {
                }
                i11 |= i13;
            } else {
                j2 = j;
            }
            i11 |= i13;
        } else {
            j2 = j;
        }
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((458752 & i) == 0) {
                interfaceC0035Ai1 = interfaceC0035Ai0;
                if (c7639sQ.i(interfaceC0035Ai1)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i11 |= i5;
            }
            if ((374491 & i11) == 74898) {
                c7639sQ.X();
                i6 = i & 1;
                c2527Yh1 = C2527Yh1.b;
                if (i6 != 0) {
                    if (i12 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().q;
                        i11 &= -57345;
                    } else {
                        j3 = j2;
                    }
                    str4 = str3;
                    i7 = i11;
                    j4 = j3;
                    if (i4 != 0) {
                        interfaceC3170bi2 = c2527Yh1;
                        interfaceC0035Ai2 = null;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        interfaceC3170bi2 = c2527Yh1;
                    }
                } else {
                    if (i12 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().q;
                        i11 &= -57345;
                    } else {
                        j3 = j2;
                    }
                    str4 = str3;
                    i7 = i11;
                    j4 = j3;
                    if (i4 != 0) {
                        interfaceC3170bi2 = c2527Yh1;
                        interfaceC0035Ai2 = null;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        interfaceC3170bi2 = c2527Yh1;
                    }
                }
                c7639sQ.s();
                c4506gi = C4506gi.a;
                c4506gi.a();
                qw1B = RW1.b(C4506gi.b().P * 14);
                if (AbstractC6647oh3.g()) {
                    interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.R, 18);
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1A4 = AbstractC7183qh3.a(c2527Yh1, qw1B);
                    c4506gi.a();
                    InterfaceC3170bi1 interfaceC3170bi1B5 = a.b(interfaceC3170bi1A4, C4506gi.c().i, AbstractC5416k63.a);
                    c4506gi.a();
                    interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B5, qw1B);
                }
                InterfaceC3170bi1 interfaceC3170bi1K7 = interfaceC3170bi2.k(interfaceC3170bi1B);
                if (interfaceC0035Ai2 != null) {
                    interfaceC3170bi1E = a.e(c2527Yh1, false, null, null, interfaceC0035Ai2, 7);
                } else {
                    interfaceC3170bi1E = c2527Yh1;
                }
                InterfaceC3170bi1 interfaceC3170bi1K8 = interfaceC3170bi1K7.k(interfaceC3170bi1E);
                float f5 = AbstractC7156qc1.c;
                f = AbstractC7156qc1.b;
                InterfaceC3170bi1 interfaceC3170bi1N4 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1K8, f5, f);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i8 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N4);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z = c7639sQ.a instanceof InterfaceC5041ii;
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
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, c3118bX1B);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                i9 = i7 >> 3;
                AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 16), j4, c7639sQ, (i7 & 14) | 432 | (i9 & 7168), 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i10 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi7 = interfaceC3170bi2;
                DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B3, c7639sQ, i9 & 14, 3072, 57338);
                c7639sQ.b0(-1844344795);
                if (str4 != null) {
                    ZA2 za2R4 = C6536oI.R();
                    c4506gi.a();
                    DA2.b(str4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2R4, c7639sQ, (i7 >> 9) & 14, 3072, 57338);
                }
                AbstractC9355yo2.l(c7639sQ, false, true, true);
                str5 = str4;
                j5 = j4;
                interfaceC0035Ai1 = interfaceC0035Ai2;
                interfaceC3170bi3 = interfaceC3170bi7;
            } else {
                c7639sQ.X();
                i6 = i & 1;
                c2527Yh1 = C2527Yh1.b;
                if (i6 != 0) {
                    if (i12 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().q;
                        i11 &= -57345;
                    } else {
                        j3 = j2;
                    }
                    str4 = str3;
                    i7 = i11;
                    j4 = j3;
                    if (i4 != 0) {
                        interfaceC3170bi2 = c2527Yh1;
                        interfaceC0035Ai2 = null;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        interfaceC3170bi2 = c2527Yh1;
                    }
                } else {
                    if (i12 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().q;
                        i11 &= -57345;
                    } else {
                        j3 = j2;
                    }
                    str4 = str3;
                    i7 = i11;
                    j4 = j3;
                    if (i4 != 0) {
                        interfaceC3170bi2 = c2527Yh1;
                        interfaceC0035Ai2 = null;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        interfaceC3170bi2 = c2527Yh1;
                    }
                }
                c7639sQ.s();
                c4506gi = C4506gi.a;
                c4506gi.a();
                qw1B = RW1.b(C4506gi.b().P * 14);
                if (AbstractC6647oh3.g()) {
                    interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.R, 18);
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1A5 = AbstractC7183qh3.a(c2527Yh1, qw1B);
                    c4506gi.a();
                    InterfaceC3170bi1 interfaceC3170bi1B6 = a.b(interfaceC3170bi1A5, C4506gi.c().i, AbstractC5416k63.a);
                    c4506gi.a();
                    interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B6, qw1B);
                }
                InterfaceC3170bi1 interfaceC3170bi1K9 = interfaceC3170bi2.k(interfaceC3170bi1B);
                if (interfaceC0035Ai2 != null) {
                    interfaceC3170bi1E = a.e(c2527Yh1, false, null, null, interfaceC0035Ai2, 7);
                } else {
                    interfaceC3170bi1E = c2527Yh1;
                }
                InterfaceC3170bi1 interfaceC3170bi1K10 = interfaceC3170bi1K9.k(interfaceC3170bi1E);
                float f6 = AbstractC7156qc1.c;
                f = AbstractC7156qc1.b;
                InterfaceC3170bi1 interfaceC3170bi1N5 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1K10, f6, f);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i8 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N5);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z = c7639sQ.a instanceof InterfaceC5041ii;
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
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, c3118bX1B);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                } else {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                i9 = i7 >> 3;
                AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 16), j4, c7639sQ, (i7 & 14) | 432 | (i9 & 7168), 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i10 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi8 = interfaceC3170bi2;
                DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B4, c7639sQ, i9 & 14, 3072, 57338);
                c7639sQ.b0(-1844344795);
                if (str4 != null) {
                    ZA2 za2R5 = C6536oI.R();
                    c4506gi.a();
                    DA2.b(str4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2R5, c7639sQ, (i7 >> 9) & 14, 3072, 57338);
                }
                AbstractC9355yo2.l(c7639sQ, false, true, true);
                str5 = str4;
                j5 = j4;
                interfaceC0035Ai1 = interfaceC0035Ai2;
                interfaceC3170bi3 = interfaceC3170bi8;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new G91(c6986pz0, str, interfaceC3170bi3, str5, j5, interfaceC0035Ai1, i, i2);
            }
        }
        i11 |= 196608;
        interfaceC0035Ai1 = interfaceC0035Ai0;
        if ((374491 & i11) == 74898) {
            c7639sQ.X();
            i6 = i & 1;
            c2527Yh1 = C2527Yh1.b;
            if (i6 != 0) {
                if (i12 != 0) {
                    str3 = null;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    j3 = C4506gi.c().q;
                    i11 &= -57345;
                } else {
                    j3 = j2;
                }
                str4 = str3;
                i7 = i11;
                j4 = j3;
                if (i4 != 0) {
                    interfaceC3170bi2 = c2527Yh1;
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                    interfaceC3170bi2 = c2527Yh1;
                }
            } else {
                if (i12 != 0) {
                    str3 = null;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    j3 = C4506gi.c().q;
                    i11 &= -57345;
                } else {
                    j3 = j2;
                }
                str4 = str3;
                i7 = i11;
                j4 = j3;
                if (i4 != 0) {
                    interfaceC3170bi2 = c2527Yh1;
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                    interfaceC3170bi2 = c2527Yh1;
                }
            }
            c7639sQ.s();
            c4506gi = C4506gi.a;
            c4506gi.a();
            qw1B = RW1.b(C4506gi.b().P * 14);
            if (AbstractC6647oh3.g()) {
                interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.R, 18);
            } else {
                InterfaceC3170bi1 interfaceC3170bi1A6 = AbstractC7183qh3.a(c2527Yh1, qw1B);
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi1B7 = a.b(interfaceC3170bi1A6, C4506gi.c().i, AbstractC5416k63.a);
                c4506gi.a();
                interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B7, qw1B);
            }
            InterfaceC3170bi1 interfaceC3170bi1K11 = interfaceC3170bi2.k(interfaceC3170bi1B);
            if (interfaceC0035Ai2 != null) {
                interfaceC3170bi1E = a.e(c2527Yh1, false, null, null, interfaceC0035Ai2, 7);
            } else {
                interfaceC3170bi1E = c2527Yh1;
            }
            InterfaceC3170bi1 interfaceC3170bi1K12 = interfaceC3170bi1K11.k(interfaceC3170bi1E);
            float f7 = AbstractC7156qc1.c;
            f = AbstractC7156qc1.b;
            InterfaceC3170bi1 interfaceC3170bi1N6 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1K12, f7, f);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            i8 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N6);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z = c7639sQ.a instanceof InterfaceC5041ii;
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
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
            } else {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
            }
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            i9 = i7 >> 3;
            AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 16), j4, c7639sQ, (i7 & 14) | 432 | (i9 & 7168), 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i10 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            if (c7639sQ.O) {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
            } else {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            ZA2 za2B5 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi9 = interfaceC3170bi2;
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B5, c7639sQ, i9 & 14, 3072, 57338);
            c7639sQ.b0(-1844344795);
            if (str4 != null) {
                ZA2 za2R6 = C6536oI.R();
                c4506gi.a();
                DA2.b(str4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2R6, c7639sQ, (i7 >> 9) & 14, 3072, 57338);
            }
            AbstractC9355yo2.l(c7639sQ, false, true, true);
            str5 = str4;
            j5 = j4;
            interfaceC0035Ai1 = interfaceC0035Ai2;
            interfaceC3170bi3 = interfaceC3170bi9;
        } else {
            c7639sQ.X();
            i6 = i & 1;
            c2527Yh1 = C2527Yh1.b;
            if (i6 != 0) {
                if (i12 != 0) {
                    str3 = null;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    j3 = C4506gi.c().q;
                    i11 &= -57345;
                } else {
                    j3 = j2;
                }
                str4 = str3;
                i7 = i11;
                j4 = j3;
                if (i4 != 0) {
                    interfaceC3170bi2 = c2527Yh1;
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                    interfaceC3170bi2 = c2527Yh1;
                }
            } else {
                if (i12 != 0) {
                    str3 = null;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    j3 = C4506gi.c().q;
                    i11 &= -57345;
                } else {
                    j3 = j2;
                }
                str4 = str3;
                i7 = i11;
                j4 = j3;
                if (i4 != 0) {
                    interfaceC3170bi2 = c2527Yh1;
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                    interfaceC3170bi2 = c2527Yh1;
                }
            }
            c7639sQ.s();
            c4506gi = C4506gi.a;
            c4506gi.a();
            qw1B = RW1.b(C4506gi.b().P * 14);
            if (AbstractC6647oh3.g()) {
                interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.R, 18);
            } else {
                InterfaceC3170bi1 interfaceC3170bi1A7 = AbstractC7183qh3.a(c2527Yh1, qw1B);
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi1B8 = a.b(interfaceC3170bi1A7, C4506gi.c().i, AbstractC5416k63.a);
                c4506gi.a();
                interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B8, qw1B);
            }
            InterfaceC3170bi1 interfaceC3170bi1K13 = interfaceC3170bi2.k(interfaceC3170bi1B);
            if (interfaceC0035Ai2 != null) {
                interfaceC3170bi1E = a.e(c2527Yh1, false, null, null, interfaceC0035Ai2, 7);
            } else {
                interfaceC3170bi1E = c2527Yh1;
            }
            InterfaceC3170bi1 interfaceC3170bi1K14 = interfaceC3170bi1K13.k(interfaceC3170bi1E);
            float f8 = AbstractC7156qc1.c;
            f = AbstractC7156qc1.b;
            InterfaceC3170bi1 interfaceC3170bi1N7 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1K14, f8, f);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            i8 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N7);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z = c7639sQ.a instanceof InterfaceC5041ii;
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
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
            } else {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
            }
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            i9 = i7 >> 3;
            AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 16), j4, c7639sQ, (i7 & 14) | 432 | (i9 & 7168), 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i10 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            if (c7639sQ.O) {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
            } else {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            ZA2 za2B6 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi10 = interfaceC3170bi2;
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B6, c7639sQ, i9 & 14, 3072, 57338);
            c7639sQ.b0(-1844344795);
            if (str4 != null) {
                ZA2 za2R7 = C6536oI.R();
                c4506gi.a();
                DA2.b(str4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2R7, c7639sQ, (i7 >> 9) & 14, 3072, 57338);
            }
            AbstractC9355yo2.l(c7639sQ, false, true, true);
            str5 = str4;
            j5 = j4;
            interfaceC0035Ai1 = interfaceC0035Ai2;
            interfaceC3170bi3 = interfaceC3170bi10;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new G91(c6986pz0, str, interfaceC3170bi3, str5, j5, interfaceC0035Ai1, i, i2);
        }
    }

    public static final boolean b(Object obj) {
        if (obj instanceof InterfaceC1276Mg2) {
            InterfaceC1276Mg2 interfaceC1276Mg2 = (InterfaceC1276Mg2) obj;
            if (interfaceC1276Mg2.b() != C8770wd3.X && interfaceC1276Mg2.b() != H53.Y && interfaceC1276Mg2.b() != C0675Gm0.b0) {
                return false;
            }
            Object value = interfaceC1276Mg2.getValue();
            if (value == null) {
                return true;
            }
            return b(value);
        }
        if ((obj instanceof InterfaceC0347Di0) && (obj instanceof Serializable)) {
            return false;
        }
        Class[] clsArr = a;
        for (int i = 0; i < 7; i++) {
            if (clsArr[i].isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean c(C6298nP1 c6298nP1, float f, float f2) {
        return f <= c6298nP1.c && c6298nP1.a <= f && f2 <= c6298nP1.d && c6298nP1.b <= f2;
    }

    public static Set d(FW1 fw1) {
        Set set = fw1.x;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Integer numD = AbstractC8784wg2.d((String) it.next());
            if (numD != null) {
                arrayList.add(numD);
            }
        }
        return AbstractC6552oM.t0(arrayList);
    }

    public static int e(FW1 fw1, String str) {
        if (fw1 == null || !AbstractC2894ag3.b(fw1.b, "snakes")) {
            return 1;
        }
        String strJ = fw1.j(str);
        if (strJ == null) {
            return 2;
        }
        if (fw1.h != GW1.PLAYING || fw1.x.contains(strJ)) {
            return 3;
        }
        Integer numB = AbstractC8784wg2.b(fw1);
        if (numB == null) {
            return 5;
        }
        int iIntValue = numB.intValue();
        String str2 = fw1.e;
        if (str2.length() > 0 && !str2.equals(strJ)) {
            return 4;
        }
        C2520Yf2 c2520Yf2G = g(iIntValue, fw1.g, d(fw1));
        if (!c2520Yf2G.d) {
            return 6;
        }
        C4499gg2 c4499gg2 = c2520Yf2G.a;
        if (c4499gg2.b()) {
            return 3;
        }
        return !AbstractC2894ag3.b(String.valueOf(c4499gg2.c), strJ) ? 4 : 0;
    }

    public static AbstractC7797t03 f(FW1 fw1, String str, int i, boolean z) {
        int iE;
        if (z) {
            iE = e(fw1, str);
            if (iE == 0) {
                iE = fw1.d() ? 7 : 0;
            }
        } else {
            iE = e(fw1, str);
        }
        if (iE != 0) {
            return new C2416Xf2(iE);
        }
        A03 a03E = C1799Rh1.e(g(AbstractC8784wg2.b(fw1).intValue(), fw1.g, d(fw1)).a, i, null);
        C3161bg2 c3161bg2 = a03E instanceof C3161bg2 ? (C3161bg2) a03E : null;
        if (c3161bg2 == null) {
            return new C2416Xf2(8);
        }
        int i2 = fw1.f + 1;
        String string = new JSONObject().put("roll", i).toString();
        C7739sm2 c7739sm2 = c3161bg2.b;
        return new C2312Wf2(fw1.a, i2, string, c7739sm2.j.c(), String.valueOf(c7739sm2.j.c), c7739sm2.i ? new C4513gj1(String.valueOf(c7739sm2.a), "hundred") : null, c7739sm2, z);
    }

    public static C2520Yf2 g(int i, List list, Set set) {
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        C1892Se2 c1892Se2 = C1892Se2.c;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(0);
        }
        c5766lQ1.O = new C4499gg2(i, arrayList, 0, 0, null, c1892Se2, V50.O);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : set) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= 0 && iIntValue < i) {
                arrayList2.add(obj);
            }
        }
        Set setS0 = AbstractC6552oM.s0(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (C7397rW1 c7397rW1 : AbstractC6552oM.k0(list, new O92(2))) {
            LQ1 lq1 = AbstractC8784wg2.a;
            Integer numC = AbstractC8784wg2.c(c7397rW1.c);
            if (numC == null) {
                return h(c5766lQ1, setS0, arrayList3, arrayList4, false);
            }
            int iIntValue2 = numC.intValue();
            Integer numD = AbstractC8784wg2.d(c7397rW1.b);
            if (numD == null) {
                return h(c5766lQ1, setS0, arrayList3, arrayList4, false);
            }
            int iIntValue3 = numD.intValue();
            while (true) {
                int i3 = ((C4499gg2) c5766lQ1.O).c;
                if (iIntValue3 == i3 || !setS0.contains(Integer.valueOf(i3))) {
                    break;
                }
                setS0.remove(Integer.valueOf(((C4499gg2) c5766lQ1.O).c));
                C4499gg2 c4499gg2 = (C4499gg2) c5766lQ1.O;
                c5766lQ1.O = c4499gg2.e(c4499gg2.c);
            }
            A03 a03E = C1799Rh1.e((C4499gg2) c5766lQ1.O, iIntValue2, numD);
            C3161bg2 c3161bg2 = a03E instanceof C3161bg2 ? (C3161bg2) a03E : null;
            if (c3161bg2 == null) {
                return h(c5766lQ1, setS0, arrayList3, arrayList4, false);
            }
            C7739sm2 c7739sm2 = c3161bg2.b;
            arrayList3.add(c7739sm2);
            arrayList4.add(c7397rW1);
            c5766lQ1.O = c7739sm2.j;
        }
        return h(c5766lQ1, setS0, arrayList3, arrayList4, true);
    }

    public static final C2520Yf2 h(C5766lQ1 c5766lQ1, Set set, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        C4499gg2 c4499gg2E = (C4499gg2) c5766lQ1.O;
        Iterator it = AbstractC6552oM.j0(set).iterator();
        while (it.hasNext()) {
            c4499gg2E = c4499gg2E.e(((Number) it.next()).intValue());
        }
        return new C2520Yf2(c4499gg2E, arrayList, arrayList2, z);
    }
}
