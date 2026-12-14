package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Q22 {
    public final EnumC6050mU1 a;
    public final int b;
    public final long c;

    public Q22(EnumC6050mU1 enumC6050mU1, int i, long j) {
        this.a = enumC6050mU1;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q22)) {
            return false;
        }
        Q22 q22 = (Q22) obj;
        return this.a == q22.a && this.b == q22.b && this.c == q22.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.a + ", offset=" + this.b + ", selectableId=" + this.c + ')';
    }
}
