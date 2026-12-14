package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Sg3 {
    public static final void a(C6986pz0 c6986pz0, String str, long j, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-461968858);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 4;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(AbstractC7183qh3.a(c2527Yh1, RW1.a), false, null, null, interfaceC0035Ai0, 7), f, 2);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i4 = c7639sQ.P;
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
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            C4506gi.a.a();
            AbstractC3760dw0.a(c6986pz0, str, d.l(c2527Yh1, 13), C4506gi.c().q, c7639sQ, (i3 & 14) | 384 | (i3 & 112), 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            DA2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, ((i3 >> 3) & 14) | (i3 & 896), 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new TD(c6986pz0, str, j, interfaceC0035Ai0, i, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0196  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:127:0x0204  */
    /* JADX WARN: Code duplicated, block: B:128:0x0212  */
    /* JADX WARN: Code duplicated, block: B:132:0x0244  */
    /* JADX WARN: Code duplicated, block: B:134:0x024b  */
    /* JADX WARN: Code duplicated, block: B:135:0x024f  */
    /* JADX WARN: Code duplicated, block: B:138:0x025c  */
    /* JADX WARN: Code duplicated, block: B:140:0x026a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0280  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:148:0x0358  */
    /* JADX WARN: Code duplicated, block: B:150:0x0377  */
    /* JADX WARN: Code duplicated, block: B:152:0x037e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0386  */
    /* JADX WARN: Code duplicated, block: B:157:0x0396  */
    /* JADX WARN: Code duplicated, block: B:159:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:164:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:165:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:168:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:169:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:172:0x0424  */
    /* JADX WARN: Code duplicated, block: B:174:0x0428  */
    /* JADX WARN: Code duplicated, block: B:178:0x043c  */
    /* JADX WARN: Code duplicated, block: B:180:0x044f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0455  */
    /* JADX WARN: Code duplicated, block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:84:0x0105  */
    /* JADX WARN: Code duplicated, block: B:87:0x012d  */
    /* JADX WARN: Code duplicated, block: B:90:0x014f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0154  */
    /* JADX WARN: Code duplicated, block: B:95:0x0176  */
    /* JADX WARN: Code duplicated, block: B:97:0x017d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0181  */
    public static final void b(boolean z, String str, long j, String str2, boolean z2, InterfaceC0659Gi0 interfaceC0659Gi0, C7639sQ c7639sQ, int i, int i2) throws Throwable {
        int i3;
        String str3;
        boolean z3;
        int i4;
        InterfaceC0659Gi0 interfaceC0659Gi1;
        int i5;
        String str4;
        int i6;
        String str5;
        InterfaceC0659Gi0 interfaceC0659Gi2;
        boolean z4;
        InterfaceC6268nI interfaceC6268nI;
        Object objQ;
        C6536oI c6536oI;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object objQ2;
        C2527Yh1 c2527Yh1;
        float f;
        InterfaceC6916pi interfaceC6916pi;
        C3118bX1 c3118bX1B;
        int i7;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        boolean z5;
        MP mp;
        MP mp2;
        MP mp3;
        InterfaceC0659Gi0 interfaceC0659Gi3;
        MP mp4;
        boolean zG;
        long j2;
        long j3;
        float f2;
        float f3;
        float f4;
        long jB;
        InterfaceC3170bi1 interfaceC3170bi1B;
        MM mmA;
        int i8;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        C2527Yh1 c2527Yh2;
        int i9;
        Throwable th;
        C2527Yh1 c2527Yh3;
        InterfaceC0659Gi0 interfaceC0659Gi4;
        boolean z6;
        InterfaceC0659Gi0 interfaceC0659Gi5;
        String str6;
        boolean z7;
        C3118bX1 c3118bX1B2;
        int i10;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        String strC;
        long j4;
        KH kh;
        BO1 bo1V;
        c7639sQ.d0(-1944150192);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i11 = i2 & 8;
        if (i11 == 0) {
            if ((i & 7168) == 0) {
                str3 = str2;
                i3 |= c7639sQ.g(str3) ? 2048 : 1024;
            }
            if ((57344 & i) == 0) {
                if ((i2 & 16) == 0) {
                    z3 = z2;
                    int i12 = c7639sQ.h(z3) ? 16384 : 8192;
                    i3 |= i12;
                } else {
                    z3 = z2;
                }
                i3 |= i12;
            } else {
                z3 = z2;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((458752 & i) == 0) {
                    interfaceC0659Gi1 = interfaceC0659Gi0;
                    if (c7639sQ.i(interfaceC0659Gi1)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                if ((374491 & i3) == 74898 || !c7639sQ.F()) {
                    c7639sQ.X();
                    if ((i & 1) != 0 || c7639sQ.D()) {
                        if (i11 != 0) {
                            str4 = "";
                        } else {
                            str4 = str3;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            z3 = z;
                        }
                        if (i4 != 0) {
                            interfaceC0659Gi2 = AbstractC3882eO.a;
                            i6 = i3;
                            str5 = str4;
                            z4 = z3;
                        } else {
                            i6 = i3;
                            str5 = str4;
                        }
                        c7639sQ.s();
                        interfaceC6268nI = (InterfaceC6268nI) c7639sQ.l(CQ.d);
                        c7639sQ.b0(-476842324);
                        objQ = c7639sQ.Q();
                        c6536oI = C6300nQ.a;
                        if (objQ == c6536oI) {
                            objQ = T03.h(Boolean.FALSE, H53.Y);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
                        c7639sQ.r(false);
                        Boolean bool = (Boolean) interfaceC6123mk1.getValue();
                        bool.getClass();
                        c7639sQ.b0(-476840315);
                        objQ2 = c7639sQ.Q();
                        if (objQ2 == c6536oI) {
                            objQ2 = new UD(interfaceC6123mk1, null);
                            c7639sQ.l0(objQ2);
                        }
                        c7639sQ.r(false);
                        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, bool);
                        c2527Yh1 = C2527Yh1.b;
                        f = 3;
                        InterfaceC3170bi1 interfaceC3170bi1O = a.o(d.d(c2527Yh1, 1.0f), 0.0f, f, 1);
                        if (z) {
                            interfaceC6916pi = AbstractC8255ui.a;
                        } else {
                            interfaceC6916pi = AbstractC8255ui.b;
                        }
                        c3118bX1B = AbstractC2850aX1.b(interfaceC6916pi, C8289uq0.X, c7639sQ, 0);
                        i7 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        z5 = c7639sQ.a instanceof InterfaceC5041ii;
                        if (z5) {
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
                            interfaceC0659Gi3 = interfaceC0659Gi2;
                        } else {
                            interfaceC0659Gi3 = interfaceC0659Gi2;
                            if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                            }
                            mp4 = C4962iQ.d;
                            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                            zG = AbstractC6647oh3.g();
                            if (zG || z) {
                                C4506gi.a.a();
                                j2 = C4506gi.c().p;
                            } else {
                                j2 = KH.S.a().d;
                            }
                            j3 = j2;
                            InterfaceC3170bi1 interfaceC3170bi1Q = d.q(c2527Yh1, 300);
                            if (zG) {
                                if (z) {
                                    kh = KH.R;
                                } else {
                                    kh = KH.S;
                                }
                                interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, kh, 20);
                                c2527Yh1 = c2527Yh1;
                            } else {
                                f2 = 20;
                                if (z) {
                                    f3 = 6;
                                } else {
                                    f3 = f2;
                                }
                                if (z) {
                                    f4 = f2;
                                } else {
                                    f4 = 6;
                                }
                                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, RW1.c(f2, f2, f4, f3));
                                if (z) {
                                    C4506gi.a.a();
                                    jB = C4506gi.c().h;
                                } else {
                                    jB = C8427vM.b(0.18f, j);
                                }
                                interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, jB, AbstractC5416k63.a);
                            }
                            InterfaceC3170bi1 interfaceC3170bi1N = a.n(interfaceC3170bi1Q.k(interfaceC3170bi1B), 14, 10);
                            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                            i8 = c7639sQ.P;
                            ab1N2 = c7639sQ.n();
                            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                            if (z5) {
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
                            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                            }
                            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                            c7639sQ.b0(925544151);
                            if (!AbstractC8011tn2.o(str5)) {
                                ZA2 za2R = C6536oI.R();
                                C4506gi.a.a();
                                i9 = 6;
                                c2527Yh2 = c2527Yh1;
                                th = null;
                                DA2.b(str5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, (i6 >> 9) & 14, 0, 65530);
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f));
                            } else {
                                c2527Yh2 = c2527Yh1;
                                i9 = 6;
                                th = null;
                            }
                            c7639sQ.r(false);
                            c2527Yh3 = c2527Yh2;
                            DA2.b(str, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, (i6 >> 3) & 14, 0, 65530);
                            c7639sQ.b0(925552553);
                            if (z4) {
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, 4));
                                c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                                i10 = c7639sQ.P;
                                ab1N3 = c7639sQ.n();
                                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh3);
                                if (z5) {
                                    AbstractC2904ai3.m();
                                    throw th;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD0);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp, c3118bX1B2);
                                Ve3.g(c7639sQ, mp2, ab1N3);
                                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i10))) {
                                    AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
                                }
                                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                                C3653dX1 c3653dX1 = C3653dX1.a;
                                C6986pz0 c6986pz0Z = AbstractC6726p03.z();
                                if (((Boolean) 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r57v1 ??
                                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                    */
                                /*
                                    Method dump skipped, instruction units count: 1115
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.Sg3.b(boolean, java.lang.String, long, java.lang.String, boolean, Gi0, sQ, int, int):void");
                            }

                            public static final void c(long j, C7639sQ c7639sQ, int i) {
                                int i2;
                                InterfaceC3170bi1 interfaceC3170bi1B;
                                long j2;
                                c7639sQ.d0(-590714792);
                                if ((i & 14) == 0) {
                                    i2 = (c7639sQ.f(j) ? 4 : 2) | i;
                                } else {
                                    i2 = i;
                                }
                                if ((i2 & 11) == 2 && c7639sQ.F()) {
                                    c7639sQ.V();
                                    j2 = j;
                                } else {
                                    C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "typing"), 0.0f, 3.0f, Ea3.d(Ea3.h(900, 0, AbstractC6207n40.d, 2), 0, 6), "phase", c7639sQ, 29112, 0);
                                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                                    float f = 3;
                                    InterfaceC3170bi1 interfaceC3170bi1O = a.o(d.d(c2527Yh1, 1.0f), 0.0f, f, 1);
                                    Ki3 ki3 = AbstractC8255ui.a;
                                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(ki3, C8289uq0.X, c7639sQ, 6);
                                    int i3 = c7639sQ.P;
                                    AB1 ab1N = c7639sQ.n();
                                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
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
                                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                                        AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                                    }
                                    MP mp4 = C4962iQ.d;
                                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                                    C1309Mp c1309Mp = C8289uq0.Y;
                                    boolean zG = AbstractC6647oh3.g();
                                    GD0 gd0 = AbstractC5416k63.a;
                                    if (zG) {
                                        interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.R, 20);
                                    } else {
                                        float f2 = 20;
                                        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, RW1.c(f2, f2, f2, 6));
                                        C4506gi.a.a();
                                        interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, C4506gi.c().h, gd0);
                                    }
                                    InterfaceC3170bi1 interfaceC3170bi1N = a.n(interfaceC3170bi1B, 14, 12);
                                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
                                    int i4 = c7639sQ.P;
                                    AB1 ab1N2 = c7639sQ.n();
                                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
                                    Ve3.g(c7639sQ, mp, c3118bX1B2);
                                    Ve3.g(c7639sQ, mp2, ab1N2);
                                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                                        AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                                    }
                                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                                    c7639sQ.b0(-34863766);
                                    int i5 = 0;
                                    while (i5 < 3) {
                                        C9184yA0 c9184yA0 = c9184yA0C;
                                        float fH = 1.0f - AbstractC9316yf3.h(((((Number) c9184yA0.R.getValue()).floatValue() - i5) + 3.0f) % 3.0f, 0.0f, 1.0f);
                                        AbstractC1837Rr.a(androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.l(a.o(c2527Yh1, f, 0.0f, 2), (f * fH) + 6), RW1.a), C8427vM.b((fH * 0.65f) + 0.35f, j), gd0), c7639sQ, 0);
                                        i5++;
                                        c9184yA0C = c9184yA0;
                                    }
                                    j2 = j;
                                    AbstractC9355yo2.l(c7639sQ, false, true, true);
                                }
                                BO1 bo1V = c7639sQ.v();
                                if (bo1V != null) {
                                    bo1V.d = new WD(j2, i, 0);
                                }
                            }

                            public static final C6298nP1 d(InterfaceC7876tI0 interfaceC7876tI0) {
                                InterfaceC7876tI0 interfaceC7876tI0L = interfaceC7876tI0.l();
                                return interfaceC7876tI0L != null ? interfaceC7876tI0L.P(interfaceC7876tI0, true) : new C6298nP1(0.0f, 0.0f, (int) (interfaceC7876tI0.S() >> 32), (int) (interfaceC7876tI0.S() & 4294967295L));
                            }

                            public static final C6298nP1 e(InterfaceC7876tI0 interfaceC7876tI0) {
                                InterfaceC7876tI0 interfaceC7876tI0F = f(interfaceC7876tI0);
                                float fS = (int) (interfaceC7876tI0F.S() >> 32);
                                float fS2 = (int) (interfaceC7876tI0F.S() & 4294967295L);
                                C6298nP1 c6298nP1P = f(interfaceC7876tI0).P(interfaceC7876tI0, true);
                                float f = c6298nP1P.a;
                                if (f < 0.0f) {
                                    f = 0.0f;
                                }
                                if (f > fS) {
                                    f = fS;
                                }
                                float f2 = c6298nP1P.b;
                                if (f2 < 0.0f) {
                                    f2 = 0.0f;
                                }
                                if (f2 > fS2) {
                                    f2 = fS2;
                                }
                                float f3 = c6298nP1P.c;
                                if (f3 < 0.0f) {
                                    f3 = 0.0f;
                                }
                                if (f3 <= fS) {
                                    fS = f3;
                                }
                                float f4 = c6298nP1P.d;
                                float f5 = f4 >= 0.0f ? f4 : 0.0f;
                                if (f5 <= fS2) {
                                    fS2 = f5;
                                }
                                if (f == fS || f2 == fS2) {
                                    return C6298nP1.e;
                                }
                                long jG = interfaceC7876tI0F.g(R73.a(f, f2));
                                long jG2 = interfaceC7876tI0F.g(R73.a(fS, f2));
                                long jG3 = interfaceC7876tI0F.g(R73.a(fS, fS2));
                                long jG4 = interfaceC7876tI0F.g(R73.a(f, fS2));
                                float fE = C1935Sp1.e(jG);
                                float fE2 = C1935Sp1.e(jG2);
                                float fE3 = C1935Sp1.e(jG4);
                                float fE4 = C1935Sp1.e(jG3);
                                float fMin = Math.min(fE, Math.min(fE2, Math.min(fE3, fE4)));
                                float fMax = Math.max(fE, Math.max(fE2, Math.max(fE3, fE4)));
                                float f6 = C1935Sp1.f(jG);
                                float f7 = C1935Sp1.f(jG2);
                                float f8 = C1935Sp1.f(jG4);
                                float f9 = C1935Sp1.f(jG3);
                                return new C6298nP1(fMin, Math.min(f6, Math.min(f7, Math.min(f8, f9))), fMax, Math.max(f6, Math.max(f7, Math.max(f8, f9))));
                            }

                            public static final InterfaceC7876tI0 f(InterfaceC7876tI0 interfaceC7876tI0) {
                                InterfaceC7876tI0 interfaceC7876tI1;
                                InterfaceC7876tI0 interfaceC7876tI0L = interfaceC7876tI0.l();
                                while (true) {
                                    InterfaceC7876tI0 interfaceC7876tI2 = interfaceC7876tI0L;
                                    interfaceC7876tI1 = interfaceC7876tI0;
                                    interfaceC7876tI0 = interfaceC7876tI2;
                                    if (interfaceC7876tI0 == null) {
                                        break;
                                    }
                                    interfaceC7876tI0L = interfaceC7876tI0.l();
                                }
                                AbstractC0472En1 abstractC0472En1 = interfaceC7876tI1 instanceof AbstractC0472En1 ? (AbstractC0472En1) interfaceC7876tI1 : null;
                                if (abstractC0472En1 == null) {
                                    return interfaceC7876tI1;
                                }
                                AbstractC0472En1 abstractC0472En2 = abstractC0472En1.c0;
                                while (true) {
                                    AbstractC0472En1 abstractC0472En3 = abstractC0472En2;
                                    AbstractC0472En1 abstractC0472En4 = abstractC0472En1;
                                    abstractC0472En1 = abstractC0472En3;
                                    if (abstractC0472En1 == null) {
                                        return abstractC0472En4;
                                    }
                                    abstractC0472En2 = abstractC0472En1.c0;
                                }
                            }

                            public static String g(FW1 fw1, String str) {
                                String str2;
                                List list = fw1.c;
                                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((C8201uW1) it.next()).c);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj : arrayList) {
                                    if (((String) obj).length() > 0) {
                                        arrayList2.add(obj);
                                    }
                                }
                                int iIndexOf = arrayList2.indexOf(str);
                                if (iIndexOf >= 0 && !arrayList2.isEmpty()) {
                                    int size = arrayList2.size();
                                    int i = 1;
                                    if (1 <= size) {
                                        while (true) {
                                            str2 = (String) arrayList2.get((iIndexOf + i) % arrayList2.size());
                                            if (!fw1.x.contains(str2) || AbstractC2894ag3.b(str2, str)) {
                                                break;
                                            }
                                            if (i != size) {
                                                i++;
                                            }
                                        }
                                        return str2;
                                    }
                                }
                                return str;
                            }

                            public static final Object h(AbstractC4710hU abstractC4710hU) {
                                Object obj;
                                PU puH = abstractC4710hU.h();
                                AbstractC7981tg3.g(puH);
                                InterfaceC4174fU interfaceC4174fUD = AbstractC3162bg3.d(abstractC4710hU);
                                C4313g00 c4313g00 = interfaceC4174fUD instanceof C4313g00 ? (C4313g00) interfaceC4174fUD : null;
                                XU xu = XU.O;
                                UG2 ug2 = UG2.a;
                                if (c4313g00 == null) {
                                    obj = ug2;
                                } else {
                                    QU qu = c4313g00.R;
                                    if (qu.u0()) {
                                        c4313g00.T = ug2;
                                        c4313g00.Q = 1;
                                        qu.t0(puH, c4313g00);
                                    } else {
                                        PU puH2 = puH.H(new EO0(EO0.R));
                                        c4313g00.T = ug2;
                                        c4313g00.Q = 1;
                                        qu.t0(puH2, c4313g00);
                                    }
                                    obj = xu;
                                }
                                return obj == xu ? obj : ug2;
                            }
                        }
