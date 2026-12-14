package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HL1 {
    public final String a;
    public final String b;
    public final String c;

    public HL1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HL1)) {
            return false;
        }
        HL1 hl1 = (HL1) obj;
        return AbstractC2894ag3.b(this.a, hl1.a) && AbstractC2894ag3.b(this.b, hl1.b) && AbstractC2894ag3.b(this.c, hl1.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(role=");
        sb.append(this.a);
        sb.append(", company=");
        sb.append(this.b);
        sb.append(", dates=");
        return NK.h(sb, this.c, ")");
    }
}
