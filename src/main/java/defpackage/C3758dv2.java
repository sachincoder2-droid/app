package defpackage;

/* JADX INFO: renamed from: dv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3758dv2 extends AbstractC4624h83 {
    public final P73 b;
    public final long c;

    public C3758dv2(P73 p73, long j) {
        this.b = p73;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3758dv2)) {
            return false;
        }
        C3758dv2 c3758dv2 = (C3758dv2) obj;
        return AbstractC2894ag3.b(this.b, c3758dv2.b) && this.c == c3758dv2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Tapped(answer=" + this.b + ", nowMs=" + this.c + ")";
    }
}
