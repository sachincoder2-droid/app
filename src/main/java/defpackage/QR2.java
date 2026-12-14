package defpackage;

import android.location.Location;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class QR2 implements InterfaceC3035bC2 {
    public final QQ0 a;
    public final C4273fq1 b;
    public final List c;

    public QR2(QQ0 qq0) {
        this.a = qq0;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(10L, timeUnit);
        this.b = AbstractC0094Ax.c(c4005eq1, 15L, timeUnit, c4005eq1);
        this.c = Collections.singletonList("get_weather");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        OR2 or2;
        C4696hQ1 c4696hQ1;
        QR2 qr2;
        if (interfaceC4174fU instanceof OR2) {
            or2 = (OR2) interfaceC4174fU;
            int i = or2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                or2.V = i - Integer.MIN_VALUE;
            } else {
                or2 = new OR2(this, interfaceC4174fU);
            }
        } else {
            or2 = new OR2(this, interfaceC4174fU);
        }
        Object objH = or2.T;
        XU xu = XU.O;
        int i2 = or2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                c4696hQ1 = or2.S;
                qr2 = or2.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        if (!AbstractC2894ag3.b(str, "get_weather")) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
        }
        c4696hQ1 = new C4696hQ1();
        or2.R = this;
        or2.S = c4696hQ1;
        or2.V = 1;
        AtomicBoolean atomicBoolean = QQ0.c;
        objH = this.a.h(6000L, or2);
        if (objH == xu) {
            return xu;
        }
        qr2 = this;
        Location locationG = (Location) objH;
        if (locationG == null) {
            locationG = QQ0.g(qr2.a);
            if (locationG != null) {
                c4696hQ1.O = true;
            } else {
                locationG = null;
            }
            if (locationG == null) {
                QQ0 qq0 = qr2.a;
                String str2 = qq0.j() ? "Location abhi mil nahi rahi — GPS on hai? Khidki ke paas ja ke ya thodi der baad phir bolo." : "Mausam batane ke liye location chahiye — Permissions screen se 'Location' allow karo.";
                String str3 = qq0.j() ? "nothing_to_do" : "needs_permission";
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", str2, false);
                if (!AbstractC8011tn2.o(str3)) {
                    jSONObjectR.put("_reason", str3);
                }
                return jSONObjectR;
            }
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        PR2 pr2 = new PR2(locationG, qr2, c4696hQ1, null);
        or2.R = null;
        or2.S = null;
        or2.V = 2;
        objH = AbstractC5030if3.h(executorC8203uX, pr2, or2);
        return objH == xu ? xu : objH;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return Collections.singletonList(C7854tC2.a("get_weather"));
    }
}
