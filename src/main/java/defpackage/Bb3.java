package defpackage;

import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.selection.b;
import androidx.security.crypto.MasterKey;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class Bb3 {
    public static C6986pz0 a;

    public static final void a(float f, int i, long j, C7639sQ c7639sQ, InterfaceC3170bi1 interfaceC3170bi1) {
        int i2;
        c7639sQ.d0(-706427110);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 | 432) & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            interfaceC3170bi1 = C2527Yh1.b;
            f = AbstractC0039Aj0.o;
            AbstractC1837Rr.a(a.b(d.l(interfaceC3170bi1, f), j, RW1.a), c7639sQ, 0);
        }
        float f2 = f;
        InterfaceC3170bi1 interfaceC3170bi2 = interfaceC3170bi1;
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2450Xo0(j, interfaceC3170bi2, f2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:109:0x0211  */
    /* JADX WARN: Code duplicated, block: B:111:0x0216  */
    /* JADX WARN: Code duplicated, block: B:115:0x0227  */
    /* JADX WARN: Code duplicated, block: B:118:0x0236 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x0238  */
    /* JADX WARN: Code duplicated, block: B:123:0x028f  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:82:0x010a  */
    /* JADX WARN: Code duplicated, block: B:83:0x010d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:86:0x0113  */
    /* JADX WARN: Code duplicated, block: B:89:0x011b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x011d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0157  */
    /* JADX WARN: Code duplicated, block: B:95:0x016f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0181  */
    /* JADX WARN: Code duplicated, block: B:99:0x0198  */
    public static final void b(String str, ZA2 za2, long j, InterfaceC3170bi1 interfaceC3170bi1, int i, long j2, C7639sQ c7639sQ, int i2, int i3) {
        int i4;
        InterfaceC3170bi1 interfaceC3170bi2;
        int i5;
        int i6;
        InterfaceC3170bi1 interfaceC3170bi3;
        int i7;
        int i8;
        long jM;
        int i9;
        boolean z;
        int i10;
        boolean z2;
        boolean z3;
        Object objQ;
        Object obj;
        C8054ty1 c8054ty1;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objQ2;
        InterfaceC6123mk1 interfaceC6123mk1;
        long jP;
        boolean z7;
        long j3;
        long jP2;
        boolean zG;
        Object objQ3;
        Object obj2;
        boolean z8;
        boolean zG2;
        Object objQ4;
        long j4;
        int i11;
        InterfaceC3170bi1 interfaceC3170bi4;
        BO1 bo1V;
        c7639sQ.d0(-409542181);
        if ((i2 & 14) == 0) {
            i4 = (c7639sQ.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            i4 |= c7639sQ.g(za2) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i12 = i3 & 8;
        if (i12 == 0) {
            if ((i2 & 7168) == 0) {
                interfaceC3170bi2 = interfaceC3170bi1;
                i4 |= c7639sQ.g(interfaceC3170bi2) ? 2048 : 1024;
            }
            if ((57344 & i2) == 0) {
                if ((i3 & 16) == 0) {
                    i5 = i;
                    int i13 = c7639sQ.e(i5) ? 16384 : 8192;
                    i4 |= i13;
                } else {
                    i5 = i;
                }
                i4 |= i13;
            } else {
                i5 = i;
            }
            i6 = i4 | 196608;
            if ((374491 & i6) == 74898 || !c7639sQ.F()) {
                c7639sQ.X();
                if ((i2 & 1) != 0 || c7639sQ.D()) {
                    if (i12 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if ((i3 & 16) != 0) {
                        i6 &= -57345;
                        i5 = 3;
                    }
                    i7 = i6;
                    interfaceC3170bi2 = interfaceC3170bi3;
                    i8 = i5;
                    jM = Xa3.m(9);
                } else {
                    c7639sQ.V();
                    if ((i3 & 16) != 0) {
                        i6 &= -57345;
                    }
                    jM = j2;
                    i7 = i6;
                    i8 = i5;
                }
                c7639sQ.s();
                c7639sQ.b0(526684153);
                i9 = i7 & 14;
                if (i9 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                i10 = i7 & 112;
                if (i10 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z | z2;
                objQ = c7639sQ.Q();
                obj = C6300nQ.a;
                if (z3 || objQ == obj) {
                    objQ = Xe3.c(1.0f);
                    c7639sQ.l0(objQ);
                }
                c8054ty1 = (C8054ty1) objQ;
                c7639sQ.r(false);
                c7639sQ.b0(526686295);
                if (i9 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (i10 == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z4 | z5;
                objQ2 = c7639sQ.Q();
                if (z6 || objQ2 == obj) {
                    objQ2 = T03.h(Boolean.FALSE, H53.Y);
                    c7639sQ.l0(objQ2);
                }
                interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
                c7639sQ.r(false);
                C7192qj2 c7192qj2 = za2.a;
                InterfaceC3170bi1 interfaceC3170bi5 = interfaceC3170bi2;
                long j5 = c7192qj2.b;
                float fH = c8054ty1.h();
                Xa3.j(j5);
                int i14 = i7;
                long jP3 = Xa3.p(C3298cB2.c(j5) * fH, j5 & 1095216660480L);
                jP = c7192qj2.h;
                if (!Xa3.n(jP)) {
                    float fH2 = c8054ty1.h();
                    Xa3.j(jP);
                    jP = Xa3.p(C3298cB2.c(jP) * fH2, jP & 1095216660480L);
                }
                long j6 = jP;
                C7518ry1 c7518ry1 = za2.b;
                z7 = !Xa3.n(c7518ry1.c);
                j3 = c7518ry1.c;
                if (z7) {
                    float fH3 = c8054ty1.h();
                    Xa3.j(j3);
                    jP2 = Xa3.p(C3298cB2.c(j3) * fH3, j3 & 1095216660480L);
                } else {
                    jP2 = j3;
                }
                int i15 = i8;
                ZA2 za2B = ZA2.b(za2, 0L, jP3, null, null, null, null, j6, null, 0, jP2, null, null, 16646013);
                c7639sQ.b0(526704644);
                zG = c7639sQ.g(interfaceC6123mk1);
                objQ3 = c7639sQ.Q();
                if (zG) {
                    obj2 = obj;
                } else {
                    obj2 = obj;
                    if (objQ3 == obj2) {
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1C = androidx.compose.ui.draw.a.c(interfaceC3170bi5, (InterfaceC0139Bi0) objQ3);
                    C9131xz2 c9131xz2 = new C9131xz2(i15);
                    c7639sQ.b0(526706444);
                    if (i10 == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zG2 = z8 | c7639sQ.g(c8054ty1) | ((458752 & i14) == 131072) | c7639sQ.g(interfaceC6123mk1);
                    objQ4 = c7639sQ.Q();
                    if (zG2 || objQ4 == obj2) {
                        Object c5881lr = new C5881lr(1, jM, za2, c8054ty1, interfaceC6123mk1);
                        c7639sQ.l0(c5881lr);
                        objQ4 = c5881lr;
                    }
                    c7639sQ.r(false);
                    DA2.b(str, interfaceC3170bi1C, j, 0L, null, null, null, 0L, null, c9131xz2, 0L, 1, false, 1, 0, (InterfaceC0139Bi0) objQ4, za2B, c7639sQ, (i14 & 910) | ((i14 << 15) & 1879048192), 3504, 17912);
                    j4 = jM;
                    i11 = i15;
                    interfaceC3170bi4 = interfaceC3170bi5;
                }
                objQ3 = new C1770Ra0(interfaceC6123mk1, 7);
                c7639sQ.l0(objQ3);
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1C2 = androidx.compose.ui.draw.a.c(interfaceC3170bi5, (InterfaceC0139Bi0) objQ3);
                C9131xz2 c9131xz3 = new C9131xz2(i15);
                c7639sQ.b0(526706444);
                if (i10 == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zG2 = z8 | c7639sQ.g(c8054ty1) | ((458752 & i14) == 131072) | c7639sQ.g(interfaceC6123mk1);
                objQ4 = c7639sQ.Q();
                if (zG2) {
                    Object c5881lr2 = new C5881lr(1, jM, za2, c8054ty1, interfaceC6123mk1);
                    c7639sQ.l0(c5881lr2);
                    objQ4 = c5881lr2;
                } else {
                    Object c5881lr3 = new C5881lr(1, jM, za2, c8054ty1, interfaceC6123mk1);
                    c7639sQ.l0(c5881lr3);
                    objQ4 = c5881lr3;
                }
                c7639sQ.r(false);
                DA2.b(str, interfaceC3170bi1C2, j, 0L, null, null, null, 0L, null, c9131xz3, 0L, 1, false, 1, 0, (InterfaceC0139Bi0) objQ4, za2B, c7639sQ, (i14 & 910) | ((i14 << 15) & 1879048192), 3504, 17912);
                j4 = jM;
                i11 = i15;
                interfaceC3170bi4 = interfaceC3170bi5;
            } else {
                c7639sQ.V();
                j4 = j2;
                i11 = i5;
                interfaceC3170bi4 = interfaceC3170bi2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C2554Yo0(str, za2, j, interfaceC3170bi4, i11, j4, i2, i3);
            }
        }
        i4 |= 3072;
        interfaceC3170bi2 = interfaceC3170bi1;
        if ((57344 & i2) == 0) {
            if ((i3 & 16) == 0) {
                i5 = i;
                if (c7639sQ.e(i5)) {
                }
                i4 |= i13;
            } else {
                i5 = i;
            }
            i4 |= i13;
        } else {
            i5 = i;
        }
        i6 = i4 | 196608;
        if ((374491 & i6) == 74898) {
            c7639sQ.X();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i3 & 16) != 0) {
                    i6 &= -57345;
                    i5 = 3;
                }
                i7 = i6;
                interfaceC3170bi2 = interfaceC3170bi3;
                i8 = i5;
                jM = Xa3.m(9);
            } else {
                if (i12 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i3 & 16) != 0) {
                    i6 &= -57345;
                    i5 = 3;
                }
                i7 = i6;
                interfaceC3170bi2 = interfaceC3170bi3;
                i8 = i5;
                jM = Xa3.m(9);
            }
            c7639sQ.s();
            c7639sQ.b0(526684153);
            i9 = i7 & 14;
            if (i9 == 4) {
                z = true;
            } else {
                z = false;
            }
            i10 = i7 & 112;
            if (i10 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z | z2;
            objQ = c7639sQ.Q();
            obj = C6300nQ.a;
            if (z3) {
                objQ = Xe3.c(1.0f);
                c7639sQ.l0(objQ);
            } else {
                objQ = Xe3.c(1.0f);
                c7639sQ.l0(objQ);
            }
            c8054ty1 = (C8054ty1) objQ;
            c7639sQ.r(false);
            c7639sQ.b0(526686295);
            if (i9 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i10 == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z4 | z5;
            objQ2 = c7639sQ.Q();
            if (z6) {
                objQ2 = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ2);
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            c7639sQ.r(false);
            C7192qj2 c7192qj3 = za2.a;
            InterfaceC3170bi1 interfaceC3170bi6 = interfaceC3170bi2;
            long j7 = c7192qj3.b;
            float fH4 = c8054ty1.h();
            Xa3.j(j7);
            int i16 = i7;
            long jP4 = Xa3.p(C3298cB2.c(j7) * fH4, j7 & 1095216660480L);
            jP = c7192qj3.h;
            if (!Xa3.n(jP)) {
                float fH5 = c8054ty1.h();
                Xa3.j(jP);
                jP = Xa3.p(C3298cB2.c(jP) * fH5, jP & 1095216660480L);
            }
            long j8 = jP;
            C7518ry1 c7518ry2 = za2.b;
            z7 = !Xa3.n(c7518ry2.c);
            j3 = c7518ry2.c;
            if (z7) {
                float fH6 = c8054ty1.h();
                Xa3.j(j3);
                jP2 = Xa3.p(C3298cB2.c(j3) * fH6, j3 & 1095216660480L);
            } else {
                jP2 = j3;
            }
            int i17 = i8;
            ZA2 za2B2 = ZA2.b(za2, 0L, jP4, null, null, null, null, j8, null, 0, jP2, null, null, 16646013);
            c7639sQ.b0(526704644);
            zG = c7639sQ.g(interfaceC6123mk1);
            objQ3 = c7639sQ.Q();
            if (zG) {
                obj2 = obj;
                if (objQ3 == obj2) {
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1C3 = androidx.compose.ui.draw.a.c(interfaceC3170bi6, (InterfaceC0139Bi0) objQ3);
                C9131xz2 c9131xz4 = new C9131xz2(i17);
                c7639sQ.b0(526706444);
                if (i10 == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zG2 = z8 | c7639sQ.g(c8054ty1) | ((458752 & i16) == 131072) | c7639sQ.g(interfaceC6123mk1);
                objQ4 = c7639sQ.Q();
                if (zG2) {
                    Object c5881lr4 = new C5881lr(1, jM, za2, c8054ty1, interfaceC6123mk1);
                    c7639sQ.l0(c5881lr4);
                    objQ4 = c5881lr4;
                } else {
                    Object c5881lr5 = new C5881lr(1, jM, za2, c8054ty1, interfaceC6123mk1);
                    c7639sQ.l0(c5881lr5);
                    objQ4 = c5881lr5;
                }
                c7639sQ.r(false);
                DA2.b(str, interfaceC3170bi1C3, j, 0L, null, null, null, 0L, null, c9131xz4, 0L, 1, false, 1, 0, (InterfaceC0139Bi0) objQ4, za2B2, c7639sQ, (i16 & 910) | ((i16 << 15) & 1879048192), 3504, 17912);
                j4 = jM;
                i11 = i17;
                interfaceC3170bi4 = interfaceC3170bi6;
            } else {
                obj2 = obj;
            }
            objQ3 = new C1770Ra0(interfaceC6123mk1, 7);
            c7639sQ.l0(objQ3);
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1C4 = androidx.compose.ui.draw.a.c(interfaceC3170bi6, (InterfaceC0139Bi0) objQ3);
            C9131xz2 c9131xz5 = new C9131xz2(i17);
            c7639sQ.b0(526706444);
            if (i10 == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            zG2 = z8 | c7639sQ.g(c8054ty1) | ((458752 & i16) == 131072) | c7639sQ.g(interfaceC6123mk1);
            objQ4 = c7639sQ.Q();
            if (zG2) {
                Object c5881lr6 = new C5881lr(1, jM, za2, c8054ty1, interfaceC6123mk1);
                c7639sQ.l0(c5881lr6);
                objQ4 = c5881lr6;
            } else {
                Object c5881lr7 = new C5881lr(1, jM, za2, c8054ty1, interfaceC6123mk1);
                c7639sQ.l0(c5881lr7);
                objQ4 = c5881lr7;
            }
            c7639sQ.r(false);
            DA2.b(str, interfaceC3170bi1C4, j, 0L, null, null, null, 0L, null, c9131xz5, 0L, 1, false, 1, 0, (InterfaceC0139Bi0) objQ4, za2B2, c7639sQ, (i16 & 910) | ((i16 << 15) & 1879048192), 3504, 17912);
            j4 = jM;
            i11 = i17;
            interfaceC3170bi4 = interfaceC3170bi6;
        } else {
            c7639sQ.X();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i3 & 16) != 0) {
                    i6 &= -57345;
                    i5 = 3;
                }
                i7 = i6;
                interfaceC3170bi2 = interfaceC3170bi3;
                i8 = i5;
                jM = Xa3.m(9);
            } else {
                if (i12 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i3 & 16) != 0) {
                    i6 &= -57345;
                    i5 = 3;
                }
                i7 = i6;
                interfaceC3170bi2 = interfaceC3170bi3;
                i8 = i5;
                jM = Xa3.m(9);
            }
            c7639sQ.s();
            c7639sQ.b0(526684153);
            i9 = i7 & 14;
            if (i9 == 4) {
                z = true;
            } else {
                z = false;
            }
            i10 = i7 & 112;
            if (i10 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z | z2;
            objQ = c7639sQ.Q();
            obj = C6300nQ.a;
            if (z3) {
                objQ = Xe3.c(1.0f);
                c7639sQ.l0(objQ);
            } else {
                objQ = Xe3.c(1.0f);
                c7639sQ.l0(objQ);
            }
            c8054ty1 = (C8054ty1) objQ;
            c7639sQ.r(false);
            c7639sQ.b0(526686295);
            if (i9 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i10 == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z4 | z5;
            objQ2 = c7639sQ.Q();
            if (z6) {
                objQ2 = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ2);
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            c7639sQ.r(false);
            C7192qj2 c7192qj4 = za2.a;
            InterfaceC3170bi1 interfaceC3170bi7 = interfaceC3170bi2;
            long j9 = c7192qj4.b;
            float fH7 = c8054ty1.h();
            Xa3.j(j9);
            int i18 = i7;
            long jP5 = Xa3.p(C3298cB2.c(j9) * fH7, j9 & 1095216660480L);
            jP = c7192qj4.h;
            if (!Xa3.n(jP)) {
                float fH8 = c8054ty1.h();
                Xa3.j(jP);
                jP = Xa3.p(C3298cB2.c(jP) * fH8, jP & 1095216660480L);
            }
            long j10 = jP;
            C7518ry1 c7518ry3 = za2.b;
            z7 = !Xa3.n(c7518ry3.c);
            j3 = c7518ry3.c;
            if (z7) {
                float fH9 = c8054ty1.h();
                Xa3.j(j3);
                jP2 = Xa3.p(C3298cB2.c(j3) * fH9, j3 & 1095216660480L);
            } else {
                jP2 = j3;
            }
            int i19 = i8;
            ZA2 za2B3 = ZA2.b(za2, 0L, jP5, null, null, null, null, j10, null, 0, jP2, null, null, 16646013);
            c7639sQ.b0(526704644);
            zG = c7639sQ.g(interfaceC6123mk1);
            objQ3 = c7639sQ.Q();
            if (zG) {
                obj2 = obj;
                if (objQ3 == obj2) {
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1C5 = androidx.compose.ui.draw.a.c(interfaceC3170bi7, (InterfaceC0139Bi0) objQ3);
                C9131xz2 c9131xz6 = new C9131xz2(i19);
                c7639sQ.b0(526706444);
                if (i10 == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zG2 = z8 | c7639sQ.g(c8054ty1) | ((458752 & i18) == 131072) | c7639sQ.g(interfaceC6123mk1);
                objQ4 = c7639sQ.Q();
                if (zG2) {
                    Object c5881lr8 = new C5881lr(1, jM, za2, c8054ty1, interfaceC6123mk1);
                    c7639sQ.l0(c5881lr8);
                    objQ4 = c5881lr8;
                } else {
                    Object c5881lr9 = new C5881lr(1, jM, za2, c8054ty1, interfaceC6123mk1);
                    c7639sQ.l0(c5881lr9);
                    objQ4 = c5881lr9;
                }
                c7639sQ.r(false);
                DA2.b(str, interfaceC3170bi1C5, j, 0L, null, null, null, 0L, null, c9131xz6, 0L, 1, false, 1, 0, (InterfaceC0139Bi0) objQ4, za2B3, c7639sQ, (i18 & 910) | ((i18 << 15) & 1879048192), 3504, 17912);
                j4 = jM;
                i11 = i19;
                interfaceC3170bi4 = interfaceC3170bi7;
            } else {
                obj2 = obj;
            }
            objQ3 = new C1770Ra0(interfaceC6123mk1, 7);
            c7639sQ.l0(objQ3);
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1C6 = androidx.compose.ui.draw.a.c(interfaceC3170bi7, (InterfaceC0139Bi0) objQ3);
            C9131xz2 c9131xz7 = new C9131xz2(i19);
            c7639sQ.b0(526706444);
            if (i10 == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            zG2 = z8 | c7639sQ.g(c8054ty1) | ((458752 & i18) == 131072) | c7639sQ.g(interfaceC6123mk1);
            objQ4 = c7639sQ.Q();
            if (zG2) {
                Object c5881lr10 = new C5881lr(1, jM, za2, c8054ty1, interfaceC6123mk1);
                c7639sQ.l0(c5881lr10);
                objQ4 = c5881lr10;
            } else {
                Object c5881lr11 = new C5881lr(1, jM, za2, c8054ty1, interfaceC6123mk1);
                c7639sQ.l0(c5881lr11);
                objQ4 = c5881lr11;
            }
            c7639sQ.r(false);
            DA2.b(str, interfaceC3170bi1C6, j, 0L, null, null, null, 0L, null, c9131xz7, 0L, 1, false, 1, 0, (InterfaceC0139Bi0) objQ4, za2B3, c7639sQ, (i18 & 910) | ((i18 << 15) & 1879048192), 3504, 17912);
            j4 = jM;
            i11 = i19;
            interfaceC3170bi4 = interfaceC3170bi7;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2554Yo0(str, za2, j, interfaceC3170bi4, i11, j4, i2, i3);
        }
    }

    public static final void c(long j, float f, float f2, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(603471630);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.d(f) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.d(f2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "gzPulse"), 0.0f, 1.0f, Ea3.d(Ea3.h(1400, 0, AbstractC6207n40.d, 2), 1, 4), "gzPulseP", c7639sQ, 29112, 0);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f);
            c7639sQ.b0(502818394);
            boolean zG = c7639sQ.g(c9184yA0C) | ((i3 & 14) == 4) | ((i3 & 896) == 256);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C2658Zo0(c9184yA0C, j, f2);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC1837Rr.a(androidx.compose.ui.draw.a.a(interfaceC3170bi1L, (InterfaceC0139Bi0) objQ), c7639sQ, 0);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2930ap0(j, f, f2, interfaceC3170bi2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0139  */
    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0144  */
    /* JADX WARN: Code duplicated, block: B:109:0x0149  */
    /* JADX WARN: Code duplicated, block: B:112:0x014e  */
    /* JADX WARN: Code duplicated, block: B:114:0x015b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0165  */
    /* JADX WARN: Code duplicated, block: B:117:0x016e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0172  */
    /* JADX WARN: Code duplicated, block: B:120:0x0175  */
    /* JADX WARN: Code duplicated, block: B:123:0x0184  */
    /* JADX WARN: Code duplicated, block: B:124:0x0190  */
    /* JADX WARN: Code duplicated, block: B:127:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:133:0x01db  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:139:0x0215  */
    /* JADX WARN: Code duplicated, block: B:141:0x0224  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:90:0x0110  */
    /* JADX WARN: Code duplicated, block: B:92:0x011a  */
    public static final void d(InterfaceC3170bi1 interfaceC3170bi1, float f, long j, C6685or c6685or, InterfaceC1967Sx1 interfaceC1967Sx1, InterfaceC7451ri interfaceC7451ri, W8 w8, JN jn, C7639sQ c7639sQ, int i, int i2) {
        InterfaceC3170bi1 interfaceC3170bi2;
        int i3;
        float f2;
        long j2;
        C6685or c6685orA;
        int i4;
        InterfaceC1967Sx1 c2175Ux1;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        InterfaceC3170bi1 borderModifierNodeElement;
        long j3;
        InterfaceC7451ri interfaceC7451riG;
        W8 w9;
        QW1 qw1B;
        int i11;
        MM mmA;
        int i12;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        W8 w10;
        float f3;
        C6685or c6685or2;
        InterfaceC1967Sx1 interfaceC1967Sx2;
        long j4;
        InterfaceC7451ri interfaceC7451ri2;
        InterfaceC3170bi1 interfaceC3170bi3;
        BO1 bo1V;
        int i13;
        c7639sQ.d0(192386593);
        int i14 = i2 & 1;
        if (i14 != 0) {
            i3 = i | 6;
            interfaceC3170bi2 = interfaceC3170bi1;
        } else if ((i & 14) == 0) {
            interfaceC3170bi2 = interfaceC3170bi1;
            i3 = (c7639sQ.g(interfaceC3170bi2) ? 4 : 2) | i;
        } else {
            interfaceC3170bi2 = interfaceC3170bi1;
            i3 = i;
        }
        int i15 = i2 & 2;
        if (i15 == 0) {
            if ((i & 112) == 0) {
                f2 = f;
                i3 |= c7639sQ.d(f2) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                if ((i2 & 4) == 0) {
                    j2 = j;
                    int i16 = c7639sQ.f(j2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    i3 |= i16;
                } else {
                    j2 = j;
                }
                i3 |= i16;
            } else {
                j2 = j;
            }
            if ((i & 7168) == 0) {
                if ((i2 & 8) == 0) {
                    c6685orA = c6685or;
                    int i17 = c7639sQ.g(c6685orA) ? 2048 : 1024;
                    i3 |= i17;
                } else {
                    c6685orA = c6685or;
                }
                i3 |= i17;
            } else {
                c6685orA = c6685or;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((57344 & i) == 0) {
                    c2175Ux1 = interfaceC1967Sx1;
                    if (c7639sQ.g(c2175Ux1)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    i3 |= 196608;
                } else if ((i & 458752) == 0) {
                    if (c7639sQ.g(interfaceC7451ri)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (c7639sQ.g(w8)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i & 29360128) == 0) {
                    if (c7639sQ.i(jn)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                if ((i3 & 23967451) == 4793490 || !c7639sQ.F()) {
                    c7639sQ.X();
                    i10 = i & 1;
                    borderModifierNodeElement = C2527Yh1.b;
                    if (i10 != 0 || c7639sQ.D()) {
                        if (i14 != 0) {
                            interfaceC3170bi2 = borderModifierNodeElement;
                        }
                        if (i15 != 0) {
                            f2 = AbstractC0039Aj0.A;
                        }
                        if ((i2 & 4) != 0) {
                            j3 = C0247Cj0.b;
                            i3 &= -897;
                        } else {
                            j3 = j2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                        }
                        if (i4 != 0) {
                            float f4 = AbstractC0039Aj0.B;
                            c2175Ux1 = new C2175Ux1(f4, f4, f4, f4);
                        }
                        if (i6 != 0) {
                            Ki3 ki3 = AbstractC8255ui.a;
                            interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                        } else {
                            interfaceC7451riG = interfaceC7451ri;
                        }
                        if (i8 != 0) {
                            w9 = C8289uq0.a0;
                        } else {
                            w9 = w8;
                        }
                    } else {
                        c7639sQ.V();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        interfaceC7451riG = interfaceC7451ri;
                        w9 = w8;
                        j3 = j2;
                    }
                    c7639sQ.s();
                    qw1B = RW1.b(f2);
                    InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi2, j3, qw1B);
                    if (c6685orA != null) {
                        borderModifierNodeElement = new BorderModifierNodeElement(c6685orA.a, c6685orA.b, qw1B);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1L = androidx.compose.foundation.layout.a.l(interfaceC3170bi1B.k(borderModifierNodeElement), c2175Ux1);
                    i11 = (i3 >> 12) & 8176;
                    mmA = KM.a(interfaceC7451riG, w9, c7639sQ, (i11 >> 3) & 126);
                    i12 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L);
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
                    Ve3.g(c7639sQ, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i12))) {
                        AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    jn.i(NM.a, c7639sQ, Integer.valueOf(((i11 >> 6) & 112) | 6));
                    c7639sQ.r(true);
                    w10 = w9;
                    f3 = f2;
                    c6685or2 = c6685orA;
                    interfaceC1967Sx2 = c2175Ux1;
                    j4 = j3;
                    InterfaceC3170bi1 interfaceC3170bi4 = interfaceC3170bi2;
                    interfaceC7451ri2 = interfaceC7451riG;
                    interfaceC3170bi3 = interfaceC3170bi4;
                } else {
                    c7639sQ.V();
                    w10 = w8;
                    interfaceC3170bi3 = interfaceC3170bi2;
                    f3 = f2;
                    j4 = j2;
                    c6685or2 = c6685orA;
                    interfaceC1967Sx2 = c2175Ux1;
                    interfaceC7451ri2 = interfaceC7451ri;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C3198bp0(interfaceC3170bi3, f3, j4, c6685or2, interfaceC1967Sx2, interfaceC7451ri2, w10, jn, i, i2);
                }
            }
            i3 |= 24576;
            c2175Ux1 = interfaceC1967Sx1;
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= 196608;
            } else if ((i & 458752) == 0) {
                if (c7639sQ.g(interfaceC7451ri)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (c7639sQ.g(w8)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            if ((i & 29360128) == 0) {
                if (c7639sQ.i(jn)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            if ((i3 & 23967451) == 4793490) {
                c7639sQ.X();
                i10 = i & 1;
                borderModifierNodeElement = C2527Yh1.b;
                if (i10 != 0) {
                    if (i14 != 0) {
                        interfaceC3170bi2 = borderModifierNodeElement;
                    }
                    if (i15 != 0) {
                        f2 = AbstractC0039Aj0.A;
                    }
                    if ((i2 & 4) != 0) {
                        j3 = C0247Cj0.b;
                        i3 &= -897;
                    } else {
                        j3 = j2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                    }
                    if (i4 != 0) {
                        float f5 = AbstractC0039Aj0.B;
                        c2175Ux1 = new C2175Ux1(f5, f5, f5, f5);
                    }
                    if (i6 != 0) {
                        Ki3 ki4 = AbstractC8255ui.a;
                        interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                    } else {
                        interfaceC7451riG = interfaceC7451ri;
                    }
                    if (i8 != 0) {
                        w9 = C8289uq0.a0;
                    } else {
                        w9 = w8;
                    }
                } else {
                    if (i14 != 0) {
                        interfaceC3170bi2 = borderModifierNodeElement;
                    }
                    if (i15 != 0) {
                        f2 = AbstractC0039Aj0.A;
                    }
                    if ((i2 & 4) != 0) {
                        j3 = C0247Cj0.b;
                        i3 &= -897;
                    } else {
                        j3 = j2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                    }
                    if (i4 != 0) {
                        float f6 = AbstractC0039Aj0.B;
                        c2175Ux1 = new C2175Ux1(f6, f6, f6, f6);
                    }
                    if (i6 != 0) {
                        Ki3 ki5 = AbstractC8255ui.a;
                        interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                    } else {
                        interfaceC7451riG = interfaceC7451ri;
                    }
                    if (i8 != 0) {
                        w9 = C8289uq0.a0;
                    } else {
                        w9 = w8;
                    }
                }
                c7639sQ.s();
                qw1B = RW1.b(f2);
                InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(interfaceC3170bi2, j3, qw1B);
                if (c6685orA != null) {
                    borderModifierNodeElement = new BorderModifierNodeElement(c6685orA.a, c6685orA.b, qw1B);
                }
                InterfaceC3170bi1 interfaceC3170bi1L2 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1B2.k(borderModifierNodeElement), c2175Ux1);
                i11 = (i3 >> 12) & 8176;
                mmA = KM.a(interfaceC7451riG, w9, c7639sQ, (i11 >> 3) & 126);
                i12 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L2);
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
                Ve3.g(c7639sQ, C4962iQ.f, mmA);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                } else {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                jn.i(NM.a, c7639sQ, Integer.valueOf(((i11 >> 6) & 112) | 6));
                c7639sQ.r(true);
                w10 = w9;
                f3 = f2;
                c6685or2 = c6685orA;
                interfaceC1967Sx2 = c2175Ux1;
                j4 = j3;
                InterfaceC3170bi1 interfaceC3170bi5 = interfaceC3170bi2;
                interfaceC7451ri2 = interfaceC7451riG;
                interfaceC3170bi3 = interfaceC3170bi5;
            } else {
                c7639sQ.X();
                i10 = i & 1;
                borderModifierNodeElement = C2527Yh1.b;
                if (i10 != 0) {
                    if (i14 != 0) {
                        interfaceC3170bi2 = borderModifierNodeElement;
                    }
                    if (i15 != 0) {
                        f2 = AbstractC0039Aj0.A;
                    }
                    if ((i2 & 4) != 0) {
                        j3 = C0247Cj0.b;
                        i3 &= -897;
                    } else {
                        j3 = j2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                    }
                    if (i4 != 0) {
                        float f7 = AbstractC0039Aj0.B;
                        c2175Ux1 = new C2175Ux1(f7, f7, f7, f7);
                    }
                    if (i6 != 0) {
                        Ki3 ki6 = AbstractC8255ui.a;
                        interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                    } else {
                        interfaceC7451riG = interfaceC7451ri;
                    }
                    if (i8 != 0) {
                        w9 = C8289uq0.a0;
                    } else {
                        w9 = w8;
                    }
                } else {
                    if (i14 != 0) {
                        interfaceC3170bi2 = borderModifierNodeElement;
                    }
                    if (i15 != 0) {
                        f2 = AbstractC0039Aj0.A;
                    }
                    if ((i2 & 4) != 0) {
                        j3 = C0247Cj0.b;
                        i3 &= -897;
                    } else {
                        j3 = j2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                    }
                    if (i4 != 0) {
                        float f8 = AbstractC0039Aj0.B;
                        c2175Ux1 = new C2175Ux1(f8, f8, f8, f8);
                    }
                    if (i6 != 0) {
                        Ki3 ki7 = AbstractC8255ui.a;
                        interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                    } else {
                        interfaceC7451riG = interfaceC7451ri;
                    }
                    if (i8 != 0) {
                        w9 = C8289uq0.a0;
                    } else {
                        w9 = w8;
                    }
                }
                c7639sQ.s();
                qw1B = RW1.b(f2);
                InterfaceC3170bi1 interfaceC3170bi1B3 = a.b(interfaceC3170bi2, j3, qw1B);
                if (c6685orA != null) {
                    borderModifierNodeElement = new BorderModifierNodeElement(c6685orA.a, c6685orA.b, qw1B);
                }
                InterfaceC3170bi1 interfaceC3170bi1L3 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1B3.k(borderModifierNodeElement), c2175Ux1);
                i11 = (i3 >> 12) & 8176;
                mmA = KM.a(interfaceC7451riG, w9, c7639sQ, (i11 >> 3) & 126);
                i12 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L3);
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
                Ve3.g(c7639sQ, C4962iQ.f, mmA);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                } else {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                jn.i(NM.a, c7639sQ, Integer.valueOf(((i11 >> 6) & 112) | 6));
                c7639sQ.r(true);
                w10 = w9;
                f3 = f2;
                c6685or2 = c6685orA;
                interfaceC1967Sx2 = c2175Ux1;
                j4 = j3;
                InterfaceC3170bi1 interfaceC3170bi6 = interfaceC3170bi2;
                interfaceC7451ri2 = interfaceC7451riG;
                interfaceC3170bi3 = interfaceC3170bi6;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3198bp0(interfaceC3170bi3, f3, j4, c6685or2, interfaceC1967Sx2, interfaceC7451ri2, w10, jn, i, i2);
            }
        }
        i3 |= 48;
        f2 = f;
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                j2 = j;
                if (c7639sQ.f(j2)) {
                }
                i3 |= i16;
            } else {
                j2 = j;
            }
            i3 |= i16;
        } else {
            j2 = j;
        }
        if ((i & 7168) == 0) {
            if ((i2 & 8) == 0) {
                c6685orA = c6685or;
                if (c7639sQ.g(c6685orA)) {
                }
                i3 |= i17;
            } else {
                c6685orA = c6685or;
            }
            i3 |= i17;
        } else {
            c6685orA = c6685or;
        }
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((57344 & i) == 0) {
                c2175Ux1 = interfaceC1967Sx1;
                if (c7639sQ.g(c2175Ux1)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= 196608;
            } else if ((i & 458752) == 0) {
                if (c7639sQ.g(interfaceC7451ri)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (c7639sQ.g(w8)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            if ((i & 29360128) == 0) {
                if (c7639sQ.i(jn)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            if ((i3 & 23967451) == 4793490) {
                c7639sQ.X();
                i10 = i & 1;
                borderModifierNodeElement = C2527Yh1.b;
                if (i10 != 0) {
                    if (i14 != 0) {
                        interfaceC3170bi2 = borderModifierNodeElement;
                    }
                    if (i15 != 0) {
                        f2 = AbstractC0039Aj0.A;
                    }
                    if ((i2 & 4) != 0) {
                        j3 = C0247Cj0.b;
                        i3 &= -897;
                    } else {
                        j3 = j2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                    }
                    if (i4 != 0) {
                        float f9 = AbstractC0039Aj0.B;
                        c2175Ux1 = new C2175Ux1(f9, f9, f9, f9);
                    }
                    if (i6 != 0) {
                        Ki3 ki8 = AbstractC8255ui.a;
                        interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                    } else {
                        interfaceC7451riG = interfaceC7451ri;
                    }
                    if (i8 != 0) {
                        w9 = C8289uq0.a0;
                    } else {
                        w9 = w8;
                    }
                } else {
                    if (i14 != 0) {
                        interfaceC3170bi2 = borderModifierNodeElement;
                    }
                    if (i15 != 0) {
                        f2 = AbstractC0039Aj0.A;
                    }
                    if ((i2 & 4) != 0) {
                        j3 = C0247Cj0.b;
                        i3 &= -897;
                    } else {
                        j3 = j2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                    }
                    if (i4 != 0) {
                        float f10 = AbstractC0039Aj0.B;
                        c2175Ux1 = new C2175Ux1(f10, f10, f10, f10);
                    }
                    if (i6 != 0) {
                        Ki3 ki9 = AbstractC8255ui.a;
                        interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                    } else {
                        interfaceC7451riG = interfaceC7451ri;
                    }
                    if (i8 != 0) {
                        w9 = C8289uq0.a0;
                    } else {
                        w9 = w8;
                    }
                }
                c7639sQ.s();
                qw1B = RW1.b(f2);
                InterfaceC3170bi1 interfaceC3170bi1B4 = a.b(interfaceC3170bi2, j3, qw1B);
                if (c6685orA != null) {
                    borderModifierNodeElement = new BorderModifierNodeElement(c6685orA.a, c6685orA.b, qw1B);
                }
                InterfaceC3170bi1 interfaceC3170bi1L4 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1B4.k(borderModifierNodeElement), c2175Ux1);
                i11 = (i3 >> 12) & 8176;
                mmA = KM.a(interfaceC7451riG, w9, c7639sQ, (i11 >> 3) & 126);
                i12 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L4);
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
                Ve3.g(c7639sQ, C4962iQ.f, mmA);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                } else {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                jn.i(NM.a, c7639sQ, Integer.valueOf(((i11 >> 6) & 112) | 6));
                c7639sQ.r(true);
                w10 = w9;
                f3 = f2;
                c6685or2 = c6685orA;
                interfaceC1967Sx2 = c2175Ux1;
                j4 = j3;
                InterfaceC3170bi1 interfaceC3170bi7 = interfaceC3170bi2;
                interfaceC7451ri2 = interfaceC7451riG;
                interfaceC3170bi3 = interfaceC3170bi7;
            } else {
                c7639sQ.X();
                i10 = i & 1;
                borderModifierNodeElement = C2527Yh1.b;
                if (i10 != 0) {
                    if (i14 != 0) {
                        interfaceC3170bi2 = borderModifierNodeElement;
                    }
                    if (i15 != 0) {
                        f2 = AbstractC0039Aj0.A;
                    }
                    if ((i2 & 4) != 0) {
                        j3 = C0247Cj0.b;
                        i3 &= -897;
                    } else {
                        j3 = j2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                    }
                    if (i4 != 0) {
                        float f11 = AbstractC0039Aj0.B;
                        c2175Ux1 = new C2175Ux1(f11, f11, f11, f11);
                    }
                    if (i6 != 0) {
                        Ki3 ki10 = AbstractC8255ui.a;
                        interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                    } else {
                        interfaceC7451riG = interfaceC7451ri;
                    }
                    if (i8 != 0) {
                        w9 = C8289uq0.a0;
                    } else {
                        w9 = w8;
                    }
                } else {
                    if (i14 != 0) {
                        interfaceC3170bi2 = borderModifierNodeElement;
                    }
                    if (i15 != 0) {
                        f2 = AbstractC0039Aj0.A;
                    }
                    if ((i2 & 4) != 0) {
                        j3 = C0247Cj0.b;
                        i3 &= -897;
                    } else {
                        j3 = j2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                    }
                    if (i4 != 0) {
                        float f12 = AbstractC0039Aj0.B;
                        c2175Ux1 = new C2175Ux1(f12, f12, f12, f12);
                    }
                    if (i6 != 0) {
                        Ki3 ki11 = AbstractC8255ui.a;
                        interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                    } else {
                        interfaceC7451riG = interfaceC7451ri;
                    }
                    if (i8 != 0) {
                        w9 = C8289uq0.a0;
                    } else {
                        w9 = w8;
                    }
                }
                c7639sQ.s();
                qw1B = RW1.b(f2);
                InterfaceC3170bi1 interfaceC3170bi1B5 = a.b(interfaceC3170bi2, j3, qw1B);
                if (c6685orA != null) {
                    borderModifierNodeElement = new BorderModifierNodeElement(c6685orA.a, c6685orA.b, qw1B);
                }
                InterfaceC3170bi1 interfaceC3170bi1L5 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1B5.k(borderModifierNodeElement), c2175Ux1);
                i11 = (i3 >> 12) & 8176;
                mmA = KM.a(interfaceC7451riG, w9, c7639sQ, (i11 >> 3) & 126);
                i12 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L5);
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
                Ve3.g(c7639sQ, C4962iQ.f, mmA);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                } else {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                jn.i(NM.a, c7639sQ, Integer.valueOf(((i11 >> 6) & 112) | 6));
                c7639sQ.r(true);
                w10 = w9;
                f3 = f2;
                c6685or2 = c6685orA;
                interfaceC1967Sx2 = c2175Ux1;
                j4 = j3;
                InterfaceC3170bi1 interfaceC3170bi8 = interfaceC3170bi2;
                interfaceC7451ri2 = interfaceC7451riG;
                interfaceC3170bi3 = interfaceC3170bi8;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3198bp0(interfaceC3170bi3, f3, j4, c6685or2, interfaceC1967Sx2, interfaceC7451ri2, w10, jn, i, i2);
            }
        }
        i3 |= 24576;
        c2175Ux1 = interfaceC1967Sx1;
        i6 = i2 & 32;
        if (i6 != 0) {
            i3 |= 196608;
        } else if ((i & 458752) == 0) {
            if (c7639sQ.g(interfaceC7451ri)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i3 |= i7;
        }
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
        } else if ((i & 3670016) == 0) {
            if (c7639sQ.g(w8)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i3 |= i9;
        }
        if ((i & 29360128) == 0) {
            if (c7639sQ.i(jn)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i3 |= i13;
        }
        if ((i3 & 23967451) == 4793490) {
            c7639sQ.X();
            i10 = i & 1;
            borderModifierNodeElement = C2527Yh1.b;
            if (i10 != 0) {
                if (i14 != 0) {
                    interfaceC3170bi2 = borderModifierNodeElement;
                }
                if (i15 != 0) {
                    f2 = AbstractC0039Aj0.A;
                }
                if ((i2 & 4) != 0) {
                    j3 = C0247Cj0.b;
                    i3 &= -897;
                } else {
                    j3 = j2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                }
                if (i4 != 0) {
                    float f13 = AbstractC0039Aj0.B;
                    c2175Ux1 = new C2175Ux1(f13, f13, f13, f13);
                }
                if (i6 != 0) {
                    Ki3 ki12 = AbstractC8255ui.a;
                    interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                } else {
                    interfaceC7451riG = interfaceC7451ri;
                }
                if (i8 != 0) {
                    w9 = C8289uq0.a0;
                } else {
                    w9 = w8;
                }
            } else {
                if (i14 != 0) {
                    interfaceC3170bi2 = borderModifierNodeElement;
                }
                if (i15 != 0) {
                    f2 = AbstractC0039Aj0.A;
                }
                if ((i2 & 4) != 0) {
                    j3 = C0247Cj0.b;
                    i3 &= -897;
                } else {
                    j3 = j2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                }
                if (i4 != 0) {
                    float f14 = AbstractC0039Aj0.B;
                    c2175Ux1 = new C2175Ux1(f14, f14, f14, f14);
                }
                if (i6 != 0) {
                    Ki3 ki13 = AbstractC8255ui.a;
                    interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                } else {
                    interfaceC7451riG = interfaceC7451ri;
                }
                if (i8 != 0) {
                    w9 = C8289uq0.a0;
                } else {
                    w9 = w8;
                }
            }
            c7639sQ.s();
            qw1B = RW1.b(f2);
            InterfaceC3170bi1 interfaceC3170bi1B6 = a.b(interfaceC3170bi2, j3, qw1B);
            if (c6685orA != null) {
                borderModifierNodeElement = new BorderModifierNodeElement(c6685orA.a, c6685orA.b, qw1B);
            }
            InterfaceC3170bi1 interfaceC3170bi1L6 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1B6.k(borderModifierNodeElement), c2175Ux1);
            i11 = (i3 >> 12) & 8176;
            mmA = KM.a(interfaceC7451riG, w9, c7639sQ, (i11 >> 3) & 126);
            i12 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L6);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i12, c7639sQ, i12, mp);
            } else {
                AbstractC6494o8.n(i12, c7639sQ, i12, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.i(NM.a, c7639sQ, Integer.valueOf(((i11 >> 6) & 112) | 6));
            c7639sQ.r(true);
            w10 = w9;
            f3 = f2;
            c6685or2 = c6685orA;
            interfaceC1967Sx2 = c2175Ux1;
            j4 = j3;
            InterfaceC3170bi1 interfaceC3170bi9 = interfaceC3170bi2;
            interfaceC7451ri2 = interfaceC7451riG;
            interfaceC3170bi3 = interfaceC3170bi9;
        } else {
            c7639sQ.X();
            i10 = i & 1;
            borderModifierNodeElement = C2527Yh1.b;
            if (i10 != 0) {
                if (i14 != 0) {
                    interfaceC3170bi2 = borderModifierNodeElement;
                }
                if (i15 != 0) {
                    f2 = AbstractC0039Aj0.A;
                }
                if ((i2 & 4) != 0) {
                    j3 = C0247Cj0.b;
                    i3 &= -897;
                } else {
                    j3 = j2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                }
                if (i4 != 0) {
                    float f15 = AbstractC0039Aj0.B;
                    c2175Ux1 = new C2175Ux1(f15, f15, f15, f15);
                }
                if (i6 != 0) {
                    Ki3 ki14 = AbstractC8255ui.a;
                    interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                } else {
                    interfaceC7451riG = interfaceC7451ri;
                }
                if (i8 != 0) {
                    w9 = C8289uq0.a0;
                } else {
                    w9 = w8;
                }
            } else {
                if (i14 != 0) {
                    interfaceC3170bi2 = borderModifierNodeElement;
                }
                if (i15 != 0) {
                    f2 = AbstractC0039Aj0.A;
                }
                if ((i2 & 4) != 0) {
                    j3 = C0247Cj0.b;
                    i3 &= -897;
                } else {
                    j3 = j2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    c6685orA = AbstractC2889af3.a(1, C0247Cj0.g);
                }
                if (i4 != 0) {
                    float f16 = AbstractC0039Aj0.B;
                    c2175Ux1 = new C2175Ux1(f16, f16, f16, f16);
                }
                if (i6 != 0) {
                    Ki3 ki15 = AbstractC8255ui.a;
                    interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.C);
                } else {
                    interfaceC7451riG = interfaceC7451ri;
                }
                if (i8 != 0) {
                    w9 = C8289uq0.a0;
                } else {
                    w9 = w8;
                }
            }
            c7639sQ.s();
            qw1B = RW1.b(f2);
            InterfaceC3170bi1 interfaceC3170bi1B7 = a.b(interfaceC3170bi2, j3, qw1B);
            if (c6685orA != null) {
                borderModifierNodeElement = new BorderModifierNodeElement(c6685orA.a, c6685orA.b, qw1B);
            }
            InterfaceC3170bi1 interfaceC3170bi1L7 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1B7.k(borderModifierNodeElement), c2175Ux1);
            i11 = (i3 >> 12) & 8176;
            mmA = KM.a(interfaceC7451riG, w9, c7639sQ, (i11 >> 3) & 126);
            i12 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L7);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i12, c7639sQ, i12, mp);
            } else {
                AbstractC6494o8.n(i12, c7639sQ, i12, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.i(NM.a, c7639sQ, Integer.valueOf(((i11 >> 6) & 112) | 6));
            c7639sQ.r(true);
            w10 = w9;
            f3 = f2;
            c6685or2 = c6685orA;
            interfaceC1967Sx2 = c2175Ux1;
            j4 = j3;
            InterfaceC3170bi1 interfaceC3170bi10 = interfaceC3170bi2;
            interfaceC7451ri2 = interfaceC7451riG;
            interfaceC3170bi3 = interfaceC3170bi10;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3198bp0(interfaceC3170bi3, f3, j4, c6685or2, interfaceC1967Sx2, interfaceC7451ri2, w10, jn, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0125  */
    /* JADX WARN: Code duplicated, block: B:101:0x0127  */
    /* JADX WARN: Code duplicated, block: B:104:0x012c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0134  */
    /* JADX WARN: Code duplicated, block: B:107:0x0138  */
    /* JADX WARN: Code duplicated, block: B:108:0x013d  */
    /* JADX WARN: Code duplicated, block: B:111:0x016b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x018b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0198  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:131:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x0208  */
    /* JADX WARN: Code duplicated, block: B:135:0x021f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0222  */
    /* JADX WARN: Code duplicated, block: B:139:0x0236  */
    /* JADX WARN: Code duplicated, block: B:140:0x0240  */
    /* JADX WARN: Code duplicated, block: B:143:0x0253  */
    /* JADX WARN: Code duplicated, block: B:145:0x025f  */
    /* JADX WARN: Code duplicated, block: B:146:0x0261  */
    /* JADX WARN: Code duplicated, block: B:149:0x0268 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x026a  */
    /* JADX WARN: Code duplicated, block: B:152:0x027f  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:157:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:158:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:161:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:163:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:167:0x031b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0330  */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:90:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0115  */
    /* JADX WARN: Code duplicated, block: B:92:0x0117  */
    /* JADX WARN: Code duplicated, block: B:94:0x011a  */
    /* JADX WARN: Code duplicated, block: B:95:0x011c  */
    /* JADX WARN: Code duplicated, block: B:97:0x011f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0121  */
    /* JADX WARN: Failed to calculate best type for var: r35v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r35v0 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r35v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r35v0 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r35v0 sQ, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    public static final void e(InterfaceC0035Ai0 interfaceC0035Ai0, C4264fo0 c4264fo0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, Boolean bool, String str, InterfaceC1967Sx1 interfaceC1967Sx1, JN jn, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        C4264fo0 c4264fo1;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z5;
        boolean z6;
        Boolean bool2;
        String str2;
        InterfaceC1967Sx1 c2175Ux1;
        C4264fo0 c4264fo0A;
        Object objQ;
        C6536oI c6536oI;
        C1703Qj1 c1703Qj1;
        boolean z7;
        boolean z8;
        float f;
        C1722Qo0 c1722Qo0;
        InterfaceC3170bi1 interfaceC3170bi1B;
        InterfaceC3170bi1 interfaceC3170bi1D;
        boolean zG;
        Object objQ2;
        long j;
        E92 e92;
        C6685or c6685or;
        InterfaceC3170bi1 borderModifierNodeElement;
        String str3;
        boolean z9;
        C3118bX1 c3118bX1B;
        int i12;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        boolean z10;
        Boolean bool3;
        boolean z11;
        InterfaceC1967Sx1 interfaceC1967Sx2;
        boolean z12;
        Object objQ3;
        BO1 bo1V;
        int i13;
        c7639sQ.d0(1305653655);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            c4264fo1 = c4264fo0;
            i3 |= c7639sQ.g(c4264fo1) ? 32 : 16;
        } else {
            c4264fo1 = c4264fo0;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i14 = i2 & 8;
        if (i14 == 0) {
            if ((i & 7168) == 0) {
                z3 = z;
                i3 |= c7639sQ.h(z3) ? 2048 : 1024;
            }
            i4 = 16 & i2;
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
                i6 = 32 & i2;
                if (i6 != 0) {
                    i3 |= 196608;
                } else if ((i & 458752) == 0) {
                    if (c7639sQ.g(bool)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (c7639sQ.g(str)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                i10 = 128 & i2;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 29360128) == 0) {
                    if (c7639sQ.g(interfaceC1967Sx1)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i & 234881024) == 0) {
                    if (c7639sQ.i(jn)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i3 |= i13;
                }
                if ((i3 & 191739611) == 38347922 || !c7639sQ.F()) {
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i6 != 0) {
                        bool2 = null;
                    } else {
                        bool2 = bool;
                    }
                    if (i8 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i10 != 0) {
                        float f2 = 0;
                        c2175Ux1 = new C2175Ux1(f2, f2, f2, f2);
                    } else {
                        c2175Ux1 = interfaceC1967Sx1;
                    }
                    if (z5) {
                        c4264fo0A = c4264fo1;
                    } else {
                        C4264fo0 c4264fo2 = AbstractC4532go0.a;
                        c4264fo0A = C4264fo0.a(c4264fo0, C0247Cj0.c, C0247Cj0.k, C0247Cj0.B, null, 56);
                    }
                    c7639sQ.b0(369719783);
                    objQ = c7639sQ.Q();
                    c6536oI = C6300nQ.a;
                    if (objQ == c6536oI) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    c1703Qj1 = (C1703Qj1) objQ;
                    c7639sQ.r(r15);
                    if (!((Boolean) We3.f(c1703Qj1, c7639sQ).getValue()).booleanValue() && z6 && z5) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    float f3 = AbstractC0039Aj0.e;
                    z8 = z6;
                    float f4 = AbstractC0039Aj0.f;
                    f = c4264fo0A.d;
                    if (z7 || f <= 0.0f) {
                        c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
                    } else {
                        c1722Qo0 = new C1722Qo0(Math.min(f3, f), f4, true);
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (bool2 != null) {
                        interfaceC3170bi1D = b.a(interfaceC3170bi1B, bool2.booleanValue(), c1703Qj1, null, z5, new C6058mW1(3), interfaceC0035Ai0);
                    } else {
                        interfaceC3170bi1D = a.d(interfaceC3170bi1B, c1703Qj1, null, z5, null, new C6058mW1(0), interfaceC0035Ai0, 8);
                    }
                    c7639sQ.b0(369739144);
                    zG = c7639sQ.g(c1722Qo0);
                    objQ2 = c7639sQ.Q();
                    if (zG || objQ2 == c6536oI) {
                        objQ2 = new C2650Zm0(c1722Qo0, 1);
                        c7639sQ.l0(objQ2);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1I = androidx.compose.foundation.layout.a.i(interfaceC3170bi1, (InterfaceC0139Bi0) objQ2);
                    if (c1722Qo0.c) {
                        j = C0247Cj0.C;
                    } else {
                        j = c4264fo0A.c;
                    }
                    float f5 = c1722Qo0.b;
                    e92 = c4264fo0A.e;
                    InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(j(f5, j, interfaceC3170bi1I, e92), c4264fo0A.a, e92);
                    c6685or = c4264fo0A.g;
                    if (c6685or != null) {
                        borderModifierNodeElement = new BorderModifierNodeElement(c6685or.a, c6685or.b, e92);
                    } else {
                        borderModifierNodeElement = interfaceC3170bi1B;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1B2.k(borderModifierNodeElement).k(interfaceC3170bi1D);
                    c7639sQ.b0(369748689);
                    str3 = str2;
                    if (str3 != null) {
                        c7639sQ.b0(369750256);
                        if ((i3 & 3670016) == 1048576) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objQ3 = c7639sQ.Q();
                        if (z12 || objQ3 == c6536oI) {
                            objQ3 = new R8(str3, 19);
                            c7639sQ.l0(objQ3);
                        }
                        z9 = false;
                        c7639sQ.r(false);
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ3);
                    } else {
                        z9 = false;
                    }
                    c7639sQ.r(z9);
                    InterfaceC3170bi1 interfaceC3170bi1L = androidx.compose.foundation.layout.a.l(interfaceC3170bi1K.k(interfaceC3170bi1B), c2175Ux1);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.e, C8289uq0.Y, c7639sQ, 54);
                    i12 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L);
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
                    Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i12))) {
                        AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    AbstractC4242fi3.b(new JM1[]{RS.a.a(new C8427vM(c4264fo0A.b)), DA2.a.a(c4264fo0A.f)}, ZF2.m(1915461363, c7639sQ, new C3955ef(jn, 4)), c7639sQ, 56);
                    c7639sQ.r(true);
                    z10 = z8;
                    bool3 = bool2;
                    z11 = z5;
                    interfaceC1967Sx2 = c2175Ux1;
                } else {
                    c7639sQ.V();
                    bool3 = bool;
                    str3 = str;
                    interfaceC1967Sx2 = interfaceC1967Sx1;
                    z11 = z3;
                    z10 = z4;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C3465cp0(interfaceC0035Ai0, c4264fo0, interfaceC3170bi1, z11, z10, bool3, str3, interfaceC1967Sx2, jn, i, i2);
                }
            }
            i3 |= 24576;
            z4 = z2;
            i6 = 32 & i2;
            if (i6 != 0) {
                i3 |= 196608;
            } else if ((i & 458752) == 0) {
                if (c7639sQ.g(bool)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (c7639sQ.g(str)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            i10 = 128 & i2;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 29360128) == 0) {
                if (c7639sQ.g(interfaceC1967Sx1)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i & 234881024) == 0) {
                if (c7639sQ.i(jn)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i3 |= i13;
            }
            if ((i3 & 191739611) == 38347922) {
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    bool2 = null;
                } else {
                    bool2 = bool;
                }
                if (i8 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i10 != 0) {
                    float f6 = 0;
                    c2175Ux1 = new C2175Ux1(f6, f6, f6, f6);
                } else {
                    c2175Ux1 = interfaceC1967Sx1;
                }
                if (z5) {
                    c4264fo0A = c4264fo1;
                } else {
                    C4264fo0 c4264fo3 = AbstractC4532go0.a;
                    c4264fo0A = C4264fo0.a(c4264fo0, C0247Cj0.c, C0247Cj0.k, C0247Cj0.B, null, 56);
                }
                c7639sQ.b0(369719783);
                objQ = c7639sQ.Q();
                c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                c1703Qj1 = (C1703Qj1) objQ;
                c7639sQ.r(r15);
                if (!((Boolean) We3.f(c1703Qj1, c7639sQ).getValue()).booleanValue()) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                float f7 = AbstractC0039Aj0.e;
                z8 = z6;
                float f8 = AbstractC0039Aj0.f;
                f = c4264fo0A.d;
                if (z7) {
                    c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
                } else {
                    c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (bool2 != null) {
                    interfaceC3170bi1D = b.a(interfaceC3170bi1B, bool2.booleanValue(), c1703Qj1, null, z5, new C6058mW1(3), interfaceC0035Ai0);
                } else {
                    interfaceC3170bi1D = a.d(interfaceC3170bi1B, c1703Qj1, null, z5, null, new C6058mW1(0), interfaceC0035Ai0, 8);
                }
                c7639sQ.b0(369739144);
                zG = c7639sQ.g(c1722Qo0);
                objQ2 = c7639sQ.Q();
                if (zG) {
                    objQ2 = new C2650Zm0(c1722Qo0, 1);
                    c7639sQ.l0(objQ2);
                } else {
                    objQ2 = new C2650Zm0(c1722Qo0, 1);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1I2 = androidx.compose.foundation.layout.a.i(interfaceC3170bi1, (InterfaceC0139Bi0) objQ2);
                if (c1722Qo0.c) {
                    j = C0247Cj0.C;
                } else {
                    j = c4264fo0A.c;
                }
                float f9 = c1722Qo0.b;
                e92 = c4264fo0A.e;
                InterfaceC3170bi1 interfaceC3170bi1B3 = a.b(j(f9, j, interfaceC3170bi1I2, e92), c4264fo0A.a, e92);
                c6685or = c4264fo0A.g;
                if (c6685or != null) {
                    borderModifierNodeElement = new BorderModifierNodeElement(c6685or.a, c6685or.b, e92);
                } else {
                    borderModifierNodeElement = interfaceC3170bi1B;
                }
                InterfaceC3170bi1 interfaceC3170bi1K2 = interfaceC3170bi1B3.k(borderModifierNodeElement).k(interfaceC3170bi1D);
                c7639sQ.b0(369748689);
                str3 = str2;
                if (str3 != null) {
                    c7639sQ.b0(369750256);
                    if ((i3 & 3670016) == 1048576) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objQ3 = c7639sQ.Q();
                    if (z12) {
                        objQ3 = new R8(str3, 19);
                        c7639sQ.l0(objQ3);
                    } else {
                        objQ3 = new R8(str3, 19);
                        c7639sQ.l0(objQ3);
                    }
                    z9 = false;
                    c7639sQ.r(false);
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ3);
                } else {
                    z9 = false;
                }
                c7639sQ.r(z9);
                InterfaceC3170bi1 interfaceC3170bi1L2 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1K2.k(interfaceC3170bi1B), c2175Ux1);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.e, C8289uq0.Y, c7639sQ, 54);
                i12 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L2);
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
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                } else {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                AbstractC4242fi3.b(new JM1[]{RS.a.a(new C8427vM(c4264fo0A.b)), DA2.a.a(c4264fo0A.f)}, ZF2.m(1915461363, c7639sQ, new C3955ef(jn, 4)), c7639sQ, 56);
                c7639sQ.r(true);
                z10 = z8;
                bool3 = bool2;
                z11 = z5;
                interfaceC1967Sx2 = c2175Ux1;
            } else {
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    bool2 = null;
                } else {
                    bool2 = bool;
                }
                if (i8 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i10 != 0) {
                    float f10 = 0;
                    c2175Ux1 = new C2175Ux1(f10, f10, f10, f10);
                } else {
                    c2175Ux1 = interfaceC1967Sx1;
                }
                if (z5) {
                    c4264fo0A = c4264fo1;
                } else {
                    C4264fo0 c4264fo4 = AbstractC4532go0.a;
                    c4264fo0A = C4264fo0.a(c4264fo0, C0247Cj0.c, C0247Cj0.k, C0247Cj0.B, null, 56);
                }
                c7639sQ.b0(369719783);
                objQ = c7639sQ.Q();
                c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                c1703Qj1 = (C1703Qj1) objQ;
                c7639sQ.r(r15);
                if (!((Boolean) We3.f(c1703Qj1, c7639sQ).getValue()).booleanValue()) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                float f11 = AbstractC0039Aj0.e;
                z8 = z6;
                float f12 = AbstractC0039Aj0.f;
                f = c4264fo0A.d;
                if (z7) {
                    c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
                } else {
                    c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (bool2 != null) {
                    interfaceC3170bi1D = b.a(interfaceC3170bi1B, bool2.booleanValue(), c1703Qj1, null, z5, new C6058mW1(3), interfaceC0035Ai0);
                } else {
                    interfaceC3170bi1D = a.d(interfaceC3170bi1B, c1703Qj1, null, z5, null, new C6058mW1(0), interfaceC0035Ai0, 8);
                }
                c7639sQ.b0(369739144);
                zG = c7639sQ.g(c1722Qo0);
                objQ2 = c7639sQ.Q();
                if (zG) {
                    objQ2 = new C2650Zm0(c1722Qo0, 1);
                    c7639sQ.l0(objQ2);
                } else {
                    objQ2 = new C2650Zm0(c1722Qo0, 1);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1I3 = androidx.compose.foundation.layout.a.i(interfaceC3170bi1, (InterfaceC0139Bi0) objQ2);
                if (c1722Qo0.c) {
                    j = C0247Cj0.C;
                } else {
                    j = c4264fo0A.c;
                }
                float f13 = c1722Qo0.b;
                e92 = c4264fo0A.e;
                InterfaceC3170bi1 interfaceC3170bi1B4 = a.b(j(f13, j, interfaceC3170bi1I3, e92), c4264fo0A.a, e92);
                c6685or = c4264fo0A.g;
                if (c6685or != null) {
                    borderModifierNodeElement = new BorderModifierNodeElement(c6685or.a, c6685or.b, e92);
                } else {
                    borderModifierNodeElement = interfaceC3170bi1B;
                }
                InterfaceC3170bi1 interfaceC3170bi1K3 = interfaceC3170bi1B4.k(borderModifierNodeElement).k(interfaceC3170bi1D);
                c7639sQ.b0(369748689);
                str3 = str2;
                if (str3 != null) {
                    c7639sQ.b0(369750256);
                    if ((i3 & 3670016) == 1048576) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objQ3 = c7639sQ.Q();
                    if (z12) {
                        objQ3 = new R8(str3, 19);
                        c7639sQ.l0(objQ3);
                    } else {
                        objQ3 = new R8(str3, 19);
                        c7639sQ.l0(objQ3);
                    }
                    z9 = false;
                    c7639sQ.r(false);
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ3);
                } else {
                    z9 = false;
                }
                c7639sQ.r(z9);
                InterfaceC3170bi1 interfaceC3170bi1L3 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1K3.k(interfaceC3170bi1B), c2175Ux1);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.e, C8289uq0.Y, c7639sQ, 54);
                i12 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L3);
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
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                } else {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                AbstractC4242fi3.b(new JM1[]{RS.a.a(new C8427vM(c4264fo0A.b)), DA2.a.a(c4264fo0A.f)}, ZF2.m(1915461363, c7639sQ, new C3955ef(jn, 4)), c7639sQ, 56);
                c7639sQ.r(true);
                z10 = z8;
                bool3 = bool2;
                z11 = z5;
                interfaceC1967Sx2 = c2175Ux1;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3465cp0(interfaceC0035Ai0, c4264fo0, interfaceC3170bi1, z11, z10, bool3, str3, interfaceC1967Sx2, jn, i, i2);
            }
        }
        i3 |= 3072;
        z3 = z;
        i4 = 16 & i2;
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
            i6 = 32 & i2;
            if (i6 != 0) {
                i3 |= 196608;
            } else if ((i & 458752) == 0) {
                if (c7639sQ.g(bool)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (c7639sQ.g(str)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            i10 = 128 & i2;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 29360128) == 0) {
                if (c7639sQ.g(interfaceC1967Sx1)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i & 234881024) == 0) {
                if (c7639sQ.i(jn)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i3 |= i13;
            }
            if ((i3 & 191739611) == 38347922) {
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    bool2 = null;
                } else {
                    bool2 = bool;
                }
                if (i8 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i10 != 0) {
                    float f14 = 0;
                    c2175Ux1 = new C2175Ux1(f14, f14, f14, f14);
                } else {
                    c2175Ux1 = interfaceC1967Sx1;
                }
                if (z5) {
                    c4264fo0A = c4264fo1;
                } else {
                    C4264fo0 c4264fo5 = AbstractC4532go0.a;
                    c4264fo0A = C4264fo0.a(c4264fo0, C0247Cj0.c, C0247Cj0.k, C0247Cj0.B, null, 56);
                }
                c7639sQ.b0(369719783);
                objQ = c7639sQ.Q();
                c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                c1703Qj1 = (C1703Qj1) objQ;
                c7639sQ.r(r15);
                if (!((Boolean) We3.f(c1703Qj1, c7639sQ).getValue()).booleanValue()) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                float f15 = AbstractC0039Aj0.e;
                z8 = z6;
                float f16 = AbstractC0039Aj0.f;
                f = c4264fo0A.d;
                if (z7) {
                    c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
                } else {
                    c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (bool2 != null) {
                    interfaceC3170bi1D = b.a(interfaceC3170bi1B, bool2.booleanValue(), c1703Qj1, null, z5, new C6058mW1(3), interfaceC0035Ai0);
                } else {
                    interfaceC3170bi1D = a.d(interfaceC3170bi1B, c1703Qj1, null, z5, null, new C6058mW1(0), interfaceC0035Ai0, 8);
                }
                c7639sQ.b0(369739144);
                zG = c7639sQ.g(c1722Qo0);
                objQ2 = c7639sQ.Q();
                if (zG) {
                    objQ2 = new C2650Zm0(c1722Qo0, 1);
                    c7639sQ.l0(objQ2);
                } else {
                    objQ2 = new C2650Zm0(c1722Qo0, 1);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1I4 = androidx.compose.foundation.layout.a.i(interfaceC3170bi1, (InterfaceC0139Bi0) objQ2);
                if (c1722Qo0.c) {
                    j = C0247Cj0.C;
                } else {
                    j = c4264fo0A.c;
                }
                float f17 = c1722Qo0.b;
                e92 = c4264fo0A.e;
                InterfaceC3170bi1 interfaceC3170bi1B5 = a.b(j(f17, j, interfaceC3170bi1I4, e92), c4264fo0A.a, e92);
                c6685or = c4264fo0A.g;
                if (c6685or != null) {
                    borderModifierNodeElement = new BorderModifierNodeElement(c6685or.a, c6685or.b, e92);
                } else {
                    borderModifierNodeElement = interfaceC3170bi1B;
                }
                InterfaceC3170bi1 interfaceC3170bi1K4 = interfaceC3170bi1B5.k(borderModifierNodeElement).k(interfaceC3170bi1D);
                c7639sQ.b0(369748689);
                str3 = str2;
                if (str3 != null) {
                    c7639sQ.b0(369750256);
                    if ((i3 & 3670016) == 1048576) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objQ3 = c7639sQ.Q();
                    if (z12) {
                        objQ3 = new R8(str3, 19);
                        c7639sQ.l0(objQ3);
                    } else {
                        objQ3 = new R8(str3, 19);
                        c7639sQ.l0(objQ3);
                    }
                    z9 = false;
                    c7639sQ.r(false);
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ3);
                } else {
                    z9 = false;
                }
                c7639sQ.r(z9);
                InterfaceC3170bi1 interfaceC3170bi1L4 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1K4.k(interfaceC3170bi1B), c2175Ux1);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.e, C8289uq0.Y, c7639sQ, 54);
                i12 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L4);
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
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                } else {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                AbstractC4242fi3.b(new JM1[]{RS.a.a(new C8427vM(c4264fo0A.b)), DA2.a.a(c4264fo0A.f)}, ZF2.m(1915461363, c7639sQ, new C3955ef(jn, 4)), c7639sQ, 56);
                c7639sQ.r(true);
                z10 = z8;
                bool3 = bool2;
                z11 = z5;
                interfaceC1967Sx2 = c2175Ux1;
            } else {
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    bool2 = null;
                } else {
                    bool2 = bool;
                }
                if (i8 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i10 != 0) {
                    float f18 = 0;
                    c2175Ux1 = new C2175Ux1(f18, f18, f18, f18);
                } else {
                    c2175Ux1 = interfaceC1967Sx1;
                }
                if (z5) {
                    c4264fo0A = c4264fo1;
                } else {
                    C4264fo0 c4264fo6 = AbstractC4532go0.a;
                    c4264fo0A = C4264fo0.a(c4264fo0, C0247Cj0.c, C0247Cj0.k, C0247Cj0.B, null, 56);
                }
                c7639sQ.b0(369719783);
                objQ = c7639sQ.Q();
                c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                c1703Qj1 = (C1703Qj1) objQ;
                c7639sQ.r(r15);
                if (!((Boolean) We3.f(c1703Qj1, c7639sQ).getValue()).booleanValue()) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                float f19 = AbstractC0039Aj0.e;
                z8 = z6;
                float f110 = AbstractC0039Aj0.f;
                f = c4264fo0A.d;
                if (z7) {
                    c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
                } else {
                    c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (bool2 != null) {
                    interfaceC3170bi1D = b.a(interfaceC3170bi1B, bool2.booleanValue(), c1703Qj1, null, z5, new C6058mW1(3), interfaceC0035Ai0);
                } else {
                    interfaceC3170bi1D = a.d(interfaceC3170bi1B, c1703Qj1, null, z5, null, new C6058mW1(0), interfaceC0035Ai0, 8);
                }
                c7639sQ.b0(369739144);
                zG = c7639sQ.g(c1722Qo0);
                objQ2 = c7639sQ.Q();
                if (zG) {
                    objQ2 = new C2650Zm0(c1722Qo0, 1);
                    c7639sQ.l0(objQ2);
                } else {
                    objQ2 = new C2650Zm0(c1722Qo0, 1);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1I5 = androidx.compose.foundation.layout.a.i(interfaceC3170bi1, (InterfaceC0139Bi0) objQ2);
                if (c1722Qo0.c) {
                    j = C0247Cj0.C;
                } else {
                    j = c4264fo0A.c;
                }
                float f111 = c1722Qo0.b;
                e92 = c4264fo0A.e;
                InterfaceC3170bi1 interfaceC3170bi1B6 = a.b(j(f111, j, interfaceC3170bi1I5, e92), c4264fo0A.a, e92);
                c6685or = c4264fo0A.g;
                if (c6685or != null) {
                    borderModifierNodeElement = new BorderModifierNodeElement(c6685or.a, c6685or.b, e92);
                } else {
                    borderModifierNodeElement = interfaceC3170bi1B;
                }
                InterfaceC3170bi1 interfaceC3170bi1K5 = interfaceC3170bi1B6.k(borderModifierNodeElement).k(interfaceC3170bi1D);
                c7639sQ.b0(369748689);
                str3 = str2;
                if (str3 != null) {
                    c7639sQ.b0(369750256);
                    if ((i3 & 3670016) == 1048576) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objQ3 = c7639sQ.Q();
                    if (z12) {
                        objQ3 = new R8(str3, 19);
                        c7639sQ.l0(objQ3);
                    } else {
                        objQ3 = new R8(str3, 19);
                        c7639sQ.l0(objQ3);
                    }
                    z9 = false;
                    c7639sQ.r(false);
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ3);
                } else {
                    z9 = false;
                }
                c7639sQ.r(z9);
                InterfaceC3170bi1 interfaceC3170bi1L5 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1K5.k(interfaceC3170bi1B), c2175Ux1);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.e, C8289uq0.Y, c7639sQ, 54);
                i12 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L5);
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
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                } else {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                AbstractC4242fi3.b(new JM1[]{RS.a.a(new C8427vM(c4264fo0A.b)), DA2.a.a(c4264fo0A.f)}, ZF2.m(1915461363, c7639sQ, new C3955ef(jn, 4)), c7639sQ, 56);
                c7639sQ.r(true);
                z10 = z8;
                bool3 = bool2;
                z11 = z5;
                interfaceC1967Sx2 = c2175Ux1;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3465cp0(interfaceC0035Ai0, c4264fo0, interfaceC3170bi1, z11, z10, bool3, str3, interfaceC1967Sx2, jn, i, i2);
            }
        }
        i3 |= 24576;
        z4 = z2;
        i6 = 32 & i2;
        if (i6 != 0) {
            i3 |= 196608;
        } else if ((i & 458752) == 0) {
            if (c7639sQ.g(bool)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i3 |= i7;
        }
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
        } else if ((i & 3670016) == 0) {
            if (c7639sQ.g(str)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i3 |= i9;
        }
        i10 = 128 & i2;
        if (i10 != 0) {
            i3 |= 12582912;
        } else if ((i & 29360128) == 0) {
            if (c7639sQ.g(interfaceC1967Sx1)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i3 |= i11;
        }
        if ((i & 234881024) == 0) {
            if (c7639sQ.i(jn)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i3 |= i13;
        }
        if ((i3 & 191739611) == 38347922) {
            if (i14 != 0) {
                z5 = true;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z6 = true;
            } else {
                z6 = z4;
            }
            if (i6 != 0) {
                bool2 = null;
            } else {
                bool2 = bool;
            }
            if (i8 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (i10 != 0) {
                float f112 = 0;
                c2175Ux1 = new C2175Ux1(f112, f112, f112, f112);
            } else {
                c2175Ux1 = interfaceC1967Sx1;
            }
            if (z5) {
                c4264fo0A = c4264fo1;
            } else {
                C4264fo0 c4264fo7 = AbstractC4532go0.a;
                c4264fo0A = C4264fo0.a(c4264fo0, C0247Cj0.c, C0247Cj0.k, C0247Cj0.B, null, 56);
            }
            c7639sQ.b0(369719783);
            objQ = c7639sQ.Q();
            c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c1703Qj1 = (C1703Qj1) objQ;
            c7639sQ.r(r15);
            if (!((Boolean) We3.f(c1703Qj1, c7639sQ).getValue()).booleanValue()) {
                z7 = false;
            } else {
                z7 = false;
            }
            float f113 = AbstractC0039Aj0.e;
            z8 = z6;
            float f114 = AbstractC0039Aj0.f;
            f = c4264fo0A.d;
            if (z7) {
                c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
            } else {
                c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
            }
            interfaceC3170bi1B = C2527Yh1.b;
            if (bool2 != null) {
                interfaceC3170bi1D = b.a(interfaceC3170bi1B, bool2.booleanValue(), c1703Qj1, null, z5, new C6058mW1(3), interfaceC0035Ai0);
            } else {
                interfaceC3170bi1D = a.d(interfaceC3170bi1B, c1703Qj1, null, z5, null, new C6058mW1(0), interfaceC0035Ai0, 8);
            }
            c7639sQ.b0(369739144);
            zG = c7639sQ.g(c1722Qo0);
            objQ2 = c7639sQ.Q();
            if (zG) {
                objQ2 = new C2650Zm0(c1722Qo0, 1);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = new C2650Zm0(c1722Qo0, 1);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1I6 = androidx.compose.foundation.layout.a.i(interfaceC3170bi1, (InterfaceC0139Bi0) objQ2);
            if (c1722Qo0.c) {
                j = C0247Cj0.C;
            } else {
                j = c4264fo0A.c;
            }
            float f115 = c1722Qo0.b;
            e92 = c4264fo0A.e;
            InterfaceC3170bi1 interfaceC3170bi1B7 = a.b(j(f115, j, interfaceC3170bi1I6, e92), c4264fo0A.a, e92);
            c6685or = c4264fo0A.g;
            if (c6685or != null) {
                borderModifierNodeElement = new BorderModifierNodeElement(c6685or.a, c6685or.b, e92);
            } else {
                borderModifierNodeElement = interfaceC3170bi1B;
            }
            InterfaceC3170bi1 interfaceC3170bi1K6 = interfaceC3170bi1B7.k(borderModifierNodeElement).k(interfaceC3170bi1D);
            c7639sQ.b0(369748689);
            str3 = str2;
            if (str3 != null) {
                c7639sQ.b0(369750256);
                if ((i3 & 3670016) == 1048576) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objQ3 = c7639sQ.Q();
                if (z12) {
                    objQ3 = new R8(str3, 19);
                    c7639sQ.l0(objQ3);
                } else {
                    objQ3 = new R8(str3, 19);
                    c7639sQ.l0(objQ3);
                }
                z9 = false;
                c7639sQ.r(false);
                interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ3);
            } else {
                z9 = false;
            }
            c7639sQ.r(z9);
            InterfaceC3170bi1 interfaceC3170bi1L6 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1K6.k(interfaceC3170bi1B), c2175Ux1);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.e, C8289uq0.Y, c7639sQ, 54);
            i12 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L6);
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
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i12, c7639sQ, i12, mp);
            } else {
                AbstractC6494o8.n(i12, c7639sQ, i12, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC4242fi3.b(new JM1[]{RS.a.a(new C8427vM(c4264fo0A.b)), DA2.a.a(c4264fo0A.f)}, ZF2.m(1915461363, c7639sQ, new C3955ef(jn, 4)), c7639sQ, 56);
            c7639sQ.r(true);
            z10 = z8;
            bool3 = bool2;
            z11 = z5;
            interfaceC1967Sx2 = c2175Ux1;
        } else {
            if (i14 != 0) {
                z5 = true;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z6 = true;
            } else {
                z6 = z4;
            }
            if (i6 != 0) {
                bool2 = null;
            } else {
                bool2 = bool;
            }
            if (i8 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (i10 != 0) {
                float f116 = 0;
                c2175Ux1 = new C2175Ux1(f116, f116, f116, f116);
            } else {
                c2175Ux1 = interfaceC1967Sx1;
            }
            if (z5) {
                c4264fo0A = c4264fo1;
            } else {
                C4264fo0 c4264fo8 = AbstractC4532go0.a;
                c4264fo0A = C4264fo0.a(c4264fo0, C0247Cj0.c, C0247Cj0.k, C0247Cj0.B, null, 56);
            }
            c7639sQ.b0(369719783);
            objQ = c7639sQ.Q();
            c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c1703Qj1 = (C1703Qj1) objQ;
            c7639sQ.r(r15);
            if (!((Boolean) We3.f(c1703Qj1, c7639sQ).getValue()).booleanValue()) {
                z7 = false;
            } else {
                z7 = false;
            }
            float f117 = AbstractC0039Aj0.e;
            z8 = z6;
            float f118 = AbstractC0039Aj0.f;
            f = c4264fo0A.d;
            if (z7) {
                c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
            } else {
                c1722Qo0 = new C1722Qo0(0.0f, Math.max(f, 0.0f), false);
            }
            interfaceC3170bi1B = C2527Yh1.b;
            if (bool2 != null) {
                interfaceC3170bi1D = b.a(interfaceC3170bi1B, bool2.booleanValue(), c1703Qj1, null, z5, new C6058mW1(3), interfaceC0035Ai0);
            } else {
                interfaceC3170bi1D = a.d(interfaceC3170bi1B, c1703Qj1, null, z5, null, new C6058mW1(0), interfaceC0035Ai0, 8);
            }
            c7639sQ.b0(369739144);
            zG = c7639sQ.g(c1722Qo0);
            objQ2 = c7639sQ.Q();
            if (zG) {
                objQ2 = new C2650Zm0(c1722Qo0, 1);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = new C2650Zm0(c1722Qo0, 1);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1I7 = androidx.compose.foundation.layout.a.i(interfaceC3170bi1, (InterfaceC0139Bi0) objQ2);
            if (c1722Qo0.c) {
                j = C0247Cj0.C;
            } else {
                j = c4264fo0A.c;
            }
            float f119 = c1722Qo0.b;
            e92 = c4264fo0A.e;
            InterfaceC3170bi1 interfaceC3170bi1B8 = a.b(j(f119, j, interfaceC3170bi1I7, e92), c4264fo0A.a, e92);
            c6685or = c4264fo0A.g;
            if (c6685or != null) {
                borderModifierNodeElement = new BorderModifierNodeElement(c6685or.a, c6685or.b, e92);
            } else {
                borderModifierNodeElement = interfaceC3170bi1B;
            }
            InterfaceC3170bi1 interfaceC3170bi1K7 = interfaceC3170bi1B8.k(borderModifierNodeElement).k(interfaceC3170bi1D);
            c7639sQ.b0(369748689);
            str3 = str2;
            if (str3 != null) {
                c7639sQ.b0(369750256);
                if ((i3 & 3670016) == 1048576) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objQ3 = c7639sQ.Q();
                if (z12) {
                    objQ3 = new R8(str3, 19);
                    c7639sQ.l0(objQ3);
                } else {
                    objQ3 = new R8(str3, 19);
                    c7639sQ.l0(objQ3);
                }
                z9 = false;
                c7639sQ.r(false);
                interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ3);
            } else {
                z9 = false;
            }
            c7639sQ.r(z9);
            InterfaceC3170bi1 interfaceC3170bi1L7 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1K7.k(interfaceC3170bi1B), c2175Ux1);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.e, C8289uq0.Y, c7639sQ, 54);
            i12 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L7);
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
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i12, c7639sQ, i12, mp);
            } else {
                AbstractC6494o8.n(i12, c7639sQ, i12, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC4242fi3.b(new JM1[]{RS.a.a(new C8427vM(c4264fo0A.b)), DA2.a.a(c4264fo0A.f)}, ZF2.m(1915461363, c7639sQ, new C3955ef(jn, 4)), c7639sQ, 56);
            c7639sQ.r(true);
            z10 = z8;
            bool3 = bool2;
            z11 = z5;
            interfaceC1967Sx2 = c2175Ux1;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3465cp0(interfaceC0035Ai0, c4264fo0, interfaceC3170bi1, z11, z10, bool3, str3, interfaceC1967Sx2, jn, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void f(String str, InterfaceC0035Ai0 interfaceC0035Ai0, C4264fo0 c4264fo0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, InterfaceC1967Sx1 interfaceC1967Sx1, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        InterfaceC3170bi1 interfaceC3170bi3;
        boolean z4;
        boolean z5;
        boolean z6;
        BO1 bo1V;
        int i7;
        c7639sQ.d0(-1442152833);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.g(c4264fo0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 7168) == 0) {
                interfaceC3170bi2 = interfaceC3170bi1;
                i3 |= c7639sQ.g(interfaceC3170bi2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 57344) == 0) {
                    z3 = z;
                    if (c7639sQ.h(z3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i3 | 196608;
                if ((3670016 & i) == 0) {
                    if (c7639sQ.g(interfaceC1967Sx1)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i6 |= i7;
                }
                if ((2995931 & i6) == 599186 || !c7639sQ.F()) {
                    if (i8 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    int i9 = i6 >> 3;
                    e(interfaceC0035Ai0, c4264fo0, interfaceC3170bi3, z4, true, null, null, interfaceC1967Sx1, ZF2.m(-1161155035, c7639sQ, new C8752wa0(str, 2)), c7639sQ, (i9 & 57344) | (i9 & 14) | 100663296 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | ((i6 << 3) & 29360128), 96);
                    interfaceC3170bi2 = interfaceC3170bi3;
                    z5 = z4;
                    z6 = true;
                } else {
                    c7639sQ.V();
                    z6 = z2;
                    z5 = z3;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new U52(str, interfaceC0035Ai0, c4264fo0, interfaceC3170bi2, z5, z6, interfaceC1967Sx1, i, i2);
                }
            }
            i3 |= 24576;
            z3 = z;
            i6 = i3 | 196608;
            if ((3670016 & i) == 0) {
                if (c7639sQ.g(interfaceC1967Sx1)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i6 |= i7;
            }
            if ((2995931 & i6) == 599186) {
                if (i8 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                int i10 = i6 >> 3;
                e(interfaceC0035Ai0, c4264fo0, interfaceC3170bi3, z4, true, null, null, interfaceC1967Sx1, ZF2.m(-1161155035, c7639sQ, new C8752wa0(str, 2)), c7639sQ, (i10 & 57344) | (i10 & 14) | 100663296 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | ((i6 << 3) & 29360128), 96);
                interfaceC3170bi2 = interfaceC3170bi3;
                z5 = z4;
                z6 = true;
            } else {
                if (i8 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                int i11 = i6 >> 3;
                e(interfaceC0035Ai0, c4264fo0, interfaceC3170bi3, z4, true, null, null, interfaceC1967Sx1, ZF2.m(-1161155035, c7639sQ, new C8752wa0(str, 2)), c7639sQ, (i11 & 57344) | (i11 & 14) | 100663296 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | ((i6 << 3) & 29360128), 96);
                interfaceC3170bi2 = interfaceC3170bi3;
                z5 = z4;
                z6 = true;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new U52(str, interfaceC0035Ai0, c4264fo0, interfaceC3170bi2, z5, z6, interfaceC1967Sx1, i, i2);
            }
        }
        i3 |= 3072;
        interfaceC3170bi2 = interfaceC3170bi1;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 57344) == 0) {
                z3 = z;
                if (c7639sQ.h(z3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i3 | 196608;
            if ((3670016 & i) == 0) {
                if (c7639sQ.g(interfaceC1967Sx1)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i6 |= i7;
            }
            if ((2995931 & i6) == 599186) {
                if (i8 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                int i12 = i6 >> 3;
                e(interfaceC0035Ai0, c4264fo0, interfaceC3170bi3, z4, true, null, null, interfaceC1967Sx1, ZF2.m(-1161155035, c7639sQ, new C8752wa0(str, 2)), c7639sQ, (i12 & 57344) | (i12 & 14) | 100663296 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | ((i6 << 3) & 29360128), 96);
                interfaceC3170bi2 = interfaceC3170bi3;
                z5 = z4;
                z6 = true;
            } else {
                if (i8 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                int i13 = i6 >> 3;
                e(interfaceC0035Ai0, c4264fo0, interfaceC3170bi3, z4, true, null, null, interfaceC1967Sx1, ZF2.m(-1161155035, c7639sQ, new C8752wa0(str, 2)), c7639sQ, (i13 & 57344) | (i13 & 14) | 100663296 | (i13 & 112) | (i13 & 896) | (i13 & 7168) | ((i6 << 3) & 29360128), 96);
                interfaceC3170bi2 = interfaceC3170bi3;
                z5 = z4;
                z6 = true;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new U52(str, interfaceC0035Ai0, c4264fo0, interfaceC3170bi2, z5, z6, interfaceC1967Sx1, i, i2);
            }
        }
        i3 |= 24576;
        z3 = z;
        i6 = i3 | 196608;
        if ((3670016 & i) == 0) {
            if (c7639sQ.g(interfaceC1967Sx1)) {
                i7 = 1048576;
            } else {
                i7 = 524288;
            }
            i6 |= i7;
        }
        if ((2995931 & i6) == 599186) {
            if (i8 != 0) {
                interfaceC3170bi3 = C2527Yh1.b;
            } else {
                interfaceC3170bi3 = interfaceC3170bi2;
            }
            if (i4 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            int i14 = i6 >> 3;
            e(interfaceC0035Ai0, c4264fo0, interfaceC3170bi3, z4, true, null, null, interfaceC1967Sx1, ZF2.m(-1161155035, c7639sQ, new C8752wa0(str, 2)), c7639sQ, (i14 & 57344) | (i14 & 14) | 100663296 | (i14 & 112) | (i14 & 896) | (i14 & 7168) | ((i6 << 3) & 29360128), 96);
            interfaceC3170bi2 = interfaceC3170bi3;
            z5 = z4;
            z6 = true;
        } else {
            if (i8 != 0) {
                interfaceC3170bi3 = C2527Yh1.b;
            } else {
                interfaceC3170bi3 = interfaceC3170bi2;
            }
            if (i4 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            int i15 = i6 >> 3;
            e(interfaceC0035Ai0, c4264fo0, interfaceC3170bi3, z4, true, null, null, interfaceC1967Sx1, ZF2.m(-1161155035, c7639sQ, new C8752wa0(str, 2)), c7639sQ, (i15 & 57344) | (i15 & 14) | 100663296 | (i15 & 112) | (i15 & 896) | (i15 & 7168) | ((i6 << 3) & 29360128), 96);
            interfaceC3170bi2 = interfaceC3170bi3;
            z5 = z4;
            z6 = true;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new U52(str, interfaceC0035Ai0, c4264fo0, interfaceC3170bi2, z5, z6, interfaceC1967Sx1, i, i2);
        }
    }

    public static boolean g(InterfaceC0139Bi0 interfaceC0139Bi0, String str) {
        Object nu1;
        if (!AbstractC8011tn2.o(str)) {
            try {
                nu1 = (Boolean) interfaceC0139Bi0.k(str);
                nu1.getClass();
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (((Boolean) nu1).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final InterfaceC3170bi1 j(float f, long j, InterfaceC3170bi1 interfaceC3170bi1, E92 e92) {
        return Float.compare(f, (float) 0) <= 0 ? interfaceC3170bi1 : androidx.compose.ui.draw.a.b(interfaceC3170bi1, new C2658Zo0(e92, f, j));
    }

    public static C3440cj k(File file, InterfaceC0139Bi0 interfaceC0139Bi0) {
        String strN = n(file);
        if (strN != null && g(interfaceC0139Bi0, strN)) {
            return new C3440cj(strN, 1);
        }
        boolean zIsFile = file.isFile();
        if (zIsFile) {
            try {
                File fileM = m(file, ".corrupt");
                fileM.delete();
                file.renameTo(fileM);
            } catch (Throwable unused) {
            }
        }
        String strN2 = n(m(file, ".bak"));
        if (strN2 == null || !g(interfaceC0139Bi0, strN2)) {
            return new C3440cj(null, (zIsFile || strN2 != null) ? 4 : 3);
        }
        return new C3440cj(strN2, 2);
    }

    public static File m(File file, String str) {
        return new File(file.getParentFile(), AbstractC3708dj.j(file.getName(), str));
    }

    public static String n(File file) {
        Object nu1;
        if (!file.isFile()) {
            return null;
        }
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), SD.a);
            try {
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[8192];
                for (int i = inputStreamReader.read(cArr); i >= 0; i = inputStreamReader.read(cArr)) {
                    stringWriter.write(cArr, 0, i);
                }
                nu1 = stringWriter.toString();
                AbstractC8254uh3.a(inputStreamReader, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(inputStreamReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        return (String) (nu1 instanceof NU1 ? null : nu1);
    }

    public static boolean o(File file, String str) {
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File fileM = m(file, ".tmp");
            FileOutputStream fileOutputStream = new FileOutputStream(fileM);
            try {
                fileOutputStream.write(str.getBytes(SD.a));
                fileOutputStream.flush();
                try {
                    fileOutputStream.getFD().sync();
                } catch (Throwable unused) {
                }
                AbstractC8254uh3.a(fileOutputStream, null);
                if (file.exists()) {
                    File fileM2 = m(file, ".bak");
                    fileM2.delete();
                    file.renameTo(fileM2);
                }
                if (fileM.renameTo(file)) {
                    return true;
                }
                AbstractC3946ed0.g(fileM, file, true, 4);
                fileM.delete();
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception unused2) {
            return false;
        }
    }

    public boolean h() {
        return equals(AE1.e) || (this instanceof CE1) || equals(AE1.h) || (this instanceof FE1) || (this instanceof HE1) || equals(AE1.g);
    }

    public abstract String i();

    public boolean l(long j) {
        if (this instanceof DE1) {
            if (j >= ((DE1) this).b) {
                return false;
            }
        } else if (!(this instanceof EE1)) {
            if (!(equals(AE1.e) ? true : this instanceof CE1 ? true : equals(AE1.h) ? true : this instanceof FE1 ? true : this instanceof HE1 ? true : equals(AE1.g))) {
                return false;
            }
        } else if (j >= ((EE1) this).b) {
            return false;
        }
        return true;
    }
}
