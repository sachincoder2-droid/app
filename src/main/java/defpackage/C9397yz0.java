package defpackage;

/* JADX INFO: renamed from: yz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9397yz0 implements InterfaceC9665zz0 {
    public final int a;

    public C9397yz0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9397yz0) && this.a == ((C9397yz0) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("None(why=");
        int i = this.a;
        if (i == 1) {
            str = "OLD_ANDROID";
        } else if (i != 2) {
            str = i != 3 ? "null" : "NO_KEYBOARD";
        } else {
            str = "NOT_GRANTED";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
