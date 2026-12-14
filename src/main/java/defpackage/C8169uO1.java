package defpackage;

/* JADX INFO: renamed from: uO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8169uO1 {
    public final String a;
    public final long b;
    public final String c;

    public C8169uO1(String str, long j, String str2) {
        this.a = str;
        this.b = j;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8169uO1)) {
            return false;
        }
        C8169uO1 c8169uO1 = (C8169uO1) obj;
        return AbstractC2894ag3.b(this.a, c8169uO1.a) && this.b == c8169uO1.b && AbstractC2894ag3.b(this.c, c8169uO1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + PU1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(text=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", kind=");
        return NK.h(sb, this.c, ")");
    }
}
