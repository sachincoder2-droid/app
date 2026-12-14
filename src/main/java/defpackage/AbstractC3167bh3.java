package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.lazy.layout.c;
import androidx.security.crypto.MasterKey;
import java.util.List;

/* JADX INFO: renamed from: bh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3167bh3 {
    public static volatile InterfaceC0035Ai0 a;

    /* JADX WARN: Code duplicated, block: B:208:0x0313  */
    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, DJ0 dj0, C2442Xm0 c2442Xm0, InterfaceC1967Sx1 interfaceC1967Sx1, boolean z, C6060mX c6060mX, boolean z2, InterfaceC7451ri interfaceC7451ri, InterfaceC6916pi interfaceC6916pi, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        int i4;
        boolean z3;
        C7639sQ c7639sQ2;
        int i5;
        boolean z4;
        Object objQ;
        c7639sQ.d0(-649686062);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c7639sQ.g(dj0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? c7639sQ.g(c2442Xm0) : c7639sQ.i(c2442Xm0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= c7639sQ.g(interfaceC1967Sx1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= c7639sQ.h(z) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= c7639sQ.h(true) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= c7639sQ.g(c6060mX) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= c7639sQ.h(z2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= c7639sQ.g(interfaceC7451ri) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= c7639sQ.g(interfaceC6916pi) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (c7639sQ.i(interfaceC0139Bi0) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            int i6 = i3 >> 3;
            int i7 = i6 & 14;
            int i8 = i7 | ((i4 << 3) & 112);
            InterfaceC6123mk1 interfaceC6123mk1O = T03.o(interfaceC0139Bi0, c7639sQ);
            boolean z5 = (((i8 & 14) ^ 6) > 4 && c7639sQ.g(dj0)) || (i8 & 6) == 4;
            Object objQ2 = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (z5 || objQ2 == c6536oI) {
                C0675Gm0 c0675Gm0 = C0675Gm0.b0;
                objQ2 = new C5737lJ0(0, 0, InterfaceC2232Vl2.class, T03.e(new C1458Oa0(11, T03.e(new C3480ct(interfaceC6123mk1O, 2), c0675Gm0), dj0), c0675Gm0), "value", "getValue()Ljava/lang/Object;");
                c7639sQ.l0(objQ2);
            }
            ZE0 ze0 = (ZE0) objQ2;
            int i9 = i3 >> 9;
            int i10 = i7 | (i9 & 112);
            boolean z6 = ((((i10 & 112) ^ 48) > 32 && c7639sQ.h(z)) || (i10 & 48) == 32) | ((((i10 & 14) ^ 6) > 4 && c7639sQ.g(dj0)) || (i10 & 6) == 4);
            Object objQ3 = c7639sQ.Q();
            if (z6 || objQ3 == c6536oI) {
                objQ3 = new DK0(dj0);
                c7639sQ.l0(objQ3);
            }
            DK0 dk0 = (DK0) objQ3;
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == c6536oI) {
                objQ4 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ4).O;
            InterfaceC0987Jm0 interfaceC0987Jm0 = (InterfaceC0987Jm0) c7639sQ.l(CQ.e);
            int i11 = (i3 & 524272) | (i9 & 3670016) | (i6 & 29360128);
            boolean zG = ((((29360128 & i11) ^ 12582912) > 8388608 && c7639sQ.g(interfaceC7451ri)) || (i11 & 12582912) == 8388608) | ((((i11 & 896) ^ 384) > 256 && c7639sQ.g(c2442Xm0)) || (i11 & 384) == 256) | ((((i11 & 112) ^ 48) > 32 && c7639sQ.g(dj0)) || (i11 & 48) == 32) | ((((i11 & 7168) ^ 3072) > 2048 && c7639sQ.g(interfaceC1967Sx1)) || (i11 & 3072) == 2048) | ((((57344 & i11) ^ 24576) > 16384 && c7639sQ.h(z)) || (i11 & 24576) == 16384) | ((((458752 & i11) ^ 196608) > 131072 && c7639sQ.h(true)) || (i11 & 196608) == 131072) | ((((i11 & 3670016) ^ 1572864) > 1048576 && c7639sQ.g(interfaceC6916pi)) || (i11 & 1572864) == 1048576) | c7639sQ.g(interfaceC0987Jm0);
            Object objQ5 = c7639sQ.Q();
            if (zG || objQ5 == c6536oI) {
                z3 = true;
                c7639sQ2 = c7639sQ;
                C7077qJ0 c7077qJ0 = new C7077qJ0(dj0, interfaceC1967Sx1, z, ze0, c2442Xm0, interfaceC7451ri, interfaceC6916pi, (C3639dU) wu, interfaceC0987Jm0);
                c7639sQ2.l0(c7077qJ0);
                objQ5 = c7077qJ0;
            } else {
                c7639sQ2 = c7639sQ;
                z3 = true;
            }
            InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) objQ5;
            EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.O;
            InterfaceC3170bi1 interfaceC3170bi1A = c.a(interfaceC3170bi1.k(dj0.i).k(dj0.j), ze0, dk0, enumC1855Rv1, z2, z);
            if ((i7 ^ 6) <= 4 || !c7639sQ2.g(dj0)) {
                i5 = i6;
                if ((i5 & 6) != 4) {
                    z4 = false;
                }
                objQ = c7639sQ.Q();
                if (z4 || objQ == c6536oI) {
                    objQ = new C4131fJ0(dj0);
                    c7639sQ2.l0(objQ);
                }
                AbstractC5843lh3.a(ze0, Ch3.c(AbstractC4237fh3.a(interfaceC3170bi1A, (C4131fJ0) objQ, dj0.l, z, (EnumC8144uI0) c7639sQ2.l(CQ.l), enumC1855Rv1, z2, c7639sQ, (i5 & 7168) | 512 | (i5 & 3670016)).k(dj0.k.i), dj0, enumC1855Rv1, z2, z, c6060mX, dj0.d, c7639sQ), dj0.m, interfaceC0555Fi0, c7639sQ, 0);
            } else {
                i5 = i6;
            }
            z4 = z3;
            objQ = c7639sQ.Q();
            if (z4) {
                objQ = new C4131fJ0(dj0);
                c7639sQ2.l0(objQ);
            } else {
                objQ = new C4131fJ0(dj0);
                c7639sQ2.l0(objQ);
            }
            AbstractC5843lh3.a(ze0, Ch3.c(AbstractC4237fh3.a(interfaceC3170bi1A, (C4131fJ0) objQ, dj0.l, z, (EnumC8144uI0) c7639sQ2.l(CQ.l), enumC1855Rv1, z2, c7639sQ, (i5 & 7168) | 512 | (i5 & 3670016)).k(dj0.k.i), dj0, enumC1855Rv1, z2, z, c6060mX, dj0.d, c7639sQ), dj0.m, interfaceC0555Fi0, c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6273nJ0(interfaceC3170bi1, dj0, c2442Xm0, interfaceC1967Sx1, z, c6060mX, z2, interfaceC7451ri, interfaceC6916pi, interfaceC0139Bi0, i, i2);
        }
    }

    public static void b(Parcel parcel, int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int i2 = i(parcel, i);
        parcel.writeBundle(bundle);
        k(parcel, i2);
    }

    public static void c(Parcel parcel, int i, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int i2 = i(parcel, i);
        parcel.writeByteArray(bArr);
        k(parcel, i2);
    }

    public static void d(Parcel parcel, int i, Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return;
        }
        int i3 = i(parcel, i);
        parcelable.writeToParcel(parcel, i2);
        k(parcel, i3);
    }

    public static void e(Parcel parcel, int i, String str) {
        if (str == null) {
            return;
        }
        int i2 = i(parcel, i);
        parcel.writeString(str);
        k(parcel, i2);
    }

    public static void f(Parcel parcel, int i, String[] strArr) {
        if (strArr == null) {
            return;
        }
        int i2 = i(parcel, i);
        parcel.writeStringArray(strArr);
        k(parcel, i2);
    }

    public static void g(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int i3 = i(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        k(parcel, i3);
    }

    public static void h(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int i2 = i(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            Parcelable parcelable = (Parcelable) list.get(i3);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        k(parcel, i2);
    }

    public static int i(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static int j(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iF = AbstractC3434ch3.f(obj);
        int i2 = iF & i;
        int iL = l(i2, obj3);
        if (iL != 0) {
            int i3 = ~i;
            int i4 = iF & i3;
            int i5 = -1;
            while (true) {
                int i6 = iL - 1;
                int i7 = iArr[i6];
                int i8 = i7 & i;
                if ((i7 & i3) != i4 || !Yg3.d(obj, objArr[i6]) || (objArr2 != null && !Yg3.d(obj2, objArr2[i6]))) {
                    if (i8 == 0) {
                        break;
                    }
                    i5 = i6;
                    iL = i8;
                } else {
                    if (i5 == -1) {
                        o(obj3, i2, i8);
                    } else {
                        iArr[i5] = (iArr[i5] & i3) | (i8 & i);
                    }
                    return i6;
                }
            }
        }
        return -1;
    }

    public static void k(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    public static int l(int i, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & 255;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i] : ((int[]) obj)[i];
    }

    public static void m(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    public static Object n(int i) {
        if (i < 2 || i > 1073741824 || Integer.highestOneBit(i) != i) {
            throw new IllegalArgumentException(AbstractC6494o8.j("must be power of 2 between 2^1 and 2^30: ", i));
        }
        if (i <= 256) {
            return new byte[i];
        }
        return i <= 65536 ? new short[i] : new int[i];
    }

    public static void o(Object obj, int i, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }
}
