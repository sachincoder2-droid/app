package defpackage;

/* JADX INFO: renamed from: wq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8827wq2 extends AbstractC0069Aq2 {
    public final EnumC6721p a;
    public final boolean b;
    public final String c;

    public C8827wq2(EnumC6721p enumC6721p, boolean z, String str) {
        this.a = enumC6721p;
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8827wq2)) {
            return false;
        }
        C8827wq2 c8827wq2 = (C8827wq2) obj;
        return this.a == c8827wq2.a && this.b == c8827wq2.b && AbstractC2894ag3.b(this.c, c8827wq2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NeedsAccessibility(state=");
        sb.append(this.a);
        sb.append(", panelOpen=");
        sb.append(this.b);
        sb.append(", hint=");
        return NK.h(sb, this.c, ")");
    }
}
