package defpackage;

/* JADX INFO: renamed from: hj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4781hj1 {
    public final int a;
    public final int b;
    public final String c;
    public final EnumC4245fj1 d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;

    public C4781hj1(int i, int i2, String str, EnumC4245fj1 enumC4245fj1, int i3, String str2, String str3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = enumC4245fj1;
        this.e = i3;
        this.f = str2;
        this.g = str3;
        this.h = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4781hj1)) {
            return false;
        }
        C4781hj1 c4781hj1 = (C4781hj1) obj;
        return this.a == c4781hj1.a && this.b == c4781hj1.b && AbstractC2894ag3.b(this.c, c4781hj1.c) && this.d == c4781hj1.d && this.e == c4781hj1.e && AbstractC2894ag3.b(this.f, c4781hj1.f) && AbstractC2894ag3.b(this.g, c4781hj1.g) && this.h == c4781hj1.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.e, (this.d.hashCode() + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31)) * 31, 31), this.f, 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveReview(ply=");
        sb.append(this.a);
        sb.append(", mover=");
        sb.append(this.b);
        sb.append(", san=");
        sb.append(this.c);
        sb.append(", classification=");
        sb.append(this.d);
        sb.append(", lossCp=");
        sb.append(this.e);
        sb.append(", bestSan=");
        sb.append(this.f);
        sb.append(", bestUci=");
        sb.append(this.g);
        sb.append(", evalBefore=");
        return AbstractC3708dj.l(sb, this.h, ")");
    }
}
