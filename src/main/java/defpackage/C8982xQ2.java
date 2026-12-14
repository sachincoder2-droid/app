package defpackage;

/* JADX INFO: renamed from: xQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8982xQ2 {
    public final C0461Ek2 a;
    public final boolean b;

    public C8982xQ2(C0461Ek2 c0461Ek2, boolean z) {
        this.a = c0461Ek2;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8982xQ2)) {
            return false;
        }
        C8982xQ2 c8982xQ2 = (C8982xQ2) obj;
        return AbstractC2894ag3.b(this.a, c8982xQ2.a) && this.b == c8982xQ2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Result(verdict=" + this.a + ", block=" + this.b + ")";
    }
}
