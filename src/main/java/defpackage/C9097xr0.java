package defpackage;

import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: xr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9097xr0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C9633zr0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9097xr0(String str, C9633zr0 c9633zr0, String str2, int i, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c9633zr0;
        this.U = str2;
        this.V = i;
        this.W = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9097xr0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9097xr0(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Locale locale = Locale.ROOT;
        String lowerCase = this.S.toLowerCase(locale);
        if (!B52.i("on", "off", "toggle").contains(lowerCase)) {
            lowerCase = null;
        }
        C7222qr0 c7222qr0 = C7222qr0.a;
        if (lowerCase == null) {
            return c7222qr0;
        }
        String str = "/relay/" + this.V + "/" + lowerCase;
        C0432Ed1 c0432Ed1 = C9633zr0.d;
        C5062in c5062inC = this.T.c(this.U, str, this.W, null);
        if (c5062inC == null) {
            return c7222qr0;
        }
        if (c5062inC.a != 401) {
            JSONObject jSONObject = (JSONObject) c5062inC.b;
            if (!AbstractC2894ag3.b(jSONObject.optString("error"), "key")) {
                if (!jSONObject.optBoolean("ok", false)) {
                    return c7222qr0;
                }
                String lowerCase2 = AbstractC5868ln2.s0(jSONObject.optString("state")).toString().toLowerCase(locale);
                return (lowerCase2.equals("on") || lowerCase2.equals("off")) ? new C7489rr0(lowerCase2) : c7222qr0;
            }
        }
        return C6954pr0.a;
    }
}
