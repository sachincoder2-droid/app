package defpackage;

/* JADX INFO: renamed from: s02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7528s02 {
    public final int a;
    public final boolean b;

    public C7528s02(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7528s02)) {
            return false;
        }
        C7528s02 c7528s02 = (C7528s02) obj;
        return this.a == c7528s02.a && this.b == c7528s02.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Step(outcome=");
        int i = this.a;
        if (i != 1) {
            str = i != 2 ? "null" : "KEEP_WAITING";
        } else {
            str = "SATISFIED";
        }
        sb.append(str);
        sb.append(", seenOnce=");
        return PU1.e(sb, this.b, ")");
    }
}
