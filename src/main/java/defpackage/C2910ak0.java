package defpackage;

/* JADX INFO: renamed from: ak0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2910ak0 extends AbstractC4248fk0 {
    public final int f;

    public C2910ak0(int i) {
        super(EnumC4642hD.T);
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2910ak0) && this.f == ((C2910ak0) obj).f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Overload(status="), this.f, ")");
    }
}
