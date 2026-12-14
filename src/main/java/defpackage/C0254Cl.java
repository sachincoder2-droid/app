package defpackage;

/* JADX INFO: renamed from: Cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0254Cl extends AbstractC5196jI {
    public final EnumC4930iI a = EnumC4930iI.O;
    public final T9 b;

    public C0254Cl(C6393nl c6393nl) {
        this.b = c6393nl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC5196jI)) {
            return false;
        }
        AbstractC5196jI abstractC5196jI = (AbstractC5196jI) obj;
        EnumC4930iI enumC4930iI = this.a;
        if (enumC4930iI != null ? enumC4930iI.equals(((C0254Cl) abstractC5196jI).a) : ((C0254Cl) abstractC5196jI).a == null) {
            T9 t9 = this.b;
            if (t9 == null) {
                if (((C0254Cl) abstractC5196jI).b == null) {
                    return true;
                }
            } else if (t9.equals(((C0254Cl) abstractC5196jI).b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        EnumC4930iI enumC4930iI = this.a;
        int iHashCode = ((enumC4930iI == null ? 0 : enumC4930iI.hashCode()) ^ 1000003) * 1000003;
        T9 t9 = this.b;
        return (t9 != null ? t9.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }
}
