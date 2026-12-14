package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TD0 {
    public final String a;
    public final String b;
    public final int c;

    public TD0(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TD0)) {
            return false;
        }
        TD0 td0 = (TD0) obj;
        return AbstractC2894ag3.b(this.a, td0.a) && AbstractC2894ag3.b(this.b, td0.b) && this.c == td0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JobBrief(id=");
        sb.append(this.a);
        sb.append(", state=");
        sb.append(this.b);
        sb.append(", steps=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
