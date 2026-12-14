package defpackage;

/* JADX INFO: renamed from: Qy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1761Qy {
    public final boolean a;
    public final String b;
    public final String c;

    public C1761Qy(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1761Qy)) {
            return false;
        }
        C1761Qy c1761Qy = (C1761Qy) obj;
        return this.a == c1761Qy.a && AbstractC2894ag3.b(this.b, c1761Qy.b) && AbstractC2894ag3.b(this.c, c1761Qy.c);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CaptureResult(success=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", uri=");
        return NK.h(sb, this.c, ")");
    }
}
