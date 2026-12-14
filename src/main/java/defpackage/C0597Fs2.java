package defpackage;

/* JADX INFO: renamed from: Fs2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0597Fs2 {
    public final int a;
    public final int b;

    public C0597Fs2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0597Fs2)) {
            return false;
        }
        C0597Fs2 c0597Fs2 = (C0597Fs2) obj;
        return this.a == c0597Fs2.a && this.b == c0597Fs2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImagePoint(x=");
        sb.append(this.a);
        sb.append(", y=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
