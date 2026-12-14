package defpackage;

/* JADX INFO: renamed from: gj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4512gj0 implements InterfaceC4780hj0 {
    public final int a;
    public final int b;

    public C4512gj0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4512gj0)) {
            return false;
        }
        C4512gj0 c4512gj0 = (C4512gj0) obj;
        return this.a == c4512gj0.a && this.b == c4512gj0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Running(done=");
        sb.append(this.a);
        sb.append(", total=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
