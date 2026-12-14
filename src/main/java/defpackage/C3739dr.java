package defpackage;

/* JADX INFO: renamed from: dr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3739dr extends AbstractC4811hr {
    public final String a;
    public final boolean b;

    public C3739dr(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3739dr)) {
            return false;
        }
        C3739dr c3739dr = (C3739dr) obj;
        return AbstractC2894ag3.b(this.a, c3739dr.a) && this.b == c3739dr.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Heading(text=");
        sb.append(this.a);
        sb.append(", big=");
        return PU1.e(sb, this.b, ")");
    }
}
