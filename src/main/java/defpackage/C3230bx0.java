package defpackage;

/* JADX INFO: renamed from: bx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3230bx0 extends AbstractC3764dx0 {
    public final String a;
    public final EnumC5638kx0 b;

    public C3230bx0(String str, EnumC5638kx0 enumC5638kx0) {
        this.a = str;
        this.b = enumC5638kx0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3230bx0)) {
            return false;
        }
        C3230bx0 c3230bx0 = (C3230bx0) obj;
        return AbstractC2894ag3.b(this.a, c3230bx0.a) && this.b == c3230bx0.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Error(reason=" + this.a + ", trouble=" + this.b + ")";
    }
}
