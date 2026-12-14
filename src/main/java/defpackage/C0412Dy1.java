package defpackage;

/* JADX INFO: renamed from: Dy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0412Dy1 implements InterfaceC9234yM2 {
    public final char O = 8226;

    @Override // defpackage.InterfaceC9234yM2
    public final DE2 a(C0950Jd c0950Jd) {
        return new DE2(new C0950Jd(6, AbstractC8011tn2.q(c0950Jd.O.length(), String.valueOf(this.O)), null), C2143Up1.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0412Dy1) {
            return this.O == ((C0412Dy1) obj).O;
        }
        return false;
    }

    public final int hashCode() {
        return Character.hashCode(this.O);
    }
}
