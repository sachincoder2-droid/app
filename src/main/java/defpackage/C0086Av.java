package defpackage;

/* JADX INFO: renamed from: Av, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0086Av {
    public final int a = 1;
    public final boolean b;
    public final boolean c;

    public C0086Av(boolean z, boolean z2) {
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0086Av)) {
            return false;
        }
        C0086Av c0086Av = (C0086Av) obj;
        return this.a == c0086Av.a && this.b == c0086Av.b && this.c == c0086Av.c && "5.2.73".equals("5.2.73");
    }

    public final int hashCode() {
        return ((Boolean.hashCode(this.c) + AbstractC7055qD2.i(Integer.hashCode(this.a) * 31, 31, this.b)) * 31) + 1561362481;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Values(ring=");
        sb.append(this.a);
        sb.append(", fsi=");
        sb.append(this.b);
        sb.append(", push=");
        return PU1.e(sb, this.c, ", appVersion=5.2.73)");
    }
}
