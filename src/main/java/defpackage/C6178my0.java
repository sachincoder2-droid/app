package defpackage;

/* JADX INFO: renamed from: my0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6178my0 {
    public final String a;
    public final String b;
    public final C2296Wb2 c;
    public final long d;

    public C6178my0(String str, String str2, C2296Wb2 c2296Wb2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = str;
        this.b = str2;
        this.c = c2296Wb2;
        this.d = jCurrentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6178my0)) {
            return false;
        }
        C6178my0 c6178my0 = (C6178my0) obj;
        return AbstractC2894ag3.b(this.a, c6178my0.a) && AbstractC2894ag3.b(this.b, c6178my0.b) && AbstractC2894ag3.b(this.c, c6178my0.c) && this.d == c6178my0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Made(location=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
