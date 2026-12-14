package defpackage;

/* JADX INFO: renamed from: gh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4502gh0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public /* synthetic */ C4502gh0(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, false, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4502gh0)) {
            return false;
        }
        C4502gh0 c4502gh0 = (C4502gh0) obj;
        return AbstractC2894ag3.b(this.a, c4502gh0.a) && AbstractC2894ag3.b(this.b, c4502gh0.b) && AbstractC2894ag3.b(this.c, c4502gh0.c) && AbstractC2894ag3.b(this.d, c4502gh0.d) && AbstractC2894ag3.b(this.e, c4502gh0.e) && AbstractC2894ag3.b(this.f, c4502gh0.f) && this.g == c4502gh0.g && this.h == c4502gh0.h && this.i == c4502gh0.i;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        return Boolean.hashCode(this.i) + AbstractC7055qD2.i(AbstractC7055qD2.i((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31, 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Field(hint=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", id=");
        sb.append(this.c);
        sb.append(", desc=");
        sb.append(this.d);
        sb.append(", autofill=");
        sb.append(this.e);
        sb.append(", name=");
        sb.append(this.f);
        sb.append(", emailType=");
        sb.append(this.g);
        sb.append(", oneDigitNumeric=");
        sb.append(this.h);
        sb.append(", besideCard=");
        return PU1.e(sb, this.i, ")");
    }

    public C4502gh0(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
        this.h = z2;
        this.i = z3;
    }
}
