package defpackage;

/* JADX INFO: renamed from: hy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4842hy2 {
    public final int a;
    public final C4574gy2 b;

    public C4842hy2(int i, C4574gy2 c4574gy2) {
        this.a = i;
        this.b = c4574gy2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4842hy2)) {
            return false;
        }
        C4842hy2 c4842hy2 = (C4842hy2) obj;
        return this.a == c4842hy2.a && AbstractC2894ag3.b(this.b, c4842hy2.b);
    }

    public final int hashCode() {
        int iC = AbstractC0094Ax.C(this.a) * 31;
        C4574gy2 c4574gy2 = this.b;
        return iC + (c4574gy2 == null ? 0 : c4574gy2.hashCode());
    }

    public final String toString() {
        return "Verdict(why=" + AbstractC9355yo2.t(this.a) + ", port=" + this.b + ")";
    }
}
