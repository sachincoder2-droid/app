package defpackage;

/* JADX INFO: renamed from: Vl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2230Vl0 extends Ra3 {
    public final String b;
    public final String c;
    public final int d;

    public C2230Vl0(String str, int i, String str2) {
        this.b = str;
        this.c = str2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2230Vl0)) {
            return false;
        }
        C2230Vl0 c2230Vl0 = (C2230Vl0) obj;
        return AbstractC2894ag3.b(this.b, c2230Vl0.b) && AbstractC2894ag3.b(this.c, c2230Vl0.c) && this.d == c2230Vl0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC9355yo2.d(this.b.hashCode() * 31, this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Updated(from=");
        sb.append(this.b);
        sb.append(", to=");
        sb.append(this.c);
        sb.append(", files=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
