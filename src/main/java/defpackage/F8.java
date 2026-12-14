package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class F8 {
    public final boolean a;
    public final int b;

    public F8(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F8)) {
            return false;
        }
        F8 f8 = (F8) obj;
        return this.a == f8.a && this.b == f8.b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Decision(pass=");
        sb.append(this.a);
        sb.append(", why=");
        int i = this.b;
        if (i == 1) {
            str = "NO_WORDS";
        } else if (i == 2) {
            str = "ASKED_OFF";
        } else if (i != 3) {
            str = i != 4 ? "null" : "NOT_ASKED";
        } else {
            str = "ASKED_ON";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
