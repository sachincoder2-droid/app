package defpackage;

/* JADX INFO: renamed from: oc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6620oc1 {
    public final boolean a;
    public final String b;
    public final String c;

    public C6620oc1(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6620oc1)) {
            return false;
        }
        C6620oc1 c6620oc1 = (C6620oc1) obj;
        return this.a == c6620oc1.a && AbstractC2894ag3.b(this.b, c6620oc1.b) && AbstractC2894ag3.b(this.c, c6620oc1.c);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Said(ok=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", reason=");
        return NK.h(sb, this.c, ")");
    }
}
