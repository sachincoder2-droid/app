package defpackage;

/* JADX INFO: renamed from: Sw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1962Sw0 extends AbstractC2274Vw0 {
    public final int a;
    public final String b;

    public C1962Sw0(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1962Sw0)) {
            return false;
        }
        C1962Sw0 c1962Sw0 = (C1962Sw0) obj;
        return this.a == c1962Sw0.a && AbstractC2894ag3.b(this.b, c1962Sw0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Failed(why=");
        switch (this.a) {
            case 1:
                str = "NO_PROVIDER";
                break;
            case 2:
                str = "UNREADABLE";
                break;
            case 3:
                str = "REFUSED";
                break;
            case 4:
                str = "RATE_LIMITED";
                break;
            case 5:
                str = "NETWORK";
                break;
            case 6:
                str = "FAILED";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
