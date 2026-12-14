package defpackage;

/* JADX INFO: renamed from: dq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3735dq {
    public final String a;
    public final String b;
    public final int c;

    public C3735dq(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3735dq)) {
            return false;
        }
        C3735dq c3735dq = (C3735dq) obj;
        return AbstractC2894ag3.b(this.a, c3735dq.a) && AbstractC2894ag3.b(this.b, c3735dq.b) && this.c == c3735dq.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Found(address=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", rssi=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
