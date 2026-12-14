package defpackage;

/* JADX INFO: renamed from: vz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8592vz {
    public final boolean a;
    public final String b;
    public final String c;

    public C8592vz(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8592vz)) {
            return false;
        }
        C8592vz c8592vz = (C8592vz) obj;
        return this.a == c8592vz.a && AbstractC2894ag3.b(this.b, c8592vz.b) && AbstractC2894ag3.b(this.c, c8592vz.c);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Outcome(success=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", reason=");
        return NK.h(sb, this.c, ")");
    }
}
