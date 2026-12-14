package defpackage;

/* JADX INFO: renamed from: bb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3136bb2 {
    public final boolean a;
    public final String b;
    public final String c;
    public final int d;

    public C3136bb2(int i, String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3136bb2)) {
            return false;
        }
        C3136bb2 c3136bb2 = (C3136bb2) obj;
        return this.a == c3136bb2.a && AbstractC2894ag3.b(this.b, c3136bb2.b) && AbstractC2894ag3.b(this.c, c3136bb2.c) && this.d == c3136bb2.d;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Notice(good=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", body=");
        sb.append(this.c);
        sb.append(", fix=");
        switch (this.d) {
            case 1:
                str = "NONE";
                break;
            case 2:
                str = "BUY";
                break;
            case 3:
                str = "TRY_AGAIN";
                break;
            case 4:
                str = "OTHER_NAME";
                break;
            case 5:
                str = "CHANGE_PAGE";
                break;
            case 6:
                str = "FREE_A_PLACE";
                break;
            case 7:
                str = "SUPPORT";
                break;
            case 8:
                str = "LICENCE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
