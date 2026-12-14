package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.core.MayaForegroundService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: iE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4914iE extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4914iE(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4914iE c4914iE = (C4914iE) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4914iE.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4914iE(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Q50 q50;
        Gg3.i(obj);
        GD0 gd0 = MayaForegroundService.T5;
        Context context = this.S;
        C2772aE c2772aEI = C2772aE.k.i(context);
        synchronized (c2772aEI) {
            c2772aEI.c();
            C2544Yl2 c2544Yl2 = c2772aEI.g;
            q50 = Q50.O;
            c2544Yl2.getClass();
            c2544Yl2.j(null, q50);
            C2544Yl2 c2544Yl3 = c2772aEI.e;
            c2544Yl3.getClass();
            c2544Yl3.j(null, q50);
            c2772aEI.i = System.currentTimeMillis();
            c2772aEI.d = false;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("currentStartedAt", c2772aEI.i);
            jSONObject.put("current", new JSONArray());
            jSONObject.put("past", new JSONArray());
            String string = jSONObject.toString();
            c2772aEI.c.set(null);
            AbstractC5030if3.f(c2772aEI.b, null, 0, new YD(c2772aEI, string, null), 3);
        }
        C2544Yl2 c2544Yl4 = MayaForegroundService.p6;
        c2544Yl4.getClass();
        c2544Yl4.j(null, q50);
        C2544Yl2 c2544Yl5 = MayaForegroundService.r6;
        c2544Yl5.getClass();
        c2544Yl5.j(null, q50);
        if (MayaForegroundService.h6.getValue() != EnumC5004ia1.O) {
            try {
                context.startService(new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.CLEAR_TRANSCRIPT"));
            } catch (Throwable unused) {
            }
        }
        return UG2.a;
    }
}
