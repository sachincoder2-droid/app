package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: renamed from: It2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0913It2 {
    public static final byte[] a;

    static {
        byte[] bArr = new byte[8];
        for (int i = 0; i < 8; i++) {
            int i2 = i * 2;
            String strSubstring = "F04D415941544150".substring(i2, i2 + 2);
            Qg3.g(16);
            bArr[i] = (byte) Integer.parseInt(strSubstring, 16);
        }
        a = bArr;
    }

    public static Integer a(int i, int i2) {
        int iMin = Math.min(i2, 1);
        if (iMin >= Math.max(i, 1)) {
            return Integer.valueOf(iMin);
        }
        return null;
    }

    public static byte[] b(C0991Jn0 c0991Jn0) throws IOException {
        LQ1 lq1 = AbstractC0817Hv2.a;
        C0584Fp1 c0584Fp1 = (C0584Fp1) c0991Jn0.Q;
        byte[] bArrJ = j(160, AbstractC0817Hv2.b(c0584Fp1.a));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(c0991Jn0.P & 255);
        byteArrayOutputStream.write(Arrays.copyOf((byte[]) c0991Jn0.R, 8));
        int i = c0584Fp1.b;
        byteArrayOutputStream.write((i >> 8) & 255);
        byteArrayOutputStream.write(i & 255);
        for (int i2 = 7; -1 < i2; i2--) {
            byteArrayOutputStream.write((int) ((c0584Fp1.c >> (i2 * 8)) & 255));
        }
        Set set = EnumC0635Gc0.P;
        byteArrayOutputStream.write(W73.h(c0584Fp1.d) & 255);
        byteArrayOutputStream.write(bArrJ.length & 255);
        byteArrayOutputStream.write(bArrJ);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length <= 255) {
            return AbstractC0450Ei.I(AbstractC0450Ei.I(new byte[]{-128, 16, 0, 0, (byte) byteArray.length}, byteArray), new byte[]{0});
        }
        throw new IllegalArgumentException("offer too long".toString());
    }

    public static byte[] c(K73 k73) throws IOException {
        LS1 ls1 = new LS1(5);
        ls1.p(77);
        ls1.p(84);
        boolean z = k73 instanceof C7499rt2;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) ls1.O;
        if (z) {
            C7499rt2 c7499rt2 = (C7499rt2) k73;
            C4282fs2 c4282fs2 = c7499rt2.a;
            byte[] bytes = c4282fs2.a.getBytes(SD.a);
            byte[] bytes2 = c4282fs2.b.getBytes(SD.b);
            ls1.p(c7499rt2.c ? 5 : 0);
            ls1.p(AbstractC9316yf3.i(c7499rt2.b, 0, 255));
            ls1.p(bytes.length);
            byteArrayOutputStream.write(bytes);
            ls1.p(bytes2.length);
            byteArrayOutputStream.write(bytes2);
            ls1.o(c4282fs2.c);
            byte[] bArr = c4282fs2.d;
            byteArrayOutputStream.write(Arrays.copyOf(bArr, bArr.length));
        } else if (k73 instanceof C7232qt2) {
            ls1.p(1);
            ls1.p(AbstractC0094Ax.C(((C7232qt2) k73).a));
        } else if (k73.equals(C6964pt2.a)) {
            ls1.p(2);
        } else if (k73.equals(C7767st2.a)) {
            ls1.p(3);
        }
        ls1.o(36864);
        return byteArrayOutputStream.toByteArray();
    }

    public static N73 d(byte[] bArr) {
        byte[] bArrR;
        Integer numI;
        int i;
        if (bArr == null || bArr.length < 4) {
            return new C9107xt2(26368);
        }
        int i2 = bArr[0] & 255;
        int i3 = bArr[1] & 255;
        int length = bArr.length;
        Long lValueOf = null;
        if (length == 4 || length == 5) {
            bArrR = new byte[0];
        } else {
            int i4 = bArr[4] & 255;
            bArrR = (i4 != 0 && (length == (i = i4 + 5) || length == i4 + 6)) ? AbstractC0450Ei.r(bArr, 5, i) : null;
        }
        if (bArrR == null) {
            return new C8035tt2(26368);
        }
        if (i2 == 0 && i3 == 164) {
            return (bArr[2] & 255) != 4 ? new C8839wt2(false) : new C8839wt2(Arrays.equals(bArrR, a));
        }
        if (i2 != 128) {
            return new C9107xt2(28160);
        }
        if (i3 != 16) {
            return new C9107xt2(27904);
        }
        C2305We c2305We = new C2305We(bArrR, 0, bArrR.length);
        Integer numK = c2305We.k();
        if (numK == null) {
            return new C8035tt2(26368);
        }
        int iIntValue = numK.intValue();
        if (1 > iIntValue || iIntValue >= 2) {
            return new C8571vt2(iIntValue);
        }
        byte[] bArrF = c2305We.f(8);
        if (bArrF != null && (numI = c2305We.i()) != null) {
            int iIntValue2 = numI.intValue();
            if (c2305We.P - c2305We.O >= 8) {
                long j = 0;
                for (int i5 = 0; i5 < 8; i5++) {
                    j = (j << 8) | (((long) ((byte[]) c2305We.Q)[c2305We.O + i5]) & 255);
                }
                c2305We.O += 8;
                if (j >= 0) {
                    lValueOf = Long.valueOf(j);
                }
            }
            if (lValueOf == null) {
                return new C8035tt2(26368);
            }
            long jLongValue = lValueOf.longValue();
            Integer numK2 = c2305We.k();
            if (numK2 == null) {
                return new C8035tt2(26368);
            }
            int iIntValue3 = numK2.intValue();
            Integer numK3 = c2305We.k();
            if (numK3 == null) {
                return new C8035tt2(26368);
            }
            int iIntValue4 = numK3.intValue();
            if (iIntValue4 > 160) {
                return new C8035tt2(27264);
            }
            byte[] bArrF2 = c2305We.f(iIntValue4);
            if (bArrF2 == null) {
                return new C8035tt2(26368);
            }
            if (1 > iIntValue2 || iIntValue2 >= 501 || 0 > jLongValue || jLongValue >= 68719476737L) {
                return new C8035tt2(27264);
            }
            LQ1 lq1 = AbstractC0817Hv2.a;
            String strB = AbstractC0817Hv2.b(new String(bArrF2, SD.a));
            int i6 = iIntValue3 & 63;
            EnumC0635Gc0[] enumC0635Gc0ArrValues = EnumC0635Gc0.values();
            ArrayList arrayList = new ArrayList();
            for (EnumC0635Gc0 enumC0635Gc0 : enumC0635Gc0ArrValues) {
                if ((enumC0635Gc0.O & i6) != 0) {
                    arrayList.add(enumC0635Gc0);
                }
            }
            return new C8303ut2(new C0991Jn0(iIntValue, bArrF, new C0584Fp1(strB, iIntValue2, jLongValue, AbstractC6552oM.t0(arrayList))));
        }
        return new C8035tt2(26368);
    }

    public static P73 e(byte[] bArr) {
        try {
            return f(bArr);
        } catch (Exception unused) {
            return new C0081At2(i(bArr));
        }
    }

    public static P73 f(byte[] bArr) {
        Integer numK;
        byte[] bArrF;
        byte[] bArrF2;
        int length;
        int i = i(bArr);
        if (i != 36864) {
            return new C0081At2(i);
        }
        int i2 = 0;
        C2305We c2305We = new C2305We(bArr, 0, bArr.length - 2);
        Integer numK2 = c2305We.k();
        if (numK2 == null || numK2.intValue() != 77 || (numK = c2305We.k()) == null || numK.intValue() != 84) {
            return new C0081At2(i);
        }
        Integer numK3 = c2305We.k();
        if ((numK3 == null || numK3.intValue() != 0) && (numK3 == null || numK3.intValue() != 5)) {
            if (numK3 == null || numK3.intValue() != 1) {
                if (numK3 != null && numK3.intValue() == 2) {
                    return C9375yt2.b;
                }
                return (numK3 != null && numK3.intValue() == 3) ? C0289Ct2.b : new C0081At2(i);
            }
            Integer numK4 = c2305We.k();
            int iIntValue = numK4 != null ? numK4.intValue() : 0;
            for (int i3 : AbstractC0094Ax.D(6)) {
                if (AbstractC0094Ax.C(i3) == iIntValue && i3 != 1) {
                    i2 = i3;
                    break;
                }
            }
            return new C9643zt2(i2 != 0 ? i2 : 1);
        }
        boolean z = numK3 != null && numK3.intValue() == 5;
        Integer numK5 = c2305We.k();
        if (numK5 == null) {
            return new C0081At2(i);
        }
        int iIntValue2 = numK5.intValue();
        Integer numK6 = c2305We.k();
        if (numK6 != null && (bArrF = c2305We.f(numK6.intValue())) != null) {
            Charset charset = SD.a;
            String str = new String(bArrF, charset);
            Integer numK7 = c2305We.k();
            if (numK7 != null && (bArrF2 = c2305We.f(numK7.intValue())) != null) {
                String str2 = new String(bArrF2, SD.b);
                Integer numI = c2305We.i();
                if (numI == null) {
                    return new C0081At2(i);
                }
                int iIntValue3 = numI.intValue();
                byte[] bArrF3 = c2305We.f(16);
                if (bArrF3 == null) {
                    return new C0081At2(i);
                }
                LQ1 lq1 = C4282fs2.e;
                if (str.getBytes(charset).length <= 32 && C4282fs2.e.e(str)) {
                    for (int i4 = 0; i4 < str.length(); i4++) {
                        char cCharAt = str.charAt(i4);
                        if (cCharAt >= ' ' && cCharAt != 127) {
                        }
                    }
                    if (C4282fs2.f.e(str) && 16 <= (length = str2.length()) && length < 64) {
                        while (i2 < str2.length()) {
                            char cCharAt2 = str2.charAt(i2);
                            if ('!' <= cCharAt2 && cCharAt2 < 127) {
                                i2++;
                            }
                        }
                        LQ1 lq2 = C4282fs2.e;
                        if (1024 <= iIntValue3 && iIntValue3 < 65536) {
                            return new C0185Bt2(new C4282fs2(str, str2, iIntValue3, bArrF3), iIntValue2, z);
                        }
                    }
                }
                return new C0081At2(i);
            }
            return new C0081At2(i);
        }
        return new C0081At2(i);
    }

    public static R73 g(byte[] bArr) {
        R73 c0497Et2;
        C0601Ft2 c0601Ft2 = C0601Ft2.a;
        try {
            int i = i(bArr);
            if (i == 36864) {
                int i2 = 0;
                C2305We c2305We = new C2305We(bArr, 0, bArr.length - 2);
                Integer numK = c2305We.k();
                Integer numK2 = c2305We.k();
                Integer numK3 = c2305We.k();
                Integer numK4 = c2305We.k();
                Integer numK5 = c2305We.k();
                if (numK != null && numK.intValue() == 77 && numK2 != null && numK2.intValue() == 84 && numK3 != null && numK4 != null && numK5 != null) {
                    if (numK5.intValue() == 0) {
                        c0497Et2 = new C0809Ht2(numK3.intValue(), numK4.intValue());
                    } else {
                        int i3 = 1;
                        if (numK5.intValue() != 1) {
                            return numK5.intValue() == 2 ? C0393Dt2.a : c0601Ft2;
                        }
                        Integer numK6 = c2305We.k();
                        int iIntValue = numK6 != null ? numK6.intValue() : 0;
                        for (int i4 : AbstractC0094Ax.D(6)) {
                            if (AbstractC0094Ax.C(i4) == iIntValue && i4 != 1) {
                                i2 = i4;
                                break;
                            }
                        }
                        if (i2 != 0) {
                            i3 = i2;
                        }
                        c0497Et2 = new C0497Et2(i3);
                    }
                }
                return c0601Ft2;
            }
            c0497Et2 = new C0705Gt2(i);
            return c0497Et2;
        } catch (Exception unused) {
            return c0601Ft2;
        }
    }

    public static byte[] h() {
        byte[] bArr = a;
        return AbstractC0450Ei.I(AbstractC0450Ei.I(new byte[]{0, -92, 4, 0, (byte) bArr.length}, bArr), new byte[]{0});
    }

    public static int i(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return -1;
        }
        return (bArr[bArr.length - 1] & 255) | ((bArr[bArr.length - 2] & 255) << 8);
    }

    public static byte[] j(int i, String str) {
        byte[] bytes = str.getBytes(SD.a);
        while (bytes.length > i && str.length() > 0) {
            str = AbstractC0817Hv2.h(str.codePointCount(0, str.length()) - 1, str);
            bytes = str.getBytes(SD.a);
        }
        return bytes;
    }
}
