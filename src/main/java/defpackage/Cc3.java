package defpackage;

import androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.ui.graphics.a;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class Cc3 {
    public static final void a(C0950Jd c0950Jd, InterfaceC3170bi1 interfaceC3170bi1, ZA2 za2, InterfaceC0139Bi0 interfaceC0139Bi0, int i, boolean z, int i2, int i3, Map map, InterfaceC9499zM interfaceC9499zM, C7639sQ c7639sQ, int i4) {
        int i5;
        Object obj;
        Z22 z22;
        boolean z2;
        boolean z3;
        boolean z4;
        InterfaceC9499zM interfaceC9499zM2;
        boolean z5;
        c7639sQ.d0(-1064305212);
        if ((i4 & 6) == 0) {
            i5 = (c7639sQ.g(c0950Jd) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= c7639sQ.g(za2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c7639sQ.i(interfaceC0139Bi0) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c7639sQ.e(i) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c7639sQ.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i5 |= c7639sQ.e(i2) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i5 |= c7639sQ.e(i3) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i5 |= c7639sQ.i(map) ? 67108864 : 33554432;
        }
        int i6 = i5 | 805306368;
        if ((i6 & 306783379) == 306783378 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC9499zM2 = interfaceC9499zM;
        } else {
            AbstractC7158qc3.m(i3, i2);
            InterfaceC8883x32 interfaceC8883x32 = (InterfaceC8883x32) c7639sQ.l(AbstractC9419z32.a);
            Object obj2 = C6300nQ.a;
            if (interfaceC8883x32 != null) {
                c7639sQ.b0(-1584983428);
                long j = ((UA2) c7639sQ.l(VA2.a)).b;
                Object[] objArr = {interfaceC8883x32};
                K k = new K(interfaceC8883x32, 7);
                C9616zn c9616zn = C9616zn.T;
                YJ1 yj1 = AbstractC3389cY1.a;
                YJ1 yj2 = new YJ1(16, k, c9616zn);
                boolean zI = c7639sQ.i(interfaceC8883x32);
                Object objQ = c7639sQ.Q();
                if (zI || objQ == obj2) {
                    objQ = new C8016tp(interfaceC8883x32, 1);
                    c7639sQ.l0(objQ);
                }
                obj = obj2;
                long jLongValue = ((Number) AbstractC6374ng3.d(objArr, yj2, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4)).longValue();
                boolean zF = c7639sQ.f(jLongValue) | c7639sQ.g(interfaceC8883x32) | c7639sQ.f(j);
                Object objQ2 = c7639sQ.Q();
                if (zF || objQ2 == obj) {
                    objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                z22 = (Z22) objQ2;
            } else {
                obj = obj2;
                c7639sQ.b0(-1584467526);
                c7639sQ.r(false);
                z22 = null;
            }
            C5911ly1 c5911ly1 = AbstractC1158Ld.a;
            int length = c0950Jd.O.length();
            List list = c0950Jd.R;
            if (list != null) {
                int size = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size) {
                        z2 = true;
                        z3 = false;
                        z5 = false;
                        break;
                    }
                    C0846Id c0846Id = (C0846Id) list.get(i7);
                    if ((c0846Id.a instanceof String) && "androidx.compose.foundation.text.inlineContent".equals(c0846Id.d)) {
                        z3 = false;
                        if (AbstractC1054Kd.c(0, length, c0846Id.b, c0846Id.c)) {
                            z5 = true;
                            z2 = true;
                            break;
                        }
                    }
                    i7++;
                }
                z4 = z5;
            } else {
                z2 = true;
                z3 = false;
                z4 = false;
            }
            boolean zJ = V93.j(c0950Jd);
            if (z4 || zJ) {
                boolean z6 = z2;
                boolean z7 = z3;
                c7639sQ.b0(-1583391888);
                boolean z8 = (i6 & 14) == 4 ? z6 : z7;
                Object objQ3 = c7639sQ.Q();
                if (z8 || objQ3 == obj) {
                    objQ3 = T03.h(c0950Jd, H53.Y);
                    c7639sQ.l0(objQ3);
                }
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
                C0950Jd c0950Jd2 = (C0950Jd) interfaceC6123mk1.getValue();
                InterfaceC7175qg0 interfaceC7175qg0 = (InterfaceC7175qg0) c7639sQ.l(CQ.i);
                boolean zG = c7639sQ.g(interfaceC6123mk1);
                Object objQ4 = c7639sQ.Q();
                if (zG || objQ4 == obj) {
                    objQ4 = new C7540s3(interfaceC6123mk1, 6);
                    c7639sQ.l0(objQ4);
                }
                int i8 = i6 << 6;
                c(interfaceC3170bi1, c0950Jd2, interfaceC0139Bi0, z4, map, za2, i, z, i2, i3, interfaceC7175qg0, z22, null, (InterfaceC0139Bi0) objQ4, c7639sQ, ((i6 >> 3) & 910) | ((i6 >> 12) & 57344) | ((i6 << 9) & 458752) | (3670016 & i8) | (29360128 & i8) | (234881024 & i8) | (i8 & 1879048192), (i6 >> 21) & 896);
                c7639sQ.r(z7);
            } else {
                c7639sQ.b0(-1584294453);
                boolean z9 = z3;
                InterfaceC3170bi1 interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), c0950Jd, za2, interfaceC0139Bi0, i, z, i2, i3, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                C2497Ya c2497Ya = C2497Ya.g;
                int i9 = c7639sQ.P;
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1G);
                AB1 ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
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
                Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                MP mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp);
                }
                c7639sQ.r(true);
                c7639sQ.r(z9);
            }
            interfaceC9499zM2 = null;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7748sp(c0950Jd, interfaceC3170bi1, za2, interfaceC0139Bi0, i, z, i2, i3, map, interfaceC9499zM2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0185 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:101:0x0187  */
    /* JADX WARN: Code duplicated, block: B:103:0x019e  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x01af  */
    /* JADX WARN: Code duplicated, block: B:112:0x0269  */
    /* JADX WARN: Code duplicated, block: B:114:0x0270  */
    /* JADX WARN: Code duplicated, block: B:115:0x0274  */
    /* JADX WARN: Code duplicated, block: B:118:0x028c  */
    /* JADX WARN: Code duplicated, block: B:122:0x029d  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x0100  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x0107  */
    /* JADX WARN: Code duplicated, block: B:91:0x0109  */
    /* JADX WARN: Code duplicated, block: B:94:0x0119  */
    /* JADX WARN: Code duplicated, block: B:96:0x014a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x014c  */
    public static final void b(String str, InterfaceC3170bi1 interfaceC3170bi1, ZA2 za2, InterfaceC0139Bi0 interfaceC0139Bi0, int i, boolean z, int i2, int i3, InterfaceC9499zM interfaceC9499zM, C7639sQ c7639sQ, int i4, int i5) throws Throwable {
        int i6;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2;
        int i11;
        int i12;
        int i13;
        InterfaceC9499zM interfaceC9499zM2;
        InterfaceC0139Bi0 interfaceC0139Bi2;
        int i14;
        boolean z3;
        int i15;
        InterfaceC8883x32 interfaceC8883x32;
        Z22 z22;
        int i16;
        C7639sQ c7639sQ2;
        Throwable th;
        InterfaceC3170bi1 interfaceC3170bi1G;
        C2497Ya c2497Ya;
        int i17;
        InterfaceC3170bi1 interfaceC3170bi1C;
        AB1 ab1N;
        C4643hD0 c4643hD0;
        MP mp;
        int i18;
        InterfaceC0139Bi0 interfaceC0139Bi3;
        int i19;
        boolean z4;
        long j;
        boolean zI;
        Object objQ;
        long jLongValue;
        boolean zF;
        Object objQ2;
        BO1 bo1V;
        int i20;
        c7639sQ.d0(-1186827822);
        if ((i4 & 6) == 0) {
            i6 = (c7639sQ.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= c7639sQ.g(za2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i21 = i5 & 8;
        if (i21 == 0) {
            if ((i4 & 3072) == 0) {
                interfaceC0139Bi1 = interfaceC0139Bi0;
                i6 |= c7639sQ.i(interfaceC0139Bi1) ? 2048 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    i8 = i;
                    if (c7639sQ.e(i8)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i6 |= i9;
                }
                i10 = 32 & i5;
                if (i10 != 0) {
                    i6 |= 196608;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i4 & 196608) == 0) {
                        if (c7639sQ.h(z2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i6 |= i11;
                    }
                }
                if ((i4 & 1572864) == 0) {
                    if (c7639sQ.e(i2)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i6 |= i20;
                }
                i12 = 128 & i5;
                if (i12 != 0) {
                    i6 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (c7639sQ.e(i3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i6 |= i13;
                }
                if (((i6 | 100663296) & 38347923) == 38347922 || !c7639sQ.F()) {
                    interfaceC9499zM2 = null;
                    if (i21 != 0) {
                        interfaceC0139Bi2 = null;
                    } else {
                        interfaceC0139Bi2 = interfaceC0139Bi1;
                    }
                    if (i7 != 0) {
                        i14 = 1;
                    } else {
                        i14 = i8;
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i12 != 0) {
                        i15 = 1;
                    } else {
                        i15 = i3;
                    }
                    AbstractC7158qc3.m(i15, i2);
                    interfaceC8883x32 = (InterfaceC8883x32) c7639sQ.l(AbstractC9419z32.a);
                    if (interfaceC8883x32 != null) {
                        c7639sQ.b0(-1589202404);
                        j = ((UA2) c7639sQ.l(VA2.a)).b;
                        Object[] objArr = {interfaceC8883x32};
                        K k = new K(interfaceC8883x32, 7);
                        C9616zn c9616zn = C9616zn.T;
                        YJ1 yj1 = AbstractC3389cY1.a;
                        YJ1 yj2 = new YJ1(16, k, c9616zn);
                        zI = c7639sQ.i(interfaceC8883x32);
                        objQ = c7639sQ.Q();
                        C6536oI c6536oI = C6300nQ.a;
                        if (zI || objQ == c6536oI) {
                            objQ = new C8016tp(interfaceC8883x32, 0);
                            c7639sQ.l0(objQ);
                        }
                        jLongValue = ((Number) AbstractC6374ng3.d(objArr, yj2, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4)).longValue();
                        zF = c7639sQ.f(jLongValue) | c7639sQ.g(interfaceC8883x32) | c7639sQ.f(j);
                        objQ2 = c7639sQ.Q();
                        if (zF || objQ2 == c6536oI) {
                            objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                            c7639sQ.l0(objQ2);
                        }
                        z22 = (Z22) objQ2;
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-1588686502);
                        c7639sQ.r(false);
                        z22 = null;
                    }
                    if (z22 == null || interfaceC0139Bi2 != null) {
                        c7639sQ.b0(-1588564052);
                        i16 = i15;
                        c7639sQ2 = c7639sQ;
                        th = null;
                        interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                        c7639sQ2.r(false);
                    } else {
                        c7639sQ.b0(-1587866335);
                        InterfaceC3170bi1 interfaceC3170bi1K = a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071).k(new TextStringSimpleElement(str, za2, (InterfaceC7175qg0) c7639sQ.l(CQ.i), i14, z3, i2, i15, null));
                        c7639sQ.r(false);
                        interfaceC3170bi1G = interfaceC3170bi1K;
                        i16 = i15;
                        c7639sQ2 = c7639sQ;
                        th = null;
                    }
                    c2497Ya = C2497Ya.g;
                    i17 = c7639sQ2.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1G);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw th;
                    }
                    c7639sQ.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i17))) {
                        AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
                    }
                    c7639sQ2.r(true);
                    i18 = i16;
                    interfaceC0139Bi3 = interfaceC0139Bi2;
                    i19 = i14;
                    z4 = z3;
                } else {
                    c7639sQ.V();
                    i18 = i3;
                    interfaceC9499zM2 = interfaceC9499zM;
                    interfaceC0139Bi3 = interfaceC0139Bi1;
                    i19 = i8;
                    z4 = z2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7480rp(str, interfaceC3170bi1, za2, interfaceC0139Bi3, i19, z4, i2, i18, interfaceC9499zM2, i4, i5);
                }
            }
            i6 |= 24576;
            i8 = i;
            i10 = 32 & i5;
            if (i10 != 0) {
                i6 |= 196608;
                z2 = z;
            } else {
                z2 = z;
                if ((i4 & 196608) == 0) {
                    if (c7639sQ.h(z2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
            }
            if ((i4 & 1572864) == 0) {
                if (c7639sQ.e(i2)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i6 |= i20;
            }
            i12 = 128 & i5;
            if (i12 != 0) {
                i6 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (c7639sQ.e(i3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i6 |= i13;
            }
            if (((i6 | 100663296) & 38347923) == 38347922) {
                interfaceC9499zM2 = null;
                if (i21 != 0) {
                    interfaceC0139Bi2 = null;
                } else {
                    interfaceC0139Bi2 = interfaceC0139Bi1;
                }
                if (i7 != 0) {
                    i14 = 1;
                } else {
                    i14 = i8;
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i12 != 0) {
                    i15 = 1;
                } else {
                    i15 = i3;
                }
                AbstractC7158qc3.m(i15, i2);
                interfaceC8883x32 = (InterfaceC8883x32) c7639sQ.l(AbstractC9419z32.a);
                if (interfaceC8883x32 != null) {
                    c7639sQ.b0(-1589202404);
                    j = ((UA2) c7639sQ.l(VA2.a)).b;
                    Object[] objArr2 = {interfaceC8883x32};
                    K k2 = new K(interfaceC8883x32, 7);
                    C9616zn c9616zn2 = C9616zn.T;
                    YJ1 yj3 = AbstractC3389cY1.a;
                    YJ1 yj4 = new YJ1(16, k2, c9616zn2);
                    zI = c7639sQ.i(interfaceC8883x32);
                    objQ = c7639sQ.Q();
                    C6536oI c6536oI2 = C6300nQ.a;
                    if (zI) {
                        objQ = new C8016tp(interfaceC8883x32, 0);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new C8016tp(interfaceC8883x32, 0);
                        c7639sQ.l0(objQ);
                    }
                    jLongValue = ((Number) AbstractC6374ng3.d(objArr2, yj4, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4)).longValue();
                    zF = c7639sQ.f(jLongValue) | c7639sQ.g(interfaceC8883x32) | c7639sQ.f(j);
                    objQ2 = c7639sQ.Q();
                    if (zF) {
                        objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                        c7639sQ.l0(objQ2);
                    } else {
                        objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                        c7639sQ.l0(objQ2);
                    }
                    z22 = (Z22) objQ2;
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-1588686502);
                    c7639sQ.r(false);
                    z22 = null;
                }
                if (z22 == null) {
                    c7639sQ.b0(-1588564052);
                    i16 = i15;
                    c7639sQ2 = c7639sQ;
                    th = null;
                    interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                    c7639sQ2.r(false);
                } else {
                    c7639sQ.b0(-1588564052);
                    i16 = i15;
                    c7639sQ2 = c7639sQ;
                    th = null;
                    interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                    c7639sQ2.r(false);
                }
                c2497Ya = C2497Ya.g;
                i17 = c7639sQ2.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1G);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ2.O) {
                    AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
                } else {
                    AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
                }
                c7639sQ2.r(true);
                i18 = i16;
                interfaceC0139Bi3 = interfaceC0139Bi2;
                i19 = i14;
                z4 = z3;
            } else {
                interfaceC9499zM2 = null;
                if (i21 != 0) {
                    interfaceC0139Bi2 = null;
                } else {
                    interfaceC0139Bi2 = interfaceC0139Bi1;
                }
                if (i7 != 0) {
                    i14 = 1;
                } else {
                    i14 = i8;
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i12 != 0) {
                    i15 = 1;
                } else {
                    i15 = i3;
                }
                AbstractC7158qc3.m(i15, i2);
                interfaceC8883x32 = (InterfaceC8883x32) c7639sQ.l(AbstractC9419z32.a);
                if (interfaceC8883x32 != null) {
                    c7639sQ.b0(-1589202404);
                    j = ((UA2) c7639sQ.l(VA2.a)).b;
                    Object[] objArr3 = {interfaceC8883x32};
                    K k3 = new K(interfaceC8883x32, 7);
                    C9616zn c9616zn3 = C9616zn.T;
                    YJ1 yj5 = AbstractC3389cY1.a;
                    YJ1 yj6 = new YJ1(16, k3, c9616zn3);
                    zI = c7639sQ.i(interfaceC8883x32);
                    objQ = c7639sQ.Q();
                    C6536oI c6536oI3 = C6300nQ.a;
                    if (zI) {
                        objQ = new C8016tp(interfaceC8883x32, 0);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new C8016tp(interfaceC8883x32, 0);
                        c7639sQ.l0(objQ);
                    }
                    jLongValue = ((Number) AbstractC6374ng3.d(objArr3, yj6, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4)).longValue();
                    zF = c7639sQ.f(jLongValue) | c7639sQ.g(interfaceC8883x32) | c7639sQ.f(j);
                    objQ2 = c7639sQ.Q();
                    if (zF) {
                        objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                        c7639sQ.l0(objQ2);
                    } else {
                        objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                        c7639sQ.l0(objQ2);
                    }
                    z22 = (Z22) objQ2;
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-1588686502);
                    c7639sQ.r(false);
                    z22 = null;
                }
                if (z22 == null) {
                    c7639sQ.b0(-1588564052);
                    i16 = i15;
                    c7639sQ2 = c7639sQ;
                    th = null;
                    interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                    c7639sQ2.r(false);
                } else {
                    c7639sQ.b0(-1588564052);
                    i16 = i15;
                    c7639sQ2 = c7639sQ;
                    th = null;
                    interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                    c7639sQ2.r(false);
                }
                c2497Ya = C2497Ya.g;
                i17 = c7639sQ2.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1G);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ2.O) {
                    AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
                } else {
                    AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
                }
                c7639sQ2.r(true);
                i18 = i16;
                interfaceC0139Bi3 = interfaceC0139Bi2;
                i19 = i14;
                z4 = z3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7480rp(str, interfaceC3170bi1, za2, interfaceC0139Bi3, i19, z4, i2, i18, interfaceC9499zM2, i4, i5);
            }
        }
        i6 |= 3072;
        interfaceC0139Bi1 = interfaceC0139Bi0;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                i8 = i;
                if (c7639sQ.e(i8)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i6 |= i9;
            }
            i10 = 32 & i5;
            if (i10 != 0) {
                i6 |= 196608;
                z2 = z;
            } else {
                z2 = z;
                if ((i4 & 196608) == 0) {
                    if (c7639sQ.h(z2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
            }
            if ((i4 & 1572864) == 0) {
                if (c7639sQ.e(i2)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i6 |= i20;
            }
            i12 = 128 & i5;
            if (i12 != 0) {
                i6 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (c7639sQ.e(i3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i6 |= i13;
            }
            if (((i6 | 100663296) & 38347923) == 38347922) {
                interfaceC9499zM2 = null;
                if (i21 != 0) {
                    interfaceC0139Bi2 = null;
                } else {
                    interfaceC0139Bi2 = interfaceC0139Bi1;
                }
                if (i7 != 0) {
                    i14 = 1;
                } else {
                    i14 = i8;
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i12 != 0) {
                    i15 = 1;
                } else {
                    i15 = i3;
                }
                AbstractC7158qc3.m(i15, i2);
                interfaceC8883x32 = (InterfaceC8883x32) c7639sQ.l(AbstractC9419z32.a);
                if (interfaceC8883x32 != null) {
                    c7639sQ.b0(-1589202404);
                    j = ((UA2) c7639sQ.l(VA2.a)).b;
                    Object[] objArr4 = {interfaceC8883x32};
                    K k4 = new K(interfaceC8883x32, 7);
                    C9616zn c9616zn4 = C9616zn.T;
                    YJ1 yj7 = AbstractC3389cY1.a;
                    YJ1 yj8 = new YJ1(16, k4, c9616zn4);
                    zI = c7639sQ.i(interfaceC8883x32);
                    objQ = c7639sQ.Q();
                    C6536oI c6536oI4 = C6300nQ.a;
                    if (zI) {
                        objQ = new C8016tp(interfaceC8883x32, 0);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new C8016tp(interfaceC8883x32, 0);
                        c7639sQ.l0(objQ);
                    }
                    jLongValue = ((Number) AbstractC6374ng3.d(objArr4, yj8, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4)).longValue();
                    zF = c7639sQ.f(jLongValue) | c7639sQ.g(interfaceC8883x32) | c7639sQ.f(j);
                    objQ2 = c7639sQ.Q();
                    if (zF) {
                        objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                        c7639sQ.l0(objQ2);
                    } else {
                        objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                        c7639sQ.l0(objQ2);
                    }
                    z22 = (Z22) objQ2;
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-1588686502);
                    c7639sQ.r(false);
                    z22 = null;
                }
                if (z22 == null) {
                    c7639sQ.b0(-1588564052);
                    i16 = i15;
                    c7639sQ2 = c7639sQ;
                    th = null;
                    interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                    c7639sQ2.r(false);
                } else {
                    c7639sQ.b0(-1588564052);
                    i16 = i15;
                    c7639sQ2 = c7639sQ;
                    th = null;
                    interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                    c7639sQ2.r(false);
                }
                c2497Ya = C2497Ya.g;
                i17 = c7639sQ2.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1G);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ2.O) {
                    AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
                } else {
                    AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
                }
                c7639sQ2.r(true);
                i18 = i16;
                interfaceC0139Bi3 = interfaceC0139Bi2;
                i19 = i14;
                z4 = z3;
            } else {
                interfaceC9499zM2 = null;
                if (i21 != 0) {
                    interfaceC0139Bi2 = null;
                } else {
                    interfaceC0139Bi2 = interfaceC0139Bi1;
                }
                if (i7 != 0) {
                    i14 = 1;
                } else {
                    i14 = i8;
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i12 != 0) {
                    i15 = 1;
                } else {
                    i15 = i3;
                }
                AbstractC7158qc3.m(i15, i2);
                interfaceC8883x32 = (InterfaceC8883x32) c7639sQ.l(AbstractC9419z32.a);
                if (interfaceC8883x32 != null) {
                    c7639sQ.b0(-1589202404);
                    j = ((UA2) c7639sQ.l(VA2.a)).b;
                    Object[] objArr5 = {interfaceC8883x32};
                    K k5 = new K(interfaceC8883x32, 7);
                    C9616zn c9616zn5 = C9616zn.T;
                    YJ1 yj9 = AbstractC3389cY1.a;
                    YJ1 yj10 = new YJ1(16, k5, c9616zn5);
                    zI = c7639sQ.i(interfaceC8883x32);
                    objQ = c7639sQ.Q();
                    C6536oI c6536oI5 = C6300nQ.a;
                    if (zI) {
                        objQ = new C8016tp(interfaceC8883x32, 0);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new C8016tp(interfaceC8883x32, 0);
                        c7639sQ.l0(objQ);
                    }
                    jLongValue = ((Number) AbstractC6374ng3.d(objArr5, yj10, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4)).longValue();
                    zF = c7639sQ.f(jLongValue) | c7639sQ.g(interfaceC8883x32) | c7639sQ.f(j);
                    objQ2 = c7639sQ.Q();
                    if (zF) {
                        objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                        c7639sQ.l0(objQ2);
                    } else {
                        objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                        c7639sQ.l0(objQ2);
                    }
                    z22 = (Z22) objQ2;
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-1588686502);
                    c7639sQ.r(false);
                    z22 = null;
                }
                if (z22 == null) {
                    c7639sQ.b0(-1588564052);
                    i16 = i15;
                    c7639sQ2 = c7639sQ;
                    th = null;
                    interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                    c7639sQ2.r(false);
                } else {
                    c7639sQ.b0(-1588564052);
                    i16 = i15;
                    c7639sQ2 = c7639sQ;
                    th = null;
                    interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                    c7639sQ2.r(false);
                }
                c2497Ya = C2497Ya.g;
                i17 = c7639sQ2.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1G);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ2.O) {
                    AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
                } else {
                    AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
                }
                c7639sQ2.r(true);
                i18 = i16;
                interfaceC0139Bi3 = interfaceC0139Bi2;
                i19 = i14;
                z4 = z3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7480rp(str, interfaceC3170bi1, za2, interfaceC0139Bi3, i19, z4, i2, i18, interfaceC9499zM2, i4, i5);
            }
        }
        i6 |= 24576;
        i8 = i;
        i10 = 32 & i5;
        if (i10 != 0) {
            i6 |= 196608;
            z2 = z;
        } else {
            z2 = z;
            if ((i4 & 196608) == 0) {
                if (c7639sQ.h(z2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i6 |= i11;
            }
        }
        if ((i4 & 1572864) == 0) {
            if (c7639sQ.e(i2)) {
                i20 = 1048576;
            } else {
                i20 = 524288;
            }
            i6 |= i20;
        }
        i12 = 128 & i5;
        if (i12 != 0) {
            i6 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            if (c7639sQ.e(i3)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i6 |= i13;
        }
        if (((i6 | 100663296) & 38347923) == 38347922) {
            interfaceC9499zM2 = null;
            if (i21 != 0) {
                interfaceC0139Bi2 = null;
            } else {
                interfaceC0139Bi2 = interfaceC0139Bi1;
            }
            if (i7 != 0) {
                i14 = 1;
            } else {
                i14 = i8;
            }
            if (i10 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i12 != 0) {
                i15 = 1;
            } else {
                i15 = i3;
            }
            AbstractC7158qc3.m(i15, i2);
            interfaceC8883x32 = (InterfaceC8883x32) c7639sQ.l(AbstractC9419z32.a);
            if (interfaceC8883x32 != null) {
                c7639sQ.b0(-1589202404);
                j = ((UA2) c7639sQ.l(VA2.a)).b;
                Object[] objArr6 = {interfaceC8883x32};
                K k6 = new K(interfaceC8883x32, 7);
                C9616zn c9616zn6 = C9616zn.T;
                YJ1 yj11 = AbstractC3389cY1.a;
                YJ1 yj12 = new YJ1(16, k6, c9616zn6);
                zI = c7639sQ.i(interfaceC8883x32);
                objQ = c7639sQ.Q();
                C6536oI c6536oI6 = C6300nQ.a;
                if (zI) {
                    objQ = new C8016tp(interfaceC8883x32, 0);
                    c7639sQ.l0(objQ);
                } else {
                    objQ = new C8016tp(interfaceC8883x32, 0);
                    c7639sQ.l0(objQ);
                }
                jLongValue = ((Number) AbstractC6374ng3.d(objArr6, yj12, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4)).longValue();
                zF = c7639sQ.f(jLongValue) | c7639sQ.g(interfaceC8883x32) | c7639sQ.f(j);
                objQ2 = c7639sQ.Q();
                if (zF) {
                    objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                    c7639sQ.l0(objQ2);
                } else {
                    objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                    c7639sQ.l0(objQ2);
                }
                z22 = (Z22) objQ2;
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-1588686502);
                c7639sQ.r(false);
                z22 = null;
            }
            if (z22 == null) {
                c7639sQ.b0(-1588564052);
                i16 = i15;
                c7639sQ2 = c7639sQ;
                th = null;
                interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                c7639sQ2.r(false);
            } else {
                c7639sQ.b0(-1588564052);
                i16 = i15;
                c7639sQ2 = c7639sQ;
                th = null;
                interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                c7639sQ2.r(false);
            }
            c2497Ya = C2497Ya.g;
            i17 = c7639sQ2.P;
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1G);
            ab1N = c7639sQ.n();
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw th;
            }
            c7639sQ.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, c2497Ya);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            mp = C4962iQ.g;
            if (c7639sQ2.O) {
                AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
            } else {
                AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
            }
            c7639sQ2.r(true);
            i18 = i16;
            interfaceC0139Bi3 = interfaceC0139Bi2;
            i19 = i14;
            z4 = z3;
        } else {
            interfaceC9499zM2 = null;
            if (i21 != 0) {
                interfaceC0139Bi2 = null;
            } else {
                interfaceC0139Bi2 = interfaceC0139Bi1;
            }
            if (i7 != 0) {
                i14 = 1;
            } else {
                i14 = i8;
            }
            if (i10 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i12 != 0) {
                i15 = 1;
            } else {
                i15 = i3;
            }
            AbstractC7158qc3.m(i15, i2);
            interfaceC8883x32 = (InterfaceC8883x32) c7639sQ.l(AbstractC9419z32.a);
            if (interfaceC8883x32 != null) {
                c7639sQ.b0(-1589202404);
                j = ((UA2) c7639sQ.l(VA2.a)).b;
                Object[] objArr7 = {interfaceC8883x32};
                K k7 = new K(interfaceC8883x32, 7);
                C9616zn c9616zn7 = C9616zn.T;
                YJ1 yj13 = AbstractC3389cY1.a;
                YJ1 yj14 = new YJ1(16, k7, c9616zn7);
                zI = c7639sQ.i(interfaceC8883x32);
                objQ = c7639sQ.Q();
                C6536oI c6536oI7 = C6300nQ.a;
                if (zI) {
                    objQ = new C8016tp(interfaceC8883x32, 0);
                    c7639sQ.l0(objQ);
                } else {
                    objQ = new C8016tp(interfaceC8883x32, 0);
                    c7639sQ.l0(objQ);
                }
                jLongValue = ((Number) AbstractC6374ng3.d(objArr7, yj14, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4)).longValue();
                zF = c7639sQ.f(jLongValue) | c7639sQ.g(interfaceC8883x32) | c7639sQ.f(j);
                objQ2 = c7639sQ.Q();
                if (zF) {
                    objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                    c7639sQ.l0(objQ2);
                } else {
                    objQ2 = new Z22(jLongValue, interfaceC8883x32, j);
                    c7639sQ.l0(objQ2);
                }
                z22 = (Z22) objQ2;
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-1588686502);
                c7639sQ.r(false);
                z22 = null;
            }
            if (z22 == null) {
                c7639sQ.b0(-1588564052);
                i16 = i15;
                c7639sQ2 = c7639sQ;
                th = null;
                interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                c7639sQ2.r(false);
            } else {
                c7639sQ.b0(-1588564052);
                i16 = i15;
                c7639sQ2 = c7639sQ;
                th = null;
                interfaceC3170bi1G = g(a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C0950Jd(6, str, null), za2, interfaceC0139Bi2, i14, z3, i2, i16, (InterfaceC7175qg0) c7639sQ.l(CQ.i), null, null, z22, null, null);
                c7639sQ2.r(false);
            }
            c2497Ya = C2497Ya.g;
            i17 = c7639sQ2.P;
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1G);
            ab1N = c7639sQ.n();
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw th;
            }
            c7639sQ.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, c2497Ya);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            mp = C4962iQ.g;
            if (c7639sQ2.O) {
                AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
            } else {
                AbstractC6494o8.n(i17, c7639sQ2, i17, mp);
            }
            c7639sQ2.r(true);
            i18 = i16;
            interfaceC0139Bi3 = interfaceC0139Bi2;
            i19 = i14;
            z4 = z3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7480rp(str, interfaceC3170bi1, za2, interfaceC0139Bi3, i19, z4, i2, i18, interfaceC9499zM2, i4, i5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0262  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v37, types: [Q50] */
    /* JADX WARN: Type inference failed for: r11v38, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v40, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r50v0, types: [sQ] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v13 */
    public static final void c(InterfaceC3170bi1 interfaceC3170bi1, C0950Jd c0950Jd, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z, Map map, ZA2 za2, int i, boolean z2, int i2, int i3, InterfaceC7175qg0 interfaceC7175qg0, Z22 z22, InterfaceC9499zM interfaceC9499zM, InterfaceC0139Bi0 interfaceC0139Bi1, C7639sQ c7639sQ, int i4, int i5) {
        LA2 la2;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        C5911ly1 c5911ly1;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC0139Bi0 interfaceC0139Bi2;
        Object c3138bc;
        boolean z3;
        ?? r6;
        Object obj;
        ?? arrayList;
        c7639sQ.d0(645129368);
        int i6 = (i4 & 6) == 0 ? (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i6 |= c7639sQ.g(c0950Jd) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= c7639sQ.i(interfaceC0139Bi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= c7639sQ.i(map) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= c7639sQ.g(za2) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= c7639sQ.e(i) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= c7639sQ.h(z2) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= c7639sQ.e(i2) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= c7639sQ.e(i3) ? 536870912 : 268435456;
        }
        int i7 = (i5 & 6) == 0 ? i5 | (c7639sQ.i(interfaceC7175qg0) ? 4 : 2) : i5;
        if ((i5 & 48) == 0) {
            i7 |= c7639sQ.i(z22) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= c7639sQ.i(interfaceC9499zM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= c7639sQ.i(interfaceC0139Bi1) ? 2048 : 1024;
        }
        int i8 = i7;
        if ((i6 & 306783379) == 306783378 && (i8 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean zJ = V93.j(c0950Jd);
            C6536oI c6536oI = C6300nQ.a;
            if (zJ) {
                c7639sQ.b0(-619323167);
                boolean z4 = (i6 & 112) == 32;
                Object objQ = c7639sQ.Q();
                Object obj2 = objQ;
                if (z4 || objQ == c6536oI) {
                    LA2 la3 = new LA2(c0950Jd);
                    c7639sQ.l0(la3);
                    obj2 = la3;
                }
                la2 = (LA2) obj2;
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-619265198);
                c7639sQ.r(false);
                la2 = null;
            }
            if (V93.j(c0950Jd)) {
                c7639sQ.b0(-619074547);
                boolean zG = ((i6 & 112) == 32) | c7639sQ.g(la2);
                Object objQ2 = c7639sQ.Q();
                Object obj3 = objQ2;
                if (zG || objQ2 == c6536oI) {
                    D1 d1 = new D1(11, la2, c0950Jd);
                    c7639sQ.l0(d1);
                    obj3 = d1;
                }
                interfaceC0035Ai0 = (InterfaceC0035Ai0) obj3;
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-618966357);
                boolean z5 = (i6 & 112) == 32;
                Object objQ3 = c7639sQ.Q();
                Object obj4 = objQ3;
                if (z5 || objQ3 == c6536oI) {
                    C8864x c8864x = new C8864x(c0950Jd, 8);
                    c7639sQ.l0(c8864x);
                    obj4 = c8864x;
                }
                interfaceC0035Ai0 = (InterfaceC0035Ai0) obj4;
                c7639sQ.r(false);
            }
            if (!z) {
                c5911ly1 = new C5911ly1(null, null);
            } else if (map != null) {
                C5911ly1 c5911ly2 = AbstractC1158Ld.a;
                if (map.isEmpty()) {
                    c5911ly1 = AbstractC1158Ld.a;
                } else {
                    int length = c0950Jd.O.length();
                    List list = c0950Jd.R;
                    if (list != null) {
                        arrayList = new ArrayList(list.size());
                        int size = list.size();
                        int i9 = 0;
                        while (i9 < size) {
                            int i10 = size;
                            Object obj5 = list.get(i9);
                            List list2 = list;
                            C0846Id c0846Id = (C0846Id) obj5;
                            if ((c0846Id.a instanceof String) && "androidx.compose.foundation.text.inlineContent".equals(c0846Id.d) && AbstractC1054Kd.c(0, length, c0846Id.b, c0846Id.c)) {
                                arrayList.add(obj5);
                            }
                            i9++;
                            size = i10;
                            list = list2;
                        }
                    } else {
                        arrayList = Q50.O;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = arrayList.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        AbstractC9355yo2.m(map.get(((C0846Id) arrayList.get(i11)).a));
                    }
                    c5911ly1 = new C5911ly1(arrayList2, arrayList3);
                }
            } else {
                c5911ly1 = AbstractC1158Ld.a;
            }
            List list3 = (List) c5911ly1.O;
            List list4 = (List) c5911ly1.P;
            if (z) {
                c7639sQ.b0(-618671702);
                Object objQ4 = c7639sQ.Q();
                Object obj6 = objQ4;
                if (objQ4 == c6536oI) {
                    C9126xy1 c9126xy1H = T03.h(null, H53.Y);
                    c7639sQ.l0(c9126xy1H);
                    obj6 = c9126xy1H;
                }
                interfaceC6123mk1 = (InterfaceC6123mk1) obj6;
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-618591630);
                c7639sQ.r(false);
                interfaceC6123mk1 = null;
            }
            if (z) {
                c7639sQ.b0(-618506565);
                boolean zG2 = c7639sQ.g(interfaceC6123mk1);
                Object objQ5 = c7639sQ.Q();
                Object obj7 = objQ5;
                if (zG2 || objQ5 == c6536oI) {
                    C7540s3 c7540s3 = new C7540s3(interfaceC6123mk1, 7);
                    c7639sQ.l0(c7540s3);
                    obj7 = c7540s3;
                }
                c7639sQ.r(false);
                interfaceC0139Bi2 = (InterfaceC0139Bi0) obj7;
            } else {
                c7639sQ.b0(-618442830);
                c7639sQ.r(false);
                interfaceC0139Bi2 = null;
            }
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071);
            C0950Jd c0950Jd2 = (C0950Jd) interfaceC0035Ai0.a();
            boolean zI = c7639sQ.i(la2) | ((i6 & 896) == 256);
            Object objQ6 = c7639sQ.Q();
            Object obj8 = objQ6;
            if (zI || objQ6 == c6536oI) {
                C8284up c8284up = new C8284up(la2, interfaceC0139Bi0, 0);
                c7639sQ.l0(c8284up);
                obj8 = c8284up;
            }
            InterfaceC3170bi1 interfaceC3170bi1G = g(interfaceC3170bi1B, c0950Jd2, za2, (InterfaceC0139Bi0) obj8, i, z2, i2, i3, interfaceC7175qg0, list3, interfaceC0139Bi2, z22, interfaceC9499zM, interfaceC0139Bi1);
            if (z) {
                c7639sQ.b0(-617202116);
                boolean zI2 = c7639sQ.i(la2);
                Object objQ7 = c7639sQ.Q();
                Object obj9 = objQ7;
                if (zI2 || objQ7 == c6536oI) {
                    C8552vp c8552vp = new C8552vp(la2, 1);
                    c7639sQ.l0(c8552vp);
                    obj9 = c8552vp;
                }
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) obj9;
                boolean zG3 = c7639sQ.g(interfaceC6123mk1);
                Object objQ8 = c7639sQ.Q();
                Object obj10 = objQ8;
                if (zG3 || objQ8 == c6536oI) {
                    r rVar = new r(interfaceC6123mk1, 20);
                    c7639sQ.l0(rVar);
                    obj10 = rVar;
                }
                c3138bc = new C3138bc(2, interfaceC0035Ai1, (InterfaceC0035Ai0) obj10);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-617362851);
                boolean zI3 = c7639sQ.i(la2);
                Object objQ9 = c7639sQ.Q();
                if (zI3 || objQ9 == c6536oI) {
                    r6 = 0;
                    C8552vp c8552vp2 = new C8552vp(la2, false ? 1 : 0);
                    c7639sQ.l0(c8552vp2);
                    obj = c8552vp2;
                } else {
                    r6 = 0;
                    obj = objQ9;
                }
                c3138bc = new C2813aO0((InterfaceC0035Ai0) obj, r6);
                c7639sQ.r(r6);
            }
            int i12 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1G);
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
            Ve3.g(c7639sQ, C4962iQ.f, c3138bc);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i12))) {
                AbstractC6494o8.n(i12, c7639sQ, i12, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            if (la2 == null) {
                c7639sQ.b0(-515480539);
                z3 = false;
            } else {
                z3 = false;
                c7639sQ.b0(537560924);
                la2.a(0, c7639sQ);
            }
            c7639sQ.r(z3);
            if (list4 == null) {
                c7639sQ.b0(-515428893);
            } else {
                c7639sQ.b0(-515428892);
                AbstractC1158Ld.a(c0950Jd, list4, c7639sQ, (i6 >> 3) & 14);
            }
            c7639sQ.r(z3);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8820wp(interfaceC3170bi1, c0950Jd, interfaceC0139Bi0, z, map, za2, i, z2, i2, i3, interfaceC7175qg0, z22, interfaceC9499zM, interfaceC0139Bi1, i4, i5);
        }
    }

    public static final ArrayList d(List list, InterfaceC0035Ai0 interfaceC0035Ai0) {
        C2305We c2305We;
        if (!((Boolean) interfaceC0035Ai0.a()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(i);
            HX hx = ((TA2) interfaceC2299Wc1.i()).b;
            GA2 ga2 = (GA2) ((LA2) hx.Q).b.getValue();
            if (ga2 == null) {
                c2305We = new C2305We(0, 0, C8823wp2.W);
            } else {
                C2765aC0 c2765aC0E = Lf3.e(ga2.k(hx.O, hx.P).g());
                c2305We = new C2305We(c2765aC0E.c - c2765aC0E.a, c2765aC0E.b(), new C8918xA2(c2765aC0E, 1));
            }
            int i2 = c2305We.O;
            int iMin = Math.min(i2, 262142);
            int iMin2 = Reader.READ_DONE;
            int iMin3 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
            int iC = AbstractC5848li3.c(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
            int i3 = c2305We.P;
            if (i3 != Integer.MAX_VALUE) {
                iMin2 = Math.min(iC, i3);
            }
            arrayList.add(new C5911ly1(interfaceC2299Wc1.b(AbstractC5848li3.a(iMin, iMin3, Math.min(iC, i3), iMin2)), (InterfaceC0035Ai0) c2305We.Q));
        }
        return arrayList;
    }

    public static int e(int i, int i2, int i3) throws IOException {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        throw new IOException(AbstractC1258Mc0.h(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
    }

    public static final Object f(KZ1 kz1, KZ1 kz2, InterfaceC0555Fi0 interfaceC0555Fi0) {
        Object c5752lN;
        Object objL0;
        try {
            ZF2.d(2, interfaceC0555Fi0);
            c5752lN = interfaceC0555Fi0.j(kz2, kz1);
        } catch (Throwable th) {
            c5752lN = new C5752lN(th, false);
        }
        XU xu = XU.O;
        if (c5752lN == xu || (objL0 = kz1.l0(c5752lN)) == AbstractC5659l13.b) {
            return xu;
        }
        if (objL0 instanceof C5752lN) {
            throw ((C5752lN) objL0).a;
        }
        return AbstractC5659l13.f(objL0);
    }

    public static final InterfaceC3170bi1 g(InterfaceC3170bi1 interfaceC3170bi1, C0950Jd c0950Jd, ZA2 za2, InterfaceC0139Bi0 interfaceC0139Bi0, int i, boolean z, int i2, int i3, InterfaceC7175qg0 interfaceC7175qg0, List list, InterfaceC0139Bi0 interfaceC0139Bi1, Z22 z22, InterfaceC9499zM interfaceC9499zM, InterfaceC0139Bi0 interfaceC0139Bi2) {
        if (z22 == null) {
            return interfaceC3170bi1.k(C2527Yh1.b).k(new TextAnnotatedStringElement(c0950Jd, za2, interfaceC7175qg0, interfaceC0139Bi0, i, z, i2, i3, list, interfaceC0139Bi1, interfaceC9499zM, interfaceC0139Bi2));
        }
        return interfaceC3170bi1.k(z22.T).k(new SelectableTextAnnotatedStringElement(c0950Jd, za2, interfaceC7175qg0, interfaceC0139Bi0, i, z, i2, i3, list, interfaceC0139Bi1, z22, interfaceC9499zM));
    }

    public static NJ1 h(ArrayList arrayList) {
        ArrayList<MJ1> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Double d = ((MJ1) obj).d;
            if (d != null && d.doubleValue() > 0.0d) {
                arrayList2.add(obj);
            }
        }
        ArrayList<MJ1> arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            Double d2 = ((MJ1) obj2).d;
            if (d2 == null || d2.doubleValue() <= 0.0d) {
                arrayList3.add(obj2);
            }
        }
        double d3 = 0.0d;
        for (MJ1 mj1 : arrayList2) {
            d3 += mj1.b * mj1.c;
        }
        double dDoubleValue = 0.0d;
        for (MJ1 mj2 : arrayList2) {
            double d4 = mj2.b;
            Double d5 = mj2.d;
            dDoubleValue += d4 * (d5 != null ? d5.doubleValue() : 0.0d);
        }
        Double dValueOf = null;
        if (!arrayList2.isEmpty() && d3 != 0.0d) {
            dValueOf = Double.valueOf(((dDoubleValue - d3) / d3) * 100.0d);
        }
        Double d6 = dValueOf;
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList4.add(((MJ1) it.next()).a);
        }
        ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((MJ1) it2.next()).a);
        }
        double d7 = 0.0d;
        for (MJ1 mj3 : arrayList3) {
            d7 += mj3.b * mj3.c;
        }
        return new NJ1(d3, dDoubleValue, d6, arrayList4, arrayList5, d7);
    }
}
