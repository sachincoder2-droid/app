package defpackage;

/* JADX INFO: renamed from: Bx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0200Bx1 implements InterfaceC0408Dx1 {
    public final int a;
    public final String b;

    public C0200Bx1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0200Bx1)) {
            return false;
        }
        C0200Bx1 c0200Bx1 = (C0200Bx1) obj;
        return this.a == c0200Bx1.a && AbstractC2894ag3.b(this.b, c0200Bx1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(AbstractC2951au1.n(this.a));
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
