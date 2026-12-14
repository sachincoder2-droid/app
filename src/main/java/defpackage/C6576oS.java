package defpackage;

/* JADX INFO: renamed from: oS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6576oS extends AbstractC6844pS {
    public final int a;

    public C6576oS(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6576oS) && this.a == ((C6576oS) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.k(new StringBuilder("ConstraintsNotMet(reason="), this.a, ')');
    }
}
