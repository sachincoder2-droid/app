package defpackage;

/* JADX INFO: renamed from: uN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8166uN2 {
    public final String a;
    public final String b;
    public final float c;
    public final boolean d;
    public final int e;
    public final float f;
    public final C8434vN2 g;

    public C8166uN2(String str, String str2, float f, boolean z, int i, float f2, C8434vN2 c8434vN2) {
        this.a = str;
        this.b = str2;
        this.c = f;
        this.d = z;
        this.e = i;
        this.f = f2;
        this.g = c8434vN2;
    }

    public static C8166uN2 a(C8166uN2 c8166uN2, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            str = c8166uN2.a;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            z = c8166uN2.d;
        }
        return new C8166uN2(str2, c8166uN2.b, c8166uN2.c, z, c8166uN2.e, c8166uN2.f, c8166uN2.g);
    }

    public final boolean b() {
        C8434vN2 c8434vN2 = this.g;
        return (c8434vN2 == null || !c8434vN2.b() || AbstractC2894ag3.b(this.b, "boss")) ? false : true;
    }

    public final boolean c() {
        return !this.d || AbstractC7055qD2.a(this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8166uN2)) {
            return false;
        }
        C8166uN2 c8166uN2 = (C8166uN2) obj;
        return AbstractC2894ag3.b(this.a, c8166uN2.a) && AbstractC2894ag3.b(this.b, c8166uN2.b) && Float.compare(this.c, c8166uN2.c) == 0 && this.d == c8166uN2.d && this.e == c8166uN2.e && Float.compare(this.f, c8166uN2.f) == 0 && AbstractC2894ag3.b(this.g, c8166uN2.g);
    }

    public final int hashCode() {
        int iG = AbstractC1258Mc0.g(this.f, AbstractC0707Gu0.j(this.e, AbstractC7055qD2.i(AbstractC1258Mc0.g(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31, this.d), 31), 31);
        C8434vN2 c8434vN2 = this.g;
        return iG + (c8434vN2 == null ? 0 : c8434vN2.hashCode());
    }

    public final String toString() {
        return "Speaker(name=" + this.a + ", role=" + this.b + ", similarity=" + this.c + ", fresh=" + this.d + ", confidence=" + AbstractC7055qD2.v(this.e) + ", voicedSec=" + this.f + ", tie=" + this.g + ")";
    }
}
