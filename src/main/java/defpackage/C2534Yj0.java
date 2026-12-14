package defpackage;

/* JADX INFO: renamed from: Yj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2534Yj0 extends AbstractC4248fk0 {
    public final String f;

    public C2534Yj0(String str) {
        super(EnumC4642hD.Z);
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2534Yj0) && AbstractC2894ag3.b(this.f, ((C2534Yj0) obj).f);
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Network(cause="), this.f, ")");
    }
}
