package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GC {
    public final String a;
    public final int b;
    public final boolean c;

    public GC(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GC)) {
            return false;
        }
        GC gc = (GC) obj;
        return AbstractC2894ag3.b(this.a, gc.a) && this.b == gc.b && this.c == gc.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Told(text=");
        sb.append(this.a);
        sb.append(", shots=");
        sb.append(this.b);
        sb.append(", note=");
        return PU1.e(sb, this.c, ")");
    }
}
