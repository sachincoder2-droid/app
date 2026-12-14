package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KJ1 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public KJ1(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KJ1)) {
            return false;
        }
        KJ1 kj1 = (KJ1) obj;
        return this.a == kj1.a && this.b == kj1.b && this.c == kj1.c && this.d == kj1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(this.a * 31, 31, this.b), 31, this.c), 31, this.d), 31, true);
    }

    public KJ1(boolean z, int i) {
        this((i & 1) != 0 ? false : z, true, true, 1, true, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KJ1(boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5) {
        EQ eq = AbstractC4208fc.a;
        int i2 = !z ? 262152 : 262144;
        i2 = i == 2 ? i2 | 8192 : i2;
        this(z5 ? i2 : i2 | 512, i == 1, z2, z3, z4, false);
    }
}
