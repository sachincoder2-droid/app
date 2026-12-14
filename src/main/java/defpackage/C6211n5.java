package defpackage;

/* JADX INFO: renamed from: n5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6211n5 extends AbstractC6479o5 {
    public final String a;
    public final String b;
    public final boolean c;

    public C6211n5(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    @Override // defpackage.AbstractC6479o5
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6211n5)) {
            return false;
        }
        C6211n5 c6211n5 = (C6211n5) obj;
        return AbstractC2894ag3.b(this.a, c6211n5.a) && AbstractC2894ag3.b(this.b, c6211n5.b) && this.c == c6211n5.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Header(title=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", warn=");
        return PU1.e(sb, this.c, ")");
    }
}
