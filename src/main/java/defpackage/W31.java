package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class W31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ MayaForegroundService V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W31(String str, Context context, MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = context;
        this.V = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        W31 w31 = (W31) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        w31.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        W31 w31 = new W31(this.T, this.U, this.V, interfaceC4174fU);
        w31.S = obj;
        return w31;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        List list;
        MayaForegroundService mayaForegroundService = this.V;
        Gg3.i(obj);
        Uri uri = Uri.parse(this.T);
        Context context = this.U;
        Bitmap bitmapJ = C1799Rh1.j(context, uri, 1080);
        byte[] bArrR = bitmapJ != null ? C1799Rh1.r(bitmapJ, 0, 6) : null;
        if (bitmapJ != null) {
            bitmapJ.recycle();
        }
        try {
            nu1 = MayaForegroundService.v(mayaForegroundService, uri);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C3039bD2 c3039bD2 = (C3039bD2) nu1;
        String str = (c3039bD2 == null || (list = c3039bD2.b) == null) ? null : (String) AbstractC6552oM.K(list);
        if (str == null) {
            str = "";
        }
        AbstractC4857i13.b(context, "guardian", str, "guardian_lock", bArrR);
        try {
            new Integer(mayaForegroundService.getContentResolver().delete(uri, null, null));
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
