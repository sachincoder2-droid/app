package defpackage;

/* JADX INFO: renamed from: Ud1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2095Ud1 {
    public static final C2095Ud1 c = new C2095Ud1(3, null);
    public final int a;
    public final Long b;

    public C2095Ud1(int i, Long l) {
        this.a = i;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2095Ud1)) {
            return false;
        }
        C2095Ud1 c2095Ud1 = (C2095Ud1) obj;
        return this.a == c2095Ud1.a && AbstractC2894ag3.b(this.b, c2095Ud1.b);
    }

    public final int hashCode() {
        int iC = AbstractC0094Ax.C(this.a) * 31;
        Long l = this.b;
        return iC + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Decision(action=");
        int i = this.a;
        if (i == 1) {
            str = "REPLACE";
        } else if (i != 2) {
            str = i != 3 ? "null" : "NEW";
        } else {
            str = "DUPLICATE";
        }
        sb.append(str);
        sb.append(", targetId=");
        sb.append(this.b);
        sb.append(")");
        return sb.toString();
    }
}
