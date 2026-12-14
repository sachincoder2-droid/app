package defpackage;

/* JADX INFO: renamed from: tq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8023tq2 extends AbstractC0069Aq2 {
    public final boolean a;

    public C8023tq2(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8023tq2) && this.a == ((C8023tq2) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return PU1.e(new StringBuilder("Already(fromScreen="), this.a, ")");
    }
}
