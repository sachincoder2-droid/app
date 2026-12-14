package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: dl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3718dl1 {
    public static final C7781sx0 f = new C7781sx0();
    public final long[] a;
    public final int[] b;
    public final boolean[] c;
    public final int d;
    public final C7781sx0 e;

    public C3718dl1(long[] jArr, int[] iArr, boolean[] zArr, int i, C7781sx0 c7781sx0) {
        this.a = jArr;
        this.b = iArr;
        this.c = zArr;
        this.d = i;
        this.e = c7781sx0;
    }

    public final int a(int i, String str) {
        if (i < 0) {
            return -1;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            int iBinarySearch = Arrays.binarySearch(this.a, (((long) i) << 16) | ((long) str.charAt(i2)));
            if (iBinarySearch < 0) {
                return -1;
            }
            i = this.b[iBinarySearch];
        }
        return i;
    }
}
