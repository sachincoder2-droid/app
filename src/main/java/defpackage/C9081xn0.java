package defpackage;

/* JADX INFO: renamed from: xn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9081xn0 extends AbstractC0055An0 {
    public final String a;
    public final String b;

    public C9081xn0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9081xn0)) {
            return false;
        }
        C9081xn0 c9081xn0 = (C9081xn0) obj;
        return AbstractC2894ag3.b(this.a, c9081xn0.a) && AbstractC2894ag3.b(this.b, c9081xn0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Joined(name=");
        sb.append(this.a);
        sb.append(", role=");
        return NK.h(sb, this.b, ")");
    }
}
