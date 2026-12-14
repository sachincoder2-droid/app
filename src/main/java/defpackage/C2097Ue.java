package defpackage;

/* JADX INFO: renamed from: Ue, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2097Ue {
    public final long a;
    public final long b;

    public C2097Ue(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2097Ue)) {
            return false;
        }
        C2097Ue c2097Ue = (C2097Ue) obj;
        return this.a == c2097Ue.a && this.b == c2097Ue.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Present(versionCode=");
        sb.append(this.a);
        sb.append(", lastUpdateMs=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
