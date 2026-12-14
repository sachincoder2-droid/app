package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: uY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8209uY1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Bitmap T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8209uY1(Bitmap bitmap, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = bitmap;
        this.U = context;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8209uY1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8209uY1 c8209uY1 = new C8209uY1(this.T, this.U, this.V, interfaceC4174fU);
        c8209uY1.S = obj;
        return c8209uY1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        String str;
        String str2;
        Gg3.i(obj);
        Bitmap bitmap = this.T;
        Context context = this.U;
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        try {
            try {
                C2305We c2305We = AbstractC0423Eb0.a;
                nu1 = AbstractC0423Eb0.a(context.getApplicationContext(), bitmap, (String) interfaceC6123mk1.getValue());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            C0319Db0 c0319Db0 = (C0319Db0) nu1;
            GD0 gd0 = MayaForegroundService.T5;
            MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
            int i = (mayaForegroundService == null || (str2 = mayaForegroundService.m3) == null || str2.length() <= 0) ? 768 : 1280;
            MayaForegroundService mayaForegroundService2 = MayaForegroundService.z6;
            nu2 = new C7866tF2(AbstractC5307jh3.A(bitmap, i, (mayaForegroundService2 == null || (str = mayaForegroundService2.m3) == null || str.length() <= 0) ? 70 : 82), AbstractC5307jh3.z(bitmap), c0319Db0);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            return null;
        }
        return nu2;
    }
}
