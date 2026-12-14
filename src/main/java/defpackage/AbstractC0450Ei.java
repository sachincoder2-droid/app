package defpackage;

import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Ei, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0450Ei extends AbstractC5813lb3 {
    public static ArrayList A(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object B(Object[] objArr, int i) {
        if (i < 0 || i > objArr.length - 1) {
            return null;
        }
        return objArr[i];
    }

    public static int C(Object[] objArr, Object obj) {
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static String D(byte[] bArr, String str, String str2, String str3, InterfaceC0139Bi0 interfaceC0139Bi0, int i) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 32) != 0) {
            interfaceC0139Bi0 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (interfaceC0139Bi0 != null) {
                sb.append((CharSequence) interfaceC0139Bi0.k(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    public static String E(char[] cArr) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (char c : cArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ".");
            }
            sb.append(c);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static String F(Object[] objArr, String str, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            AbstractC6136mn2.a(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static int G(int[] iArr) {
        if (iArr.length != 0) {
            return iArr[iArr.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object H(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        return objArr[objArr.length - 1];
    }

    public static byte[] I(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        return bArrCopyOf;
    }

    public static void J(Object[] objArr) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new IllegalArgumentException("null element found in " + objArr + '.');
            }
        }
    }

    public static List K(Object[] objArr, Comparator comparator) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, objArr.length);
            if (objArr.length > 1) {
                Arrays.sort(objArr, comparator);
            }
        }
        return Arrays.asList(objArr);
    }

    public static int L(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        return i;
    }

    public static List M(int i, byte[] bArr) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("Requested element count ", i, " is less than zero.").toString());
        }
        Q50 q50 = Q50.O;
        if (i == 0) {
            return q50;
        }
        int i2 = 0;
        if (i >= bArr.length) {
            int length = bArr.length;
            if (length == 0) {
                return q50;
            }
            if (length == 1) {
                return Collections.singletonList(Byte.valueOf(bArr[0]));
            }
            ArrayList arrayList = new ArrayList(bArr.length);
            int length2 = bArr.length;
            while (i2 < length2) {
                arrayList.add(Byte.valueOf(bArr[i2]));
                i2++;
            }
            return arrayList;
        }
        if (i == 1) {
            return Collections.singletonList(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList2 = new ArrayList(i);
        int length3 = bArr.length;
        int i3 = 0;
        while (i2 < length3) {
            arrayList2.add(Byte.valueOf(bArr[i2]));
            i3++;
            if (i3 == i) {
                break;
            }
            i2++;
        }
        return arrayList2;
    }

    public static List N(float[] fArr, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("Requested element count ", i, " is less than zero.").toString());
        }
        Q50 q50 = Q50.O;
        if (i == 0) {
            return q50;
        }
        int i2 = 0;
        if (i >= fArr.length) {
            int length = fArr.length;
            if (length == 0) {
                return q50;
            }
            if (length == 1) {
                return Collections.singletonList(Float.valueOf(fArr[0]));
            }
            ArrayList arrayList = new ArrayList(fArr.length);
            int length2 = fArr.length;
            while (i2 < length2) {
                arrayList.add(Float.valueOf(fArr[i2]));
                i2++;
            }
            return arrayList;
        }
        if (i == 1) {
            return Collections.singletonList(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList2 = new ArrayList(i);
        int length3 = fArr.length;
        int i3 = 0;
        while (i2 < length3) {
            arrayList2.add(Float.valueOf(fArr[i2]));
            i3++;
            if (i3 == i) {
                break;
            }
            i2++;
        }
        return arrayList2;
    }

    public static final void O(Object[] objArr, AbstractSet abstractSet) {
        for (Object obj : objArr) {
            abstractSet.add(obj);
        }
    }

    public static List P(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return Q50.O;
        }
        if (length == 1) {
            return Collections.singletonList(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static List Q(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? new ArrayList(new C8523vi(objArr, false)) : Collections.singletonList(objArr[0]);
        }
        return Q50.O;
    }

    public static double i(int[] iArr) {
        double d = 0.0d;
        int i = 0;
        for (int i2 : iArr) {
            d += (double) i2;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / ((double) i);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
    public static boolean j(char[] cArr, char c) {
        int length = cArr.length;
        int i = 0;
        while (i < length) {
            if (c == cArr[i]) {
                if (i >= 0) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return true;
        }
        return false;
    }

    public static boolean k(Object[] objArr, Object obj) {
        return C(objArr, obj) >= 0;
    }

    public static void l(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static void m(char[] cArr, char[] cArr2, int i, int i2, int i3) {
        System.arraycopy(cArr, i2, cArr2, i, i3 - i2);
    }

    public static void n(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static void o(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        System.arraycopy(iArr, 0, iArr2, i, i2);
    }

    public static void p(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static void q(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        System.arraycopy(objArr, i, objArr2, 0, i2 - i);
    }

    public static byte[] r(byte[] bArr, int i, int i2) {
        AbstractC5813lb3.d(i2, bArr.length);
        return Arrays.copyOfRange(bArr, i, i2);
    }

    public static void s(int i, int[] iArr) {
        Arrays.fill(iArr, 0, iArr.length, i);
    }

    public static void t(byte[] bArr) {
        Arrays.fill(bArr, 0, bArr.length, (byte) 0);
    }

    public static void u(char[] cArr) {
        Arrays.fill(cArr, 0, cArr.length, (char) 0);
    }

    public static void v(double[] dArr, double d) {
        Arrays.fill(dArr, 0, dArr.length, d);
    }

    public static void w(float[] fArr, float f) {
        Arrays.fill(fArr, 0, fArr.length, f);
    }

    public static void x(long[] jArr, long j) {
        Arrays.fill(jArr, 0, jArr.length, j);
    }

    public static void y(Object[] objArr, Object obj) {
        Arrays.fill(objArr, 0, objArr.length, obj);
    }

    public static void z(boolean[] zArr) {
        Arrays.fill(zArr, 0, zArr.length, false);
    }
}
