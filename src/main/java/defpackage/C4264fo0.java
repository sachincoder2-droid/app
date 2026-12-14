package defpackage;

/* JADX INFO: renamed from: fo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4264fo0 {
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final E92 e;
    public final ZA2 f;
    public final C6685or g;

    public C4264fo0(long j, long j2, long j3, float f, E92 e92, ZA2 za2, C6685or c6685or) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = f;
        this.e = e92;
        this.f = za2;
        this.g = c6685or;
    }

    public static C4264fo0 a(C4264fo0 c4264fo0, long j, long j2, long j3, ZA2 za2, int i) {
        long j4 = (i & 1) != 0 ? c4264fo0.a : j;
        long j5 = (i & 2) != 0 ? c4264fo0.b : j2;
        long j6 = (i & 4) != 0 ? c4264fo0.c : j3;
        float f = c4264fo0.d;
        E92 e92 = c4264fo0.e;
        ZA2 za3 = (i & 32) != 0 ? c4264fo0.f : za2;
        C6685or c6685or = (i & 64) != 0 ? c4264fo0.g : null;
        c4264fo0.getClass();
        return new C4264fo0(j4, j5, j6, f, e92, za3, c6685or);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4264fo0)) {
            return false;
        }
        C4264fo0 c4264fo0 = (C4264fo0) obj;
        return C8427vM.c(this.a, c4264fo0.a) && C8427vM.c(this.b, c4264fo0.b) && C8427vM.c(this.c, c4264fo0.c) && K10.a(this.d, c4264fo0.d) && AbstractC2894ag3.b(this.e, c4264fo0.e) && AbstractC2894ag3.b(this.f, c4264fo0.f) && AbstractC2894ag3.b(this.g, c4264fo0.g);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + AbstractC1258Mc0.g(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31)) * 31)) * 31;
        C6685or c6685or = this.g;
        return iHashCode + (c6685or == null ? 0 : c6685or.hashCode());
    }

    public final String toString() {
        String strI = C8427vM.i(this.a);
        String strI2 = C8427vM.i(this.b);
        String strI3 = C8427vM.i(this.c);
        String strB = K10.b(this.d);
        StringBuilder sbN = AbstractC0094Ax.n("GzButtonStyle(face=", strI, ", content=", strI2, ", lip=");
        AbstractC0707Gu0.p(sbN, strI3, ", lipHeight=", strB, ", shape=");
        sbN.append(this.e);
        sbN.append(", text=");
        sbN.append(this.f);
        sbN.append(", border=");
        sbN.append(this.g);
        sbN.append(")");
        return sbN.toString();
    }
}
