package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: qL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7084qL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ ML V;
    public final /* synthetic */ JSONObject W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7084qL(ML ml, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = ml;
        this.W = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7084qL) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7084qL c7084qL = new C7084qL(this.V, this.W, interfaceC4174fU);
        c7084qL.U = obj;
        return c7084qL;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x013b  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        C3064bK c3064bKE;
        String strConcat;
        Object objG;
        C3064bK c3064bK;
        Object objN;
        XU xu = XU.O;
        int i = this.T;
        ML ml = this.V;
        if (i == 0) {
            Gg3.i(obj);
            SimpleDateFormat simpleDateFormat = ML.i;
            JSONObject jSONObject = this.W;
            String strP = ml.p(jSONObject, true);
            c3064bKE = ml.e.e(strP);
            Context context = ml.a;
            if (c3064bKE == null) {
                String string = AbstractC5868ln2.s0(strP).toString();
                String strJ0 = AbstractC5868ln2.j0(string, ' ', string);
                if (!AbstractC8011tn2.u(strJ0, "http://", false) && !AbstractC8011tn2.u(strJ0, "https://", false)) {
                    strJ0 = Pattern.compile("^[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z][A-Za-z]+(/\\S*)?$").matcher(strJ0).matches() ? "https://".concat(strJ0) : null;
                }
                if (strJ0 == null) {
                    this.T = 1;
                    objN = ml.n(strP, this);
                    if (objN == xu) {
                        return xu;
                    }
                    return (JSONObject) objN;
                }
                try {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ0)).addFlags(268435456));
                    String strConcat2 = strJ0.concat(" khol diya.");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("success", true);
                    jSONObject2.put("message", strConcat2);
                    return jSONObject2;
                } catch (Exception unused) {
                    JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strJ0.concat(" khul nahi paaya — koi browser install hai kya?"), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "error");
                    return jSONObjectR;
                }
            }
            if (!c3064bKE.c()) {
                return AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("'"), c3064bKE.b, "' website nahi hai, isliye browser me khulega nahi. Files bhejni ho to `share_project` ya `export_project_files` bolo."), false);
            }
            String str = c3064bKE.k;
            if (!(!AbstractC8011tn2.o(str))) {
                str = null;
            }
            strConcat = str != null ? " Online link: ".concat(str) : null;
            if (strConcat == null) {
                strConcat = "";
            }
            if (!jSONObject.optBoolean("in_chrome", false)) {
                C2713a11 c2713a11 = C2713a11.a;
                String strH = NK.h(new StringBuilder("https://sites.maya.invalid/"), c3064bKE.a, "/");
                this.U = c3064bKE;
                this.S = strConcat;
                this.T = 2;
                objG = c2713a11.g(this, context, strH);
                if (objG == xu) {
                    return xu;
                }
                c3064bK = c3064bKE;
                if (((L01) objG) instanceof K01) {
                    return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", c3064bK.b, "' apne browser me khol di (Chrome me chahiye to bolo).", strConcat), true);
                }
                AbstractC3806e6.c("CODE open in Maya's browser failed, falling back to Chrome");
                c3064bKE = c3064bK;
            }
        } else {
            if (i == 1) {
                Gg3.i(obj);
                objN = obj;
                return (JSONObject) objN;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strConcat = this.S;
            c3064bK = (C3064bK) this.U;
            Gg3.i(obj);
            objG = obj;
            if (((L01) objG) instanceof K01) {
                return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", c3064bK.b, "' apne browser me khol di (Chrome me chahiye to bolo).", strConcat), true);
            }
            AbstractC3806e6.c("CODE open in Maya's browser failed, falling back to Chrome");
            c3064bKE = c3064bK;
        }
        HK hk = ml.f;
        File fileB = hk.b.b(c3064bKE);
        boolean zF = fileB == null ? false : hk.f(fileB);
        String str2 = c3064bKE.b;
        if (zF) {
            return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", str2, "' Chrome me khol di.", strConcat), true);
        }
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str2, "' khul nahi paayi — koi browser install hai kya?"), false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR2;
        }
        jSONObjectR2.put("_reason", "error");
        return jSONObjectR2;
    }
}
