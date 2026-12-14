package defpackage;

/* JADX INFO: renamed from: ee0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3951ee0 implements UU2 {
    public final int a = 0;
    public final int b = 0;
    public final int c = 0;
    public final int d = 0;

    @Override // defpackage.UU2
    public final int a(GY gy) {
        return this.d;
    }

    @Override // defpackage.UU2
    public final int b(GY gy) {
        return this.b;
    }

    @Override // defpackage.UU2
    public final int c(GY gy, EnumC8144uI0 enumC8144uI0) {
        return this.c;
    }

    @Override // defpackage.UU2
    public final int d(GY gy, EnumC8144uI0 enumC8144uI0) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3951ee0)) {
            return false;
        }
        C3951ee0 c3951ee0 = (C3951ee0) obj;
        return this.a == c3951ee0.a && this.b == c3951ee0.b && this.c == c3951ee0.c && this.d == c3951ee0.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets(left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return AbstractC3708dj.k(sb, this.d, ')');
    }
}
