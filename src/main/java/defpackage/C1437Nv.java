package defpackage;

/* JADX INFO: renamed from: Nv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1437Nv {
    public final EnumC4827hv a;
    public final EnumC0714Gw b;

    public C1437Nv(EnumC4827hv enumC4827hv, EnumC0714Gw enumC0714Gw) {
        this.a = enumC4827hv;
        this.b = enumC0714Gw;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1437Nv)) {
            return false;
        }
        C1437Nv c1437Nv = (C1437Nv) obj;
        return this.a == c1437Nv.a && this.b == c1437Nv.b;
    }

    public final int hashCode() {
        EnumC4827hv enumC4827hv = this.a;
        return this.b.hashCode() + ((enumC4827hv == null ? 0 : enumC4827hv.hashCode()) * 31);
    }

    public final String toString() {
        return "Said(decision=" + this.a + ", speaker=" + this.b + ")";
    }
}
