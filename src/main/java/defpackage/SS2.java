package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SS2 extends TS2 {
    public final String a;
    public final String b;
    public final String c;

    public SS2(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SS2)) {
            return false;
        }
        SS2 ss2 = (SS2) obj;
        return AbstractC2894ag3.b(this.a, ss2.a) && AbstractC2894ag3.b(this.b, ss2.b) && AbstractC2894ag3.b(this.c, ss2.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(message=");
        sb.append(this.a);
        sb.append(", chat=");
        sb.append(this.b);
        sb.append(", alias=");
        return NK.h(sb, this.c, ")");
    }

    public /* synthetic */ SS2(String str, int i, String str2) {
        this(str, (i & 2) != 0 ? null : str2, (String) null);
    }
}
