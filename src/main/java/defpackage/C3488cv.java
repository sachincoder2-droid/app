package defpackage;

/* JADX INFO: renamed from: cv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3488cv {
    public final boolean a;
    public final String b;
    public final String c;

    public C3488cv(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3488cv)) {
            return false;
        }
        C3488cv c3488cv = (C3488cv) obj;
        return this.a == c3488cv.a && AbstractC2894ag3.b(this.b, c3488cv.b) && AbstractC2894ag3.b(this.c, c3488cv.c);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(ok=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", reason=");
        return NK.h(sb, this.c, ")");
    }
}
