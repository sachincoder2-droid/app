package defpackage;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.telephony.SmsManager;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: dD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3574dD2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public List S;
    public C8930xD2 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C6787pD2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3574dD2(C6787pD2 c6787pD2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c6787pD2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3574dD2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3574dD2 c3574dD2 = new C3574dD2(this.W, interfaceC4174fU);
        c3574dD2.V = obj;
        return c3574dD2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r5v0, types: [NU1] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ?? nu1;
        List<C5013ic0> list;
        C8930xD2 c8930xD2;
        Object nu2;
        Object nu3;
        Object nu4;
        XU xu = XU.O;
        int i = this.U;
        Object obj2 = UG2.a;
        C6787pD2 c6787pD2 = this.W;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.V;
            try {
                List listG = C6887pc0.e.F(c6787pD2.a).g();
                nu1 = new ArrayList();
                for (Object obj3 : listG) {
                    if (((C5013ic0) obj3).f) {
                        nu1.add(obj3);
                    }
                }
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Q50 q50 = Q50.O;
            boolean z = nu1 instanceof NU1;
            ?? r5 = nu1;
            if (z) {
                r5 = q50;
            }
            list = (List) r5;
            if (list.isEmpty()) {
                AbstractC3806e6.c("TOUCHGUARD alert skipped — no SOS contacts with SMS");
                return obj2;
            }
            if (AbstractC4986iW.d(c6787pD2.a, "android.permission.SEND_SMS") != 0) {
                AbstractC3806e6.c("TOUCHGUARD alert skipped — SEND_SMS not granted");
                return obj2;
            }
            C8930xD2 c8930xD3 = C8930xD2.a;
            try {
                C5930m21 c5930m21 = c6787pD2.c;
                this.V = wu;
                this.S = list;
                this.T = c8930xD3;
                this.U = 1;
                obj = c5930m21.m(this);
                if (obj == xu) {
                    return xu;
                }
                c8930xD2 = c8930xD3;
            } catch (Throwable th2) {
                th = th2;
                c8930xD2 = c8930xD3;
                nu2 = new NU1(th);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8930xD2 = this.T;
            list = this.S;
            try {
                Gg3.i(obj);
            } catch (Throwable th3) {
                th = th3;
                nu2 = new NU1(th);
            }
        }
        nu2 = (String) obj;
        if (nu2 instanceof NU1) {
            nu2 = "";
        }
        String str = (String) nu2;
        c6787pD2.getClass();
        Context context = c6787pD2.a;
        try {
            Location locationK = new QQ0(context).k();
            nu3 = locationK != null ? "https://maps.google.com/?q=" + locationK.getLatitude() + "," + locationK.getLongitude() : null;
        } catch (Throwable th4) {
            nu3 = new NU1(th4);
        }
        String str2 = (String) (nu3 instanceof NU1 ? null : nu3);
        c8930xD2.getClass();
        StringBuilder sb = new StringBuilder();
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            string = "Someone";
        }
        sb.append(string);
        sb.append("'s phone is being handled by someone else. Maya's Touch Guard has gone off 3 times. ");
        if (str2 != null && !AbstractC8011tn2.o(str2)) {
            sb.append("Location: ");
            sb.append(str2);
            sb.append(" ");
        }
        sb.append("- sent automatically by Maya");
        String string2 = sb.toString();
        int i2 = 0;
        for (C5013ic0 c5013ic0 : list) {
            try {
                SmsManager smsManager = Build.VERSION.SDK_INT >= 31 ? (SmsManager) context.getSystemService(SmsManager.class) : SmsManager.getDefault();
                smsManager.sendMultipartTextMessage(c5013ic0.c, null, smsManager.divideMessage(string2), null, null);
                nu4 = obj2;
            } catch (Throwable th5) {
                nu4 = new NU1(th5);
            }
            if (!(nu4 instanceof NU1)) {
                i2++;
            }
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("TOUCHGUARD alerted " + i2 + "/" + list.size() + " SOS contact(s)");
        return obj2;
    }
}
