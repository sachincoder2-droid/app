package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NL {
    public final String a;
    public final String b;
    public final boolean c;

    public NL(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NL)) {
            return false;
        }
        NL nl = (NL) obj;
        return AbstractC2894ag3.b(this.a, nl.a) && AbstractC2894ag3.b(this.b, nl.b) && this.c == nl.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Cut(path=");
        sb.append(this.a);
        sb.append(", content=");
        sb.append(this.b);
        sb.append(", append=");
        return PU1.e(sb, this.c, ")");
    }
}
