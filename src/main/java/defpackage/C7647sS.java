package defpackage;

/* JADX INFO: renamed from: sS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7647sS {
    public final String a;
    public final String b;
    public final String c;

    public C7647sS(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7647sS)) {
            return false;
        }
        C7647sS c7647sS = (C7647sS) obj;
        return AbstractC2894ag3.b(this.a, c7647sS.a) && AbstractC2894ag3.b(this.b, c7647sS.b) && AbstractC2894ag3.b(this.c, c7647sS.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hit(name=");
        sb.append(this.a);
        sb.append(", address=");
        sb.append(this.b);
        sb.append(", label=");
        return NK.h(sb, this.c, ")");
    }
}
