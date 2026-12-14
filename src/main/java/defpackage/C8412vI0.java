package defpackage;

/* JADX INFO: renamed from: vI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8412vI0 {
    public final int a;
    public final int b;
    public final boolean c;

    public C8412vI0(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8412vI0)) {
            return false;
        }
        C8412vI0 c8412vI0 = (C8412vI0) obj;
        return this.a == c8412vI0.a && this.b == c8412vI0.b && this.c == c8412vI0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "BidiRun(start=" + this.a + ", end=" + this.b + ", isRtl=" + this.c + ')';
    }
}
