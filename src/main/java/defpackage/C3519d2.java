package defpackage;

import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3519d2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C5124j2 V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3519d2(C5124j2 c5124j2, InterfaceC4174fU interfaceC4174fU, String str, String str2, String str3) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = str2;
        this.V = c5124j2;
        this.W = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3519d2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3519d2 c3519d2 = new C3519d2(this.V, interfaceC4174fU, this.T, this.U, this.W);
        c3519d2.S = obj;
        return c3519d2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0074  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object nu1;
        int i = 0;
        Object obj2 = UG2.a;
        Gg3.i(obj);
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(this.T).toString(), '/');
        String str = this.U;
        if (AbstractC8011tn2.o(str)) {
            return new OU1(new NU1(new PN0(6)));
        }
        String str2 = C5124j2.h;
        String strV1 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(strV0).toString(), '/');
        if (strV1.length() == 0) {
            i = 10;
        } else {
            String strV2 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(str2).toString(), '/');
            String strF = Eh3.f(strV1);
            if (strF.length() == 0) {
                i = 11;
            } else {
                String strF2 = Eh3.f(strV2);
                if (strF.equals("https") || (strF.equals(strF2) && strF.equals("http"))) {
                    String strB = Eh3.b(strV1);
                    if (strB.length() == 0) {
                        i = 11;
                    } else if (!strB.equals(Eh3.b(strV2)) || !Eh3.d(strV1).equals(Eh3.d(strV2)) || !AbstractC2894ag3.b(Eh3.c(strV1), Eh3.c(strV2))) {
                        i = 13;
                    }
                } else {
                    i = 12;
                }
            }
        }
        if (i != 0) {
            return new OU1(new NU1(new PN0(i)));
        }
        JSONObject jSONObjectQ = AbstractC0094Ax.q("code", str, "platform", "android");
        C5124j2 c5124j2 = this.V;
        c5124j2.getClass();
        jSONObjectQ.put("device_name", Build.MANUFACTURER + " " + Build.MODEL);
        String string = Settings.Secure.getString(c5124j2.a.getContentResolver(), "android_id");
        if (string == null) {
            string = "unknown";
        }
        jSONObjectQ.put("device_id", string);
        String str3 = this.W;
        if (str3 != null && !AbstractC8011tn2.o(str3)) {
            jSONObjectQ.put("license_key", str3);
        }
        C5911ly1 c5911ly1L = c5124j2.l("/auth/redeem-link-token", null, strV0, jSONObjectQ);
        int iIntValue = ((Number) c5911ly1L.O).intValue();
        JSONObject jSONObject = (JSONObject) c5911ly1L.P;
        if (jSONObject == null) {
            return new OU1(C5124j2.f(iIntValue, true));
        }
        try {
            String string2 = jSONObject.getString("access");
            long j = jSONObject.getJSONObject("device").getLong("id");
            SharedPreferences.Editor editorEdit = c5124j2.h().edit();
            editorEdit.putString("access", string2);
            String strOptString = jSONObject.optString("refresh");
            String str4 = AbstractC8011tn2.o(strOptString) ^ true ? strOptString : null;
            if (str4 != null) {
                editorEdit.putString("refresh", str4);
            }
            editorEdit.putLong("device_row_id", j);
            editorEdit.putString("base_url", strV0);
            editorEdit.apply();
            nu1 = obj2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (!(!(nu1 instanceof NU1))) {
            return new OU1(new NU1(new PN0(7)));
        }
        try {
            InterfaceC0035Ai0 interfaceC0035Ai0 = c5124j2.e;
            if (interfaceC0035Ai0 != null) {
                interfaceC0035Ai0.a();
            }
        } catch (Throwable unused) {
        }
        return new OU1(obj2);
    }
}
