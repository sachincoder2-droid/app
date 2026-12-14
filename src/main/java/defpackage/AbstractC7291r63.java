package defpackage;

import android.util.Base64;

/* JADX INFO: renamed from: r63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7291r63 {
    public static final int[] a = {63, 145, 34, 122, 196, 8, 94, 179, 17, 215, 108, 154, 64, 226, 133, 29};
    public static C6986pz0 b;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String d(String str) {
        if (str.length() == 0) {
            return "";
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            int length = bArrDecode.length;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) ((bArrDecode[i] & 255) ^ a[i % 16]);
            }
            return new String(bArr, SD.a);
        } catch (Exception unused) {
            return "";
        }
    }

    public abstract void b(Throwable th);

    public abstract void c(C6956pr2 c6956pr2);
}
