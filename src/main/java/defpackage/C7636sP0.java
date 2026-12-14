package defpackage;

/* JADX INFO: renamed from: sP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7636sP0 extends AbstractC7904tP0 {
    public final RN1 a;
    public final String b;
    public final AbstractC4248fk0 c;
    public final EnumC4642hD d;
    public final Long e;

    public C7636sP0(RN1 rn1, String str, AbstractC4248fk0 abstractC4248fk0, EnumC4642hD enumC4642hD, Long l) {
        this.a = rn1;
        this.b = str;
        this.c = abstractC4248fk0;
        this.d = enumC4642hD;
        this.e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7636sP0)) {
            return false;
        }
        C7636sP0 c7636sP0 = (C7636sP0) obj;
        return AbstractC2894ag3.b(this.a, c7636sP0.a) && AbstractC2894ag3.b(this.b, c7636sP0.b) && AbstractC2894ag3.b(this.c, c7636sP0.c) && this.d == c7636sP0.d && AbstractC2894ag3.b(this.e, c7636sP0.e);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
        AbstractC4248fk0 abstractC4248fk0 = this.c;
        int iHashCode = (iD + (abstractC4248fk0 == null ? 0 : abstractC4248fk0.hashCode())) * 31;
        EnumC4642hD enumC4642hD = this.d;
        int iHashCode2 = (iHashCode + (enumC4642hD == null ? 0 : enumC4642hD.hashCode())) * 31;
        Long l = this.e;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "RateLimited(hint=" + this.a + ", detail=" + this.b + ", gemini=" + this.c + ", fault=" + this.d + ", resetAtMs=" + this.e + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7636sP0(RN1 rn1, String str, AbstractC4248fk0 abstractC4248fk0, EnumC4642hD enumC4642hD, Long l, int i) {
        AbstractC4248fk0 abstractC4248fk1 = (i & 4) != 0 ? null : abstractC4248fk0;
        this(rn1, str, abstractC4248fk1, (i & 8) != 0 ? abstractC4248fk1 != null ? abstractC4248fk1.a : null : enumC4642hD, (i & 16) != 0 ? null : l);
    }
}
