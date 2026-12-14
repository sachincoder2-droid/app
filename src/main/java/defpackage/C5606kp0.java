package defpackage;

/* JADX INFO: renamed from: kp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5606kp0 extends Sb3 {
    public final int c;

    public C5606kp0(int i) {
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5606kp0) && this.c == ((C5606kp0) obj).c;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.c);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Continue(why=");
        int i = this.c;
        if (i != 1) {
            str = i != 2 ? "null" : "STALE";
        } else {
            str = "HELD";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
