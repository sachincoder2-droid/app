package defpackage;

/* JADX INFO: renamed from: eh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3966eh0 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public C3966eh0(int i, String str, String str2, String str3, String str4, String str5) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3966eh0)) {
            return false;
        }
        C3966eh0 c3966eh0 = (C3966eh0) obj;
        return this.a == c3966eh0.a && AbstractC2894ag3.b(this.b, c3966eh0.b) && AbstractC2894ag3.b(this.c, c3966eh0.c) && AbstractC2894ag3.b(this.d, c3966eh0.d) && AbstractC2894ag3.b(this.e, c3966eh0.e) && AbstractC2894ag3.b(this.f, c3966eh0.f);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Field(index=");
        sb.append(this.a);
        sb.append(", hint=");
        sb.append(this.b);
        sb.append(", label=");
        sb.append(this.c);
        sb.append(", id=");
        sb.append(this.d);
        sb.append(", desc=");
        sb.append(this.e);
        sb.append(", nearby=");
        return NK.h(sb, this.f, ")");
    }
}
