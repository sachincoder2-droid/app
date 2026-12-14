package defpackage;

/* JADX INFO: renamed from: Qk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1708Qk2 extends AbstractC5143j53 {
    public final String c;
    public final String d;
    public final boolean e;

    public C1708Qk2(String str, String str2, boolean z) {
        this.c = str;
        this.d = str2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1708Qk2)) {
            return false;
        }
        C1708Qk2 c1708Qk2 = (C1708Qk2) obj;
        return AbstractC2894ag3.b(this.c, c1708Qk2.c) && AbstractC2894ag3.b(this.d, c1708Qk2.d) && this.e == c1708Qk2.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC9355yo2.d(this.c.hashCode() * 31, this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Nudge(promise=");
        sb.append(this.c);
        sb.append(", kind=");
        sb.append(this.d);
        sb.append(", live=");
        return PU1.e(sb, this.e, ")");
    }
}
