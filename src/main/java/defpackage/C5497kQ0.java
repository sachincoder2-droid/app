package defpackage;

/* JADX INFO: renamed from: kQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5497kQ0 implements InterfaceC5765lQ0 {
    public final String a;
    public final int b;

    public C5497kQ0(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5497kQ0)) {
            return false;
        }
        C5497kQ0 c5497kQ0 = (C5497kQ0) obj;
        return AbstractC2894ag3.b(this.a, c5497kQ0.a) && this.b == c5497kQ0.b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Unreadable(path=" + this.a + ", why=" + AbstractC7896tN0.q(this.b) + ")";
    }
}
