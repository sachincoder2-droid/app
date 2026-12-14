package defpackage;

/* JADX INFO: renamed from: Sl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1917Sl {
    public final String a;
    public final String b;
    public final String c;
    public final C0570Fm d;
    public final int e;

    public C1917Sl(String str, String str2, String str3, C0570Fm c0570Fm, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = c0570Fm;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1917Sl)) {
            return false;
        }
        C1917Sl c1917Sl = (C1917Sl) obj;
        String str = this.a;
        if (str != null ? str.equals(c1917Sl.a) : c1917Sl.a == null) {
            String str2 = this.b;
            if (str2 != null ? str2.equals(c1917Sl.b) : c1917Sl.b == null) {
                String str3 = this.c;
                if (str3 != null ? str3.equals(c1917Sl.c) : c1917Sl.c == null) {
                    C0570Fm c0570Fm = this.d;
                    if (c0570Fm != null ? c0570Fm.equals(c1917Sl.d) : c1917Sl.d == null) {
                        int i = this.e;
                        if (i == 0) {
                            if (c1917Sl.e == 0) {
                                return true;
                            }
                        } else if (AbstractC0094Ax.a(i, c1917Sl.e)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        C0570Fm c0570Fm = this.d;
        int iHashCode4 = (iHashCode3 ^ (c0570Fm == null ? 0 : c0570Fm.hashCode())) * 1000003;
        int i = this.e;
        return (i != 0 ? AbstractC0094Ax.C(i) : 0) ^ iHashCode4;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("InstallationResponse{uri=");
        sb.append(this.a);
        sb.append(", fid=");
        sb.append(this.b);
        sb.append(", refreshToken=");
        sb.append(this.c);
        sb.append(", authToken=");
        sb.append(this.d);
        sb.append(", responseCode=");
        int i = this.e;
        if (i != 1) {
            str = i != 2 ? "null" : "BAD_CONFIG";
        } else {
            str = "OK";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
