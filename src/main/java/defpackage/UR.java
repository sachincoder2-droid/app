package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UR {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final String i;

    public UR(long j, String str, String str2, String str3, long j2, int i, boolean z, boolean z2, String str4) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = j2;
        this.f = i;
        this.g = z;
        this.h = z2;
        this.i = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UR)) {
            return false;
        }
        UR ur = (UR) obj;
        return this.a == ur.a && AbstractC2894ag3.b(this.b, ur.b) && AbstractC2894ag3.b(this.c, ur.c) && AbstractC2894ag3.b(this.d, ur.d) && this.e == ur.e && this.f == ur.f && this.g == ur.g && this.h == ur.h && AbstractC2894ag3.b(this.i, ur.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.f, PU1.b(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConsentRecord(id=");
        sb.append(this.a);
        sb.append(", userId=");
        sb.append(this.b);
        sb.append(", deviceId=");
        sb.append(this.c);
        sb.append(", level=");
        sb.append(this.d);
        sb.append(", optedInAt=");
        sb.append(this.e);
        sb.append(", termsVersion=");
        sb.append(this.f);
        sb.append(", ageDeclared18Plus=");
        sb.append(this.g);
        sb.append(", paymentVerified=");
        sb.append(this.h);
        sb.append(", event=");
        return NK.h(sb, this.i, ")");
    }
}
