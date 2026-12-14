package defpackage;

/* JADX INFO: renamed from: Xe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2409Xe {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final String i;

    public C2409Xe(String str, String str2, String str3, String str4, long j, boolean z, boolean z2, boolean z3, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2409Xe)) {
            return false;
        }
        C2409Xe c2409Xe = (C2409Xe) obj;
        return AbstractC2894ag3.b(this.a, c2409Xe.a) && AbstractC2894ag3.b(this.b, c2409Xe.b) && AbstractC2894ag3.b(this.c, c2409Xe.c) && AbstractC2894ag3.b(this.d, c2409Xe.d) && this.e == c2409Xe.e && this.f == c2409Xe.f && this.g == c2409Xe.g && this.h == c2409Xe.h && AbstractC2894ag3.b(this.i, c2409Xe.i);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(PU1.b(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31, this.f), 31, this.g), 31, this.h);
        String str = this.i;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Notice(pkg=");
        sb.append(this.a);
        sb.append(", app=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", text=");
        sb.append(this.d);
        sb.append(", atMs=");
        sb.append(this.e);
        sb.append(", ongoing=");
        sb.append(this.f);
        sb.append(", groupSummary=");
        sb.append(this.g);
        sb.append(", silent=");
        sb.append(this.h);
        sb.append(", category=");
        return NK.h(sb, this.i, ")");
    }
}
