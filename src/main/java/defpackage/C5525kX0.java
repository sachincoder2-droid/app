package defpackage;

/* JADX INFO: renamed from: kX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5525kX0 extends AbstractC6923pj1 {
    public final XS c;

    public C5525kX0(XS xs) {
        this.c = xs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5525kX0) && AbstractC2894ag3.b(this.c, ((C5525kX0) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Item(item=" + this.c + ")";
    }
}
