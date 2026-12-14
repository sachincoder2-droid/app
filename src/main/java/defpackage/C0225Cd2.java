package defpackage;

/* JADX INFO: renamed from: Cd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0225Cd2 implements InterfaceC0329Dd2 {
    public final C5286jd2 a;
    public final int b;
    public final String c;

    public C0225Cd2(C5286jd2 c5286jd2, int i, String str) {
        this.a = c5286jd2;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0225Cd2)) {
            return false;
        }
        C0225Cd2 c0225Cd2 = (C0225Cd2) obj;
        return AbstractC2894ag3.b(this.a, c0225Cd2.a) && this.b == c0225Cd2.b && AbstractC2894ag3.b(this.c, c0225Cd2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(device=");
        sb.append(this.a);
        sb.append(", ch=");
        sb.append(this.b);
        sb.append(", state=");
        return NK.h(sb, this.c, ")");
    }
}
