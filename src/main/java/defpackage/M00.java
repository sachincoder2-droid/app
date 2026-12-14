package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class M00 {
    public final String a;
    public final long b;

    public M00(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M00)) {
            return false;
        }
        M00 m00 = (M00) obj;
        return AbstractC2894ag3.b(this.a, m00.a) && this.b == m00.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Doc(fileName=");
        sb.append(this.a);
        sb.append(", modifiedAt=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
