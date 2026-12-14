package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IF {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final AbstractC3969eh3 e;
    public final long f;

    public IF(boolean z, boolean z2, int i, int i2, AbstractC3969eh3 abstractC3969eh3, long j) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = i2;
        this.e = abstractC3969eh3;
        this.f = j;
    }

    public static IF a(IF r8, boolean z, boolean z2, int i, int i2, AbstractC3969eh3 abstractC3969eh3, long j, int i3) {
        boolean z3 = (i3 & 1) != 0 ? r8.a : z;
        boolean z4 = (i3 & 2) != 0 ? r8.b : z2;
        int i4 = (i3 & 4) != 0 ? r8.c : i;
        int i5 = (i3 & 8) != 0 ? r8.d : i2;
        AbstractC3969eh3 abstractC3969eh4 = (i3 & 16) != 0 ? r8.e : abstractC3969eh3;
        long j2 = (i3 & 32) != 0 ? r8.f : j;
        r8.getClass();
        return new IF(z3, z4, i4, i5, abstractC3969eh4, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IF)) {
            return false;
        }
        IF r8 = (IF) obj;
        return this.a == r8.a && this.b == r8.b && this.c == r8.c && this.d == r8.d && AbstractC2894ag3.b(this.e, r8.e) && this.f == r8.f;
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31);
        AbstractC3969eh3 abstractC3969eh3 = this.e;
        return Long.hashCode(this.f) + ((iQ + (abstractC3969eh3 == null ? 0 : abstractC3969eh3.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ui(sending=");
        sb.append(this.a);
        sb.append(", thinking=");
        sb.append(this.b);
        sb.append(", suggestion=");
        sb.append(this.c);
        sb.append(", suggestionAt=");
        sb.append(this.d);
        sb.append(", error=");
        sb.append(this.e);
        sb.append(", errorAt=");
        return AbstractC3708dj.i(this.f, ")", sb);
    }
}
