package defpackage;

/* JADX INFO: renamed from: Wl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2334Wl0 extends Ta3 {
    public final String a;
    public final String b;
    public final int c;

    public C2334Wl0(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2334Wl0)) {
            return false;
        }
        C2334Wl0 c2334Wl0 = (C2334Wl0) obj;
        return AbstractC2894ag3.b(this.a, c2334Wl0.a) && AbstractC2894ag3.b(this.b, c2334Wl0.b) && this.c == c2334Wl0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(sha=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", files=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
