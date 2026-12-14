package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X22 implements InterfaceC2455Xp1, InterfaceC1179Li0 {
    public final /* synthetic */ InterfaceC0035Ai0 a;

    public X22(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.a = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC2455Xp1
    public final /* synthetic */ long a() {
        return ((C1935Sp1) this.a.a()).a;
    }

    @Override // defpackage.InterfaceC1179Li0
    public final InterfaceC0347Di0 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC2455Xp1) || !(obj instanceof InterfaceC1179Li0)) {
            return false;
        }
        return AbstractC2894ag3.b(this.a, ((InterfaceC1179Li0) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
