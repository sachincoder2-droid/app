package defpackage;

/* JADX INFO: renamed from: jl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5323jl1 extends AbstractC9167y63 {
    public final int b;
    public final long c;

    public C5323jl1(int i, long j) {
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5323jl1)) {
            return false;
        }
        C5323jl1 c5323jl1 = (C5323jl1) obj;
        return this.b == c5323jl1.b && this.c == c5323jl1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + (Integer.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Open(minutes=");
        sb.append(this.b);
        sb.append(", until=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
