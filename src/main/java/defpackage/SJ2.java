package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SJ2 implements UU2 {
    public final String a;
    public final C9126xy1 b;

    public SJ2(C3564dB0 c3564dB0, String str) {
        this.a = str;
        this.b = T03.h(c3564dB0, H53.Y);
    }

    @Override // defpackage.UU2
    public final int a(GY gy) {
        return e().d;
    }

    @Override // defpackage.UU2
    public final int b(GY gy) {
        return e().b;
    }

    @Override // defpackage.UU2
    public final int c(GY gy, EnumC8144uI0 enumC8144uI0) {
        return e().c;
    }

    @Override // defpackage.UU2
    public final int d(GY gy, EnumC8144uI0 enumC8144uI0) {
        return e().a;
    }

    public final C3564dB0 e() {
        return (C3564dB0) this.b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SJ2) {
            return AbstractC2894ag3.b(e(), ((SJ2) obj).e());
        }
        return false;
    }

    public final void f(C3564dB0 c3564dB0) {
        this.b.setValue(c3564dB0);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("(left=");
        sb.append(e().a);
        sb.append(", top=");
        sb.append(e().b);
        sb.append(", right=");
        sb.append(e().c);
        sb.append(", bottom=");
        return AbstractC3708dj.k(sb, e().d, ')');
    }
}
