package defpackage;

import android.content.Context;
import android.provider.Settings;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: tb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7955tb2 {
    public final Context a;
    public final S72 b;

    public C7955tb2(Context context) {
        this.a = context;
        this.b = S72.g.d(context);
    }

    public static Object b(C7955tb2 c7955tb2, String str, String str2, String str3, AbstractC4710hU abstractC4710hU, int i) {
        String str4 = (i & 4) != 0 ? "" : str3;
        c7955tb2.getClass();
        return c7955tb2.a("data", 25000L, new LM(str, 0, str2, str4, ""), abstractC4710hU);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, long j, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C7152qb2 c7152qb2;
        C7955tb2 c7955tb2;
        AbstractC2093Ud abstractC2093Ud;
        if (interfaceC4174fU instanceof C7152qb2) {
            c7152qb2 = (C7152qb2) interfaceC4174fU;
            int i = c7152qb2.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7152qb2.X = i - Integer.MIN_VALUE;
            } else {
                c7152qb2 = new C7152qb2(this, interfaceC4174fU);
            }
        } else {
            c7152qb2 = new C7152qb2(this, interfaceC4174fU);
        }
        C7152qb2 c7152qb3 = c7152qb2;
        Object objJ = c7152qb3.V;
        XU xu = XU.O;
        int i2 = c7152qb3.X;
        if (i2 != 0) {
            if (i2 == 1) {
                j = c7152qb3.U;
                interfaceC0139Bi0 = c7152qb3.T;
                str = c7152qb3.S;
                c7955tb2 = c7152qb3.R;
                Gg3.i(objJ);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objJ);
            }
            abstractC2093Ud = (AbstractC2093Ud) objJ;
            if (abstractC2093Ud instanceof C1781Rd) {
                return new C6080mb2(((C1781Rd) abstractC2093Ud).a);
            }
            if (abstractC2093Ud instanceof C1885Sd) {
                return new C6348nb2(((C1885Sd) abstractC2093Ud).a);
            }
            if (abstractC2093Ud instanceof C1989Td) {
                return new C6616ob2(((C1989Td) abstractC2093Ud).a == 2);
            }
            throw new C6288nN();
        }
        Gg3.i(objJ);
        c7152qb3.R = this;
        c7152qb3.S = str;
        c7152qb3.T = interfaceC0139Bi0;
        c7152qb3.U = j;
        c7152qb3.X = 1;
        objJ = this.b.j(c7152qb3);
        if (objJ == xu) {
            return xu;
        }
        c7955tb2 = this;
        long j2 = j;
        String str2 = (String) objJ;
        if (str2.length() == 0) {
            return C5812lb2.a;
        }
        JSONObject jSONObjectJ = AbstractC6079mb1.j("license_key", str2);
        String string = Settings.Secure.getString(c7955tb2.a.getContentResolver(), "android_id");
        if (string == null) {
            string = "unknown";
        }
        jSONObjectJ.put("device_id", string);
        jSONObjectJ.put("action", str);
        interfaceC0139Bi0.k(jSONObjectJ);
        C4273fq1 c4273fq1 = C9558za2.a;
        String string2 = Settings.Secure.getString(c7955tb2.a.getContentResolver(), "android_id");
        String str3 = string2 == null ? "unknown" : string2;
        c7152qb3.R = null;
        c7152qb3.S = null;
        c7152qb3.T = null;
        c7152qb3.X = 2;
        objJ = C9558za2.d("/api/android/sites", jSONObjectJ, str3, j2, c7152qb3, 120);
        if (objJ == xu) {
            return xu;
        }
        abstractC2093Ud = (AbstractC2093Ud) objJ;
        if (abstractC2093Ud instanceof C1781Rd) {
            return new C6080mb2(((C1781Rd) abstractC2093Ud).a);
        }
        if (abstractC2093Ud instanceof C1885Sd) {
            return new C6348nb2(((C1885Sd) abstractC2093Ud).a);
        }
        if (abstractC2093Ud instanceof C1989Td) {
            return new C6616ob2(((C1989Td) abstractC2093Ud).a == 2);
        }
        throw new C6288nN();
    }
}
