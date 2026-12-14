package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XT0 {
    public final int a;
    public final String b;

    public /* synthetic */ XT0(int i) {
        this(i, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XT0)) {
            return false;
        }
        XT0 xt0 = (XT0) obj;
        return this.a == xt0.a && AbstractC2894ag3.b(this.b, xt0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Who(kind=");
        int i = this.a;
        if (i == 1) {
            str = "BOSS";
        } else if (i != 2) {
            str = i != 3 ? "null" : "FRIEND";
        } else {
            str = "HER";
        }
        sb.append(str);
        sb.append(", name=");
        return NK.h(sb, this.b, ")");
    }

    public XT0(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
