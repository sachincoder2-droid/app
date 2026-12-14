package defpackage;

/* JADX INFO: renamed from: Hq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0794Hq {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public C0794Hq(int i, int i2, String str, String str2, String str3, String str4) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0794Hq)) {
            return false;
        }
        C0794Hq c0794Hq = (C0794Hq) obj;
        return this.a == c0794Hq.a && this.b == c0794Hq.b && AbstractC2894ag3.b(this.c, c0794Hq.c) && AbstractC2894ag3.b(this.d, c0794Hq.d) && AbstractC2894ag3.b(this.e, c0794Hq.e) && AbstractC2894ag3.b(this.f, c0794Hq.f);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        int iHashCode = (iQ + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Editor(inputType=");
        sb.append(this.a);
        sb.append(", imeOptions=");
        sb.append(this.b);
        sb.append(", hint=");
        sb.append(this.c);
        sb.append(", label=");
        sb.append(this.d);
        sb.append(", fieldName=");
        sb.append(this.e);
        sb.append(", packageName=");
        return NK.h(sb, this.f, ")");
    }
}
