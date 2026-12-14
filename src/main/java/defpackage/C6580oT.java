package defpackage;

/* JADX INFO: renamed from: oT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6580oT {
    public final YS a;
    public final EnumC4438gT b;
    public final String c;

    public C6580oT(YS ys, EnumC4438gT enumC4438gT, String str) {
        this.a = ys;
        this.b = enumC4438gT;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6580oT)) {
            return false;
        }
        C6580oT c6580oT = (C6580oT) obj;
        return this.a == c6580oT.a && this.b == c6580oT.b && AbstractC2894ag3.b(this.c, c6580oT.c);
    }

    public final int hashCode() {
        YS ys = this.a;
        return this.c.hashCode() + ((this.b.hashCode() + ((ys == null ? 0 : ys.hashCode()) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Defaults(kind=");
        sb.append(this.a);
        sb.append(", platform=");
        sb.append(this.b);
        sb.append(", pillar=");
        return NK.h(sb, this.c, ")");
    }
}
