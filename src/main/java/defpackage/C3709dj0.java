package defpackage;

/* JADX INFO: renamed from: dj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3709dj0 implements InterfaceC4780hj0 {
    public final int a;
    public final int b;

    public C3709dj0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3709dj0)) {
            return false;
        }
        C3709dj0 c3709dj0 = (C3709dj0) obj;
        return this.a == c3709dj0.a && this.b == c3709dj0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(scanned=");
        sb.append(this.a);
        sb.append(", found=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
