package defpackage;

/* JADX INFO: renamed from: tS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7918tS2 extends AbstractC9258yS2 {
    public final int a;

    public C7918tS2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7918tS2) && this.a == ((C7918tS2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("HttpError(status="), this.a, ")");
    }
}
