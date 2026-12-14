package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: nI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6269nI0 {
    public static final byte[] h = "HASIHD01".getBytes(SD.b);
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float[] e;
    public final float f;
    public final C6682oq0 g;

    public C6269nI0(int i, int i2, float f, float f2, float[] fArr, float f3) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = fArr;
        this.f = f3;
        this.g = new C6682oq0(f, i2, f2, 14591);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String str = String.format(locale, "%.4f", Arrays.copyOf(new Object[]{Float.valueOf(this.c)}, 1));
        String str2 = String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(this.d)}, 1));
        StringBuilder sb = new StringBuilder("head v2 run=");
        AbstractC0094Ax.s(this.b, " bar=", str, " hi=", sb);
        sb.append(str2);
        return sb.toString();
    }
}
