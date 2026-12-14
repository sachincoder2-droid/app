package defpackage;

/* JADX INFO: renamed from: Cz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0312Cz1 {
    public final KA1 a;
    public final boolean b;

    public C0312Cz1(KA1 ka1, boolean z) {
        this.a = ka1;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0312Cz1)) {
            return false;
        }
        C0312Cz1 c0312Cz1 = (C0312Cz1) obj;
        return AbstractC2894ag3.b(this.a, c0312Cz1.a) && this.b == c0312Cz1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Waited(row=");
        sb.append(this.a);
        sb.append(", reportEnd=");
        return PU1.e(sb, this.b, ")");
    }
}
