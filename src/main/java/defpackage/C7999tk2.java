package defpackage;

/* JADX INFO: renamed from: tk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7999tk2 {
    public final int a;
    public final int b;
    public final String c;

    public C7999tk2(int i, int i2, int i3, String str) {
        i2 = (i3 & 2) != 0 ? 0 : i2;
        str = (i3 & 4) != 0 ? "" : str;
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7999tk2)) {
            return false;
        }
        C7999tk2 c7999tk2 = (C7999tk2) obj;
        return this.a == c7999tk2.a && this.b == c7999tk2.b && AbstractC2894ag3.b(this.c, c7999tk2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.q(this.b, AbstractC0094Ax.C(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Sym(kind=");
        switch (this.a) {
            case 1:
                str = "SQUARE";
                break;
            case 2:
                str = "FILE";
                break;
            case 3:
                str = "RANK";
                break;
            case 4:
                str = "PIECE";
                break;
            case 5:
                str = "CAPTURE";
                break;
            case 6:
                str = "CASTLE";
                break;
            case 7:
                str = "SHORT";
                break;
            case 8:
                str = "LONG";
                break;
            case 9:
                str = "PROMO";
                break;
            case 10:
                str = "SAN";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", v=");
        sb.append(this.b);
        sb.append(", text=");
        return NK.h(sb, this.c, ")");
    }
}
