package defpackage;

/* JADX INFO: renamed from: rw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7510rw1 extends AbstractC4738ha3 {
    public final int a;

    public C7510rw1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7510rw1) && this.a == ((C7510rw1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Limit(allowed="), this.a, ")");
    }
}
