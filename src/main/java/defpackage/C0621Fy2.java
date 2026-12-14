package defpackage;

/* JADX INFO: renamed from: Fy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0621Fy2 extends L93 {
    public final C7787sy2 b;
    public final boolean c;

    public C0621Fy2(C7787sy2 c7787sy2, boolean z) {
        this.b = c7787sy2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0621Fy2)) {
            return false;
        }
        C0621Fy2 c0621Fy2 = (C0621Fy2) obj;
        return AbstractC2894ag3.b(this.b, c0621Fy2.b) && this.c == c0621Fy2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Flying(flight=");
        sb.append(this.b);
        sb.append(", attached=");
        return PU1.e(sb, this.c, ")");
    }
}
