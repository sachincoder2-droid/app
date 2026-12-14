package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: ah3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2899ah3 {
    public static final void a(C2234Vm0 c2234Vm0, InterfaceC3170bi1 interfaceC3170bi1, DJ0 dj0, InterfaceC1967Sx1 interfaceC1967Sx1, boolean z, InterfaceC7451ri interfaceC7451ri, InterfaceC6916pi interfaceC6916pi, C6060mX c6060mX, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        DJ0 dj1;
        C6060mX c6060mXC;
        int i4;
        boolean z3;
        boolean z4;
        DJ0 dj2;
        boolean z5;
        C6060mX c6060mX2;
        boolean z6;
        int i5 = 1;
        int i6 = 6;
        c7639sQ.d0(1485410512);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(c2234Vm0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.g(interfaceC1967Sx1) ? 2048 : 1024;
        }
        int i7 = i2 | 24576;
        if ((i & 196608) == 0) {
            i7 |= c7639sQ.g(interfaceC7451ri) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i7 |= c7639sQ.g(interfaceC6916pi) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i7 |= 4194304;
        }
        int i8 = i7 | 100663296;
        if ((805306368 & i) == 0) {
            i8 |= c7639sQ.i(interfaceC0139Bi0) ? 536870912 : 268435456;
        }
        int i9 = i8;
        if ((i9 & 306783379) == 306783378 && c7639sQ.F()) {
            c7639sQ.V();
            dj2 = dj0;
            z5 = z;
            c6060mX2 = c6060mX;
            z6 = z2;
        } else {
            c7639sQ.X();
            int i10 = i & 1;
            C6536oI c6536oI = C6300nQ.a;
            int i11 = 0;
            if (i10 == 0 || c7639sQ.D()) {
                C7344rJ0 c7344rJ0 = FJ0.a;
                Object[] objArr = new Object[0];
                YJ1 yj1 = DJ0.t;
                boolean zE = c7639sQ.e(0) | c7639sQ.e(0);
                Object objQ = c7639sQ.Q();
                if (zE || objQ == c6536oI) {
                    objQ = new BJ(i11, i11, i5);
                    c7639sQ.l0(objQ);
                }
                i3 = 0;
                int i12 = i9 & (-29361025);
                dj1 = (DJ0) AbstractC6374ng3.d(objArr, yj1, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4);
                c6060mXC = Bh3.c(c7639sQ);
                i4 = i12;
                z3 = true;
                z4 = false;
            } else {
                c7639sQ.V();
                i4 = i9 & (-29361025);
                dj1 = dj0;
                z4 = z;
                c6060mXC = c6060mX;
                z3 = z2;
                i3 = 0;
            }
            c7639sQ.s();
            int i13 = i4 >> 3;
            int i14 = (i4 & 14) | ((i4 >> 15) & 112) | (i13 & 896);
            int i15 = (((((i14 & 14) ^ 6) <= 4 || !c7639sQ.g(c2234Vm0)) && (i14 & 6) != 4) ? i3 : 1) | (((((i14 & 112) ^ 48) <= 32 || !c7639sQ.g(interfaceC6916pi)) && (i14 & 48) != 32) ? i3 : 1);
            if ((((i14 & 896) ^ 384) <= 256 || !c7639sQ.g(interfaceC1967Sx1)) && (i14 & 384) != 256) {
                i5 = i3;
            }
            int i16 = i15 | i5;
            Object objQ2 = c7639sQ.Q();
            if (i16 != 0 || objQ2 == c6536oI) {
                objQ2 = new C2442Xm0(new U7(interfaceC1967Sx1, c2234Vm0, interfaceC6916pi, i6));
                c7639sQ.l0(objQ2);
            }
            int i17 = (i13 & 14) | 196608 | (i4 & 7168) | (57344 & i4) | (i13 & 29360128);
            int i18 = i4 << 9;
            AbstractC3167bh3.a(interfaceC3170bi1, dj1, (C2442Xm0) objQ2, interfaceC1967Sx1, z4, c6060mXC, z3, interfaceC7451ri, interfaceC6916pi, interfaceC0139Bi0, c7639sQ, i17 | (234881024 & i18) | (i18 & 1879048192), (i4 >> 27) & 14);
            dj2 = dj1;
            z5 = z4;
            c6060mX2 = c6060mXC;
            z6 = z3;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C4399gJ0(c2234Vm0, interfaceC3170bi1, dj2, interfaceC1967Sx1, z5, interfaceC7451ri, interfaceC6916pi, c6060mX2, z6, interfaceC0139Bi0, i);
        }
    }

    public static C6788pE b(long j, C7639sQ c7639sQ) {
        long j2 = C8427vM.h;
        AM am = (AM) c7639sQ.l(BM.a);
        C6788pE c6788pE = am.Q;
        if (c6788pE == null) {
            long jC = BM.c(am, AbstractC7859tE.d);
            long j3 = C8427vM.g;
            int i = AbstractC7859tE.b;
            long jC2 = BM.c(am, i);
            int i2 = AbstractC7859tE.c;
            c6788pE = new C6788pE(jC, j3, jC2, j3, C8427vM.b(0.38f, BM.c(am, i2)), j3, C8427vM.b(0.38f, BM.c(am, i2)), BM.c(am, i), BM.c(am, AbstractC7859tE.f), C8427vM.b(0.38f, BM.c(am, i2)), C8427vM.b(0.38f, BM.c(am, AbstractC7859tE.e)), C8427vM.b(0.38f, BM.c(am, i2)));
            am.Q = c6788pE;
        }
        long j4 = C8427vM.g;
        long j5 = j2 != 16 ? j2 : c6788pE.a;
        long j6 = j4 != 16 ? j4 : c6788pE.b;
        long j7 = j != 16 ? j : c6788pE.c;
        long j8 = j4 != 16 ? j4 : c6788pE.d;
        long j9 = j2 != 16 ? j2 : c6788pE.e;
        if (j4 == 16) {
            j4 = c6788pE.f;
        }
        long j10 = j4;
        long j11 = j2 != 16 ? j2 : c6788pE.g;
        long j12 = j != 16 ? j : c6788pE.h;
        long j13 = j2 != 16 ? j2 : c6788pE.i;
        long j14 = j2 != 16 ? j2 : c6788pE.j;
        long j15 = j2 != 16 ? j2 : c6788pE.k;
        if (j2 == 16) {
            j2 = c6788pE.l;
        }
        return new C6788pE(j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j2);
    }

    public static Bundle c(Parcel parcel, int i) {
        int iO = o(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iO == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iO);
        return bundle;
    }

    public static byte[] d(Parcel parcel, int i) {
        int iO = o(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iO == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iO);
        return bArrCreateByteArray;
    }

    public static Parcelable e(Parcel parcel, int i, Parcelable.Creator creator) {
        int iO = o(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iO == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iO);
        return parcelable;
    }

    public static String f(Parcel parcel, int i) {
        int iO = o(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iO == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iO);
        return string;
    }

    public static String[] g(Parcel parcel, int i) {
        int iO = o(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iO == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iO);
        return strArrCreateStringArray;
    }

    public static Object[] h(Parcel parcel, int i, Parcelable.Creator creator) {
        int iO = o(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iO == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iO);
        return objArrCreateTypedArray;
    }

    public static ArrayList i(Parcel parcel, int i, Parcelable.Creator creator) {
        int iO = o(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iO == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iO);
        return arrayListCreateTypedArrayList;
    }

    public static void j(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new C6288nN(AbstractC6494o8.j("Overread allowed size end=", i), parcel);
        }
    }

    public static boolean k(Parcel parcel, int i) {
        s(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static double l(Parcel parcel, int i) {
        s(parcel, i, 8);
        return parcel.readDouble();
    }

    public static int m(Parcel parcel, int i) {
        s(parcel, i, 4);
        return parcel.readInt();
    }

    public static long n(Parcel parcel, int i) {
        s(parcel, i, 8);
        return parcel.readLong();
    }

    public static int o(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void p(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + o(parcel, i));
    }

    public static int q(Parcel parcel) {
        int i = parcel.readInt();
        int iO = o(parcel, i);
        char c = (char) i;
        int iDataPosition = parcel.dataPosition();
        if (c != 20293) {
            throw new C6288nN("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i))), parcel);
        }
        int i2 = iO + iDataPosition;
        if (i2 < iDataPosition || i2 > parcel.dataSize()) {
            throw new C6288nN(AbstractC1258Mc0.h(iDataPosition, i2, "Size read is invalid start=", " end="), parcel);
        }
        return i2;
    }

    public static String r(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strF;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                strF = "null";
            } else {
                try {
                    strF = obj.toString();
                } catch (Exception e) {
                    String strG = NK.g(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strG), (Throwable) e);
                    strF = AbstractC6079mb1.f("<", strG, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i2] = strF;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static void s(Parcel parcel, int i, int i2) {
        int iO = o(parcel, i);
        if (iO == i2) {
            return;
        }
        throw new C6288nN(NK.h(AbstractC1329Mu.k(i2, iO, "Expected size ", " got ", " (0x"), Integer.toHexString(iO), ")"), parcel);
    }
}
