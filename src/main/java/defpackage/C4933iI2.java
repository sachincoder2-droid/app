package defpackage;

/* JADX INFO: renamed from: iI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4933iI2 {
    public final String a;
    public final int b;
    public final boolean c;

    public C4933iI2(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4933iI2)) {
            return false;
        }
        C4933iI2 c4933iI2 = (C4933iI2) obj;
        return AbstractC2894ag3.b(this.a, c4933iI2.a) && this.b == c4933iI2.b && this.c == c4933iI2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Latest(name=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", mandatory=");
        return PU1.e(sb, this.c, ")");
    }
}
