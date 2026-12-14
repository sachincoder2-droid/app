package defpackage;

/* JADX INFO: renamed from: Fp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0582Fp {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public C0582Fp(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0582Fp)) {
            return false;
        }
        C0582Fp c0582Fp = (C0582Fp) obj;
        return this.a == c0582Fp.a && this.b == c0582Fp.b && this.c == c0582Fp.c && this.d == c0582Fp.d && this.e == c0582Fp.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Flags(enabled=");
        sb.append(this.a);
        sb.append(", keepWakeWord=");
        sb.append(this.b);
        sb.append(", keepScreenAwareness=");
        sb.append(this.c);
        sb.append(", keepGuardianMonitor=");
        sb.append(this.d);
        sb.append(", keepCharacter=");
        return PU1.e(sb, this.e, ")");
    }
}
