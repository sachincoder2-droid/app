package defpackage;

/* JADX INFO: renamed from: Lj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1185Lj2 {
    public final String a;
    public final String b;
    public final float c;
    public final float d;
    public final int e;
    public final int f;

    public /* synthetic */ C1185Lj2(String str, String str2, float f, float f2) {
        this(str, str2, f, f2, 1, 0);
    }

    public final String a() {
        String str = this.a;
        String strJ0 = AbstractC5868ln2.j0(str, '/', str);
        return AbstractC5868ln2.n0(strJ0, '.', strJ0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1185Lj2)) {
            return false;
        }
        C1185Lj2 c1185Lj2 = (C1185Lj2) obj;
        return AbstractC2894ag3.b(this.a, c1185Lj2.a) && AbstractC2894ag3.b(this.b, c1185Lj2.b) && Float.compare(this.c, c1185Lj2.c) == 0 && Float.compare(this.d, c1185Lj2.d) == 0 && this.e == c1185Lj2.e && this.f == c1185Lj2.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + AbstractC0707Gu0.j(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpeakerModelSpec(asset=");
        sb.append(this.a);
        sb.append(", cohortAsset=");
        sb.append(this.b);
        sb.append(", logisticA=");
        sb.append(this.c);
        sb.append(", logisticB=");
        sb.append(this.d);
        sb.append(", frontEnd=");
        sb.append(AbstractC2868ab2.k(this.e));
        sb.append(", windowFrames=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }

    public C1185Lj2(String str, String str2, float f, float f2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = f;
        this.d = f2;
        this.e = i;
        this.f = i2;
    }
}
