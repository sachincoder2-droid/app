package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: jT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5240jT extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ byte[] U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5240jT(InterfaceC4174fU interfaceC4174fU, Context context, String str, byte[] bArr) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
        this.U = bArr;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5240jT) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5240jT(interfaceC4174fU, this.S, this.T, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return C7191qj1.O(this.S, this.T, this.U, null);
    }
}
