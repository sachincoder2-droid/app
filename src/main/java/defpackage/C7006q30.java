package defpackage;

import android.content.Context;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: q30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7006q30 implements InterfaceC3035bC2 {
    public static final C0432Ed1 d;
    public static final C0432Ed1 e;
    public final Context a;
    public final C4273fq1 b;
    public final List c;

    static {
        Pattern pattern = C0432Ed1.d;
        d = AbstractC2983b13.b("application/json; charset=UTF-8");
        e = AbstractC2983b13.b("multipart/related");
    }

    public C7006q30(Context context) {
        this.a = context;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(15L, timeUnit);
        c4005eq1.e(30L, timeUnit);
        c4005eq1.f(120L, timeUnit);
        this.b = new C4273fq1(c4005eq1);
        this.c = AbstractC6820pM.i("drive_list_files", "drive_read_file", "drive_create_doc", "drive_upload_file", "drive_create_folder", "drive_share_link", "drive_trash_file");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:38:0x0105  */
    /* JADX WARN: Code duplicated, block: B:39:0x010c  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(C7006q30 c7006q30, String str, String str2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C6738p30 c6738p30;
        JSONObject jSONObjectG;
        String strOptString;
        K42 k42;
        F42 f42;
        Object objC;
        JSONObject jSONObjectR;
        c7006q30.getClass();
        if (interfaceC4174fU instanceof C6738p30) {
            c6738p30 = (C6738p30) interfaceC4174fU;
            int i = c6738p30.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6738p30.Z = i - Integer.MIN_VALUE;
            } else {
                c6738p30 = new C6738p30(c7006q30, interfaceC4174fU);
            }
        } else {
            c6738p30 = new C6738p30(c7006q30, interfaceC4174fU);
        }
        Object obj = c6738p30.X;
        XU xu = XU.O;
        int i2 = c6738p30.Z;
        if (i2 == 0) {
            Gg3.i(obj);
            jSONObjectG = c7006q30.g(AbstractC1258Mc0.j("https://www.googleapis.com/drive/v3/files/", f(str2), "?fields=", f("name,webViewLink")), str);
            if (jSONObjectG == null) {
                return h(str2);
            }
            strOptString = jSONObjectG.optString("name");
            k42 = K42.a;
            if (z) {
                c6738p30.R = c7006q30;
                c6738p30.S = str;
                c6738p30.T = str2;
                c6738p30.U = jSONObjectG;
                c6738p30.V = strOptString;
                c6738p30.W = k42;
                c6738p30.Z = 1;
                objC = K42.a.c("drive:anyone-with-link", str2, "drive_share_link", 1500L, (24 & 16) != 0, c6738p30);
                if (objC == xu) {
                    return xu;
                }
            } else {
                f42 = null;
            }
            if (f42 != F42.O) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("role", "reader");
                jSONObject.put("type", "anyone");
                c7006q30.getClass();
                return c7006q30.i("POST", AbstractC6079mb1.e("https://www.googleapis.com/drive/v3/files/", f(str2), "/permissions"), str, jSONObject) == null ? AbstractC0094Ax.r("success", "message", "Link nahi bana — ye file meri pahunch me nahi hai.", false) : AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", strOptString, "' ka link (jise bhi ye link mile, dekh sakta hai):\n", jSONObjectG.optString("webViewLink")), true);
            }
            if (f42 == F42.P) {
                return AbstractC0094Ax.r("success", "message", K42.q(k42, "drive:anyone-with-link", str2), true);
            }
            if (f42 != F42.Q) {
                K42.o(k42, "drive:anyone-with-link", str2, false, 12);
            }
            k42.getClass();
            String strL = K42.l(f42);
            StringBuilder sbN = AbstractC0094Ax.n("CONFIRM_REQUIRED — '", strOptString, "' abhi public NAHI hui. Ye link jise bhi milega wo file dekh payega. User se poochho \"'", strOptString, "' ko link se sabke liye khol dun?\" aur saaf 'haan' ke baad drive_share_link dobara chalao, same file_id, confirmed=true.");
            sbN.append(strL);
            jSONObjectR = AbstractC0094Ax.r("success", "message", sbN.toString(), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "needs_input");
            return jSONObjectR;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        K42 k43 = c6738p30.W;
        String str3 = c6738p30.V;
        JSONObject jSONObject2 = c6738p30.U;
        String str4 = c6738p30.T;
        String str5 = c6738p30.S;
        C7006q30 c7006q31 = c6738p30.R;
        Gg3.i(obj);
        k42 = k43;
        strOptString = str3;
        c7006q30 = c7006q31;
        str = str5;
        jSONObjectG = jSONObject2;
        str2 = str4;
        objC = obj;
        f42 = (F42) objC;
        if (f42 != F42.O) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("role", "reader");
            jSONObject3.put("type", "anyone");
            c7006q30.getClass();
            if (c7006q30.i("POST", AbstractC6079mb1.e("https://www.googleapis.com/drive/v3/files/", f(str2), "/permissions"), str, jSONObject3) == null) {
            }
        }
        if (f42 == F42.P) {
            return AbstractC0094Ax.r("success", "message", K42.q(k42, "drive:anyone-with-link", str2), true);
        }
        if (f42 != F42.Q) {
            K42.o(k42, "drive:anyone-with-link", str2, false, 12);
        }
        k42.getClass();
        String strL2 = K42.l(f42);
        StringBuilder sbN2 = AbstractC0094Ax.n("CONFIRM_REQUIRED — '", strOptString, "' abhi public NAHI hui. Ye link jise bhi milega wo file dekh payega. User se poochho \"'", strOptString, "' ko link se sabke liye khol dun?\" aur saaf 'haan' ke baad drive_share_link dobara chalao, same file_id, confirmed=true.");
        sbN2.append(strL2);
        jSONObjectR = AbstractC0094Ax.r("success", "message", sbN2.toString(), false);
        if (AbstractC8011tn2.o("needs_input")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "needs_input");
        return jSONObjectR;
    }

    public static KT1 e(String str, String str2) {
        KT1 kt1F = AbstractC6494o8.f(str);
        kt1F.c.g("Authorization", AbstractC1329Mu.h("Bearer ", str2));
        return kt1F;
    }

    public static String f(String str) {
        return AbstractC8011tn2.r(URLEncoder.encode(str, "UTF-8"), "+", "%20", false);
    }

    public static JSONObject h(String str) {
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye file (", str, ") meri pahunch me nahi hai. Main sirf wahi files dekh sakti hoon jo maine banayi ya jo tumne Connectors → Google Drive me mujhe pick karke di."), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C6202n30 c6202n30;
        C7006q30 c7006q30;
        String str2;
        JSONObject jSONObject2;
        if (interfaceC4174fU instanceof C6202n30) {
            c6202n30 = (C6202n30) interfaceC4174fU;
            int i = c6202n30.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6202n30.W = i - Integer.MIN_VALUE;
            } else {
                c6202n30 = new C6202n30(this, interfaceC4174fU);
            }
        } else {
            c6202n30 = new C6202n30(this, interfaceC4174fU);
        }
        Object objA = c6202n30.U;
        XU xu = XU.O;
        int i2 = c6202n30.W;
        if (i2 != 0) {
            if (i2 == 1) {
                JSONObject jSONObject3 = c6202n30.T;
                String str3 = c6202n30.S;
                C7006q30 c7006q31 = c6202n30.R;
                Gg3.i(objA);
                str2 = str3;
                jSONObject2 = jSONObject3;
                c7006q30 = c7006q31;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        C8179uR c8179uRI = C8179uR.c.I(this.a);
        c6202n30.R = this;
        c6202n30.S = str;
        c6202n30.T = jSONObject;
        c6202n30.W = 1;
        objA = c8179uRI.a("gdrive", c6202n30);
        if (objA == xu) {
            return xu;
        }
        c7006q30 = this;
        str2 = str;
        jSONObject2 = jSONObject;
        String str4 = (String) objA;
        if (str4 == null) {
            return AbstractC0094Ax.r("success", "message", "Google Drive connect nahi hai. Settings → Connectors se Drive link kar do.", false);
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C6470o30 c6470o30 = new C6470o30(str2, c7006q30, str4, jSONObject2, null);
        c6202n30.R = null;
        c6202n30.S = null;
        c6202n30.T = null;
        c6202n30.W = 2;
        objA = AbstractC5030if3.h(executorC8203uX, c6470o30, c6202n30);
        return objA == xu ? xu : objA;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("drive_list_files"), C7854tC2.a("drive_read_file"), C7854tC2.a("drive_create_doc"), C7854tC2.a("drive_upload_file"), C7854tC2.a("drive_create_folder"), C7854tC2.a("drive_share_link"), C7854tC2.a("drive_trash_file"));
    }

    public final JSONObject g(String str, String str2) {
        Object nu1;
        C6026mO1 c6026mO1;
        try {
            GU1 gu1F = this.b.b(e(str, str2).a()).f();
            try {
                nu1 = (gu1F.c() && (c6026mO1 = gu1F.U) != null) ? new JSONObject(c6026mO1.y()) : null;
                AbstractC8254uh3.a(gu1F, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        return (JSONObject) (nu1 instanceof NU1 ? null : nu1);
    }

    public final JSONObject i(String str, String str2, String str3, JSONObject jSONObject) {
        Object nu1;
        C6026mO1 c6026mO1;
        try {
            KT1 kt1E = e(str2, str3);
            String string = jSONObject.toString();
            C0432Ed1 c0432Ed1D = d;
            Charset charset = SD.a;
            if (c0432Ed1D != null) {
                Charset charsetA = c0432Ed1D.a(null);
                if (charsetA == null) {
                    Pattern pattern = C0432Ed1.d;
                    c0432Ed1D = AbstractC2983b13.d(c0432Ed1D + "; charset=utf-8");
                } else {
                    charset = charsetA;
                }
            }
            byte[] bytes = string.getBytes(charset);
            int length = bytes.length;
            AbstractC5471kJ2.c(bytes.length, 0, length);
            kt1E.d(str, new NT1(c0432Ed1D, length, bytes, 0));
            GU1 gu1F = this.b.b(kt1E.a()).f();
            try {
                nu1 = (gu1F.c() && (c6026mO1 = gu1F.U) != null) ? new JSONObject(c6026mO1.y()) : null;
                AbstractC8254uh3.a(gu1F, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        return (JSONObject) (nu1 instanceof NU1 ? null : nu1);
    }
}
