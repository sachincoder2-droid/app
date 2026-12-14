package defpackage;

/* JADX INFO: renamed from: Af0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0023Af0 implements InterfaceC1179Li0 {
    public final /* synthetic */ InterfaceC0139Bi0 a = Z80.n0;

    @Override // defpackage.InterfaceC1179Li0
    public final InterfaceC0347Di0 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0023Af0) || !(obj instanceof InterfaceC1179Li0)) {
            return false;
        }
        return AbstractC2894ag3.b(this.a, ((InterfaceC1179Li0) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
