package defpackage;

/* JADX INFO: renamed from: ij1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5048ij1 {
    public final U42 a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final String h;

    public C5048ij1(U42 u42, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2) {
        z5 = (i2 & 64) != 0 ? false : z5;
        this.a = u42;
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = "Maya";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5048ij1)) {
            return false;
        }
        C5048ij1 c5048ij1 = (C5048ij1) obj;
        return this.a == c5048ij1.a && this.b == c5048ij1.b && this.c == c5048ij1.c && this.d == c5048ij1.d && this.e == c5048ij1.e && this.f == c5048ij1.f && this.g == c5048ij1.g && AbstractC2894ag3.b(this.h, c5048ij1.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MsaConfig(sensitivity=");
        sb.append(this.a);
        sb.append(", followUpSec=");
        sb.append(this.b);
        sb.append(", ownerOnly=");
        sb.append(this.c);
        sb.append(", muteDuringMedia=");
        sb.append(this.d);
        sb.append(", jitContext=");
        sb.append(this.e);
        sb.append(", cloudTranscript=");
        sb.append(this.f);
        sb.append(", interjections=");
        sb.append(this.g);
        sb.append(", assistantName=");
        return NK.h(sb, this.h, ")");
    }
}
