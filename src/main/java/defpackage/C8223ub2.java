package defpackage;

/* JADX INFO: renamed from: ub2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8223ub2 implements InterfaceC9027xb2 {
    public final String a;
    public final String b;
    public final C3136bb2 c;
    public final String d;

    public /* synthetic */ C8223ub2(String str, String str2, C3136bb2 c3136bb2) {
        this(str, str2, c3136bb2, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8223ub2)) {
            return false;
        }
        C8223ub2 c8223ub2 = (C8223ub2) obj;
        return AbstractC2894ag3.b(this.a, c8223ub2.a) && AbstractC2894ag3.b(this.b, c8223ub2.b) && AbstractC2894ag3.b(this.c, c8223ub2.c) && AbstractC2894ag3.b(this.d, c8223ub2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(project=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", notice=");
        sb.append(this.c);
        sb.append(", url=");
        return NK.h(sb, this.d, ")");
    }

    public C8223ub2(String str, String str2, C3136bb2 c3136bb2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = c3136bb2;
        this.d = str3;
    }
}
