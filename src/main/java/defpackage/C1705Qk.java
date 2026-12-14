package defpackage;

/* JADX INFO: renamed from: Qk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1705Qk {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public C1705Qk(long j, String str, String str2, String str3, String str4, String str5) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1705Qk)) {
            return false;
        }
        C1705Qk c1705Qk = (C1705Qk) obj;
        return this.a == c1705Qk.a && AbstractC2894ag3.b(this.b, c1705Qk.b) && AbstractC2894ag3.b(this.c, c1705Qk.c) && AbstractC2894ag3.b(this.d, c1705Qk.d) && AbstractC2894ag3.b(this.e, c1705Qk.e) && AbstractC2894ag3.b(this.f, c1705Qk.f);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31);
        String str = this.e;
        return this.f.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(atMs=");
        sb.append(this.a);
        sb.append(", chat=");
        sb.append(this.b);
        sb.append(", incoming=");
        sb.append(this.c);
        sb.append(", reply=");
        sb.append(this.d);
        sb.append(", skipped=");
        sb.append(this.e);
        sb.append(", via=");
        return NK.h(sb, this.f, ")");
    }
}
