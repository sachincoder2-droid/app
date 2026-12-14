package defpackage;

/* JADX INFO: renamed from: jn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5329jn {
    public final EnumC4259fn a;
    public final String b;
    public final int c;

    public C5329jn(EnumC4259fn enumC4259fn, String str, int i) {
        this.a = enumC4259fn;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5329jn)) {
            return false;
        }
        C5329jn c5329jn = (C5329jn) obj;
        return this.a == c5329jn.a && AbstractC2894ag3.b(this.b, c5329jn.b) && this.c == c5329jn.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hit(cue=");
        sb.append(this.a);
        sb.append(", trigger=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
