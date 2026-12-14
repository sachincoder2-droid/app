package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ST2 {
    public final String a;
    public final String b;
    public final long c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public ST2(String str, String str2, long j, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ST2)) {
            return false;
        }
        ST2 st2 = (ST2) obj;
        return AbstractC2894ag3.b(this.a, st2.a) && AbstractC2894ag3.b(this.b, st2.b) && this.c == st2.c && this.d == st2.d && this.e == st2.e && this.f == st2.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC7055qD2.i(AbstractC7055qD2.i(PU1.b(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhatsAppMessage(sender=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", timestamp=");
        sb.append(this.c);
        sb.append(", isBusiness=");
        sb.append(this.d);
        sb.append(", fromSelf=");
        sb.append(this.e);
        sb.append(", sentByMaya=");
        return PU1.e(sb, this.f, ")");
    }
}
