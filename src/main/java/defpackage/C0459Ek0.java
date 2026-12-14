package defpackage;

import androidx.security.crypto.MasterKey;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: Ek0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0459Ek0 {
    public final ByteBuffer a;
    public final int b;
    public final int c;
    public final String d;
    public final int[] e;
    public final int[] f;
    public final int[] g = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public final ArrayList h;
    public final Set i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;

    public C0459Ek0(MappedByteBuffer mappedByteBuffer) {
        int i;
        this.a = mappedByteBuffer;
        mappedByteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byte[] bArr = new byte[4];
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i2] = this.a.get(i2);
        }
        if (!new String(bArr, SD.b).equals("MTK1")) {
            throw new IllegalArgumentException("not a tokenizer.bin".toString());
        }
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        c5230jQ1.O = 4;
        if (a(this, c5230jQ1) != 1) {
            throw new IllegalArgumentException("tokenizer.bin version".toString());
        }
        this.b = a(this, c5230jQ1);
        this.c = a(this, c5230jQ1);
        a(this, c5230jQ1);
        a(this, c5230jQ1);
        a(this, c5230jQ1);
        int iA = a(this, c5230jQ1);
        this.e = new int[iA];
        this.f = new int[iA];
        for (int i3 = 0; i3 < iA; i3++) {
            this.e[i3] = a(this, c5230jQ1);
            this.f[i3] = a(this, c5230jQ1);
        }
        for (int i4 = 0; i4 < 256; i4++) {
            this.g[i4] = a(this, c5230jQ1);
        }
        int iA2 = a(this, c5230jQ1);
        ArrayList arrayList = new ArrayList(iA2);
        for (int i5 = 0; i5 < iA2; i5++) {
            int iA3 = a(this, c5230jQ1);
            int iA4 = a(this, c5230jQ1);
            byte[] bArr2 = new byte[iA4];
            for (int i6 = 0; i6 < iA4; i6++) {
                bArr2[i6] = this.a.get(c5230jQ1.O + i6);
            }
            c5230jQ1.O += iA4;
            arrayList.add(new C5911ly1(new String(bArr2, SD.a), Integer.valueOf(iA3)));
        }
        this.h = arrayList;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Character.valueOf(((String) ((C5911ly1) it.next()).O).charAt(0)));
        }
        this.i = AbstractC6552oM.t0(arrayList2);
        this.j = a(this, c5230jQ1);
        while (true) {
            i = c5230jQ1.O;
            if (i % 8 == 0) {
                break;
            } else {
                c5230jQ1.O = i + 1;
            }
        }
        this.k = i;
        int i7 = this.j;
        int i8 = (i7 * 8) + i;
        this.l = i8;
        int i9 = i7 * 4;
        int i10 = i8 + i9;
        this.m = i10;
        int i11 = i9 + i10;
        if (this.a.capacity() != i11 + 32) {
            throw new IllegalArgumentException("tokenizer.bin size".toString());
        }
        byte[] bArr3 = new byte[32];
        for (int i12 = 0; i12 < 32; i12++) {
            bArr3[i12] = this.a.get(i11 + i12);
        }
        this.d = AbstractC0450Ei.D(bArr3, "", null, null, C3169bi0.Z, 30);
    }

    public static final int a(C0459Ek0 c0459Ek0, C5230jQ1 c5230jQ1) {
        int i = c0459Ek0.a.getInt(c5230jQ1.O);
        c5230jQ1.O += 4;
        return i;
    }

    public static int[] c(C0459Ek0 c0459Ek0, String str) {
        c0459Ek0.getClass();
        C0251Ck0 c0251Ck0 = new C0251Ck0(0, false);
        int i = 0;
        int length = 0;
        while (i < str.length()) {
            C5911ly1 c5911ly1 = null;
            if (c0459Ek0.i.contains(Character.valueOf(str.charAt(i)))) {
                for (C5911ly1 c5911ly2 : c0459Ek0.h) {
                    if (str.startsWith((String) c5911ly2.O, i) && (c5911ly1 == null || ((String) c5911ly2.O).length() > ((String) c5911ly1.O).length())) {
                        c5911ly1 = c5911ly2;
                    }
                }
            }
            if (c5911ly1 == null) {
                i++;
            } else {
                if (i > length) {
                    c0459Ek0.b(str.substring(length, i), c0251Ck0);
                }
                int iIntValue = ((Number) c5911ly1.P).intValue();
                int i2 = c0251Ck0.b;
                int[] iArr = c0251Ck0.a;
                if (i2 == iArr.length) {
                    c0251Ck0.a = Arrays.copyOf(iArr, i2 * 2);
                }
                int[] iArr2 = c0251Ck0.a;
                int i3 = c0251Ck0.b;
                c0251Ck0.b = i3 + 1;
                iArr2[i3] = iIntValue;
                length = ((String) c5911ly1.O).length() + i;
                i = length;
            }
        }
        if (length < str.length()) {
            c0459Ek0.b(str.substring(length), c0251Ck0);
        }
        int iMin = Math.min(c0251Ck0.b, Math.max(0, 510));
        int[] iArr3 = new int[iMin + 2];
        iArr3[0] = c0459Ek0.b;
        System.arraycopy(c0251Ck0.a, 0, iArr3, 1, iMin);
        iArr3[iMin + 1] = c0459Ek0.c;
        return iArr3;
    }

    public final void b(String str, C0251Ck0 c0251Ck0) {
        int i;
        int i2;
        ByteBuffer byteBuffer;
        int i3;
        int iD;
        int iD2;
        int iD3;
        if (str.length() == 0) {
            return;
        }
        int[] iArrCopyOf = new int[64];
        int i4 = 0;
        int iCharCount = 0;
        int i5 = 0;
        while (true) {
            i = -1;
            if (iCharCount >= str.length()) {
                break;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (iCodePointAt == 32) {
                iCodePointAt = 9601;
            }
            if (55296 <= iCodePointAt && iCodePointAt < 57344) {
                iCodePointAt = 65533;
            }
            int[] iArr = this.e;
            int length = iArr.length - 1;
            int i6 = 0;
            while (i6 <= length) {
                int i7 = (i6 + length) >>> 1;
                int i8 = iArr[i7];
                if (i8 >= iCodePointAt) {
                    if (i8 <= iCodePointAt) {
                        i = this.f[i7];
                        break;
                    }
                    length = i7 - 1;
                } else {
                    i6 = i7 + 1;
                }
            }
            if (i >= 0) {
                if (i5 == iArrCopyOf.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i5 * 2);
                }
                iArrCopyOf[i5] = i;
                i5++;
            } else {
                byte[] bytes = new String(Character.toChars(iCodePointAt)).getBytes(SD.a);
                int length2 = bytes.length;
                int i9 = 0;
                while (i9 < length2) {
                    int i10 = this.g[bytes[i9] & 255];
                    if (i5 == iArrCopyOf.length) {
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i5 * 2);
                    }
                    iArrCopyOf[i5] = i10;
                    i9++;
                    i5++;
                }
            }
        }
        int[] iArr2 = new int[i5];
        for (int i11 = 0; i11 < i5; i11++) {
            iArr2[i11] = i11 - 1;
        }
        int[] iArr3 = new int[i5];
        int i12 = 0;
        while (i12 < i5) {
            int i13 = i12 + 1;
            iArr3[i12] = i13 < i5 ? i13 : -1;
            i12 = i13;
        }
        boolean[] zArr = new boolean[i5];
        int iMax = Math.max(16, i5);
        C0355Dk0 c0355Dk0 = new C0355Dk0();
        c0355Dk0.b = new long[iMax];
        int i14 = i5 - 1;
        int i15 = 0;
        while (true) {
            i2 = this.l;
            byteBuffer = this.a;
            if (i15 >= i14) {
                break;
            }
            int i16 = i15 + 1;
            int iD4 = d(iArrCopyOf[i15], iArrCopyOf[i16]);
            if (iD4 >= 0) {
                c0355Dk0.c(Ki3.a(byteBuffer.getInt((iD4 * 4) + i2), i15, iD4));
            }
            i15 = i16;
        }
        while (true) {
            int i17 = c0355Dk0.a;
            if (i17 <= 0) {
                break;
            }
            long[] jArr = c0355Dk0.b;
            long j = jArr[i4];
            int i18 = i17 - 1;
            c0355Dk0.a = i18;
            if (i18 > 0) {
                jArr[i4] = jArr[i18];
                int i19 = i4;
                while (true) {
                    int i20 = i19 * 2;
                    int i21 = i20 + 1;
                    int i22 = c0355Dk0.a;
                    if (i21 >= i22) {
                        break;
                    }
                    int i23 = i20 + 2;
                    if (i23 < i22) {
                        long[] jArr2 = c0355Dk0.b;
                        if (jArr2[i23] < jArr2[i21]) {
                            i21 = i23;
                        }
                    }
                    long[] jArr3 = c0355Dk0.b;
                    long j2 = jArr3[i19];
                    long j3 = jArr3[i21];
                    if (j2 <= j3) {
                        break;
                    }
                    jArr3[i19] = j3;
                    jArr3[i21] = j2;
                    i19 = i21;
                }
            }
            int i24 = (int) ((j >>> 20) & 8388607);
            int i25 = (int) (1048575 & j);
            if (!zArr[i24] && (i3 = iArr3[i24]) != i && (iD = d(iArrCopyOf[i24], iArrCopyOf[i3])) >= 0) {
                int i26 = this.m;
                int i27 = i25 * 4;
                if (byteBuffer.getInt((iD * 4) + i26) != byteBuffer.getInt(i27 + i26)) {
                    i4 = 0;
                    i = -1;
                } else {
                    iArrCopyOf[i24] = byteBuffer.getInt(i27 + i26);
                    zArr[i3] = true;
                    int i28 = iArr3[i3];
                    iArr3[i24] = i28;
                    if (i28 != -1) {
                        iArr2[i28] = i24;
                    }
                    int i29 = iArr2[i24];
                    if (i29 >= 0 && (iD3 = d(iArrCopyOf[i29], iArrCopyOf[i24])) >= 0) {
                        c0355Dk0.c(Ki3.a(byteBuffer.getInt((iD3 * 4) + i2), i29, iD3));
                    }
                    if (i28 != -1 && (iD2 = d(iArrCopyOf[i24], iArrCopyOf[i28])) >= 0) {
                        c0355Dk0.c(Ki3.a(byteBuffer.getInt((iD2 * 4) + i2), i24, iD2));
                    }
                    i = -1;
                }
            }
            i4 = 0;
        }
        for (int i30 = 0; i30 < i5; i30++) {
            if (!zArr[i30]) {
                int i31 = iArrCopyOf[i30];
                int i32 = c0251Ck0.b;
                int[] iArr4 = c0251Ck0.a;
                if (i32 == iArr4.length) {
                    c0251Ck0.a = Arrays.copyOf(iArr4, i32 * 2);
                }
                int[] iArr5 = c0251Ck0.a;
                int i33 = c0251Ck0.b;
                c0251Ck0.b = i33 + 1;
                iArr5[i33] = i31;
            }
        }
    }

    public final int d(int i, int i2) {
        long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
        int i3 = this.j - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j2 = this.a.getLong((i5 * 8) + this.k);
            if (j2 < j) {
                i4 = i5 + 1;
            } else {
                if (j2 <= j) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return -1;
    }
}
