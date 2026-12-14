package defpackage;

/* JADX INFO: renamed from: mc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6083mc0 {
    public final String a;
    public final long b;

    public C6083mc0(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6083mc0)) {
            return false;
        }
        C6083mc0 c6083mc0 = (C6083mc0) obj;
        return AbstractC2894ag3.b(this.a, c6083mc0.a) && this.b == c6083mc0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pick(title=");
        sb.append(this.a);
        sb.append(", at=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
