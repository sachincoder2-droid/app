package defpackage;

/* JADX INFO: renamed from: ex1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4033ex1 extends AbstractC4301fx1 {
    public final int a;
    public final int b;

    public C4033ex1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean c() {
        return this.b > 0 && this.a != 2147418112;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4033ex1)) {
            return false;
        }
        C4033ex1 c4033ex1 = (C4033ex1) obj;
        return this.a == c4033ex1.a && this.b == c4033ex1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TimedOut(lastRc=");
        sb.append(this.a);
        sb.append(", attempts=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
