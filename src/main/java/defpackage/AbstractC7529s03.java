package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: s03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7529s03 {
    public static final C8669wF1 a = new C8669wF1(null, new C5454kF1());

    public static final void a(Z82 z82, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC1262Md0 interfaceC1262Md0, String str, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-310686752);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c7639sQ.g(z82) : c7639sQ.i(z82) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(interfaceC1262Md0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.g(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.i(jn) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            b(RE2.c(z82, str, c7639sQ, (i2 & 14) | ((i2 >> 6) & 112), 0), interfaceC3170bi1, interfaceC1262Md0, null, jn, c7639sQ, i2 & 58352);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc((Object) z82, interfaceC3170bi1, (Object) interfaceC1262Md0, (Object) str, (InterfaceC0347Di0) jn, i, 4);
        }
    }

    public static final void b(OE2 oe2, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC1262Md0 interfaceC1262Md0, InterfaceC0139Bi0 interfaceC0139Bi0, JN jn, C7639sQ c7639sQ, int i) {
        int iHashCode;
        int i2;
        int iNumberOfTrailingZeros;
        C4249fk1 c4249fk1;
        boolean z;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        boolean z2;
        int i3;
        c7639sQ.d0(679005231);
        int i4 = (i & 6) == 0 ? (c7639sQ.g(oe2) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= c7639sQ.i(interfaceC1262Md0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i5 = i4 | 3072;
        if ((i & 24576) == 0) {
            i5 |= c7639sQ.i(jn) ? 16384 : 8192;
        }
        if ((i5 & 9363) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC0139Bi1 = interfaceC0139Bi0;
        } else {
            WR wr = WR.b0;
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            Object obj2 = objQ;
            if (objQ == obj) {
                C2628Zg2 c2628Zg2 = new C2628Zg2();
                c2628Zg2.add(oe2.c());
                c7639sQ.l0(c2628Zg2);
                obj2 = c2628Zg2;
            }
            C2628Zg2 c2628Zg3 = (C2628Zg2) obj2;
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                long[] jArr = BY1.a;
                objQ2 = new C4249fk1();
                c7639sQ.l0(objQ2);
            }
            C4249fk1 c4249fk2 = (C4249fk1) objQ2;
            Object objC = oe2.c();
            C9126xy1 c9126xy1 = oe2.d;
            if (AbstractC2894ag3.b(objC, c9126xy1.getValue())) {
                c7639sQ.b0(860660313);
                if (c2628Zg3.size() == 1 && AbstractC2894ag3.b(c2628Zg3.get(0), c9126xy1.getValue())) {
                    c7639sQ.b0(860984945);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(860794667);
                    boolean z3 = (i5 & 14) == 4;
                    Object objQ3 = c7639sQ.Q();
                    if (z3 || objQ3 == obj) {
                        objQ3 = new C8463vV(oe2, 0);
                        c7639sQ.l0(objQ3);
                    }
                    AbstractC8159uM.w(c2628Zg3, (InterfaceC0139Bi0) objQ3, true);
                    c4249fk2.a();
                    c7639sQ.r(false);
                }
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(860990897);
                c7639sQ.r(false);
            }
            Object value = c9126xy1.getValue();
            if (value != null) {
                c4249fk2.getClass();
                iHashCode = value.hashCode();
            } else {
                iHashCode = 0;
            }
            int i6 = iHashCode * (-862048943);
            int i7 = i6 ^ (i6 << 16);
            int i8 = i7 & 127;
            int i9 = c4249fk2.d;
            int i10 = (i7 >>> 7) & i9;
            int i11 = 0;
            loop0: while (true) {
                long[] jArr2 = c4249fk2.a;
                int i12 = i10 >> 3;
                int i13 = (i10 & 7) << 3;
                long j = (jArr2[i12] >>> i13) | ((jArr2[i12 + 1] << (64 - i13)) & ((-i13) >> 63));
                long j2 = (((long) i8) * 72340172838076673L) ^ j;
                long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L);
                while (true) {
                    i2 = i8;
                    if (j3 != 0) {
                        iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j3) >> 3)) & i9;
                        if (AbstractC2894ag3.b(c4249fk2.b[iNumberOfTrailingZeros], value)) {
                            break loop0;
                        }
                        j3 &= j3 - 1;
                        i8 = i2;
                    }
                }
                if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i11 += 8;
                i10 = (i10 + i11) & i9;
                i8 = i2;
                c4249fk2 = c4249fk2;
            }
            if (iNumberOfTrailingZeros >= 0) {
                c4249fk1 = c4249fk2;
                z = false;
                c7639sQ.b0(861812273);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(861052122);
                ListIterator listIterator = c2628Zg3.listIterator();
                int i14 = 0;
                while (true) {
                    C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                    if (!c2042Tq0.hasNext()) {
                        i3 = -1;
                        i14 = -1;
                        break;
                    } else {
                        if (AbstractC2894ag3.b(c2042Tq0.next(), c9126xy1.getValue())) {
                            i3 = -1;
                            break;
                        }
                        i14++;
                    }
                }
                if (i14 == i3) {
                    c2628Zg3.add(c9126xy1.getValue());
                } else {
                    c2628Zg3.set(i14, c9126xy1.getValue());
                }
                c4249fk2.a();
                int size = c2628Zg3.size();
                int i15 = 0;
                while (i15 < size) {
                    Object obj3 = c2628Zg3.get(i15);
                    C4249fk1 c4249fk3 = c4249fk2;
                    c4249fk3.i(obj3, ZF2.m(-1426421288, c7639sQ, new Z6(oe2, interfaceC1262Md0, obj3, jn, 5)));
                    i15++;
                    c4249fk2 = c4249fk3;
                }
                c4249fk1 = c4249fk2;
                z = false;
                c7639sQ.r(false);
            }
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, z);
            int i16 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1);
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
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i16))) {
                AbstractC6494o8.n(i16, c7639sQ, i16, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(-187482432);
            int size2 = c2628Zg3.size();
            for (int i17 = 0; i17 < size2; i17++) {
                Object obj4 = c2628Zg3.get(i17);
                c7639sQ.Z(-1081873445, obj4);
                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) c4249fk1.e(obj4);
                if (interfaceC0555Fi0 == null) {
                    c7639sQ.b0(821713034);
                    z2 = false;
                } else {
                    z2 = false;
                    c7639sQ.b0(-1081871785);
                    interfaceC0555Fi0.j(c7639sQ, 0);
                }
                c7639sQ.r(z2);
                c7639sQ.r(z2);
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            interfaceC0139Bi1 = wr;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc(oe2, interfaceC3170bi1, interfaceC1262Md0, interfaceC0139Bi1, jn, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0129  */
    /* JADX WARN: Code duplicated, block: B:104:0x012e  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0165  */
    /* JADX WARN: Code duplicated, block: B:119:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0183  */
    /* JADX WARN: Code duplicated, block: B:122:0x0186  */
    /* JADX WARN: Code duplicated, block: B:123:0x0189  */
    /* JADX WARN: Code duplicated, block: B:125:0x018d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0190  */
    /* JADX WARN: Code duplicated, block: B:128:0x0194  */
    /* JADX WARN: Code duplicated, block: B:129:0x0196  */
    /* JADX WARN: Code duplicated, block: B:131:0x019a  */
    /* JADX WARN: Code duplicated, block: B:132:0x019c  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:144:0x01ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x020d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0211  */
    /* JADX WARN: Code duplicated, block: B:153:0x0243  */
    /* JADX WARN: Code duplicated, block: B:154:0x024f  */
    /* JADX WARN: Code duplicated, block: B:157:0x028d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0296  */
    /* JADX WARN: Code duplicated, block: B:160:0x029a  */
    /* JADX WARN: Code duplicated, block: B:163:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:166:0x02be  */
    /* JADX WARN: Code duplicated, block: B:170:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:171:0x0304  */
    /* JADX WARN: Code duplicated, block: B:173:0x0319  */
    /* JADX WARN: Code duplicated, block: B:174:0x031c  */
    /* JADX WARN: Code duplicated, block: B:177:0x035c  */
    /* JADX WARN: Code duplicated, block: B:178:0x035f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0388  */
    /* JADX WARN: Code duplicated, block: B:182:0x038b  */
    /* JADX WARN: Code duplicated, block: B:185:0x0399 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x039b  */
    /* JADX WARN: Code duplicated, block: B:189:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:191:0x0447  */
    /* JADX WARN: Code duplicated, block: B:193:0x044b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0455 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x0457  */
    /* JADX WARN: Code duplicated, block: B:198:0x045a  */
    /* JADX WARN: Code duplicated, block: B:200:0x0462  */
    /* JADX WARN: Code duplicated, block: B:203:0x0488  */
    /* JADX WARN: Code duplicated, block: B:204:0x048a  */
    /* JADX WARN: Code duplicated, block: B:207:0x0491  */
    /* JADX WARN: Code duplicated, block: B:211:0x0499  */
    /* JADX WARN: Code duplicated, block: B:214:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:216:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:218:0x04df  */
    /* JADX WARN: Code duplicated, block: B:221:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:223:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:228:0x0517 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:231:0x0524 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x0526  */
    /* JADX WARN: Code duplicated, block: B:233:0x052b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x052d  */
    /* JADX WARN: Code duplicated, block: B:235:0x0530  */
    /* JADX WARN: Code duplicated, block: B:239:0x0570  */
    /* JADX WARN: Code duplicated, block: B:241:0x058f  */
    /* JADX WARN: Code duplicated, block: B:243:0x0593  */
    /* JADX WARN: Code duplicated, block: B:245:0x059f  */
    /* JADX WARN: Code duplicated, block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Code duplicated, block: B:97:0x011a  */
    public static final void c(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, long j, boolean z, InterfaceC0035Ai0 interfaceC0035Ai1, String str2, boolean z2, int i, boolean z3, long j2, long j3, C7639sQ c7639sQ, int i2, int i3, int i4) {
        int i5;
        boolean z4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        String str3;
        boolean z5;
        boolean z6;
        long j4;
        boolean z7;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        boolean z8;
        String str4;
        boolean z9;
        int i17;
        long j5;
        boolean z10;
        C4506gi c4506gi;
        QW1 qw1B;
        long j6;
        InterfaceC2232Vl2 interfaceC2232Vl2A;
        boolean zG;
        C2527Yh1 c2527Yh1;
        GD0 gd0;
        InterfaceC3170bi1 interfaceC3170bi1B;
        C3118bX1 c3118bX1B;
        int i18;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        boolean z11;
        long j7;
        MP mp;
        MP mp2;
        MP mp3;
        MP mp4;
        MP mp5;
        int i19;
        ZA2 za2B;
        C0453Ei2 c0453Ei2;
        C9476zG0 c9476zG0;
        int i20;
        int i21;
        boolean z12;
        boolean z13;
        Object objQ;
        C8940xG0 c8940xG0;
        boolean z14;
        String str5;
        MP mp6;
        float f;
        InterfaceC3170bi1 interfaceC3170bi1B2;
        boolean z15;
        Object objQ2;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i22;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        long jE;
        String str6;
        boolean z16;
        InterfaceC0035Ai0 interfaceC0035Ai4;
        boolean z17;
        int i23;
        boolean z18;
        long j8;
        long j9;
        KH kh;
        BO1 bo1V;
        int i24;
        int i25;
        c7639sQ.d0(468966899);
        if ((i2 & 14) == 0) {
            i5 = (c7639sQ.g(str) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 112) == 0) {
            i5 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i5 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i5 |= c7639sQ.f(j) ? 2048 : 1024;
        }
        int i26 = i4 & 16;
        if (i26 == 0) {
            if ((57344 & i2) == 0) {
                z4 = z;
                i5 |= c7639sQ.h(z4) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                i5 |= 196608;
            } else if ((i2 & 458752) == 0) {
                if (c7639sQ.i(interfaceC0035Ai1)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
            } else if ((i2 & 3670016) == 0) {
                if (c7639sQ.g(str2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 29360128) == 0) {
                if (c7639sQ.h(z2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i5 | 100663296;
            i13 = i4 & 512;
            if (i13 != 0) {
                i12 = i5 | 905969664;
            } else if ((1879048192 & i2) != 0) {
                if (c7639sQ.h(z3)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i12 |= i14;
            }
            i15 = i12;
            if ((i3 & 14) == 0) {
                if ((i4 & 1024) == 0 || !c7639sQ.f(j2)) {
                    i25 = 2;
                } else {
                    i25 = 4;
                }
                i16 = i3 | i25;
            } else {
                i16 = i3;
            }
            if ((i3 & 112) != 0) {
                if ((i4 & 2048) == 0 || !c7639sQ.f(j3)) {
                    i24 = 16;
                } else {
                    i24 = 32;
                }
                i16 |= i24;
            }
            if ((1533916891 & i15) != 306783378 && (i16 & 91) == 18 && c7639sQ.F()) {
                c7639sQ.V();
                interfaceC0035Ai4 = interfaceC0035Ai1;
                str6 = str2;
                i23 = i;
                z18 = z3;
                j8 = j2;
                z16 = z4;
                z17 = z2;
                j9 = j3;
            } else {
                c7639sQ.X();
                if ((i2 & 1) != 0 || c7639sQ.D()) {
                    if (i26 != 0) {
                        z4 = false;
                    }
                    if (i6 != 0) {
                        interfaceC0035Ai2 = null;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i13 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if ((i4 & 1024) != 0) {
                        C4506gi.a.a();
                        j4 = C4506gi.c().i;
                    } else {
                        j4 = j2;
                    }
                    if ((i4 & 2048) != 0) {
                        C4506gi.a.a();
                        z7 = z5;
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                        z8 = z6;
                        z9 = z4;
                        i17 = 6;
                        str4 = str3;
                        j5 = C4506gi.c().j;
                    } else {
                        z7 = z5;
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                        z8 = z6;
                        str4 = str3;
                        z9 = z4;
                        i17 = 6;
                        j5 = j3;
                    }
                } else {
                    c7639sQ.V();
                    interfaceC0035Ai3 = interfaceC0035Ai1;
                    str4 = str2;
                    z7 = z2;
                    i17 = i;
                    z8 = z3;
                    j4 = j2;
                    j5 = j3;
                    z9 = z4;
                }
                c7639sQ.s();
                z10 = (!(AbstractC8011tn2.o(str) ^ true) || z9) && !z8;
                c4506gi = C4506gi.a;
                c4506gi.a();
                qw1B = RW1.b((C4506gi.b().P * 20) + 8);
                if (z10) {
                    j6 = j;
                } else {
                    c4506gi.a();
                    j6 = C4506gi.c().i;
                }
                interfaceC2232Vl2A = AbstractC1460Oa2.a(j6, null, "sendEnabled", c7639sQ, 384, 10);
                zG = AbstractC6647oh3.g();
                c2527Yh1 = C2527Yh1.b;
                InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                gd0 = AbstractC5416k63.a;
                if (zG) {
                    interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.T, 999);
                } else {
                    interfaceC3170bi1B = C4401gJ2.b(1, j5, a.b(AbstractC7183qh3.a(c2527Yh1, qw1B), j4, gd0), qw1B);
                }
                InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(interfaceC3170bi1D.k(interfaceC3170bi1B), AbstractC7156qc1.a + 2);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i18 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z11 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z11) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                j7 = j5;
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
                    mp4 = mp2;
                } else {
                    mp4 = mp2;
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i18))) {
                    }
                    mp5 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                    if (interfaceC0035Ai3 != null) {
                        c7639sQ.b0(-997430376);
                        Ze3.a(interfaceC0035Ai3, d.l(c2527Yh1, 38), false, null, null, SO.a, c7639sQ, ((i15 >> 15) & 14) | 196656, 28);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-997060267);
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.c));
                        c7639sQ.r(false);
                    }
                    if (z7) {
                        i19 = 1;
                    } else {
                        i19 = i17;
                    }
                    ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    c4506gi.a();
                    za2B = ZA2.b(za2B0, C4506gi.c().p, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                    c0453Ei2 = new C0453Ei2(j);
                    if (z7) {
                        i20 = 4;
                    } else {
                        i20 = 1;
                    }
                    c9476zG0 = new C9476zG0(0, null, 0, i20, 119);
                    c7639sQ.b0(-586334390);
                    boolean zH = c7639sQ.h(z10);
                    i21 = i15 & 896;
                    if (i21 == 256) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zH | z12;
                    objQ = c7639sQ.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (z13 || objQ == c6536oI) {
                        objQ = new C3277c70(2, interfaceC0035Ai0, z10);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    c8940xG0 = new C8940xG0(null, null, null, (InterfaceC0139Bi0) objQ, 31);
                    z14 = z10;
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    str5 = str4;
                    mp6 = mp4;
                    AbstractC7213qp.a(str, interfaceC0139Bi0, androidx.compose.foundation.layout.a.o(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), AbstractC7156qc1.b, 0.0f, 2), false, false, za2B, c9476zG0, c8940xG0, z7, i19, 0, null, null, null, c0453Ei2, ZF2.m(-1700265019, c7639sQ, new C1306Mo0(str, 2, str5)), c7639sQ, (i15 & 126) | ((i15 << 3) & 234881024), 196608, 15384);
                    if (zG) {
                        f = 42;
                    } else {
                        f = 38;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f);
                    if (zG) {
                        if (z14) {
                            kh = KH.S;
                        } else {
                            kh = KH.R;
                        }
                        interfaceC3170bi1B2 = AbstractC6647oh3.f(c2527Yh1, kh, 42);
                    } else {
                        interfaceC3170bi1B2 = a.b(AbstractC7183qh3.a(c2527Yh1, RW1.a), ((C8427vM) interfaceC2232Vl2A.getValue()).a, gd0);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1L.k(interfaceC3170bi1B2);
                    c7639sQ.b0(-586297155);
                    if (i21 == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objQ2 = c7639sQ.Q();
                    if (z15 || objQ2 == c6536oI) {
                        objQ2 = new K4(8, interfaceC0035Ai0);
                        c7639sQ.l0(objQ2);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1E = a.e(interfaceC3170bi1K, z14, null, null, (InterfaceC0035Ai0) objQ2, 6);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    i22 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E);
                    if (z11) {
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
                    Ve3.g(c7639sQ, mp6, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i22))) {
                        AbstractC6494o8.n(i22, c7639sQ, i22, mp3);
                    }
                    Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                    C6986pz0 c6986pz0M0 = AbstractC6726p03.m0();
                    String strI = AbstractC5952m63.i(R.string.shell_common_send, c7639sQ);
                    if (!zG && z14) {
                        jE = KH.S.a().d;
                    } else if (zG) {
                        jE = AbstractC8407vH.e();
                    } else if (z14) {
                        jE = C8427vM.d;
                    } else {
                        c4506gi.a();
                        jE = C4506gi.c().r;
                    }
                    AbstractC3760dw0.a(c6986pz0M0, strI, d.l(c2527Yh1, 18), jE, c7639sQ, 384, 0);
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    str6 = str5;
                    z16 = z9;
                    interfaceC0035Ai4 = interfaceC0035Ai3;
                    z17 = z7;
                    i23 = i17;
                    z18 = z8;
                    j8 = j4;
                    j9 = j7;
                }
                AbstractC6494o8.n(i18, c7639sQ, i18, mp3);
                mp5 = C4962iQ.d;
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                if (interfaceC0035Ai3 != null) {
                    c7639sQ.b0(-997430376);
                    Ze3.a(interfaceC0035Ai3, d.l(c2527Yh1, 38), false, null, null, SO.a, c7639sQ, ((i15 >> 15) & 14) | 196656, 28);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-997060267);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.c));
                    c7639sQ.r(false);
                }
                if (z7) {
                    i19 = 1;
                } else {
                    i19 = i17;
                }
                ZA2 za2B1 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                c4506gi.a();
                za2B = ZA2.b(za2B1, C4506gi.c().p, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                c0453Ei2 = new C0453Ei2(j);
                if (z7) {
                    i20 = 4;
                } else {
                    i20 = 1;
                }
                c9476zG0 = new C9476zG0(0, null, 0, i20, 119);
                c7639sQ.b0(-586334390);
                boolean zH2 = c7639sQ.h(z10);
                i21 = i15 & 896;
                if (i21 == 256) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zH2 | z12;
                objQ = c7639sQ.Q();
                C6536oI c6536oI2 = C6300nQ.a;
                if (z13) {
                    objQ = new C3277c70(2, interfaceC0035Ai0, z10);
                    c7639sQ.l0(objQ);
                } else {
                    objQ = new C3277c70(2, interfaceC0035Ai0, z10);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                c8940xG0 = new C8940xG0(null, null, null, (InterfaceC0139Bi0) objQ, 31);
                z14 = z10;
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                str5 = str4;
                mp6 = mp4;
                AbstractC7213qp.a(str, interfaceC0139Bi0, androidx.compose.foundation.layout.a.o(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), AbstractC7156qc1.b, 0.0f, 2), false, false, za2B, c9476zG0, c8940xG0, z7, i19, 0, null, null, null, c0453Ei2, ZF2.m(-1700265019, c7639sQ, new C1306Mo0(str, 2, str5)), c7639sQ, (i15 & 126) | ((i15 << 3) & 234881024), 196608, 15384);
                if (zG) {
                    f = 42;
                } else {
                    f = 38;
                }
                InterfaceC3170bi1 interfaceC3170bi1L2 = d.l(c2527Yh1, f);
                if (zG) {
                    if (z14) {
                        kh = KH.S;
                    } else {
                        kh = KH.R;
                    }
                    interfaceC3170bi1B2 = AbstractC6647oh3.f(c2527Yh1, kh, 42);
                } else {
                    interfaceC3170bi1B2 = a.b(AbstractC7183qh3.a(c2527Yh1, RW1.a), ((C8427vM) interfaceC2232Vl2A.getValue()).a, gd0);
                }
                InterfaceC3170bi1 interfaceC3170bi1K2 = interfaceC3170bi1L2.k(interfaceC3170bi1B2);
                c7639sQ.b0(-586297155);
                if (i21 == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objQ2 = c7639sQ.Q();
                if (z15) {
                    objQ2 = new K4(8, interfaceC0035Ai0);
                    c7639sQ.l0(objQ2);
                } else {
                    objQ2 = new K4(8, interfaceC0035Ai0);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1E2 = a.e(interfaceC3170bi1K2, z14, null, null, (InterfaceC0035Ai0) objQ2, 6);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i22 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E2);
                if (z11) {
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
                Ve3.g(c7639sQ, mp6, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i22, c7639sQ, i22, mp3);
                } else {
                    AbstractC6494o8.n(i22, c7639sQ, i22, mp3);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                C6986pz0 c6986pz0M1 = AbstractC6726p03.m0();
                String strI2 = AbstractC5952m63.i(R.string.shell_common_send, c7639sQ);
                if (!zG) {
                    if (zG) {
                        jE = AbstractC8407vH.e();
                    } else if (z14) {
                        jE = C8427vM.d;
                    } else {
                        c4506gi.a();
                        jE = C4506gi.c().r;
                    }
                } else if (zG) {
                    jE = AbstractC8407vH.e();
                } else if (z14) {
                    jE = C8427vM.d;
                } else {
                    c4506gi.a();
                    jE = C4506gi.c().r;
                }
                AbstractC3760dw0.a(c6986pz0M1, strI2, d.l(c2527Yh1, 18), jE, c7639sQ, 384, 0);
                c7639sQ.r(true);
                c7639sQ.r(true);
                str6 = str5;
                z16 = z9;
                interfaceC0035Ai4 = interfaceC0035Ai3;
                z17 = z7;
                i23 = i17;
                z18 = z8;
                j8 = j4;
                j9 = j7;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9180y91(str, interfaceC0139Bi0, interfaceC0035Ai0, j, z16, interfaceC0035Ai4, str6, z17, i23, z18, j8, j9, i2, i3, i4);
            }
        }
        i5 |= 24576;
        z4 = z;
        i6 = i4 & 32;
        if (i6 != 0) {
            i5 |= 196608;
        } else if ((i2 & 458752) == 0) {
            if (c7639sQ.i(interfaceC0035Ai1)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i5 |= i7;
        }
        i8 = i4 & 64;
        if (i8 != 0) {
            i5 |= 1572864;
        } else if ((i2 & 3670016) == 0) {
            if (c7639sQ.g(str2)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i5 |= i9;
        }
        i10 = i4 & 128;
        if (i10 != 0) {
            i5 |= 12582912;
        } else if ((i2 & 29360128) == 0) {
            if (c7639sQ.h(z2)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i5 |= i11;
        }
        i12 = i5 | 100663296;
        i13 = i4 & 512;
        if (i13 != 0) {
            i12 = i5 | 905969664;
        } else if ((1879048192 & i2) != 0) {
            if (c7639sQ.h(z3)) {
                i14 = 536870912;
            } else {
                i14 = 268435456;
            }
            i12 |= i14;
        }
        i15 = i12;
        if ((i3 & 14) == 0) {
            if ((i4 & 1024) == 0) {
                i25 = 2;
            } else {
                i25 = 2;
            }
            i16 = i3 | i25;
        } else {
            i16 = i3;
        }
        if ((i3 & 112) != 0) {
            if ((i4 & 2048) == 0) {
                i24 = 16;
            } else {
                i24 = 16;
            }
            i16 |= i24;
        }
        if ((1533916891 & i15) != 306783378) {
            c7639sQ.X();
            if ((i2 & 1) != 0) {
                if (i26 != 0) {
                    z4 = false;
                }
                if (i6 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                if (i8 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i10 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i13 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if ((i4 & 1024) != 0) {
                    C4506gi.a.a();
                    j4 = C4506gi.c().i;
                } else {
                    j4 = j2;
                }
                if ((i4 & 2048) != 0) {
                    C4506gi.a.a();
                    z7 = z5;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    z8 = z6;
                    z9 = z4;
                    i17 = 6;
                    str4 = str3;
                    j5 = C4506gi.c().j;
                } else {
                    z7 = z5;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    z8 = z6;
                    str4 = str3;
                    z9 = z4;
                    i17 = 6;
                    j5 = j3;
                }
            } else {
                if (i26 != 0) {
                    z4 = false;
                }
                if (i6 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                if (i8 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i10 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i13 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if ((i4 & 1024) != 0) {
                    C4506gi.a.a();
                    j4 = C4506gi.c().i;
                } else {
                    j4 = j2;
                }
                if ((i4 & 2048) != 0) {
                    C4506gi.a.a();
                    z7 = z5;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    z8 = z6;
                    z9 = z4;
                    i17 = 6;
                    str4 = str3;
                    j5 = C4506gi.c().j;
                } else {
                    z7 = z5;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    z8 = z6;
                    str4 = str3;
                    z9 = z4;
                    i17 = 6;
                    j5 = j3;
                }
            }
            c7639sQ.s();
            if (AbstractC8011tn2.o(str) ^ true) {
            }
            c4506gi = C4506gi.a;
            c4506gi.a();
            qw1B = RW1.b((C4506gi.b().P * 20) + 8);
            if (z10) {
                j6 = j;
            } else {
                c4506gi.a();
                j6 = C4506gi.c().i;
            }
            interfaceC2232Vl2A = AbstractC1460Oa2.a(j6, null, "sendEnabled", c7639sQ, 384, 10);
            zG = AbstractC6647oh3.g();
            c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
            gd0 = AbstractC5416k63.a;
            if (zG) {
                interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.T, 999);
            } else {
                interfaceC3170bi1B = C4401gJ2.b(1, j5, a.b(AbstractC7183qh3.a(c2527Yh1, qw1B), j4, gd0), qw1B);
            }
            InterfaceC3170bi1 interfaceC3170bi1M2 = androidx.compose.foundation.layout.a.m(interfaceC3170bi1D2.k(interfaceC3170bi1B), AbstractC7156qc1.a + 2);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            i18 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M2);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z11 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z11) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            j7 = j5;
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
                mp4 = mp2;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i18))) {
                }
                mp5 = C4962iQ.d;
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                if (interfaceC0035Ai3 != null) {
                    c7639sQ.b0(-997430376);
                    Ze3.a(interfaceC0035Ai3, d.l(c2527Yh1, 38), false, null, null, SO.a, c7639sQ, ((i15 >> 15) & 14) | 196656, 28);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-997060267);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.c));
                    c7639sQ.r(false);
                }
                if (z7) {
                    i19 = 1;
                } else {
                    i19 = i17;
                }
                ZA2 za2B2 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                c4506gi.a();
                za2B = ZA2.b(za2B2, C4506gi.c().p, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                c0453Ei2 = new C0453Ei2(j);
                if (z7) {
                    i20 = 4;
                } else {
                    i20 = 1;
                }
                c9476zG0 = new C9476zG0(0, null, 0, i20, 119);
                c7639sQ.b0(-586334390);
                boolean zH3 = c7639sQ.h(z10);
                i21 = i15 & 896;
                if (i21 == 256) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zH3 | z12;
                objQ = c7639sQ.Q();
                C6536oI c6536oI3 = C6300nQ.a;
                if (z13) {
                    objQ = new C3277c70(2, interfaceC0035Ai0, z10);
                    c7639sQ.l0(objQ);
                } else {
                    objQ = new C3277c70(2, interfaceC0035Ai0, z10);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                c8940xG0 = new C8940xG0(null, null, null, (InterfaceC0139Bi0) objQ, 31);
                z14 = z10;
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                str5 = str4;
                mp6 = mp4;
                AbstractC7213qp.a(str, interfaceC0139Bi0, androidx.compose.foundation.layout.a.o(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), AbstractC7156qc1.b, 0.0f, 2), false, false, za2B, c9476zG0, c8940xG0, z7, i19, 0, null, null, null, c0453Ei2, ZF2.m(-1700265019, c7639sQ, new C1306Mo0(str, 2, str5)), c7639sQ, (i15 & 126) | ((i15 << 3) & 234881024), 196608, 15384);
                if (zG) {
                    f = 42;
                } else {
                    f = 38;
                }
                InterfaceC3170bi1 interfaceC3170bi1L3 = d.l(c2527Yh1, f);
                if (zG) {
                    if (z14) {
                        kh = KH.S;
                    } else {
                        kh = KH.R;
                    }
                    interfaceC3170bi1B2 = AbstractC6647oh3.f(c2527Yh1, kh, 42);
                } else {
                    interfaceC3170bi1B2 = a.b(AbstractC7183qh3.a(c2527Yh1, RW1.a), ((C8427vM) interfaceC2232Vl2A.getValue()).a, gd0);
                }
                InterfaceC3170bi1 interfaceC3170bi1K3 = interfaceC3170bi1L3.k(interfaceC3170bi1B2);
                c7639sQ.b0(-586297155);
                if (i21 == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objQ2 = c7639sQ.Q();
                if (z15) {
                    objQ2 = new K4(8, interfaceC0035Ai0);
                    c7639sQ.l0(objQ2);
                } else {
                    objQ2 = new K4(8, interfaceC0035Ai0);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1E3 = a.e(interfaceC3170bi1K3, z14, null, null, (InterfaceC0035Ai0) objQ2, 6);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i22 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E3);
                if (z11) {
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
                Ve3.g(c7639sQ, mp6, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i22, c7639sQ, i22, mp3);
                } else {
                    AbstractC6494o8.n(i22, c7639sQ, i22, mp3);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                C6986pz0 c6986pz0M2 = AbstractC6726p03.m0();
                String strI3 = AbstractC5952m63.i(R.string.shell_common_send, c7639sQ);
                if (!zG) {
                    if (zG) {
                        jE = AbstractC8407vH.e();
                    } else if (z14) {
                        jE = C8427vM.d;
                    } else {
                        c4506gi.a();
                        jE = C4506gi.c().r;
                    }
                } else if (zG) {
                    jE = AbstractC8407vH.e();
                } else if (z14) {
                    jE = C8427vM.d;
                } else {
                    c4506gi.a();
                    jE = C4506gi.c().r;
                }
                AbstractC3760dw0.a(c6986pz0M2, strI3, d.l(c2527Yh1, 18), jE, c7639sQ, 384, 0);
                c7639sQ.r(true);
                c7639sQ.r(true);
                str6 = str5;
                z16 = z9;
                interfaceC0035Ai4 = interfaceC0035Ai3;
                z17 = z7;
                i23 = i17;
                z18 = z8;
                j8 = j4;
                j9 = j7;
            } else {
                mp4 = mp2;
            }
            AbstractC6494o8.n(i18, c7639sQ, i18, mp3);
            mp5 = C4962iQ.d;
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
            if (interfaceC0035Ai3 != null) {
                c7639sQ.b0(-997430376);
                Ze3.a(interfaceC0035Ai3, d.l(c2527Yh1, 38), false, null, null, SO.a, c7639sQ, ((i15 >> 15) & 14) | 196656, 28);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-997060267);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.c));
                c7639sQ.r(false);
            }
            if (z7) {
                i19 = 1;
            } else {
                i19 = i17;
            }
            ZA2 za2B3 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            za2B = ZA2.b(za2B3, C4506gi.c().p, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            c0453Ei2 = new C0453Ei2(j);
            if (z7) {
                i20 = 4;
            } else {
                i20 = 1;
            }
            c9476zG0 = new C9476zG0(0, null, 0, i20, 119);
            c7639sQ.b0(-586334390);
            boolean zH4 = c7639sQ.h(z10);
            i21 = i15 & 896;
            if (i21 == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = zH4 | z12;
            objQ = c7639sQ.Q();
            C6536oI c6536oI4 = C6300nQ.a;
            if (z13) {
                objQ = new C3277c70(2, interfaceC0035Ai0, z10);
                c7639sQ.l0(objQ);
            } else {
                objQ = new C3277c70(2, interfaceC0035Ai0, z10);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            c8940xG0 = new C8940xG0(null, null, null, (InterfaceC0139Bi0) objQ, 31);
            z14 = z10;
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            str5 = str4;
            mp6 = mp4;
            AbstractC7213qp.a(str, interfaceC0139Bi0, androidx.compose.foundation.layout.a.o(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), AbstractC7156qc1.b, 0.0f, 2), false, false, za2B, c9476zG0, c8940xG0, z7, i19, 0, null, null, null, c0453Ei2, ZF2.m(-1700265019, c7639sQ, new C1306Mo0(str, 2, str5)), c7639sQ, (i15 & 126) | ((i15 << 3) & 234881024), 196608, 15384);
            if (zG) {
                f = 42;
            } else {
                f = 38;
            }
            InterfaceC3170bi1 interfaceC3170bi1L4 = d.l(c2527Yh1, f);
            if (zG) {
                if (z14) {
                    kh = KH.S;
                } else {
                    kh = KH.R;
                }
                interfaceC3170bi1B2 = AbstractC6647oh3.f(c2527Yh1, kh, 42);
            } else {
                interfaceC3170bi1B2 = a.b(AbstractC7183qh3.a(c2527Yh1, RW1.a), ((C8427vM) interfaceC2232Vl2A.getValue()).a, gd0);
            }
            InterfaceC3170bi1 interfaceC3170bi1K4 = interfaceC3170bi1L4.k(interfaceC3170bi1B2);
            c7639sQ.b0(-586297155);
            if (i21 == 256) {
                z15 = true;
            } else {
                z15 = false;
            }
            objQ2 = c7639sQ.Q();
            if (z15) {
                objQ2 = new K4(8, interfaceC0035Ai0);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = new K4(8, interfaceC0035Ai0);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1E4 = a.e(interfaceC3170bi1K4, z14, null, null, (InterfaceC0035Ai0) objQ2, 6);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i22 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E4);
            if (z11) {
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
            Ve3.g(c7639sQ, mp6, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i22, c7639sQ, i22, mp3);
            } else {
                AbstractC6494o8.n(i22, c7639sQ, i22, mp3);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
            C6986pz0 c6986pz0M3 = AbstractC6726p03.m0();
            String strI4 = AbstractC5952m63.i(R.string.shell_common_send, c7639sQ);
            if (!zG) {
                if (zG) {
                    jE = AbstractC8407vH.e();
                } else if (z14) {
                    jE = C8427vM.d;
                } else {
                    c4506gi.a();
                    jE = C4506gi.c().r;
                }
            } else if (zG) {
                jE = AbstractC8407vH.e();
            } else if (z14) {
                jE = C8427vM.d;
            } else {
                c4506gi.a();
                jE = C4506gi.c().r;
            }
            AbstractC3760dw0.a(c6986pz0M3, strI4, d.l(c2527Yh1, 18), jE, c7639sQ, 384, 0);
            c7639sQ.r(true);
            c7639sQ.r(true);
            str6 = str5;
            z16 = z9;
            interfaceC0035Ai4 = interfaceC0035Ai3;
            z17 = z7;
            i23 = i17;
            z18 = z8;
            j8 = j4;
            j9 = j7;
        } else {
            c7639sQ.X();
            if ((i2 & 1) != 0) {
                if (i26 != 0) {
                    z4 = false;
                }
                if (i6 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                if (i8 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i10 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i13 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if ((i4 & 1024) != 0) {
                    C4506gi.a.a();
                    j4 = C4506gi.c().i;
                } else {
                    j4 = j2;
                }
                if ((i4 & 2048) != 0) {
                    C4506gi.a.a();
                    z7 = z5;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    z8 = z6;
                    z9 = z4;
                    i17 = 6;
                    str4 = str3;
                    j5 = C4506gi.c().j;
                } else {
                    z7 = z5;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    z8 = z6;
                    str4 = str3;
                    z9 = z4;
                    i17 = 6;
                    j5 = j3;
                }
            } else {
                if (i26 != 0) {
                    z4 = false;
                }
                if (i6 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                if (i8 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i10 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i13 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if ((i4 & 1024) != 0) {
                    C4506gi.a.a();
                    j4 = C4506gi.c().i;
                } else {
                    j4 = j2;
                }
                if ((i4 & 2048) != 0) {
                    C4506gi.a.a();
                    z7 = z5;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    z8 = z6;
                    z9 = z4;
                    i17 = 6;
                    str4 = str3;
                    j5 = C4506gi.c().j;
                } else {
                    z7 = z5;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    z8 = z6;
                    str4 = str3;
                    z9 = z4;
                    i17 = 6;
                    j5 = j3;
                }
            }
            c7639sQ.s();
            if (AbstractC8011tn2.o(str) ^ true) {
            }
            c4506gi = C4506gi.a;
            c4506gi.a();
            qw1B = RW1.b((C4506gi.b().P * 20) + 8);
            if (z10) {
                j6 = j;
            } else {
                c4506gi.a();
                j6 = C4506gi.c().i;
            }
            interfaceC2232Vl2A = AbstractC1460Oa2.a(j6, null, "sendEnabled", c7639sQ, 384, 10);
            zG = AbstractC6647oh3.g();
            c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh1, 1.0f);
            gd0 = AbstractC5416k63.a;
            if (zG) {
                interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.T, 999);
            } else {
                interfaceC3170bi1B = C4401gJ2.b(1, j5, a.b(AbstractC7183qh3.a(c2527Yh1, qw1B), j4, gd0), qw1B);
            }
            InterfaceC3170bi1 interfaceC3170bi1M3 = androidx.compose.foundation.layout.a.m(interfaceC3170bi1D3.k(interfaceC3170bi1B), AbstractC7156qc1.a + 2);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            i18 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M3);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z11 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z11) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            j7 = j5;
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
                mp4 = mp2;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i18))) {
                }
                mp5 = C4962iQ.d;
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                if (interfaceC0035Ai3 != null) {
                    c7639sQ.b0(-997430376);
                    Ze3.a(interfaceC0035Ai3, d.l(c2527Yh1, 38), false, null, null, SO.a, c7639sQ, ((i15 >> 15) & 14) | 196656, 28);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-997060267);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.c));
                    c7639sQ.r(false);
                }
                if (z7) {
                    i19 = 1;
                } else {
                    i19 = i17;
                }
                ZA2 za2B4 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                c4506gi.a();
                za2B = ZA2.b(za2B4, C4506gi.c().p, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                c0453Ei2 = new C0453Ei2(j);
                if (z7) {
                    i20 = 4;
                } else {
                    i20 = 1;
                }
                c9476zG0 = new C9476zG0(0, null, 0, i20, 119);
                c7639sQ.b0(-586334390);
                boolean zH5 = c7639sQ.h(z10);
                i21 = i15 & 896;
                if (i21 == 256) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zH5 | z12;
                objQ = c7639sQ.Q();
                C6536oI c6536oI5 = C6300nQ.a;
                if (z13) {
                    objQ = new C3277c70(2, interfaceC0035Ai0, z10);
                    c7639sQ.l0(objQ);
                } else {
                    objQ = new C3277c70(2, interfaceC0035Ai0, z10);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                c8940xG0 = new C8940xG0(null, null, null, (InterfaceC0139Bi0) objQ, 31);
                z14 = z10;
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                str5 = str4;
                mp6 = mp4;
                AbstractC7213qp.a(str, interfaceC0139Bi0, androidx.compose.foundation.layout.a.o(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), AbstractC7156qc1.b, 0.0f, 2), false, false, za2B, c9476zG0, c8940xG0, z7, i19, 0, null, null, null, c0453Ei2, ZF2.m(-1700265019, c7639sQ, new C1306Mo0(str, 2, str5)), c7639sQ, (i15 & 126) | ((i15 << 3) & 234881024), 196608, 15384);
                if (zG) {
                    f = 42;
                } else {
                    f = 38;
                }
                InterfaceC3170bi1 interfaceC3170bi1L5 = d.l(c2527Yh1, f);
                if (zG) {
                    if (z14) {
                        kh = KH.S;
                    } else {
                        kh = KH.R;
                    }
                    interfaceC3170bi1B2 = AbstractC6647oh3.f(c2527Yh1, kh, 42);
                } else {
                    interfaceC3170bi1B2 = a.b(AbstractC7183qh3.a(c2527Yh1, RW1.a), ((C8427vM) interfaceC2232Vl2A.getValue()).a, gd0);
                }
                InterfaceC3170bi1 interfaceC3170bi1K5 = interfaceC3170bi1L5.k(interfaceC3170bi1B2);
                c7639sQ.b0(-586297155);
                if (i21 == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objQ2 = c7639sQ.Q();
                if (z15) {
                    objQ2 = new K4(8, interfaceC0035Ai0);
                    c7639sQ.l0(objQ2);
                } else {
                    objQ2 = new K4(8, interfaceC0035Ai0);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1E5 = a.e(interfaceC3170bi1K5, z14, null, null, (InterfaceC0035Ai0) objQ2, 6);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i22 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E5);
                if (z11) {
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
                Ve3.g(c7639sQ, mp6, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i22, c7639sQ, i22, mp3);
                } else {
                    AbstractC6494o8.n(i22, c7639sQ, i22, mp3);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                C6986pz0 c6986pz0M4 = AbstractC6726p03.m0();
                String strI5 = AbstractC5952m63.i(R.string.shell_common_send, c7639sQ);
                if (!zG) {
                    if (zG) {
                        jE = AbstractC8407vH.e();
                    } else if (z14) {
                        jE = C8427vM.d;
                    } else {
                        c4506gi.a();
                        jE = C4506gi.c().r;
                    }
                } else if (zG) {
                    jE = AbstractC8407vH.e();
                } else if (z14) {
                    jE = C8427vM.d;
                } else {
                    c4506gi.a();
                    jE = C4506gi.c().r;
                }
                AbstractC3760dw0.a(c6986pz0M4, strI5, d.l(c2527Yh1, 18), jE, c7639sQ, 384, 0);
                c7639sQ.r(true);
                c7639sQ.r(true);
                str6 = str5;
                z16 = z9;
                interfaceC0035Ai4 = interfaceC0035Ai3;
                z17 = z7;
                i23 = i17;
                z18 = z8;
                j8 = j4;
                j9 = j7;
            } else {
                mp4 = mp2;
            }
            AbstractC6494o8.n(i18, c7639sQ, i18, mp3);
            mp5 = C4962iQ.d;
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
            if (interfaceC0035Ai3 != null) {
                c7639sQ.b0(-997430376);
                Ze3.a(interfaceC0035Ai3, d.l(c2527Yh1, 38), false, null, null, SO.a, c7639sQ, ((i15 >> 15) & 14) | 196656, 28);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-997060267);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.c));
                c7639sQ.r(false);
            }
            if (z7) {
                i19 = 1;
            } else {
                i19 = i17;
            }
            ZA2 za2B5 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            za2B = ZA2.b(za2B5, C4506gi.c().p, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            c0453Ei2 = new C0453Ei2(j);
            if (z7) {
                i20 = 4;
            } else {
                i20 = 1;
            }
            c9476zG0 = new C9476zG0(0, null, 0, i20, 119);
            c7639sQ.b0(-586334390);
            boolean zH6 = c7639sQ.h(z10);
            i21 = i15 & 896;
            if (i21 == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = zH6 | z12;
            objQ = c7639sQ.Q();
            C6536oI c6536oI6 = C6300nQ.a;
            if (z13) {
                objQ = new C3277c70(2, interfaceC0035Ai0, z10);
                c7639sQ.l0(objQ);
            } else {
                objQ = new C3277c70(2, interfaceC0035Ai0, z10);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            c8940xG0 = new C8940xG0(null, null, null, (InterfaceC0139Bi0) objQ, 31);
            z14 = z10;
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            str5 = str4;
            mp6 = mp4;
            AbstractC7213qp.a(str, interfaceC0139Bi0, androidx.compose.foundation.layout.a.o(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), AbstractC7156qc1.b, 0.0f, 2), false, false, za2B, c9476zG0, c8940xG0, z7, i19, 0, null, null, null, c0453Ei2, ZF2.m(-1700265019, c7639sQ, new C1306Mo0(str, 2, str5)), c7639sQ, (i15 & 126) | ((i15 << 3) & 234881024), 196608, 15384);
            if (zG) {
                f = 42;
            } else {
                f = 38;
            }
            InterfaceC3170bi1 interfaceC3170bi1L6 = d.l(c2527Yh1, f);
            if (zG) {
                if (z14) {
                    kh = KH.S;
                } else {
                    kh = KH.R;
                }
                interfaceC3170bi1B2 = AbstractC6647oh3.f(c2527Yh1, kh, 42);
            } else {
                interfaceC3170bi1B2 = a.b(AbstractC7183qh3.a(c2527Yh1, RW1.a), ((C8427vM) interfaceC2232Vl2A.getValue()).a, gd0);
            }
            InterfaceC3170bi1 interfaceC3170bi1K6 = interfaceC3170bi1L6.k(interfaceC3170bi1B2);
            c7639sQ.b0(-586297155);
            if (i21 == 256) {
                z15 = true;
            } else {
                z15 = false;
            }
            objQ2 = c7639sQ.Q();
            if (z15) {
                objQ2 = new K4(8, interfaceC0035Ai0);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = new K4(8, interfaceC0035Ai0);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1E6 = a.e(interfaceC3170bi1K6, z14, null, null, (InterfaceC0035Ai0) objQ2, 6);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i22 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E6);
            if (z11) {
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
            Ve3.g(c7639sQ, mp6, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i22, c7639sQ, i22, mp3);
            } else {
                AbstractC6494o8.n(i22, c7639sQ, i22, mp3);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
            C6986pz0 c6986pz0M5 = AbstractC6726p03.m0();
            String strI6 = AbstractC5952m63.i(R.string.shell_common_send, c7639sQ);
            if (!zG) {
                if (zG) {
                    jE = AbstractC8407vH.e();
                } else if (z14) {
                    jE = C8427vM.d;
                } else {
                    c4506gi.a();
                    jE = C4506gi.c().r;
                }
            } else if (zG) {
                jE = AbstractC8407vH.e();
            } else if (z14) {
                jE = C8427vM.d;
            } else {
                c4506gi.a();
                jE = C4506gi.c().r;
            }
            AbstractC3760dw0.a(c6986pz0M5, strI6, d.l(c2527Yh1, 18), jE, c7639sQ, 384, 0);
            c7639sQ.r(true);
            c7639sQ.r(true);
            str6 = str5;
            z16 = z9;
            interfaceC0035Ai4 = interfaceC0035Ai3;
            z17 = z7;
            i23 = i17;
            z18 = z8;
            j8 = j4;
            j9 = j7;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9180y91(str, interfaceC0139Bi0, interfaceC0035Ai0, j, z16, interfaceC0035Ai4, str6, z17, i23, z18, j8, j9, i2, i3, i4);
        }
    }

    public static final void d(C2893ag2 c2893ag2, C2624Zf2 c2624Zf2, String str, JB jb, C7639sQ c7639sQ, int i) {
        String strC;
        String strH;
        int i2;
        int i3;
        c7639sQ.d0(-341698429);
        int i4 = c2624Zf2.a;
        int iC = AbstractC0094Ax.C(i4);
        if (iC == 0) {
            strC = PU1.c(c7639sQ, -2048034847, R.string.toolsui_snakes_won, c7639sQ, false);
        } else if (iC != 1) {
            if (iC == 2) {
                i2 = -2048028213;
                i3 = R.string.toolsui_proom_result_aborted;
            } else {
                if (iC != 3) {
                    throw AbstractC3708dj.f(-2048425226, c7639sQ, false);
                }
                i2 = -2048025303;
                i3 = R.string.toolsui_proom_result_ended;
            }
            strC = PU1.c(c7639sQ, i2, i3, c7639sQ, false);
        } else {
            c7639sQ.b0(-2048032243);
            Integer num = c2624Zf2.c;
            strC = AbstractC5952m63.j(R.string.toolsui_snakes_lost, new Object[]{num != null ? c2893ag2.c(num.intValue()) : str}, c7639sQ);
            c7639sQ.r(false);
        }
        String str2 = strC;
        String str3 = c2624Zf2.b;
        if (AbstractC2894ag3.b(str3, "hundred")) {
            strH = PU1.c(c7639sQ, -2048022132, R.string.toolsui_snakes_reason_hundred, c7639sQ, false);
        } else {
            c7639sQ.b0(-2048019313);
            strH = Th3.h(str3, c7639sQ);
            c7639sQ.r(false);
        }
        AbstractC7956tb3.d(str2, AbstractC6726p03.s(), i4 == 1, null, strH, ZF2.m(-833011807, c7639sQ, new C8880x3((Object) c2624Zf2, (Object) c2893ag2, str, (HH0) jb, 20)), c7639sQ, 196608, 8);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8((Object) c2893ag2, (Object) c2624Zf2, (Serializable) str, (InterfaceC0035Ai0) jb, i, 18);
        }
    }

    /* JADX WARN: Code duplicated, block: B:274:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v115 */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r1v96, types: [boolean, int] */
    public static final void e(FW1 fw1, C5730lH1 c5730lH1, String str, C5998mH1 c5998mH1, C7639sQ c7639sQ, int i) {
        Integer num;
        Object next;
        Object next2;
        String strC;
        int i2;
        InterfaceC6123mk1 interfaceC6123mk1;
        float f;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        String strC2;
        ?? r1;
        int i5;
        int i6;
        boolean z3;
        Object obj;
        String strJ;
        InterfaceC6123mk1 interfaceC6123mk2;
        boolean z4;
        int iIntValue;
        c7639sQ.d0(-256665934);
        A03.e(c7639sQ, new C1792Rf2((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), null), UG2.a);
        C2893ag2 c2893ag2 = (C2893ag2) I2.f(C1169Lf2.g, c7639sQ).getValue();
        c7639sQ.b0(98777627);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        if (c2893ag2 != null) {
            String str2 = fw1.a;
            String str3 = c2893ag2.a;
            if (AbstractC2894ag3.b(str3, str2)) {
                c7639sQ.r(false);
                int i7 = c2893ag2.c;
                YB0 it = AbstractC9316yf3.o(0, i7).iterator();
                do {
                    boolean z5 = it.Q;
                    num = c2893ag2.d;
                    if (!z5) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    iIntValue = ((Number) next).intValue();
                    if (num == null) {
                        break;
                    }
                } while (iIntValue == num.intValue());
                Integer num2 = (Integer) next;
                Iterator it2 = fw1.c.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!(!AbstractC2894ag3.b(((C8201uW1) next2).a, str)));
                C8201uW1 c8201uW1 = (C8201uW1) next2;
                String str4 = c8201uW1 != null ? c8201uW1.a : null;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = str4;
                if (num2 != null) {
                    strC = c2893ag2.c(num2.intValue());
                    if (AbstractC8011tn2.o(strC)) {
                        strC = null;
                    }
                    if (strC == null) {
                        strC = "?";
                    }
                } else {
                    strC = "?";
                }
                String str6 = strC;
                InterfaceC6123mk1 interfaceC6123mk1F = I2.f(C1169Lf2.i, c7639sQ);
                InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c5730lH1.k, c7639sQ);
                Object objQ = c7639sQ.Q();
                Object obj2 = C6300nQ.a;
                if (objQ == obj2) {
                    objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
                }
                WU wu = ((DQ) objQ).O;
                c7639sQ.b0(98804699);
                Object objQ2 = c7639sQ.Q();
                H53 h53 = H53.Y;
                if (objQ2 == obj2) {
                    objQ2 = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(objQ2);
                }
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ2;
                Object objI = AbstractC9355yo2.i(98806619, c7639sQ, false);
                if (objI == obj2) {
                    objI = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(objI);
                }
                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI;
                Object objI2 = AbstractC9355yo2.i(98808379, c7639sQ, false);
                if (objI2 == obj2) {
                    objI2 = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(objI2);
                }
                InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI2;
                Object objI3 = AbstractC9355yo2.i(98810019, c7639sQ, false);
                if (objI3 == obj2) {
                    objI3 = T03.h(null, h53);
                    c7639sQ.l0(objI3);
                }
                InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI3;
                c7639sQ.r(false);
                String string = num != null ? num.toString() : null;
                c7639sQ.b0(98815042);
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == obj2) {
                    objQ3 = AbstractC3708dj.h(c7639sQ);
                }
                C2628Zg2 c2628Zg2 = (C2628Zg2) objQ3;
                c7639sQ.r(false);
                c7639sQ.b0(98817069);
                boolean zG = c7639sQ.g(str3);
                Object objQ4 = c7639sQ.Q();
                if (zG || objQ4 == obj2) {
                    objQ4 = R03.d(((List) interfaceC6123mk1F2.getValue()).size());
                    c7639sQ.l0(objQ4);
                }
                c7639sQ.r(false);
                Map mapV = AbstractC6086mc3.v(c7639sQ);
                A03.e(c7639sQ, new C1896Sf2(mapV, c2628Zg2, str, string, interfaceC6123mk1F2, (C8322uy1) objQ4, null), Integer.valueOf(((List) interfaceC6123mk1F2.getValue()).size()));
                InterfaceC6123mk1 interfaceC6123mk1K = T03.k(c7639sQ, new C2104Uf2(2, null), Long.valueOf(System.currentTimeMillis()));
                c7639sQ.b0(98837887);
                ZB0 zb0O = AbstractC9316yf3.o(0, i7);
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                YB0 it3 = zb0O.iterator();
                while (it3.Q) {
                    int iA = it3.a();
                    c7639sQ.b0(98838071);
                    String strJ2 = (num != null && iA == num.intValue()) ? AbstractC5952m63.j(R.string.toolsui_proom_you, new Object[]{c2893ag2.c(iA)}, c7639sQ) : c2893ag2.c(iA);
                    c7639sQ.r(false);
                    arrayList.add(strJ2);
                }
                c7639sQ.r(false);
                D03.a(c2893ag2.f, arrayList, c2893ag2.d, f(interfaceC6123mk3), c2893ag2.l, c2893ag2.r, c7639sQ, 294984, 0);
                boolean z6 = i7 > 2;
                long j = 0;
                Set set = c2893ag2.l;
                if (z6) {
                    c7639sQ.b0(-1230758499);
                    c7639sQ.b0(98852259);
                    if (c2893ag2.b()) {
                        Iterator it4 = B52.e(set, c2893ag2.r).iterator();
                        while (it4.hasNext()) {
                            int iIntValue2 = ((Number) it4.next()).intValue();
                            c7639sQ.b0(98853716);
                            if (num != null && iIntValue2 == num.intValue()) {
                                z4 = false;
                            } else {
                                z4 = false;
                                AbstractC6622oc3.c(AbstractC5952m63.j(R.string.toolsui_plobby_away_line, new Object[]{c2893ag2.c(iIntValue2)}, c7639sQ), false, c7639sQ, 0, 2);
                            }
                            c7639sQ.r(z4);
                        }
                    }
                    c7639sQ.r(false);
                    if (c2893ag2.a() && c2893ag2.b()) {
                        AbstractC6622oc3.c(AbstractC5952m63.i(R.string.toolsui_plobby_you_left, c7639sQ), false, c7639sQ, 0, 2);
                    }
                    c7639sQ.r(false);
                } else if (num2 != null && set.contains(num2) && c2893ag2.b()) {
                    c7639sQ.b0(-1230228089);
                    AbstractC6622oc3.c(AbstractC5952m63.j(R.string.toolsui_proom_away, new Object[]{str6}, c7639sQ), false, c7639sQ, 0, 2);
                    long j2 = c2893ag2.m;
                    boolean z7 = j2 == 0 || ((Number) interfaceC6123mk1K.getValue()).longValue() >= j2;
                    String strI = AbstractC5952m63.i(R.string.toolsui_proom_claim_wait, c7639sQ);
                    if (z7) {
                        AbstractC7956tb3.r(AbstractC5952m63.i(R.string.toolsui_proom_claim, c7639sQ), new TB((C3639dU) wu, strI, interfaceC6123mk6, 3), null, AbstractC6726p03.s(), null, false, c7639sQ, 0, 52);
                    }
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-1229703383);
                    c7639sQ.r(false);
                }
                List list = c2893ag2.g;
                C7739sm2 c7739sm2 = (C7739sm2) AbstractC6552oM.S(list);
                long jHashCode = (((long) str3.hashCode()) * ((long) 1000)) + ((long) list.size());
                if (c7739sm2 != null) {
                    long size = (((long) c7739sm2.a().size()) * 170) + 700;
                    int iC = AbstractC0094Ax.C(c7739sm2.f);
                    if (iC != 0) {
                        i2 = 1;
                        if (iC == 1) {
                            j = 900;
                        } else {
                            if (iC != 2) {
                                throw new C6288nN();
                            }
                            j = 1200;
                        }
                    } else {
                        i2 = 1;
                    }
                    j = size + j + 250;
                } else {
                    i2 = 1;
                }
                int i8 = i & 896;
                int i9 = i2;
                AbstractC4738ha3.d(c2893ag2.a, (List) interfaceC6123mk1F2.getValue(), str, string, c2893ag2.i, c2893ag2.b(), j + 100, c7639sQ, i8 | 64);
                C2624Zf2 c2624Zf2 = c2893ag2.k;
                String str7 = c2624Zf2 != null ? str3 : null;
                int i10 = c2624Zf2 != null ? c2624Zf2.a : 0;
                int i11 = i10 == 0 ? -1 : AbstractC2208Vf2.a[AbstractC0094Ax.C(i10)];
                AbstractC4738ha3.a(str7, i11 != i9 ? i11 != 2 ? null : EnumC8377v92.i0 : EnumC8377v92.h0, j, c7639sQ, 0);
                InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                int i12 = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                InterfaceC5041ii interfaceC5041ii = c7639sQ.a;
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
                MP mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                MP mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                MP mp3 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i12))) {
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                }
                MP mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                b bVar = b.a;
                String strI2 = AbstractC5952m63.i(R.string.toolsui_snakes_board_desc, c7639sQ);
                c7639sQ.b0(-410409942);
                Object objQ5 = c7639sQ.Q();
                if (objQ5 == obj2) {
                    interfaceC6123mk1 = interfaceC6123mk3;
                    objQ5 = new C3819e82(interfaceC6123mk1, 3);
                    c7639sQ.l0(objQ5);
                } else {
                    interfaceC6123mk1 = interfaceC6123mk3;
                }
                c7639sQ.r(false);
                InterfaceC6123mk1 interfaceC6123mk7 = interfaceC6123mk1;
                AbstractC3156bf2.a(c2893ag2.f, c7739sm2, jHashCode, strI2, null, (InterfaceC0139Bi0) objQ5, c7639sQ, 196680, 16);
                InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(bVar.a(), 8);
                C6648oi c6648oi = AbstractC8255ui.g;
                C1206Lp c1206Lp = C8289uq0.a0;
                MM mmA = KM.a(c6648oi, c1206Lp, c7639sQ, 6);
                int i13 = c7639sQ.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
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
                Ve3.g(c7639sQ, mp, mmA);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i13))) {
                    AbstractC6494o8.n(i13, c7639sQ, i13, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                ArrayList arrayList2 = new ArrayList();
                ListIterator listIterator = c2628Zg2.listIterator();
                while (true) {
                    C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                    if (!c2042Tq0.hasNext()) {
                        break;
                    }
                    Object next3 = c2042Tq0.next();
                    if (((Number) interfaceC6123mk1K.getValue()).longValue() - ((C0390Dt) next3).d < 4500) {
                        arrayList2.add(next3);
                    }
                }
                MM mmA2 = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 0);
                int i14 = c7639sQ.P;
                AB1 ab1N3 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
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
                Ve3.g(c7639sQ, C4962iQ.f, mmA2);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N3);
                MP mp5 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i14))) {
                    AbstractC6494o8.n(i14, c7639sQ, i14, mp5);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C3);
                c7639sQ.b0(1731123865);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : arrayList2) {
                    if (!((C0390Dt) obj3).c) {
                        arrayList3.add(obj3);
                    }
                }
                Iterator it5 = AbstractC6552oM.m0(2, arrayList3).iterator();
                while (it5.hasNext()) {
                    AbstractC6086mc3.a((C0390Dt) it5.next(), ((Number) interfaceC6123mk1K.getValue()).longValue(), c7639sQ, 0);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                MM mmA3 = KM.a(AbstractC8255ui.c, C8289uq0.c0, c7639sQ, 48);
                int i15 = c7639sQ.P;
                AB1 ab1N4 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD2 = C4962iQ.b;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, mmA3);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N4);
                MP mp6 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i15))) {
                    AbstractC6494o8.n(i15, c7639sQ, i15, mp6);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C4);
                c7639sQ.b0(1731128921);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : arrayList2) {
                    if (((C0390Dt) obj4).c) {
                        arrayList4.add(obj4);
                    }
                }
                Iterator it6 = AbstractC6552oM.m0(2, arrayList4).iterator();
                while (it6.hasNext()) {
                    AbstractC6086mc3.a((C0390Dt) it6.next(), ((Number) interfaceC6123mk1K.getValue()).longValue(), c7639sQ, 0);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                c7639sQ.r(true);
                c7639sQ.r(true);
                if (!c2893ag2.i || ((Boolean) interfaceC6123mk7.getValue()).booleanValue() || ((C0129Bf2) interfaceC6123mk1F.getValue()).a) {
                    f = 1.0f;
                    z = false;
                } else {
                    f = 1.0f;
                    z = true;
                }
                Bb3.d(d.d(c2527Yh1, f), 0.0f, 0L, null, null, null, null, ZF2.m(1747254819, c7639sQ, new T52(c7739sm2, jHashCode, z, c2893ag2, arrayList, interfaceC6123mk7, interfaceC6123mk1F, 1)), c7639sQ, 12582918, 126);
                c7639sQ.b0(98986741);
                if (c2893ag2.j) {
                    z2 = false;
                } else {
                    z2 = false;
                    AbstractC6622oc3.c(AbstractC5952m63.i(R.string.toolsui_proom_history_bad, c7639sQ), true, c7639sQ, 48, 0);
                }
                c7639sQ.r(z2);
                AbstractC6726p03 abstractC6726p03 = ((C0129Bf2) interfaceC6123mk1F.getValue()).b;
                c7639sQ.b0(98990120);
                if (abstractC6726p03 == null) {
                    r1 = 0;
                } else {
                    c7639sQ.b0(1338137057);
                    if (abstractC6726p03 instanceof C9315yf2) {
                        c7639sQ.b0(-2104065779);
                        switch (AbstractC0094Ax.C(((C9315yf2) abstractC6726p03).b)) {
                            case 0:
                            case 2:
                                strC2 = PU1.c(c7639sQ, -1453334237, R.string.toolsui_play_err_room_closed, c7639sQ, false);
                                c7639sQ.r(false);
                                break;
                            case 1:
                                i5 = -1453331139;
                                i6 = R.string.toolsui_play_room_none;
                                strC2 = PU1.c(c7639sQ, i5, i6, c7639sQ, false);
                                c7639sQ.r(false);
                                break;
                            case 3:
                                strC2 = PU1.c(c7639sQ, -1453345087, R.string.toolsui_proom_err_not_turn, c7639sQ, false);
                                c7639sQ.r(false);
                                break;
                            case 4:
                            case 5:
                                i5 = -1453338176;
                                i6 = R.string.toolsui_proom_history_bad;
                                strC2 = PU1.c(c7639sQ, i5, i6, c7639sQ, false);
                                c7639sQ.r(false);
                                break;
                            case 6:
                                i5 = -1453342238;
                                i6 = R.string.toolsui_proom_rated_no_maya;
                                strC2 = PU1.c(c7639sQ, i5, i6, c7639sQ, false);
                                c7639sQ.r(false);
                                break;
                            case 7:
                                c7639sQ.b0(-1453328313);
                                strC2 = AbstractC5952m63.j(R.string.toolsui_proom_err_server, new Object[]{"roll"}, c7639sQ);
                                c7639sQ.r(false);
                                c7639sQ.r(false);
                                break;
                            default:
                                throw AbstractC3708dj.f(-1453794386, c7639sQ, false);
                        }
                    } else if (abstractC6726p03 instanceof C9583zf2) {
                        c7639sQ.b0(-2103395931);
                        String str8 = ((C9583zf2) abstractC6726p03).b;
                        int iHashCode = str8.hashCode();
                        if (iHashCode != -346628827) {
                            if (iHashCode != 90385053) {
                                if (iHashCode == 247578960 && str8.equals("room_closed")) {
                                    strC2 = PU1.c(c7639sQ, -1453317629, R.string.toolsui_play_err_room_closed, c7639sQ, false);
                                } else {
                                    c7639sQ.b0(-1453315385);
                                    strC2 = AbstractC5952m63.j(R.string.toolsui_proom_err_server, new Object[]{str8}, c7639sQ);
                                    c7639sQ.r(false);
                                }
                            } else if (str8.equals("not_your_turn")) {
                                strC2 = PU1.c(c7639sQ, -1453323295, R.string.toolsui_proom_err_not_turn, c7639sQ, false);
                            } else {
                                c7639sQ.b0(-1453315385);
                                strC2 = AbstractC5952m63.j(R.string.toolsui_proom_err_server, new Object[]{str8}, c7639sQ);
                                c7639sQ.r(false);
                            }
                        } else if (str8.equals("bad_seq")) {
                            strC2 = PU1.c(c7639sQ, -1453320512, R.string.toolsui_proom_err_bad_seq, c7639sQ, false);
                        } else {
                            c7639sQ.b0(-1453315385);
                            strC2 = AbstractC5952m63.j(R.string.toolsui_proom_err_server, new Object[]{str8}, c7639sQ);
                            c7639sQ.r(false);
                        }
                        c7639sQ.r(false);
                    } else {
                        if (abstractC6726p03.equals(C9047xf2.b)) {
                            i3 = -1453312257;
                            i4 = R.string.toolsui_play_err_offline;
                        } else if (abstractC6726p03.equals(C9047xf2.d)) {
                            i3 = -1453309537;
                            i4 = R.string.toolsui_play_err_timeout;
                        } else {
                            if (!abstractC6726p03.equals(C9047xf2.c)) {
                                throw AbstractC3708dj.f(-1453794386, c7639sQ, false);
                            }
                            i3 = -1453306714;
                            i4 = R.string.toolsui_snakes_err_roll_unknown;
                        }
                        strC2 = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                    }
                    c7639sQ.r(false);
                    r1 = 0;
                    AbstractC6622oc3.c(strC2, true, c7639sQ, 48, 0);
                }
                c7639sQ.r(r1);
                String str9 = (String) interfaceC6123mk6.getValue();
                c7639sQ.b0(98991949);
                if (str9 != null) {
                    AbstractC6622oc3.c(str9, r1, c7639sQ, r1, 2);
                }
                c7639sQ.r(r1);
                c7639sQ.b0(98993610);
                if (c2624Zf2 != null && !((Boolean) interfaceC6123mk7.getValue()).booleanValue()) {
                    d(c2893ag2, c2624Zf2, str6, new JB((C3639dU) wu, 19), c7639sQ, 8);
                }
                c7639sQ.r(false);
                C3639dU c3639dU = (C3639dU) wu;
                AbstractC7956tb3.a(null, ZF2.m(1030379228, c7639sQ, new C6780pC(c2893ag2, fw1, z, c3639dU, interfaceC6123mk4, interfaceC6123mk5)), c7639sQ, 48);
                c7639sQ.b0(99021329);
                if (c2893ag2.b() && c2893ag2.q) {
                    z3 = false;
                    AbstractC6622oc3.c(AbstractC5952m63.i(R.string.toolsui_proom_rated_no_maya, c7639sQ), false, c7639sQ, 0, 2);
                } else {
                    z3 = false;
                }
                c7639sQ.r(z3);
                c7639sQ.b0(99024878);
                if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                    if (i7 > 2) {
                        strJ = PU1.c(c7639sQ, 99029583, R.string.toolsui_plobby_resign_group_q, c7639sQ, false);
                    } else {
                        c7639sQ.b0(99031517);
                        strJ = AbstractC5952m63.j(R.string.toolsui_snakes_room_resign_confirm, new Object[]{str6}, c7639sQ);
                        c7639sQ.r(false);
                    }
                    c7639sQ.b0(99034482);
                    Object objQ6 = c7639sQ.Q();
                    obj = obj2;
                    if (objQ6 == obj) {
                        interfaceC6123mk2 = interfaceC6123mk4;
                        objQ6 = new C9176y82(interfaceC6123mk2, 14);
                        c7639sQ.l0(objQ6);
                    } else {
                        interfaceC6123mk2 = interfaceC6123mk4;
                    }
                    c7639sQ.r(false);
                    AbstractC9564zb3.b(strJ, (InterfaceC0035Ai0) objQ6, AbstractC5952m63.i(R.string.toolsui_snakes_cancel, c7639sQ), null, AbstractC5952m63.i(R.string.toolsui_snakes_yes, c7639sQ), new OB(c3639dU, interfaceC6123mk2, 6), true, c7639sQ, 1572912, 8);
                } else {
                    obj = obj2;
                }
                c7639sQ.r(false);
                if (((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                    boolean zD = c5998mH1.d(str5);
                    boolean zC = c5998mH1.c(str5);
                    List list2 = (List) interfaceC6123mk1F2.getValue();
                    c7639sQ.b0(99048717);
                    Object objQ7 = c7639sQ.Q();
                    if (objQ7 == obj) {
                        objQ7 = new C9176y82(interfaceC6123mk5, 15);
                        c7639sQ.l0(objQ7);
                    }
                    c7639sQ.r(false);
                    AbstractC6086mc3.b(fw1, c5730lH1, str, string, str6, zD, zC, list2, mapV, (InterfaceC0035Ai0) objQ7, c7639sQ, i8 | 956301384);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C1688Qf2(fw1, c5730lH1, str, c5998mH1, i, 0);
                    return;
                }
                return;
            }
        }
        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, C8289uq0.b0, AbstractC8439vP.a, c7639sQ, 14155782, 62);
        c7639sQ.r(false);
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C1688Qf2(fw1, c5730lH1, str, c5998mH1, i, 1);
        }
    }

    public static final boolean f(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }
}
