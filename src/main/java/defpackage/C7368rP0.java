package defpackage;

/* JADX INFO: renamed from: rP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7368rP0 extends AbstractC7904tP0 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final AbstractC4248fk0 e;
    public final EnumC4642hD f;

    public C7368rP0(String str, boolean z, boolean z2, boolean z3, AbstractC4248fk0 abstractC4248fk0, EnumC4642hD enumC4642hD) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = abstractC4248fk0;
        this.f = enumC4642hD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7368rP0)) {
            return false;
        }
        C7368rP0 c7368rP0 = (C7368rP0) obj;
        return AbstractC2894ag3.b(this.a, c7368rP0.a) && this.b == c7368rP0.b && this.c == c7368rP0.c && this.d == c7368rP0.d && AbstractC2894ag3.b(this.e, c7368rP0.e) && this.f == c7368rP0.f;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        AbstractC4248fk0 abstractC4248fk0 = this.e;
        int iHashCode = (i + (abstractC4248fk0 == null ? 0 : abstractC4248fk0.hashCode())) * 31;
        EnumC4642hD enumC4642hD = this.f;
        return iHashCode + (enumC4642hD != null ? enumC4642hD.hashCode() : 0);
    }

    public final String toString() {
        return "Failed(why=" + this.a + ", transient=" + this.b + ", modelGone=" + this.c + ", auth=" + this.d + ", gemini=" + this.e + ", fault=" + this.f + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7368rP0(String str, boolean z, boolean z2, boolean z3, AbstractC4248fk0 abstractC4248fk0, EnumC4642hD enumC4642hD, int i) {
        EnumC4642hD enumC4642hD2;
        boolean z4 = (i & 4) != 0 ? false : z2;
        boolean z5 = (i & 8) != 0 ? false : z3;
        AbstractC4248fk0 abstractC4248fk1 = (i & 16) != 0 ? null : abstractC4248fk0;
        if ((i & 32) != 0) {
            enumC4642hD2 = abstractC4248fk1 != null ? abstractC4248fk1.a : null;
        } else {
            enumC4642hD2 = enumC4642hD;
        }
        this(str, z, z4, z5, abstractC4248fk1, enumC4642hD2);
    }
}
