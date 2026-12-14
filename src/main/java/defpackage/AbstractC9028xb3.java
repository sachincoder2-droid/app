package defpackage;

import java.util.List;

/* JADX INFO: renamed from: xb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9028xb3 {
    public static boolean a(int i, C1385Ni c1385Ni, long j, boolean z) {
        if (i >= 34 && !z && c1385Ni.a > 0) {
            long j2 = c1385Ni.b;
            if (j2 > 0 && j - j2 < 604800000) {
                return true;
            }
        }
        return false;
    }

    public static int b(int i, boolean z, String str, boolean z2, boolean z3, boolean z4) {
        if (i < 34 || !z || !z2 || str == null || !AbstractC5868ln2.x(str, "microphone", true)) {
            return 1;
        }
        if (z3) {
            return z4 ? 4 : 3;
        }
        return 2;
    }

    public static float c(float f, float f2, float f3, float f4, float f5) {
        float f6 = 0.0f;
        if (f5 <= 0.0f) {
            return 0.0f;
        }
        float f7 = 1.0f;
        if (f5 >= 1.0f) {
            return 1.0f;
        }
        float f8 = f5;
        for (int i = 0; i < 8; i++) {
            float fD = d(f, f3, f8) - f5;
            if (Math.abs(fD) < 1.0E-5f) {
                return e(f2, f4, f8);
            }
            float f9 = 1;
            float f10 = f9 - f8;
            float fC = AbstractC6494o8.c(f9, f3, 3.0f * f8 * f8, AbstractC6494o8.c(f3, f, f10 * 6.0f * f8, f10 * 3.0f * f10 * f));
            if (Math.abs(fC) >= 1.0E-6f) {
                f8 -= fD / fC;
            }
        }
        float f11 = f5;
        for (int i2 = 0; i2 < 40; i2++) {
            float fD2 = d(f, f3, f11);
            if (Math.abs(fD2 - f5) < 1.0E-5f) {
                return e(f2, f4, f11);
            }
            if (fD2 < f5) {
                f6 = f11;
            } else {
                f7 = f11;
            }
            f11 = (f6 + f7) / 2.0f;
        }
        return e(f2, f4, f11);
    }

    public static final float d(float f, float f2, float f3) {
        float f4 = 1 - f3;
        float f5 = 3.0f * f4;
        return (f3 * f3 * f3) + (f5 * f3 * f3 * f2) + (f4 * f5 * f3 * f);
    }

    public static final float e(float f, float f2, float f3) {
        float f4 = 1 - f3;
        float f5 = 3.0f * f4;
        return (f3 * f3 * f3) + (f5 * f3 * f3 * f2) + (f4 * f5 * f3 * f);
    }

    public static boolean f(String str) {
        char cCharAt;
        int length = str.length();
        if (1 > length || length >= 41) {
            return false;
        }
        char cCharAt2 = str.charAt(0);
        if (('a' > cCharAt2 || cCharAt2 >= '{') && ('0' > (cCharAt = str.charAt(0)) || cCharAt >= ':')) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt3 = str.charAt(i);
            if (('a' > cCharAt3 || cCharAt3 >= '{') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '.' || cCharAt3 == '-' || cCharAt3 == '_')) {
                return false;
            }
        }
        return !AbstractC5868ln2.x(str, "..", false);
    }

    public static boolean g(String str) {
        if (str.length() == 0 || str.length() > 120) {
            return false;
        }
        List<String> listD0 = AbstractC5868ln2.d0(str, new char[]{'/'}, 0, 6);
        if (listD0.size() > 2) {
            return false;
        }
        if (listD0.isEmpty()) {
            return true;
        }
        for (String str2 : listD0) {
            if (str2.length() > 0 && !str2.equals(".") && !str2.equals("..") && !AbstractC8011tn2.u(str2, ".", false)) {
                for (int i = 0; i < str2.length(); i++) {
                    char cCharAt = str2.charAt(i);
                    if (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '.' || cCharAt == '-' || cCharAt == '_'))) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
