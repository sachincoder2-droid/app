package defpackage;

import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Un2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2136Un2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0265Cn2 S;
    public String T;
    public String U;
    public List V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C2240Vn2 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ List b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2136Un2(C2240Vn2 c2240Vn2, String str, String str2, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = c2240Vn2;
        this.Z = str;
        this.a0 = str2;
        this.b0 = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2136Un2) r((InterfaceC4174fU) obj2, (C0265Cn2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2136Un2 c2136Un2 = new C2136Un2(this.Y, this.Z, this.a0, this.b0, interfaceC4174fU);
        c2136Un2.X = obj;
        return c2136Un2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object obj2;
        List<String> list;
        String str;
        String str2;
        C2240Vn2 c2240Vn2;
        C0265Cn2 c0265Cn2;
        String strB;
        XU xu = XU.O;
        int i = this.W;
        if (i == 0) {
            Gg3.i(obj);
            C0265Cn2 c0265Cn3 = (C0265Cn2) this.X;
            C2240Vn2 c2240Vn3 = this.Y;
            String str3 = this.Z;
            String str4 = this.a0;
            List list2 = this.b0;
            this.X = c2240Vn3;
            this.S = c0265Cn3;
            this.T = str3;
            this.U = str4;
            this.V = list2;
            this.W = 1;
            QE1 qe1 = (QE1) this.P.N(QE1.Q);
            obj2 = qe1 != null ? qe1.P : null;
            if (obj2 == xu) {
                return xu;
            }
            list = list2;
            str = str3;
            str2 = str4;
            c2240Vn2 = c2240Vn3;
            c0265Cn2 = c0265Cn3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = this.V;
            str2 = this.U;
            String str5 = this.T;
            C0265Cn2 c0265Cn4 = this.S;
            C2240Vn2 c2240Vn4 = (C2240Vn2) this.X;
            Gg3.i(obj);
            c2240Vn2 = c2240Vn4;
            c0265Cn2 = c0265Cn4;
            str = str5;
            obj2 = obj;
        }
        String str6 = (String) obj2;
        HashMap map = C2240Vn2.d;
        String strH = c2240Vn2.h(c0265Cn2);
        if (c0265Cn2.c()) {
            KE1 ke1 = new KE1(0, str6, null, 61);
            JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("type", "text").put("text", str2));
            for (String str7 : list) {
                jSONArrayPut.put(AbstractC0094Ax.p("type", "image_url").put("image_url", new JSONObject().put("url", "data:image/jpeg;base64," + str7)));
            }
            return new C0681Gn2(ke1.b(new JSONArray().put(new JSONObject().put("role", "system").put("content", str)).put(new JSONObject().put("role", "user").put("content", jSONArrayPut))), ke1.g);
        }
        int i2 = 0;
        if (c0265Cn2.b()) {
            C7461rk0 c7461rk0 = new C7461rk0(strH, C2240Vn2.j(c2240Vn2, c0265Cn2), 0, false, false, 60);
            boolean z = c7461rk0.c;
            return new C0681Gn2(c7461rk0.b(c7461rk0.a(str, str2, list, z), AbstractC8755wa3.a(str, list.size(), str2), z ? c7461rk0.a(str, str2, list, false) : null), c7461rk0.h, c7461rk0.i, c7461rk0.j, c7461rk0.k, c7461rk0.l);
        }
        if (c0265Cn2.a()) {
            C2197Vd c2197Vd = new C2197Vd(i2, 12, strH, c0265Cn2.e);
            JSONArray jSONArray = new JSONArray();
            for (String str8 : list) {
                JSONObject jSONObjectJ = AbstractC6079mb1.j("type", "image");
                JSONObject jSONObjectQ = AbstractC0094Ax.q("type", "base64", "media_type", "image/jpeg");
                jSONObjectQ.put("data", str8);
                jSONObjectJ.put("source", jSONObjectQ);
                jSONArray.put(jSONObjectJ);
            }
            jSONArray.put(new JSONObject().put("type", "text").put("text", str2));
            return new C0681Gn2(c2197Vd.c(str, jSONArray, c2197Vd.c), c2197Vd.e);
        }
        C1394Nk0 c1394Nk0 = new C1394Nk0(strH, c0265Cn2.c, c0265Cn2.e, c0265Cn2.b, (Integer) null, 48);
        if (c1394Nk0.i()) {
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(new JSONObject().put("type", "text").put("text", str2));
            for (String str9 : list) {
                JSONObject jSONObjectJ2 = AbstractC6079mb1.j("type", "image_url");
                jSONObjectJ2.put("image_url", new JSONObject().put("url", "data:image/jpeg;base64," + str9));
                jSONArray2.put(jSONObjectJ2);
            }
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.put(c1394Nk0.j(str));
            jSONArray3.put(new JSONObject().put("role", "user").put("content", jSONArray2));
            strB = AbstractC6565oP0.b(c1394Nk0, jSONArray3);
        } else {
            strB = null;
        }
        return new C0681Gn2(strB, c1394Nk0.a);
    }
}
