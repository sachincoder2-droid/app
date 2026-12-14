package defpackage;

/* JADX INFO: renamed from: tB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7847tB {
    public final boolean a;
    public final boolean b;
    public final C6879pa2 c;
    public final int d;
    public final AbstractC9321yg3 e;
    public final C7147qa2 f;

    public /* synthetic */ C7847tB() {
        this(false, false, null, -1, null, null);
    }

    public static C7847tB a(C7847tB c7847tB, boolean z, boolean z2, C6879pa2 c6879pa2, int i, AbstractC9321yg3 abstractC9321yg3, C7147qa2 c7147qa2, int i2) {
        if ((i2 & 1) != 0) {
            z = c7847tB.a;
        }
        boolean z3 = z;
        if ((i2 & 2) != 0) {
            z2 = c7847tB.b;
        }
        boolean z4 = z2;
        if ((i2 & 4) != 0) {
            c6879pa2 = c7847tB.c;
        }
        C6879pa2 c6879pa3 = c6879pa2;
        if ((i2 & 8) != 0) {
            i = c7847tB.d;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            abstractC9321yg3 = c7847tB.e;
        }
        AbstractC9321yg3 abstractC9321yg4 = abstractC9321yg3;
        if ((i2 & 32) != 0) {
            c7147qa2 = c7847tB.f;
        }
        c7847tB.getClass();
        return new C7847tB(z3, z4, c6879pa3, i3, abstractC9321yg4, c7147qa2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7847tB)) {
            return false;
        }
        C7847tB c7847tB = (C7847tB) obj;
        return this.a == c7847tB.a && this.b == c7847tB.b && AbstractC2894ag3.b(this.c, c7847tB.c) && this.d == c7847tB.d && AbstractC2894ag3.b(this.e, c7847tB.e) && AbstractC2894ag3.b(this.f, c7847tB.f);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b);
        C6879pa2 c6879pa2 = this.c;
        int iQ = AbstractC0707Gu0.q(this.d, (i + (c6879pa2 == null ? 0 : c6879pa2.hashCode())) * 31, 31);
        AbstractC9321yg3 abstractC9321yg3 = this.e;
        int iHashCode = (iQ + (abstractC9321yg3 == null ? 0 : abstractC9321yg3.hashCode())) * 31;
        C7147qa2 c7147qa2 = this.f;
        return iHashCode + (c7147qa2 != null ? c7147qa2.hashCode() : 0);
    }

    public final String toString() {
        return "Ui(sending=" + this.a + ", thinking=" + this.b + ", suggestion=" + this.c + ", suggestionAt=" + this.d + ", error=" + this.e + ", anim=" + this.f + ")";
    }

    public C7847tB(boolean z, boolean z2, C6879pa2 c6879pa2, int i, AbstractC9321yg3 abstractC9321yg3, C7147qa2 c7147qa2) {
        this.a = z;
        this.b = z2;
        this.c = c6879pa2;
        this.d = i;
        this.e = abstractC9321yg3;
        this.f = c7147qa2;
    }
}
