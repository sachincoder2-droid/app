package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class A52 implements InterfaceC9154y40 {
    public final int a;
    public final int b;

    public A52(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.InterfaceC9154y40
    public final void a(E40 e40) {
        int i = AbstractC9316yf3.i(this.a, 0, ((C5294jf0) e40.f).e());
        int i2 = AbstractC9316yf3.i(this.b, 0, ((C5294jf0) e40.f).e());
        if (i < i2) {
            e40.f(i, i2);
        } else {
            e40.f(i2, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A52)) {
            return false;
        }
        A52 a52 = (A52) obj;
        return this.a == a52.a && this.b == a52.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.a);
        sb.append(", end=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }
}
