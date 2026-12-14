package defpackage;

/* JADX INFO: renamed from: vY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8476vY0 {
    public final String a;
    public final int b;
    public final int c;

    public C8476vY0(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8476vY0)) {
            return false;
        }
        C8476vY0 c8476vY0 = (C8476vY0) obj;
        return AbstractC2894ag3.b(this.a, c8476vY0.a) && this.b == c8476vY0.b && this.c == c8476vY0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenText(text=");
        sb.append(this.a);
        sb.append(", shown=");
        sb.append(this.b);
        sb.append(", total=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
