package defpackage;

/* JADX INFO: renamed from: so0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7745so0 {
    public final String a;
    public final String b;
    public final EnumC8689wK1 c;
    public final String d;

    public C7745so0(String str, String str2, EnumC8689wK1 enumC8689wK1, String str3) {
        this.a = str;
        this.b = str2;
        this.c = enumC8689wK1;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7745so0)) {
            return false;
        }
        C7745so0 c7745so0 = (C7745so0) obj;
        return AbstractC2894ag3.b(this.a, c7745so0.a) && AbstractC2894ag3.b(this.b, c7745so0.b) && this.c == c7745so0.c && AbstractC2894ag3.b(this.d, c7745so0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GzFriend(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", presence=");
        sb.append(this.c);
        sb.append(", status=");
        return NK.h(sb, this.d, ")");
    }
}
