package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class E5 {
    public final int a;
    public final String b;
    public final int c;

    public /* synthetic */ E5(int i, String str) {
        this(i, str, 1);
    }

    public static E5 a(E5 e5, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = e5.a;
        }
        String str = e5.b;
        if ((i3 & 4) != 0) {
            i2 = e5.c;
        }
        e5.getClass();
        return new E5(i, str, i2);
    }

    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public final int d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E5)) {
            return false;
        }
        E5 e5 = (E5) obj;
        return this.a == e5.a && AbstractC2894ag3.b(this.b, e5.b) && this.c == e5.c;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.c) + AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AgentStep(id=");
        sb.append(this.a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", status=");
        int i = this.c;
        if (i == 1) {
            str = "PENDING";
        } else if (i == 2) {
            str = "RUNNING";
        } else if (i != 3) {
            str = i != 4 ? "null" : "FAILED";
        } else {
            str = "DONE";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public E5(int i, String str, int i2) {
        this.a = i;
        this.b = str;
        this.c = i2;
    }
}
