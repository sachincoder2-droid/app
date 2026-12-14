package defpackage;

/* JADX INFO: renamed from: hZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4732hZ1 {
    public final String a;
    public final boolean b;
    public final String c;
    public final String d;

    public C4732hZ1(String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4732hZ1)) {
            return false;
        }
        C4732hZ1 c4732hZ1 = (C4732hZ1) obj;
        return AbstractC2894ag3.b(this.a, c4732hZ1.a) && this.b == c4732hZ1.b && AbstractC2894ag3.b(this.c, c4732hZ1.c) && AbstractC2894ag3.b(this.d, c4732hZ1.d);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Step(tool=");
        sb.append(this.a);
        sb.append(", ok=");
        sb.append(this.b);
        sb.append(", reason=");
        sb.append(this.c);
        sb.append(", detail=");
        return NK.h(sb, this.d, ")");
    }
}
