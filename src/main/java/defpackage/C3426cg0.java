package defpackage;

/* JADX INFO: renamed from: cg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3426cg0 {
    public final C2206Vf0 a;
    public final String b;
    public final String c;
    public final String d;

    public C3426cg0(C2206Vf0 c2206Vf0, String str, String str2, String str3) {
        this.a = c2206Vf0;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3426cg0)) {
            return false;
        }
        C3426cg0 c3426cg0 = (C3426cg0) obj;
        return AbstractC2894ag3.b(this.a, c3426cg0.a) && AbstractC2894ag3.b(this.b, c3426cg0.b) && AbstractC2894ag3.b(this.c, c3426cg0.c) && AbstractC2894ag3.b(this.d, c3426cg0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(folder=");
        sb.append(this.a);
        sb.append(", personId=");
        sb.append(this.b);
        sb.append(", personName=");
        sb.append(this.c);
        sb.append(", album=");
        return NK.h(sb, this.d, ")");
    }
}
