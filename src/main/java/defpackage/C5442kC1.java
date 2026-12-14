package defpackage;

/* JADX INFO: renamed from: kC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5442kC1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final String e;
    public final C6986pz0 f;

    public C5442kC1(long j, long j2, long j3, long j4, String str, C6986pz0 c6986pz0) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = str;
        this.f = c6986pz0;
    }

    public final EN0 a() {
        if (!AbstractC6647oh3.g()) {
            return C0675Gm0.d0(AbstractC6820pM.i(new C8427vM(this.b), new C8427vM(this.c)), 0.0f, 0.0f, 14);
        }
        int i = AbstractC8407vH.b;
        return C0675Gm0.d0(AbstractC6820pM.i(new C8427vM(AbstractC6647oh3.h() ? JH.a : NH.a), new C8427vM(AbstractC6647oh3.h() ? JH.a : NH.a)), 0.0f, 0.0f, 14);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5442kC1)) {
            return false;
        }
        C5442kC1 c5442kC1 = (C5442kC1) obj;
        return C8427vM.c(this.a, c5442kC1.a) && C8427vM.c(this.b, c5442kC1.b) && C8427vM.c(this.c, c5442kC1.c) && C8427vM.c(this.d, c5442kC1.d) && AbstractC2894ag3.b(this.e, c5442kC1.e) && AbstractC2894ag3.b(this.f, c5442kC1.f);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return this.f.hashCode() + AbstractC9355yo2.d(PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), this.e, 31);
    }

    public final String toString() {
        String strI = C8427vM.i(this.a);
        String strI2 = C8427vM.i(this.b);
        String strI3 = C8427vM.i(this.c);
        String strI4 = C8427vM.i(this.d);
        StringBuilder sbN = AbstractC0094Ax.n("PersonaTheme(accent=", strI, ", bgTop=", strI2, ", bgBottom=");
        AbstractC0707Gu0.p(sbN, strI3, ", glow=", strI4, ", name=");
        sbN.append(this.e);
        sbN.append(", icon=");
        sbN.append(this.f);
        sbN.append(")");
        return sbN.toString();
    }
}
