package defpackage;

/* JADX INFO: renamed from: ap2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2932ap2 extends U63 {
    public final String c;
    public final String d;

    public C2932ap2(String str, String str2) {
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2932ap2)) {
            return false;
        }
        C2932ap2 c2932ap2 = (C2932ap2) obj;
        return AbstractC2894ag3.b(this.c, c2932ap2.c) && AbstractC2894ag3.b(this.d, c2932ap2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Silent(why=");
        sb.append(this.c);
        sb.append(", note=");
        return NK.h(sb, this.d, ")");
    }
}
