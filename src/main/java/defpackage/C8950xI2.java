package defpackage;

/* JADX INFO: renamed from: xI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8950xI2 {
    public final C5911ly1 a;
    public final C9185yA1 b;
    public final boolean c;
    public final String d;

    public C8950xI2(C5911ly1 c5911ly1, C9185yA1 c9185yA1, boolean z, String str) {
        this.a = c5911ly1;
        this.b = c9185yA1;
        this.c = z;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8950xI2)) {
            return false;
        }
        C8950xI2 c8950xI2 = (C8950xI2) obj;
        return AbstractC2894ag3.b(this.a, c8950xI2.a) && AbstractC2894ag3.b(this.b, c8950xI2.b) && this.c == c8950xI2.c && AbstractC2894ag3.b(this.d, c8950xI2.d);
    }

    public final int hashCode() {
        C5911ly1 c5911ly1 = this.a;
        int iHashCode = (c5911ly1 == null ? 0 : c5911ly1.hashCode()) * 31;
        C9185yA1 c9185yA1 = this.b;
        return this.d.hashCode() + AbstractC7055qD2.i((iHashCode + (c9185yA1 != null ? c9185yA1.hashCode() : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdateStep(ack=");
        sb.append(this.a);
        sb.append(", tell=");
        sb.append(this.b);
        sb.append(", changed=");
        sb.append(this.c);
        sb.append(", what=");
        return NK.h(sb, this.d, ")");
    }
}
