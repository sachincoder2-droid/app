package defpackage;

/* JADX INFO: renamed from: lR2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5771lR2 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;

    public C5771lR2(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5771lR2)) {
            return false;
        }
        C5771lR2 c5771lR2 = (C5771lR2) obj;
        return AbstractC2894ag3.b(this.a, c5771lR2.a) && AbstractC2894ag3.b(this.b, c5771lR2.b) && this.c == c5771lR2.c && AbstractC2894ag3.b(this.d, c5771lR2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + PU1.b(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatchItem(symbol=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", addedAt=");
        sb.append(this.c);
        sb.append(", note=");
        return NK.h(sb, this.d, ")");
    }
}
