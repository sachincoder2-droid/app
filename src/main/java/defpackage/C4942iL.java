package defpackage;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: iL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4942iL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ ML T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4942iL(ML ml, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ml;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4942iL) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4942iL(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ML ml = this.T;
            C4410gM c4410gM = ml.e;
            JSONObject jSONObject = this.U;
            C3064bK c3064bKE = c4410gM.e(ml.p(jSONObject, true));
            if (c3064bKE != null) {
                StringBuilder sb = new StringBuilder("'");
                sb.append(c3064bKE.b);
                sb.append("' — banaya ");
                sb.append(ML.f(c3064bKE.f));
                sb.append('\n');
                String str = c3064bKE.c;
                if (!AbstractC8011tn2.o(str)) {
                    sb.append("Kyun: ");
                    sb.append(AbstractC5868ln2.p0(300, str));
                    sb.append('\n');
                }
                List<C2796aK> list = c3064bKE.l;
                if (list.isEmpty()) {
                    sb.append("Abhi tak koi change nahi hua.\n");
                } else {
                    sb.append("Kaam ka hisaab:\n");
                    for (C2796aK c2796aK : list) {
                        sb.append("- ");
                        sb.append(ML.f(c2796aK.a));
                        sb.append(": ");
                        sb.append(AbstractC5868ln2.p0(120, c2796aK.b));
                        sb.append(" → ");
                        sb.append(c2796aK.d ? "" : "(poora nahi hua) ");
                        sb.append(AbstractC5868ln2.p0(160, c2796aK.c));
                        String str2 = c2796aK.g;
                        if (!AbstractC8011tn2.o(str2)) {
                            sb.append(" [");
                            sb.append(AbstractC5868ln2.p0(80, str2));
                            sb.append("]");
                        }
                        sb.append('\n');
                    }
                }
                List<ZJ> list2 = c3064bKE.m;
                if (!list2.isEmpty()) {
                    sb.append("User ne kaha:\n");
                    for (ZJ zj : list2) {
                        sb.append("- ");
                        sb.append(ML.f(zj.a));
                        sb.append(": ");
                        sb.append(zj.b ? "pasand aaya" : "pasand nahi aaya");
                        String str3 = zj.c;
                        if (!AbstractC8011tn2.o(str3)) {
                            sb.append(" — ");
                            sb.append(AbstractC5868ln2.p0(140, str3));
                        }
                        sb.append('\n');
                    }
                }
                String str4 = c3064bKE.i;
                if (!AbstractC8011tn2.o(str4)) {
                    sb.append("GitHub: ");
                    sb.append(str4);
                    sb.append('\n');
                }
                String str5 = c3064bKE.k;
                if (!AbstractC8011tn2.o(str5)) {
                    sb.append("Online: ");
                    sb.append(str5);
                    sb.append('\n');
                }
                return AbstractC0094Ax.r("success", "message", sb.toString(), true);
            }
            String strP = ml.p(jSONObject, true);
            this.S = 1;
            obj = ml.n(strP, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
