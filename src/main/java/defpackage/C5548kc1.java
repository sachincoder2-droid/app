package defpackage;

/* JADX INFO: renamed from: kc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5548kc1 implements InterfaceC6084mc1 {
    public final String a;
    public final String b;

    public C5548kc1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5548kc1)) {
            return false;
        }
        C5548kc1 c5548kc1 = (C5548kc1) obj;
        return AbstractC2894ag3.b(this.a, c5548kc1.a) && AbstractC2894ag3.b(this.b, c5548kc1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SiteSuspended(name=");
        sb.append(this.a);
        sb.append(", reason=");
        return NK.h(sb, this.b, ")");
    }
}
