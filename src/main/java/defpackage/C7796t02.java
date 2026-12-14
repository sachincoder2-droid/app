package defpackage;

/* JADX INFO: renamed from: t02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7796t02 extends AbstractC8332v02 {
    public final int a;

    public C7796t02(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7796t02) && this.a == ((C7796t02) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Error(why=");
        int i = this.a;
        if (i == 1) {
            str = "NO_SERVICE";
        } else if (i == 2) {
            str = "UNSUPPORTED";
        } else if (i == 3) {
            str = "DISPATCH_FAILED";
        } else if (i != 4) {
            str = i != 5 ? "null" : "NOT_FOUND";
        } else {
            str = "NO_PERMISSION";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
