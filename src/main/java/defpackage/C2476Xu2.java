package defpackage;

/* JADX INFO: renamed from: Xu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2476Xu2 extends AbstractC4624h83 {
    public final C0584Fp1 b;
    public final long c;

    public C2476Xu2(C0584Fp1 c0584Fp1, long j) {
        this.b = c0584Fp1;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2476Xu2)) {
            return false;
        }
        C2476Xu2 c2476Xu2 = (C2476Xu2) obj;
        return AbstractC2894ag3.b(this.b, c2476Xu2.b) && this.c == c2476Xu2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Prepared(offer=" + this.b + ", nowMs=" + this.c + ")";
    }
}
