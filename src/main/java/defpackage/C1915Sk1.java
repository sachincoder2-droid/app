package defpackage;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: Sk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1915Sk1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1915Sk1(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1915Sk1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1915Sk1(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Bitmap bitmapI = AbstractC7420rb3.i(1600, this.S, this.T);
        return bitmapI != null ? new C9190yB2(new C6613ob(bitmapI)) : C8654wB2.a;
    }
}
