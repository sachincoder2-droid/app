package defpackage;

/* JADX INFO: renamed from: wt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8836wt {
    public final int a;
    public final C9104xt b;

    public C8836wt(int i, C9104xt c9104xt) {
        this.a = i;
        this.b = c9104xt;
    }

    public final boolean a() {
        return this.a == 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8836wt)) {
            return false;
        }
        C8836wt c8836wt = (C8836wt) obj;
        return this.a == c8836wt.a && AbstractC2894ag3.b(this.b, c8836wt.b);
    }

    public final int hashCode() {
        int iC = AbstractC0094Ax.C(this.a) * 31;
        C9104xt c9104xt = this.b;
        return iC + (c9104xt == null ? 0 : c9104xt.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Decision(why=");
        switch (this.a) {
            case 1:
                str = "TAKEN";
                break;
            case 2:
                str = "KILLED";
                break;
            case 3:
                str = "NOT_MEDIA";
                break;
            case 4:
                str = "SWITCH_OFF";
                break;
            case 5:
                str = "OLD_ANDROID";
                break;
            case 6:
                str = "PROBE";
                break;
            case 7:
                str = "NO_VOICE_LINK";
                break;
            case 8:
                str = "CALL_UP";
                break;
            case 9:
                str = "COMM_PAUSE";
                break;
            case 10:
                str = "REMEMBERED";
                break;
            case 11:
                str = "GAVE_UP";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", device=");
        sb.append(this.b);
        sb.append(")");
        return sb.toString();
    }
}
