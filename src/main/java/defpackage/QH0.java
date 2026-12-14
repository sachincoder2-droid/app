package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QH0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;
    public final String g;

    public /* synthetic */ QH0(int i, String str, String str2, String str3, String str4, String str5, boolean z) {
        this(str, str2, str3, str4, str5, (String) null, (i & 16) != 0 ? false : z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QH0)) {
            return false;
        }
        QH0 qh0 = (QH0) obj;
        return AbstractC2894ag3.b(this.a, qh0.a) && AbstractC2894ag3.b(this.b, qh0.b) && AbstractC2894ag3.b(this.c, qh0.c) && AbstractC2894ag3.b(this.d, qh0.d) && this.e == qh0.e && AbstractC2894ag3.b(this.f, qh0.f) && AbstractC2894ag3.b(this.g, qh0.g);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
        String str = this.c;
        int iD2 = AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC9355yo2.d((iD + (str == null ? 0 : str.hashCode())) * 31, this.d, 31), 31, this.e), this.f, 31);
        String str2 = this.g;
        return iD2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LanguageOption(key=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", code=");
        sb.append(this.c);
        sb.append(", promptName=");
        sb.append(this.d);
        sb.append(", promptOnly=");
        sb.append(this.e);
        sb.append(", script=");
        sb.append(this.f);
        sb.append(", stt=");
        return NK.h(sb, this.g, ")");
    }

    public QH0(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = str5;
        this.g = str6;
    }
}
