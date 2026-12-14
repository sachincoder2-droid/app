package defpackage;

/* JADX INFO: renamed from: rC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7317rC1 extends AbstractC8121uC1 {
    public final int a;

    public C7317rC1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7317rC1) && this.a == ((C7317rC1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Failed(code="), this.a, ")");
    }
}
