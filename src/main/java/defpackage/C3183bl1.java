package defpackage;

/* JADX INFO: renamed from: bl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3183bl1 {
    public final int a;

    public C3183bl1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3183bl1) && this.a == ((C3183bl1) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Decision(why=");
        switch (this.a) {
            case 1:
                str = "NO_WORDS";
                break;
            case 2:
                str = "TYPED";
                break;
            case 3:
                str = "ANSWERED_HER";
                break;
            case 4:
                str = "NAMING";
                break;
            case 5:
                str = "SAID_NAME";
                break;
            case 6:
                str = "OTHER_PERSON";
                break;
            case 7:
                str = "NOT_SAID";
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
