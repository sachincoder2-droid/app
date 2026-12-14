package defpackage;

/* JADX INFO: renamed from: pN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6826pN1 extends AbstractC7094qN1 {
    public final Boolean a;
    public final EnumC8012to b;

    public C6826pN1(Boolean bool, EnumC8012to enumC8012to) {
        this.a = bool;
        this.b = enumC8012to;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6826pN1)) {
            return false;
        }
        C6826pN1 c6826pN1 = (C6826pN1) obj;
        return AbstractC2894ag3.b(this.a, c6826pN1.a) && this.b == c6826pN1.b;
    }

    public final int hashCode() {
        Boolean bool = this.a;
        return this.b.hashCode() + ((bool == null ? 0 : bool.hashCode()) * 31);
    }

    public final String toString() {
        return "Unseen(overlay=" + this.a + ", background=" + this.b + ")";
    }
}
