package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: za0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9556za0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ VQ0 U;
    public final /* synthetic */ byte[] V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9556za0(Context context, String str, VQ0 vq0, byte[] bArr, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
        this.U = vq0;
        this.V = bArr;
        this.W = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C9556za0 c9556za0 = (C9556za0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c9556za0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9556za0(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        Gg3.i(obj);
        Context context = this.S;
        VQ0 vq0 = this.U;
        synchronized (vq0.a) {
            str = vq0.b.g;
        }
        Long l = new Long(AbstractC4857i13.b(context, this.T, str, "wrong_credential", this.V));
        int i = AbstractC0419Ea0.b;
        this.W.setValue(l);
        return UG2.a;
    }
}
