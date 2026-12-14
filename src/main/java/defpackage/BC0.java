package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BC0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final boolean g;

    public BC0(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = i;
        this.g = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BC0)) {
            return false;
        }
        BC0 bc0 = (BC0) obj;
        return this.a == bc0.a && this.b == bc0.b && this.c == bc0.c && this.d == bc0.d && this.e == bc0.e && this.f == bc0.f && this.g == bc0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC0707Gu0.q(this.f, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Evidence(paymentVerified=");
        sb.append(this.a);
        sb.append(", ageDeclared18Plus=");
        sb.append(this.b);
        sb.append(", warningAcknowledged=");
        sb.append(this.c);
        sb.append(", consentRecorded=");
        sb.append(this.d);
        sb.append(", safetyHold=");
        sb.append(this.e);
        sb.append(", acceptedTermsVersion=");
        sb.append(this.f);
        sb.append(", minorLock=");
        return PU1.e(sb, this.g, ")");
    }
}
