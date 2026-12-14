package defpackage;

/* JADX INFO: renamed from: y52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9161y52 implements InterfaceC9154y40 {
    public final int a;
    public final int b;

    public C9161y52(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.InterfaceC9154y40
    public final void a(E40 e40) {
        if (e40.d != -1) {
            e40.d = -1;
            e40.e = -1;
        }
        C5294jf0 c5294jf0 = (C5294jf0) e40.f;
        int i = AbstractC9316yf3.i(this.a, 0, c5294jf0.e());
        int i2 = AbstractC9316yf3.i(this.b, 0, c5294jf0.e());
        if (i != i2) {
            if (i < i2) {
                e40.e(i, i2);
            } else {
                e40.e(i2, i);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9161y52)) {
            return false;
        }
        C9161y52 c9161y52 = (C9161y52) obj;
        return this.a == c9161y52.a && this.b == c9161y52.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.a);
        sb.append(", end=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }
}
