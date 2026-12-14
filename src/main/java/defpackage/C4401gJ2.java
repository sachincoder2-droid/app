package defpackage;

import androidx.compose.foundation.BorderModifierNodeElement;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: gJ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4401gJ2 {
    public final /* synthetic */ int a;

    public /* synthetic */ C4401gJ2(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [Ai0, D1] */
    /* JADX WARN: Type inference failed for: r5v1, types: [Ai0] */
    /* JADX WARN: Type inference failed for: r5v4, types: [Ai0] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static final Object a(AL1 al1, D1 d1, InterfaceC4174fU interfaceC4174fU) {
        C8961xL1 c8961xL1;
        if (interfaceC4174fU instanceof C8961xL1) {
            c8961xL1 = (C8961xL1) interfaceC4174fU;
            int i = c8961xL1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8961xL1.T = i - Integer.MIN_VALUE;
            } else {
                c8961xL1 = new C8961xL1(interfaceC4174fU);
            }
        } else {
            c8961xL1 = new C8961xL1(interfaceC4174fU);
        }
        Object obj = c8961xL1.S;
        XU xu = XU.O;
        int i2 = c8961xL1.T;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                if (c8961xL1.P.N(Rg3.X) != al1) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                }
                c8961xL1.getClass();
                c8961xL1.R = d1;
                c8961xL1.T = 1;
                C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(c8961xL1));
                c2181Uz.w();
                ((C9497zL1) al1).q(new MG0(c2181Uz, 2));
                d1 = d1;
                if (c2181Uz.u() == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC0035Ai0 interfaceC0035Ai0 = c8961xL1.R;
                Gg3.i(obj);
                d1 = interfaceC0035Ai0;
            }
            d1.a();
            return UG2.a;
        } catch (Throwable th) {
            d1.a();
            throw th;
        }
    }

    public static final InterfaceC3170bi1 b(float f, long j, InterfaceC3170bi1 interfaceC3170bi1, E92 e92) {
        return interfaceC3170bi1.k(new BorderModifierNodeElement(f, new C0453Ei2(j), e92));
    }

    public static List d(ArrayList arrayList) {
        HashSet hashSet = new HashSet(arrayList.size());
        Long l = (Long) AbstractC6552oM.T(arrayList);
        long jLongValue = l != null ? l.longValue() : 0L;
        Iterator it = arrayList.iterator();
        ArrayList arrayList2 = null;
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (!hashSet.add(Long.valueOf(((Number) it.next()).longValue()))) {
                jLongValue++;
                hashSet.add(Long.valueOf(jLongValue));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(arrayList);
                }
                arrayList2.set(i, Long.valueOf(jLongValue));
            }
            i = i2;
        }
        return arrayList2 == null ? arrayList : arrayList2;
    }

    public static final long g(float f, long j) {
        return AbstractC6923pj1.a(Math.max(0.0f, LU.b(j) - f), Math.max(0.0f, LU.c(j) - f));
    }

    public static int h(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            C4401gJ2 c4401gJ2 = AbstractC4937iJ2.a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            return AbstractC4937iJ2.c(i, YH2.g(bArr, j));
        }
        if (i2 == 2) {
            return AbstractC4937iJ2.d(i, YH2.g(bArr, j), YH2.g(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[LOOP:2: B:23:0x0055->B:26:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x012d A[SYNTHETIC] */
    public final String c(byte[] bArr, int i, int i2) {
        int i3;
        byte b;
        int i4;
        byte b2;
        byte b3;
        byte b4;
        switch (this.a) {
            case 0:
                if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                }
                int i5 = i + i2;
                char[] cArr = new char[i2];
                int i6 = 0;
                while (i < i5) {
                    byte b5 = bArr[i];
                    if (b5 < 0) {
                        while (i < i5) {
                            i3 = i + 1;
                            b = bArr[i];
                            if (b < 0) {
                                i4 = i6 + 1;
                                cArr[i6] = (char) b;
                                while (i3 < i5) {
                                    b2 = bArr[i3];
                                    if (b2 >= 0) {
                                        i3++;
                                        cArr[i4] = (char) b2;
                                        i4++;
                                    } else {
                                        i6 = i4;
                                        i = i3;
                                    }
                                }
                                i6 = i4;
                                i = i3;
                            } else if (b < -32) {
                                if (i3 < i5) {
                                    throw C9196yD0.a();
                                }
                                i += 2;
                                byte b6 = bArr[i3];
                                int i7 = i6 + 1;
                                if (b >= -62 || Ze3.d(b6)) {
                                    throw C9196yD0.a();
                                }
                                cArr[i6] = (char) ((b6 & 63) | ((b & 31) << 6));
                                i6 = i7;
                            } else {
                                if (b >= -16) {
                                    if (i3 < i5 - 2) {
                                        throw C9196yD0.a();
                                    }
                                    b4 = bArr[i3];
                                    int i8 = i + 3;
                                    byte b7 = bArr[i + 2];
                                    i += 4;
                                    byte b8 = bArr[i8];
                                    int i9 = i6 + 1;
                                    if (!Ze3.d(b4)) {
                                        if ((((b4 + 112) + (b << 28)) >> 30) != 0 && !Ze3.d(b7) && !Ze3.d(b8)) {
                                            int i10 = ((b4 & 63) << 12) | ((b & 7) << 18) | ((b7 & 63) << 6) | (b8 & 63);
                                            cArr[i6] = (char) ((i10 >>> 10) + 55232);
                                            cArr[i9] = (char) ((i10 & 1023) + 56320);
                                            i6 += 2;
                                        }
                                    }
                                    throw C9196yD0.a();
                                }
                                if (i3 < i5 - 1) {
                                    throw C9196yD0.a();
                                }
                                int i11 = i + 2;
                                b3 = bArr[i3];
                                i += 3;
                                byte b9 = bArr[i11];
                                int i12 = i6 + 1;
                                if (!Ze3.d(b3) || ((b == -32 && b3 < -96) || ((b == -19 && b3 >= -96) || Ze3.d(b9)))) {
                                    throw C9196yD0.a();
                                }
                                cArr[i6] = (char) (((b3 & 63) << 6) | ((b & 15) << 12) | (b9 & 63));
                                i6 = i12;
                            }
                        }
                        return new String(cArr, 0, i6);
                    }
                    i++;
                    cArr[i6] = (char) b5;
                    i6++;
                }
                while (i < i5) {
                    i3 = i + 1;
                    b = bArr[i];
                    if (b < 0) {
                        if (b < -32) {
                            if (i3 < i5) {
                                throw C9196yD0.a();
                            }
                            i += 2;
                            byte b10 = bArr[i3];
                            int i13 = i6 + 1;
                            if (b >= -62) {
                            }
                            throw C9196yD0.a();
                        }
                        if (b >= -16) {
                            if (i3 < i5 - 1) {
                                throw C9196yD0.a();
                            }
                            int i14 = i + 2;
                            b3 = bArr[i3];
                            i += 3;
                            byte b11 = bArr[i14];
                            int i15 = i6 + 1;
                            if (Ze3.d(b3)) {
                            }
                            throw C9196yD0.a();
                        }
                        if (i3 < i5 - 2) {
                            throw C9196yD0.a();
                        }
                        b4 = bArr[i3];
                        int i16 = i + 3;
                        byte b12 = bArr[i + 2];
                        i += 4;
                        byte b13 = bArr[i16];
                        int i17 = i6 + 1;
                        if (!Ze3.d(b4)) {
                            if ((((b4 + 112) + (b << 28)) >> 30) != 0) {
                            }
                        }
                        throw C9196yD0.a();
                    }
                    i4 = i6 + 1;
                    cArr[i6] = (char) b;
                    while (i3 < i5) {
                        b2 = bArr[i3];
                        if (b2 >= 0) {
                            i3++;
                            cArr[i4] = (char) b2;
                            i4++;
                        } else {
                            i6 = i4;
                            i = i3;
                        }
                    }
                    i6 = i4;
                    i = i3;
                }
                return new String(cArr, 0, i6);
            default:
                Charset charset = AbstractC7049qC0.a;
                String str = new String(bArr, i, i2, charset);
                if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                    throw C9196yD0.a();
                }
                return str;
        }
    }

    public final int e(CharSequence charSequence, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        char cCharAt;
        long j;
        String str;
        String str2;
        int i5;
        char cCharAt2;
        switch (this.a) {
            case 0:
                int length = charSequence.length();
                int i6 = i2 + i;
                int i7 = 0;
                while (i7 < length && (i4 = i7 + i) < i6 && (cCharAt = charSequence.charAt(i7)) < 128) {
                    bArr[i4] = (byte) cCharAt;
                    i7++;
                }
                if (i7 == length) {
                    return i + length;
                }
                int i8 = i + i7;
                while (i7 < length) {
                    char cCharAt3 = charSequence.charAt(i7);
                    if (cCharAt3 < 128 && i8 < i6) {
                        bArr[i8] = (byte) cCharAt3;
                        i8++;
                    } else if (cCharAt3 < 2048 && i8 <= i6 - 2) {
                        int i9 = i8 + 1;
                        bArr[i8] = (byte) ((cCharAt3 >>> 6) | 960);
                        i8 += 2;
                        bArr[i9] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i8 > i6 - 3) {
                            if (i8 > i6 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i3 = i7 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i3)))) {
                                    throw new C4669hJ2(i7, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i8);
                            }
                            int i10 = i7 + 1;
                            if (i10 != charSequence.length()) {
                                char cCharAt4 = charSequence.charAt(i10);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i8] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i8 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i11 = i8 + 3;
                                    bArr[i8 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i8 += 4;
                                    bArr[i11] = (byte) ((codePoint & 63) | 128);
                                    i7 = i10;
                                } else {
                                    i7 = i10;
                                }
                            }
                            throw new C4669hJ2(i7 - 1, length);
                        }
                        bArr[i8] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i12 = i8 + 2;
                        bArr[i8 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i8 += 3;
                        bArr[i12] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i7++;
                }
                return i8;
            default:
                long j2 = i;
                long j3 = ((long) i2) + j2;
                int length2 = charSequence.length();
                String str3 = " at index ";
                String str4 = "Failed writing ";
                if (length2 > i2 || bArr.length - i2 < i) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length2 - 1) + " at index " + (i + i2));
                }
                int i13 = 0;
                while (true) {
                    j = 1;
                    if (i13 < length2 && (cCharAt2 = charSequence.charAt(i13)) < 128) {
                        YH2.n(bArr, j2, (byte) cCharAt2);
                        i13++;
                        j2 = 1 + j2;
                    }
                }
                if (i13 != length2) {
                    while (i13 < length2) {
                        char cCharAt5 = charSequence.charAt(i13);
                        if (cCharAt5 < 128 && j2 < j3) {
                            YH2.n(bArr, j2, (byte) cCharAt5);
                            str2 = str4;
                            j2 += j;
                            str = str3;
                        } else if (cCharAt5 >= 2048 || j2 > j3 - 2) {
                            str = str3;
                            str2 = str4;
                            if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j2 > j3 - 3) {
                                if (j2 > j3 - 4) {
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i5 = i13 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, charSequence.charAt(i5)))) {
                                        throw new C4669hJ2(i13, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException(str2 + cCharAt5 + str + j2);
                                }
                                int i14 = i13 + 1;
                                if (i14 != length2) {
                                    char cCharAt6 = charSequence.charAt(i14);
                                    if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                        YH2.n(bArr, j2, (byte) ((codePoint2 >>> 18) | 240));
                                        YH2.n(bArr, j2 + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j4 = 3 + j2;
                                        YH2.n(bArr, j2 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j2 += 4;
                                        YH2.n(bArr, j4, (byte) ((codePoint2 & 63) | 128));
                                        i13 = i14;
                                    } else {
                                        i13 = i14;
                                    }
                                }
                                throw new C4669hJ2(i13 - 1, length2);
                            }
                            YH2.n(bArr, j2, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j5 = j2 + 2;
                            YH2.n(bArr, j2 + 1, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j2 += 3;
                            YH2.n(bArr, j5, (byte) ((cCharAt5 & '?') | 128));
                        } else {
                            str = str3;
                            str2 = str4;
                            long j6 = j2 + j;
                            YH2.n(bArr, j2, (byte) ((cCharAt5 >>> 6) | 960));
                            j2 += 2;
                            YH2.n(bArr, j6, (byte) ((cCharAt5 & '?') | 128));
                        }
                        i13++;
                        str3 = str;
                        str4 = str2;
                        j = 1;
                    }
                }
                return (int) j2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0  */
    public final int f(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        long j;
        byte bG;
        long j2;
        byte bG2;
        long j3;
        int i5 = i;
        switch (this.a) {
            case 0:
                break;
            default:
                if ((i5 | i2 | (bArr.length - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                }
                long j4 = i5;
                int i6 = (int) (((long) i2) - j4);
                long j5 = 1;
                if (i6 < 16) {
                    i3 = 0;
                } else {
                    int i7 = 8 - (((int) j4) & 7);
                    long j6 = j4;
                    i3 = 0;
                    while (true) {
                        if (i3 < i7) {
                            long j7 = j6 + 1;
                            if (YH2.g(bArr, j6) >= 0) {
                                i3++;
                                j6 = j7;
                            }
                        } else {
                            while (true) {
                                int i8 = i3 + 8;
                                if (i8 <= i6) {
                                    if ((YH2.c.h(bArr, YH2.f + j6) & (-9187201950435737472L)) == 0) {
                                        j6 += 8;
                                        i3 = i8;
                                    }
                                }
                            }
                            while (true) {
                                if (i3 < i6) {
                                    long j8 = j6 + 1;
                                    if (YH2.g(bArr, j6) >= 0) {
                                        i3++;
                                        j6 = j8;
                                    }
                                } else {
                                    i3 = i6;
                                }
                            }
                        }
                    }
                }
                int i9 = i6 - i3;
                long j9 = j4 + ((long) i3);
                while (true) {
                    byte bG3 = 0;
                    while (i9 > 0) {
                        long j10 = j9 + j5;
                        bG3 = YH2.g(bArr, j9);
                        if (bG3 < 0) {
                            j9 = j10;
                            if (i9 == 0) {
                                return 0;
                            }
                            i4 = i9 - 1;
                            if (bG3 < -32) {
                                if (i4 == 0) {
                                    return bG3;
                                }
                                i9 -= 2;
                                if (bG3 >= -62) {
                                    j3 = j9 + j5;
                                    if (YH2.g(bArr, j9) > -65) {
                                        j9 = j3;
                                        j5 = 1;
                                    }
                                }
                                return -1;
                            }
                            if (bG3 < -16) {
                                if (i4 < 2) {
                                    return h(bArr, bG3, j9, i4);
                                }
                                i9 -= 3;
                                long j11 = j9 + j5;
                                bG2 = YH2.g(bArr, j9);
                                if (bG2 > -65 && ((bG3 != -32 || bG2 >= -96) && (bG3 != -19 || bG2 < -96))) {
                                    j9 += 2;
                                    if (YH2.g(bArr, j11) <= -65) {
                                        j5 = 1;
                                    }
                                }
                                return -1;
                            }
                            if (i4 < 3) {
                                return h(bArr, bG3, j9, i4);
                            }
                            i9 -= 4;
                            j = j9 + j5;
                            bG = YH2.g(bArr, j9);
                            if (bG <= -65) {
                                if ((((bG + 112) + (bG3 << 28)) >> 30) == 0) {
                                    j2 = j9 + 2;
                                    if (YH2.g(bArr, j) <= -65) {
                                        j9 += 3;
                                        if (YH2.g(bArr, j2) > -65) {
                                            j5 = 1;
                                        }
                                    }
                                }
                            }
                            return -1;
                        }
                        i9--;
                        j9 = j10;
                    }
                    if (i9 == 0) {
                        return 0;
                    }
                    i4 = i9 - 1;
                    if (bG3 < -32) {
                        if (i4 == 0) {
                            return bG3;
                        }
                        i9 -= 2;
                        if (bG3 >= -62) {
                            j3 = j9 + j5;
                            if (YH2.g(bArr, j9) > -65) {
                                j9 = j3;
                                j5 = 1;
                            }
                        }
                        return -1;
                    }
                    if (bG3 < -16) {
                        if (i4 < 2) {
                            return h(bArr, bG3, j9, i4);
                        }
                        i9 -= 3;
                        long j12 = j9 + j5;
                        bG2 = YH2.g(bArr, j9);
                        if (bG2 > -65) {
                        }
                        return -1;
                    }
                    if (i4 < 3) {
                        return h(bArr, bG3, j9, i4);
                    }
                    i9 -= 4;
                    j = j9 + j5;
                    bG = YH2.g(bArr, j9);
                    if (bG <= -65) {
                        if ((((bG + 112) + (bG3 << 28)) >> 30) == 0) {
                            j2 = j9 + 2;
                            if (YH2.g(bArr, j) <= -65) {
                                j9 += 3;
                                if (YH2.g(bArr, j2) > -65) {
                                    j5 = 1;
                                }
                            }
                        }
                    }
                    return -1;
                }
        }
        while (i5 < i2 && bArr[i5] >= 0) {
            i5++;
        }
        if (i5 >= i2) {
            return 0;
        }
        while (i5 < i2) {
            int i10 = i5 + 1;
            byte b = bArr[i5];
            if (b < 0) {
                if (b < -32) {
                    if (i10 >= i2) {
                        return b;
                    }
                    if (b >= -62) {
                        i5 += 2;
                        if (bArr[i10] > -65) {
                        }
                    }
                    return -1;
                }
                if (b < -16) {
                    if (i10 >= i2 - 1) {
                        return AbstractC4937iJ2.a(bArr, i10, i2);
                    }
                    int i11 = i5 + 2;
                    byte b2 = bArr[i10];
                    if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                        i5 += 3;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return -1;
                }
                if (i10 >= i2 - 2) {
                    return AbstractC4937iJ2.a(bArr, i10, i2);
                }
                int i12 = i5 + 2;
                byte b3 = bArr[i10];
                if (b3 <= -65) {
                    if ((((b3 + 112) + (b << 28)) >> 30) == 0) {
                        int i13 = i5 + 3;
                        if (bArr[i12] <= -65) {
                            i5 += 4;
                            if (bArr[i13] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i5 = i10;
        }
        return 0;
    }
}
