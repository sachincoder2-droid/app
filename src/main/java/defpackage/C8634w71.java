package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: w71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8634w71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C4410gM W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8634w71(MayaForegroundService mayaForegroundService, String str, C4410gM c4410gM, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
        this.V = str;
        this.W = c4410gM;
        this.X = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8634w71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8634w71 c8634w71 = new C8634w71(this.U, this.V, this.W, this.X, interfaceC4174fU);
        c8634w71.T = obj;
        return c8634w71;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0104  */
    /* JADX WARN: Code duplicated, block: B:36:0x011a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0125  */
    /* JADX WARN: Code duplicated, block: B:40:0x0135  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object objH;
        C3064bK c3064bK;
        C3064bK c3064bK2;
        Object objN;
        JSONObject jSONObjectG;
        String strOptString;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C8366v71 c8366v71 = new C8366v71(this.W, this.V, null);
            this.T = wu;
            this.S = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c8366v71, this);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3064bK2 = (C3064bK) this.T;
                try {
                    Gg3.i(obj);
                    objN = obj;
                    ((Boolean) objN).getClass();
                } catch (Throwable unused) {
                }
                c3064bK = c3064bK2;
                jSONObjectG = this.U.u5.g(c3064bK, this.X, false);
                if (jSONObjectG.optBoolean("success")) {
                    this.U.c0 = this.V;
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("  CODE chat started a build on '" + this.V + "' (live session: " + (this.U.P != null) + ")");
                } else {
                    C7191qj1 c7191qj1 = C5468kJ.d;
                    Context applicationContext = this.U.getApplicationContext();
                    String str = this.V;
                    strOptString = jSONObjectG.optString("message");
                    if (AbstractC8011tn2.o(strOptString)) {
                        strOptString = "Build shuru nahi ho paayi.";
                    }
                    c7191qj1.y(applicationContext, str, strOptString);
                    this.U.x3();
                }
                return ug2;
            }
            Gg3.i(obj);
            objH = obj;
        }
        c3064bK = (C3064bK) objH;
        if (c3064bK == null) {
            C5468kJ.d.y(this.U.getApplicationContext(), this.V, "Ye project mila hi nahi. Lists tab me dekh lo - folder delete ho gaya ho sakta hai.");
            return ug2;
        }
        if (this.U.M1 == null) {
            MayaForegroundService mayaForegroundService = this.U;
            Context applicationContext2 = mayaForegroundService.getApplicationContext();
            C3639dU c3639dU = this.U.O;
            MayaForegroundService mayaForegroundService2 = this.U;
            C2240Vn2 c2240Vn2 = new C2240Vn2(new C2986b21(mayaForegroundService2, 21), new C2986b21(mayaForegroundService2, 22), new C2986b21(mayaForegroundService2, 23));
            C4410gM c4410gM = this.W;
            S12 s12 = mayaForegroundService2.N1;
            C7562s71 c7562s71 = new C7562s71(this.U, null);
            C7830t71 c7830t71 = new C7830t71(this.U, null);
            C8098u71 c8098u71 = new C8098u71(this.U, 0);
            Context applicationContext3 = applicationContext2.getApplicationContext();
            mayaForegroundService.M1 = new ZI(c3639dU, c2240Vn2, c4410gM, s12, c7562s71, c7830t71, new E0(applicationContext3, 12), LJ.b.k(applicationContext3), c8098u71);
        }
        C3302cC2 c3302cC2 = C3302cC2.a;
        if (!C3302cC2.a()) {
            try {
                WM0 wm0V = WM0.w.v(this.U.getApplicationContext());
                this.T = c3064bK;
                this.S = 2;
                objN = wm0V.n(this);
                if (objN == xu) {
                    return xu;
                }
                c3064bK2 = c3064bK;
                ((Boolean) objN).getClass();
                c3064bK = c3064bK2;
            } catch (Throwable unused2) {
                c3064bK2 = c3064bK;
            }
        }
        jSONObjectG = this.U.u5.g(c3064bK, this.X, false);
        if (jSONObjectG.optBoolean("success")) {
            C7191qj1 c7191qj2 = C5468kJ.d;
            Context applicationContext4 = this.U.getApplicationContext();
            String str2 = this.V;
            strOptString = jSONObjectG.optString("message");
            if (AbstractC8011tn2.o(strOptString)) {
                strOptString = "Build shuru nahi ho paayi.";
            }
            c7191qj2.y(applicationContext4, str2, strOptString);
            this.U.x3();
        } else {
            this.U.c0 = this.V;
            File file2 = AbstractC3806e6.a;
            if (this.U.P != null) {
            }
            AbstractC3806e6.c("  CODE chat started a build on '" + this.V + "' (live session: " + (this.U.P != null) + ")");
        }
        return ug2;
    }
}
