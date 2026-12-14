package defpackage;

/* JADX INFO: renamed from: Ah0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0031Ah0 {
    public final int a;
    public final C9591zh0 b;

    public C0031Ah0(int i, C9591zh0 c9591zh0) {
        this.a = i;
        this.b = c9591zh0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0031Ah0)) {
            return false;
        }
        C0031Ah0 c0031Ah0 = (C0031Ah0) obj;
        return this.a == c0031Ah0.a && AbstractC2894ag3.b(this.b, c0031Ah0.b);
    }

    public final int hashCode() {
        int iC = AbstractC0094Ax.C(this.a) * 31;
        C9591zh0 c9591zh0 = this.b;
        return iC + (c9591zh0 == null ? 0 : c9591zh0.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Decision(verdict=");
        switch (this.a) {
            case 1:
                str = "PAID";
                break;
            case 2:
                str = "NOT_GATED";
                break;
            case 3:
                str = "NO_WORDS";
                break;
            case 4:
                str = "NOT_PAID";
                break;
            case 5:
                str = "SEARCH_ASKED";
                break;
            case 6:
                str = "SLEEP_ASKED";
                break;
            case 7:
                str = "APP_ENDING";
                break;
            case 8:
                str = "NOISE";
                break;
            case 9:
                str = "REFUSED";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", ask=");
        sb.append(this.b);
        sb.append(")");
        return sb.toString();
    }
}
