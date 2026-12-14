package defpackage;

/* JADX INFO: renamed from: Ki1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1076Ki1 extends AbstractC1283Mi1 {
    public final String a;
    public final boolean b;

    public C1076Ki1(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1076Ki1)) {
            return false;
        }
        C1076Ki1 c1076Ki1 = (C1076Ki1) obj;
        return AbstractC2894ag3.b(this.a, c1076Ki1.a) && this.b == c1076Ki1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(said=");
        sb.append(this.a);
        sb.append(", whole=");
        return PU1.e(sb, this.b, ")");
    }
}
