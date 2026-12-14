package defpackage;

/* JADX INFO: renamed from: mE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5984mE {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public C5984mE(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5984mE)) {
            return false;
        }
        C5984mE c5984mE = (C5984mE) obj;
        return AbstractC2894ag3.b(this.a, c5984mE.a) && AbstractC2894ag3.b(this.b, c5984mE.b) && AbstractC2894ag3.b(this.c, c5984mE.c) && AbstractC2894ag3.b(this.d, c5984mE.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Call(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", arguments=");
        sb.append(this.c);
        sb.append(", extra=");
        return NK.h(sb, this.d, ")");
    }
}
