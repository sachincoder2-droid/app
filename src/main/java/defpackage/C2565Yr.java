package defpackage;

/* JADX INFO: renamed from: Yr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2565Yr extends AbstractC2941as {
    public final boolean a;

    public C2565Yr(boolean z) {
        this.a = z;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2565Yr) && this.a == ((C2565Yr) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return PU1.e(new StringBuilder("Retry(hop="), this.a, ")");
    }
}
