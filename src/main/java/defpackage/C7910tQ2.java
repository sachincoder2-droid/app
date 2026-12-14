package defpackage;

/* JADX INFO: renamed from: tQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7910tQ2 {
    public final long a;
    public final String b;
    public final int c;
    public final int d;
    public final float e;
    public final String f;

    public C7910tQ2(float f, int i, int i2, long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = f;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7910tQ2)) {
            return false;
        }
        C7910tQ2 c7910tQ2 = (C7910tQ2) obj;
        return this.a == c7910tQ2.a && AbstractC2894ag3.b(this.b, c7910tQ2.b) && this.c == c7910tQ2.c && this.d == c7910tQ2.d && Float.compare(this.e, c7910tQ2.e) == 0 && AbstractC2894ag3.b(this.f, c7910tQ2.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC1258Mc0.g(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Miss(atMs=");
        sb.append(this.a);
        sb.append(", model=");
        sb.append(this.b);
        sb.append(", streak=");
        sb.append(this.c);
        sb.append(", patience=");
        sb.append(this.d);
        sb.append(", peak=");
        sb.append(this.e);
        sb.append(", why=");
        return NK.h(sb, this.f, ")");
    }
}
