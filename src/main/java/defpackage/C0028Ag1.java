package defpackage;

/* JADX INFO: renamed from: Ag1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0028Ag1 {
    public final int a;
    public final int b;
    public final int c;
    public final long d;

    public C0028Ag1(int i, int i2, int i3, long j) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0028Ag1)) {
            return false;
        }
        C0028Ag1 c0028Ag1 = (C0028Ag1) obj;
        return this.a == c0028Ag1.a && this.b == c0028Ag1.b && this.c == c0028Ag1.c && this.d == c0028Ag1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(move=");
        sb.append(this.a);
        sb.append(", score=");
        sb.append(this.b);
        sb.append(", depth=");
        sb.append(this.c);
        sb.append(", nodes=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
