package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XD2 {
    public final String a;
    public final String b;

    public XD2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XD2)) {
            return false;
        }
        XD2 xd2 = (XD2) obj;
        return AbstractC2894ag3.b(this.a, xd2.a) && AbstractC2894ag3.b(this.b, xd2.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Angle(label=");
        sb.append(this.a);
        sb.append(", query=");
        return NK.h(sb, this.b, ")");
    }
}
