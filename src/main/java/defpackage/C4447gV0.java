package defpackage;

/* JADX INFO: renamed from: gV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4447gV0 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final String d;

    public C4447gV0(String str, String str2, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4447gV0)) {
            return false;
        }
        C4447gV0 c4447gV0 = (C4447gV0) obj;
        return this.a == c4447gV0.a && this.b == c4447gV0.b && AbstractC2894ag3.b(this.c, c4447gV0.c) && AbstractC2894ag3.b(this.d, c4447gV0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(success=");
        sb.append(this.a);
        sb.append(", partial=");
        sb.append(this.b);
        sb.append(", message=");
        sb.append(this.c);
        sb.append(", board=");
        return NK.h(sb, this.d, ")");
    }
}
