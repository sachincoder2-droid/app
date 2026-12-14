package defpackage;

/* JADX INFO: renamed from: Ek2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0461Ek2 {
    public final float a;
    public final boolean b;
    public final boolean c;
    public final float d;

    public C0461Ek2(float f, boolean z, boolean z2, float f2) {
        this.a = f;
        this.b = z;
        this.c = z2;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0461Ek2)) {
            return false;
        }
        C0461Ek2 c0461Ek2 = (C0461Ek2) obj;
        return Float.compare(this.a, c0461Ek2.a) == 0 && this.b == c0461Ek2.b && this.c == c0461Ek2.c && Float.compare(this.d, c0461Ek2.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC7055qD2.i(AbstractC7055qD2.i(Float.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "Verdict(score=" + this.a + ", accept=" + this.b + ", block=" + this.c + ", threshold=" + this.d + ")";
    }
}
