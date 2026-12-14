package defpackage;

/* JADX INFO: renamed from: ul, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8268ul {
    public final int a;
    public final long b;

    public C8268ul(int i, long j) {
        if (i == 0) {
            throw new NullPointerException("Null status");
        }
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8268ul)) {
            return false;
        }
        C8268ul c8268ul = (C8268ul) obj;
        return AbstractC0094Ax.a(this.a, c8268ul.a) && this.b == c8268ul.b;
    }

    public final int hashCode() {
        int iC = (AbstractC0094Ax.C(this.a) ^ 1000003) * 1000003;
        long j = this.b;
        return iC ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i = this.a;
        if (i == 1) {
            str = "OK";
        } else if (i == 2) {
            str = "TRANSIENT_ERROR";
        } else if (i != 3) {
            str = i != 4 ? "null" : "INVALID_PAYLOAD";
        } else {
            str = "FATAL_ERROR";
        }
        sb.append(str);
        sb.append(", nextRequestWaitMillis=");
        return AbstractC3708dj.i(this.b, "}", sb);
    }
}
