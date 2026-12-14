package defpackage;

/* JADX INFO: renamed from: vT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8455vT extends AbstractC0762Hi {
    public final int b;

    public C8455vT(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8455vT) && this.b == ((C8455vT) obj).b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Refused(why=");
        int i = this.b;
        if (i == 1) {
            str = "SAME";
        } else if (i == 2) {
            str = "NEEDS_COPY";
        } else if (i == 3) {
            str = "NEEDS_APPROVAL";
        } else if (i != 4) {
            str = i != 5 ? "null" : "TIME_IN_PAST";
        } else {
            str = "NEEDS_TIME";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
