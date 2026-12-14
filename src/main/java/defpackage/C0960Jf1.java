package defpackage;

import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: Jf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0960Jf1 implements GZ1 {
    public static final int[] o = new int[0];
    public static final Unsafe p = YH2.m();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final AbstractC4580h0 e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final C6939pn1 k;
    public final AbstractC4151fO0 l;
    public final WG2 m;
    public final MU0 n;

    public C0960Jf1(int[] iArr, Object[] objArr, int i, int i2, AbstractC4580h0 abstractC4580h0, boolean z, int[] iArr2, int i3, int i4, C6939pn1 c6939pn1, AbstractC4151fO0 abstractC4151fO0, WG2 wg2, S80 s80, MU0 mu0) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = abstractC4580h0 instanceof AbstractC0979Jk0;
        this.g = z;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = c6939pn1;
        this.l = abstractC4151fO0;
        this.m = wg2;
        this.e = abstractC4580h0;
        this.n = mu0;
    }

    public static Field C(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbB = AbstractC2868ab2.b("Field ", str, " for ");
            sbB.append(cls.getName());
            sbB.append(" not found. Known fields are ");
            sbB.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbB.toString());
        }
    }

    public static int H(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void L(int i, Object obj, C6666om0 c6666om0) throws IOException {
        if (!(obj instanceof String)) {
            c6666om0.M(i, (C1745Qu) obj);
        } else {
            ((C5748lM) c6666om0.P).Y(i, (String) obj);
        }
    }

    public static boolean k(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0979Jk0) {
            return ((AbstractC0979Jk0) obj).j();
        }
        return true;
    }

    public static List m(Object obj, long j) {
        return (List) YH2.c.i(obj, j);
    }

    public static C0960Jf1 s(TN1 tn1, C6939pn1 c6939pn1, AbstractC4151fO0 abstractC4151fO0, WG2 wg2, S80 s80, MU0 mu0) {
        if (tn1 instanceof TN1) {
            return t(tn1, c6939pn1, abstractC4151fO0, wg2, s80, mu0);
        }
        AbstractC9355yo2.m(tn1);
        throw null;
    }

    public static C0960Jf1 t(TN1 tn1, C6939pn1 c6939pn1, AbstractC4151fO0 abstractC4151fO0, WG2 wg2, S80 s80, MU0 mu0) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        char cCharAt;
        int i6;
        char cCharAt2;
        int i7;
        char cCharAt3;
        int i8;
        char cCharAt4;
        int i9;
        char cCharAt5;
        int i10;
        char cCharAt6;
        int i11;
        char cCharAt7;
        int i12;
        char cCharAt8;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iObjectFieldOffset;
        int i18;
        int i19;
        int iObjectFieldOffset2;
        int i20;
        Field fieldC;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        Field fieldC2;
        Field fieldC3;
        int i24;
        char cCharAt10;
        int i25;
        char cCharAt11;
        int i26;
        char cCharAt12;
        int i27;
        char cCharAt13;
        int i28 = 0;
        boolean z = tn1.d() == 2;
        String strC = tn1.c();
        int length = strC.length();
        if (strC.charAt(0) >= 55296) {
            int i29 = 1;
            while (true) {
                i = i29 + 1;
                if (strC.charAt(i29) < 55296) {
                    break;
                }
                i29 = i;
            }
        } else {
            i = 1;
        }
        int i30 = i + 1;
        int iCharAt4 = strC.charAt(i);
        if (iCharAt4 >= 55296) {
            int i31 = iCharAt4 & 8191;
            int i32 = 13;
            while (true) {
                i27 = i30 + 1;
                cCharAt13 = strC.charAt(i30);
                if (cCharAt13 < 55296) {
                    break;
                }
                i31 |= (cCharAt13 & 8191) << i32;
                i32 += 13;
                i30 = i27;
            }
            iCharAt4 = i31 | (cCharAt13 << i32);
            i30 = i27;
        }
        if (iCharAt4 == 0) {
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            iCharAt3 = 0;
            iArr = o;
            i3 = 0;
        } else {
            int i33 = i30 + 1;
            int iCharAt5 = strC.charAt(i30);
            if (iCharAt5 >= 55296) {
                int i34 = iCharAt5 & 8191;
                int i35 = 13;
                while (true) {
                    i12 = i33 + 1;
                    cCharAt8 = strC.charAt(i33);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i34 |= (cCharAt8 & 8191) << i35;
                    i35 += 13;
                    i33 = i12;
                }
                iCharAt5 = i34 | (cCharAt8 << i35);
                i33 = i12;
            }
            int i36 = i33 + 1;
            int iCharAt6 = strC.charAt(i33);
            if (iCharAt6 >= 55296) {
                int i37 = iCharAt6 & 8191;
                int i38 = 13;
                while (true) {
                    i11 = i36 + 1;
                    cCharAt7 = strC.charAt(i36);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt7 & 8191) << i38;
                    i38 += 13;
                    i36 = i11;
                }
                iCharAt6 = i37 | (cCharAt7 << i38);
                i36 = i11;
            }
            int i39 = i36 + 1;
            int iCharAt7 = strC.charAt(i36);
            if (iCharAt7 >= 55296) {
                int i40 = iCharAt7 & 8191;
                int i41 = 13;
                while (true) {
                    i10 = i39 + 1;
                    cCharAt6 = strC.charAt(i39);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt6 & 8191) << i41;
                    i41 += 13;
                    i39 = i10;
                }
                iCharAt7 = i40 | (cCharAt6 << i41);
                i39 = i10;
            }
            int i42 = i39 + 1;
            iCharAt = strC.charAt(i39);
            if (iCharAt >= 55296) {
                int i43 = iCharAt & 8191;
                int i44 = 13;
                while (true) {
                    i9 = i42 + 1;
                    cCharAt5 = strC.charAt(i42);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt5 & 8191) << i44;
                    i44 += 13;
                    i42 = i9;
                }
                iCharAt = i43 | (cCharAt5 << i44);
                i42 = i9;
            }
            int i45 = i42 + 1;
            int iCharAt8 = strC.charAt(i42);
            if (iCharAt8 >= 55296) {
                int i46 = iCharAt8 & 8191;
                int i47 = 13;
                while (true) {
                    i8 = i45 + 1;
                    cCharAt4 = strC.charAt(i45);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt4 & 8191) << i47;
                    i47 += 13;
                    i45 = i8;
                }
                iCharAt8 = i46 | (cCharAt4 << i47);
                i45 = i8;
            }
            int i48 = i45 + 1;
            iCharAt2 = strC.charAt(i45);
            if (iCharAt2 >= 55296) {
                int i49 = iCharAt2 & 8191;
                int i50 = 13;
                while (true) {
                    i7 = i48 + 1;
                    cCharAt3 = strC.charAt(i48);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt3 & 8191) << i50;
                    i50 += 13;
                    i48 = i7;
                }
                iCharAt2 = i49 | (cCharAt3 << i50);
                i48 = i7;
            }
            int i51 = i48 + 1;
            int iCharAt9 = strC.charAt(i48);
            if (iCharAt9 >= 55296) {
                int i52 = iCharAt9 & 8191;
                int i53 = 13;
                while (true) {
                    i6 = i51 + 1;
                    cCharAt2 = strC.charAt(i51);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt2 & 8191) << i53;
                    i53 += 13;
                    i51 = i6;
                }
                iCharAt9 = i52 | (cCharAt2 << i53);
                i51 = i6;
            }
            int i54 = i51 + 1;
            iCharAt3 = strC.charAt(i51);
            if (iCharAt3 >= 55296) {
                int i55 = iCharAt3 & 8191;
                int i56 = i54;
                int i57 = 13;
                while (true) {
                    i5 = i56 + 1;
                    cCharAt = strC.charAt(i56);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i55 |= (cCharAt & 8191) << i57;
                    i57 += 13;
                    i56 = i5;
                }
                iCharAt3 = i55 | (cCharAt << i57);
                i54 = i5;
            }
            int[] iArr2 = new int[iCharAt3 + iCharAt2 + iCharAt9];
            i2 = (iCharAt5 * 2) + iCharAt6;
            i3 = iCharAt7;
            i4 = iCharAt8;
            iArr = iArr2;
            i28 = iCharAt5;
            i30 = i54;
        }
        Unsafe unsafe = p;
        Object[] objArrB = tn1.b();
        Class<?> cls = tn1.a().getClass();
        int[] iArr3 = new int[i4 * 3];
        Object[] objArr = new Object[i4 * 2];
        int i58 = iCharAt2 + iCharAt3;
        int i59 = i58;
        int i60 = iCharAt3;
        int i61 = 0;
        int i62 = 0;
        while (i30 < length) {
            int i63 = i30 + 1;
            int iCharAt10 = strC.charAt(i30);
            if (iCharAt10 >= 55296) {
                int i64 = iCharAt10 & 8191;
                int i65 = i63;
                int i66 = 13;
                while (true) {
                    i26 = i65 + 1;
                    cCharAt12 = strC.charAt(i65);
                    i13 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt12 & 8191) << i66;
                    i66 += 13;
                    i65 = i26;
                    length = i13;
                }
                iCharAt10 = i64 | (cCharAt12 << i66);
                i14 = i26;
            } else {
                i13 = length;
                i14 = i63;
            }
            int i67 = i14 + 1;
            int iCharAt11 = strC.charAt(i14);
            if (iCharAt11 >= 55296) {
                int i68 = iCharAt11 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i25 = i69 + 1;
                    cCharAt11 = strC.charAt(i69);
                    i15 = i58;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i68 |= (cCharAt11 & 8191) << i70;
                    i70 += 13;
                    i69 = i25;
                    i58 = i15;
                }
                iCharAt11 = i68 | (cCharAt11 << i70);
                i16 = i25;
            } else {
                i15 = i58;
                i16 = i67;
            }
            int i71 = iCharAt11 & 255;
            int i72 = iCharAt3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i61] = i62;
                i61++;
            }
            if (i71 >= 51) {
                int i73 = i16 + 1;
                int iCharAt12 = strC.charAt(i16);
                if (iCharAt12 >= 55296) {
                    int i74 = iCharAt12 & 8191;
                    int i75 = i73;
                    int i76 = 13;
                    while (true) {
                        i24 = i75 + 1;
                        cCharAt10 = strC.charAt(i75);
                        i17 = iCharAt;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i74 |= (cCharAt10 & 8191) << i76;
                        i76 += 13;
                        i75 = i24;
                        iCharAt = i17;
                    }
                    iCharAt12 = i74 | (cCharAt10 << i76);
                    i22 = i24;
                } else {
                    i17 = iCharAt;
                    i22 = i73;
                }
                int i77 = i71 - 51;
                int i78 = i22;
                if (i77 == 9 || i77 == 17) {
                    i23 = 2;
                    objArr[((i62 / 3) * 2) + 1] = objArrB[i2];
                    i2++;
                } else {
                    if (i77 == 12 && !z) {
                        objArr[((i62 / 3) * 2) + 1] = objArrB[i2];
                        i2++;
                    }
                    i23 = 2;
                }
                int i79 = iCharAt12 * i23;
                Object obj = objArrB[i79];
                if (obj instanceof Field) {
                    fieldC2 = (Field) obj;
                } else {
                    fieldC2 = C(cls, (String) obj);
                    objArrB[i79] = fieldC2;
                }
                int i80 = i2;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldC2);
                int i81 = i79 + 1;
                Object obj2 = objArrB[i81];
                if (obj2 instanceof Field) {
                    fieldC3 = (Field) obj2;
                } else {
                    fieldC3 = C(cls, (String) obj2);
                    objArrB[i81] = fieldC3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldC3);
                i19 = 0;
                i20 = i80;
                i18 = i78;
            } else {
                i17 = iCharAt;
                int i82 = i2 + 1;
                Field fieldC4 = C(cls, (String) objArrB[i2]);
                if (i71 == 9 || i71 == 17) {
                    objArr[((i62 / 3) * 2) + 1] = fieldC4.getType();
                } else {
                    if (i71 == 27 || i71 == 49) {
                        i21 = i2 + 2;
                        objArr[((i62 / 3) * 2) + 1] = objArrB[i82];
                    } else if (i71 == 12 || i71 == 30 || i71 == 44) {
                        if (!z) {
                            i21 = i2 + 2;
                            objArr[((i62 / 3) * 2) + 1] = objArrB[i82];
                        }
                    } else if (i71 == 50) {
                        int i83 = i60 + 1;
                        iArr[i60] = i62;
                        int i84 = (i62 / 3) * 2;
                        int i85 = i2 + 2;
                        objArr[i84] = objArrB[i82];
                        if ((iCharAt11 & 2048) != 0) {
                            i82 = i2 + 3;
                            objArr[i84 + 1] = objArrB[i85];
                            i60 = i83;
                        } else {
                            i60 = i83;
                            i82 = i85;
                        }
                    }
                    i82 = i21;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldC4);
                if ((iCharAt11 & 4096) != 4096 || i71 > 17) {
                    iObjectFieldOffset = 1048575;
                    i18 = i16;
                    i19 = 0;
                } else {
                    int i86 = i16 + 1;
                    int iCharAt13 = strC.charAt(i16);
                    if (iCharAt13 >= 55296) {
                        int i87 = iCharAt13 & 8191;
                        int i88 = 13;
                        while (true) {
                            i18 = i86 + 1;
                            cCharAt9 = strC.charAt(i86);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i87 |= (cCharAt9 & 8191) << i88;
                            i88 += 13;
                            i86 = i18;
                        }
                        iCharAt13 = i87 | (cCharAt9 << i88);
                    } else {
                        i18 = i86;
                    }
                    int i89 = (iCharAt13 / 32) + (i28 * 2);
                    Object obj3 = objArrB[i89];
                    if (obj3 instanceof Field) {
                        fieldC = (Field) obj3;
                    } else {
                        fieldC = C(cls, (String) obj3);
                        objArrB[i89] = fieldC;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldC);
                    i19 = iCharAt13 % 32;
                }
                if (i71 >= 18 && i71 <= 49) {
                    iArr[i59] = iObjectFieldOffset3;
                    i59++;
                }
                int i90 = i82;
                iObjectFieldOffset2 = iObjectFieldOffset3;
                i20 = i90;
            }
            int i91 = i62 + 1;
            iArr3[i62] = iCharAt10;
            int i92 = i62 + 2;
            String str = strC;
            iArr3[i91] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 268435456 : 0) | (i71 << 20) | iObjectFieldOffset2;
            i62 += 3;
            iArr3[i92] = (i19 << 20) | iObjectFieldOffset;
            i2 = i20;
            iCharAt3 = i72;
            strC = str;
            i3 = i3;
            length = i13;
            i58 = i15;
            i30 = i18;
            iCharAt = i17;
        }
        return new C0960Jf1(iArr3, objArr, i3, iCharAt, tn1.a(), z, iArr, iCharAt3, i58, c6939pn1, abstractC4151fO0, wg2, s80, mu0);
    }

    public static long u(int i) {
        return i & 1048575;
    }

    public static int v(Object obj, long j) {
        return ((Integer) YH2.c.i(obj, j)).intValue();
    }

    public static long w(Object obj, long j) {
        return ((Long) YH2.c.i(obj, j)).longValue();
    }

    public final void A(Object obj, int i, C1961Sw c1961Sw) throws C8928xD0 {
        if ((536870912 & i) != 0) {
            c1961Sw.F(2);
            YH2.s(obj, i & 1048575, ((AbstractC5212jM) c1961Sw.e).x());
        } else if (!this.f) {
            YH2.s(obj, i & 1048575, c1961Sw.n());
        } else {
            c1961Sw.F(2);
            YH2.s(obj, i & 1048575, ((AbstractC5212jM) c1961Sw.e).w());
        }
    }

    public final void B(Object obj, int i, C1961Sw c1961Sw) throws C8928xD0 {
        boolean z = (536870912 & i) != 0;
        AbstractC4151fO0 abstractC4151fO0 = this.l;
        if (z) {
            c1961Sw.B(abstractC4151fO0.c(obj, i & 1048575), true);
        } else {
            c1961Sw.B(abstractC4151fO0.c(obj, i & 1048575), false);
        }
    }

    public final void D(Object obj, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        YH2.q(obj, j, (1 << (i2 >>> 20)) | YH2.c.g(obj, j));
    }

    public final void E(Object obj, int i, int i2) {
        YH2.q(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final void F(Object obj, int i, AbstractC4580h0 abstractC4580h0) {
        p.putObject(obj, I(i) & 1048575, abstractC4580h0);
        D(obj, i);
    }

    public final void G(Object obj, int i, int i2, AbstractC4580h0 abstractC4580h0) {
        p.putObject(obj, I(i2) & 1048575, abstractC4580h0);
        E(obj, i, i2);
    }

    public final int I(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void J(Object obj, C6666om0 c6666om0) throws IOException {
        int i;
        boolean z;
        int[] iArr = this.a;
        int length = iArr.length;
        Unsafe unsafe = p;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int I = I(i4);
            int i6 = iArr[i4];
            int iH = H(I);
            if (iH <= 17) {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & i2;
                if (i8 != i3) {
                    i5 = unsafe.getInt(obj, i8);
                    i3 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            int i9 = i;
            long j = I & i2;
            switch (iH) {
                case 0:
                    if ((i5 & i9) != 0) {
                        c6666om0.N(i6, YH2.c.e(obj, j));
                    }
                    break;
                case 1:
                    if ((i5 & i9) != 0) {
                        c6666om0.R(i6, YH2.c.f(obj, j));
                    }
                    break;
                case 2:
                    if ((i5 & i9) != 0) {
                        c6666om0.U(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if ((i5 & i9) != 0) {
                        c6666om0.b0(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if ((i5 & i9) != 0) {
                        c6666om0.T(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if ((i5 & i9) != 0) {
                        c6666om0.Q(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if ((i5 & i9) != 0) {
                        c6666om0.P(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if ((i5 & i9) != 0) {
                        c6666om0.L(i6, YH2.c.c(obj, j));
                    }
                    break;
                case 8:
                    if ((i5 & i9) != 0) {
                        L(i6, unsafe.getObject(obj, j), c6666om0);
                    }
                    break;
                case 9:
                    if ((i5 & i9) != 0) {
                        c6666om0.V(i6, unsafe.getObject(obj, j), g(i4));
                    }
                    break;
                case 10:
                    if ((i5 & i9) != 0) {
                        c6666om0.M(i6, (C1745Qu) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if ((i5 & i9) != 0) {
                        c6666om0.a0(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if ((i5 & i9) != 0) {
                        c6666om0.O(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case TYPE_UINT32_VALUE:
                    if ((i5 & i9) != 0) {
                        c6666om0.W(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case TYPE_ENUM_VALUE:
                    if ((i5 & i9) != 0) {
                        c6666om0.X(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case TYPE_SFIXED32_VALUE:
                    if ((i5 & i9) != 0) {
                        c6666om0.Y(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 16:
                    if ((i5 & i9) != 0) {
                        c6666om0.Z(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case TYPE_SINT32_VALUE:
                    if ((i5 & i9) != 0) {
                        c6666om0.S(i6, unsafe.getObject(obj, j), g(i4));
                    }
                    break;
                case TYPE_SINT64_VALUE:
                    JZ1.F(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    JZ1.J(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 20:
                    JZ1.M(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 21:
                    JZ1.U(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 22:
                    JZ1.L(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 23:
                    JZ1.I(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    JZ1.H(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 25:
                    JZ1.D(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 26:
                    JZ1.S(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0);
                    break;
                case 27:
                    JZ1.N(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, g(i4));
                    break;
                case 28:
                    JZ1.E(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0);
                    break;
                case 29:
                    z = false;
                    JZ1.T(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 30:
                    z = false;
                    JZ1.G(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 31:
                    z = false;
                    JZ1.O(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 32:
                    z = false;
                    JZ1.P(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 33:
                    z = false;
                    JZ1.Q(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 34:
                    z = false;
                    JZ1.R(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, false);
                    break;
                case 35:
                    JZ1.F(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 36:
                    JZ1.J(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 37:
                    JZ1.M(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 38:
                    JZ1.U(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 39:
                    JZ1.L(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 40:
                    JZ1.I(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 41:
                    JZ1.H(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 42:
                    JZ1.D(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 43:
                    JZ1.T(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 44:
                    JZ1.G(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 45:
                    JZ1.O(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 46:
                    JZ1.P(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 47:
                    JZ1.Q(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 48:
                    JZ1.R(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, true);
                    break;
                case 49:
                    JZ1.K(iArr[i4], (List) unsafe.getObject(obj, j), c6666om0, g(i4));
                    break;
                case 50:
                    K(c6666om0, i6, unsafe.getObject(obj, j), i4);
                    break;
                case 51:
                    if (l(obj, i6, i4)) {
                        c6666om0.N(i6, ((Double) YH2.c.i(obj, j)).doubleValue());
                    }
                    break;
                case 52:
                    if (l(obj, i6, i4)) {
                        c6666om0.R(i6, ((Float) YH2.c.i(obj, j)).floatValue());
                    }
                    break;
                case 53:
                    if (l(obj, i6, i4)) {
                        c6666om0.U(i6, w(obj, j));
                    }
                    break;
                case 54:
                    if (l(obj, i6, i4)) {
                        c6666om0.b0(i6, w(obj, j));
                    }
                    break;
                case 55:
                    if (l(obj, i6, i4)) {
                        c6666om0.T(i6, v(obj, j));
                    }
                    break;
                case 56:
                    if (l(obj, i6, i4)) {
                        c6666om0.Q(i6, w(obj, j));
                    }
                    break;
                case 57:
                    if (l(obj, i6, i4)) {
                        c6666om0.P(i6, v(obj, j));
                    }
                    break;
                case 58:
                    if (l(obj, i6, i4)) {
                        c6666om0.L(i6, ((Boolean) YH2.c.i(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (l(obj, i6, i4)) {
                        L(i6, unsafe.getObject(obj, j), c6666om0);
                    }
                    break;
                case 60:
                    if (l(obj, i6, i4)) {
                        c6666om0.V(i6, unsafe.getObject(obj, j), g(i4));
                    }
                    break;
                case 61:
                    if (l(obj, i6, i4)) {
                        c6666om0.M(i6, (C1745Qu) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (l(obj, i6, i4)) {
                        c6666om0.a0(i6, v(obj, j));
                    }
                    break;
                case 63:
                    if (l(obj, i6, i4)) {
                        c6666om0.O(i6, v(obj, j));
                    }
                    break;
                case 64:
                    if (l(obj, i6, i4)) {
                        c6666om0.W(i6, v(obj, j));
                    }
                    break;
                case 65:
                    if (l(obj, i6, i4)) {
                        c6666om0.X(i6, w(obj, j));
                    }
                    break;
                case 66:
                    if (l(obj, i6, i4)) {
                        c6666om0.Y(i6, v(obj, j));
                    }
                    break;
                case 67:
                    if (l(obj, i6, i4)) {
                        c6666om0.Z(i6, w(obj, j));
                    }
                    break;
                case 68:
                    if (l(obj, i6, i4)) {
                        c6666om0.S(i6, unsafe.getObject(obj, j), g(i4));
                    }
                    break;
                default:
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
        this.m.getClass();
        ((AbstractC0979Jk0) obj).unknownFields.d(c6666om0);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x013e  */
    /* JADX WARN: Code duplicated, block: B:48:0x014c  */
    /* JADX WARN: Code duplicated, block: B:49:0x015c  */
    /* JADX WARN: Code duplicated, block: B:50:0x016d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0174  */
    /* JADX WARN: Code duplicated, block: B:53:0x017d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0189  */
    /* JADX WARN: Code duplicated, block: B:55:0x0195  */
    /* JADX WARN: Code duplicated, block: B:57:0x0199  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01da  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:72:0x0207  */
    /* JADX WARN: Code duplicated, block: B:73:0x020e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0146 A[SYNTHETIC] */
    public final void K(C6666om0 c6666om0, int i, Object obj, int i2) throws IOException {
        int iG;
        int iA;
        int iE;
        int i3;
        int iC;
        KV2 kv2;
        int iA2;
        int iE2;
        if (obj != null) {
            Object objF = f(i2);
            this.n.getClass();
            C6956pr2 c6956pr2 = ((KU0) objF).a;
            C5748lM c5748lM = (C5748lM) c6666om0.P;
            c5748lM.getClass();
            for (Map.Entry entry : ((LU0) obj).entrySet()) {
                c5748lM.a0(i, 2);
                Object key = entry.getKey();
                Object value = entry.getValue();
                KV2 kv3 = (KV2) c6956pr2.P;
                int i4 = C9298yc0.c;
                int iC2 = C5748lM.C(1);
                HV2 hv2 = KV2.R;
                if (kv3 == hv2) {
                    iC2 *= 2;
                }
                int iG2 = 8;
                switch (kv3.ordinal()) {
                    case 0:
                        ((Double) key).getClass();
                        iG = 8;
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key2 = entry.getKey();
                                Object value2 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key2);
                                C9298yc0.b(c5748lM, kv2, 2, value2);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key3 = entry.getKey();
                                Object value3 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key3);
                                C9298yc0.b(c5748lM, kv2, 2, value3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key4 = entry.getKey();
                                Object value4 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key4);
                                C9298yc0.b(c5748lM, kv2, 2, value4);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key5 = entry.getKey();
                                Object value5 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key5);
                                C9298yc0.b(c5748lM, kv2, 2, value5);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key6 = entry.getKey();
                                Object value6 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key6);
                                C9298yc0.b(c5748lM, kv2, 2, value6);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key7 = entry.getKey();
                                Object value7 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key7);
                                C9298yc0.b(c5748lM, kv2, 2, value7);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key8 = entry.getKey();
                                Object value8 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key8);
                                C9298yc0.b(c5748lM, kv2, 2, value8);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key9 = entry.getKey();
                                Object value9 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key9);
                                C9298yc0.b(c5748lM, kv2, 2, value9);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key10 = entry.getKey();
                                Object value10 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key10);
                                C9298yc0.b(c5748lM, kv2, 2, value10);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11 = entry.getKey();
                                Object value11 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11);
                                C9298yc0.b(c5748lM, kv2, 2, value11);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key12 = entry.getKey();
                                Object value12 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key12);
                                C9298yc0.b(c5748lM, kv2, 2, value12);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key13 = entry.getKey();
                                Object value13 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key13);
                                C9298yc0.b(c5748lM, kv2, 2, value13);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key14 = entry.getKey();
                                Object value14 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key14);
                                C9298yc0.b(c5748lM, kv2, 2, value14);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key15 = entry.getKey();
                                Object value15 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key15);
                                C9298yc0.b(c5748lM, kv2, 2, value15);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key16 = entry.getKey();
                                Object value16 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key16);
                                C9298yc0.b(c5748lM, kv2, 2, value16);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key17 = entry.getKey();
                                Object value17 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key17);
                                C9298yc0.b(c5748lM, kv2, 2, value17);
                                break;
                            case 16:
                                int iIntValue = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue >> 31) ^ (iIntValue << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key18 = entry.getKey();
                                Object value18 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key18);
                                C9298yc0.b(c5748lM, kv2, 2, value18);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue >> 63) ^ (jLongValue << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key19 = entry.getKey();
                                Object value19 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key19);
                                C9298yc0.b(c5748lM, kv2, 2, value19);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 1:
                        ((Float) key).getClass();
                        iG = 4;
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key110 = entry.getKey();
                                Object value110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key110);
                                C9298yc0.b(c5748lM, kv2, 2, value110);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111 = entry.getKey();
                                Object value111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111);
                                C9298yc0.b(c5748lM, kv2, 2, value111);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key112 = entry.getKey();
                                Object value112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key112);
                                C9298yc0.b(c5748lM, kv2, 2, value112);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key113 = entry.getKey();
                                Object value113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key113);
                                C9298yc0.b(c5748lM, kv2, 2, value113);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key114 = entry.getKey();
                                Object value114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key114);
                                C9298yc0.b(c5748lM, kv2, 2, value114);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key115 = entry.getKey();
                                Object value115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key115);
                                C9298yc0.b(c5748lM, kv2, 2, value115);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key116 = entry.getKey();
                                Object value116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key116);
                                C9298yc0.b(c5748lM, kv2, 2, value116);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key117 = entry.getKey();
                                Object value117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key117);
                                C9298yc0.b(c5748lM, kv2, 2, value117);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key118 = entry.getKey();
                                Object value118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key118);
                                C9298yc0.b(c5748lM, kv2, 2, value118);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key119 = entry.getKey();
                                Object value119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key119);
                                C9298yc0.b(c5748lM, kv2, 2, value119);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1110 = entry.getKey();
                                Object value1110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1110);
                                C9298yc0.b(c5748lM, kv2, 2, value1110);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111 = entry.getKey();
                                Object value1111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111);
                                C9298yc0.b(c5748lM, kv2, 2, value1111);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1112 = entry.getKey();
                                Object value1112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1112);
                                C9298yc0.b(c5748lM, kv2, 2, value1112);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1113 = entry.getKey();
                                Object value1113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1113);
                                C9298yc0.b(c5748lM, kv2, 2, value1113);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1114 = entry.getKey();
                                Object value1114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1114);
                                C9298yc0.b(c5748lM, kv2, 2, value1114);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1115 = entry.getKey();
                                Object value1115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1115);
                                C9298yc0.b(c5748lM, kv2, 2, value1115);
                                break;
                            case 16:
                                int iIntValue2 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1116 = entry.getKey();
                                Object value1116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1116);
                                C9298yc0.b(c5748lM, kv2, 2, value1116);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue2 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1117 = entry.getKey();
                                Object value1117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1117);
                                C9298yc0.b(c5748lM, kv2, 2, value1117);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 2:
                        iG = C5748lM.G(((Long) key).longValue());
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1118 = entry.getKey();
                                Object value1118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1118);
                                C9298yc0.b(c5748lM, kv2, 2, value1118);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1119 = entry.getKey();
                                Object value1119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1119);
                                C9298yc0.b(c5748lM, kv2, 2, value1119);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11110 = entry.getKey();
                                Object value11110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11110);
                                C9298yc0.b(c5748lM, kv2, 2, value11110);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111 = entry.getKey();
                                Object value11111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111);
                                C9298yc0.b(c5748lM, kv2, 2, value11111);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11112 = entry.getKey();
                                Object value11112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11112);
                                C9298yc0.b(c5748lM, kv2, 2, value11112);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11113 = entry.getKey();
                                Object value11113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11113);
                                C9298yc0.b(c5748lM, kv2, 2, value11113);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11114 = entry.getKey();
                                Object value11114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11114);
                                C9298yc0.b(c5748lM, kv2, 2, value11114);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11115 = entry.getKey();
                                Object value11115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11115);
                                C9298yc0.b(c5748lM, kv2, 2, value11115);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11116 = entry.getKey();
                                Object value11116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11116);
                                C9298yc0.b(c5748lM, kv2, 2, value11116);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11117 = entry.getKey();
                                Object value11117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11117);
                                C9298yc0.b(c5748lM, kv2, 2, value11117);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11118 = entry.getKey();
                                Object value11118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11118);
                                C9298yc0.b(c5748lM, kv2, 2, value11118);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11119 = entry.getKey();
                                Object value11119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11119);
                                C9298yc0.b(c5748lM, kv2, 2, value11119);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111110 = entry.getKey();
                                Object value111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111110);
                                C9298yc0.b(c5748lM, kv2, 2, value111110);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111 = entry.getKey();
                                Object value111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111);
                                C9298yc0.b(c5748lM, kv2, 2, value111111);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111112 = entry.getKey();
                                Object value111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111112);
                                C9298yc0.b(c5748lM, kv2, 2, value111112);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111113 = entry.getKey();
                                Object value111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111113);
                                C9298yc0.b(c5748lM, kv2, 2, value111113);
                                break;
                            case 16:
                                int iIntValue3 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111114 = entry.getKey();
                                Object value111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111114);
                                C9298yc0.b(c5748lM, kv2, 2, value111114);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue3 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111115 = entry.getKey();
                                Object value111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111115);
                                C9298yc0.b(c5748lM, kv2, 2, value111115);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 3:
                        iG = C5748lM.G(((Long) key).longValue());
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111116 = entry.getKey();
                                Object value111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111116);
                                C9298yc0.b(c5748lM, kv2, 2, value111116);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111117 = entry.getKey();
                                Object value111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111117);
                                C9298yc0.b(c5748lM, kv2, 2, value111117);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111118 = entry.getKey();
                                Object value111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111118);
                                C9298yc0.b(c5748lM, kv2, 2, value111118);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111119 = entry.getKey();
                                Object value111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111119);
                                C9298yc0.b(c5748lM, kv2, 2, value111119);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111110 = entry.getKey();
                                Object value1111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111110);
                                C9298yc0.b(c5748lM, kv2, 2, value1111110);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111 = entry.getKey();
                                Object value1111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111112 = entry.getKey();
                                Object value1111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111112);
                                C9298yc0.b(c5748lM, kv2, 2, value1111112);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111113 = entry.getKey();
                                Object value1111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111113);
                                C9298yc0.b(c5748lM, kv2, 2, value1111113);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111114 = entry.getKey();
                                Object value1111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111114);
                                C9298yc0.b(c5748lM, kv2, 2, value1111114);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111115 = entry.getKey();
                                Object value1111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111115);
                                C9298yc0.b(c5748lM, kv2, 2, value1111115);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111116 = entry.getKey();
                                Object value1111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111116);
                                C9298yc0.b(c5748lM, kv2, 2, value1111116);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111117 = entry.getKey();
                                Object value1111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111117);
                                C9298yc0.b(c5748lM, kv2, 2, value1111117);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111118 = entry.getKey();
                                Object value1111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111118);
                                C9298yc0.b(c5748lM, kv2, 2, value1111118);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111119 = entry.getKey();
                                Object value1111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111119);
                                C9298yc0.b(c5748lM, kv2, 2, value1111119);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111110 = entry.getKey();
                                Object value11111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111110);
                                C9298yc0.b(c5748lM, kv2, 2, value11111110);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111 = entry.getKey();
                                Object value11111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111);
                                break;
                            case 16:
                                int iIntValue4 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111112 = entry.getKey();
                                Object value11111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111112);
                                C9298yc0.b(c5748lM, kv2, 2, value11111112);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue4 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111113 = entry.getKey();
                                Object value11111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111113);
                                C9298yc0.b(c5748lM, kv2, 2, value11111113);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 4:
                        iG = C5748lM.u(((Integer) key).intValue());
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111114 = entry.getKey();
                                Object value11111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111114);
                                C9298yc0.b(c5748lM, kv2, 2, value11111114);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111115 = entry.getKey();
                                Object value11111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111115);
                                C9298yc0.b(c5748lM, kv2, 2, value11111115);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111116 = entry.getKey();
                                Object value11111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111116);
                                C9298yc0.b(c5748lM, kv2, 2, value11111116);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111117 = entry.getKey();
                                Object value11111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111117);
                                C9298yc0.b(c5748lM, kv2, 2, value11111117);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111118 = entry.getKey();
                                Object value11111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111118);
                                C9298yc0.b(c5748lM, kv2, 2, value11111118);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111119 = entry.getKey();
                                Object value11111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111119);
                                C9298yc0.b(c5748lM, kv2, 2, value11111119);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111110 = entry.getKey();
                                Object value111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value111111110);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111 = entry.getKey();
                                Object value111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111112 = entry.getKey();
                                Object value111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value111111112);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111113 = entry.getKey();
                                Object value111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value111111113);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111114 = entry.getKey();
                                Object value111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value111111114);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111115 = entry.getKey();
                                Object value111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value111111115);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111116 = entry.getKey();
                                Object value111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value111111116);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111117 = entry.getKey();
                                Object value111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value111111117);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111118 = entry.getKey();
                                Object value111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value111111118);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111119 = entry.getKey();
                                Object value111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value111111119);
                                break;
                            case 16:
                                int iIntValue5 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111110 = entry.getKey();
                                Object value1111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111110);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue5 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111 = entry.getKey();
                                Object value1111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 5:
                        ((Long) key).getClass();
                        iG = 8;
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111112 = entry.getKey();
                                Object value1111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111112);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111113 = entry.getKey();
                                Object value1111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111113);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111114 = entry.getKey();
                                Object value1111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111114);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111115 = entry.getKey();
                                Object value1111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111115);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111116 = entry.getKey();
                                Object value1111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111116);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111117 = entry.getKey();
                                Object value1111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111117);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111118 = entry.getKey();
                                Object value1111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111118);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111119 = entry.getKey();
                                Object value1111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111119);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111110 = entry.getKey();
                                Object value11111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111110);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111 = entry.getKey();
                                Object value11111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111112 = entry.getKey();
                                Object value11111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111112);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111113 = entry.getKey();
                                Object value11111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111113);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111114 = entry.getKey();
                                Object value11111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111114);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111115 = entry.getKey();
                                Object value11111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111115);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111116 = entry.getKey();
                                Object value11111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111116);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111117 = entry.getKey();
                                Object value11111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111117);
                                break;
                            case 16:
                                int iIntValue6 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111118 = entry.getKey();
                                Object value11111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111118);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue6 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111119 = entry.getKey();
                                Object value11111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111119);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 6:
                        ((Integer) key).getClass();
                        iG = 4;
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111110 = entry.getKey();
                                Object value111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111110);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111 = entry.getKey();
                                Object value111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111112 = entry.getKey();
                                Object value111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111112);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111113 = entry.getKey();
                                Object value111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111113);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111114 = entry.getKey();
                                Object value111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111114);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111115 = entry.getKey();
                                Object value111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111115);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111116 = entry.getKey();
                                Object value111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111116);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111117 = entry.getKey();
                                Object value111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111117);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111118 = entry.getKey();
                                Object value111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111118);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111119 = entry.getKey();
                                Object value111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111119);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111110 = entry.getKey();
                                Object value1111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111110);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111 = entry.getKey();
                                Object value1111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111112 = entry.getKey();
                                Object value1111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111112);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111113 = entry.getKey();
                                Object value1111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111113);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111114 = entry.getKey();
                                Object value1111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111114);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111115 = entry.getKey();
                                Object value1111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111115);
                                break;
                            case 16:
                                int iIntValue7 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111116 = entry.getKey();
                                Object value1111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111116);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue7 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111117 = entry.getKey();
                                Object value1111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111117);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 7:
                        ((Boolean) key).getClass();
                        iG = 1;
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111118 = entry.getKey();
                                Object value1111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111118);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111119 = entry.getKey();
                                Object value1111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111119);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111110 = entry.getKey();
                                Object value11111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111110);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111 = entry.getKey();
                                Object value11111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111112 = entry.getKey();
                                Object value11111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111112);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111113 = entry.getKey();
                                Object value11111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111113);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111114 = entry.getKey();
                                Object value11111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111114);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111115 = entry.getKey();
                                Object value11111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111115);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111116 = entry.getKey();
                                Object value11111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111116);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111117 = entry.getKey();
                                Object value11111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111117);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111118 = entry.getKey();
                                Object value11111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111118);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111119 = entry.getKey();
                                Object value11111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111119);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111110 = entry.getKey();
                                Object value111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111110);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111 = entry.getKey();
                                Object value111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111112 = entry.getKey();
                                Object value111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111112);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111113 = entry.getKey();
                                Object value111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111113);
                                break;
                            case 16:
                                int iIntValue8 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111114 = entry.getKey();
                                Object value111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111114);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue8 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111115 = entry.getKey();
                                Object value111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111115);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 8:
                        iG = key instanceof C1745Qu ? C5748lM.m((C1745Qu) key) : C5748lM.B((String) key);
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111116 = entry.getKey();
                                Object value111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111116);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111117 = entry.getKey();
                                Object value111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111117);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111118 = entry.getKey();
                                Object value111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111118);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111119 = entry.getKey();
                                Object value111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111119);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111110 = entry.getKey();
                                Object value1111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111110);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111 = entry.getKey();
                                Object value1111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111112 = entry.getKey();
                                Object value1111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111112);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111113 = entry.getKey();
                                Object value1111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111113);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111114 = entry.getKey();
                                Object value1111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111114);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111115 = entry.getKey();
                                Object value1111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111115);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111116 = entry.getKey();
                                Object value1111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111116);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111117 = entry.getKey();
                                Object value1111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111117);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111118 = entry.getKey();
                                Object value1111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111118);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111119 = entry.getKey();
                                Object value1111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111119);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111110 = entry.getKey();
                                Object value11111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111110);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111 = entry.getKey();
                                Object value11111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111);
                                break;
                            case 16:
                                int iIntValue9 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111112 = entry.getKey();
                                Object value11111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111112);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue9 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111113 = entry.getKey();
                                Object value11111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111113);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 9:
                        iG = ((AbstractC0979Jk0) ((AbstractC4580h0) key)).b(null);
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111114 = entry.getKey();
                                Object value11111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111114);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111115 = entry.getKey();
                                Object value11111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111115);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111116 = entry.getKey();
                                Object value11111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111116);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111117 = entry.getKey();
                                Object value11111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111117);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111118 = entry.getKey();
                                Object value11111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111118);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111119 = entry.getKey();
                                Object value11111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111119);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111110 = entry.getKey();
                                Object value111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111110);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111 = entry.getKey();
                                Object value111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111112 = entry.getKey();
                                Object value111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111112);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111113 = entry.getKey();
                                Object value111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111113);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111114 = entry.getKey();
                                Object value111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111114);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111115 = entry.getKey();
                                Object value111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111115);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111116 = entry.getKey();
                                Object value111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111116);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111117 = entry.getKey();
                                Object value111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111117);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111118 = entry.getKey();
                                Object value111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111118);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111119 = entry.getKey();
                                Object value111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111119);
                                break;
                            case 16:
                                int iIntValue10 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111110 = entry.getKey();
                                Object value1111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111110);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue10 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111 = entry.getKey();
                                Object value1111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 10:
                        iA = ((AbstractC4580h0) key).a();
                        iE = C5748lM.E(iA);
                        iG = iA + iE;
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111112 = entry.getKey();
                                Object value1111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111112);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111113 = entry.getKey();
                                Object value1111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111113);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111114 = entry.getKey();
                                Object value1111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111114);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111115 = entry.getKey();
                                Object value1111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111115);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111116 = entry.getKey();
                                Object value1111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111116);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111117 = entry.getKey();
                                Object value1111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111117);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111118 = entry.getKey();
                                Object value1111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111118);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111119 = entry.getKey();
                                Object value1111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111119);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111110 = entry.getKey();
                                Object value11111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111110);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111 = entry.getKey();
                                Object value11111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111112 = entry.getKey();
                                Object value11111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111112);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111113 = entry.getKey();
                                Object value11111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111113);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111114 = entry.getKey();
                                Object value11111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111114);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111115 = entry.getKey();
                                Object value11111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111115);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111116 = entry.getKey();
                                Object value11111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111116);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111117 = entry.getKey();
                                Object value11111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111117);
                                break;
                            case 16:
                                int iIntValue11 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111118 = entry.getKey();
                                Object value11111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111118);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue11 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111119 = entry.getKey();
                                Object value11111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111119);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 11:
                        if (key instanceof C1745Qu) {
                            iG = C5748lM.m((C1745Qu) key);
                        } else {
                            iA = ((byte[]) key).length;
                            iE = C5748lM.E(iA);
                            iG = iA + iE;
                        }
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111110 = entry.getKey();
                                Object value111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111110);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111 = entry.getKey();
                                Object value111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111112 = entry.getKey();
                                Object value111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111112);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111113 = entry.getKey();
                                Object value111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111113);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111114 = entry.getKey();
                                Object value111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111114);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111115 = entry.getKey();
                                Object value111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111115);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111116 = entry.getKey();
                                Object value111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111116);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111117 = entry.getKey();
                                Object value111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111117);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111118 = entry.getKey();
                                Object value111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111118);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111119 = entry.getKey();
                                Object value111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111119);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111110 = entry.getKey();
                                Object value1111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111110);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111112 = entry.getKey();
                                Object value1111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111112);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111113 = entry.getKey();
                                Object value1111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111113);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111114 = entry.getKey();
                                Object value1111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111114);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111115 = entry.getKey();
                                Object value1111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111115);
                                break;
                            case 16:
                                int iIntValue12 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111116 = entry.getKey();
                                Object value1111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111116);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue12 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111117 = entry.getKey();
                                Object value1111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111117);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 12:
                        iG = C5748lM.E(((Integer) key).intValue());
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111118 = entry.getKey();
                                Object value1111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111118);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111119 = entry.getKey();
                                Object value1111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111119);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111110 = entry.getKey();
                                Object value11111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111110);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111112 = entry.getKey();
                                Object value11111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111112);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111113 = entry.getKey();
                                Object value11111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111113);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111114 = entry.getKey();
                                Object value11111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111114);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111115 = entry.getKey();
                                Object value11111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111115);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111116 = entry.getKey();
                                Object value11111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111116);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111117 = entry.getKey();
                                Object value11111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111117);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111118 = entry.getKey();
                                Object value11111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111118);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111119 = entry.getKey();
                                Object value11111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111119);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111110);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111112);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111113);
                                break;
                            case 16:
                                int iIntValue13 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111114);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue13 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111115);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case TYPE_UINT32_VALUE:
                        iG = C5748lM.u(((Integer) key).intValue());
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111116);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111117);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111118);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111119);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111110);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111112);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111113);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111114);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111115);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111116);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111117);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111118);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111119);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111110);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111);
                                break;
                            case 16:
                                int iIntValue14 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111112);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue14 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111113);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case TYPE_ENUM_VALUE:
                        ((Integer) key).getClass();
                        iG = 4;
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111114);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111115);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111116);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111117);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111118);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111119);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111110);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111112);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111113);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111114);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111115);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111116);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111117);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111118);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111119);
                                break;
                            case 16:
                                int iIntValue15 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111110);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue15 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111111);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case TYPE_SFIXED32_VALUE:
                        ((Long) key).getClass();
                        iG = 8;
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111112);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111113);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111114);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111115);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111116);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111117);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111118);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111119);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111110);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111111);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111112);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111113);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111114);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111115);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111116);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111117);
                                break;
                            case 16:
                                int iIntValue16 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111118);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue16 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111119);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 16:
                        int iIntValue17 = ((Integer) key).intValue();
                        iG = C5748lM.E((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111110);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111111);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111112);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111113);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111114);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111115);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111116);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111117);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111118);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111119);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111111110);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111111111);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111111112);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111111113);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111111114);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111111115);
                                break;
                            case 16:
                                int iIntValue18 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111111116);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue17 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111111117);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case TYPE_SINT32_VALUE:
                        long jLongValue18 = ((Long) key).longValue();
                        iG = C5748lM.G((jLongValue18 << 1) ^ (jLongValue18 >> 63));
                        i3 = iG + iC2;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111111118);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key1111111111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key1111111111111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value1111111111111111111111111111119);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111111110);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111111111);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111111112);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111111113);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111111114);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111111115);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111111111116 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111111116);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111111116);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111111111117 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111111117);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111111117);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111111111118 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111111118);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111111118);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                c5748lM.c0(iG2 + iC + i3);
                                Object key11111111111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111111111119 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key11111111111111111111111111111119);
                                C9298yc0.b(c5748lM, kv2, 2, value11111111111111111111111111111119);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111111111110 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111111110);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111111110);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111111111 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111111111);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111111111);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111111111112 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111111112);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111111112);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111111111113 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111111113);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111111113);
                                break;
                            case 16:
                                int iIntValue19 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111111111114 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111111114);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111111114);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue19 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                                c5748lM.c0(iG2 + iC + i3);
                                Object key111111111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111111111115 = entry.getValue();
                                C9298yc0.b(c5748lM, (KV2) c6956pr2.P, 1, key111111111111111111111111111111115);
                                C9298yc0.b(c5748lM, kv2, 2, value111111111111111111111111111111115);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            }
        }
    }

    @Override // defpackage.GZ1
    public final void a(Object obj, C1961Sw c1961Sw, R80 r80) {
        r80.getClass();
        if (!k(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        WG2 wg2 = this.m;
        int[] iArr = this.h;
        int i = this.j;
        int i2 = this.i;
        VG2 vg2A = null;
        while (true) {
            try {
                int iD = c1961Sw.d();
                int iX = x(iD);
                if (iX >= 0) {
                    int I = I(iX);
                    try {
                        int iH = H(I);
                        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) c1961Sw.e;
                        AbstractC4151fO0 abstractC4151fO0 = this.l;
                        switch (iH) {
                            case 0:
                                long jU = u(I);
                                c1961Sw.F(1);
                                YH2.c.m(obj, jU, abstractC5212jM.l());
                                D(obj, iX);
                                continue;
                            case 1:
                                long jU2 = u(I);
                                c1961Sw.F(5);
                                YH2.c.n(obj, jU2, abstractC5212jM.p());
                                D(obj, iX);
                                continue;
                            case 2:
                                long jU3 = u(I);
                                c1961Sw.F(0);
                                YH2.r(obj, jU3, abstractC5212jM.r());
                                D(obj, iX);
                                continue;
                            case 3:
                                long jU4 = u(I);
                                c1961Sw.F(0);
                                YH2.r(obj, jU4, abstractC5212jM.A());
                                D(obj, iX);
                                continue;
                            case 4:
                                long jU5 = u(I);
                                c1961Sw.F(0);
                                YH2.q(obj, jU5, abstractC5212jM.q());
                                D(obj, iX);
                                continue;
                            case 5:
                                long jU6 = u(I);
                                c1961Sw.F(1);
                                YH2.r(obj, jU6, abstractC5212jM.o());
                                D(obj, iX);
                                continue;
                            case 6:
                                long jU7 = u(I);
                                c1961Sw.F(5);
                                YH2.q(obj, jU7, abstractC5212jM.n());
                                D(obj, iX);
                                continue;
                            case 7:
                                long jU8 = u(I);
                                c1961Sw.F(0);
                                YH2.c.k(obj, jU8, abstractC5212jM.j());
                                D(obj, iX);
                                continue;
                            case 8:
                                A(obj, I, c1961Sw);
                                D(obj, iX);
                                continue;
                            case 9:
                                AbstractC4580h0 abstractC4580h0 = (AbstractC4580h0) q(obj, iX);
                                GZ1 gz1G = g(iX);
                                c1961Sw.F(2);
                                c1961Sw.i(abstractC4580h0, gz1G, r80);
                                F(obj, iX, abstractC4580h0);
                                continue;
                            case 10:
                                YH2.s(obj, u(I), c1961Sw.n());
                                D(obj, iX);
                                continue;
                            case 11:
                                long jU9 = u(I);
                                c1961Sw.F(0);
                                YH2.q(obj, jU9, abstractC5212jM.z());
                                D(obj, iX);
                                continue;
                            case 12:
                                c1961Sw.F(0);
                                int iM = abstractC5212jM.m();
                                e(iX);
                                YH2.q(obj, u(I), iM);
                                D(obj, iX);
                                continue;
                            case TYPE_UINT32_VALUE:
                                long jU10 = u(I);
                                c1961Sw.F(5);
                                YH2.q(obj, jU10, abstractC5212jM.s());
                                D(obj, iX);
                                continue;
                            case TYPE_ENUM_VALUE:
                                long jU11 = u(I);
                                c1961Sw.F(1);
                                YH2.r(obj, jU11, abstractC5212jM.t());
                                D(obj, iX);
                                continue;
                            case TYPE_SFIXED32_VALUE:
                                long jU12 = u(I);
                                c1961Sw.F(0);
                                YH2.q(obj, jU12, abstractC5212jM.u());
                                D(obj, iX);
                                continue;
                            case 16:
                                long jU13 = u(I);
                                c1961Sw.F(0);
                                YH2.r(obj, jU13, abstractC5212jM.v());
                                D(obj, iX);
                                continue;
                            case TYPE_SINT32_VALUE:
                                AbstractC4580h0 abstractC4580h1 = (AbstractC4580h0) q(obj, iX);
                                GZ1 gz1G2 = g(iX);
                                c1961Sw.F(3);
                                c1961Sw.h(abstractC4580h1, gz1G2, r80);
                                F(obj, iX, abstractC4580h1);
                                continue;
                            case TYPE_SINT64_VALUE:
                                c1961Sw.p(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case Base64.Encoder.LINE_GROUPS /* 19 */:
                                c1961Sw.u(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 20:
                                c1961Sw.w(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 21:
                                c1961Sw.D(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 22:
                                c1961Sw.v(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 23:
                                c1961Sw.t(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                                c1961Sw.s(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 25:
                                c1961Sw.m(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 26:
                                B(obj, I, c1961Sw);
                                continue;
                            case 27:
                                z(obj, I, c1961Sw, g(iX), r80);
                                continue;
                            case 28:
                                c1961Sw.o(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 29:
                                c1961Sw.C(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 30:
                                List listC = abstractC4151fO0.c(obj, u(I));
                                c1961Sw.q(listC);
                                e(iX);
                                JZ1.z(obj, iD, listC, vg2A, wg2);
                                continue;
                            case 31:
                                c1961Sw.x(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 32:
                                c1961Sw.y(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 33:
                                c1961Sw.z(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 34:
                                c1961Sw.A(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 35:
                                c1961Sw.p(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 36:
                                c1961Sw.u(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 37:
                                c1961Sw.w(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 38:
                                c1961Sw.D(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 39:
                                c1961Sw.v(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 40:
                                c1961Sw.t(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 41:
                                c1961Sw.s(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 42:
                                c1961Sw.m(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 43:
                                c1961Sw.C(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 44:
                                List listC2 = abstractC4151fO0.c(obj, u(I));
                                c1961Sw.q(listC2);
                                e(iX);
                                JZ1.z(obj, iD, listC2, vg2A, wg2);
                                continue;
                            case 45:
                                c1961Sw.x(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 46:
                                c1961Sw.y(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 47:
                                c1961Sw.z(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 48:
                                c1961Sw.A(abstractC4151fO0.c(obj, u(I)));
                                continue;
                            case 49:
                                y(obj, u(I), c1961Sw, g(iX), r80);
                                continue;
                            case 50:
                                n(obj, iX, f(iX), r80, c1961Sw);
                                continue;
                            case 51:
                                long jU14 = u(I);
                                c1961Sw.F(1);
                                YH2.s(obj, jU14, Double.valueOf(abstractC5212jM.l()));
                                E(obj, iD, iX);
                                continue;
                            case 52:
                                long jU15 = u(I);
                                c1961Sw.F(5);
                                YH2.s(obj, jU15, Float.valueOf(abstractC5212jM.p()));
                                E(obj, iD, iX);
                                continue;
                            case 53:
                                long jU16 = u(I);
                                c1961Sw.F(0);
                                YH2.s(obj, jU16, Long.valueOf(abstractC5212jM.r()));
                                E(obj, iD, iX);
                                continue;
                            case 54:
                                long jU17 = u(I);
                                c1961Sw.F(0);
                                YH2.s(obj, jU17, Long.valueOf(abstractC5212jM.A()));
                                E(obj, iD, iX);
                                continue;
                            case 55:
                                long jU18 = u(I);
                                c1961Sw.F(0);
                                YH2.s(obj, jU18, Integer.valueOf(abstractC5212jM.q()));
                                E(obj, iD, iX);
                                continue;
                            case 56:
                                long jU19 = u(I);
                                c1961Sw.F(1);
                                YH2.s(obj, jU19, Long.valueOf(abstractC5212jM.o()));
                                E(obj, iD, iX);
                                continue;
                            case 57:
                                long jU20 = u(I);
                                c1961Sw.F(5);
                                YH2.s(obj, jU20, Integer.valueOf(abstractC5212jM.n()));
                                E(obj, iD, iX);
                                continue;
                            case 58:
                                long jU21 = u(I);
                                c1961Sw.F(0);
                                YH2.s(obj, jU21, Boolean.valueOf(abstractC5212jM.j()));
                                E(obj, iD, iX);
                                continue;
                            case 59:
                                A(obj, I, c1961Sw);
                                E(obj, iD, iX);
                                continue;
                            case 60:
                                AbstractC4580h0 abstractC4580h2 = (AbstractC4580h0) r(obj, iD, iX);
                                GZ1 gz1G3 = g(iX);
                                c1961Sw.F(2);
                                c1961Sw.i(abstractC4580h2, gz1G3, r80);
                                G(obj, iD, iX, abstractC4580h2);
                                continue;
                            case 61:
                                YH2.s(obj, u(I), c1961Sw.n());
                                E(obj, iD, iX);
                                continue;
                            case 62:
                                long jU22 = u(I);
                                c1961Sw.F(0);
                                YH2.s(obj, jU22, Integer.valueOf(abstractC5212jM.z()));
                                E(obj, iD, iX);
                                continue;
                            case 63:
                                c1961Sw.F(0);
                                int iM2 = abstractC5212jM.m();
                                e(iX);
                                YH2.s(obj, u(I), Integer.valueOf(iM2));
                                E(obj, iD, iX);
                                continue;
                            case 64:
                                long jU23 = u(I);
                                c1961Sw.F(5);
                                YH2.s(obj, jU23, Integer.valueOf(abstractC5212jM.s()));
                                E(obj, iD, iX);
                                continue;
                            case 65:
                                long jU24 = u(I);
                                c1961Sw.F(1);
                                YH2.s(obj, jU24, Long.valueOf(abstractC5212jM.t()));
                                E(obj, iD, iX);
                                continue;
                            case 66:
                                long jU25 = u(I);
                                c1961Sw.F(0);
                                YH2.s(obj, jU25, Integer.valueOf(abstractC5212jM.u()));
                                E(obj, iD, iX);
                                continue;
                            case 67:
                                long jU26 = u(I);
                                c1961Sw.F(0);
                                YH2.s(obj, jU26, Long.valueOf(abstractC5212jM.v()));
                                E(obj, iD, iX);
                                continue;
                            case 68:
                                AbstractC4580h0 abstractC4580h3 = (AbstractC4580h0) r(obj, iD, iX);
                                GZ1 gz1G4 = g(iX);
                                c1961Sw.F(3);
                                c1961Sw.h(abstractC4580h3, gz1G4, r80);
                                G(obj, iD, iX, abstractC4580h3);
                                continue;
                            default:
                                if (vg2A == null) {
                                    wg2.getClass();
                                    vg2A = WG2.a(obj);
                                }
                                wg2.getClass();
                                if (!WG2.c(vg2A, c1961Sw)) {
                                    while (i2 < i) {
                                        d(iArr[i2], obj, vg2A);
                                        i2++;
                                    }
                                    if (vg2A == null) {
                                        return;
                                    }
                                }
                                break;
                        }
                    } catch (C8928xD0 unused) {
                        wg2.getClass();
                        if (vg2A == null) {
                            vg2A = WG2.a(obj);
                        }
                        if (!WG2.c(vg2A, c1961Sw)) {
                            while (i2 < i) {
                                d(iArr[i2], obj, vg2A);
                                i2++;
                            }
                            if (vg2A == null) {
                                return;
                            }
                            ((AbstractC0979Jk0) obj).unknownFields = vg2A;
                        }
                    }
                } else if (iD == Integer.MAX_VALUE) {
                    while (i2 < i) {
                        d(iArr[i2], obj, vg2A);
                        i2++;
                    }
                    if (vg2A == null) {
                        return;
                    } else {
                        wg2.getClass();
                    }
                } else {
                    wg2.getClass();
                    if (vg2A == null) {
                        vg2A = WG2.a(obj);
                    }
                    if (!WG2.c(vg2A, c1961Sw)) {
                        while (i2 < i) {
                            d(iArr[i2], obj, vg2A);
                            i2++;
                        }
                        if (vg2A == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                while (i2 < i) {
                    d(iArr[i2], obj, vg2A);
                    i2++;
                }
                if (vg2A != null) {
                    wg2.getClass();
                    ((AbstractC0979Jk0) obj).unknownFields = vg2A;
                }
                throw th;
            }
        }
        ((AbstractC0979Jk0) obj).unknownFields = vg2A;
    }

    @Override // defpackage.GZ1
    public final void b(Object obj, C6666om0 c6666om0) throws IOException {
        c6666om0.getClass();
        if (!this.g) {
            J(obj, c6666om0);
            return;
        }
        int[] iArr = this.a;
        int length = iArr.length;
        for (int i = 0; i < length; i += 3) {
            int I = I(i);
            int i2 = iArr[i];
            switch (H(I)) {
                case 0:
                    if (j(obj, i)) {
                        c6666om0.N(i2, YH2.c.e(obj, I & 1048575));
                    }
                    break;
                case 1:
                    if (j(obj, i)) {
                        c6666om0.R(i2, YH2.c.f(obj, I & 1048575));
                    }
                    break;
                case 2:
                    if (j(obj, i)) {
                        c6666om0.U(i2, YH2.c.h(obj, I & 1048575));
                    }
                    break;
                case 3:
                    if (j(obj, i)) {
                        c6666om0.b0(i2, YH2.c.h(obj, I & 1048575));
                    }
                    break;
                case 4:
                    if (j(obj, i)) {
                        c6666om0.T(i2, YH2.c.g(obj, I & 1048575));
                    }
                    break;
                case 5:
                    if (j(obj, i)) {
                        c6666om0.Q(i2, YH2.c.h(obj, I & 1048575));
                    }
                    break;
                case 6:
                    if (j(obj, i)) {
                        c6666om0.P(i2, YH2.c.g(obj, I & 1048575));
                    }
                    break;
                case 7:
                    if (j(obj, i)) {
                        c6666om0.L(i2, YH2.c.c(obj, I & 1048575));
                    }
                    break;
                case 8:
                    if (j(obj, i)) {
                        L(i2, YH2.c.i(obj, I & 1048575), c6666om0);
                    }
                    break;
                case 9:
                    if (j(obj, i)) {
                        c6666om0.V(i2, YH2.c.i(obj, I & 1048575), g(i));
                    }
                    break;
                case 10:
                    if (j(obj, i)) {
                        c6666om0.M(i2, (C1745Qu) YH2.c.i(obj, I & 1048575));
                    }
                    break;
                case 11:
                    if (j(obj, i)) {
                        c6666om0.a0(i2, YH2.c.g(obj, I & 1048575));
                    }
                    break;
                case 12:
                    if (j(obj, i)) {
                        c6666om0.O(i2, YH2.c.g(obj, I & 1048575));
                    }
                    break;
                case TYPE_UINT32_VALUE:
                    if (j(obj, i)) {
                        c6666om0.W(i2, YH2.c.g(obj, I & 1048575));
                    }
                    break;
                case TYPE_ENUM_VALUE:
                    if (j(obj, i)) {
                        c6666om0.X(i2, YH2.c.h(obj, I & 1048575));
                    }
                    break;
                case TYPE_SFIXED32_VALUE:
                    if (j(obj, i)) {
                        c6666om0.Y(i2, YH2.c.g(obj, I & 1048575));
                    }
                    break;
                case 16:
                    if (j(obj, i)) {
                        c6666om0.Z(i2, YH2.c.h(obj, I & 1048575));
                    }
                    break;
                case TYPE_SINT32_VALUE:
                    if (j(obj, i)) {
                        c6666om0.S(i2, YH2.c.i(obj, I & 1048575), g(i));
                    }
                    break;
                case TYPE_SINT64_VALUE:
                    JZ1.F(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    JZ1.J(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 20:
                    JZ1.M(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 21:
                    JZ1.U(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 22:
                    JZ1.L(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 23:
                    JZ1.I(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    JZ1.H(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 25:
                    JZ1.D(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 26:
                    JZ1.S(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0);
                    break;
                case 27:
                    JZ1.N(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, g(i));
                    break;
                case 28:
                    JZ1.E(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0);
                    break;
                case 29:
                    JZ1.T(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 30:
                    JZ1.G(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 31:
                    JZ1.O(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 32:
                    JZ1.P(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 33:
                    JZ1.Q(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 34:
                    JZ1.R(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, false);
                    break;
                case 35:
                    JZ1.F(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 36:
                    JZ1.J(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 37:
                    JZ1.M(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 38:
                    JZ1.U(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 39:
                    JZ1.L(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 40:
                    JZ1.I(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 41:
                    JZ1.H(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 42:
                    JZ1.D(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 43:
                    JZ1.T(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 44:
                    JZ1.G(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 45:
                    JZ1.O(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 46:
                    JZ1.P(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 47:
                    JZ1.Q(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 48:
                    JZ1.R(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, true);
                    break;
                case 49:
                    JZ1.K(iArr[i], (List) YH2.c.i(obj, I & 1048575), c6666om0, g(i));
                    break;
                case 50:
                    K(c6666om0, i2, YH2.c.i(obj, I & 1048575), i);
                    break;
                case 51:
                    if (l(obj, i2, i)) {
                        c6666om0.N(i2, ((Double) YH2.c.i(obj, I & 1048575)).doubleValue());
                    }
                    break;
                case 52:
                    if (l(obj, i2, i)) {
                        c6666om0.R(i2, ((Float) YH2.c.i(obj, I & 1048575)).floatValue());
                    }
                    break;
                case 53:
                    if (l(obj, i2, i)) {
                        c6666om0.U(i2, w(obj, I & 1048575));
                    }
                    break;
                case 54:
                    if (l(obj, i2, i)) {
                        c6666om0.b0(i2, w(obj, I & 1048575));
                    }
                    break;
                case 55:
                    if (l(obj, i2, i)) {
                        c6666om0.T(i2, v(obj, I & 1048575));
                    }
                    break;
                case 56:
                    if (l(obj, i2, i)) {
                        c6666om0.Q(i2, w(obj, I & 1048575));
                    }
                    break;
                case 57:
                    if (l(obj, i2, i)) {
                        c6666om0.P(i2, v(obj, I & 1048575));
                    }
                    break;
                case 58:
                    if (l(obj, i2, i)) {
                        c6666om0.L(i2, ((Boolean) YH2.c.i(obj, I & 1048575)).booleanValue());
                    }
                    break;
                case 59:
                    if (l(obj, i2, i)) {
                        L(i2, YH2.c.i(obj, I & 1048575), c6666om0);
                    }
                    break;
                case 60:
                    if (l(obj, i2, i)) {
                        c6666om0.V(i2, YH2.c.i(obj, I & 1048575), g(i));
                    }
                    break;
                case 61:
                    if (l(obj, i2, i)) {
                        c6666om0.M(i2, (C1745Qu) YH2.c.i(obj, I & 1048575));
                    }
                    break;
                case 62:
                    if (l(obj, i2, i)) {
                        c6666om0.a0(i2, v(obj, I & 1048575));
                    }
                    break;
                case 63:
                    if (l(obj, i2, i)) {
                        c6666om0.O(i2, v(obj, I & 1048575));
                    }
                    break;
                case 64:
                    if (l(obj, i2, i)) {
                        c6666om0.W(i2, v(obj, I & 1048575));
                    }
                    break;
                case 65:
                    if (l(obj, i2, i)) {
                        c6666om0.X(i2, w(obj, I & 1048575));
                    }
                    break;
                case 66:
                    if (l(obj, i2, i)) {
                        c6666om0.Y(i2, v(obj, I & 1048575));
                    }
                    break;
                case 67:
                    if (l(obj, i2, i)) {
                        c6666om0.Z(i2, w(obj, I & 1048575));
                    }
                    break;
                case 68:
                    if (l(obj, i2, i)) {
                        c6666om0.S(i2, YH2.c.i(obj, I & 1048575), g(i));
                    }
                    break;
            }
        }
        this.m.getClass();
        ((AbstractC0979Jk0) obj).unknownFields.d(c6666om0);
    }

    public final boolean c(Object obj, Object obj2, int i) {
        return j(obj, i) == j(obj2, i);
    }

    public final void d(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (YH2.c.i(obj, I(i) & 1048575) == null) {
            return;
        }
        e(i);
    }

    public final void e(int i) {
        AbstractC9355yo2.m(this.b[((i / 3) * 2) + 1]);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // defpackage.GZ1
    public final boolean equals(Object obj, Object obj2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zC = true;
            if (i >= length) {
                this.m.getClass();
                return ((AbstractC0979Jk0) obj).unknownFields.equals(((AbstractC0979Jk0) obj2).unknownFields);
            }
            int I = I(i);
            long j = I & 1048575;
            switch (H(I)) {
                case 0:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh2 = YH2.c;
                        if (Double.doubleToLongBits(xh2.e(obj, j)) != Double.doubleToLongBits(xh2.e(obj2, j))) {
                            zC = false;
                        }
                    }
                    break;
                case 1:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh3 = YH2.c;
                        if (Float.floatToIntBits(xh3.f(obj, j)) != Float.floatToIntBits(xh3.f(obj2, j))) {
                            zC = false;
                        }
                    }
                    break;
                case 2:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh4 = YH2.c;
                        if (xh4.h(obj, j) != xh4.h(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case 3:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh5 = YH2.c;
                        if (xh5.h(obj, j) != xh5.h(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case 4:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh6 = YH2.c;
                        if (xh6.g(obj, j) != xh6.g(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case 5:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh7 = YH2.c;
                        if (xh7.h(obj, j) != xh7.h(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case 6:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh8 = YH2.c;
                        if (xh8.g(obj, j) != xh8.g(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case 7:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh9 = YH2.c;
                        if (xh9.c(obj, j) != xh9.c(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case 8:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh10 = YH2.c;
                        if (!JZ1.C(xh10.i(obj, j), xh10.i(obj2, j))) {
                            zC = false;
                        }
                    }
                    break;
                case 9:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh11 = YH2.c;
                        if (!JZ1.C(xh11.i(obj, j), xh11.i(obj2, j))) {
                            zC = false;
                        }
                    }
                    break;
                case 10:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh12 = YH2.c;
                        if (!JZ1.C(xh12.i(obj, j), xh12.i(obj2, j))) {
                            zC = false;
                        }
                    }
                    break;
                case 11:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh13 = YH2.c;
                        if (xh13.g(obj, j) != xh13.g(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case 12:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh14 = YH2.c;
                        if (xh14.g(obj, j) != xh14.g(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case TYPE_UINT32_VALUE:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh15 = YH2.c;
                        if (xh15.g(obj, j) != xh15.g(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case TYPE_ENUM_VALUE:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh16 = YH2.c;
                        if (xh16.h(obj, j) != xh16.h(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case TYPE_SFIXED32_VALUE:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh17 = YH2.c;
                        if (xh17.g(obj, j) != xh17.g(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case 16:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh18 = YH2.c;
                        if (xh18.h(obj, j) != xh18.h(obj2, j)) {
                            zC = false;
                        }
                    }
                    break;
                case TYPE_SINT32_VALUE:
                    if (!c(obj, obj2, i)) {
                        zC = false;
                    } else {
                        XH2 xh19 = YH2.c;
                        if (!JZ1.C(xh19.i(obj, j), xh19.i(obj2, j))) {
                            zC = false;
                        }
                    }
                    break;
                case TYPE_SINT64_VALUE:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    XH2 xh20 = YH2.c;
                    zC = JZ1.C(xh20.i(obj, j), xh20.i(obj2, j));
                    break;
                case 50:
                    XH2 xh21 = YH2.c;
                    zC = JZ1.C(xh21.i(obj, j), xh21.i(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j2 = iArr[i + 2] & 1048575;
                    XH2 xh22 = YH2.c;
                    if (xh22.g(obj, j2) != xh22.g(obj2, j2) || !JZ1.C(xh22.i(obj, j), xh22.i(obj2, j))) {
                        zC = false;
                    }
                    break;
            }
            if (!zC) {
                return false;
            }
            i += 3;
        }
    }

    public final Object f(int i) {
        return this.b[(i / 3) * 2];
    }

    public final GZ1 g(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        GZ1 gz1 = (GZ1) objArr[i2];
        if (gz1 != null) {
            return gz1;
        }
        GZ1 gz1A = AM1.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = gz1A;
        return gz1A;
    }

    @Override // defpackage.GZ1
    public final int getSerializedSize(Object obj) {
        return this.g ? i(obj) : h(obj);
    }

    public final int h(Object obj) {
        int i;
        int iN;
        int iL;
        Unsafe unsafe = p;
        int i2 = 0;
        int iE = 0;
        int i3 = 0;
        int i4 = 1048575;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                this.m.getClass();
                return ((AbstractC0979Jk0) obj).unknownFields.b() + iE;
            }
            int I = I(i2);
            int i5 = iArr[i2];
            int iH = H(I);
            if (iH <= 17) {
                int i6 = iArr[i2 + 2];
                int i7 = i6 & 1048575;
                i = 1 << (i6 >>> 20);
                if (i7 != i4) {
                    i3 = unsafe.getInt(obj, i7);
                    i4 = i7;
                }
            } else {
                i = 0;
            }
            long j = I & 1048575;
            switch (iH) {
                case 0:
                    if ((i & i3) != 0) {
                        iN = C5748lM.n(i5);
                        iE += iN;
                    }
                    break;
                case 1:
                    if ((i & i3) != 0) {
                        iN = C5748lM.r(i5);
                        iE += iN;
                    }
                    break;
                case 2:
                    if ((i & i3) != 0) {
                        iN = C5748lM.v(i5, unsafe.getLong(obj, j));
                        iE += iN;
                    }
                    break;
                case 3:
                    if ((i & i3) != 0) {
                        iN = C5748lM.F(i5, unsafe.getLong(obj, j));
                        iE += iN;
                    }
                    break;
                case 4:
                    if ((i & i3) != 0) {
                        iN = C5748lM.t(i5, unsafe.getInt(obj, j));
                        iE += iN;
                    }
                    break;
                case 5:
                    if ((i & i3) != 0) {
                        iN = C5748lM.q(i5);
                        iE += iN;
                    }
                    break;
                case 6:
                    if ((i & i3) != 0) {
                        iN = C5748lM.p(i5);
                        iE += iN;
                    }
                    break;
                case 7:
                    if ((i & i3) != 0) {
                        iN = C5748lM.k(i5);
                        iE += iN;
                    }
                    break;
                case 8:
                    if ((i & i3) != 0) {
                        Object object = unsafe.getObject(obj, j);
                        iL = object instanceof C1745Qu ? C5748lM.l(i5, (C1745Qu) object) : C5748lM.A(i5, (String) object);
                        iE = iL + iE;
                    }
                    break;
                case 9:
                    if ((i & i3) != 0) {
                        iN = JZ1.o(i5, unsafe.getObject(obj, j), g(i2));
                        iE += iN;
                    }
                    break;
                case 10:
                    if ((i & i3) != 0) {
                        iN = C5748lM.l(i5, (C1745Qu) unsafe.getObject(obj, j));
                        iE += iN;
                    }
                    break;
                case 11:
                    if ((i & i3) != 0) {
                        iN = C5748lM.D(i5, unsafe.getInt(obj, j));
                        iE += iN;
                    }
                    break;
                case 12:
                    if ((i & i3) != 0) {
                        iN = C5748lM.o(i5, unsafe.getInt(obj, j));
                        iE += iN;
                    }
                    break;
                case TYPE_UINT32_VALUE:
                    if ((i & i3) != 0) {
                        iN = C5748lM.w(i5);
                        iE += iN;
                    }
                    break;
                case TYPE_ENUM_VALUE:
                    if ((i & i3) != 0) {
                        iN = C5748lM.x(i5);
                        iE += iN;
                    }
                    break;
                case TYPE_SFIXED32_VALUE:
                    if ((i & i3) != 0) {
                        iN = C5748lM.y(i5, unsafe.getInt(obj, j));
                        iE += iN;
                    }
                    break;
                case 16:
                    if ((i & i3) != 0) {
                        iN = C5748lM.z(i5, unsafe.getLong(obj, j));
                        iE += iN;
                    }
                    break;
                case TYPE_SINT32_VALUE:
                    if ((i & i3) != 0) {
                        iN = C5748lM.s(i5, (AbstractC4580h0) unsafe.getObject(obj, j), g(i2));
                        iE += iN;
                    }
                    break;
                case TYPE_SINT64_VALUE:
                    iN = JZ1.h(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    iN = JZ1.f(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 20:
                    iN = JZ1.m(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 21:
                    iN = JZ1.x(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 22:
                    iN = JZ1.k(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 23:
                    iN = JZ1.h(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    iN = JZ1.f(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 25:
                    iN = JZ1.a(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 26:
                    iN = JZ1.u(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 27:
                    iN = JZ1.p(i5, (List) unsafe.getObject(obj, j), g(i2));
                    iE += iN;
                    break;
                case 28:
                    iN = JZ1.c(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 29:
                    iN = JZ1.v(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 30:
                    iN = JZ1.d(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 31:
                    iN = JZ1.f(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 32:
                    iN = JZ1.h(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 33:
                    iN = JZ1.q(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 34:
                    iN = JZ1.s(i5, (List) unsafe.getObject(obj, j));
                    iE += iN;
                    break;
                case 35:
                    int i8 = JZ1.i((List) unsafe.getObject(obj, j));
                    if (i8 > 0) {
                        iE = AbstractC7896tN0.e(i8, C5748lM.C(i5), i8, iE);
                    }
                    break;
                case 36:
                    int iG = JZ1.g((List) unsafe.getObject(obj, j));
                    if (iG > 0) {
                        iE = AbstractC7896tN0.e(iG, C5748lM.C(i5), iG, iE);
                    }
                    break;
                case 37:
                    int iN2 = JZ1.n((List) unsafe.getObject(obj, j));
                    if (iN2 > 0) {
                        iE = AbstractC7896tN0.e(iN2, C5748lM.C(i5), iN2, iE);
                    }
                    break;
                case 38:
                    int iY = JZ1.y((List) unsafe.getObject(obj, j));
                    if (iY > 0) {
                        iE = AbstractC7896tN0.e(iY, C5748lM.C(i5), iY, iE);
                    }
                    break;
                case 39:
                    int iL2 = JZ1.l((List) unsafe.getObject(obj, j));
                    if (iL2 > 0) {
                        iE = AbstractC7896tN0.e(iL2, C5748lM.C(i5), iL2, iE);
                    }
                    break;
                case 40:
                    int i9 = JZ1.i((List) unsafe.getObject(obj, j));
                    if (i9 > 0) {
                        iE = AbstractC7896tN0.e(i9, C5748lM.C(i5), i9, iE);
                    }
                    break;
                case 41:
                    int iG2 = JZ1.g((List) unsafe.getObject(obj, j));
                    if (iG2 > 0) {
                        iE = AbstractC7896tN0.e(iG2, C5748lM.C(i5), iG2, iE);
                    }
                    break;
                case 42:
                    int iB = JZ1.b((List) unsafe.getObject(obj, j));
                    if (iB > 0) {
                        iE = AbstractC7896tN0.e(iB, C5748lM.C(i5), iB, iE);
                    }
                    break;
                case 43:
                    int iW = JZ1.w((List) unsafe.getObject(obj, j));
                    if (iW > 0) {
                        iE = AbstractC7896tN0.e(iW, C5748lM.C(i5), iW, iE);
                    }
                    break;
                case 44:
                    int iE2 = JZ1.e((List) unsafe.getObject(obj, j));
                    if (iE2 > 0) {
                        iE = AbstractC7896tN0.e(iE2, C5748lM.C(i5), iE2, iE);
                    }
                    break;
                case 45:
                    int iG3 = JZ1.g((List) unsafe.getObject(obj, j));
                    if (iG3 > 0) {
                        iE = AbstractC7896tN0.e(iG3, C5748lM.C(i5), iG3, iE);
                    }
                    break;
                case 46:
                    int i10 = JZ1.i((List) unsafe.getObject(obj, j));
                    if (i10 > 0) {
                        iE = AbstractC7896tN0.e(i10, C5748lM.C(i5), i10, iE);
                    }
                    break;
                case 47:
                    int iR = JZ1.r((List) unsafe.getObject(obj, j));
                    if (iR > 0) {
                        iE = AbstractC7896tN0.e(iR, C5748lM.C(i5), iR, iE);
                    }
                    break;
                case 48:
                    int iT = JZ1.t((List) unsafe.getObject(obj, j));
                    if (iT > 0) {
                        iE = AbstractC7896tN0.e(iT, C5748lM.C(i5), iT, iE);
                    }
                    break;
                case 49:
                    iN = JZ1.j(i5, (List) unsafe.getObject(obj, j), g(i2));
                    iE += iN;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    Object objF = f(i2);
                    this.n.getClass();
                    iN = MU0.a(i5, object2, objF);
                    iE += iN;
                    break;
                case 51:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.n(i5);
                        iE += iN;
                    }
                    break;
                case 52:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.r(i5);
                        iE += iN;
                    }
                    break;
                case 53:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.v(i5, w(obj, j));
                        iE += iN;
                    }
                    break;
                case 54:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.F(i5, w(obj, j));
                        iE += iN;
                    }
                    break;
                case 55:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.t(i5, v(obj, j));
                        iE += iN;
                    }
                    break;
                case 56:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.q(i5);
                        iE += iN;
                    }
                    break;
                case 57:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.p(i5);
                        iE += iN;
                    }
                    break;
                case 58:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.k(i5);
                        iE += iN;
                    }
                    break;
                case 59:
                    if (l(obj, i5, i2)) {
                        Object object3 = unsafe.getObject(obj, j);
                        iL = object3 instanceof C1745Qu ? C5748lM.l(i5, (C1745Qu) object3) : C5748lM.A(i5, (String) object3);
                        iE = iL + iE;
                    }
                    break;
                case 60:
                    if (l(obj, i5, i2)) {
                        iN = JZ1.o(i5, unsafe.getObject(obj, j), g(i2));
                        iE += iN;
                    }
                    break;
                case 61:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.l(i5, (C1745Qu) unsafe.getObject(obj, j));
                        iE += iN;
                    }
                    break;
                case 62:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.D(i5, v(obj, j));
                        iE += iN;
                    }
                    break;
                case 63:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.o(i5, v(obj, j));
                        iE += iN;
                    }
                    break;
                case 64:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.w(i5);
                        iE += iN;
                    }
                    break;
                case 65:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.x(i5);
                        iE += iN;
                    }
                    break;
                case 66:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.y(i5, v(obj, j));
                        iE += iN;
                    }
                    break;
                case 67:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.z(i5, w(obj, j));
                        iE += iN;
                    }
                    break;
                case 68:
                    if (l(obj, i5, i2)) {
                        iN = C5748lM.s(i5, (AbstractC4580h0) unsafe.getObject(obj, j), g(i2));
                        iE += iN;
                    }
                    break;
            }
            i2 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
  0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.GZ1
    public final int hashCode(Object obj) {
        int i;
        int iB;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int I = I(i4);
            int i5 = iArr[i4];
            long j = 1048575 & I;
            int i6 = 1237;
            int iHashCode = 37;
            switch (H(I)) {
                case 0:
                    i = i3 * 53;
                    iB = AbstractC7049qC0.b(Double.doubleToLongBits(YH2.c.e(obj, j)));
                    i3 = iB + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iB = Float.floatToIntBits(YH2.c.f(obj, j));
                    i3 = iB + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iB = AbstractC7049qC0.b(YH2.c.h(obj, j));
                    i3 = iB + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iB = AbstractC7049qC0.b(YH2.c.h(obj, j));
                    i3 = iB + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iB = YH2.c.g(obj, j);
                    i3 = iB + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iB = AbstractC7049qC0.b(YH2.c.h(obj, j));
                    i3 = iB + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iB = YH2.c.g(obj, j);
                    i3 = iB + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zC = YH2.c.c(obj, j);
                    Charset charset = AbstractC7049qC0.a;
                    if (zC) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iB = ((String) YH2.c.i(obj, j)).hashCode();
                    i3 = iB + i;
                    break;
                case 9:
                    Object objI = YH2.c.i(obj, j);
                    if (objI != null) {
                        iHashCode = objI.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iB = YH2.c.i(obj, j).hashCode();
                    i3 = iB + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iB = YH2.c.g(obj, j);
                    i3 = iB + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iB = YH2.c.g(obj, j);
                    i3 = iB + i;
                    break;
                case TYPE_UINT32_VALUE:
                    i = i3 * 53;
                    iB = YH2.c.g(obj, j);
                    i3 = iB + i;
                    break;
                case TYPE_ENUM_VALUE:
                    i = i3 * 53;
                    iB = AbstractC7049qC0.b(YH2.c.h(obj, j));
                    i3 = iB + i;
                    break;
                case TYPE_SFIXED32_VALUE:
                    i = i3 * 53;
                    iB = YH2.c.g(obj, j);
                    i3 = iB + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iB = AbstractC7049qC0.b(YH2.c.h(obj, j));
                    i3 = iB + i;
                    break;
                case TYPE_SINT32_VALUE:
                    Object objI2 = YH2.c.i(obj, j);
                    if (objI2 != null) {
                        iHashCode = objI2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case TYPE_SINT64_VALUE:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i3 * 53;
                    iB = YH2.c.i(obj, j).hashCode();
                    i3 = iB + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iB = YH2.c.i(obj, j).hashCode();
                    i3 = iB + i;
                    break;
                case 51:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = AbstractC7049qC0.b(Double.doubleToLongBits(((Double) YH2.c.i(obj, j)).doubleValue()));
                        i3 = iB + i;
                    }
                    break;
                case 52:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = Float.floatToIntBits(((Float) YH2.c.i(obj, j)).floatValue());
                        i3 = iB + i;
                    }
                    break;
                case 53:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = AbstractC7049qC0.b(w(obj, j));
                        i3 = iB + i;
                    }
                    break;
                case 54:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = AbstractC7049qC0.b(w(obj, j));
                        i3 = iB + i;
                    }
                    break;
                case 55:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = v(obj, j);
                        i3 = iB + i;
                    }
                    break;
                case 56:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = AbstractC7049qC0.b(w(obj, j));
                        i3 = iB + i;
                    }
                    break;
                case 57:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = v(obj, j);
                        i3 = iB + i;
                    }
                    break;
                case 58:
                    if (l(obj, i5, i4)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) YH2.c.i(obj, j)).booleanValue();
                        Charset charset2 = AbstractC7049qC0.a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = ((String) YH2.c.i(obj, j)).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 60:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = YH2.c.i(obj, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 61:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = YH2.c.i(obj, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 62:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = v(obj, j);
                        i3 = iB + i;
                    }
                    break;
                case 63:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = v(obj, j);
                        i3 = iB + i;
                    }
                    break;
                case 64:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = v(obj, j);
                        i3 = iB + i;
                    }
                    break;
                case 65:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = AbstractC7049qC0.b(w(obj, j));
                        i3 = iB + i;
                    }
                    break;
                case 66:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = v(obj, j);
                        i3 = iB + i;
                    }
                    break;
                case 67:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = AbstractC7049qC0.b(w(obj, j));
                        i3 = iB + i;
                    }
                    break;
                case 68:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        iB = YH2.c.i(obj, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
            }
        }
        this.m.getClass();
        return ((AbstractC0979Jk0) obj).unknownFields.hashCode() + (i3 * 53);
    }

    public final int i(Object obj) {
        int iN;
        Unsafe unsafe = p;
        int i = 0;
        int iE = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.m.getClass();
                return ((AbstractC0979Jk0) obj).unknownFields.b() + iE;
            }
            int I = I(i);
            int iH = H(I);
            int i2 = iArr[i];
            long j = I & 1048575;
            if (iH >= EnumC9566zc0.P.a() && iH <= EnumC9566zc0.Q.a()) {
                int i3 = iArr[i + 2];
            }
            switch (iH) {
                case 0:
                    if (j(obj, i)) {
                        iN = C5748lM.n(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 1:
                    if (j(obj, i)) {
                        iN = C5748lM.r(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 2:
                    if (j(obj, i)) {
                        iN = C5748lM.v(i2, YH2.k(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 3:
                    if (j(obj, i)) {
                        iN = C5748lM.F(i2, YH2.k(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 4:
                    if (j(obj, i)) {
                        iN = C5748lM.t(i2, YH2.j(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 5:
                    if (j(obj, i)) {
                        iN = C5748lM.q(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 6:
                    if (j(obj, i)) {
                        iN = C5748lM.p(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 7:
                    if (j(obj, i)) {
                        iN = C5748lM.k(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 8:
                    if (j(obj, i)) {
                        Object objL = YH2.l(obj, j);
                        iN = !(objL instanceof C1745Qu) ? C5748lM.A(i2, (String) objL) : C5748lM.l(i2, (C1745Qu) objL);
                        break;
                    }
                    i += 3;
                    break;
                case 9:
                    if (j(obj, i)) {
                        iN = JZ1.o(i2, YH2.l(obj, j), g(i));
                        break;
                    }
                    i += 3;
                    break;
                case 10:
                    if (j(obj, i)) {
                        iN = C5748lM.l(i2, (C1745Qu) YH2.l(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 11:
                    if (j(obj, i)) {
                        iN = C5748lM.D(i2, YH2.j(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 12:
                    if (j(obj, i)) {
                        iN = C5748lM.o(i2, YH2.j(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case TYPE_UINT32_VALUE:
                    if (j(obj, i)) {
                        iN = C5748lM.w(i2);
                        break;
                    }
                    i += 3;
                    break;
                case TYPE_ENUM_VALUE:
                    if (j(obj, i)) {
                        iN = C5748lM.x(i2);
                        break;
                    }
                    i += 3;
                    break;
                case TYPE_SFIXED32_VALUE:
                    if (j(obj, i)) {
                        iN = C5748lM.y(i2, YH2.j(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 16:
                    if (j(obj, i)) {
                        iN = C5748lM.z(i2, YH2.k(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case TYPE_SINT32_VALUE:
                    if (j(obj, i)) {
                        iN = C5748lM.s(i2, (AbstractC4580h0) YH2.l(obj, j), g(i));
                        break;
                    }
                    i += 3;
                    break;
                case TYPE_SINT64_VALUE:
                    iN = JZ1.h(i2, m(obj, j));
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    iN = JZ1.f(i2, m(obj, j));
                    break;
                case 20:
                    iN = JZ1.m(i2, m(obj, j));
                    break;
                case 21:
                    iN = JZ1.x(i2, m(obj, j));
                    break;
                case 22:
                    iN = JZ1.k(i2, m(obj, j));
                    break;
                case 23:
                    iN = JZ1.h(i2, m(obj, j));
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    iN = JZ1.f(i2, m(obj, j));
                    break;
                case 25:
                    iN = JZ1.a(i2, m(obj, j));
                    break;
                case 26:
                    iN = JZ1.u(i2, m(obj, j));
                    break;
                case 27:
                    iN = JZ1.p(i2, m(obj, j), g(i));
                    break;
                case 28:
                    iN = JZ1.c(i2, m(obj, j));
                    break;
                case 29:
                    iN = JZ1.v(i2, m(obj, j));
                    break;
                case 30:
                    iN = JZ1.d(i2, m(obj, j));
                    break;
                case 31:
                    iN = JZ1.f(i2, m(obj, j));
                    break;
                case 32:
                    iN = JZ1.h(i2, m(obj, j));
                    break;
                case 33:
                    iN = JZ1.q(i2, m(obj, j));
                    break;
                case 34:
                    iN = JZ1.s(i2, m(obj, j));
                    break;
                case 35:
                    int i4 = JZ1.i((List) unsafe.getObject(obj, j));
                    if (i4 > 0) {
                        iE = AbstractC7896tN0.e(i4, C5748lM.C(i2), i4, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 36:
                    int iG = JZ1.g((List) unsafe.getObject(obj, j));
                    if (iG > 0) {
                        iE = AbstractC7896tN0.e(iG, C5748lM.C(i2), iG, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 37:
                    int iN2 = JZ1.n((List) unsafe.getObject(obj, j));
                    if (iN2 > 0) {
                        iE = AbstractC7896tN0.e(iN2, C5748lM.C(i2), iN2, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 38:
                    int iY = JZ1.y((List) unsafe.getObject(obj, j));
                    if (iY > 0) {
                        iE = AbstractC7896tN0.e(iY, C5748lM.C(i2), iY, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 39:
                    int iL = JZ1.l((List) unsafe.getObject(obj, j));
                    if (iL > 0) {
                        iE = AbstractC7896tN0.e(iL, C5748lM.C(i2), iL, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 40:
                    int i5 = JZ1.i((List) unsafe.getObject(obj, j));
                    if (i5 > 0) {
                        iE = AbstractC7896tN0.e(i5, C5748lM.C(i2), i5, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 41:
                    int iG2 = JZ1.g((List) unsafe.getObject(obj, j));
                    if (iG2 > 0) {
                        iE = AbstractC7896tN0.e(iG2, C5748lM.C(i2), iG2, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 42:
                    int iB = JZ1.b((List) unsafe.getObject(obj, j));
                    if (iB > 0) {
                        iE = AbstractC7896tN0.e(iB, C5748lM.C(i2), iB, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 43:
                    int iW = JZ1.w((List) unsafe.getObject(obj, j));
                    if (iW > 0) {
                        iE = AbstractC7896tN0.e(iW, C5748lM.C(i2), iW, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 44:
                    int iE2 = JZ1.e((List) unsafe.getObject(obj, j));
                    if (iE2 > 0) {
                        iE = AbstractC7896tN0.e(iE2, C5748lM.C(i2), iE2, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 45:
                    int iG3 = JZ1.g((List) unsafe.getObject(obj, j));
                    if (iG3 > 0) {
                        iE = AbstractC7896tN0.e(iG3, C5748lM.C(i2), iG3, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 46:
                    int i6 = JZ1.i((List) unsafe.getObject(obj, j));
                    if (i6 > 0) {
                        iE = AbstractC7896tN0.e(i6, C5748lM.C(i2), i6, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 47:
                    int iR = JZ1.r((List) unsafe.getObject(obj, j));
                    if (iR > 0) {
                        iE = AbstractC7896tN0.e(iR, C5748lM.C(i2), iR, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 48:
                    int iT = JZ1.t((List) unsafe.getObject(obj, j));
                    if (iT > 0) {
                        iE = AbstractC7896tN0.e(iT, C5748lM.C(i2), iT, iE);
                    } else {
                        continue;
                    }
                    i += 3;
                    break;
                case 49:
                    iN = JZ1.j(i2, m(obj, j), g(i));
                    break;
                case 50:
                    Object objL2 = YH2.l(obj, j);
                    Object objF = f(i);
                    this.n.getClass();
                    iN = MU0.a(i2, objL2, objF);
                    break;
                case 51:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.n(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 52:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.r(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 53:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.v(i2, w(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 54:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.F(i2, w(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 55:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.t(i2, v(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 56:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.q(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 57:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.p(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 58:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.k(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 59:
                    if (l(obj, i2, i)) {
                        Object objL3 = YH2.l(obj, j);
                        iN = !(objL3 instanceof C1745Qu) ? C5748lM.A(i2, (String) objL3) : C5748lM.l(i2, (C1745Qu) objL3);
                        break;
                    }
                    i += 3;
                    break;
                case 60:
                    if (l(obj, i2, i)) {
                        iN = JZ1.o(i2, YH2.l(obj, j), g(i));
                        break;
                    }
                    i += 3;
                    break;
                case 61:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.l(i2, (C1745Qu) YH2.l(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 62:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.D(i2, v(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 63:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.o(i2, v(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 64:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.w(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 65:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.x(i2);
                        break;
                    }
                    i += 3;
                    break;
                case 66:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.y(i2, v(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 67:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.z(i2, w(obj, j));
                        break;
                    }
                    i += 3;
                    break;
                case 68:
                    if (l(obj, i2, i)) {
                        iN = C5748lM.s(i2, (AbstractC4580h0) YH2.l(obj, j), g(i));
                        break;
                    }
                    i += 3;
                    break;
                default:
                    continue;
                    i += 3;
                    break;
            }
            iE = iN + iE;
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fa A[LOOP:2: B:59:0x00e9->B:64:0x00fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x011f A[SYNTHETIC] */
    @Override // defpackage.GZ1
    public final boolean isInitialized(Object obj) {
        List list;
        GZ1 gz1G;
        int i;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean zJ = true;
            if (i3 >= this.i) {
                return true;
            }
            int i5 = this.h[i3];
            int[] iArr = this.a;
            int i6 = iArr[i5];
            int I = I(i5);
            int i7 = iArr[i5 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i2) {
                if (i8 != 1048575) {
                    i4 = p.getInt(obj, i8);
                }
                i2 = i8;
            }
            if ((268435456 & I) != 0) {
                if (!(i2 == 1048575 ? j(obj, i5) : (i4 & i9) != 0)) {
                    return false;
                }
            }
            int iH = H(I);
            if (iH == 9 || iH == 17) {
                if (i2 == 1048575) {
                    zJ = j(obj, i5);
                } else if ((i9 & i4) == 0) {
                    zJ = false;
                }
                if (zJ) {
                    if (!g(i5).isInitialized(YH2.c.i(obj, I & 1048575))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iH == 27) {
                list = (List) YH2.c.i(obj, I & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    gz1G = g(i5);
                    for (i = 0; i < list.size(); i++) {
                        if (!gz1G.isInitialized(list.get(i))) {
                            return false;
                        }
                    }
                }
            } else if (iH == 60 || iH == 68) {
                if (l(obj, i6, i5)) {
                    if (!g(i5).isInitialized(YH2.c.i(obj, I & 1048575))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iH == 49) {
                list = (List) YH2.c.i(obj, I & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    gz1G = g(i5);
                    while (i < list.size()) {
                        if (!gz1G.isInitialized(list.get(i))) {
                            return false;
                        }
                    }
                }
            } else if (iH != 50) {
                continue;
            } else {
                Object objI = YH2.c.i(obj, I & 1048575);
                this.n.getClass();
                LU0 lu0 = (LU0) objI;
                if (!lu0.isEmpty() && ((KV2) ((KU0) f(i5)).a.R).O == LV2.MESSAGE) {
                    GZ1 gz1A = null;
                    for (Object obj2 : lu0.values()) {
                        if (gz1A == null) {
                            gz1A = AM1.c.a(obj2.getClass());
                        }
                        if (!gz1A.isInitialized(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i3++;
        }
    }

    public final boolean j(Object obj, int i) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return (YH2.c.g(obj, j) & (1 << (i2 >>> 20))) != 0;
        }
        int I = I(i);
        long j2 = I & 1048575;
        switch (H(I)) {
            case 0:
                return Double.doubleToRawLongBits(YH2.c.e(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(YH2.c.f(obj, j2)) != 0;
            case 2:
                return YH2.c.h(obj, j2) != 0;
            case 3:
                return YH2.c.h(obj, j2) != 0;
            case 4:
                return YH2.c.g(obj, j2) != 0;
            case 5:
                return YH2.c.h(obj, j2) != 0;
            case 6:
                return YH2.c.g(obj, j2) != 0;
            case 7:
                return YH2.c.c(obj, j2);
            case 8:
                Object objI = YH2.c.i(obj, j2);
                if (objI instanceof String) {
                    return !((String) objI).isEmpty();
                }
                if (objI instanceof C1745Qu) {
                    return !C1745Qu.Q.equals(objI);
                }
                throw new IllegalArgumentException();
            case 9:
                return YH2.c.i(obj, j2) != null;
            case 10:
                return !C1745Qu.Q.equals(YH2.c.i(obj, j2));
            case 11:
                return YH2.c.g(obj, j2) != 0;
            case 12:
                return YH2.c.g(obj, j2) != 0;
            case TYPE_UINT32_VALUE:
                return YH2.c.g(obj, j2) != 0;
            case TYPE_ENUM_VALUE:
                return YH2.c.h(obj, j2) != 0;
            case TYPE_SFIXED32_VALUE:
                return YH2.c.g(obj, j2) != 0;
            case 16:
                return YH2.c.h(obj, j2) != 0;
            case TYPE_SINT32_VALUE:
                return YH2.c.i(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean l(Object obj, int i, int i2) {
        return YH2.c.g(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d A[SYNTHETIC] */
    @Override // defpackage.GZ1
    public final void makeImmutable(Object obj) {
        if (k(obj)) {
            if (obj instanceof AbstractC0979Jk0) {
                AbstractC0979Jk0 abstractC0979Jk0 = (AbstractC0979Jk0) obj;
                abstractC0979Jk0.e();
                abstractC0979Jk0.d();
                abstractC0979Jk0.k();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int I = I(i);
                long j = 1048575 & I;
                int iH = H(I);
                if (iH != 9) {
                    if (iH != 60 && iH != 68) {
                        switch (iH) {
                            case TYPE_SINT32_VALUE:
                                if (j(obj, i)) {
                                    g(i).makeImmutable(p.getObject(obj, j));
                                }
                                break;
                            case TYPE_SINT64_VALUE:
                            case Base64.Encoder.LINE_GROUPS /* 19 */:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.l.a(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = p;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.n.getClass();
                                    MU0.c(object);
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (l(obj, iArr[i], i)) {
                        g(i).makeImmutable(p.getObject(obj, j));
                    }
                } else if (j(obj, i)) {
                    g(i).makeImmutable(p.getObject(obj, j));
                }
            }
            this.m.getClass();
            WG2.b(obj);
        }
    }

    @Override // defpackage.GZ1
    public final void mergeFrom(Object obj, Object obj2) {
        if (!k(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                JZ1.B(this.m, obj, obj2);
                return;
            }
            int I = I(i);
            long j = 1048575 & I;
            int i2 = iArr[i];
            switch (H(I)) {
                case 0:
                    if (j(obj2, i)) {
                        XH2 xh2 = YH2.c;
                        xh2.m(obj, j, xh2.e(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 1:
                    if (j(obj2, i)) {
                        XH2 xh3 = YH2.c;
                        xh3.n(obj, j, xh3.f(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 2:
                    if (j(obj2, i)) {
                        YH2.r(obj, j, YH2.c.h(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 3:
                    if (j(obj2, i)) {
                        YH2.r(obj, j, YH2.c.h(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 4:
                    if (j(obj2, i)) {
                        YH2.q(obj, j, YH2.c.g(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 5:
                    if (j(obj2, i)) {
                        YH2.r(obj, j, YH2.c.h(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 6:
                    if (j(obj2, i)) {
                        YH2.q(obj, j, YH2.c.g(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 7:
                    if (j(obj2, i)) {
                        XH2 xh4 = YH2.c;
                        xh4.k(obj, j, xh4.c(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 8:
                    if (j(obj2, i)) {
                        YH2.s(obj, j, YH2.c.i(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 9:
                    o(obj, obj2, i);
                    break;
                case 10:
                    if (j(obj2, i)) {
                        YH2.s(obj, j, YH2.c.i(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 11:
                    if (j(obj2, i)) {
                        YH2.q(obj, j, YH2.c.g(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 12:
                    if (j(obj2, i)) {
                        YH2.q(obj, j, YH2.c.g(obj2, j));
                        D(obj, i);
                    }
                    break;
                case TYPE_UINT32_VALUE:
                    if (j(obj2, i)) {
                        YH2.q(obj, j, YH2.c.g(obj2, j));
                        D(obj, i);
                    }
                    break;
                case TYPE_ENUM_VALUE:
                    if (j(obj2, i)) {
                        YH2.r(obj, j, YH2.c.h(obj2, j));
                        D(obj, i);
                    }
                    break;
                case TYPE_SFIXED32_VALUE:
                    if (j(obj2, i)) {
                        YH2.q(obj, j, YH2.c.g(obj2, j));
                        D(obj, i);
                    }
                    break;
                case 16:
                    if (j(obj2, i)) {
                        YH2.r(obj, j, YH2.c.h(obj2, j));
                        D(obj, i);
                    }
                    break;
                case TYPE_SINT32_VALUE:
                    o(obj, obj2, i);
                    break;
                case TYPE_SINT64_VALUE:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.l.b(obj, obj2, j);
                    break;
                case 50:
                    Class cls = JZ1.a;
                    XH2 xh5 = YH2.c;
                    Object objI = xh5.i(obj, j);
                    Object objI2 = xh5.i(obj2, j);
                    this.n.getClass();
                    YH2.s(obj, j, MU0.b(objI, objI2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (l(obj2, i2, i)) {
                        YH2.s(obj, j, YH2.c.i(obj2, j));
                        E(obj, i2, i);
                    }
                    break;
                case 60:
                    p(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (l(obj2, i2, i)) {
                        YH2.s(obj, j, YH2.c.i(obj2, j));
                        E(obj, i2, i);
                    }
                    break;
                case 68:
                    p(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    public final void n(Object obj, int i, Object obj2, R80 r80, C1961Sw c1961Sw) throws C8928xD0 {
        long jI = I(i) & 1048575;
        Object objI = YH2.c.i(obj, jI);
        MU0 mu0 = this.n;
        if (objI == null) {
            mu0.getClass();
            objI = LU0.P.b();
            YH2.s(obj, jI, objI);
        } else {
            mu0.getClass();
            if (!((LU0) objI).O) {
                LU0 lu0B = LU0.P.b();
                MU0.b(lu0B, objI);
                YH2.s(obj, jI, lu0B);
                objI = lu0B;
            }
        }
        mu0.getClass();
        LU0 lu0 = (LU0) objI;
        C6956pr2 c6956pr2 = ((KU0) obj2).a;
        c1961Sw.F(2);
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) c1961Sw.e;
        int i2 = abstractC5212jM.i(abstractC5212jM.z());
        Object objR = c6956pr2.Q;
        Object obj3 = c6956pr2.S;
        Object objR2 = obj3;
        while (true) {
            try {
                int iD = c1961Sw.d();
                if (iD == Integer.MAX_VALUE || abstractC5212jM.f()) {
                    break;
                }
                if (iD == 1) {
                    objR = c1961Sw.r((KV2) c6956pr2.P, null, null);
                } else if (iD != 2) {
                    try {
                        if (!c1961Sw.G()) {
                            throw new C9196yD0("Unable to parse map entry.");
                        }
                    } catch (C8928xD0 unused) {
                        if (!c1961Sw.G()) {
                            throw new C9196yD0("Unable to parse map entry.");
                        }
                    }
                } else {
                    objR2 = c1961Sw.r((KV2) c6956pr2.R, obj3.getClass(), r80);
                }
            } catch (Throwable th) {
                abstractC5212jM.h(i2);
                throw th;
            }
        }
        lu0.put(objR, objR2);
        abstractC5212jM.h(i2);
    }

    @Override // defpackage.GZ1
    public final AbstractC0979Jk0 newInstance() {
        this.k.getClass();
        return ((AbstractC0979Jk0) this.e).l();
    }

    public final void o(Object obj, Object obj2, int i) {
        if (j(obj2, i)) {
            long jI = I(i) & 1048575;
            Unsafe unsafe = p;
            Object object = unsafe.getObject(obj2, jI);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
            }
            GZ1 gz1G = g(i);
            if (!j(obj, i)) {
                if (k(object)) {
                    AbstractC0979Jk0 abstractC0979Jk0NewInstance = gz1G.newInstance();
                    gz1G.mergeFrom(abstractC0979Jk0NewInstance, object);
                    unsafe.putObject(obj, jI, abstractC0979Jk0NewInstance);
                } else {
                    unsafe.putObject(obj, jI, object);
                }
                D(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jI);
            if (!k(object2)) {
                AbstractC0979Jk0 abstractC0979Jk0NewInstance2 = gz1G.newInstance();
                gz1G.mergeFrom(abstractC0979Jk0NewInstance2, object2);
                unsafe.putObject(obj, jI, abstractC0979Jk0NewInstance2);
                object2 = abstractC0979Jk0NewInstance2;
            }
            gz1G.mergeFrom(object2, object);
        }
    }

    public final void p(Object obj, Object obj2, int i) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (l(obj2, i2, i)) {
            long jI = I(i) & 1048575;
            Unsafe unsafe = p;
            Object object = unsafe.getObject(obj2, jI);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            GZ1 gz1G = g(i);
            if (!l(obj, i2, i)) {
                if (k(object)) {
                    AbstractC0979Jk0 abstractC0979Jk0NewInstance = gz1G.newInstance();
                    gz1G.mergeFrom(abstractC0979Jk0NewInstance, object);
                    unsafe.putObject(obj, jI, abstractC0979Jk0NewInstance);
                } else {
                    unsafe.putObject(obj, jI, object);
                }
                E(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jI);
            if (!k(object2)) {
                AbstractC0979Jk0 abstractC0979Jk0NewInstance2 = gz1G.newInstance();
                gz1G.mergeFrom(abstractC0979Jk0NewInstance2, object2);
                unsafe.putObject(obj, jI, abstractC0979Jk0NewInstance2);
                object2 = abstractC0979Jk0NewInstance2;
            }
            gz1G.mergeFrom(object2, object);
        }
    }

    public final Object q(Object obj, int i) {
        GZ1 gz1G = g(i);
        long jI = I(i) & 1048575;
        if (!j(obj, i)) {
            return gz1G.newInstance();
        }
        Object object = p.getObject(obj, jI);
        if (k(object)) {
            return object;
        }
        AbstractC0979Jk0 abstractC0979Jk0NewInstance = gz1G.newInstance();
        if (object != null) {
            gz1G.mergeFrom(abstractC0979Jk0NewInstance, object);
        }
        return abstractC0979Jk0NewInstance;
    }

    public final Object r(Object obj, int i, int i2) {
        GZ1 gz1G = g(i2);
        if (!l(obj, i, i2)) {
            return gz1G.newInstance();
        }
        Object object = p.getObject(obj, I(i2) & 1048575);
        if (k(object)) {
            return object;
        }
        AbstractC0979Jk0 abstractC0979Jk0NewInstance = gz1G.newInstance();
        if (object != null) {
            gz1G.mergeFrom(abstractC0979Jk0NewInstance, object);
        }
        return abstractC0979Jk0NewInstance;
    }

    public final int x(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final void y(Object obj, long j, C1961Sw c1961Sw, GZ1 gz1, R80 r80) throws C8928xD0 {
        int iY;
        List listC = this.l.c(obj, j);
        int i = c1961Sw.b;
        if ((i & 7) != 3) {
            throw C9196yD0.b();
        }
        do {
            AbstractC0979Jk0 abstractC0979Jk0NewInstance = gz1.newInstance();
            c1961Sw.h(abstractC0979Jk0NewInstance, gz1, r80);
            gz1.makeImmutable(abstractC0979Jk0NewInstance);
            listC.add(abstractC0979Jk0NewInstance);
            AbstractC5212jM abstractC5212jM = (AbstractC5212jM) c1961Sw.e;
            if (abstractC5212jM.f() || c1961Sw.d != 0) {
                return;
            } else {
                iY = abstractC5212jM.y();
            }
        } while (iY == i);
        c1961Sw.d = iY;
    }

    public final void z(Object obj, int i, C1961Sw c1961Sw, GZ1 gz1, R80 r80) throws C9196yD0 {
        int iY;
        List listC = this.l.c(obj, i & 1048575);
        int i2 = c1961Sw.b;
        if ((i2 & 7) != 2) {
            throw C9196yD0.b();
        }
        do {
            AbstractC0979Jk0 abstractC0979Jk0NewInstance = gz1.newInstance();
            c1961Sw.i(abstractC0979Jk0NewInstance, gz1, r80);
            gz1.makeImmutable(abstractC0979Jk0NewInstance);
            listC.add(abstractC0979Jk0NewInstance);
            AbstractC5212jM abstractC5212jM = (AbstractC5212jM) c1961Sw.e;
            if (abstractC5212jM.f() || c1961Sw.d != 0) {
                return;
            } else {
                iY = abstractC5212jM.y();
            }
        } while (iY == i2);
        c1961Sw.d = iY;
    }
}
