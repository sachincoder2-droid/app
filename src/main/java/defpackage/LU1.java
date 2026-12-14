package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LU1 extends AbstractC5337jp {
    public LU1(InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        if (interfaceC4174fU != null && interfaceC4174fU.h() != O50.O) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // defpackage.InterfaceC4174fU
    public final PU h() {
        return O50.O;
    }
}
