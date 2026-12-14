package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Qh3 {
    public static C6986pz0 a;

    /* JADX WARN: Code duplicated, block: B:104:0x014b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0152  */
    /* JADX WARN: Code duplicated, block: B:111:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0161  */
    /* JADX WARN: Code duplicated, block: B:113:0x0164  */
    /* JADX WARN: Code duplicated, block: B:115:0x0168  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a A[PHI: r2
  0x016a: PHI (r2v5 int) = (r2v2 int), (r2v4 int), (r2v0 int) binds: [B:123:0x017f, B:115:0x0168, B:111:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0170  */
    /* JADX WARN: Code duplicated, block: B:121:0x0178  */
    /* JADX WARN: Code duplicated, block: B:123:0x017f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0181  */
    /* JADX WARN: Code duplicated, block: B:126:0x0187  */
    /* JADX WARN: Code duplicated, block: B:128:0x0190  */
    /* JADX WARN: Code duplicated, block: B:133:0x019d  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0113  */
    /* JADX WARN: Code duplicated, block: B:91:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0122  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:97:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final long a(float f, float f2, float f3, float f4, CM cm) {
        int i;
        int i2;
        int i3;
        float fB;
        float fA;
        int iFloatToRawIntBits;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float fB2;
        float fA2;
        int iFloatToRawIntBits2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        float f5;
        int i19 = 31;
        if (cm.c()) {
            float f6 = f4 < 0.0f ? 0.0f : f4;
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            int i20 = ((int) ((f6 * 255.0f) + 0.5f)) << 24;
            float f7 = f < 0.0f ? 0.0f : f;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i21 = i20 | (((int) ((f7 * 255.0f) + 0.5f)) << 16);
            float f8 = f2 < 0.0f ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i22 = i21 | (((int) ((f8 * 255.0f) + 0.5f)) << 8);
            f5 = f3 >= 0.0f ? f3 : 0.0f;
            long j = ((long) (i22 | ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i23 = C8427vM.i;
            return j;
        }
        int i24 = AbstractC9231yM.e;
        if (((int) (cm.b >> 32)) != 3) {
            throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
        }
        int i25 = cm.c;
        if (i25 == -1) {
            throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        float fB3 = cm.b(0);
        float fA3 = cm.a(0);
        if (f >= fB3) {
            fB3 = f;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA3);
        int i26 = iFloatToRawIntBits3 >>> 31;
        int i27 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i28 = iFloatToRawIntBits3 & 8388607;
        if (i27 == 255) {
            i2 = i28 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i27 - 112;
            if (i >= 31) {
                i = 49;
                i2 = 0;
            } else {
                if (i > 0) {
                    int i29 = i28 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i3 = (((i << 10) | i29) + 1) | (i26 << 15);
                    } else {
                        i2 = i29;
                    }
                    short s = (short) i3;
                    fB = cm.b(1);
                    fA = cm.a(1);
                    if (f2 >= fB) {
                        fB = f2;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fA);
                    i4 = iFloatToRawIntBits >>> 31;
                    i5 = (iFloatToRawIntBits >>> 23) & 255;
                    i6 = iFloatToRawIntBits & 8388607;
                    if (i5 == 255) {
                        if (i6 != 0) {
                            i9 = 512;
                        } else {
                            i9 = 0;
                        }
                        i7 = 31;
                    } else {
                        i7 = i5 - 112;
                        if (i7 >= 31) {
                            i7 = 49;
                            i9 = 0;
                        } else {
                            if (i7 <= 0) {
                                i8 = i6 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i10 = (((i7 << 10) | i8) + 1) | (i4 << 15);
                                } else {
                                    i9 = i8;
                                }
                                short s2 = (short) i10;
                                fB2 = cm.b(2);
                                fA2 = cm.a(2);
                                if (f3 >= fB2) {
                                    fB2 = f3;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                                i12 = iFloatToRawIntBits2 >>> 31;
                                i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i14 = 8388607 & iFloatToRawIntBits2;
                                if (i13 == 255) {
                                    if (i14 != 0) {
                                        i16 = 512;
                                    } else {
                                        i16 = 0;
                                    }
                                    i17 = (i12 << 15) | (i19 << 10) | i16;
                                } else {
                                    i15 = i13 - 112;
                                    if (i15 >= 31) {
                                        i19 = 49;
                                    } else {
                                        if (i15 <= 0) {
                                            i16 = i14 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i17 = (((i15 << 10) | i16) + 1) | (i12 << 15);
                                            } else {
                                                i19 = i15;
                                            }
                                        } else if (i15 >= -10) {
                                            i18 = (i14 | 8388608) >> (1 - i15);
                                            if ((i18 & 4096) != 0) {
                                                i18 += 8192;
                                            }
                                            i16 = i18 >> 13;
                                            i19 = 0;
                                        } else {
                                            i19 = 0;
                                        }
                                        i17 = (i12 << 15) | (i19 << 10) | i16;
                                    }
                                    i16 = 0;
                                    i17 = (i12 << 15) | (i19 << 10) | i16;
                                }
                                short s3 = (short) i17;
                                f5 = f4 >= 0.0f ? f4 : 0.0f;
                                long j2 = ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | (((long) i25) & 63);
                                int i30 = C8427vM.i;
                                return j2;
                            }
                            if (i7 >= -10) {
                                i11 = (i6 | 8388608) >> (1 - i7);
                                if ((i11 & 4096) != 0) {
                                    i11 += 8192;
                                }
                                i9 = i11 >> 13;
                            } else {
                                i9 = 0;
                            }
                            i7 = 0;
                        }
                    }
                    i10 = i9 | (i4 << 15) | (i7 << 10);
                    short s4 = (short) i10;
                    fB2 = cm.b(2);
                    fA2 = cm.a(2);
                    if (f3 >= fB2) {
                        fB2 = f3;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i12 = iFloatToRawIntBits2 >>> 31;
                    i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i14 = 8388607 & iFloatToRawIntBits2;
                    if (i13 == 255) {
                        if (i14 != 0) {
                            i16 = 512;
                        } else {
                            i16 = 0;
                        }
                        i17 = (i12 << 15) | (i19 << 10) | i16;
                    } else {
                        i15 = i13 - 112;
                        if (i15 >= 31) {
                            i19 = 49;
                        } else {
                            if (i15 <= 0) {
                                i16 = i14 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i15 << 10) | i16) + 1) | (i12 << 15);
                                } else {
                                    i19 = i15;
                                }
                            } else if (i15 >= -10) {
                                i18 = (i14 | 8388608) >> (1 - i15);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i16 = i18 >> 13;
                                i19 = 0;
                            } else {
                                i19 = 0;
                            }
                            i17 = (i12 << 15) | (i19 << 10) | i16;
                        }
                        i16 = 0;
                        i17 = (i12 << 15) | (i19 << 10) | i16;
                    }
                    short s5 = (short) i17;
                    if (f4 >= 0.0f) {
                    }
                    long j3 = ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s) & 65535) << 48) | ((((long) s4) & 65535) << 32) | ((((long) s5) & 65535) << 16) | (((long) i25) & 63);
                    int i31 = C8427vM.i;
                    return j3;
                }
                if (i >= -10) {
                    int i32 = (i28 | 8388608) >> (1 - i);
                    if ((i32 & 4096) != 0) {
                        i32 += 8192;
                    }
                    i2 = i32 >> 13;
                } else {
                    i2 = 0;
                }
                i = 0;
            }
        }
        i3 = i2 | (i26 << 15) | (i << 10);
        short s6 = (short) i3;
        fB = cm.b(1);
        fA = cm.a(1);
        if (f2 >= fB) {
            fB = f2;
        }
        if (fB <= fA) {
            fA = fB;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fA);
        i4 = iFloatToRawIntBits >>> 31;
        i5 = (iFloatToRawIntBits >>> 23) & 255;
        i6 = iFloatToRawIntBits & 8388607;
        if (i5 == 255) {
            if (i6 != 0) {
                i9 = 512;
            } else {
                i9 = 0;
            }
            i7 = 31;
        } else {
            i7 = i5 - 112;
            if (i7 >= 31) {
                i7 = 49;
                i9 = 0;
            } else {
                if (i7 <= 0) {
                    i8 = i6 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i10 = (((i7 << 10) | i8) + 1) | (i4 << 15);
                    } else {
                        i9 = i8;
                    }
                    short s7 = (short) i10;
                    fB2 = cm.b(2);
                    fA2 = cm.a(2);
                    if (f3 >= fB2) {
                        fB2 = f3;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i12 = iFloatToRawIntBits2 >>> 31;
                    i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i14 = 8388607 & iFloatToRawIntBits2;
                    if (i13 == 255) {
                        if (i14 != 0) {
                            i16 = 512;
                        } else {
                            i16 = 0;
                        }
                        i17 = (i12 << 15) | (i19 << 10) | i16;
                    } else {
                        i15 = i13 - 112;
                        if (i15 >= 31) {
                            i19 = 49;
                        } else {
                            if (i15 <= 0) {
                                i16 = i14 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i15 << 10) | i16) + 1) | (i12 << 15);
                                } else {
                                    i19 = i15;
                                }
                            } else if (i15 >= -10) {
                                i18 = (i14 | 8388608) >> (1 - i15);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i16 = i18 >> 13;
                                i19 = 0;
                            } else {
                                i19 = 0;
                            }
                            i17 = (i12 << 15) | (i19 << 10) | i16;
                        }
                        i16 = 0;
                        i17 = (i12 << 15) | (i19 << 10) | i16;
                    }
                    short s8 = (short) i17;
                    if (f4 >= 0.0f) {
                    }
                    long j4 = ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s6) & 65535) << 48) | ((((long) s7) & 65535) << 32) | ((((long) s8) & 65535) << 16) | (((long) i25) & 63);
                    int i33 = C8427vM.i;
                    return j4;
                }
                if (i7 >= -10) {
                    i11 = (i6 | 8388608) >> (1 - i7);
                    if ((i11 & 4096) != 0) {
                        i11 += 8192;
                    }
                    i9 = i11 >> 13;
                } else {
                    i9 = 0;
                }
                i7 = 0;
            }
        }
        i10 = i9 | (i4 << 15) | (i7 << 10);
        short s9 = (short) i10;
        fB2 = cm.b(2);
        fA2 = cm.a(2);
        if (f3 >= fB2) {
            fB2 = f3;
        }
        if (fB2 <= fA2) {
            fA2 = fB2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
        i12 = iFloatToRawIntBits2 >>> 31;
        i13 = (iFloatToRawIntBits2 >>> 23) & 255;
        i14 = 8388607 & iFloatToRawIntBits2;
        if (i13 == 255) {
            if (i14 != 0) {
                i16 = 512;
            } else {
                i16 = 0;
            }
            i17 = (i12 << 15) | (i19 << 10) | i16;
        } else {
            i15 = i13 - 112;
            if (i15 >= 31) {
                i19 = 49;
            } else {
                if (i15 <= 0) {
                    i16 = i14 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i17 = (((i15 << 10) | i16) + 1) | (i12 << 15);
                    } else {
                        i19 = i15;
                    }
                } else if (i15 >= -10) {
                    i18 = (i14 | 8388608) >> (1 - i15);
                    if ((i18 & 4096) != 0) {
                        i18 += 8192;
                    }
                    i16 = i18 >> 13;
                    i19 = 0;
                } else {
                    i19 = 0;
                }
                i17 = (i12 << 15) | (i19 << 10) | i16;
            }
            i16 = 0;
            i17 = (i12 << 15) | (i19 << 10) | i16;
        }
        short s10 = (short) i17;
        if (f4 >= 0.0f) {
        }
        long j5 = ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s6) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((((long) s10) & 65535) << 16) | (((long) i25) & 63);
        int i34 = C8427vM.i;
        return j5;
    }

    public static final long b(int i) {
        long j = ((long) i) << 32;
        int i2 = C8427vM.i;
        return j;
    }

    public static final long c(int i, int i2, int i3, int i4) {
        return b(((i & 255) << 16) | ((i4 & 255) << 24) | ((i2 & 255) << 8) | (i3 & 255));
    }

    public static final long d(long j) {
        long j2 = j << 32;
        int i = C8427vM.i;
        return j2;
    }

    public static /* synthetic */ long e(int i, int i2, int i3) {
        return c(i, i2, i3, 255);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x0102  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x0112  */
    public static final long f(float f, float f2, float f3, float f4, CM cm) {
        int i;
        int i2;
        int i3;
        int iFloatToRawIntBits;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iFloatToRawIntBits2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = 31;
        if (cm.c()) {
            long j = ((long) ((((((int) ((f4 * 255.0f) + 0.5f)) << 24) | (((int) ((f * 255.0f) + 0.5f)) << 16)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f3) + 0.5f)))) << 32;
            int i19 = C8427vM.i;
            return j;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f);
        int i20 = iFloatToRawIntBits3 >>> 31;
        int i21 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i22 = iFloatToRawIntBits3 & 8388607;
        int i23 = 0;
        if (i21 == 255) {
            i2 = i22 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i21 - 112;
            if (i >= 31) {
                i2 = 0;
                i = 49;
            } else {
                if (i > 0) {
                    int i24 = i22 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i3 = (((i << 10) | i24) + 1) | (i20 << 15);
                    } else {
                        i2 = i24;
                    }
                    short s = (short) i3;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f2);
                    i4 = iFloatToRawIntBits >>> 31;
                    i5 = (iFloatToRawIntBits >>> 23) & 255;
                    i6 = iFloatToRawIntBits & 8388607;
                    if (i5 == 255) {
                        if (i6 != 0) {
                            i9 = 512;
                        } else {
                            i9 = 0;
                        }
                        i7 = 31;
                    } else {
                        i7 = i5 - 112;
                        if (i7 >= 31) {
                            i9 = 0;
                            i7 = 49;
                        } else {
                            if (i7 <= 0) {
                                i8 = i6 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i10 = (((i7 << 10) | i8) + 1) | (i4 << 15);
                                } else {
                                    i9 = i8;
                                }
                                short s2 = (short) i10;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                                i12 = iFloatToRawIntBits2 >>> 31;
                                i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i14 = 8388607 & iFloatToRawIntBits2;
                                if (i13 == 255) {
                                    i23 = i14 == 0 ? 0 : 512;
                                } else {
                                    i15 = i13 - 112;
                                    if (i15 >= 31) {
                                        i18 = 49;
                                    } else {
                                        if (i15 <= 0) {
                                            i23 = i14 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i16 = (((i15 << 10) | i23) + 1) | (i12 << 15);
                                            } else {
                                                i18 = i15;
                                            }
                                            long jMax = ((((long) s2) & 65535) << 32) | ((((long) s) & 65535) << 48) | ((((long) ((short) i16)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cm.c) & 63);
                                            int i25 = C8427vM.i;
                                            return jMax;
                                        }
                                        if (i15 >= -10) {
                                            i17 = (i14 | 8388608) >> (1 - i15);
                                            if ((i17 & 4096) != 0) {
                                                i17 += 8192;
                                            }
                                            i23 = i17 >> 13;
                                            i18 = 0;
                                        } else {
                                            i18 = 0;
                                        }
                                    }
                                }
                                i16 = (i18 << 10) | (i12 << 15) | i23;
                                long jMax2 = ((((long) s2) & 65535) << 32) | ((((long) s) & 65535) << 48) | ((((long) ((short) i16)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cm.c) & 63);
                                int i26 = C8427vM.i;
                                return jMax2;
                            }
                            if (i7 >= -10) {
                                i11 = (i6 | 8388608) >> (1 - i7);
                                if ((i11 & 4096) != 0) {
                                    i11 += 8192;
                                }
                                i9 = i11 >> 13;
                                i7 = 0;
                            } else {
                                i9 = 0;
                                i7 = 0;
                            }
                        }
                    }
                    i10 = i9 | (i4 << 15) | (i7 << 10);
                    short s3 = (short) i10;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                    i12 = iFloatToRawIntBits2 >>> 31;
                    i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i14 = 8388607 & iFloatToRawIntBits2;
                    if (i13 == 255) {
                        i23 = i14 == 0 ? 0 : 512;
                    } else {
                        i15 = i13 - 112;
                        if (i15 >= 31) {
                            i18 = 49;
                        } else {
                            if (i15 <= 0) {
                                i23 = i14 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i16 = (((i15 << 10) | i23) + 1) | (i12 << 15);
                                } else {
                                    i18 = i15;
                                }
                                long jMax3 = ((((long) s3) & 65535) << 32) | ((((long) s) & 65535) << 48) | ((((long) ((short) i16)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cm.c) & 63);
                                int i27 = C8427vM.i;
                                return jMax3;
                            }
                            if (i15 >= -10) {
                                i17 = (i14 | 8388608) >> (1 - i15);
                                if ((i17 & 4096) != 0) {
                                    i17 += 8192;
                                }
                                i23 = i17 >> 13;
                                i18 = 0;
                            } else {
                                i18 = 0;
                            }
                        }
                    }
                    i16 = (i18 << 10) | (i12 << 15) | i23;
                    long jMax4 = ((((long) s3) & 65535) << 32) | ((((long) s) & 65535) << 48) | ((((long) ((short) i16)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cm.c) & 63);
                    int i28 = C8427vM.i;
                    return jMax4;
                }
                if (i >= -10) {
                    int i29 = (i22 | 8388608) >> (1 - i);
                    if ((i29 & 4096) != 0) {
                        i29 += 8192;
                    }
                    i2 = i29 >> 13;
                    i = 0;
                } else {
                    i2 = 0;
                    i = 0;
                }
            }
        }
        i3 = i2 | (i20 << 15) | (i << 10);
        short s4 = (short) i3;
        iFloatToRawIntBits = Float.floatToRawIntBits(f2);
        i4 = iFloatToRawIntBits >>> 31;
        i5 = (iFloatToRawIntBits >>> 23) & 255;
        i6 = iFloatToRawIntBits & 8388607;
        if (i5 == 255) {
            if (i6 != 0) {
                i9 = 512;
            } else {
                i9 = 0;
            }
            i7 = 31;
        } else {
            i7 = i5 - 112;
            if (i7 >= 31) {
                i9 = 0;
                i7 = 49;
            } else {
                if (i7 <= 0) {
                    i8 = i6 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i10 = (((i7 << 10) | i8) + 1) | (i4 << 15);
                    } else {
                        i9 = i8;
                    }
                    short s5 = (short) i10;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                    i12 = iFloatToRawIntBits2 >>> 31;
                    i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i14 = 8388607 & iFloatToRawIntBits2;
                    if (i13 == 255) {
                        i23 = i14 == 0 ? 0 : 512;
                    } else {
                        i15 = i13 - 112;
                        if (i15 >= 31) {
                            i18 = 49;
                        } else {
                            if (i15 <= 0) {
                                i23 = i14 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i16 = (((i15 << 10) | i23) + 1) | (i12 << 15);
                                } else {
                                    i18 = i15;
                                }
                                long jMax5 = ((((long) s5) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((short) i16)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cm.c) & 63);
                                int i210 = C8427vM.i;
                                return jMax5;
                            }
                            if (i15 >= -10) {
                                i17 = (i14 | 8388608) >> (1 - i15);
                                if ((i17 & 4096) != 0) {
                                    i17 += 8192;
                                }
                                i23 = i17 >> 13;
                                i18 = 0;
                            } else {
                                i18 = 0;
                            }
                        }
                    }
                    i16 = (i18 << 10) | (i12 << 15) | i23;
                    long jMax6 = ((((long) s5) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((short) i16)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cm.c) & 63);
                    int i211 = C8427vM.i;
                    return jMax6;
                }
                if (i7 >= -10) {
                    i11 = (i6 | 8388608) >> (1 - i7);
                    if ((i11 & 4096) != 0) {
                        i11 += 8192;
                    }
                    i9 = i11 >> 13;
                    i7 = 0;
                } else {
                    i9 = 0;
                    i7 = 0;
                }
            }
        }
        i10 = i9 | (i4 << 15) | (i7 << 10);
        short s6 = (short) i10;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
        i12 = iFloatToRawIntBits2 >>> 31;
        i13 = (iFloatToRawIntBits2 >>> 23) & 255;
        i14 = 8388607 & iFloatToRawIntBits2;
        if (i13 == 255) {
            i23 = i14 == 0 ? 0 : 512;
        } else {
            i15 = i13 - 112;
            if (i15 >= 31) {
                i18 = 49;
            } else {
                if (i15 <= 0) {
                    i23 = i14 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i16 = (((i15 << 10) | i23) + 1) | (i12 << 15);
                    } else {
                        i18 = i15;
                    }
                    long jMax7 = ((((long) s6) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((short) i16)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cm.c) & 63);
                    int i212 = C8427vM.i;
                    return jMax7;
                }
                if (i15 >= -10) {
                    i17 = (i14 | 8388608) >> (1 - i15);
                    if ((i17 & 4096) != 0) {
                        i17 += 8192;
                    }
                    i23 = i17 >> 13;
                    i18 = 0;
                } else {
                    i18 = 0;
                }
            }
        }
        i16 = (i18 << 10) | (i12 << 15) | i23;
        long jMax8 = ((((long) s6) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((short) i16)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cm.c) & 63);
        int i213 = C8427vM.i;
        return jMax8;
    }

    public static final long g(long j, long j2) {
        float f;
        float f2;
        long jA = C8427vM.a(j, C8427vM.f(j2));
        float fD = C8427vM.d(j2);
        float fD2 = C8427vM.d(jA);
        float f3 = 1.0f - fD2;
        float f4 = (fD * f3) + fD2;
        float fH = C8427vM.h(jA);
        float fH2 = C8427vM.h(j2);
        float f5 = 0.0f;
        if (f4 == 0.0f) {
            f = 0.0f;
        } else {
            f = (((fH2 * fD) * f3) + (fH * fD2)) / f4;
        }
        float fG = C8427vM.g(jA);
        float fG2 = C8427vM.g(j2);
        if (f4 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fG2 * fD) * f3) + (fG * fD2)) / f4;
        }
        float fE = C8427vM.e(jA);
        float fE2 = C8427vM.e(j2);
        if (f4 != 0.0f) {
            f5 = (((fE2 * fD) * f3) + (fE * fD2)) / f4;
        }
        return f(f, f2, f5, f4, C8427vM.f(j2));
    }

    public static ArrayList h(String str) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        Object nu2;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("runs")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        HashSet hashSet = new HashSet();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                try {
                    nu2 = i(jSONObjectOptJSONObject);
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                QO0 qo0A = (QO0) nu2;
                if (qo0A != null) {
                    long j = qo0A.a;
                    long j2 = j;
                    while (!hashSet.add(Long.valueOf(j2))) {
                        j2++;
                    }
                    if (j2 != j) {
                        qo0A = QO0.a(qo0A, j2, null, 0, 4094);
                    }
                    arrayList.add(qo0A);
                }
            }
        }
        return arrayList;
    }

    public static QO0 i(JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        List list;
        C6976pw2 c6976pw2;
        JSONArray jSONArray = jSONObject.getJSONArray("lines");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("files");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        JSONArray jSONArray2 = jSONObject.getJSONArray("command");
        long j = jSONObject.getLong("id");
        String strOptString = jSONObject.optString("place");
        String strOptString2 = jSONObject.optString("prompt");
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray2.length());
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        YB0 yb0D = zb0O.iterator();
        while (yb0D.Q) {
            arrayList.add(jSONArray2.optString(yb0D.a()));
        }
        String strOptString3 = jSONObject.optString("kind");
        String strOptString4 = jSONObject.optString("status");
        Integer numValueOf = jSONObject.isNull("exit") ? null : Integer.valueOf(jSONObject.optInt("exit"));
        Long lValueOf = jSONObject.isNull("took") ? null : Long.valueOf(jSONObject.optLong("took"));
        long jOptLong = jSONObject.optLong("start");
        ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArray.length());
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(zb0O2, 10));
        YB0 yb0D2 = zb0O2.iterator();
        while (yb0D2.Q) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(yb0D2.a());
            String strOptString5 = jSONObject2.optString("t");
            JSONArray jSONArray3 = jSONArray;
            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("s");
            if (jSONArrayOptJSONArray2 == null) {
                list = Q50.O;
                str = strOptString3;
                str2 = strOptString4;
            } else {
                ZB0 zb0O3 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
                ArrayList arrayList3 = new ArrayList();
                YB0 yb0D3 = zb0O3.iterator();
                while (yb0D3.Q) {
                    JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.optJSONArray(yb0D3.a());
                    if (jSONArrayOptJSONArray3 == null) {
                        c6976pw2 = null;
                    } else {
                        int i = AbstractC9316yf3.i(jSONArrayOptJSONArray3.optInt(0), 0, strOptString5.length());
                        int i2 = AbstractC9316yf3.i(jSONArrayOptJSONArray3.optInt(1), i, strOptString5.length());
                        int iOptInt = jSONArrayOptJSONArray3.optInt(2);
                        int iOptInt2 = jSONArrayOptJSONArray3.optInt(3);
                        int iOptInt3 = jSONArrayOptJSONArray3.optInt(4);
                        c6976pw2 = new C6976pw2(i, i2, new C7244qw2(iOptInt, iOptInt2, (iOptInt3 & 1) != 0, (iOptInt3 & 2) != 0, (iOptInt3 & 4) != 0, (iOptInt3 & 8) != 0, (iOptInt3 & 16) != 0));
                    }
                    if (c6976pw2 != null) {
                        arrayList3.add(c6976pw2);
                    }
                    jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                    yb0D3 = yb0D3;
                    strOptString4 = strOptString4;
                    strOptString3 = strOptString3;
                }
                str = strOptString3;
                str2 = strOptString4;
                list = arrayList3;
            }
            arrayList2.add(new C6172mw2(jSONObject2.optLong("a"), strOptString5, list));
            jSONArray = jSONArray3;
            yb0D2 = yb0D2;
            lValueOf = lValueOf;
            numValueOf = numValueOf;
            strOptString4 = str2;
            strOptString3 = str;
        }
        String str3 = strOptString3;
        Long l = lValueOf;
        String str4 = strOptString4;
        Integer num = numValueOf;
        ZB0 zb0O4 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
        ArrayList<JSONObject> arrayList4 = new ArrayList();
        YB0 yb0D4 = zb0O4.iterator();
        while (yb0D4.Q) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(yb0D4.a());
            if (jSONObjectOptJSONObject != null) {
                arrayList4.add(jSONObjectOptJSONObject);
            }
        }
        ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList4, 10));
        for (JSONObject jSONObject3 : arrayList4) {
            arrayList5.add(new PO0(jSONObject3.optString("path"), jSONObject3.optString("content")));
        }
        return new QO0(j, strOptString, strOptString2, arrayList, str3, str4, num, l, jOptLong, arrayList2, arrayList5, jSONObject.optInt("cut"));
    }

    public static String j(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(k((QO0) it.next()));
        }
        return new JSONObject().put("v", 1).put("runs", jSONArray).toString();
    }

    public static JSONObject k(QO0 qo0) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("id", qo0.a).put("place", qo0.b).put("prompt", qo0.c).put("command", new JSONArray((Collection) qo0.d)).put("kind", qo0.e).put("status", qo0.f);
        Object obj = qo0.g;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("exit", obj);
        Object obj2 = qo0.h;
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("took", obj2).put("start", qo0.i).put("cut", qo0.l);
        JSONArray jSONArray = new JSONArray();
        for (C6172mw2 c6172mw2 : qo0.j) {
            JSONObject jSONObjectPut4 = new JSONObject().put("t", c6172mw2.a).put("a", c6172mw2.c);
            List<C6976pw2> list = c6172mw2.b;
            if (!list.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                for (C6976pw2 c6976pw2 : list) {
                    JSONArray jSONArrayPut = new JSONArray().put(c6976pw2.a).put(c6976pw2.b);
                    C7244qw2 c7244qw2 = c6976pw2.c;
                    JSONArray jSONArrayPut2 = jSONArrayPut.put(c7244qw2.a).put(c7244qw2.b);
                    int i = 0;
                    int i2 = (c7244qw2.d ? 2 : 0) | (c7244qw2.c ? 1 : 0) | (c7244qw2.e ? 4 : 0) | (c7244qw2.f ? 8 : 0);
                    if (c7244qw2.g) {
                        i = 16;
                    }
                    jSONArray2.put(jSONArrayPut2.put(i2 | i));
                }
                jSONObjectPut4.put("s", jSONArray2);
            }
            jSONArray.put(jSONObjectPut4);
        }
        JSONObject jSONObjectPut5 = jSONObjectPut3.put("lines", jSONArray);
        JSONArray jSONArray3 = new JSONArray();
        for (PO0 po0 : qo0.k) {
            jSONArray3.put(new JSONObject().put("path", po0.a).put("content", po0.b));
        }
        return jSONObjectPut5.put("files", jSONArray3);
    }

    public static final long l(float f, long j, long j2) {
        C7219qq1 c7219qq1 = GM.t;
        long jA = C8427vM.a(j, c7219qq1);
        long jA2 = C8427vM.a(j2, c7219qq1);
        float fD = C8427vM.d(jA);
        float fH = C8427vM.h(jA);
        float fG = C8427vM.g(jA);
        float fE = C8427vM.e(jA);
        float fD2 = C8427vM.d(jA2);
        float fH2 = C8427vM.h(jA2);
        float fG2 = C8427vM.g(jA2);
        float fE2 = C8427vM.e(jA2);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return C8427vM.a(f(ZF2.j(fH, fH2, f), ZF2.j(fG, fG2, f), ZF2.j(fE, fE2, f), ZF2.j(fD, fD2, f), c7219qq1), C8427vM.f(j2));
    }

    public static final float m(long j) {
        CM cmF = C8427vM.f(j);
        if (!AbstractC9231yM.a(cmF.b, AbstractC9231yM.a)) {
            throw new IllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) AbstractC9231yM.b(cmF.b)));
        }
        double dH = C8427vM.h(j);
        C3377cV1 c3377cV1 = ((C4448gV1) cmF).p;
        double d = c3377cV1.d(dH);
        float fD = (float) ((c3377cV1.d(C8427vM.e(j)) * 0.0722d) + (c3377cV1.d(C8427vM.g(j)) * 0.7152d) + (d * 0.2126d));
        if (fD < 0.0f) {
            fD = 0.0f;
        }
        if (fD > 1.0f) {
            return 1.0f;
        }
        return fD;
    }

    public static final int n(long j) {
        float[] fArr = GM.a;
        return (int) (C8427vM.a(j, GM.c) >>> 32);
    }
}
