package defpackage;

/* JADX INFO: renamed from: du0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3752du0 {
    public static final C3752du0 e = new C3752du0(EnumC3218bu0.RED, EnumC3218bu0.ORANGE, 100, true);
    public final EnumC3218bu0 a;
    public final EnumC3218bu0 b;
    public final int c;
    public final boolean d;

    public C3752du0(EnumC3218bu0 enumC3218bu0, EnumC3218bu0 enumC3218bu1, int i, boolean z) {
        this.a = enumC3218bu0;
        this.b = enumC3218bu1;
        this.c = i;
        this.d = z;
    }

    public static C3752du0 a(C3752du0 c3752du0, EnumC3218bu0 enumC3218bu0, EnumC3218bu0 enumC3218bu1, int i, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            enumC3218bu0 = c3752du0.a;
        }
        if ((i2 & 2) != 0) {
            enumC3218bu1 = c3752du0.b;
        }
        if ((i2 & 4) != 0) {
            i = c3752du0.c;
        }
        if ((i2 & 8) != 0) {
            z = c3752du0.d;
        }
        c3752du0.getClass();
        return new C3752du0(enumC3218bu0, enumC3218bu1, i, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3752du0)) {
            return false;
        }
        C3752du0 c3752du0 = (C3752du0) obj;
        return this.a == c3752du0.a && this.b == c3752du0.b && this.c == c3752du0.c && this.d == c3752du0.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC0707Gu0.q(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "HudRedLook(main=" + this.a + ", core=" + this.b + ", raysPct=" + this.c + ", ring=" + this.d + ")";
    }
}
