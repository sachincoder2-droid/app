package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Je, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0954Je extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0954Je(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0954Je) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0954Je(this.S, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x010d  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String message;
        Object c0330De;
        Object nu1;
        Gg3.i(obj);
        S72.g.getClass();
        String strH = C3809e62.h(this.S);
        if (AbstractC8011tn2.o(strH)) {
            return new C0330De("The key field is empty.", true);
        }
        if (!C3809e62.f(strH)) {
            return new C0330De("That doesn't look like an API key — it has spaces or line breaks in it. Paste just the key itself (it starts with AIza or AQ.).", true);
        }
        C4005eq1 c4005eq1A = C4516gk0.b.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1A.b(15L, timeUnit);
        C4273fq1 c4273fq1C = AbstractC0094Ax.c(c4005eq1A, 20L, timeUnit, c4005eq1A);
        KT1 kt1F = AbstractC6494o8.f("https://generativelanguage.googleapis.com/v1beta/models?pageSize=1");
        kt1F.c.g("x-goog-api-key", strH);
        kt1F.b();
        try {
            GU1 gu1F = c4273fq1C.b(kt1F.a()).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                if (gu1F.c()) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(strY).optJSONArray("models");
                        nu1 = Integer.valueOf(jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (nu1 instanceof NU1) {
                        nu1 = 0;
                    }
                    C0642Ge c0642Ge = new C0642Ge(((Number) nu1).intValue());
                    AbstractC8254uh3.a(gu1F, null);
                    return c0642Ge;
                }
                String strD = H53.d(strY);
                boolean zO = AbstractC8011tn2.o(strD);
                int i = gu1F.R;
                if (zO) {
                    strD = "HTTP " + i;
                }
                if (i == 400 || i == 401) {
                    c0330De = new C0330De(strD, false);
                } else {
                    c0330De = i != 403 ? new C0746He(i, strD) : new C0538Fe(strD);
                }
                AbstractC8254uh3.a(gu1F, null);
                return c0330De;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC8254uh3.a(gu1F, th2);
                    throw th3;
                }
            }
        } catch (IOException e) {
            message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            return new C0434Ee(message);
        } catch (Exception e2) {
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = e2.getClass().getSimpleName();
            }
            return new C0746He(0, message2);
        }
        message = e.getMessage();
        if (message == null) {
            message = e.getClass().getSimpleName();
        }
        return new C0434Ee(message);
    }
}
