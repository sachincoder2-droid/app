package defpackage;

/* JADX INFO: renamed from: ny1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6447ny1 {
    public final C0942Jb a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public C6447ny1(C0942Jb c0942Jb, int i, int i2, int i3, int i4, float f, float f2) {
        this.a = c0942Jb;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f;
        this.g = f2;
    }

    public final long a(long j, boolean z) {
        if (z) {
            int i = SA2.c;
            long j2 = SA2.b;
            if (SA2.a(j, j2)) {
                return j2;
            }
        }
        int i2 = SA2.c;
        int i3 = (int) (j >> 32);
        int i4 = this.b;
        return Pa3.b(i3 + i4, ((int) (j & 4294967295L)) + i4);
    }

    public final int b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return AbstractC9316yf3.i(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6447ny1)) {
            return false;
        }
        C6447ny1 c6447ny1 = (C6447ny1) obj;
        return AbstractC2894ag3.b(this.a, c6447ny1.a) && this.b == c6447ny1.b && this.c == c6447ny1.c && this.d == c6447ny1.d && this.e == c6447ny1.e && Float.compare(this.f, c6447ny1.f) == 0 && Float.compare(this.g, c6447ny1.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + AbstractC1258Mc0.g(this.f, AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        sb.append(this.c);
        sb.append(", startLineIndex=");
        sb.append(this.d);
        sb.append(", endLineIndex=");
        sb.append(this.e);
        sb.append(", top=");
        sb.append(this.f);
        sb.append(", bottom=");
        return AbstractC6494o8.m(sb, this.g, ')');
    }
}
