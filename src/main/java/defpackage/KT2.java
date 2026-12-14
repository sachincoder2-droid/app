package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KT2 extends LT2 {
    public final int a;
    public final String b;

    public KT2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KT2)) {
            return false;
        }
        KT2 kt2 = (KT2) obj;
        return this.a == kt2.a && AbstractC2894ag3.b(this.b, kt2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Refused(why=");
        switch (this.a) {
            case 1:
                str = "NO_SERVICE";
                break;
            case 2:
                str = "NOT_INSTALLED";
                break;
            case 3:
                str = "SCREEN_LOCKED";
                break;
            case 4:
                str = "CHAT_NOT_FOUND";
                break;
            case 5:
                str = "NO_MESSAGES";
                break;
            case 6:
                str = "NO_MATCH";
                break;
            case 7:
                str = "NOT_MINE";
                break;
            case 8:
                str = "UNKNOWN_SIDE";
                break;
            case 9:
                str = "TOO_MANY";
                break;
            case 10:
                str = "SELECT_FAILED";
                break;
            case 11:
                str = "DIALOG_MISSING";
                break;
            case 12:
                str = "WINDOW_EXPIRED";
                break;
            case TYPE_UINT32_VALUE:
                str = "NOT_CONFIRMED_GONE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }

    public /* synthetic */ KT2(int i) {
        this(i, "");
    }
}
