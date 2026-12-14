package defpackage;

/* JADX INFO: renamed from: ex0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4032ex0 extends AbstractC4568gx0 {
    public final String a;
    public final boolean b;
    public final EnumC5638kx0 c;

    public C4032ex0(String str, boolean z, EnumC5638kx0 enumC5638kx0) {
        this.a = str;
        this.b = z;
        this.c = enumC5638kx0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4032ex0)) {
            return false;
        }
        C4032ex0 c4032ex0 = (C4032ex0) obj;
        return AbstractC2894ag3.b(this.a, c4032ex0.a) && this.b == c4032ex0.b && this.c == c4032ex0.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "Error(reason=" + this.a + ", rateLimited=" + this.b + ", trouble=" + this.c + ")";
    }

    public /* synthetic */ C4032ex0(String str, boolean z) {
        this(str, z, EnumC5638kx0.R);
    }
}
