package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: ua0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8216ua0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ byte[] V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8216ua0(Context context, String str, String str2, byte[] bArr, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
        this.U = str2;
        this.V = bArr;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8216ua0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8216ua0(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return new Long(AbstractC4857i13.b(this.S, this.T, this.U, "not_recognised", this.V));
    }
}
