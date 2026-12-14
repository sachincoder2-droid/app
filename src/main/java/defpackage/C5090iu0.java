package defpackage;

/* JADX INFO: renamed from: iu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5090iu0 {
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public C5090iu0(String str, String str2, String str3, String str4, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5090iu0)) {
            return false;
        }
        C5090iu0 c5090iu0 = (C5090iu0) obj;
        return this.a == c5090iu0.a && AbstractC2894ag3.b(this.b, c5090iu0.b) && AbstractC2894ag3.b(this.c, c5090iu0.c) && AbstractC2894ag3.b(this.d, c5090iu0.d) && AbstractC2894ag3.b(this.e, c5090iu0.e);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31), this.c, 31);
        String str = this.d;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TaskResult(ok=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", summary=");
        sb.append(this.c);
        sb.append(", url=");
        sb.append(this.d);
        sb.append(", error=");
        return NK.h(sb, this.e, ")");
    }
}
