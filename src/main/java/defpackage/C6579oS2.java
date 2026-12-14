package defpackage;

/* JADX INFO: renamed from: oS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6579oS2 extends AbstractC7382rS2 {
    public final int a;

    public C6579oS2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6579oS2) && this.a == ((C6579oS2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("HttpError(status="), this.a, ")");
    }
}
