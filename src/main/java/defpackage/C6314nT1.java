package defpackage;

/* JADX INFO: renamed from: nT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6314nT1 extends AbstractC9589zg3 {
    public final int c;
    public final String d;

    public C6314nT1(int i, String str) {
        this.c = i;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6314nT1)) {
            return false;
        }
        C6314nT1 c6314nT1 = (C6314nT1) obj;
        return this.c == c6314nT1.c && AbstractC2894ag3.b(this.d, c6314nT1.d);
    }

    public final int hashCode() {
        int iC = AbstractC0094Ax.C(this.c) * 31;
        String str = this.d;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Ask(reason=");
        int i = this.c;
        if (i == 1) {
            str = "NO_TARGET";
        } else if (i != 2) {
            str = i != 3 ? "null" : "NAMED_UNREACHABLE";
        } else {
            str = "HINT_STALE";
        }
        sb.append(str);
        sb.append(", named=");
        return NK.h(sb, this.d, ")");
    }
}
