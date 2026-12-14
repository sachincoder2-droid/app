package defpackage;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ZG1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C4513gj1 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZG1(int i, C4513gj1 c4513gj1, String str, String str2, String str3, String str4, boolean z) {
        super(1);
        this.P = str;
        this.Q = i;
        this.R = str2;
        this.S = str3;
        this.T = z;
        this.U = c4513gj1;
        this.V = str4;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws JSONException {
        JSONObject jSONObject;
        Object obj2;
        int iIntValue = ((Number) obj).intValue();
        List list = KH1.a;
        C5911ly1 c5911ly1 = new C5911ly1("room", this.P);
        C5911ly1 c5911ly2 = new C5911ly1("seq", Integer.valueOf(this.Q));
        C5911ly1 c5911ly3 = new C5911ly1("move", KH1.j(this.R));
        C5911ly1 c5911ly4 = new C5911ly1("hash", this.S);
        Object objJ = null;
        C5911ly1 c5911ly5 = new C5911ly1("by_maya", this.T ? Boolean.TRUE : null);
        C4513gj1 c4513gj1 = this.U;
        if (c4513gj1 != null) {
            JSONObject jSONObject2 = new JSONObject();
            String str = c4513gj1.a;
            if (str == null) {
                obj2 = JSONObject.NULL;
            } else {
                Integer numJ = AbstractC7743sn2.j(10, str);
                obj2 = str;
                if (numJ != null) {
                    obj2 = numJ;
                }
            }
            jSONObject2.put("winner", obj2);
            jSONObject2.put("reason", c4513gj1.b);
            jSONObject = jSONObject2;
        } else {
            jSONObject = null;
        }
        C5911ly1 c5911ly6 = new C5911ly1("end", jSONObject);
        String str2 = this.V;
        if (str2 != null && (objJ = AbstractC7743sn2.j(10, str2)) == null) {
            objJ = str2;
        }
        return KH1.p("room.move", iIntValue, c5911ly1, c5911ly2, c5911ly3, c5911ly4, c5911ly5, c5911ly6, new C5911ly1("turn", objJ));
    }
}
