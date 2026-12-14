package defpackage;

/* JADX INFO: renamed from: sW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7665sW1 {
    public final String a;
    public final String b;
    public final int c;
    public final String d;

    public C7665sW1(int i, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
    }

    public static C7665sW1 a(C7665sW1 c7665sW1, String str, String str2, int i) {
        if ((i & 2) != 0) {
            str = c7665sW1.b;
        }
        if ((i & 8) != 0) {
            str2 = c7665sW1.d;
        }
        return new C7665sW1(c7665sW1.c, c7665sW1.a, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7665sW1)) {
            return false;
        }
        C7665sW1 c7665sW1 = (C7665sW1) obj;
        return AbstractC2894ag3.b(this.a, c7665sW1.a) && AbstractC2894ag3.b(this.b, c7665sW1.b) && this.c == c7665sW1.c && AbstractC2894ag3.b(this.d, c7665sW1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC0707Gu0.j(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Open(room=");
        sb.append(this.a);
        sb.append(", game=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(PU1.l(this.c));
        sb.append(", peer=");
        return NK.h(sb, this.d, ")");
    }

    public /* synthetic */ C7665sW1(String str, int i, String str2) {
        this(i, str, str2, "");
    }
}
