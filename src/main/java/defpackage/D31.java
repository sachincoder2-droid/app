package defpackage;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class D31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ C3174bj0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D31(Context context, C3174bj0 c3174bj0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = c3174bj0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((D31) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new D31(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Bitmap bitmapJ;
        Gg3.i(obj);
        O90 o90 = Q90.m;
        Context context = this.S;
        Q90 q90B = o90.b(context);
        if (q90B == null || (bitmapJ = C1799Rh1.j(context, this.T.b, 1280)) == null) {
            return null;
        }
        try {
            C9561zb0 c9561zb0 = C9561zb0.a;
            return Q90.b(q90B, bitmapJ, C9561zb0.c());
        } finally {
            bitmapJ.recycle();
        }
    }
}
