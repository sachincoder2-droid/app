package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: hz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4844hz0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C2378Ww0 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4844hz0(String str, C2378Ww0 c2378Ww0, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c2378Ww0;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4844hz0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4844hz0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        AbstractC5506kS1 abstractC5506kS1E;
        AbstractC5506kS1 c5238jS1;
        Gg3.i(obj);
        C0432Ed1 c0432Ed1 = C8648wA0.a;
        String str = this.S;
        String str2 = (String) this.T.b.getValue();
        String str3 = this.U;
        String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (strD.length() == 0) {
            return new C3633dS1("no_relay");
        }
        Context context = MayaApplication.O;
        Context context2 = MayaApplication.O;
        if (context2 == null) {
            return new C3633dS1("no_context");
        }
        List list = AbstractC6310nS1.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("instruction", AbstractC6310nS1.b(str));
        jSONObject.put("image", str2);
        AbstractC8011tn2.o("image/jpeg");
        jSONObject.put("mime", "image/jpeg");
        List list2 = AbstractC6310nS1.a;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (AbstractC2894ag3.b(((C5911ly1) it.next()).O, "")) {
                    jSONObject.put("aspect", "");
                    break;
                }
            }
        }
        if (AbstractC6310nS1.c.e(str3)) {
            jSONObject.put("request_id", str3);
        }
        String string = jSONObject.toString();
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC8244uf3 abstractC8244uf3O = C8648wA0.o(context2, strD, "/v1/image/edit", string, (C4273fq1) C8648wA0.j.getValue());
        if (abstractC8244uf3O instanceof C6237nA0) {
            AbstractC6637of3 abstractC6637of3J = C8648wA0.j(((C6237nA0) abstractC8244uf3O).a);
            if (abstractC6637of3J instanceof C4095fA0) {
                c5238jS1 = new C4704hS1(((C4095fA0) abstractC6637of3J).a, 0);
            } else if (abstractC6637of3J.equals(C3827eA0.a)) {
                abstractC5506kS1E = new C3633dS1("no_lease");
            } else {
                if (!(abstractC6637of3J instanceof C4363gA0)) {
                    throw new C6288nN();
                }
                c5238jS1 = new C5238jS1(((C4363gA0) abstractC6637of3J).a, 0);
            }
            abstractC5506kS1E = c5238jS1;
        } else if (abstractC8244uf3O instanceof C5969mA0) {
            C5969mA0 c5969mA0 = (C5969mA0) abstractC8244uf3O;
            if (c5969mA0.b) {
                abstractC5506kS1E = new C2830aS1("reply too big");
            } else {
                c5238jS1 = new C5238jS1(c5969mA0.a, 0);
                abstractC5506kS1E = c5238jS1;
            }
        } else {
            if (!(abstractC8244uf3O instanceof C5701lA0)) {
                throw new C6288nN();
            }
            C5701lA0 c5701lA0 = (C5701lA0) abstractC8244uf3O;
            abstractC5506kS1E = AbstractC6310nS1.e(c5701lA0.a, new String(c5701lA0.b, SD.a));
        }
        File file = AbstractC3806e6.a;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        int length = ((str2.length() * 3) / 4) / 1024;
        AbstractC3806e6.c("RELAY image_edit ms=" + jCurrentTimeMillis2 + " kb=" + length + " rid=" + ((str3.length() == 0 ? 1 : 0) ^ 1) + " " + C8648wA0.i(abstractC5506kS1E));
        return abstractC5506kS1E;
    }
}
