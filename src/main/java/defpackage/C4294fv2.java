package defpackage;

/* JADX INFO: renamed from: fv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4294fv2 extends AbstractC6168mv2 {
    public final int a;
    public final long b;

    public C4294fv2(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4294fv2)) {
            return false;
        }
        C4294fv2 c4294fv2 = (C4294fv2) obj;
        return this.a == c4294fv2.a && this.b == c4294fv2.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(fileCount=");
        sb.append(this.a);
        sb.append(", totalBytes=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
