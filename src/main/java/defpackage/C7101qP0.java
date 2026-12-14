package defpackage;

/* JADX INFO: renamed from: qP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7101qP0 extends AbstractC7904tP0 {
    public final String a;
    public final boolean b;
    public final int c;

    public C7101qP0(String str, int i, boolean z) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7101qP0)) {
            return false;
        }
        C7101qP0 c7101qP0 = (C7101qP0) obj;
        return AbstractC2894ag3.b(this.a, c7101qP0.a) && this.b == c7101qP0.b && this.c == c7101qP0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(text=");
        sb.append(this.a);
        sb.append(", truncated=");
        sb.append(this.b);
        sb.append(", promptTokens=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
