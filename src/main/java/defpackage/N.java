package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class N implements NU {
    public final OU O;

    public N(OU ou) {
        this.O = ou;
    }

    @Override // defpackage.PU
    public final Object C(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        return interfaceC0555Fi0.j(obj, this);
    }

    @Override // defpackage.PU
    public final PU H(PU pu) {
        return AbstractC1743Qt1.b(this, pu);
    }

    @Override // defpackage.PU
    public NU N(OU ou) {
        return UN1.b(this, ou);
    }

    @Override // defpackage.PU
    public PU f0(OU ou) {
        return UN1.c(this, ou);
    }

    @Override // defpackage.NU
    public final OU getKey() {
        return this.O;
    }
}
