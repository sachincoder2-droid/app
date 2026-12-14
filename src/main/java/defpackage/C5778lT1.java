package defpackage;

/* JADX INFO: renamed from: lT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5778lT1 {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;

    public C5778lT1(String str, String str2, boolean z, long j) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5778lT1)) {
            return false;
        }
        C5778lT1 c5778lT1 = (C5778lT1) obj;
        return AbstractC2894ag3.b(this.a, c5778lT1.a) && AbstractC2894ag3.b(this.b, c5778lT1.b) && this.c == c5778lT1.c && this.d == c5778lT1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC7055qD2.i(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chat(title=");
        sb.append(this.a);
        sb.append(", chat=");
        sb.append(this.b);
        sb.append(", isGroup=");
        sb.append(this.c);
        sb.append(", postTime=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
