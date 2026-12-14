package defpackage;

/* JADX INFO: renamed from: cb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3401cb0 {
    public final EnumC2866ab0 a;
    public final C3134bb0 b;
    public final float c;
    public final float d;

    public C3401cb0(EnumC2866ab0 enumC2866ab0, C3134bb0 c3134bb0, float f, float f2) {
        this.a = enumC2866ab0;
        this.b = c3134bb0;
        this.c = f;
        this.d = f2;
    }

    public static C3401cb0 a(C3401cb0 c3401cb0, EnumC2866ab0 enumC2866ab0, int i) {
        C3134bb0 c3134bb0 = (i & 2) != 0 ? c3401cb0.b : null;
        float f = c3401cb0.c;
        float f2 = c3401cb0.d;
        c3401cb0.getClass();
        return new C3401cb0(enumC2866ab0, c3134bb0, f, f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3401cb0)) {
            return false;
        }
        C3401cb0 c3401cb0 = (C3401cb0) obj;
        return this.a == c3401cb0.a && AbstractC2894ag3.b(this.b, c3401cb0.b) && Float.compare(this.c, c3401cb0.c) == 0 && Float.compare(this.d, c3401cb0.d) == 0;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        C3134bb0 c3134bb0 = this.b;
        return Float.hashCode(this.d) + AbstractC1258Mc0.g(this.c, (iHashCode + (c3134bb0 == null ? 0 : c3134bb0.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "Verdict(kind=" + this.a + ", person=" + this.b + ", best=" + this.c + ", second=" + this.d + ")";
    }
}
