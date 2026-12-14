package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZU1 extends Hg3 {
    public final int b;

    public ZU1(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZU1) && this.b == ((ZU1) obj).b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Draft(tone=");
        int i = this.b;
        if (i == 1) {
            str = "POSITIVE";
        } else if (i != 2) {
            str = i != 3 ? "null" : "NEGATIVE";
        } else {
            str = "NEUTRAL";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
