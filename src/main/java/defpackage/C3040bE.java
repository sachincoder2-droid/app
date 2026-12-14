package defpackage;

/* JADX INFO: renamed from: bE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3040bE {
    public final boolean a;
    public final String b;
    public final long c;

    public C3040bE(long j, String str, boolean z) {
        this.a = z;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3040bE)) {
            return false;
        }
        C3040bE c3040bE = (C3040bE) obj;
        return this.a == c3040bE.a && AbstractC2894ag3.b(this.b, c3040bE.b) && this.c == c3040bE.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatLine(fromMaya=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
