package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KX2 extends MX2 {
    public final String a;
    public final Boolean b;
    public final EnumC8012to c;

    public KX2(String str, Boolean bool, EnumC8012to enumC8012to) {
        this.a = str;
        this.b = bool;
        this.c = enumC8012to;
    }

    @Override // defpackage.MX2
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KX2)) {
            return false;
        }
        KX2 kx2 = (KX2) obj;
        return AbstractC2894ag3.b(this.a, kx2.a) && AbstractC2894ag3.b(this.b, kx2.b) && this.c == kx2.c;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.b;
        return this.c.hashCode() + ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "NotConfirmed(title=" + this.a + ", inFront=" + this.b + ", background=" + this.c + ")";
    }
}
