package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DE2 {
    public final C0950Jd a;
    public final InterfaceC2247Vp1 b;

    public DE2(C0950Jd c0950Jd, InterfaceC2247Vp1 interfaceC2247Vp1) {
        this.a = c0950Jd;
        this.b = interfaceC2247Vp1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DE2)) {
            return false;
        }
        DE2 de2 = (DE2) obj;
        return AbstractC2894ag3.b(this.a, de2.a) && AbstractC2894ag3.b(this.b, de2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.a) + ", offsetMapping=" + this.b + ')';
    }
}
