package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class N22 {
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final GA2 f;

    public N22(long j, int i, int i2, int i3, int i4, GA2 ga2) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = ga2;
    }

    public final Q22 a(int i) {
        return new Q22(Lh3.b(this.f, i), i, this.a);
    }

    public final int b() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return 2;
        }
        return i > i2 ? 1 : 3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionInfo(id=");
        sb.append(this.a);
        sb.append(", range=(");
        int i = this.c;
        sb.append(i);
        sb.append('-');
        GA2 ga2 = this.f;
        sb.append(Lh3.b(ga2, i));
        sb.append(',');
        int i2 = this.d;
        sb.append(i2);
        sb.append('-');
        sb.append(Lh3.b(ga2, i2));
        sb.append("), prevOffset=");
        return AbstractC3708dj.k(sb, this.e, ')');
    }
}
