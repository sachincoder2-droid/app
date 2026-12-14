package defpackage;

/* JADX INFO: renamed from: lb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5809lb implements InterfaceC6258nF1 {
    public final int a;

    public C5809lb(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC6258nF1
    public final C1794Rg0 a(C1794Rg0 c1794Rg0) {
        int i = this.a;
        return (i == 0 || i == Integer.MAX_VALUE) ? c1794Rg0 : new C1794Rg0(AbstractC9316yf3.i(c1794Rg0.O + i, 1, 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5809lb) && this.a == ((C5809lb) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.k(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.a, ')');
    }
}
