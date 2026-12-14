package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class YU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C3644dV0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YU0(String str, C3644dV0 c3644dV0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c3644dV0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((YU0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new YU0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3644dV0 c3644dV0 = this.T;
        Gg3.i(obj);
        try {
            KT1 kt1 = new KT1();
            kt1.f(this.S);
            kt1.c.g("User-Agent", "Mozilla/5.0 (Android) Maya/1.0");
            kt1.c.g("Accept", "application/json");
            GU1 gu1F = C3644dV0.a.b(kt1.a()).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                if (gu1F.c()) {
                    c3644dV0.getClass();
                    JSONObject jSONObject = new JSONObject(strY);
                    AbstractC8254uh3.a(gu1F, null);
                    return jSONObject;
                }
                c3644dV0.getClass();
                AbstractC5868ln2.p0(160, strY);
                AbstractC8254uh3.a(gu1F, null);
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            e.getMessage();
            C4273fq1 c4273fq1 = C3644dV0.a;
            c3644dV0.getClass();
            return null;
        }
    }
}
