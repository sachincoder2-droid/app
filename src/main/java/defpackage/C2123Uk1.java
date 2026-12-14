package defpackage;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: Uk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2123Uk1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ AbstractC6978px0 T;
    public final /* synthetic */ int U = 384;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2123Uk1(InterfaceC4174fU interfaceC4174fU, AbstractC6978px0 abstractC6978px0, Context context) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = abstractC6978px0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2123Uk1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2123Uk1(interfaceC4174fU, this.T, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Bitmap bitmapI = AbstractC7420rb3.i(this.U, this.S, ((C6442nx0) this.T).a.b);
        return bitmapI != null ? new C9190yB2(new C6613ob(bitmapI)) : C8654wB2.a;
    }
}
