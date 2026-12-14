package defpackage;

/* JADX INFO: renamed from: wg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8781wg extends AbstractC9049xg {
    public final String a;
    public final Boolean b;
    public final EnumC8012to c;

    public C8781wg(String str, Boolean bool, EnumC8012to enumC8012to) {
        this.a = str;
        this.b = bool;
        this.c = enumC8012to;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8781wg)) {
            return false;
        }
        C8781wg c8781wg = (C8781wg) obj;
        return AbstractC2894ag3.b(this.a, c8781wg.a) && AbstractC2894ag3.b(this.b, c8781wg.b) && this.c == c8781wg.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        return this.c.hashCode() + ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31);
    }

    public final String toString() {
        return "Unverified(via=" + this.a + ", overlay=" + this.b + ", background=" + this.c + ")";
    }
}
