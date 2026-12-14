package defpackage;

import java.util.Locale;

/* JADX INFO: renamed from: vg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8517vg3 {
    public static String a(String str, String str2) {
        return AbstractC1258Mc0.j("msg\u0001", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC5868ln2.s0(str2).toString());
    }

    public static long b(int i) {
        int i2 = i % 36000;
        if (i2 < 0) {
            i2 += 36000;
        }
        int i3 = i2 / 9000;
        int i4 = i2 % 9000;
        if (i3 % 2 != 0) {
            i4 = 9000 - i4;
        }
        long j = (((long) i4) * 3373259426L) / 18000;
        long j2 = (j * j) >> 30;
        long j3 = j;
        for (int i5 = 1; i5 < 8; i5++) {
            long j4 = ((long) i5) * 2;
            j3 = (-((j3 * j2) >> 30)) / ((1 + j4) * j4);
            j += j3;
        }
        long j5 = (j + 32768) >> 16;
        return i3 >= 2 ? -j5 : j5;
    }

    public static final int c(String str, boolean z, boolean z2) {
        if (z || !str.equals("whiteboard")) {
            return (z && z2 && !str.equals("whiteboard")) ? 2 : 1;
        }
        return 3;
    }
}
