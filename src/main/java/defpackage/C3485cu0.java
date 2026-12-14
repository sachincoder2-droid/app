package defpackage;

/* JADX INFO: renamed from: cu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3485cu0 {
    public static final C3485cu0 h = new C3485cu0(90, 46, 0.17f, 420, 260, 60, true);
    public static final C3485cu0 i = new C3485cu0(60, 30, 0.2f, 180, 130, 34, false);
    public final int a;
    public final int b;
    public final float c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;

    public C3485cu0(int i2, int i3, float f, int i4, int i5, int i6, boolean z) {
        this.a = i2;
        this.b = i3;
        this.c = f;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3485cu0)) {
            return false;
        }
        C3485cu0 c3485cu0 = (C3485cu0) obj;
        return this.a == c3485cu0.a && this.b == c3485cu0.b && Float.compare(this.c, c3485cu0.c) == 0 && this.d == c3485cu0.d && this.e == c3485cu0.e && this.f == c3485cu0.f && this.g == c3485cu0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC1258Mc0.g(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HudRedDetail(shell=");
        sb.append(this.a);
        sb.append(", inner=");
        sb.append(this.b);
        sb.append(", linkSq=");
        sb.append(this.c);
        sb.append(", sparks=");
        sb.append(this.d);
        sb.append(", glitter=");
        sb.append(this.e);
        sb.append(", stars=");
        sb.append(this.f);
        sb.append(", halo=");
        return PU1.e(sb, this.g, ")");
    }
}
