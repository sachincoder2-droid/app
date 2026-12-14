package defpackage;

/* JADX INFO: renamed from: dp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3732dp0 {
    public final String a;
    public final String b;
    public final String c;

    public C3732dp0(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3732dp0)) {
            return false;
        }
        C3732dp0 c3732dp0 = (C3732dp0) obj;
        return AbstractC2894ag3.b(this.a, c3732dp0.a) && AbstractC2894ag3.b(this.b, c3732dp0.b) && AbstractC2894ag3.b(this.c, c3732dp0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GzTile(game=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", sub=");
        return NK.h(sb, this.c, ")");
    }
}
