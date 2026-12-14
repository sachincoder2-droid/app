package defpackage;

/* JADX INFO: renamed from: lS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5775lS2 extends AbstractC3429cg3 {
    public final String c;
    public final boolean d;

    public C5775lS2(String str, boolean z) {
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5775lS2)) {
            return false;
        }
        C5775lS2 c5775lS2 = (C5775lS2) obj;
        return AbstractC2894ag3.b(this.c, c5775lS2.c) && this.d == c5775lS2.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Url(url=");
        sb.append(this.c);
        sb.append(", searched=");
        return PU1.e(sb, this.d, ")");
    }
}
