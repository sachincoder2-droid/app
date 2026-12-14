package defpackage;

/* JADX INFO: renamed from: tK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7883tK extends AbstractC8687wK {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;
    public final String e;

    public C7883tK(String str, String str2, String str3, int i, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7883tK)) {
            return false;
        }
        C7883tK c7883tK = (C7883tK) obj;
        return AbstractC2894ag3.b(this.a, c7883tK.a) && AbstractC2894ag3.b(this.b, c7883tK.b) && this.c == c7883tK.c && this.d == c7883tK.d && AbstractC2894ag3.b(this.e, c7883tK.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC7055qD2.i(AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(repo=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", files=");
        sb.append(this.c);
        sb.append(", created=");
        sb.append(this.d);
        sb.append(", identityNote=");
        return NK.h(sb, this.e, ")");
    }
}
