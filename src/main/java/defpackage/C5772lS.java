package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: lS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5772lS {
    public final long a;

    public /* synthetic */ C5772lS(long j) {
        this.a = j;
    }

    public static final long a(int i, int i2, int i3, int i4) {
        if (!(i3 >= 0 && i >= 0)) {
            Bf3.r("minHeight(" + i3 + ") and minWidth(" + i + ") must be >= 0");
            throw null;
        }
        if (!(i2 >= i)) {
            Bf3.r("maxWidth(" + i2 + ") must be >= minWidth(" + i + ')');
            throw null;
        }
        if (i4 >= i3) {
            return AbstractC5848li3.i(i, i2, i3, i4);
        }
        Bf3.r("maxHeight(" + i4 + ") must be >= minHeight(" + i3 + ')');
        throw null;
    }

    public static /* synthetic */ long b(long j, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = k(j);
        }
        if ((i5 & 2) != 0) {
            i2 = i(j);
        }
        if ((i5 & 4) != 0) {
            i3 = j(j);
        }
        if ((i5 & 8) != 0) {
            i4 = h(j);
        }
        return a(i, i2, i3, i4);
    }

    public static final boolean c(long j, long j2) {
        return j == j2;
    }

    public static final boolean d(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        return (((int) (j >> (i2 + 46))) & ((1 << (18 - i2)) - 1)) != 0;
    }

    public static final boolean e(long j) {
        int i = (int) (3 & j);
        return (((int) (j >> 33)) & ((1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1)) != 0;
    }

    public static final boolean f(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        int i3 = (1 << (18 - i2)) - 1;
        int i4 = ((int) (j >> (i2 + 15))) & i3;
        int i5 = ((int) (j >> (i2 + 46))) & i3;
        return i4 == (i5 == 0 ? Reader.READ_DONE : i5 - 1);
    }

    public static final boolean g(long j) {
        int i = (int) (3 & j);
        int i2 = (1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1;
        int i3 = ((int) (j >> 2)) & i2;
        int i4 = ((int) (j >> 33)) & i2;
        return i3 == (i4 == 0 ? Reader.READ_DONE : i4 - 1);
    }

    public static final int h(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        int i3 = ((int) (j >> (i2 + 46))) & ((1 << (18 - i2)) - 1);
        return i3 == 0 ? Reader.READ_DONE : i3 - 1;
    }

    public static final int i(long j) {
        int i = (int) (3 & j);
        int i2 = ((int) (j >> 33)) & ((1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1);
        return i2 == 0 ? Reader.READ_DONE : i2 - 1;
    }

    public static final int j(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        return ((int) (j >> (i2 + 15))) & ((1 << (18 - i2)) - 1);
    }

    public static final int k(long j) {
        int i = (int) (3 & j);
        return ((int) (j >> 2)) & ((1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1);
    }

    public static String l(long j) {
        int i = i(j);
        String strValueOf = i == Integer.MAX_VALUE ? "Infinity" : String.valueOf(i);
        int iH = h(j);
        String strValueOf2 = iH != Integer.MAX_VALUE ? String.valueOf(iH) : "Infinity";
        StringBuilder sb = new StringBuilder("Constraints(minWidth = ");
        sb.append(k(j));
        sb.append(", maxWidth = ");
        sb.append(strValueOf);
        sb.append(", minHeight = ");
        sb.append(j(j));
        sb.append(", maxHeight = ");
        return AbstractC6079mb1.g(sb, strValueOf2, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5772lS) {
            return this.a == ((C5772lS) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return l(this.a);
    }
}
