package defpackage;

/* JADX INFO: renamed from: e9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3821e9 {
    public final long a;
    public final long b;
    public final int c;
    public final boolean d;
    public final String e;

    public C3821e9(int i, long j, long j2, String str, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = z;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3821e9)) {
            return false;
        }
        C3821e9 c3821e9 = (C3821e9) obj;
        return this.a == c3821e9.a && this.b == c3821e9.b && this.c == c3821e9.c && this.d == c3821e9.d && AbstractC2894ag3.b(this.e, c3821e9.e);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC0707Gu0.q(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31, this.d);
        String str = this.e;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(tsMs=");
        sb.append(this.a);
        sb.append(", speakerHash=");
        sb.append(this.b);
        sb.append(", durationMs=");
        sb.append(this.c);
        sb.append(", isOwner=");
        sb.append(this.d);
        sb.append(", text=");
        return NK.h(sb, this.e, ")");
    }
}
