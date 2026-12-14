package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class B92 {
    public static final B92 d = new B92();
    public final long a;
    public final long b;
    public final float c;

    public B92(float f, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B92)) {
            return false;
        }
        B92 b92 = (B92) obj;
        return C8427vM.c(this.a, b92.a) && C1935Sp1.c(this.b, b92.b) && this.c == b92.c;
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Float.hashCode(this.c) + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        AbstractC2951au1.h(this.a, ", offset=", sb);
        sb.append((Object) C1935Sp1.k(this.b));
        sb.append(", blurRadius=");
        return AbstractC6494o8.m(sb, this.c, ')');
    }

    public /* synthetic */ B92() {
        this(0.0f, Qh3.d(4278190080L), 0L);
    }
}
