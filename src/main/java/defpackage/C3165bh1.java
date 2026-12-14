package defpackage;

/* JADX INFO: renamed from: bh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3165bh1 {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final long f;

    public C3165bh1(int i, long j, String str, String str2, String str3, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = str3;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3165bh1)) {
            return false;
        }
        C3165bh1 c3165bh1 = (C3165bh1) obj;
        return this.a == c3165bh1.a && AbstractC2894ag3.b(this.b, c3165bh1.b) && AbstractC2894ag3.b(this.c, c3165bh1.c) && this.d == c3165bh1.d && AbstractC2894ag3.b(this.e, c3165bh1.e) && this.f == c3165bh1.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31, this.d), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MissionStep(step=");
        sb.append(this.a);
        sb.append(", tool=");
        sb.append(this.b);
        sb.append(", args=");
        sb.append(this.c);
        sb.append(", ok=");
        sb.append(this.d);
        sb.append(", result=");
        sb.append(this.e);
        sb.append(", at=");
        return AbstractC3708dj.i(this.f, ")", sb);
    }
}
