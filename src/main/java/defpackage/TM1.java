package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TM1 extends AbstractC5833lf3 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;

    public TM1(String str, int i, String str2, String str3, String str4) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TM1)) {
            return false;
        }
        TM1 tm1 = (TM1) obj;
        return AbstractC2894ag3.b(this.b, tm1.b) && AbstractC2894ag3.b(this.c, tm1.c) && AbstractC2894ag3.b(this.d, tm1.d) && AbstractC2894ag3.b(this.e, tm1.e) && this.f == tm1.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.b.hashCode() * 31, this.c, 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ring(callId=");
        sb.append(this.b);
        sb.append(", from=");
        sb.append(this.c);
        sb.append(", kind=");
        sb.append(this.d);
        sb.append(", persona=");
        sb.append(this.e);
        sb.append(", ringSec=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }
}
