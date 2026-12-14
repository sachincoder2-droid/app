package defpackage;

/* JADX INFO: renamed from: Hd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0744Hd1 {
    public final String a;
    public final EnumC5024ie1 b;
    public final String c;

    public C0744Hd1(String str, EnumC5024ie1 enumC5024ie1, String str2) {
        this.a = str;
        this.b = enumC5024ie1;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0744Hd1)) {
            return false;
        }
        C0744Hd1 c0744Hd1 = (C0744Hd1) obj;
        return AbstractC2894ag3.b(this.a, c0744Hd1.a) && this.b == c0744Hd1.b && AbstractC2894ag3.b(this.c, c0744Hd1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("It(sid=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", text=");
        return NK.h(sb, this.c, ")");
    }
}
