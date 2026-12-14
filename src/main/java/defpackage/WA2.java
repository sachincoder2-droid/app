package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WA2 {
    public final String a;
    public String b;
    public boolean c = false;
    public C7251qy1 d = null;

    public WA2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WA2)) {
            return false;
        }
        WA2 wa2 = (WA2) obj;
        return AbstractC2894ag3.b(this.a, wa2.a) && AbstractC2894ag3.b(this.b, wa2.b) && this.c == wa2.c && AbstractC2894ag3.b(this.d, wa2.d);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31, this.c);
        C7251qy1 c7251qy1 = this.d;
        return i + (c7251qy1 == null ? 0 : c7251qy1.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.d + ", isShowingSubstitution=" + this.c + ')';
    }
}
