package defpackage;

/* JADX INFO: renamed from: Td, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1989Td extends AbstractC2093Ud {
    public final int a;

    public C1989Td(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1989Td) && this.a == ((C1989Td) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Unverified(cause=" + AbstractC6494o8.v(this.a) + ")";
    }
}
