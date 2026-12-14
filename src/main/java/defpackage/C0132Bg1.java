package defpackage;

/* JADX INFO: renamed from: Bg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0132Bg1 {
    public final int a;
    public final int b;

    public C0132Bg1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0132Bg1)) {
            return false;
        }
        C0132Bg1 c0132Bg1 = (C0132Bg1) obj;
        return this.a == c0132Bg1.a && this.b == c0132Bg1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Scored(move=");
        sb.append(this.a);
        sb.append(", score=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
