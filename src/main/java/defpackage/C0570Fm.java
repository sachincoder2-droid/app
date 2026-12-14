package defpackage;

/* JADX INFO: renamed from: Fm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0570Fm {
    public final String a;
    public final long b;
    public final int c;

    public C0570Fm(long j, int i, String str) {
        this.a = str;
        this.b = j;
        this.c = i;
    }

    public static C0991Jn0 a() {
        C0991Jn0 c0991Jn0 = new C0991Jn0((char) 0, 2);
        c0991Jn0.Q = 0L;
        return c0991Jn0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0570Fm)) {
            return false;
        }
        C0570Fm c0570Fm = (C0570Fm) obj;
        String str = this.a;
        if (str != null ? str.equals(c0570Fm.a) : c0570Fm.a == null) {
            if (this.b == c0570Fm.b) {
                int i = c0570Fm.c;
                int i2 = this.c;
                if (i2 == 0) {
                    if (i == 0) {
                        return true;
                    }
                } else if (AbstractC0094Ax.a(i2, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.b;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        int i2 = this.c;
        return (i2 != 0 ? AbstractC0094Ax.C(i2) : 0) ^ i;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TokenResult{token=");
        sb.append(this.a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.b);
        sb.append(", responseCode=");
        int i = this.c;
        if (i == 1) {
            str = "OK";
        } else if (i != 2) {
            str = i != 3 ? "null" : "AUTH_ERROR";
        } else {
            str = "BAD_CONFIG";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
