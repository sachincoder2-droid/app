package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class XC {
    public final List a;
    public final int b;
    public final String c;

    public XC(int i, String str, List list) {
        this.a = list;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XC)) {
            return false;
        }
        XC xc = (XC) obj;
        return AbstractC2894ag3.b(this.a, xc.a) && this.b == xc.b && AbstractC2894ag3.b(this.c, xc.c);
    }

    public final int hashCode() {
        int iJ = AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return iJ + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CatalogLoad(skills=");
        sb.append(this.a);
        sb.append(", origin=");
        int i = this.b;
        if (i == 1) {
            str = "LIVE";
        } else if (i == 2) {
            str = "CACHED";
        } else if (i != 3) {
            str = i != 4 ? "null" : "NONE";
        } else {
            str = "BUNDLED";
        }
        sb.append(str);
        sb.append(", note=");
        return NK.h(sb, this.c, ")");
    }
}
