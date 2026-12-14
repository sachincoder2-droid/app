package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TJ implements WJ {
    public final String a;
    public final int b;
    public final int c;
    public final int d;

    public TJ(int i, int i2, int i3, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TJ)) {
            return false;
        }
        TJ tj = (TJ) obj;
        return AbstractC2894ag3.b(this.a, tj.a) && this.b == tj.b && this.c == tj.c && this.d == tj.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GiveUp(path=");
        sb.append(this.a);
        sb.append(", why=");
        sb.append(AbstractC1329Mu.r(this.b));
        sb.append(", parts=");
        sb.append(this.c);
        sb.append(", soFar=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
