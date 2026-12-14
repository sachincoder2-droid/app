package defpackage;

/* JADX INFO: renamed from: Dp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0375Dp0 extends AbstractC0895Ip0 {
    public final int a;
    public final String b;

    public C0375Dp0(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.AbstractC0895Ip0
    public final String a() {
        return "refused";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0375Dp0)) {
            return false;
        }
        C0375Dp0 c0375Dp0 = (C0375Dp0) obj;
        return this.a == c0375Dp0.a && AbstractC2894ag3.b(this.b, c0375Dp0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(code=");
        sb.append(this.a);
        sb.append(", reason=");
        return NK.h(sb, this.b, ")");
    }
}
