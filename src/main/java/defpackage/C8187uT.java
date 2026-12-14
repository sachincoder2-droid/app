package defpackage;

/* JADX INFO: renamed from: uT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8187uT extends AbstractC0762Hi {
    public final XS b;

    public C8187uT(XS xs) {
        this.b = xs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8187uT) && AbstractC2894ag3.b(this.b, ((C8187uT) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Moved(item=" + this.b + ")";
    }
}
