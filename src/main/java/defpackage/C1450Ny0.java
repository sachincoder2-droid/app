package defpackage;

/* JADX INFO: renamed from: Ny0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1450Ny0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5646kz0 S;
    public final /* synthetic */ byte[] T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1450Ny0(C5646kz0 c5646kz0, byte[] bArr, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5646kz0;
        this.T = bArr;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1450Ny0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1450Ny0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return C5646kz0.d(this.S, this.T);
    }
}
