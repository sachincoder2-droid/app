package defpackage;

/* JADX INFO: renamed from: Vc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2193Vc implements UU2 {
    public final int a;
    public final String b;
    public final C9126xy1 c;
    public final C9126xy1 d;

    public C2193Vc(int i, String str) {
        this.a = i;
        this.b = str;
        YA0 ya0 = YA0.e;
        H53 h53 = H53.Y;
        this.c = T03.h(ya0, h53);
        this.d = T03.h(Boolean.TRUE, h53);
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

    public final YA0 e() {
        return (YA0) this.c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2193Vc) {
            return this.a == ((C2193Vc) obj).a;
        }
        return false;
    }

    public final void f(C7127qV2 c7127qV2, int i) {
        int i2 = this.a;
        if (i == 0 || (i & i2) != 0) {
            this.c.setValue(c7127qV2.a.f(i2));
            this.d.setValue(Boolean.valueOf(c7127qV2.a.p(i2)));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append('(');
        sb.append(e().a);
        sb.append(", ");
        sb.append(e().b);
        sb.append(", ");
        sb.append(e().c);
        sb.append(", ");
        return AbstractC3708dj.k(sb, e().d, ')');
    }
}
