package defpackage;

/* JADX INFO: renamed from: vM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8427vM {
    public static final long b = Qh3.d(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final /* synthetic */ int i = 0;
    public final long a;

    static {
        Qh3.d(4282664004L);
        c = Qh3.d(4287137928L);
        Qh3.d(4291611852L);
        d = Qh3.d(4294967295L);
        e = Qh3.d(4294901760L);
        Qh3.d(4278255360L);
        f = Qh3.d(4278190335L);
        Qh3.d(4294967040L);
        Qh3.d(4278255615L);
        Qh3.d(4294902015L);
        g = Qh3.b(0);
        h = Qh3.a(0.0f, 0.0f, 0.0f, 0.0f, GM.s);
    }

    public /* synthetic */ C8427vM(long j) {
        this.a = j;
    }

    public static final long a(long j, CM cm) {
        C3627dR c3627dRE;
        CM cmF = f(j);
        int i2 = cmF.c;
        int i3 = cm.c;
        if ((i2 | i3) < 0) {
            c3627dRE = Rh3.e(cmF, cm, 0);
        } else {
            C1495Oj1 c1495Oj1 = AbstractC4430gR.a;
            int i4 = i2 | (i3 << 6);
            Object objF = c1495Oj1.f(i4);
            if (objF == null) {
                objF = Rh3.e(cmF, cm, 0);
                c1495Oj1.i(i4, objF);
            }
            c3627dRE = (C3627dR) objF;
        }
        return c3627dRE.a(j);
    }

    public static long b(float f2, long j) {
        return Qh3.a(h(j), g(j), e(j), f2, f(j));
    }

    public static final boolean c(long j, long j2) {
        return j == j2;
    }

    public static final float d(long j) {
        float fD;
        float f2;
        if ((63 & j) == 0) {
            fD = (float) Te3.d((j >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fD = (float) Te3.d((j >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fD / f2;
    }

    public static final float e(long j) {
        int i2;
        int i3;
        int i4;
        if ((63 & j) == 0) {
            return ((float) Te3.d((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - AbstractC6897pe0.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final CM f(long j) {
        float[] fArr = GM.a;
        return GM.u[(int) (j & 63)];
    }

    public static final float g(long j) {
        int i2;
        int i3;
        int i4;
        if ((63 & j) == 0) {
            return ((float) Te3.d((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - AbstractC6897pe0.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final float h(long j) {
        int i2;
        int i3;
        int i4;
        if ((63 & j) == 0) {
            return ((float) Te3.d((j >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 48) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - AbstractC6897pe0.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static String i(long j) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(h(j));
        sb.append(", ");
        sb.append(g(j));
        sb.append(", ");
        sb.append(e(j));
        sb.append(", ");
        sb.append(d(j));
        sb.append(", ");
        return AbstractC6079mb1.g(sb, f(j).a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8427vM) {
            return this.a == ((C8427vM) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return i(this.a);
    }
}
