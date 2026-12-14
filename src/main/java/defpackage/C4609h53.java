package defpackage;

import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: h53, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4609h53 implements T53 {
    public static final int[] l = new int[0];
    public static final Unsafe m = S63.j();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final AbstractC7539s23 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final C7191qj1 j;
    public final C0675Gm0 k;

    public C4609h53(int[] iArr, Object[] objArr, int i, int i2, AbstractC7539s23 abstractC7539s23, int[] iArr2, int i3, int i4, C7191qj1 c7191qj1, C0675Gm0 c0675Gm0) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        boolean z = false;
        if (c0675Gm0 != null && (abstractC7539s23 instanceof P33)) {
            z = true;
        }
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = c7191qj1;
        this.k = c0675Gm0;
        this.e = abstractC7539s23;
    }

    public static long A(long j, Object obj) {
        return ((Long) S63.i(j, obj)).longValue();
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbN = AbstractC0094Ax.n("Field ", str, " for ", name, " not found. Known fields are ");
            sbN.append(string);
            throw new RuntimeException(sbN.toString());
        }
    }

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof W33) {
            return ((W33) obj).k();
        }
        return true;
    }

    public static B63 u(Object obj) {
        W33 w33 = (W33) obj;
        B63 b63 = w33.zzc;
        if (b63 != B63.f) {
            return b63;
        }
        B63 b63B = B63.b();
        w33.zzc = b63B;
        return b63B;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0265  */
    /* JADX WARN: Code duplicated, block: B:127:0x026a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0280  */
    /* JADX WARN: Code duplicated, block: B:131:0x0283  */
    public static C4609h53 v(C8626w53 c8626w53, C7191qj1 c7191qj1, C0675Gm0 c0675Gm0) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int iObjectFieldOffset;
        int i17;
        int i18;
        int iObjectFieldOffset2;
        Field fieldF;
        int i19;
        char cCharAt9;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Object obj;
        Field fieldF2;
        int i25;
        Object obj2;
        Field fieldF3;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        if (!(c8626w53 instanceof C8626w53)) {
            AbstractC9355yo2.m(c8626w53);
            throw null;
        }
        String strC = c8626w53.c();
        int length = strC.length();
        char c = 55296;
        if (strC.charAt(0) >= 55296) {
            int i30 = 1;
            while (true) {
                i = i30 + 1;
                if (strC.charAt(i30) < 55296) {
                    break;
                }
                i30 = i;
            }
        } else {
            i = 1;
        }
        int i31 = i + 1;
        int iCharAt3 = strC.charAt(i);
        if (iCharAt3 >= 55296) {
            int i32 = iCharAt3 & 8191;
            int i33 = 13;
            while (true) {
                i29 = i31 + 1;
                cCharAt13 = strC.charAt(i31);
                if (cCharAt13 < 55296) {
                    break;
                }
                i32 |= (cCharAt13 & 8191) << i33;
                i33 += 13;
                i31 = i29;
            }
            iCharAt3 = i32 | (cCharAt13 << i33);
            i31 = i29;
        }
        if (iCharAt3 == 0) {
            i3 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            i5 = 0;
            i4 = 0;
            iArr = l;
            i6 = 0;
        } else {
            int i34 = i31 + 1;
            int iCharAt4 = strC.charAt(i31);
            if (iCharAt4 >= 55296) {
                int i35 = iCharAt4 & 8191;
                int i36 = 13;
                while (true) {
                    i14 = i34 + 1;
                    cCharAt8 = strC.charAt(i34);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt8 & 8191) << i36;
                    i36 += 13;
                    i34 = i14;
                }
                iCharAt4 = i35 | (cCharAt8 << i36);
                i34 = i14;
            }
            int i37 = i34 + 1;
            int iCharAt5 = strC.charAt(i34);
            if (iCharAt5 >= 55296) {
                int i38 = iCharAt5 & 8191;
                int i39 = 13;
                while (true) {
                    i13 = i37 + 1;
                    cCharAt7 = strC.charAt(i37);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt7 & 8191) << i39;
                    i39 += 13;
                    i37 = i13;
                }
                iCharAt5 = i38 | (cCharAt7 << i39);
                i37 = i13;
            }
            int i40 = i37 + 1;
            int iCharAt6 = strC.charAt(i37);
            if (iCharAt6 >= 55296) {
                int i41 = iCharAt6 & 8191;
                int i42 = 13;
                while (true) {
                    i12 = i40 + 1;
                    cCharAt6 = strC.charAt(i40);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt6 & 8191) << i42;
                    i42 += 13;
                    i40 = i12;
                }
                iCharAt6 = i41 | (cCharAt6 << i42);
                i40 = i12;
            }
            int i43 = i40 + 1;
            int iCharAt7 = strC.charAt(i40);
            if (iCharAt7 >= 55296) {
                int i44 = iCharAt7 & 8191;
                int i45 = 13;
                while (true) {
                    i11 = i43 + 1;
                    cCharAt5 = strC.charAt(i43);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt5 & 8191) << i45;
                    i45 += 13;
                    i43 = i11;
                }
                iCharAt7 = i44 | (cCharAt5 << i45);
                i43 = i11;
            }
            int i46 = i43 + 1;
            iCharAt = strC.charAt(i43);
            if (iCharAt >= 55296) {
                int i47 = iCharAt & 8191;
                int i48 = 13;
                while (true) {
                    i10 = i46 + 1;
                    cCharAt4 = strC.charAt(i46);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt4 & 8191) << i48;
                    i48 += 13;
                    i46 = i10;
                }
                iCharAt = i47 | (cCharAt4 << i48);
                i46 = i10;
            }
            int i49 = i46 + 1;
            iCharAt2 = strC.charAt(i46);
            if (iCharAt2 >= 55296) {
                int i50 = iCharAt2 & 8191;
                int i51 = 13;
                while (true) {
                    i9 = i49 + 1;
                    cCharAt3 = strC.charAt(i49);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt3 & 8191) << i51;
                    i51 += 13;
                    i49 = i9;
                }
                iCharAt2 = i50 | (cCharAt3 << i51);
                i49 = i9;
            }
            int i52 = i49 + 1;
            int iCharAt8 = strC.charAt(i49);
            if (iCharAt8 >= 55296) {
                int i53 = iCharAt8 & 8191;
                int i54 = 13;
                while (true) {
                    i8 = i52 + 1;
                    cCharAt2 = strC.charAt(i52);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt2 & 8191) << i54;
                    i54 += 13;
                    i52 = i8;
                }
                iCharAt8 = i53 | (cCharAt2 << i54);
                i52 = i8;
            }
            int i55 = i52 + 1;
            int iCharAt9 = strC.charAt(i52);
            if (iCharAt9 >= 55296) {
                int i56 = iCharAt9 & 8191;
                int i57 = 13;
                while (true) {
                    i7 = i55 + 1;
                    cCharAt = strC.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i56 |= (cCharAt & 8191) << i57;
                    i57 += 13;
                    i55 = i7;
                }
                iCharAt9 = i56 | (cCharAt << i57);
                i55 = i7;
            }
            int i58 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i2 = iCharAt6;
            i3 = i58;
            i4 = iCharAt9;
            i5 = iCharAt7;
            i6 = iCharAt4;
            i31 = i55;
            iArr = iArr2;
        }
        Unsafe unsafe = m;
        Object[] objArrD = c8626w53.d();
        Class<?> cls = c8626w53.a().getClass();
        int i59 = i4 + iCharAt2;
        int i60 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i60];
        int i61 = i4;
        int i62 = i59;
        int i63 = 0;
        int i64 = 0;
        while (i31 < length) {
            int i65 = i31 + 1;
            int iCharAt10 = strC.charAt(i31);
            if (iCharAt10 >= c) {
                int i66 = iCharAt10 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i28 = i67 + 1;
                    cCharAt12 = strC.charAt(i67);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i66 |= (cCharAt12 & 8191) << i68;
                    i68 += 13;
                    i67 = i28;
                }
                iCharAt10 = i66 | (cCharAt12 << i68);
                i15 = i28;
            } else {
                i15 = i65;
            }
            int i69 = i15 + 1;
            int iCharAt11 = strC.charAt(i15);
            if (iCharAt11 >= c) {
                int i70 = iCharAt11 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i27 = i71 + 1;
                    cCharAt11 = strC.charAt(i71);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i70 |= (cCharAt11 & 8191) << i72;
                    i72 += 13;
                    i71 = i27;
                }
                iCharAt11 = i70 | (cCharAt11 << i72);
                i16 = i27;
            } else {
                i16 = i69;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i63] = i64;
                i63++;
            }
            int i73 = iCharAt11 & 255;
            int i74 = iCharAt11 & 2048;
            int i75 = length;
            if (i73 >= 51) {
                int i76 = i16 + 1;
                int iCharAt12 = strC.charAt(i16);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i77 = 13;
                    int i78 = iCharAt12 & 8191;
                    int i79 = i76;
                    while (true) {
                        i26 = i79 + 1;
                        cCharAt10 = strC.charAt(i79);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i78 |= (cCharAt10 & 8191) << i77;
                        i77 += 13;
                        i79 = i26;
                        c2 = 55296;
                    }
                    iCharAt12 = i78 | (cCharAt10 << i77);
                    i22 = i26;
                } else {
                    i22 = i76;
                }
                int i80 = i22;
                int i81 = i73 - 51;
                if (i81 == 9 || i81 == 17) {
                    i23 = i3 + 1;
                    int i82 = i64 / 3;
                    objArr[i82 + i82 + 1] = objArrD[i3];
                } else {
                    if (i81 == 12) {
                        if (c8626w53.b() == 1 || i74 != 0) {
                            i23 = i3 + 1;
                            int i83 = i64 / 3;
                            objArr[i83 + i83 + 1] = objArrD[i3];
                        } else {
                            i74 = 0;
                        }
                    }
                    i24 = iCharAt12 + iCharAt12;
                    obj = objArrD[i24];
                    if (obj instanceof Field) {
                        fieldF2 = (Field) obj;
                    } else {
                        fieldF2 = F(cls, (String) obj);
                        objArrD[i24] = fieldF2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF2);
                    i25 = i24 + 1;
                    obj2 = objArrD[i25];
                    if (obj2 instanceof Field) {
                        fieldF3 = (Field) obj2;
                    } else {
                        fieldF3 = F(cls, (String) obj2);
                        objArrD[i25] = fieldF3;
                    }
                    i74 = i74;
                    strC = strC;
                    iCharAt10 = iCharAt10;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF3);
                    i31 = i80;
                    i18 = 0;
                }
                i3 = i23;
                i24 = iCharAt12 + iCharAt12;
                obj = objArrD[i24];
                if (obj instanceof Field) {
                    fieldF2 = (Field) obj;
                } else {
                    fieldF2 = F(cls, (String) obj);
                    objArrD[i24] = fieldF2;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF2);
                i25 = i24 + 1;
                obj2 = objArrD[i25];
                if (obj2 instanceof Field) {
                    fieldF3 = (Field) obj2;
                } else {
                    fieldF3 = F(cls, (String) obj2);
                    objArrD[i25] = fieldF3;
                }
                i74 = i74;
                strC = strC;
                iCharAt10 = iCharAt10;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF3);
                i31 = i80;
                i18 = 0;
            } else {
                int i84 = i3 + 1;
                Field fieldF4 = F(cls, (String) objArrD[i3]);
                if (i73 == 9 || i73 == 17) {
                    iCharAt10 = iCharAt10;
                    int i85 = i64 / 3;
                    objArr[i85 + i85 + 1] = fieldF4.getType();
                } else {
                    if (i73 == 27) {
                        i20 = 1;
                        i21 = i3 + 2;
                    } else if (i73 == 49) {
                        i21 = i3 + 2;
                        i20 = 1;
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        iCharAt10 = iCharAt10;
                        if (c8626w53.b() == 1 || i74 != 0) {
                            i21 = i3 + 2;
                            int i86 = i64 / 3;
                            objArr[i86 + i86 + 1] = objArrD[i84];
                            i84 = i21;
                        } else {
                            i74 = 0;
                        }
                    } else {
                        if (i73 == 50) {
                            int i87 = i3 + 2;
                            int i88 = i61 + 1;
                            iArr[i61] = i64;
                            int i89 = i64 / 3;
                            int i90 = i89 + i89;
                            objArr[i90] = objArrD[i84];
                            if (i74 != 0) {
                                i84 = i3 + 3;
                                objArr[i90 + 1] = objArrD[i87];
                                i61 = i88;
                            } else {
                                i84 = i87;
                                i61 = i88;
                                i74 = 0;
                            }
                        }
                        iCharAt10 = iCharAt10;
                    }
                    int i91 = i64 / 3;
                    objArr[i91 + i91 + i20] = objArrD[i84];
                    i84 = i21;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 0 || i73 > 17) {
                    i17 = i16;
                    i18 = 0;
                } else {
                    i17 = i16 + 1;
                    int iCharAt13 = strC.charAt(i16);
                    if (iCharAt13 >= 55296) {
                        int i92 = iCharAt13 & 8191;
                        int i93 = 13;
                        while (true) {
                            i19 = i17 + 1;
                            cCharAt9 = strC.charAt(i17);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i92 |= (cCharAt9 & 8191) << i93;
                            i93 += 13;
                            i17 = i19;
                        }
                        iCharAt13 = i92 | (cCharAt9 << i93);
                        i17 = i19;
                    }
                    int i94 = (iCharAt13 / 32) + i6 + i6;
                    Object obj3 = objArrD[i94];
                    if (obj3 instanceof Field) {
                        fieldF = (Field) obj3;
                    } else {
                        fieldF = F(cls, (String) obj3);
                        objArrD[i94] = fieldF;
                    }
                    i18 = iCharAt13 % 32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF);
                }
                if (i73 >= 18 && i73 <= 49) {
                    iArr[i62] = iObjectFieldOffset3;
                    i62++;
                }
                i31 = i17;
                i3 = i84;
                iObjectFieldOffset2 = iObjectFieldOffset3;
            }
            int i95 = i64 + 1;
            iArr3[i64] = iCharAt10;
            int i96 = i64 + 2;
            iArr3[i95] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 268435456 : 0) | (i74 != 0 ? Integer.MIN_VALUE : 0) | (i73 << 20) | iObjectFieldOffset2;
            i64 += 3;
            iArr3[i96] = (i18 << 20) | iObjectFieldOffset;
            strC = strC;
            length = i75;
            i5 = i5;
            i2 = i2;
            c = 55296;
        }
        return new C4609h53(iArr3, objArr, i2, i5, c8626w53.a(), iArr, i4, i59, c7191qj1, c0675Gm0);
    }

    public static int w(long j, Object obj) {
        return ((Integer) S63.i(j, obj)).intValue();
    }

    public static int y(int i) {
        return (i >>> 20) & 255;
    }

    public final InterfaceC3533d43 B(int i) {
        int i2 = i / 3;
        return (InterfaceC3533d43) this.b[i2 + i2 + 1];
    }

    public final T53 C(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        T53 t53 = (T53) objArr[i3];
        if (t53 != null) {
            return t53;
        }
        T53 t53A = C7554s53.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = t53A;
        return t53A;
    }

    public final Object D(int i, Object obj) {
        T53 t53C = C(i);
        int iZ = z(i) & 1048575;
        if (!p(i, obj)) {
            return t53C.e();
        }
        Object object = m.getObject(obj, iZ);
        if (r(object)) {
            return object;
        }
        Object objE = t53C.e();
        if (object != null) {
            t53C.d(objE, object);
        }
        return objE;
    }

    public final Object E(Object obj, int i, int i2) {
        T53 t53C = C(i2);
        if (!s(obj, i, i2)) {
            return t53C.e();
        }
        Object object = m.getObject(obj, z(i2) & 1048575);
        if (r(object)) {
            return object;
        }
        Object objE = t53C.e();
        if (object != null) {
            t53C.d(objE, object);
        }
        return objE;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[SYNTHETIC] */
    @Override // defpackage.T53
    public final void a(Object obj) {
        if (!r(obj)) {
            return;
        }
        int i = 0;
        if (obj instanceof W33) {
            W33 w33 = (W33) obj;
            w33.i();
            w33.zza = 0;
            w33.g();
        }
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.j.getClass();
                C7191qj1.T(obj);
                if (this.f) {
                    this.k.getClass();
                    C0675Gm0.i0(obj);
                    return;
                }
                return;
            }
            int iZ = z(i);
            int i2 = 1048575 & iZ;
            int iY = y(iZ);
            long j = i2;
            if (iY != 9) {
                if (iY != 60 && iY != 68) {
                    switch (iY) {
                        case TYPE_SINT32_VALUE:
                            if (p(i, obj)) {
                                C(i).a(m.getObject(obj, j));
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
                            ((AbstractC8879x23) ((InterfaceC5138j43) S63.i(j, obj))).e();
                            break;
                        case 50:
                            Unsafe unsafe = m;
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((O43) object).c();
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (s(obj, iArr[i], i)) {
                    C(i).a(m.getObject(obj, j));
                }
            } else if (p(i, obj)) {
                C(i).a(m.getObject(obj, j));
            }
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0395  */
    /* JADX WARN: Code duplicated, block: B:182:0x04ad  */
    @Override // defpackage.T53
    public final int b(Object obj) {
        int i;
        int i2;
        int i3;
        int iC;
        int iD;
        int iC2;
        int iG;
        int iC3;
        int iM;
        int iC4;
        int size;
        int iQ;
        int iC5;
        int iC6;
        int iC7;
        int iT;
        Unsafe unsafe = m;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int iC8 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i7 < iArr.length) {
                int iZ = z(i7);
                int iY = y(iZ);
                int i8 = iArr[i7];
                int i9 = iArr[i7 + 2];
                int i10 = i9 & i4;
                if (iY <= 17) {
                    if (i10 != i5) {
                        i6 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                        i5 = i10;
                    }
                    i = i5;
                    i2 = i6;
                    i3 = 1 << (i9 >>> 20);
                } else {
                    i = i5;
                    i2 = i6;
                    i3 = 0;
                }
                int i11 = iZ & i4;
                if (iY >= E33.P.a()) {
                    E33.Q.getClass();
                }
                long j = i11;
                switch (iY) {
                    case 0:
                        if (q(obj, i7, i, i2, i3)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 8, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 1:
                        if (q(obj, i7, i, i2, i3)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 4, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 2:
                        if (q(obj, i7, i, i2, i3)) {
                            long j2 = unsafe.getLong(obj, j);
                            iC = C3528d33.c(i8 << 3);
                            iD = C3528d33.d(j2);
                            iC8 += iD + iC;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 3:
                        if (q(obj, i7, i, i2, i3)) {
                            long j3 = unsafe.getLong(obj, j);
                            iC = C3528d33.c(i8 << 3);
                            iD = C3528d33.d(j3);
                            iC8 += iD + iC;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 4:
                        if (q(obj, i7, i, i2, i3)) {
                            long j4 = unsafe.getInt(obj, j);
                            iC = C3528d33.c(i8 << 3);
                            iD = C3528d33.d(j4);
                            iC8 += iD + iC;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 5:
                        if (q(obj, i7, i, i2, i3)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 8, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 6:
                        if (q(obj, i7, i, i2, i3)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 4, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 7:
                        if (q(obj, i7, i, i2, i3)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 1, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 8:
                        if (q(obj, i7, i, i2, i3)) {
                            int i12 = i8 << 3;
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof X23) {
                                iC2 = C3528d33.c(i12);
                                iG = ((X23) object).g();
                                iC3 = C3528d33.c(iG);
                                iC8 += iC3 + iG + iC2;
                            } else {
                                iC = C3528d33.c(i12);
                                iD = C3528d33.v((String) object);
                                iC8 += iD + iC;
                            }
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 9:
                        if (q(obj, i7, i, i2, i3)) {
                            iM = Y53.m(i8, unsafe.getObject(obj, j), C(i7));
                            iC8 += iM;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 10:
                        if (q(obj, i7, i, i2, i3)) {
                            X23 x23 = (X23) unsafe.getObject(obj, j);
                            iC2 = C3528d33.c(i8 << 3);
                            iG = x23.g();
                            iC3 = C3528d33.c(iG);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 11:
                        if (q(obj, i7, i, i2, i3)) {
                            iC8 = AbstractC8442vP2.c(unsafe.getInt(obj, j), C3528d33.c(i8 << 3), iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 12:
                        if (q(obj, i7, i, i2, i3)) {
                            long j5 = unsafe.getInt(obj, j);
                            iC = C3528d33.c(i8 << 3);
                            iD = C3528d33.d(j5);
                            iC8 += iD + iC;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case TYPE_UINT32_VALUE:
                        if (q(obj, i7, i, i2, i3)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 4, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case TYPE_ENUM_VALUE:
                        if (q(obj, i7, i, i2, i3)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 8, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case TYPE_SFIXED32_VALUE:
                        if (q(obj, i7, i, i2, i3)) {
                            int i13 = unsafe.getInt(obj, j);
                            iC8 = AbstractC8442vP2.c((i13 >> 31) ^ (i13 + i13), C3528d33.c(i8 << 3), iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 16:
                        if (q(obj, i7, i, i2, i3)) {
                            long j6 = unsafe.getLong(obj, j);
                            iC = C3528d33.c(i8 << 3);
                            iD = C3528d33.d((j6 >> 63) ^ (j6 + j6));
                            iC8 += iD + iC;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case TYPE_SINT32_VALUE:
                        if (q(obj, i7, i, i2, i3)) {
                            iM = C3528d33.t(i8, (AbstractC7539s23) unsafe.getObject(obj, j), C(i7));
                            iC8 += iM;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case TYPE_SINT64_VALUE:
                        iM = Y53.i(i8, (List) unsafe.getObject(obj, j));
                        iC8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        iM = Y53.g(i8, (List) unsafe.getObject(obj, j));
                        iC8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 20:
                        List list = (List) unsafe.getObject(obj, j);
                        C7191qj1 c7191qj1 = Y53.a;
                        if (list.size() == 0) {
                            iC4 = 0;
                        } else {
                            iC4 = (C3528d33.c(i8 << 3) * list.size()) + Y53.l(list);
                        }
                        iC8 += iC4;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 21:
                        List list2 = (List) unsafe.getObject(obj, j);
                        C7191qj1 c7191qj2 = Y53.a;
                        size = list2.size();
                        if (size == 0) {
                            iC6 = 0;
                        } else {
                            iQ = Y53.q(list2);
                            iC5 = C3528d33.c(i8 << 3);
                            iC6 = (iC5 * size) + iQ;
                        }
                        iC8 += iC6;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 22:
                        List list3 = (List) unsafe.getObject(obj, j);
                        C7191qj1 c7191qj3 = Y53.a;
                        size = list3.size();
                        if (size == 0) {
                            iC6 = 0;
                        } else {
                            iQ = Y53.k(list3);
                            iC5 = C3528d33.c(i8 << 3);
                            iC6 = (iC5 * size) + iQ;
                        }
                        iC8 += iC6;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 23:
                        iM = Y53.i(i8, (List) unsafe.getObject(obj, j));
                        iC8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        iM = Y53.g(i8, (List) unsafe.getObject(obj, j));
                        iC8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 25:
                        List list4 = (List) unsafe.getObject(obj, j);
                        C7191qj1 c7191qj4 = Y53.a;
                        int size2 = list4.size();
                        if (size2 == 0) {
                            iC4 = 0;
                        } else {
                            iC4 = (C3528d33.c(i8 << 3) + 1) * size2;
                        }
                        iC8 += iC4;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 26:
                        List list5 = (List) unsafe.getObject(obj, j);
                        C7191qj1 c7191qj5 = Y53.a;
                        int size3 = list5.size();
                        if (size3 == 0) {
                            iC6 = 0;
                        } else {
                            iC6 = C3528d33.c(i8 << 3) * size3;
                            for (int i14 = 0; i14 < size3; i14++) {
                                Object obj2 = list5.get(i14);
                                if (obj2 instanceof X23) {
                                    int iG2 = ((X23) obj2).g();
                                    iC6 = AbstractC8442vP2.c(iG2, iG2, iC6);
                                } else {
                                    iC6 = C3528d33.v((String) obj2) + iC6;
                                }
                            }
                        }
                        iC8 += iC6;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 27:
                        List list6 = (List) unsafe.getObject(obj, j);
                        T53 t53C = C(i7);
                        C7191qj1 c7191qj6 = Y53.a;
                        int size4 = list6.size();
                        if (size4 == 0) {
                            iC7 = 0;
                        } else {
                            iC7 = C3528d33.c(i8 << 3) * size4;
                            for (int i15 = 0; i15 < size4; i15++) {
                                iC7 += C3528d33.u((AbstractC7539s23) list6.get(i15), t53C);
                            }
                        }
                        iC8 += iC7;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 28:
                        List list7 = (List) unsafe.getObject(obj, j);
                        C7191qj1 c7191qj7 = Y53.a;
                        int size5 = list7.size();
                        if (size5 == 0) {
                            iC6 = 0;
                        } else {
                            iC6 = C3528d33.c(i8 << 3) * size5;
                            for (int i16 = 0; i16 < list7.size(); i16++) {
                                int iG3 = ((X23) list7.get(i16)).g();
                                iC6 = AbstractC8442vP2.c(iG3, iG3, iC6);
                            }
                        }
                        iC8 += iC6;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 29:
                        List list8 = (List) unsafe.getObject(obj, j);
                        C7191qj1 c7191qj8 = Y53.a;
                        size = list8.size();
                        if (size == 0) {
                            iC6 = 0;
                        } else {
                            iQ = Y53.p(list8);
                            iC5 = C3528d33.c(i8 << 3);
                            iC6 = (iC5 * size) + iQ;
                        }
                        iC8 += iC6;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 30:
                        List list9 = (List) unsafe.getObject(obj, j);
                        C7191qj1 c7191qj9 = Y53.a;
                        size = list9.size();
                        if (size == 0) {
                            iC6 = 0;
                        } else {
                            iQ = Y53.f(list9);
                            iC5 = C3528d33.c(i8 << 3);
                            iC6 = (iC5 * size) + iQ;
                        }
                        iC8 += iC6;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 31:
                        iM = Y53.g(i8, (List) unsafe.getObject(obj, j));
                        iC8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 32:
                        iM = Y53.i(i8, (List) unsafe.getObject(obj, j));
                        iC8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 33:
                        List list10 = (List) unsafe.getObject(obj, j);
                        C7191qj1 c7191qj10 = Y53.a;
                        size = list10.size();
                        if (size == 0) {
                            iC6 = 0;
                        } else {
                            iQ = Y53.n(list10);
                            iC5 = C3528d33.c(i8 << 3);
                            iC6 = (iC5 * size) + iQ;
                        }
                        iC8 += iC6;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 34:
                        List list11 = (List) unsafe.getObject(obj, j);
                        C7191qj1 c7191qj11 = Y53.a;
                        size = list11.size();
                        if (size == 0) {
                            iC6 = 0;
                        } else {
                            iQ = Y53.o(list11);
                            iC5 = C3528d33.c(i8 << 3);
                            iC6 = (iC5 * size) + iQ;
                        }
                        iC8 += iC6;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 35:
                        iC2 = Y53.j((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 36:
                        iC2 = Y53.h((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 37:
                        iC2 = Y53.l((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 38:
                        iC2 = Y53.q((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 39:
                        iC2 = Y53.k((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 40:
                        iC2 = Y53.j((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 41:
                        iC2 = Y53.h((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 42:
                        List list12 = (List) unsafe.getObject(obj, j);
                        C7191qj1 c7191qj12 = Y53.a;
                        iC2 = list12.size();
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 43:
                        iC2 = Y53.p((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 44:
                        iC2 = Y53.f((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 45:
                        iC2 = Y53.h((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 46:
                        iC2 = Y53.j((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 47:
                        iC2 = Y53.n((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 48:
                        iC2 = Y53.o((List) unsafe.getObject(obj, j));
                        if (iC2 > 0) {
                            iG = C3528d33.c(i8 << 3);
                            iC3 = C3528d33.c(iC2);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 49:
                        List list13 = (List) unsafe.getObject(obj, j);
                        T53 t53C2 = C(i7);
                        C7191qj1 c7191qj13 = Y53.a;
                        int size6 = list13.size();
                        if (size6 == 0) {
                            iT = 0;
                        } else {
                            iT = 0;
                            for (int i17 = 0; i17 < size6; i17++) {
                                iT += C3528d33.t(i8, (AbstractC7539s23) list13.get(i17), t53C2);
                            }
                        }
                        iC8 += iT;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 50:
                        int i18 = i7 / 3;
                        O43 o43 = (O43) unsafe.getObject(obj, j);
                        AbstractC9355yo2.m(this.b[i18 + i18]);
                        if (o43.isEmpty()) {
                            continue;
                        } else {
                            Iterator it = o43.entrySet().iterator();
                            if (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                entry.getKey();
                                entry.getValue();
                                throw null;
                            }
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                    case 51:
                        if (s(obj, i8, i7)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 8, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 52:
                        if (s(obj, i8, i7)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 4, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 53:
                        if (s(obj, i8, i7)) {
                            long jA = A(j, obj);
                            iC = C3528d33.c(i8 << 3);
                            iD = C3528d33.d(jA);
                            iC8 += iD + iC;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 54:
                        if (s(obj, i8, i7)) {
                            long jA2 = A(j, obj);
                            iC = C3528d33.c(i8 << 3);
                            iD = C3528d33.d(jA2);
                            iC8 += iD + iC;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 55:
                        if (s(obj, i8, i7)) {
                            long jW = w(j, obj);
                            iC = C3528d33.c(i8 << 3);
                            iD = C3528d33.d(jW);
                            iC8 += iD + iC;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 56:
                        if (s(obj, i8, i7)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 8, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 57:
                        if (s(obj, i8, i7)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 4, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 58:
                        if (s(obj, i8, i7)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 1, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 59:
                        if (s(obj, i8, i7)) {
                            int i19 = i8 << 3;
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof X23) {
                                iC2 = C3528d33.c(i19);
                                iG = ((X23) object2).g();
                                iC3 = C3528d33.c(iG);
                                iC8 += iC3 + iG + iC2;
                            } else {
                                iC = C3528d33.c(i19);
                                iD = C3528d33.v((String) object2);
                                iC8 += iD + iC;
                            }
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 60:
                        if (s(obj, i8, i7)) {
                            iM = Y53.m(i8, unsafe.getObject(obj, j), C(i7));
                            iC8 += iM;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 61:
                        if (s(obj, i8, i7)) {
                            X23 x24 = (X23) unsafe.getObject(obj, j);
                            iC2 = C3528d33.c(i8 << 3);
                            iG = x24.g();
                            iC3 = C3528d33.c(iG);
                            iC8 += iC3 + iG + iC2;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 62:
                        if (s(obj, i8, i7)) {
                            iC8 = AbstractC8442vP2.c(w(j, obj), C3528d33.c(i8 << 3), iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 63:
                        if (s(obj, i8, i7)) {
                            long jW2 = w(j, obj);
                            iC = C3528d33.c(i8 << 3);
                            iD = C3528d33.d(jW2);
                            iC8 += iD + iC;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 64:
                        if (s(obj, i8, i7)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 4, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 65:
                        if (s(obj, i8, i7)) {
                            iC8 = AbstractC8442vP2.c(i8 << 3, 8, iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 66:
                        if (s(obj, i8, i7)) {
                            int iW = w(j, obj);
                            iC8 = AbstractC8442vP2.c((iW >> 31) ^ (iW + iW), C3528d33.c(i8 << 3), iC8);
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 67:
                        if (s(obj, i8, i7)) {
                            long jA3 = A(j, obj);
                            iC = C3528d33.c(i8 << 3);
                            iD = C3528d33.d((jA3 >> 63) ^ (jA3 + jA3));
                            iC8 += iD + iC;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    case 68:
                        if (s(obj, i8, i7)) {
                            iM = C3528d33.t(i8, (AbstractC7539s23) unsafe.getObject(obj, j), C(i7));
                            iC8 += iM;
                        }
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                    default:
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        i4 = 1048575;
                        break;
                }
            } else {
                int iA = ((W33) obj).zzc.a() + iC8;
                if (!this.f) {
                    return iA;
                }
                C33 c33 = ((P33) obj).zzb;
                int iA2 = c33.a.a();
                int i20 = 0;
                int iA3 = 0;
                while (true) {
                    C3008b63 c3008b63 = c33.a;
                    if (i20 >= iA2) {
                        for (Map.Entry entry2 : c3008b63.b()) {
                            iA3 = C33.a((R33) entry2.getKey(), entry2.getValue()) + iA3;
                        }
                        return iA + iA3;
                    }
                    C3810e63 c3810e63D = c3008b63.d(i20);
                    iA3 = C33.a((R33) c3810e63D.a(), c3810e63D.getValue()) + iA3;
                    i20++;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0211 A[LOOP:2: B:100:0x020b->B:102:0x0211, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x0221  */
    /* JADX WARN: Code duplicated, block: B:107:0x0237  */
    /* JADX WARN: Code duplicated, block: B:108:0x0246  */
    /* JADX WARN: Code duplicated, block: B:109:0x0255  */
    /* JADX WARN: Code duplicated, block: B:110:0x0264  */
    /* JADX WARN: Code duplicated, block: B:111:0x0273  */
    /* JADX WARN: Code duplicated, block: B:112:0x0282  */
    /* JADX WARN: Code duplicated, block: B:113:0x0291  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:115:0x02af  */
    /* JADX WARN: Code duplicated, block: B:116:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:117:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:118:0x02df  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:122:0x0313  */
    /* JADX WARN: Code duplicated, block: B:123:0x0322  */
    /* JADX WARN: Code duplicated, block: B:124:0x0331  */
    /* JADX WARN: Code duplicated, block: B:125:0x0340  */
    /* JADX WARN: Code duplicated, block: B:126:0x034f  */
    /* JADX WARN: Code duplicated, block: B:127:0x035e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0377  */
    /* JADX WARN: Code duplicated, block: B:139:0x0396 A[LOOP:3: B:137:0x0390->B:139:0x0396, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:147:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:149:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:150:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:151:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:152:0x040b  */
    /* JADX WARN: Code duplicated, block: B:153:0x041c  */
    /* JADX WARN: Code duplicated, block: B:154:0x042d  */
    /* JADX WARN: Code duplicated, block: B:155:0x043e  */
    /* JADX WARN: Code duplicated, block: B:156:0x044f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0468  */
    /* JADX WARN: Code duplicated, block: B:159:0x0477 A[PHI: r21
  0x0477: PHI (r21v19 int) = 
  (r21v11 int)
  (r21v12 int)
  (r21v13 int)
  (r21v14 int)
  (r21v15 int)
  (r21v16 int)
  (r21v17 int)
  (r21v18 int)
  (r21v20 int)
 binds: [B:182:0x0590, B:179:0x056a, B:176:0x0546, B:173:0x0522, B:170:0x04fe, B:167:0x04da, B:164:0x04b6, B:161:0x0492, B:157:0x0466] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:160:0x047b  */
    /* JADX WARN: Code duplicated, block: B:162:0x0494  */
    /* JADX WARN: Code duplicated, block: B:163:0x049f  */
    /* JADX WARN: Code duplicated, block: B:165:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:166:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:168:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:169:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:171:0x0500  */
    /* JADX WARN: Code duplicated, block: B:172:0x050b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0524  */
    /* JADX WARN: Code duplicated, block: B:175:0x052f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0548  */
    /* JADX WARN: Code duplicated, block: B:178:0x0553  */
    /* JADX WARN: Code duplicated, block: B:180:0x056c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0579  */
    /* JADX WARN: Code duplicated, block: B:183:0x0592  */
    /* JADX WARN: Code duplicated, block: B:184:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:186:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:188:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:189:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:190:0x05da  */
    /* JADX WARN: Code duplicated, block: B:192:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:193:0x0601  */
    /* JADX WARN: Code duplicated, block: B:195:0x061b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0624  */
    /* JADX WARN: Code duplicated, block: B:198:0x063e  */
    /* JADX WARN: Code duplicated, block: B:199:0x0647  */
    /* JADX WARN: Code duplicated, block: B:201:0x0661  */
    /* JADX WARN: Code duplicated, block: B:202:0x066a  */
    /* JADX WARN: Code duplicated, block: B:204:0x0684  */
    /* JADX WARN: Code duplicated, block: B:205:0x068d  */
    /* JADX WARN: Code duplicated, block: B:207:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:208:0x06af  */
    /* JADX WARN: Code duplicated, block: B:210:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:211:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:213:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:224:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x06f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x06f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x06f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x06f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x06f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x06f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x06f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x06f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x06f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:51:0x0102  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:56:0x0116  */
    /* JADX WARN: Code duplicated, block: B:57:0x0120  */
    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    /* JADX WARN: Code duplicated, block: B:60:0x0133  */
    /* JADX WARN: Code duplicated, block: B:62:0x0139  */
    /* JADX WARN: Code duplicated, block: B:64:0x0141  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0153  */
    /* JADX WARN: Code duplicated, block: B:68:0x0159  */
    /* JADX WARN: Code duplicated, block: B:69:0x0168  */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0177  */
    /* JADX WARN: Code duplicated, block: B:74:0x017d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0186  */
    /* JADX WARN: Code duplicated, block: B:77:0x018c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code duplicated, block: B:80:0x019b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:90:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f2  */
    @Override // defpackage.T53
    public final void c(Object obj, RF0 rf0) {
        Map.Entry entry;
        Iterator it;
        int i;
        int i2;
        Map.Entry entry2;
        int i3;
        long j;
        Object object;
        boolean z;
        int i4;
        List list;
        int i5;
        List list2;
        T53 t53C;
        int i6;
        int i7;
        List list3;
        boolean z2;
        boolean z3;
        int i8;
        List list4;
        T53 t53C2;
        int i9;
        Object object2;
        C4609h53 c4609h53 = this;
        RF0 rf1 = rf0;
        if (c4609h53.f) {
            C33 c33 = ((P33) obj).zzb;
            if (c33.a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itC = c33.c();
                entry = (Map.Entry) itC.next();
                it = itC;
            }
        } else {
            entry = null;
            it = null;
        }
        Unsafe unsafe = m;
        int i10 = 1048575;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = c4609h53.a;
            int length = iArr.length;
            C0675Gm0 c0675Gm0 = c4609h53.k;
            if (i13 >= length) {
                while (entry != null) {
                    c0675Gm0.getClass();
                    C0675Gm0.j0(rf1, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                ((W33) obj).zzc.d(rf1);
                return;
            }
            int iZ = c4609h53.z(i13);
            int iY = y(iZ);
            int i14 = iArr[i13];
            if (iY <= 17) {
                int i15 = iArr[i13 + 2];
                Map.Entry entry3 = entry;
                int i16 = i15 & i10;
                if (i16 != i11) {
                    i12 = i16 == i10 ? 0 : unsafe.getInt(obj, i16);
                    i11 = i16;
                } else {
                    iY = iY;
                }
                int i17 = 1 << (i15 >>> 20);
                i = i11;
                i2 = i12;
                entry2 = entry3;
                i3 = i17;
            } else {
                iY = iY;
                i = i11;
                i2 = i12;
                entry2 = entry;
                i3 = 0;
            }
            while (entry2 != null) {
                ((R33) entry2.getKey()).getClass();
                if (i14 < 0) {
                    j = iZ & 1048575;
                    switch (iY) {
                        case 0:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1.R(i14, S63.d(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 1:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1.V(S63.e(j, obj), i14);
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 2:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1.Y(i14, unsafe.getLong(obj, j));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 3:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1.N(i14, unsafe.getLong(obj, j));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 4:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1.X(i14, unsafe.getInt(obj, j));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 5:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1.U(i14, unsafe.getLong(obj, j));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 6:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1.T(i14, unsafe.getInt(obj, j));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 7:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1.O(i14, S63.t(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 8:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                object = unsafe.getObject(obj, j);
                                if (object instanceof String) {
                                    ((C3528d33) rf1.P).n(i14, (String) object);
                                } else {
                                    rf1.P(i14, (X23) object);
                                }
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 9:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1 = rf0;
                                rf1.Z(i14, unsafe.getObject(obj, j), c4609h53.C(i13));
                            } else {
                                rf1 = rf0;
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 10:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1 = rf0;
                                rf1.P(i14, (X23) unsafe.getObject(obj, j));
                            } else {
                                rf1 = rf0;
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 11:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1 = rf0;
                                rf1.M(i14, unsafe.getInt(obj, j));
                            } else {
                                rf1 = rf0;
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 12:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1 = rf0;
                                rf1.S(i14, unsafe.getInt(obj, j));
                            } else {
                                rf1 = rf0;
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case TYPE_UINT32_VALUE:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1 = rf0;
                                rf1.b0(i14, unsafe.getInt(obj, j));
                            } else {
                                rf1 = rf0;
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case TYPE_ENUM_VALUE:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1 = rf0;
                                rf1.c0(i14, unsafe.getLong(obj, j));
                            } else {
                                rf1 = rf0;
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case TYPE_SFIXED32_VALUE:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1 = rf0;
                                rf1.J(i14, unsafe.getInt(obj, j));
                            } else {
                                rf1 = rf0;
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 16:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1 = rf0;
                                rf1.K(i14, unsafe.getLong(obj, j));
                            } else {
                                rf1 = rf0;
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case TYPE_SINT32_VALUE:
                            i = i;
                            if (q(obj, i13, i, i2, i3)) {
                                rf1 = rf0;
                                rf1.W(i14, unsafe.getObject(obj, j), c4609h53.C(i13));
                            } else {
                                rf1 = rf0;
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case TYPE_SINT64_VALUE:
                            z = false;
                            Y53.v(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i = i;
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            z = false;
                            Y53.z(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i = i;
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 20:
                            z = false;
                            Y53.B(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i = i;
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 21:
                            z = false;
                            Y53.d(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i = i;
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 22:
                            z = false;
                            Y53.A(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i = i;
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 23:
                            z = false;
                            Y53.y(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i = i;
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                            z = false;
                            Y53.x(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i = i;
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 25:
                            z = false;
                            Y53.u(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i = i;
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 26:
                            i4 = iArr[i13];
                            list = (List) unsafe.getObject(obj, j);
                            C7191qj1 c7191qj1 = Y53.a;
                            if (list != null && !list.isEmpty()) {
                                rf1.L(i4, list);
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 27:
                            i5 = iArr[i13];
                            list2 = (List) unsafe.getObject(obj, j);
                            t53C = c4609h53.C(i13);
                            C7191qj1 c7191qj2 = Y53.a;
                            if (list2 != null && !list2.isEmpty()) {
                                for (i6 = 0; i6 < list2.size(); i6++) {
                                    rf1.Z(i5, list2.get(i6), t53C);
                                }
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 28:
                            i7 = iArr[i13];
                            list3 = (List) unsafe.getObject(obj, j);
                            C7191qj1 c7191qj3 = Y53.a;
                            if (list3 != null && !list3.isEmpty()) {
                                rf1.Q(i7, list3);
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 29:
                            z2 = false;
                            Y53.c(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 30:
                            z2 = false;
                            Y53.w(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 31:
                            z2 = false;
                            Y53.C(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 32:
                            z2 = false;
                            Y53.D(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 33:
                            z2 = false;
                            Y53.a(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 34:
                            z2 = false;
                            Y53.b(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 35:
                            z3 = true;
                            Y53.v(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 36:
                            z3 = true;
                            Y53.z(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 37:
                            z3 = true;
                            Y53.B(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 38:
                            z3 = true;
                            Y53.d(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 39:
                            z3 = true;
                            Y53.A(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 40:
                            z3 = true;
                            Y53.y(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 41:
                            z3 = true;
                            Y53.x(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 42:
                            z3 = true;
                            Y53.u(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 43:
                            z3 = true;
                            Y53.c(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 44:
                            z3 = true;
                            Y53.w(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 45:
                            z3 = true;
                            Y53.C(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 46:
                            z3 = true;
                            Y53.D(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 47:
                            z3 = true;
                            Y53.a(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 48:
                            z3 = true;
                            Y53.b(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 49:
                            i8 = iArr[i13];
                            list4 = (List) unsafe.getObject(obj, j);
                            t53C2 = c4609h53.C(i13);
                            C7191qj1 c7191qj4 = Y53.a;
                            if (list4 != null && !list4.isEmpty()) {
                                for (i9 = 0; i9 < list4.size(); i9++) {
                                    rf1.W(i8, list4.get(i9), t53C2);
                                }
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 50:
                            if (unsafe.getObject(obj, j) != null) {
                                int i18 = i13 / 3;
                                AbstractC9355yo2.m(c4609h53.b[i18 + i18]);
                                throw null;
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 51:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.R(i14, ((Double) S63.i(j, obj)).doubleValue());
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 52:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.V(((Float) S63.i(j, obj)).floatValue(), i14);
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 53:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.Y(i14, A(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 54:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.N(i14, A(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 55:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.X(i14, w(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 56:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.U(i14, A(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 57:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.T(i14, w(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 58:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.O(i14, ((Boolean) S63.i(j, obj)).booleanValue());
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 59:
                            if (c4609h53.s(obj, i14, i13)) {
                                object2 = unsafe.getObject(obj, j);
                                if (object2 instanceof String) {
                                    ((C3528d33) rf1.P).n(i14, (String) object2);
                                } else {
                                    rf1.P(i14, (X23) object2);
                                }
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 60:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.Z(i14, unsafe.getObject(obj, j), c4609h53.C(i13));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 61:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.P(i14, (X23) unsafe.getObject(obj, j));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 62:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.M(i14, w(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 63:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.S(i14, w(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 64:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.b0(i14, w(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 65:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.c0(i14, A(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 66:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.J(i14, w(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 67:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.K(i14, A(j, obj));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        case 68:
                            if (c4609h53.s(obj, i14, i13)) {
                                rf1.W(i14, unsafe.getObject(obj, j), c4609h53.C(i13));
                            }
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                        default:
                            i13 += 3;
                            c4609h53 = this;
                            entry = entry2;
                            i12 = i2;
                            i10 = 1048575;
                            i11 = i;
                            break;
                    }
                } else {
                    c0675Gm0.getClass();
                    C0675Gm0.j0(rf1, entry2);
                    entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                }
            }
            j = iZ & 1048575;
            switch (iY) {
                case 0:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1.R(i14, S63.d(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 1:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1.V(S63.e(j, obj), i14);
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 2:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1.Y(i14, unsafe.getLong(obj, j));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 3:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1.N(i14, unsafe.getLong(obj, j));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 4:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1.X(i14, unsafe.getInt(obj, j));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 5:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1.U(i14, unsafe.getLong(obj, j));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 6:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1.T(i14, unsafe.getInt(obj, j));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 7:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1.O(i14, S63.t(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 8:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((C3528d33) rf1.P).n(i14, (String) object);
                        } else {
                            rf1.P(i14, (X23) object);
                        }
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 9:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1 = rf0;
                        rf1.Z(i14, unsafe.getObject(obj, j), c4609h53.C(i13));
                    } else {
                        rf1 = rf0;
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 10:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1 = rf0;
                        rf1.P(i14, (X23) unsafe.getObject(obj, j));
                    } else {
                        rf1 = rf0;
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 11:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1 = rf0;
                        rf1.M(i14, unsafe.getInt(obj, j));
                    } else {
                        rf1 = rf0;
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 12:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1 = rf0;
                        rf1.S(i14, unsafe.getInt(obj, j));
                    } else {
                        rf1 = rf0;
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case TYPE_UINT32_VALUE:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1 = rf0;
                        rf1.b0(i14, unsafe.getInt(obj, j));
                    } else {
                        rf1 = rf0;
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case TYPE_ENUM_VALUE:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1 = rf0;
                        rf1.c0(i14, unsafe.getLong(obj, j));
                    } else {
                        rf1 = rf0;
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case TYPE_SFIXED32_VALUE:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1 = rf0;
                        rf1.J(i14, unsafe.getInt(obj, j));
                    } else {
                        rf1 = rf0;
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 16:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1 = rf0;
                        rf1.K(i14, unsafe.getLong(obj, j));
                    } else {
                        rf1 = rf0;
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case TYPE_SINT32_VALUE:
                    i = i;
                    if (q(obj, i13, i, i2, i3)) {
                        rf1 = rf0;
                        rf1.W(i14, unsafe.getObject(obj, j), c4609h53.C(i13));
                    } else {
                        rf1 = rf0;
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case TYPE_SINT64_VALUE:
                    z = false;
                    Y53.v(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i = i;
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    z = false;
                    Y53.z(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i = i;
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 20:
                    z = false;
                    Y53.B(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i = i;
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 21:
                    z = false;
                    Y53.d(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i = i;
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 22:
                    z = false;
                    Y53.A(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i = i;
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 23:
                    z = false;
                    Y53.y(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i = i;
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    z = false;
                    Y53.x(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i = i;
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 25:
                    z = false;
                    Y53.u(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i = i;
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 26:
                    i4 = iArr[i13];
                    list = (List) unsafe.getObject(obj, j);
                    C7191qj1 c7191qj5 = Y53.a;
                    if (list != null) {
                        rf1.L(i4, list);
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 27:
                    i5 = iArr[i13];
                    list2 = (List) unsafe.getObject(obj, j);
                    t53C = c4609h53.C(i13);
                    C7191qj1 c7191qj6 = Y53.a;
                    if (list2 != null) {
                        while (i6 < list2.size()) {
                            rf1.Z(i5, list2.get(i6), t53C);
                        }
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 28:
                    i7 = iArr[i13];
                    list3 = (List) unsafe.getObject(obj, j);
                    C7191qj1 c7191qj7 = Y53.a;
                    if (list3 != null) {
                        rf1.Q(i7, list3);
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 29:
                    z2 = false;
                    Y53.c(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 30:
                    z2 = false;
                    Y53.w(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 31:
                    z2 = false;
                    Y53.C(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 32:
                    z2 = false;
                    Y53.D(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 33:
                    z2 = false;
                    Y53.a(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 34:
                    z2 = false;
                    Y53.b(iArr[i13], (List) unsafe.getObject(obj, j), rf1, false);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 35:
                    z3 = true;
                    Y53.v(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 36:
                    z3 = true;
                    Y53.z(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 37:
                    z3 = true;
                    Y53.B(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 38:
                    z3 = true;
                    Y53.d(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 39:
                    z3 = true;
                    Y53.A(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 40:
                    z3 = true;
                    Y53.y(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 41:
                    z3 = true;
                    Y53.x(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 42:
                    z3 = true;
                    Y53.u(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 43:
                    z3 = true;
                    Y53.c(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 44:
                    z3 = true;
                    Y53.w(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 45:
                    z3 = true;
                    Y53.C(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 46:
                    z3 = true;
                    Y53.D(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 47:
                    z3 = true;
                    Y53.a(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 48:
                    z3 = true;
                    Y53.b(iArr[i13], (List) unsafe.getObject(obj, j), rf1, true);
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 49:
                    i8 = iArr[i13];
                    list4 = (List) unsafe.getObject(obj, j);
                    t53C2 = c4609h53.C(i13);
                    C7191qj1 c7191qj8 = Y53.a;
                    if (list4 != null) {
                        while (i9 < list4.size()) {
                            rf1.W(i8, list4.get(i9), t53C2);
                        }
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        int i19 = i13 / 3;
                        AbstractC9355yo2.m(c4609h53.b[i19 + i19]);
                        throw null;
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 51:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.R(i14, ((Double) S63.i(j, obj)).doubleValue());
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 52:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.V(((Float) S63.i(j, obj)).floatValue(), i14);
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 53:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.Y(i14, A(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 54:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.N(i14, A(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 55:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.X(i14, w(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 56:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.U(i14, A(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 57:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.T(i14, w(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 58:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.O(i14, ((Boolean) S63.i(j, obj)).booleanValue());
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 59:
                    if (c4609h53.s(obj, i14, i13)) {
                        object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof String) {
                            ((C3528d33) rf1.P).n(i14, (String) object2);
                        } else {
                            rf1.P(i14, (X23) object2);
                        }
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 60:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.Z(i14, unsafe.getObject(obj, j), c4609h53.C(i13));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 61:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.P(i14, (X23) unsafe.getObject(obj, j));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 62:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.M(i14, w(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 63:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.S(i14, w(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 64:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.b0(i14, w(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 65:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.c0(i14, A(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 66:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.J(i14, w(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 67:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.K(i14, A(j, obj));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                case 68:
                    if (c4609h53.s(obj, i14, i13)) {
                        rf1.W(i14, unsafe.getObject(obj, j), c4609h53.C(i13));
                    }
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
                default:
                    i13 += 3;
                    c4609h53 = this;
                    entry = entry2;
                    i12 = i2;
                    i10 = 1048575;
                    i11 = i;
                    break;
            }
        }
    }

    @Override // defpackage.T53
    public final void d(Object obj, Object obj2) {
        if (!r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                Y53.t(obj, obj2);
                if (this.f) {
                    Y53.s(obj, obj2);
                    return;
                }
                return;
            }
            int iZ = z(i);
            int i2 = iZ & 1048575;
            int iY = y(iZ);
            int i3 = iArr[i];
            long j = i2;
            switch (iY) {
                case 0:
                    if (p(i, obj2)) {
                        S63.l(obj, j, S63.c.v(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 1:
                    if (p(i, obj2)) {
                        S63.m(obj, j, S63.c.w(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 2:
                    if (p(i, obj2)) {
                        S63.o(obj, j, S63.g(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 3:
                    if (p(i, obj2)) {
                        S63.o(obj, j, S63.g(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 4:
                    if (p(i, obj2)) {
                        S63.n(j, obj, S63.f(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 5:
                    if (p(i, obj2)) {
                        S63.o(obj, j, S63.g(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 6:
                    if (p(i, obj2)) {
                        S63.n(j, obj, S63.f(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 7:
                    if (p(i, obj2)) {
                        S63.k(obj, j, S63.c.B(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 8:
                    if (p(i, obj2)) {
                        S63.p(obj, j, S63.i(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 9:
                    j(i, obj, obj2);
                    break;
                case 10:
                    if (p(i, obj2)) {
                        S63.p(obj, j, S63.i(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 11:
                    if (p(i, obj2)) {
                        S63.n(j, obj, S63.f(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 12:
                    if (p(i, obj2)) {
                        S63.n(j, obj, S63.f(j, obj2));
                        l(i, obj);
                    }
                    break;
                case TYPE_UINT32_VALUE:
                    if (p(i, obj2)) {
                        S63.n(j, obj, S63.f(j, obj2));
                        l(i, obj);
                    }
                    break;
                case TYPE_ENUM_VALUE:
                    if (p(i, obj2)) {
                        S63.o(obj, j, S63.g(j, obj2));
                        l(i, obj);
                    }
                    break;
                case TYPE_SFIXED32_VALUE:
                    if (p(i, obj2)) {
                        S63.n(j, obj, S63.f(j, obj2));
                        l(i, obj);
                    }
                    break;
                case 16:
                    if (p(i, obj2)) {
                        S63.o(obj, j, S63.g(j, obj2));
                        l(i, obj);
                    }
                    break;
                case TYPE_SINT32_VALUE:
                    j(i, obj, obj2);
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
                    InterfaceC5138j43 interfaceC5138j43B = (InterfaceC5138j43) S63.i(j, obj);
                    InterfaceC5138j43 interfaceC5138j43 = (InterfaceC5138j43) S63.i(j, obj2);
                    int size = interfaceC5138j43B.size();
                    int size2 = interfaceC5138j43.size();
                    if (size > 0 && size2 > 0) {
                        if (!((AbstractC8879x23) interfaceC5138j43B).O) {
                            interfaceC5138j43B = interfaceC5138j43B.b(size2 + size);
                        }
                        interfaceC5138j43B.addAll(interfaceC5138j43);
                    }
                    if (size > 0) {
                        interfaceC5138j43 = interfaceC5138j43B;
                    }
                    S63.p(obj, j, interfaceC5138j43);
                    break;
                case 50:
                    C7191qj1 c7191qj1 = Y53.a;
                    S63.p(obj, j, C7324rE0.J(S63.i(j, obj), S63.i(j, obj2)));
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
                    if (s(obj2, i3, i)) {
                        S63.p(obj, j, S63.i(j, obj2));
                        S63.n(iArr[i + 2] & 1048575, obj, i3);
                    }
                    break;
                case 60:
                    k(i, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (s(obj2, i3, i)) {
                        S63.p(obj, j, S63.i(j, obj2));
                        S63.n(iArr[i + 2] & 1048575, obj, i3);
                    }
                    break;
                case 68:
                    k(i, obj, obj2);
                    break;
            }
            i += 3;
        }
    }

    @Override // defpackage.T53
    public final Object e() {
        return (W33) ((W33) this.e).m(4, null);
    }

    @Override // defpackage.T53
    public final void f(Object obj, byte[] bArr, int i, int i2, D23 d23) throws C6746p43 {
        t(obj, bArr, i, i2, 0, d23);
    }

    @Override // defpackage.T53
    public final boolean g(Object obj, Object obj2) {
        boolean zE;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                if (!((W33) obj).zzc.equals(((W33) obj2).zzc)) {
                    return false;
                }
                if (this.f) {
                    return ((P33) obj).zzb.equals(((P33) obj2).zzb);
                }
                return true;
            }
            int iZ = z(i);
            long j = iZ & 1048575;
            switch (y(iZ)) {
                case 0:
                    if (o(i, obj, obj2)) {
                        P63 p63 = S63.c;
                        if (Double.doubleToLongBits(p63.v(j, obj)) == Double.doubleToLongBits(p63.v(j, obj2))) {
                            continue;
                            i += 3;
                            break;
                        }
                    }
                    return false;
                case 1:
                    if (o(i, obj, obj2)) {
                        P63 p64 = S63.c;
                        if (Float.floatToIntBits(p64.w(j, obj)) == Float.floatToIntBits(p64.w(j, obj2))) {
                            continue;
                            i += 3;
                            break;
                        }
                    }
                    return false;
                case 2:
                    if (!o(i, obj, obj2) || S63.g(j, obj) != S63.g(j, obj2)) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case 3:
                    if (!o(i, obj, obj2) || S63.g(j, obj) != S63.g(j, obj2)) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case 4:
                    if (!o(i, obj, obj2) || S63.f(j, obj) != S63.f(j, obj2)) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case 5:
                    if (!o(i, obj, obj2) || S63.g(j, obj) != S63.g(j, obj2)) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case 6:
                    if (!o(i, obj, obj2) || S63.f(j, obj) != S63.f(j, obj2)) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case 7:
                    if (o(i, obj, obj2)) {
                        P63 p65 = S63.c;
                        if (p65.B(j, obj) == p65.B(j, obj2)) {
                            continue;
                            i += 3;
                            break;
                        }
                    }
                    return false;
                case 8:
                    if (!o(i, obj, obj2) || !Y53.e(S63.i(j, obj), S63.i(j, obj2))) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case 9:
                    if (!o(i, obj, obj2) || !Y53.e(S63.i(j, obj), S63.i(j, obj2))) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case 10:
                    if (!o(i, obj, obj2) || !Y53.e(S63.i(j, obj), S63.i(j, obj2))) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case 11:
                    if (!o(i, obj, obj2) || S63.f(j, obj) != S63.f(j, obj2)) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case 12:
                    if (!o(i, obj, obj2) || S63.f(j, obj) != S63.f(j, obj2)) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case TYPE_UINT32_VALUE:
                    if (!o(i, obj, obj2) || S63.f(j, obj) != S63.f(j, obj2)) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case TYPE_ENUM_VALUE:
                    if (!o(i, obj, obj2) || S63.g(j, obj) != S63.g(j, obj2)) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case TYPE_SFIXED32_VALUE:
                    if (!o(i, obj, obj2) || S63.f(j, obj) != S63.f(j, obj2)) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case 16:
                    if (!o(i, obj, obj2) || S63.g(j, obj) != S63.g(j, obj2)) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                case TYPE_SINT32_VALUE:
                    if (!o(i, obj, obj2) || !Y53.e(S63.i(j, obj), S63.i(j, obj2))) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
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
                    zE = Y53.e(S63.i(j, obj), S63.i(j, obj2));
                    break;
                case 50:
                    zE = Y53.e(S63.i(j, obj), S63.i(j, obj2));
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
                    if (S63.f(j2, obj) != S63.f(j2, obj2) || !Y53.e(S63.i(j, obj), S63.i(j, obj2))) {
                        return false;
                    }
                    continue;
                    i += 3;
                    break;
                    break;
                default:
                    continue;
                    i += 3;
                    break;
            }
            if (!zE) {
                return false;
            }
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca A[LOOP:1: B:45:0x00b9->B:50:0x00ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ee A[SYNTHETIC] */
    @Override // defpackage.T53
    public final boolean h(Object obj) {
        int i;
        int i2;
        List list;
        T53 t53C;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.h) {
            int i7 = this.g[i5];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int iZ = z(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = m.getInt(obj, i10);
                }
                i2 = i4;
                i = i10;
            } else {
                i = i6;
                i2 = i4;
            }
            if ((268435456 & iZ) != 0 && !q(obj, i7, i, i2, i11)) {
                return false;
            }
            int iY = y(iZ);
            if (iY == 9 || iY == 17) {
                if (q(obj, i7, i, i2, i11) && !C(i7).h(S63.i(iZ & 1048575, obj))) {
                    return false;
                }
            } else if (iY == 27) {
                list = (List) S63.i(iZ & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    t53C = C(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!t53C.h(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iY == 60 || iY == 68) {
                if (s(obj, i8, i7) && !C(i7).h(S63.i(iZ & 1048575, obj))) {
                    return false;
                }
            } else if (iY == 49) {
                list = (List) S63.i(iZ & 1048575, obj);
                if (list.isEmpty()) {
                    t53C = C(i7);
                    while (i3 < list.size()) {
                        if (!t53C.h(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iY == 50 && !((O43) S63.i(iZ & 1048575, obj)).isEmpty()) {
                int i12 = i7 / 3;
                AbstractC9355yo2.m(this.b[i12 + i12]);
                throw null;
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        return !this.f || ((P33) obj).zzb.f();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[PHI: r1
  0x00db: PHI (r1v35 int) = (r1v11 int), (r1v36 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.T53
    public final int i(Object obj) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                int iHashCode = ((W33) obj).zzc.hashCode() + (i6 * 53);
                if (!this.f) {
                    return iHashCode;
                }
                return ((P33) obj).zzb.a.hashCode() + (iHashCode * 53);
            }
            int iZ = z(i5);
            int i7 = 1048575 & iZ;
            int iY = y(iZ);
            int i8 = iArr[i5];
            long j = i7;
            int i9 = 1237;
            int iHashCode2 = 37;
            switch (iY) {
                case 0:
                    i = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(S63.c.v(j, obj));
                    Charset charset = AbstractC5674l43.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(S63.c.w(j, obj));
                    i6 = iFloatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    jDoubleToLongBits = S63.g(j, obj);
                    Charset charset2 = AbstractC5674l43.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    jDoubleToLongBits = S63.g(j, obj);
                    Charset charset3 = AbstractC5674l43.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    iFloatToIntBits = S63.f(j, obj);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    jDoubleToLongBits = S63.g(j, obj);
                    Charset charset4 = AbstractC5674l43.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    iFloatToIntBits = S63.f(j, obj);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean zB = S63.c.B(j, obj);
                    Charset charset5 = AbstractC5674l43.a;
                    if (zB) {
                        i9 = 1231;
                    }
                    i6 = i9 + i3;
                    break;
                case 8:
                    i2 = i6 * 53;
                    iFloatToIntBits = ((String) S63.i(j, obj)).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object objI = S63.i(j, obj);
                    if (objI != null) {
                        iHashCode2 = objI.hashCode();
                    }
                    i6 = i4 + iHashCode2;
                    break;
                case 10:
                    i2 = i6 * 53;
                    iFloatToIntBits = S63.i(j, obj).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    iFloatToIntBits = S63.f(j, obj);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    iFloatToIntBits = S63.f(j, obj);
                    i6 = iFloatToIntBits + i2;
                    break;
                case TYPE_UINT32_VALUE:
                    i2 = i6 * 53;
                    iFloatToIntBits = S63.f(j, obj);
                    i6 = iFloatToIntBits + i2;
                    break;
                case TYPE_ENUM_VALUE:
                    i = i6 * 53;
                    jDoubleToLongBits = S63.g(j, obj);
                    Charset charset6 = AbstractC5674l43.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case TYPE_SFIXED32_VALUE:
                    i2 = i6 * 53;
                    iFloatToIntBits = S63.f(j, obj);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    jDoubleToLongBits = S63.g(j, obj);
                    Charset charset7 = AbstractC5674l43.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case TYPE_SINT32_VALUE:
                    i4 = i6 * 53;
                    Object objI2 = S63.i(j, obj);
                    if (objI2 != null) {
                        iHashCode2 = objI2.hashCode();
                    }
                    i6 = i4 + iHashCode2;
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
                    i2 = i6 * 53;
                    iFloatToIntBits = S63.i(j, obj).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    iFloatToIntBits = S63.i(j, obj).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 51:
                    if (s(obj, i8, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) S63.i(j, obj)).doubleValue());
                        Charset charset8 = AbstractC5674l43.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (s(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) S63.i(j, obj)).floatValue());
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 53:
                    if (s(obj, i8, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = A(j, obj);
                        Charset charset9 = AbstractC5674l43.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (s(obj, i8, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = A(j, obj);
                        Charset charset10 = AbstractC5674l43.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (s(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = w(j, obj);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 56:
                    if (s(obj, i8, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = A(j, obj);
                        Charset charset11 = AbstractC5674l43.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (s(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = w(j, obj);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 58:
                    if (s(obj, i8, i5)) {
                        i3 = i6 * 53;
                        boolean zBooleanValue = ((Boolean) S63.i(j, obj)).booleanValue();
                        Charset charset12 = AbstractC5674l43.a;
                        if (zBooleanValue) {
                            i9 = 1231;
                        }
                        i6 = i9 + i3;
                    }
                    break;
                case 59:
                    if (s(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = ((String) S63.i(j, obj)).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 60:
                    if (s(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = S63.i(j, obj).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 61:
                    if (s(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = S63.i(j, obj).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 62:
                    if (s(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = w(j, obj);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 63:
                    if (s(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = w(j, obj);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 64:
                    if (s(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = w(j, obj);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 65:
                    if (s(obj, i8, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = A(j, obj);
                        Charset charset13 = AbstractC5674l43.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (s(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = w(j, obj);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 67:
                    if (s(obj, i8, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = A(j, obj);
                        Charset charset14 = AbstractC5674l43.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (s(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = S63.i(j, obj).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
            }
            i5 += 3;
        }
    }

    public final void j(int i, Object obj, Object obj2) {
        if (p(i, obj2)) {
            int iZ = z(i) & 1048575;
            Unsafe unsafe = m;
            long j = iZ;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(AbstractC6079mb1.c(this.a[i], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            T53 t53C = C(i);
            if (!p(i, obj)) {
                if (r(object)) {
                    Object objE = t53C.e();
                    t53C.d(objE, object);
                    unsafe.putObject(obj, j, objE);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                l(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!r(object2)) {
                Object objE2 = t53C.e();
                t53C.d(objE2, object2);
                unsafe.putObject(obj, j, objE2);
                object2 = objE2;
            }
            t53C.d(object2, object);
        }
    }

    public final void k(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (s(obj2, i2, i)) {
            int iZ = z(i) & 1048575;
            Unsafe unsafe = m;
            long j = iZ;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(AbstractC6079mb1.c(iArr[i], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            T53 t53C = C(i);
            if (!s(obj, i2, i)) {
                if (r(object)) {
                    Object objE = t53C.e();
                    t53C.d(objE, object);
                    unsafe.putObject(obj, j, objE);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                S63.n(iArr[i + 2] & 1048575, obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!r(object2)) {
                Object objE2 = t53C.e();
                t53C.d(objE2, object2);
                unsafe.putObject(obj, j, objE2);
                object2 = objE2;
            }
            t53C.d(object2, object);
        }
    }

    public final void l(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        S63.n(j, obj, (1 << (i2 >>> 20)) | S63.f(j, obj));
    }

    public final void m(int i, Object obj, Object obj2) {
        m.putObject(obj, z(i) & 1048575, obj2);
        l(i, obj);
    }

    public final void n(Object obj, int i, int i2, Object obj2) {
        m.putObject(obj, z(i2) & 1048575, obj2);
        S63.n(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final boolean o(int i, Object obj, Object obj2) {
        return p(i, obj) == p(i, obj2);
    }

    public final boolean p(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return ((1 << (i2 >>> 20)) & S63.f(j, obj)) != 0;
        }
        int iZ = z(i);
        long j2 = iZ & 1048575;
        switch (y(iZ)) {
            case 0:
                return Double.doubleToRawLongBits(S63.c.v(j2, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(S63.c.w(j2, obj)) != 0;
            case 2:
                return S63.g(j2, obj) != 0;
            case 3:
                return S63.g(j2, obj) != 0;
            case 4:
                return S63.f(j2, obj) != 0;
            case 5:
                return S63.g(j2, obj) != 0;
            case 6:
                return S63.f(j2, obj) != 0;
            case 7:
                return S63.c.B(j2, obj);
            case 8:
                Object objI = S63.i(j2, obj);
                if (objI instanceof String) {
                    return !((String) objI).isEmpty();
                }
                if (objI instanceof X23) {
                    return !X23.P.equals(objI);
                }
                throw new IllegalArgumentException();
            case 9:
                return S63.i(j2, obj) != null;
            case 10:
                return !X23.P.equals(S63.i(j2, obj));
            case 11:
                return S63.f(j2, obj) != 0;
            case 12:
                return S63.f(j2, obj) != 0;
            case TYPE_UINT32_VALUE:
                return S63.f(j2, obj) != 0;
            case TYPE_ENUM_VALUE:
                return S63.g(j2, obj) != 0;
            case TYPE_SFIXED32_VALUE:
                return S63.f(j2, obj) != 0;
            case 16:
                return S63.g(j2, obj) != 0;
            case TYPE_SINT32_VALUE:
                return S63.i(j2, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean q(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return p(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean s(Object obj, int i, int i2) {
        return S63.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x02de  */
    /* JADX WARN: Code duplicated, block: B:105:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:109:0x0302  */
    /* JADX WARN: Code duplicated, block: B:113:0x031e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0322  */
    /* JADX WARN: Code duplicated, block: B:124:0x0379  */
    /* JADX WARN: Code duplicated, block: B:132:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:133:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:161:0x0502  */
    /* JADX WARN: Code duplicated, block: B:164:0x050b  */
    /* JADX WARN: Code duplicated, block: B:172:0x058c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0597  */
    /* JADX WARN: Code duplicated, block: B:177:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:180:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:182:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:184:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:186:0x05dd A[LOOP:2: B:183:0x05d0->B:186:0x05dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x061b  */
    /* JADX WARN: Code duplicated, block: B:192:0x0631  */
    /* JADX WARN: Code duplicated, block: B:194:0x063d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0649 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x0656 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:207:0x0670  */
    /* JADX WARN: Code duplicated, block: B:209:0x067c  */
    /* JADX WARN: Code duplicated, block: B:211:0x0687 A[LOOP:3: B:210:0x0685->B:211:0x0687, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x069f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:219:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:221:0x06ba A[LOOP:4: B:218:0x06b0->B:221:0x06ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:222:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:224:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:225:0x06d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:226:0x06db  */
    /* JADX WARN: Code duplicated, block: B:229:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:231:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:233:0x070d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x070f  */
    /* JADX WARN: Code duplicated, block: B:236:0x071a  */
    /* JADX WARN: Code duplicated, block: B:240:0x0732  */
    /* JADX WARN: Code duplicated, block: B:241:0x073a  */
    /* JADX WARN: Code duplicated, block: B:244:0x0753  */
    /* JADX WARN: Code duplicated, block: B:245:0x0761  */
    /* JADX WARN: Code duplicated, block: B:247:0x076f  */
    /* JADX WARN: Code duplicated, block: B:249:0x0777  */
    /* JADX WARN: Code duplicated, block: B:251:0x077b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x077d  */
    /* JADX WARN: Code duplicated, block: B:253:0x0783  */
    /* JADX WARN: Code duplicated, block: B:256:0x078d  */
    /* JADX WARN: Code duplicated, block: B:258:0x0795  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:260:0x079d  */
    /* JADX WARN: Code duplicated, block: B:262:0x07a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:274:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:276:0x07db  */
    /* JADX WARN: Code duplicated, block: B:278:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:279:0x0813  */
    /* JADX WARN: Code duplicated, block: B:280:0x081e  */
    /* JADX WARN: Code duplicated, block: B:282:0x0834  */
    /* JADX WARN: Code duplicated, block: B:284:0x083c  */
    /* JADX WARN: Code duplicated, block: B:286:0x0846 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:287:0x0848  */
    /* JADX WARN: Code duplicated, block: B:288:0x084e  */
    /* JADX WARN: Code duplicated, block: B:291:0x085d  */
    /* JADX WARN: Code duplicated, block: B:293:0x0865  */
    /* JADX WARN: Code duplicated, block: B:295:0x086d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:303:0x088e  */
    /* JADX WARN: Code duplicated, block: B:305:0x089a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:306:0x089c  */
    /* JADX WARN: Code duplicated, block: B:307:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:309:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:312:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:314:0x08bd  */
    /* JADX WARN: Code duplicated, block: B:316:0x08c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:329:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:331:0x0901  */
    /* JADX WARN: Code duplicated, block: B:333:0x0916  */
    /* JADX WARN: Code duplicated, block: B:335:0x0922 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:341:0x0932 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:342:0x0934 A[PHI: r0 r4 r6 r8 r11 r12 r13 r14 r16 r24 r33
  0x0934: PHI (r0v34 int) = (r0v29 int), (r0v30 int), (r0v32 int), (r0v36 int) binds: [B:378:0x09e7, B:371:0x09c1, B:355:0x0971, B:341:0x0932] A[DONT_GENERATE, DONT_INLINE]
  0x0934: PHI (r4v28 int) = (r4v23 int), (r4v26 int), (r4v27 int), (r4v31 int) binds: [B:378:0x09e7, B:371:0x09c1, B:355:0x0971, B:341:0x0932] A[DONT_GENERATE, DONT_INLINE]
  0x0934: PHI (r6v31 byte[]) = (r6v27 byte[]), (r6v29 byte[]), (r6v30 byte[]), (r6v33 byte[]) binds: [B:378:0x09e7, B:371:0x09c1, B:355:0x0971, B:341:0x0932] A[DONT_GENERATE, DONT_INLINE]
  0x0934: PHI (r8v61 int) = (r8v58 int), (r8v59 int), (r8v60 int), (r8v63 int) binds: [B:378:0x09e7, B:371:0x09c1, B:355:0x0971, B:341:0x0932] A[DONT_GENERATE, DONT_INLINE]
  0x0934: PHI (r11v36 boolean) = (r11v33 boolean), (r11v34 boolean), (r11v35 boolean), (r11v38 boolean) binds: [B:378:0x09e7, B:371:0x09c1, B:355:0x0971, B:341:0x0932] A[DONT_GENERATE, DONT_INLINE]
  0x0934: PHI (r12v49 int) = (r12v46 int), (r12v47 int), (r12v48 int), (r12v51 int) binds: [B:378:0x09e7, B:371:0x09c1, B:355:0x0971, B:341:0x0932] A[DONT_GENERATE, DONT_INLINE]
  0x0934: PHI (r13v73 sun.misc.Unsafe) = (r13v70 sun.misc.Unsafe), (r13v71 sun.misc.Unsafe), (r13v72 sun.misc.Unsafe), (r13v75 sun.misc.Unsafe) binds: [B:378:0x09e7, B:371:0x09c1, B:355:0x0971, B:341:0x0932] A[DONT_GENERATE, DONT_INLINE]
  0x0934: PHI (r14v47 D23) = (r14v44 D23), (r14v45 D23), (r14v46 D23), (r14v49 D23) binds: [B:378:0x09e7, B:371:0x09c1, B:355:0x0971, B:341:0x0932] A[DONT_GENERATE, DONT_INLINE]
  0x0934: PHI (r16v64 int[]) = (r16v61 int[]), (r16v62 int[]), (r16v63 int[]), (r16v66 int[]) binds: [B:378:0x09e7, B:371:0x09c1, B:355:0x0971, B:341:0x0932] A[DONT_GENERATE, DONT_INLINE]
  0x0934: PHI (r24v14 java.lang.Object[]) = (r24v11 java.lang.Object[]), (r24v12 java.lang.Object[]), (r24v13 java.lang.Object[]), (r24v16 java.lang.Object[]) binds: [B:378:0x09e7, B:371:0x09c1, B:355:0x0971, B:341:0x0932] A[DONT_GENERATE, DONT_INLINE]
  0x0934: PHI (r33v9 int) = (r33v6 int), (r33v7 int), (r33v8 int), (r33v11 int) binds: [B:378:0x09e7, B:371:0x09c1, B:355:0x0971, B:341:0x0932] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:345:0x093d  */
    /* JADX WARN: Code duplicated, block: B:347:0x0952  */
    /* JADX WARN: Code duplicated, block: B:349:0x095d A[LOOP:9: B:348:0x095b->B:349:0x095d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:354:0x0970  */
    /* JADX WARN: Code duplicated, block: B:356:0x0973  */
    /* JADX WARN: Code duplicated, block: B:358:0x0980  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:360:0x0988 A[LOOP:10: B:357:0x097e->B:360:0x0988, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:361:0x0992  */
    /* JADX WARN: Code duplicated, block: B:363:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:365:0x09b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:371:0x09c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:375:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:377:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:378:0x09e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:379:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:380:0x09fb  */
    /* JADX WARN: Code duplicated, block: B:382:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:384:0x0a1c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:390:0x0a2a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:394:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:396:0x0a4a  */
    /* JADX WARN: Code duplicated, block: B:398:0x0a55 A[LOOP:11: B:397:0x0a53->B:398:0x0a55, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:403:0x0a6d  */
    /* JADX WARN: Code duplicated, block: B:405:0x0a70  */
    /* JADX WARN: Code duplicated, block: B:407:0x0a81  */
    /* JADX WARN: Code duplicated, block: B:409:0x0a89 A[LOOP:12: B:406:0x0a7f->B:409:0x0a89, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:410:0x0a97  */
    /* JADX WARN: Code duplicated, block: B:412:0x0aac  */
    /* JADX WARN: Code duplicated, block: B:414:0x0ab8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:420:0x0ac9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:421:0x0acb A[PHI: r0 r4 r7 r8 r10 r11 r12 r13 r14 r16 r24 r33
  0x0acb: PHI (r0v54 int) = (r0v21 int), (r0v25 int), (r0v27 int), (r0v38 int), (r12v42 int), (r12v42 int), (r0v59 int) binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]
  0x0acb: PHI (r4v57 byte[]) = (r4v20 byte[]), (r4v21 byte[]), (r4v22 byte[]), (r4v32 byte[]), (r4v38 byte[]), (r4v55 byte[]), (r4v61 byte[]) binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]
  0x0acb: PHI (r7v21 java.lang.Object) = 
  (r7v1 java.lang.Object)
  (r7v1 java.lang.Object)
  (r7v1 java.lang.Object)
  (r7v1 java.lang.Object)
  (r7v1 java.lang.Object)
  (r37v0 java.lang.Object A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
  (r7v26 java.lang.Object)
 binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]
  0x0acb: PHI (r8v85 int) = (r8v55 int), (r8v56 int), (r8v57 int), (r8v64 int), (r8v75 int), (r8v82 int), (r8v91 int) binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]
  0x0acb: PHI (r10v75 int) = (r10v46 int), (r10v47 int), (r10v48 int), (r10v52 int), (r10v65 int), (r10v72 int), (r10v81 int) binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]
  0x0acb: PHI (r11v57 boolean) = 
  (r11v30 boolean)
  (r11v31 boolean)
  (r11v32 boolean)
  (r11v39 boolean)
  (r11v47 boolean)
  (r11v54 boolean)
  (r11v61 boolean)
 binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]
  0x0acb: PHI (r12v63 int) = (r12v43 int), (r12v44 int), (r12v45 int), (r12v52 int), (r14v40 int), (r14v40 int), (r12v67 int) binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]
  0x0acb: PHI (r13v87 sun.misc.Unsafe) = 
  (r13v67 sun.misc.Unsafe)
  (r13v68 sun.misc.Unsafe)
  (r13v69 sun.misc.Unsafe)
  (r13v76 sun.misc.Unsafe)
  (r13v81 sun.misc.Unsafe)
  (r16v57 sun.misc.Unsafe)
  (r13v91 sun.misc.Unsafe)
 binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]
  0x0acb: PHI (r14v57 D23) = (r14v41 D23), (r14v42 D23), (r14v43 D23), (r14v50 D23), (r14v54 D23), (r14v56 D23), (r14v62 D23) binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]
  0x0acb: PHI (r16v77 int[]) = (r16v58 int[]), (r16v59 int[]), (r16v60 int[]), (r16v67 int[]), (r20v5 int[]), (r20v5 int[]), (r16v83 int[]) binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]
  0x0acb: PHI (r24v28 java.lang.Object[]) = 
  (r24v8 java.lang.Object[])
  (r24v9 java.lang.Object[])
  (r24v10 java.lang.Object[])
  (r24v17 java.lang.Object[])
  (r24v20 java.lang.Object[])
  (r24v25 java.lang.Object[])
  (r24v32 java.lang.Object[])
 binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]
  0x0acb: PHI (r33v22 int) = (r33v3 int), (r33v4 int), (r33v5 int), (r33v12 int), (r13v66 int), (r13v66 int), (r33v26 int) binds: [B:420:0x0ac9, B:404:0x0a6e, B:390:0x0a2a, B:330:0x08fe, B:275:0x07d4, B:204:0x0663, B:191:0x061b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:434:0x0b25  */
    /* JADX WARN: Code duplicated, block: B:438:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:440:0x0b51 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:441:0x0b5b  */
    /* JADX WARN: Code duplicated, block: B:443:0x0b5e  */
    /* JADX WARN: Code duplicated, block: B:444:0x0b8d  */
    /* JADX WARN: Code duplicated, block: B:445:0x0b90  */
    /* JADX WARN: Code duplicated, block: B:447:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:451:0x0bbc  */
    /* JADX WARN: Code duplicated, block: B:453:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:454:0x0bdf  */
    /* JADX WARN: Code duplicated, block: B:456:0x0bed  */
    /* JADX WARN: Code duplicated, block: B:462:0x0c0d  */
    /* JADX WARN: Code duplicated, block: B:463:0x0c18  */
    /* JADX WARN: Code duplicated, block: B:465:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:466:0x0c35  */
    /* JADX WARN: Code duplicated, block: B:468:0x0c44  */
    /* JADX WARN: Code duplicated, block: B:469:0x0c65  */
    /* JADX WARN: Code duplicated, block: B:470:0x0c69  */
    /* JADX WARN: Code duplicated, block: B:472:0x0c76  */
    /* JADX WARN: Code duplicated, block: B:474:0x0c7e  */
    /* JADX WARN: Code duplicated, block: B:475:0x0c82  */
    /* JADX WARN: Code duplicated, block: B:484:0x0ca5  */
    /* JADX WARN: Code duplicated, block: B:486:0x0caf  */
    /* JADX WARN: Code duplicated, block: B:488:0x0cba  */
    /* JADX WARN: Code duplicated, block: B:489:0x0cbc  */
    /* JADX WARN: Code duplicated, block: B:491:0x0cca  */
    /* JADX WARN: Code duplicated, block: B:493:0x0cd5  */
    /* JADX WARN: Code duplicated, block: B:495:0x0ce8  */
    /* JADX WARN: Code duplicated, block: B:497:0x0cf3  */
    /* JADX WARN: Code duplicated, block: B:498:0x0d04  */
    /* JADX WARN: Code duplicated, block: B:500:0x0d0e  */
    /* JADX WARN: Code duplicated, block: B:501:0x0d1f  */
    /* JADX WARN: Code duplicated, block: B:503:0x0d29  */
    /* JADX WARN: Code duplicated, block: B:504:0x0d3b  */
    /* JADX WARN: Code duplicated, block: B:506:0x0d46  */
    /* JADX WARN: Code duplicated, block: B:507:0x0d5b  */
    /* JADX WARN: Code duplicated, block: B:509:0x0d66  */
    /* JADX WARN: Code duplicated, block: B:510:0x0d7c A[PHI: r8 r10 r13 r15 r34 r39
  0x0d7c: PHI (r8v122 int) = 
  (r8v100 int)
  (r8v101 int)
  (r8v102 int)
  (r8v103 int)
  (r8v104 int)
  (r8v106 int)
  (r8v107 int)
  (r8v108 int)
  (r8v113 int)
  (r8v123 int)
 binds: [B:508:0x0d64, B:505:0x0d44, B:502:0x0d27, B:499:0x0d0c, B:496:0x0cf1, B:492:0x0cd3, B:485:0x0cad, B:471:0x0c74, B:450:0x0bb8, B:440:0x0b51] A[DONT_GENERATE, DONT_INLINE]
  0x0d7c: PHI (r10v109 D23) = 
  (r10v88 D23)
  (r10v89 D23)
  (r10v90 D23)
  (r10v91 D23)
  (r10v92 D23)
  (r10v94 D23)
  (r10v95 D23)
  (r10v96 D23)
  (r10v101 D23)
  (r10v110 D23)
 binds: [B:508:0x0d64, B:505:0x0d44, B:502:0x0d27, B:499:0x0d0c, B:496:0x0cf1, B:492:0x0cd3, B:485:0x0cad, B:471:0x0c74, B:450:0x0bb8, B:440:0x0b51] A[DONT_GENERATE, DONT_INLINE]
  0x0d7c: PHI (r13v121 int) = 
  (r13v93 int)
  (r13v94 int)
  (r13v95 int)
  (r13v96 int)
  (r13v97 int)
  (r13v99 int)
  (r13v100 int)
  (r13v101 int)
  (r13v111 int)
  (r13v122 int)
 binds: [B:508:0x0d64, B:505:0x0d44, B:502:0x0d27, B:499:0x0d0c, B:496:0x0cf1, B:492:0x0cd3, B:485:0x0cad, B:471:0x0c74, B:450:0x0bb8, B:440:0x0b51] A[DONT_GENERATE, DONT_INLINE]
  0x0d7c: PHI (r15v49 int) = 
  (r15v28 int)
  (r15v29 int)
  (r15v30 int)
  (r15v31 int)
  (r15v32 int)
  (r15v34 int)
  (r15v35 int)
  (r15v36 int)
  (r15v41 int)
  (r15v50 int)
 binds: [B:508:0x0d64, B:505:0x0d44, B:502:0x0d27, B:499:0x0d0c, B:496:0x0cf1, B:492:0x0cd3, B:485:0x0cad, B:471:0x0c74, B:450:0x0bb8, B:440:0x0b51] A[DONT_GENERATE, DONT_INLINE]
  0x0d7c: PHI (r34v25 sun.misc.Unsafe) = 
  (r34v6 sun.misc.Unsafe)
  (r34v7 sun.misc.Unsafe)
  (r34v8 sun.misc.Unsafe)
  (r34v9 sun.misc.Unsafe)
  (r34v10 sun.misc.Unsafe)
  (r34v12 sun.misc.Unsafe)
  (r34v13 sun.misc.Unsafe)
  (r34v14 sun.misc.Unsafe)
  (r34v19 sun.misc.Unsafe)
  (r34v26 sun.misc.Unsafe)
 binds: [B:508:0x0d64, B:505:0x0d44, B:502:0x0d27, B:499:0x0d0c, B:496:0x0cf1, B:492:0x0cd3, B:485:0x0cad, B:471:0x0c74, B:450:0x0bb8, B:440:0x0b51] A[DONT_GENERATE, DONT_INLINE]
  0x0d7c: PHI (r39v19 int) = 
  (r39v14 int)
  (r39v14 int)
  (r39v14 int)
  (r39v14 int)
  (r39v14 int)
  (r39v14 int)
  (r39v14 int)
  (r39v14 int)
  (r39v16 int)
  (r39v14 int)
 binds: [B:508:0x0d64, B:505:0x0d44, B:502:0x0d27, B:499:0x0d0c, B:496:0x0cf1, B:492:0x0cd3, B:485:0x0cad, B:471:0x0c74, B:450:0x0bb8, B:440:0x0b51] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:519:0x0db0  */
    /* JADX WARN: Code duplicated, block: B:521:0x0dba  */
    /* JADX WARN: Code duplicated, block: B:523:0x0dd0  */
    /* JADX WARN: Code duplicated, block: B:560:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:561:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:563:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:564:0x020d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:566:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:0x03af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:0x03df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x03fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:570:0x042c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:571:0x0446 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:572:0x047e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x049f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:0x04f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x0652 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x064c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:0x0669 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:578:0x0699 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:0x07c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x07bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:581:0x07b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x07b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:583:0x0888 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:584:0x087e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x08f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x08ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x08e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:588:0x08de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x092e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:590:0x0928 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x0936 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x096a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x09bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x09b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x09c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x0a26 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x0a20 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x0a2e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x0a67 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:600:0x0ac1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x0abb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x0aec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x0ace A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x0b10 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x0d7f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x04d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x021a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x0251 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x03a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x03d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x03eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x041e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x0438 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x046f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x048f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x0371 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x0355 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x02ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x0318 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x033e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x04bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x04bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x04bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x04bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x04bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x04bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x04bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x0565 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x054c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x04f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x0af7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x0ae1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x0577 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x0b0d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x0d95 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x05fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x060a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x07bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x07a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:0x07a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x0884 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:0x0873 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:0x086f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:0x0884 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:0x08cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:0x08c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:0x0924 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:0x0acc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x02d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:0x02b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0264  */
    /* JADX WARN: Code duplicated, block: B:78:0x026c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0270  */
    /* JADX WARN: Code duplicated, block: B:81:0x027e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0289  */
    /* JADX WARN: Code duplicated, block: B:85:0x0290  */
    /* JADX WARN: Code duplicated, block: B:87:0x0298 A[LOOP:13: B:84:0x028e->B:87:0x0298, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:94:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:96:0x02c8 A[LOOP:15: B:93:0x02be->B:96:0x02c8, LOOP_END] */
    public final int t(Object obj, byte[] bArr, int i, int i2, int i3, D23 d23) throws C6746p43 {
        Object[] objArr;
        Unsafe unsafe;
        int[] iArr;
        C4609h53 c4609h53;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iX;
        int i10;
        int i11;
        int i12;
        D23 d24;
        int i13;
        int iL;
        C8080u33 c8080u33;
        C8080u33 c8080u34;
        int i14;
        int i15;
        int iY;
        long j;
        int i16;
        String str;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        Unsafe unsafe2;
        int i22;
        int i23;
        int i24;
        boolean z;
        int iM;
        int i25;
        int iK;
        int i26;
        int i27;
        int iM2;
        boolean z2;
        int i28;
        int i29;
        int i30;
        int i31;
        int length;
        int i32;
        char[] cArr;
        int i33;
        int i34;
        int i35;
        byte b;
        byte b2;
        byte b3;
        int i36;
        int iE;
        int i37;
        Unsafe unsafe3;
        int i38;
        Unsafe unsafe4;
        Unsafe unsafe5;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        D23 d25;
        AbstractC8879x23 abstractC8879x23;
        boolean zF;
        AbstractC8879x23 abstractC8879x24;
        long j2;
        Unsafe unsafe6;
        AbstractC8879x23 abstractC8879x25;
        AbstractC8879x23 abstractC8879x26;
        int i44;
        int i45;
        boolean z3;
        byte[] bArr2;
        int iM3;
        int i46;
        G33 g33;
        int iM4;
        G33 g34;
        int i47;
        int i48;
        byte[] bArr3;
        int i49;
        int i50;
        Y33 y33;
        int iM5;
        Y33 y34;
        int i51;
        int i52;
        int i53;
        int i54;
        int i55;
        int iM6;
        int i56;
        int i57;
        int i58;
        Object obj2;
        int iM7;
        int i59;
        int i60;
        D23 d26;
        int i61;
        boolean z4;
        int i62;
        int iM8;
        int i63;
        byte[] bArr4;
        int iO;
        InterfaceC3533d43 interfaceC3533d43B;
        int i64;
        byte[] bArr5;
        int size;
        int i65;
        int i66;
        Object objR;
        Integer num;
        int iIntValue;
        byte[] bArr6;
        Y33 y35;
        int iM9;
        Y33 y36;
        int i67;
        int i68;
        int i69;
        T53 t53C;
        D23 d27;
        Unsafe unsafe7;
        int i70;
        D23 d28;
        int iM10;
        byte[] bArr7;
        Unsafe unsafe8;
        Object object;
        Unsafe unsafe9;
        int i71;
        long j3;
        int i72;
        int iM11;
        int iP;
        boolean z5;
        int i73;
        int i74;
        int i75;
        int i76;
        int i77;
        InterfaceC3533d43 interfaceC3533d43B2;
        C4609h53 c4609h54 = this;
        obj = obj;
        byte[] bArr8 = bArr;
        i2 = i2;
        i3 = i3;
        D23 d29 = d23;
        int i78 = 3;
        if (!r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        Unsafe unsafe10 = m;
        int iQ = i;
        int i79 = -1;
        int i80 = 0;
        int i81 = 1048575;
        int i82 = 0;
        int i83 = 0;
        while (true) {
            Object[] objArr2 = c4609h54.b;
            int[] iArr2 = c4609h54.a;
            if (iQ < i2) {
                int iN = iQ + 1;
                int i84 = bArr8[iQ];
                if (i84 < 0) {
                    iN = F73.n(i84, bArr8, iN, d29);
                    i84 = d29.a;
                }
                int i85 = i84 >>> 3;
                int i86 = c4609h54.d;
                int i87 = c4609h54.c;
                if (i85 > i79) {
                    iX = (i85 < i87 || i85 > i86) ? -1 : c4609h54.x(i85, i80 / i78);
                    i8 = 0;
                } else {
                    if (i85 < i87 || i85 > i86) {
                        i8 = 0;
                        i9 = -1;
                        iX = -1;
                    } else {
                        i8 = 0;
                        iX = c4609h54.x(i85, 0);
                    }
                    if (iX == i9) {
                        i14 = i84 & 7;
                        i15 = iArr2[iX + 1];
                        iY = y(i15);
                        j = i15 & 1048575;
                        i16 = i84;
                        str = "Protocol message had invalid UTF-8.";
                        if (iY <= 17) {
                            int i88 = iArr2[iX + 2];
                            i17 = 1 << (i88 >>> 20);
                            i18 = 1048575;
                            i19 = i88 & 1048575;
                            i20 = i81;
                            if (i19 != i20) {
                                if (i20 != 1048575) {
                                    unsafe10.putInt(obj, i20, i82);
                                    i18 = 1048575;
                                }
                                if (i19 == i18) {
                                    i21 = 0;
                                } else {
                                    i21 = unsafe10.getInt(obj, i19);
                                }
                                i81 = i19;
                            } else {
                                i21 = i82;
                                i81 = i20;
                            }
                            switch (iY) {
                                case 0:
                                    d23 = d23;
                                    unsafe2 = unsafe10;
                                    i22 = i85;
                                    i23 = i16 == true ? 1 : 0;
                                    i24 = iX;
                                    z = false;
                                    if (i14 == 1) {
                                        iM = iN + 8;
                                        int i89 = i21 | i17;
                                        S63.l(obj, j, Double.longBitsToDouble(F73.t(iN, bArr8)));
                                        i78 = 3;
                                        i79 = i22;
                                        i83 = i23 == true ? 1 : 0;
                                        i82 = i89;
                                        unsafe10 = unsafe2;
                                        i80 = i24;
                                        D23 d210 = d23;
                                        iQ = iM;
                                        d29 = d210;
                                    } else {
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case 1:
                                    d23 = d23;
                                    unsafe2 = unsafe10;
                                    i22 = i85;
                                    i23 = i16 == true ? 1 : 0;
                                    i25 = 3;
                                    i24 = iX;
                                    z = false;
                                    if (i14 == 5) {
                                        iK = iN + 4;
                                        i26 = i21 | i17;
                                        S63.m(obj, j, Float.intBitsToFloat(F73.g(iN, bArr8)));
                                        d29 = d23;
                                        i79 = i22;
                                        i83 = i23;
                                        iQ = iK;
                                        i82 = i26;
                                        i78 = i25;
                                        unsafe10 = unsafe2;
                                        i80 = i24;
                                    } else {
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    d23 = d23;
                                    unsafe2 = unsafe10;
                                    i22 = i85;
                                    i23 = i16 == true ? 1 : 0;
                                    i24 = iX;
                                    z = false;
                                    if (i14 == 0) {
                                        int i90 = i21 | i17;
                                        int iP2 = F73.p(bArr8, iN, d23);
                                        unsafe2.putLong(obj, j, d23.b);
                                        i2 = i2;
                                        i3 = i3;
                                        d29 = d23;
                                        iQ = iP2;
                                        i78 = 3;
                                        i83 = i23 == true ? 1 : 0;
                                        unsafe10 = unsafe2;
                                        i80 = i24;
                                        int i91 = i81;
                                        i82 = i90;
                                        i79 = i22;
                                        i81 = i91;
                                    } else {
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    d23 = d23;
                                    unsafe2 = unsafe10;
                                    i22 = i85;
                                    i23 = i16 == true ? 1 : 0;
                                    i25 = 3;
                                    i24 = iX;
                                    z = false;
                                    if (i14 == 0) {
                                        i27 = i21 | i17;
                                        iM2 = F73.m(bArr8, iN, d23);
                                        unsafe2.putInt(obj, j, d23.a);
                                        d29 = d23;
                                        i79 = i22;
                                        i83 = i23;
                                        i82 = i27;
                                        iQ = iM2;
                                        i78 = i25;
                                        unsafe10 = unsafe2;
                                        i80 = i24;
                                    } else {
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case 5:
                                case TYPE_ENUM_VALUE:
                                    d23 = d23;
                                    unsafe2 = unsafe10;
                                    i22 = i85;
                                    i23 = i16 == true ? 1 : 0;
                                    i24 = iX;
                                    z = false;
                                    if (i14 == 1) {
                                        int i92 = i21 | i17;
                                        unsafe2.putLong(obj, j, F73.t(iN, bArr8));
                                        i2 = i2;
                                        i3 = i3;
                                        d29 = d23;
                                        iQ = iN + 8;
                                        i78 = 3;
                                        i79 = i22;
                                        i81 = i81;
                                        i83 = i23 == true ? 1 : 0;
                                        unsafe10 = unsafe2;
                                        i82 = i92;
                                        i80 = i24;
                                    } else {
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case 6:
                                case TYPE_UINT32_VALUE:
                                    d23 = d23;
                                    unsafe2 = unsafe10;
                                    i22 = i85;
                                    i23 = i16 == true ? 1 : 0;
                                    i25 = 3;
                                    i24 = iX;
                                    z = false;
                                    if (i14 == 5) {
                                        iK = iN + 4;
                                        i26 = i21 | i17;
                                        unsafe2.putInt(obj, j, F73.g(iN, bArr8));
                                        d29 = d23;
                                        i79 = i22;
                                        i83 = i23;
                                        iQ = iK;
                                        i82 = i26;
                                        i78 = i25;
                                        unsafe10 = unsafe2;
                                        i80 = i24;
                                    } else {
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case 7:
                                    d23 = d23;
                                    unsafe2 = unsafe10;
                                    i22 = i85;
                                    i23 = i16 == true ? 1 : 0;
                                    i25 = 3;
                                    i24 = iX;
                                    z = false;
                                    if (i14 == 0) {
                                        i27 = i21 | i17;
                                        iM2 = F73.p(bArr8, iN, d23);
                                        if (d23.b != 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        S63.k(obj, j, z2);
                                        d29 = d23;
                                        i79 = i22;
                                        i83 = i23;
                                        i82 = i27;
                                        iQ = iM2;
                                        i78 = i25;
                                        unsafe10 = unsafe2;
                                        i80 = i24;
                                    } else {
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case 8:
                                    d23 = d23;
                                    unsafe2 = unsafe10;
                                    i28 = i16 == true ? 1 : 0;
                                    i24 = iX;
                                    i29 = i85;
                                    if (i14 == 2) {
                                        if ((i15 & 536870912) != 0) {
                                            iK = F73.m(bArr8, iN, d23);
                                            i30 = d23.a;
                                            if (i30 >= 0) {
                                                throw new C6746p43("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            i31 = i21 | i17;
                                            if (i30 == 0) {
                                                d23.c = "";
                                                i34 = i31;
                                                i22 = i29;
                                                i23 = i28 == true ? 1 : 0;
                                                i25 = 3;
                                            } else {
                                                length = bArr8.length;
                                                C7781sx0 c7781sx0 = AbstractC5153j73.a;
                                                if ((iK | i30 | ((length - iK) - i30)) >= 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iK), Integer.valueOf(i30)));
                                                }
                                                i32 = iK + i30;
                                                cArr = new char[i30];
                                                i33 = 0;
                                                while (iK < i32) {
                                                    b3 = bArr8[iK];
                                                    if (AbstractC6111mh3.j(b3)) {
                                                        iK++;
                                                        cArr[i33] = (char) b3;
                                                        i29 = i29;
                                                        i33++;
                                                    } else {
                                                        i22 = i29;
                                                        while (iK < i32) {
                                                            i35 = iK + 1;
                                                            b = bArr8[iK];
                                                            if (AbstractC6111mh3.j(b)) {
                                                                cArr[i33] = (char) b;
                                                                i33++;
                                                                iK = i35;
                                                                while (iK < i32) {
                                                                    b2 = bArr8[iK];
                                                                    if (AbstractC6111mh3.j(b2)) {
                                                                        iK++;
                                                                        cArr[i33] = (char) b2;
                                                                        i33++;
                                                                    }
                                                                }
                                                            } else {
                                                                int i93 = i31;
                                                                if (b < -32) {
                                                                    boolean z6 = i28 == true ? 1 : 0;
                                                                    str = str;
                                                                    if (b < -16) {
                                                                        if (i35 < i32 - 1) {
                                                                            throw new C6746p43(str);
                                                                        }
                                                                        int i94 = iK + 2;
                                                                        iK += 3;
                                                                        AbstractC6111mh3.h(b, bArr8[i35], bArr8[i94], cArr, i33);
                                                                        i33++;
                                                                    } else {
                                                                        if (i35 < i32 - 2) {
                                                                            throw new C6746p43(str);
                                                                        }
                                                                        byte b4 = bArr8[i35];
                                                                        int i95 = iK + 3;
                                                                        byte b5 = bArr8[iK + 2];
                                                                        iK += 4;
                                                                        AbstractC6111mh3.g(b, b4, b5, bArr8[i95], cArr, i33);
                                                                        i33 += 2;
                                                                    }
                                                                    i28 = z6 ? 1 : 0;
                                                                } else {
                                                                    if (i35 < i32) {
                                                                        throw new C6746p43(str);
                                                                    }
                                                                    iK += 2;
                                                                    AbstractC6111mh3.i(b, bArr8[i35], cArr, i33);
                                                                    i33++;
                                                                }
                                                                i31 = i93;
                                                            }
                                                        }
                                                        i34 = i31;
                                                        i23 = i28 == true ? 1 : 0;
                                                        i25 = 3;
                                                        d23.c = new String(cArr, 0, i33);
                                                        iK = i32;
                                                    }
                                                }
                                                i22 = i29;
                                                while (iK < i32) {
                                                    i35 = iK + 1;
                                                    b = bArr8[iK];
                                                    if (AbstractC6111mh3.j(b)) {
                                                        cArr[i33] = (char) b;
                                                        i33++;
                                                        iK = i35;
                                                        while (iK < i32) {
                                                            b2 = bArr8[iK];
                                                            if (AbstractC6111mh3.j(b2)) {
                                                                iK++;
                                                                cArr[i33] = (char) b2;
                                                                i33++;
                                                            }
                                                        }
                                                    } else {
                                                        int i96 = i31;
                                                        if (b < -32) {
                                                            boolean z7 = i28 == true ? 1 : 0;
                                                            str = str;
                                                            if (b < -16) {
                                                                if (i35 < i32 - 1) {
                                                                    throw new C6746p43(str);
                                                                }
                                                                int i97 = iK + 2;
                                                                iK += 3;
                                                                AbstractC6111mh3.h(b, bArr8[i35], bArr8[i97], cArr, i33);
                                                                i33++;
                                                            } else {
                                                                if (i35 < i32 - 2) {
                                                                    throw new C6746p43(str);
                                                                }
                                                                byte b6 = bArr8[i35];
                                                                int i98 = iK + 3;
                                                                byte b7 = bArr8[iK + 2];
                                                                iK += 4;
                                                                AbstractC6111mh3.g(b, b6, b7, bArr8[i98], cArr, i33);
                                                                i33 += 2;
                                                            }
                                                            i28 = z7 ? 1 : 0;
                                                        } else {
                                                            if (i35 < i32) {
                                                                throw new C6746p43(str);
                                                            }
                                                            iK += 2;
                                                            AbstractC6111mh3.i(b, bArr8[i35], cArr, i33);
                                                            i33++;
                                                        }
                                                        i31 = i96;
                                                    }
                                                }
                                                i34 = i31;
                                                i23 = i28 == true ? 1 : 0;
                                                i25 = 3;
                                                d23.c = new String(cArr, 0, i33);
                                                iK = i32;
                                            }
                                            i26 = i34;
                                        } else {
                                            i22 = i29;
                                            i23 = i28 == true ? 1 : 0;
                                            i25 = 3;
                                            i26 = i21 | i17;
                                            iK = F73.k(bArr8, iN, d23);
                                        }
                                        unsafe2.putObject(obj, j, d23.c);
                                        d29 = d23;
                                        i79 = i22;
                                        i83 = i23;
                                        iQ = iK;
                                        i82 = i26;
                                        i78 = i25;
                                        unsafe10 = unsafe2;
                                        i80 = i24;
                                    } else {
                                        i22 = i29;
                                        i23 = i28;
                                        z = false;
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case 9:
                                    d23 = d23;
                                    unsafe2 = unsafe10;
                                    i28 = i16 == true ? 1 : 0;
                                    i24 = iX;
                                    i29 = i85;
                                    if (i14 == 2) {
                                        int i99 = i21 | i17;
                                        Object objD = c4609h54.D(i24, obj);
                                        i2 = i2;
                                        int iR = F73.r(objD, c4609h54.C(i24), bArr, iN, i2, d23);
                                        c4609h54.m(i24, obj, objD);
                                        i3 = i3;
                                        d29 = d23;
                                        i83 = i28 == true ? 1 : 0;
                                        i81 = i81;
                                        i78 = 3;
                                        iQ = iR;
                                        i82 = i99;
                                        unsafe10 = unsafe2;
                                        i79 = i29;
                                        i80 = i24;
                                    } else {
                                        i22 = i29;
                                        i23 = i28;
                                        z = false;
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case 10:
                                    d23 = d23;
                                    unsafe2 = unsafe10;
                                    i28 = i16 == true ? 1 : 0;
                                    i24 = iX;
                                    i29 = i85;
                                    if (i14 == 2) {
                                        i36 = i21 | i17;
                                        iE = F73.e(bArr8, iN, d23);
                                        unsafe2.putObject(obj, j, d23.c);
                                        i2 = i2;
                                        i3 = i3;
                                        d29 = d23;
                                        i79 = i29;
                                        i83 = i28;
                                        i81 = i81;
                                        i82 = i36;
                                        iQ = iE;
                                        unsafe10 = unsafe2;
                                        i80 = i24;
                                        i78 = 3;
                                    } else {
                                        i22 = i29;
                                        i23 = i28;
                                        z = false;
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case 12:
                                    d23 = d23;
                                    unsafe2 = unsafe10;
                                    i28 = i16 == true ? 1 : 0;
                                    i24 = iX;
                                    i29 = i85;
                                    if (i14 == 0) {
                                        iM = F73.m(bArr8, iN, d23);
                                        i37 = d23.a;
                                        InterfaceC3533d43 interfaceC3533d43B3 = c4609h54.B(i24);
                                        if ((i15 & Integer.MIN_VALUE) != 0 || interfaceC3533d43B3 == null || interfaceC3533d43B3.a(i37)) {
                                            int i100 = i21 | i17;
                                            unsafe2.putInt(obj, j, i37);
                                            i79 = i29;
                                            i83 = i28 == true ? 1 : 0;
                                            i78 = 3;
                                            i82 = i100;
                                            unsafe10 = unsafe2;
                                            i80 = i24;
                                        } else {
                                            u(obj).c(i28 == true ? 1 : 0, Long.valueOf(i37));
                                            i2 = i2;
                                            i3 = i3;
                                            i79 = i29;
                                            i83 = i28 == true ? 1 : 0;
                                            i81 = i81;
                                            i82 = i21;
                                            unsafe10 = unsafe2;
                                            i80 = i24;
                                            i78 = 3;
                                        }
                                        D23 d211 = d23;
                                        iQ = iM;
                                        d29 = d211;
                                    } else {
                                        i22 = i29;
                                        i23 = i28;
                                        z = false;
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case TYPE_SFIXED32_VALUE:
                                    d23 = d23;
                                    unsafe3 = unsafe10;
                                    i28 = i16 == true ? 1 : 0;
                                    i24 = iX;
                                    i29 = i85;
                                    if (i14 == 0) {
                                        i36 = i21 | i17;
                                        iE = F73.m(bArr8, iN, d23);
                                        unsafe2 = unsafe3;
                                        unsafe2.putInt(obj, j, AbstractC3969eh3.e(d23.a));
                                        i2 = i2;
                                        i3 = i3;
                                        d29 = d23;
                                        i79 = i29;
                                        i83 = i28;
                                        i81 = i81;
                                        i82 = i36;
                                        iQ = iE;
                                        unsafe10 = unsafe2;
                                        i80 = i24;
                                        i78 = 3;
                                    } else {
                                        unsafe2 = unsafe3;
                                        i22 = i29;
                                        i23 = i28;
                                        z = false;
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                case 16:
                                    i38 = iX;
                                    unsafe4 = unsafe10;
                                    if (i14 == 0) {
                                        int i101 = i21 | i17;
                                        int iP3 = F73.p(bArr8, iN, d23);
                                        i24 = i38;
                                        unsafe4.putLong(obj, j, AbstractC3969eh3.f(d23.b));
                                        i2 = i2;
                                        i3 = i3;
                                        d29 = d23;
                                        i79 = i85;
                                        i83 = i16 == true ? 1 : 0;
                                        unsafe10 = unsafe4;
                                        i81 = i81;
                                        i78 = 3;
                                        i82 = i101;
                                        iQ = iP3;
                                        i80 = i24;
                                    } else {
                                        i24 = i38;
                                        i23 = i16 == true ? 1 : 0;
                                        unsafe2 = unsafe4;
                                        i22 = i85;
                                        z = false;
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                                default:
                                    if (i14 == 3) {
                                        int i102 = i21 | i17;
                                        Object objD2 = c4609h54.D(iX, obj);
                                        int i103 = iX;
                                        iQ = F73.q(objD2, c4609h54.C(iX), bArr, iN, i2, (i85 << 3) | 4, d23);
                                        c4609h54.m(i103, obj, objD2);
                                        i80 = i103;
                                        i79 = i85;
                                        i83 = i16 == true ? 1 : 0;
                                        unsafe10 = unsafe10;
                                        i81 = i81;
                                        i78 = 3;
                                        i2 = i2;
                                        i3 = i3;
                                        d29 = d23;
                                        i82 = i102;
                                    } else {
                                        unsafe2 = unsafe10;
                                        i22 = i85;
                                        i23 = i16 == true ? 1 : 0;
                                        i24 = iX;
                                        z = false;
                                        objArr = objArr2;
                                        i3 = i3;
                                        i13 = iN;
                                        unsafe = unsafe2;
                                        i10 = i24;
                                        i11 = i22;
                                        i12 = i81;
                                        i5 = i23;
                                        iArr = iArr2;
                                        i82 = i21;
                                        d24 = d23;
                                    }
                                    break;
                            }
                        } else {
                            iArr = iArr2;
                            unsafe5 = unsafe10;
                            i39 = i81;
                            i40 = iX;
                            if (iY == 27) {
                                i12 = i39;
                                i10 = i40;
                                i42 = i16 == true ? 1 : 0;
                                i43 = i85;
                                unsafe10 = unsafe5;
                                if (iY <= 49) {
                                    j2 = i15;
                                    unsafe6 = m;
                                    abstractC8879x25 = (AbstractC8879x23) ((InterfaceC5138j43) unsafe6.getObject(obj, j));
                                    if (abstractC8879x25.f()) {
                                        abstractC8879x26 = abstractC8879x25;
                                    } else {
                                        int size2 = abstractC8879x25.size();
                                        InterfaceC5138j43 interfaceC5138j43B = abstractC8879x25.b(size2 != 0 ? size2 + size2 : 10);
                                        unsafe6.putObject(obj, j, interfaceC5138j43B);
                                        abstractC8879x26 = interfaceC5138j43B;
                                    }
                                    switch (iY) {
                                        case TYPE_SINT64_VALUE:
                                        case 35:
                                            objArr = objArr2;
                                            i44 = i2;
                                            i45 = iN;
                                            i10 = i10;
                                            i43 = i43;
                                            i42 = i42 == true ? 1 : 0;
                                            unsafe10 = unsafe10;
                                            iArr = iArr;
                                            z3 = true;
                                            bArr2 = bArr;
                                            d25 = d23;
                                            if (i14 == 2) {
                                                AbstractC8442vP2.l(abstractC8879x26);
                                                iM3 = F73.m(bArr2, i45, d25);
                                                i46 = d25.a + iM3;
                                                if (iM3 >= i46) {
                                                    Double.longBitsToDouble(F73.t(iM3, bArr2));
                                                    throw null;
                                                }
                                                if (iM3 != i46) {
                                                    throw new C6746p43("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i14 == 1) {
                                                    AbstractC8442vP2.l(abstractC8879x26);
                                                    Double.longBitsToDouble(F73.t(i45, bArr2));
                                                    throw null;
                                                }
                                                iM3 = i45;
                                            }
                                            if (iM3 != i45) {
                                                i3 = i3;
                                                iQ = iM3;
                                                bArr8 = bArr2;
                                                i2 = i44;
                                                i83 = i42;
                                                d29 = d25;
                                                i81 = i12;
                                                i79 = i43;
                                                i78 = 3;
                                                i80 = i10;
                                                c4609h54 = this;
                                            } else {
                                                i13 = iM3;
                                                i5 = i42;
                                                unsafe = unsafe10;
                                                d24 = d25;
                                                i11 = i43;
                                            }
                                            break;
                                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                                        case 36:
                                            objArr = objArr2;
                                            i44 = i2;
                                            i45 = iN;
                                            i10 = i10;
                                            i43 = i43;
                                            i42 = i42 == true ? 1 : 0;
                                            unsafe10 = unsafe10;
                                            iArr = iArr;
                                            z3 = true;
                                            bArr2 = bArr;
                                            d25 = d23;
                                            if (i14 == 2) {
                                                g34 = (G33) abstractC8879x26;
                                                iM3 = F73.m(bArr2, i45, d25);
                                                i47 = d25.a + iM3;
                                                while (iM3 < i47) {
                                                    g34.g(Float.intBitsToFloat(F73.g(iM3, bArr2)));
                                                    iM3 += 4;
                                                }
                                                if (iM3 != i47) {
                                                    throw new C6746p43("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i14 == 5) {
                                                iM3 = i45 + 4;
                                                g33 = (G33) abstractC8879x26;
                                                g33.g(Float.intBitsToFloat(F73.g(i45, bArr2)));
                                                while (iM3 < i44) {
                                                    iM4 = F73.m(bArr2, iM3, d25);
                                                    if (i42 == d25.a) {
                                                        g33.g(Float.intBitsToFloat(F73.g(iM4, bArr2)));
                                                        iM3 = iM4 + 4;
                                                    }
                                                }
                                            } else {
                                                iM3 = i45;
                                            }
                                            if (iM3 != i45) {
                                                i3 = i3;
                                                iQ = iM3;
                                                bArr8 = bArr2;
                                                i2 = i44;
                                                i83 = i42;
                                                d29 = d25;
                                                i81 = i12;
                                                i79 = i43;
                                                i78 = 3;
                                                i80 = i10;
                                                c4609h54 = this;
                                            } else {
                                                i13 = iM3;
                                                i5 = i42;
                                                unsafe = unsafe10;
                                                d24 = d25;
                                                i11 = i43;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            objArr = objArr2;
                                            i44 = i2;
                                            i45 = iN;
                                            i10 = i10;
                                            i43 = i43;
                                            i42 = i42 == true ? 1 : 0;
                                            unsafe10 = unsafe10;
                                            iArr = iArr;
                                            z3 = true;
                                            bArr2 = bArr;
                                            d25 = d23;
                                            if (i14 == 2) {
                                                AbstractC8442vP2.l(abstractC8879x26);
                                                iM3 = F73.m(bArr2, i45, d25);
                                                i48 = d25.a + iM3;
                                                if (iM3 >= i48) {
                                                    F73.p(bArr2, iM3, d25);
                                                    throw null;
                                                }
                                                if (iM3 != i48) {
                                                    throw new C6746p43("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i14 == 0) {
                                                    AbstractC8442vP2.l(abstractC8879x26);
                                                    F73.p(bArr2, i45, d25);
                                                    throw null;
                                                }
                                                iM3 = i45;
                                            }
                                            if (iM3 != i45) {
                                                i3 = i3;
                                                iQ = iM3;
                                                bArr8 = bArr2;
                                                i2 = i44;
                                                i83 = i42;
                                                d29 = d25;
                                                i81 = i12;
                                                i79 = i43;
                                                i78 = 3;
                                                i80 = i10;
                                                c4609h54 = this;
                                            } else {
                                                i13 = iM3;
                                                i5 = i42;
                                                unsafe = unsafe10;
                                                d24 = d25;
                                                i11 = i43;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i45 = iN;
                                            i10 = i10;
                                            i43 = i43;
                                            i42 = i42 == true ? 1 : 0;
                                            unsafe10 = unsafe10;
                                            iArr = iArr;
                                            z3 = true;
                                            i49 = i2;
                                            d25 = d23;
                                            if (i14 == 2) {
                                                iM3 = F73.j(bArr3, i45, abstractC8879x26, d25);
                                                i44 = i49;
                                                bArr2 = bArr3;
                                            } else if (i14 == 0) {
                                                i44 = i49;
                                                iM3 = F73.o(i42 == true ? 1 : 0, bArr, i45, i2, abstractC8879x26, d23);
                                                bArr2 = bArr3;
                                            } else {
                                                i44 = i49;
                                                bArr2 = bArr3;
                                                iM3 = i45;
                                            }
                                            if (iM3 != i45) {
                                                i3 = i3;
                                                iQ = iM3;
                                                bArr8 = bArr2;
                                                i2 = i44;
                                                i83 = i42;
                                                d29 = d25;
                                                i81 = i12;
                                                i79 = i43;
                                                i78 = 3;
                                                i80 = i10;
                                                c4609h54 = this;
                                            } else {
                                                i13 = iM3;
                                                i5 = i42;
                                                unsafe = unsafe10;
                                                d24 = d25;
                                                i11 = i43;
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i45 = iN;
                                            i10 = i10;
                                            i43 = i43;
                                            i42 = i42 == true ? 1 : 0;
                                            unsafe10 = unsafe10;
                                            iArr = iArr;
                                            z3 = true;
                                            i49 = i2;
                                            d25 = d23;
                                            if (i14 == 2) {
                                                AbstractC8442vP2.l(abstractC8879x26);
                                                iM3 = F73.m(bArr3, i45, d25);
                                                i50 = d25.a + iM3;
                                                if (iM3 >= i50) {
                                                    F73.t(iM3, bArr3);
                                                    throw null;
                                                }
                                                if (iM3 != i50) {
                                                    throw new C6746p43("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i44 = i49;
                                                bArr2 = bArr3;
                                                if (iM3 != i45) {
                                                    i3 = i3;
                                                    iQ = iM3;
                                                    bArr8 = bArr2;
                                                    i2 = i44;
                                                    i83 = i42;
                                                    d29 = d25;
                                                    i81 = i12;
                                                    i79 = i43;
                                                    i78 = 3;
                                                    i80 = i10;
                                                    c4609h54 = this;
                                                } else {
                                                    i13 = iM3;
                                                    i5 = i42;
                                                    unsafe = unsafe10;
                                                    d24 = d25;
                                                    i11 = i43;
                                                }
                                            } else {
                                                if (i14 == 1) {
                                                    AbstractC8442vP2.l(abstractC8879x26);
                                                    F73.t(i45, bArr3);
                                                    throw null;
                                                }
                                                i44 = i49;
                                                bArr2 = bArr3;
                                                iM3 = i45;
                                                if (iM3 != i45) {
                                                    i3 = i3;
                                                    iQ = iM3;
                                                    bArr8 = bArr2;
                                                    i2 = i44;
                                                    i83 = i42;
                                                    d29 = d25;
                                                    i81 = i12;
                                                    i79 = i43;
                                                    i78 = 3;
                                                    i80 = i10;
                                                    c4609h54 = this;
                                                } else {
                                                    i13 = iM3;
                                                    i5 = i42;
                                                    unsafe = unsafe10;
                                                    d24 = d25;
                                                    i11 = i43;
                                                }
                                            }
                                            break;
                                        case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                                        case 31:
                                        case 41:
                                        case 45:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i45 = iN;
                                            i10 = i10;
                                            i43 = i43;
                                            i42 = i42 == true ? 1 : 0;
                                            unsafe10 = unsafe10;
                                            iArr = iArr;
                                            z3 = true;
                                            i49 = i2;
                                            d25 = d23;
                                            if (i14 == 2) {
                                                if (i14 == 5) {
                                                    iM3 = i45 + 4;
                                                    y33 = (Y33) abstractC8879x26;
                                                    y33.h(F73.g(i45, bArr3));
                                                    while (iM3 < i49) {
                                                        iM5 = F73.m(bArr3, iM3, d25);
                                                        if (i42 == d25.a) {
                                                            y33.h(F73.g(iM5, bArr3));
                                                            iM3 = iM5 + 4;
                                                        }
                                                    }
                                                }
                                                i44 = i49;
                                                bArr2 = bArr3;
                                                iM3 = i45;
                                                if (iM3 != i45) {
                                                    i3 = i3;
                                                    iQ = iM3;
                                                    bArr8 = bArr2;
                                                    i2 = i44;
                                                    i83 = i42;
                                                    d29 = d25;
                                                    i81 = i12;
                                                    i79 = i43;
                                                    i78 = 3;
                                                    i80 = i10;
                                                    c4609h54 = this;
                                                } else {
                                                    i13 = iM3;
                                                    i5 = i42;
                                                    unsafe = unsafe10;
                                                    d24 = d25;
                                                    i11 = i43;
                                                }
                                            } else {
                                                y34 = (Y33) abstractC8879x26;
                                                iM3 = F73.m(bArr3, i45, d25);
                                                i51 = d25.a + iM3;
                                                while (iM3 < i51) {
                                                    y34.h(F73.g(iM3, bArr3));
                                                    iM3 += 4;
                                                }
                                                if (iM3 != i51) {
                                                    throw new C6746p43("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            i44 = i49;
                                            bArr2 = bArr3;
                                            if (iM3 != i45) {
                                                i3 = i3;
                                                iQ = iM3;
                                                bArr8 = bArr2;
                                                i2 = i44;
                                                i83 = i42;
                                                d29 = d25;
                                                i81 = i12;
                                                i79 = i43;
                                                i78 = 3;
                                                i80 = i10;
                                                c4609h54 = this;
                                            } else {
                                                i13 = iM3;
                                                i5 = i42;
                                                unsafe = unsafe10;
                                                d24 = d25;
                                                i11 = i43;
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i45 = iN;
                                            i10 = i10;
                                            i43 = i43;
                                            i42 = i42 == true ? 1 : 0;
                                            unsafe10 = unsafe10;
                                            iArr = iArr;
                                            z3 = true;
                                            i49 = i2;
                                            d25 = d23;
                                            if (i14 == 2) {
                                                AbstractC8442vP2.l(abstractC8879x26);
                                                iM3 = F73.m(bArr3, i45, d25);
                                                i52 = d25.a + iM3;
                                                if (iM3 >= i52) {
                                                    F73.p(bArr3, iM3, d25);
                                                    throw null;
                                                }
                                                if (iM3 != i52) {
                                                    throw new C6746p43("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i44 = i49;
                                                bArr2 = bArr3;
                                                if (iM3 != i45) {
                                                    i3 = i3;
                                                    iQ = iM3;
                                                    bArr8 = bArr2;
                                                    i2 = i44;
                                                    i83 = i42;
                                                    d29 = d25;
                                                    i81 = i12;
                                                    i79 = i43;
                                                    i78 = 3;
                                                    i80 = i10;
                                                    c4609h54 = this;
                                                } else {
                                                    i13 = iM3;
                                                    i5 = i42;
                                                    unsafe = unsafe10;
                                                    d24 = d25;
                                                    i11 = i43;
                                                }
                                            } else {
                                                if (i14 == 0) {
                                                    AbstractC8442vP2.l(abstractC8879x26);
                                                    F73.p(bArr3, i45, d25);
                                                    throw null;
                                                }
                                                i44 = i49;
                                                bArr2 = bArr3;
                                                iM3 = i45;
                                                if (iM3 != i45) {
                                                    i3 = i3;
                                                    iQ = iM3;
                                                    bArr8 = bArr2;
                                                    i2 = i44;
                                                    i83 = i42;
                                                    d29 = d25;
                                                    i81 = i12;
                                                    i79 = i43;
                                                    i78 = 3;
                                                    i80 = i10;
                                                    c4609h54 = this;
                                                } else {
                                                    i13 = iM3;
                                                    i5 = i42;
                                                    unsafe = unsafe10;
                                                    d24 = d25;
                                                    i11 = i43;
                                                }
                                            }
                                            break;
                                        case 26:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i53 = iN;
                                            i10 = i10;
                                            i43 = i43;
                                            i42 = i42 == true ? 1 : 0;
                                            unsafe10 = unsafe10;
                                            iArr = iArr;
                                            d25 = d23;
                                            if (i14 == 2) {
                                                if ((j2 & 536870912) == 0) {
                                                    i45 = i53;
                                                    iM3 = F73.m(bArr3, i45, d25);
                                                    i58 = d25.a;
                                                    if (i58 >= 0) {
                                                        throw new C6746p43("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i58 == 0) {
                                                        obj2 = "";
                                                        abstractC8879x26.add(obj2);
                                                    } else {
                                                        obj2 = 
                                                        /*  JADX ERROR: Method code generation error
                                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x084e: MOVE (r9v53 'obj2' java.lang.Object) = (r11v28 java.lang.Object) in method: h53.t(java.lang.Object, byte[], int, int, int, D23):int, file: classes.dex
                                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                                            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                                            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                                            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                                            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                                                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                                                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v28 java.lang.Object
                                                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                                            */
                                                        /*
                                                            Method dump skipped, instruction units count: 3836
                                                            To view this dump change 'Code comments level' option to 'DEBUG'
                                                        */
                                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4609h53.t(java.lang.Object, byte[], int, int, int, D23):int");
                                                    }

                                                    public final int x(int i, int i2) {
                                                        int[] iArr = this.a;
                                                        int length = (iArr.length / 3) - 1;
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

                                                    public final int z(int i) {
                                                        return this.a[i + 1];
                                                    }
                                                }
