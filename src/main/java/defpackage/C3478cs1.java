package defpackage;

/* JADX INFO: renamed from: cs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3478cs1 implements InterfaceC4013es1 {
    public final int a;
    public final String b;

    public C3478cs1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3478cs1)) {
            return false;
        }
        C3478cs1 c3478cs1 = (C3478cs1) obj;
        return this.a == c3478cs1.a && AbstractC2894ag3.b(this.b, c3478cs1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("No(why=");
        sb.append(AbstractC6079mb1.n(this.a));
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
