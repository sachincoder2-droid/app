package defpackage;

/* JADX INFO: renamed from: Uu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2164Uu2 extends AbstractC4624h83 {
    public final AbstractC0493Es2 b;
    public final int c;

    public C2164Uu2(AbstractC0493Es2 abstractC0493Es2, int i) {
        this.b = abstractC0493Es2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2164Uu2)) {
            return false;
        }
        C2164Uu2 c2164Uu2 = (C2164Uu2) obj;
        return AbstractC2894ag3.b(this.b, c2164Uu2.b) && this.c == c2164Uu2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Fail(reason=" + this.b + ", delivered=" + this.c + ")";
    }
}
