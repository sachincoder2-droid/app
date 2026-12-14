package defpackage;

/* JADX INFO: renamed from: ql0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7198ql0 {
    public final int a;
    public final long b;

    public C7198ql0(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7198ql0)) {
            return false;
        }
        C7198ql0 c7198ql0 = (C7198ql0) obj;
        return this.a == c7198ql0.a && this.b == c7198ql0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Ending(left=");
        int i = this.a;
        if (i == 1) {
            str = "TWO_DAYS";
        } else if (i != 2) {
            str = i != 3 ? "null" : "TODAY";
        } else {
            str = "TOMORROW";
        }
        sb.append(str);
        sb.append(", untilMs=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
