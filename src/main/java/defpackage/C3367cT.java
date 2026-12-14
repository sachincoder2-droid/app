package defpackage;

/* JADX INFO: renamed from: cT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3367cT extends Ji3 {
    public final XS c;

    public C3367cT(XS xs) {
        this.c = xs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3367cT) && AbstractC2894ag3.b(this.c, ((C3367cT) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Expand(item=" + this.c + ")";
    }
}
