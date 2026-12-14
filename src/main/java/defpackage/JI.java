package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JI extends LI {
    public final int a;

    public JI(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JI) && this.a == ((JI) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("NotRight(why=");
        switch (this.a) {
            case 1:
                str = "ILLEGAL";
                break;
            case 2:
                str = "WRONG_PIECE";
                break;
            case 3:
                str = "NOT_THIS_MOVE";
                break;
            case 4:
                str = "NOT_CHECK";
                break;
            case 5:
                str = "NOT_MATE";
                break;
            case 6:
                str = "STALEMATE";
                break;
            case 7:
                str = "STILL_ATTACKED";
                break;
            case 8:
                str = "WRONG_SQUARE";
                break;
            case 9:
                str = "WRONG_KIND";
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
