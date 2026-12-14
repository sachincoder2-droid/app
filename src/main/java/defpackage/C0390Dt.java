package defpackage;

/* JADX INFO: renamed from: Dt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0390Dt {
    public final int a;
    public final String b;
    public final boolean c;
    public final long d;

    public C0390Dt(int i, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0390Dt)) {
            return false;
        }
        C0390Dt c0390Dt = (C0390Dt) obj;
        return this.a == c0390Dt.a && AbstractC2894ag3.b(this.b, c0390Dt.b) && this.c == c0390Dt.c && this.d == c0390Dt.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC7055qD2.i(AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Bubble(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", mine=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
