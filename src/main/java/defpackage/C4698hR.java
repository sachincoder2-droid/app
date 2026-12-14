package defpackage;

/* JADX INFO: renamed from: hR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4698hR {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;

    public C4698hR(long j, long j2, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4698hR)) {
            return false;
        }
        C4698hR c4698hR = (C4698hR) obj;
        return AbstractC2894ag3.b(this.a, c4698hR.a) && AbstractC2894ag3.b(this.b, c4698hR.b) && AbstractC2894ag3.b(this.c, c4698hR.c) && this.d == c4698hR.d && this.e == c4698hR.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + PU1.b(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceCode(deviceCode=");
        sb.append(this.a);
        sb.append(", userCode=");
        sb.append(this.b);
        sb.append(", verificationUri=");
        sb.append(this.c);
        sb.append(", intervalSec=");
        sb.append(this.d);
        sb.append(", expiresInSec=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
