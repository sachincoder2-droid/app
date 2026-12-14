package defpackage;

/* JADX INFO: renamed from: er, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4007er extends AbstractC4811hr {
    public final String a;
    public final String b;
    public final String c;

    public C4007er(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4007er)) {
            return false;
        }
        C4007er c4007er = (C4007er) obj;
        return AbstractC2894ag3.b(this.a, c4007er.a) && AbstractC2894ag3.b(this.b, c4007er.b) && AbstractC2894ag3.b(this.c, c4007er.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Image(prompt=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", caption=");
        return NK.h(sb, this.c, ")");
    }
}
