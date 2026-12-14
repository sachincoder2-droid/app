package defpackage;

/* JADX INFO: renamed from: Ke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1058Ke {
    public final String a;
    public final String b;
    public final long c;
    public final String d;

    public C1058Ke(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1058Ke)) {
            return false;
        }
        C1058Ke c1058Ke = (C1058Ke) obj;
        return AbstractC2894ag3.b(this.a, c1058Ke.a) && AbstractC2894ag3.b(this.b, c1058Ke.b) && this.c == c1058Ke.c && AbstractC2894ag3.b(this.d, c1058Ke.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + PU1.b(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Archive(path=");
        sb.append(this.a);
        sb.append(", packageName=");
        sb.append(this.b);
        sb.append(", versionCode=");
        sb.append(this.c);
        sb.append(", label=");
        return NK.h(sb, this.d, ")");
    }
}
