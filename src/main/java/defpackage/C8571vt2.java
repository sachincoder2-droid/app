package defpackage;

/* JADX INFO: renamed from: vt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8571vt2 extends N73 {
    public final int b;

    public C8571vt2(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8571vt2) && this.b == ((C8571vt2) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("OfferVersion(version="), this.b, ")");
    }
}
