package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AY extends X03 {
    public final int b;

    public AY(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AY) && this.b == ((AY) obj).b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("No(why=");
        int i = this.b;
        if (i == 1) {
            str = "NO_MESSAGES";
        } else if (i == 2) {
            str = "NO_MATCH";
        } else if (i == 3) {
            str = "NOT_MINE";
        } else if (i != 4) {
            str = i != 5 ? "null" : "TOO_MANY";
        } else {
            str = "UNKNOWN_SIDE";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
