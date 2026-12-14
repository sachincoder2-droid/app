package defpackage;

/* JADX INFO: renamed from: jl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5322jl0 {
    public final int a;
    public final int b;
    public final long c;

    public /* synthetic */ C5322jl0() {
        this(0L, 0, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5322jl0)) {
            return false;
        }
        C5322jl0 c5322jl0 = (C5322jl0) obj;
        return this.a == c5322jl0.a && this.b == c5322jl0.b && this.c == c5322jl0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GiftDay(tasks=");
        sb.append(this.a);
        sb.append(", turns=");
        sb.append(this.b);
        sb.append(", talkMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }

    public C5322jl0(long j, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }
}
