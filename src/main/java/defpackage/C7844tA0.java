package defpackage;

/* JADX INFO: renamed from: tA0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7844tA0 extends AbstractC8380vA0 {
    public final String a;
    public final String b;
    public final int c;

    public C7844tA0(int i, int i2, String str, String str2) {
        str2 = (i2 & 2) != 0 ? "" : str2;
        i = (i2 & 4) != 0 ? 0 : i;
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7844tA0)) {
            return false;
        }
        C7844tA0 c7844tA0 = (C7844tA0) obj;
        return AbstractC2894ag3.b(this.a, c7844tA0.a) && AbstractC2894ag3.b(this.b, c7844tA0.b) && this.c == c7844tA0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Denied(code=");
        sb.append(this.a);
        sb.append(", error=");
        sb.append(this.b);
        sb.append(", http=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
