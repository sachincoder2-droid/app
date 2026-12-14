package defpackage;

/* JADX INFO: renamed from: Vj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2222Vj0 extends AbstractC4248fk0 {
    public final int f;

    public C2222Vj0(int i) {
        super(EnumC4642hD.V);
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2222Vj0) && this.f == ((C2222Vj0) obj).f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("KeyRefused(status="), this.f, ")");
    }
}
