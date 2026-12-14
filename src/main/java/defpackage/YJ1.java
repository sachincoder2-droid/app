package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.Surface;
import androidx.security.crypto.MasterKey;
import androidx.work.impl.WorkDatabase;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class YJ1 implements A50, InterfaceC1906Si0, KM1, InterfaceC3122bY1 {
    public static final YJ1 R;
    public final /* synthetic */ int O;
    public Object P;
    public Object Q;

    static {
        Object obj = null;
        R = new YJ1(1, obj, obj);
    }

    public /* synthetic */ YJ1(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    public static YJ1 g(YJ1 yj1, AbstractC0472En1 abstractC0472En1, GA2 ga2, int i) {
        InterfaceC7876tI0 interfaceC7876tI0 = abstractC0472En1;
        if ((i & 1) != 0) {
            interfaceC7876tI0 = (InterfaceC7876tI0) yj1.P;
        }
        if ((i & 2) != 0) {
            ga2 = (GA2) yj1.Q;
        }
        yj1.getClass();
        return new YJ1(1, interfaceC7876tI0, ga2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static void i(HI0 hi0) {
        OI0 oi0 = hi0.l0;
        int i = 0;
        if (oi0.c == 5 && !oi0.e && !oi0.d && !hi0.u0 && hi0.F()) {
            AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) hi0.k0.f;
            if ((abstractC2902ai1.R & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                while (abstractC2902ai1 != null) {
                    if ((abstractC2902ai1.Q & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                        ?? B = abstractC2902ai1;
                        ?? c8266uk1 = 0;
                        while (B != 0) {
                            if (B instanceof InterfaceC7202qm0) {
                                InterfaceC7202qm0 interfaceC7202qm0 = (InterfaceC7202qm0) B;
                                interfaceC7202qm0.v(S03.f(interfaceC7202qm0, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE));
                            } else if ((B.Q & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 && (B instanceof AbstractC5260jY)) {
                                AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) B).c0;
                                int i2 = 0;
                                B = B;
                                c8266uk1 = c8266uk1;
                                while (abstractC2902ai2 != null) {
                                    if ((abstractC2902ai2.Q & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                                        i2++;
                                        c8266uk1 = c8266uk1;
                                        if (i2 == 1) {
                                            B = abstractC2902ai2;
                                        } else {
                                            if (c8266uk1 == 0) {
                                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (B != 0) {
                                                c8266uk1.c(B);
                                                B = 0;
                                            }
                                            c8266uk1.c(abstractC2902ai2);
                                        }
                                    }
                                    abstractC2902ai2 = abstractC2902ai2.T;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                }
                                if (i2 == 1) {
                                }
                            }
                            B = S03.b(c8266uk1);
                        }
                    }
                    if ((abstractC2902ai1.R & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) == 0) {
                        break;
                    } else {
                        abstractC2902ai1 = abstractC2902ai1.T;
                    }
                }
            }
        }
        hi0.t0 = false;
        C8266uk1 c8266uk1V = hi0.v();
        int i3 = c8266uk1V.Q;
        if (i3 > 0) {
            Object[] objArr = c8266uk1V.O;
            do {
                i((HI0) objArr[i]);
                i++;
            } while (i < i3);
        }
    }

    @Override // defpackage.A50
    public Object a() {
        return (QH2) this.P;
    }

    @Override // defpackage.A50
    public boolean b(CharSequence charSequence, int i, int i2, C4389gG2 c4389gG2) {
        if ((c4389gG2.c & 4) > 0) {
            return true;
        }
        if (((QH2) this.P) == null) {
            this.P = new QH2(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((C0675Gm0) this.Q).getClass();
        ((QH2) this.P).setSpan(new C4657hG2(c4389gG2), i, i2, 33);
        return true;
    }

    @Override // defpackage.InterfaceC3122bY1
    public Object c(GX1 gx1, Object obj) {
        return ((InterfaceC0555Fi0) this.P).j(gx1, obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006e -> B:22:0x0071). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0070
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object d(java.lang.String r12, java.lang.String r13, defpackage.InterfaceC4174fU r14) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.YJ1.d(java.lang.String, java.lang.String, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC1906Si0
    public void e(Object obj) {
        C8360v60 c8360v60;
        switch (this.O) {
            case 8:
                C3229bx c3229bx = (C3229bx) this.P;
                try {
                    c3229bx.b(((InterfaceC1075Ki0) this.Q).apply(obj));
                } catch (Throwable th) {
                    c3229bx.c(th);
                    return;
                }
                break;
            case TYPE_SFIXED32_VALUE:
                InterfaceC3807e60 interfaceC3807e60 = (InterfaceC3807e60) obj;
                Objects.toString(interfaceC3807e60);
                if (interfaceC3807e60 != null) {
                    VO1 vo1 = (VO1) this.Q;
                    ScheduledFuture scheduledFuture = vo1.T;
                    if (scheduledFuture != null && scheduledFuture.cancel(false) && (c8360v60 = vo1.B) != null && c8360v60 == interfaceC3807e60) {
                        VO1.q(c8360v60);
                    }
                    vo1.W = (C5207jK2) this.P;
                    vo1.y(null);
                    vo1.t(vo1.n());
                    break;
                }
                break;
            default:
                ((InterfaceC7379rS) this.P).a(new C0154Bm(0, (Surface) this.Q));
                break;
        }
    }

    public synchronized C3570dC2 f(ArrayList arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        try {
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            i = 0;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str.length() != 0) {
                    String str2 = (String) ((LinkedHashMap) this.P).remove(str);
                    if (str2 != null) {
                        if (str2.length() == 0) {
                            str2 = "?";
                        }
                        arrayList2.add(str2);
                        arrayList3.add(str);
                    } else {
                        i++;
                    }
                    ((LinkedHashSet) this.Q).add(str);
                }
            }
            if (((LinkedHashSet) this.Q).size() > 256) {
                int size = ((LinkedHashSet) this.Q).size() - MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                Iterator it2 = ((LinkedHashSet) this.Q).iterator();
                for (int i2 = 0; i2 < size; i2++) {
                    if (it2.hasNext()) {
                        it2.next();
                        it2.remove();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return new C3570dC2(arrayList2, i, arrayList3);
    }

    @Override // defpackage.KM1
    public Object get() {
        return new C2207Vf1((Context) ((KM1) this.P).get(), (C6856pV) ((KM1) this.Q).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v26 */
    public Object h(String str, Map map, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8958xK2 c8958xK2;
        String str2;
        C8958xK2 c8958xK3;
        Object nu1;
        Object nu2;
        String strConcat;
        Object nu3;
        String strOptString;
        int i;
        Map map2;
        String str3;
        ?? r7;
        YJ1 yj1;
        Throwable th;
        String strY;
        if (interfaceC4174fU instanceof C8958xK2) {
            c8958xK2 = (C8958xK2) interfaceC4174fU;
            int i2 = c8958xK2.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8958xK2.Z = i2 - Integer.MIN_VALUE;
            } else {
                c8958xK2 = new C8958xK2(this, interfaceC4174fU);
            }
        } else {
            c8958xK2 = new C8958xK2(this, interfaceC4174fU);
        }
        Object obj = c8958xK2.X;
        XU xu = XU.O;
        int i3 = c8958xK2.Z;
        String strP0 = "";
        if (i3 == 0) {
            Gg3.i(obj);
            String str4 = (String) this.P;
            String string = str4 != null ? AbstractC5868ln2.s0(str4).toString() : null;
            str2 = string == null ? "" : string;
            if (str2.length() == 0) {
                return C8154uK2.a;
            }
            if (map.isEmpty()) {
                return new C7618sK2("project khaali hai - deploy karne ko kuch nahi");
            }
            String strG = XJ.g(str);
            if (strG.length() == 0) {
                strG = "maya-site";
            }
            ?? Q = AbstractC0094Ax.q("name", strG, "target", "production");
            JSONObject jSONObject = new JSONObject();
            Object obj2 = JSONObject.NULL;
            jSONObject.put("framework", obj2);
            jSONObject.put("buildCommand", obj2);
            jSONObject.put("installCommand", obj2);
            jSONObject.put("outputDirectory", obj2);
            Q.put("projectSettings", jSONObject);
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry : map.entrySet()) {
                JSONObject jSONObjectQ = AbstractC0094Ax.q("file", (String) entry.getKey(), "data", (String) entry.getValue());
                jSONObjectQ.put("encoding", "utf-8");
                jSONArray.put(jSONObjectQ);
            }
            Q.put("files", jSONArray);
            String string2 = Q.toString();
            try {
                KT1 kt1 = new KT1();
                kt1.f("https://api.vercel.com/v13/deployments");
                kt1.c.g("Authorization", "Bearer " + str2);
                kt1.c.g("Content-Type", "application/json");
                Pattern pattern = C0432Ed1.d;
                C0432Ed1 c0432Ed1B = AbstractC2983b13.b("application/json");
                Charset charset = SD.a;
                Charset charsetA = c0432Ed1B.a(null);
                if (charsetA == null) {
                    c0432Ed1B = AbstractC2983b13.d(c0432Ed1B + "; charset=utf-8");
                } else {
                    charset = charsetA;
                }
                byte[] bytes = string2.getBytes(charset);
                int length = bytes.length;
                c8958xK3 = c8958xK2;
                try {
                    try {
                        AbstractC5471kJ2.c(bytes.length, 0, length);
                        kt1.d("POST", new NT1(c0432Ed1B, length, bytes, 0));
                        GU1 gu1F = ((C4273fq1) ((C3208br2) this.Q).getValue()).b(kt1.a()).f();
                        try {
                            Integer numValueOf = Integer.valueOf(gu1F.R);
                            C6026mO1 c6026mO1 = gu1F.U;
                            if (c6026mO1 != null) {
                                try {
                                    strY = c6026mO1.y();
                                } catch (Throwable th2) {
                                    th = th2;
                                    c8958xK2 = null;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        AbstractC8254uh3.a(gu1F, th);
                                        throw th3;
                                    }
                                }
                            } else {
                                strY = null;
                            }
                            if (strY == null) {
                                strY = "";
                            }
                            nu1 = new C5911ly1(numValueOf, strY);
                            c8958xK2 = null;
                            AbstractC8254uh3.a(gu1F, null);
                        } catch (Throwable th4) {
                            c8958xK2 = null;
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        nu1 = new NU1(th);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    c8958xK2 = null;
                    nu1 = new NU1(th);
                }
            } catch (Throwable th7) {
                th = th7;
                c8958xK3 = c8958xK2;
                c8958xK2 = null;
            }
            if (nu1 instanceof NU1) {
                nu1 = c8958xK2;
            }
            C5911ly1 c5911ly1 = (C5911ly1) nu1;
            if (c5911ly1 == null) {
                return new C7618sK2("Vercel tak pahunch nahi paayi - internet check karo");
            }
            Object obj3 = c5911ly1.O;
            Number number = (Number) obj3;
            int iIntValue = number.intValue();
            Object obj4 = c5911ly1.P;
            if (200 > iIntValue || iIntValue >= 300) {
                String str5 = (String) obj4;
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str5).optJSONObject("error");
                    nu2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : c8958xK2;
                } catch (Throwable th8) {
                    nu2 = new NU1(th8);
                }
                if (nu2 instanceof NU1) {
                    nu2 = c8958xK2;
                }
                String str6 = (String) nu2;
                strP0 = str6 != null ? str6 : "";
                if (AbstractC8011tn2.o(strP0)) {
                    strP0 = AbstractC5868ln2.p0(200, str5);
                }
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("  VERCEL deploy HTTP " + obj3 + ": " + AbstractC5868ln2.p0(200, str5));
                switch (number.intValue()) {
                    case 401:
                    case 403:
                        strConcat = "Vercel token kaam nahi kar raha - Settings > Connectors me naya paste karo";
                        break;
                    case 402:
                        strConcat = "Vercel ne plan limit bata di: ".concat(strP0);
                        break;
                    default:
                        strConcat = "Vercel ne mana kiya (HTTP " + obj3 + "): " + strP0;
                        break;
                }
                return new C7618sK2(strConcat);
            }
            try {
                nu3 = new JSONObject((String) obj4);
            } catch (Throwable th9) {
                nu3 = new NU1(th9);
            }
            if (nu3 instanceof NU1) {
                nu3 = c8958xK2;
            }
            JSONObject jSONObject2 = (JSONObject) nu3;
            if (jSONObject2 == null) {
                return new C7618sK2("Vercel ka jawab samajh nahi aaya");
            }
            strOptString = jSONObject2.optString("id");
            ?? OptString = jSONObject2.optString("url");
            if (AbstractC8011tn2.o(OptString)) {
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("alias");
                i = 0;
                OptString = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optString(0) : c8958xK2;
                if (OptString == 0) {
                    OptString = "";
                }
            } else {
                i = 0;
            }
            String strOptString2 = jSONObject2.optString("inspectorUrl");
            if (AbstractC8011tn2.o(OptString)) {
                return new C7618sK2("Vercel ne URL nahi diya");
            }
            File file2 = AbstractC3806e6.a;
            int size = map.size();
            StringBuilder sbN = AbstractC0094Ax.n("  VERCEL deploy accepted: ", OptString, " (id=", strOptString, ", ");
            sbN.append(size);
            sbN.append(" files)");
            AbstractC3806e6.c(sbN.toString());
            c8958xK3.R = this;
            map2 = map;
            c8958xK3.S = map2;
            c8958xK3.T = str2;
            c8958xK3.U = strOptString;
            c8958xK3.V = OptString;
            c8958xK3.W = strOptString2;
            c8958xK3.Z = 1;
            Object objD = d(strOptString, str2, c8958xK3);
            if (objD == xu) {
                return xu;
            }
            str3 = strOptString2;
            obj = objD;
            r7 = OptString;
            yj1 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = c8958xK2.W;
            String str7 = c8958xK2.V;
            strOptString = c8958xK2.U;
            str2 = c8958xK2.T;
            Map map3 = c8958xK2.S;
            YJ1 yj2 = c8958xK2.R;
            Gg3.i(obj);
            yj1 = yj2;
            c8958xK2 = null;
            map2 = map3;
            r7 = str7;
            i = 0;
        }
        String strH = AbstractC1329Mu.h("https://", r7);
        int iC = AbstractC0094Ax.C(AbstractC5297jf3.g((String) obj));
        if (iC == 0) {
            return new C7886tK2(strH, map2.size(), str3);
        }
        if (iC != 1) {
            if (iC == 2) {
                return new C7618sK2("Vercel ne ye deploy cancel kar diya, site live nahi hui. Aisa aksar tab hota hai jab isi project ka naya deploy shuru ho gaya ho. Dobara `deploy_website` bolo.");
            }
            if (iC == 3) {
                return new C7083qK2(strH, map2.size(), "Vercel ne files le li hain par build 30 second me poori nahi hui.");
            }
            if (iC == 4) {
                return new C7083qK2(strH, map2.size(), "Files Vercel tak chali gayi hain, par main uska status padh nahi paayi.");
            }
            throw new C6288nN();
        }
        yj1.getClass();
        if (!AbstractC8011tn2.o(strOptString)) {
            String strM = yj1.m("https://api.vercel.com/v2/deployments/" + strOptString + "/events?limit=200", str2);
            if (strM != null) {
                ArrayList arrayList = new ArrayList();
                try {
                    JSONArray jSONArray2 = new JSONArray(strM);
                    int length2 = jSONArray2.length();
                    while (i < length2) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArray2.optJSONObject(i);
                        if (jSONObjectOptJSONObject2 != null) {
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("payload");
                            ?? OptString2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("text") : c8958xK2;
                            if (OptString2 == 0) {
                                OptString2 = "";
                            }
                            if (!AbstractC8011tn2.o(OptString2)) {
                                arrayList.add(AbstractC5868ln2.s0(OptString2).toString());
                            }
                        }
                        i++;
                    }
                } catch (Throwable unused) {
                }
                strP0 = AbstractC6552oM.Q(AbstractC6552oM.m0(40, arrayList), "\n", null, null, null, 62);
            }
        }
        return new C7350rK2(strH, strP0);
    }

    public CameraCharacteristics j(String str) throws C4571gy {
        try {
            return ((CameraManager) this.P).getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw C4571gy.a(e);
        }
    }

    public Set k() {
        return Collections.emptySet();
    }

    public Long l(String str) {
        DW1 dw1G = DW1.g(1, "SELECT long_value FROM Preference where `key`=?");
        dw1G.q(1, str);
        WorkDatabase workDatabase = (WorkDatabase) this.P;
        workDatabase.b();
        Long lValueOf = null;
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            if (cursorN.moveToFirst() && !cursorN.isNull(0)) {
                lValueOf = Long.valueOf(cursorN.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorN.close();
            dw1G.m();
        }
    }

    public String m(String str, String str2) {
        Object nu1;
        try {
            KT1 kt1 = new KT1();
            kt1.f(str);
            kt1.c.g("Authorization", "Bearer " + str2);
            kt1.b();
            GU1 gu1F = ((C4273fq1) ((C3208br2) this.Q).getValue()).b(kt1.a()).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                nu1 = c6026mO1 != null ? c6026mO1.y() : null;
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
        return (String) (nu1 instanceof NU1 ? null : nu1);
    }

    public void n(XJ1 xj1) {
        WorkDatabase workDatabase = (WorkDatabase) this.P;
        workDatabase.b();
        workDatabase.c();
        try {
            ((MY) this.Q).g(xj1);
            workDatabase.p();
        } finally {
            workDatabase.k();
        }
    }

    public synchronized void o(String str, String str2) {
        if (str.length() > 0) {
            ((LinkedHashMap) this.P).put(str, str2);
        }
    }

    @Override // defpackage.InterfaceC1906Si0
    public void p(Throwable th) {
        switch (this.O) {
            case 8:
                ((C3229bx) this.P).c(th);
                break;
            case TYPE_SFIXED32_VALUE:
                Objects.toString(th);
                break;
            default:
                Re3.f("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof C0897Ip2);
                ((InterfaceC7379rS) this.P).a(new C0154Bm(1, (Surface) this.Q));
                break;
        }
    }

    public DR0 q(String str, String str2, XD0 xd0) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectP = AbstractC0094Ax.p("role", "system");
        C3816e8 c3816e8 = (C3816e8) this.Q;
        JSONArray jSONArrayPut = jSONArray.put(jSONObjectP.put("content", c3816e8.b("eyesAsk")));
        JSONObject jSONObjectP2 = AbstractC0094Ax.p("role", "user");
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObjectP3 = AbstractC0094Ax.p("type", "text");
        String string = AbstractC5868ln2.s0(str2).toString();
        if (string.length() == 0) {
            string = "-";
        }
        return AbstractC7832t73.c(X7.j((X7) this.P, jSONArrayPut.put(jSONObjectP2.put("content", jSONArray2.put(jSONObjectP3.put("text", c3816e8.a("eyesAsked", new C5911ly1("asked", string)))).put(AbstractC0094Ax.p("type", "image_url").put("image_url", new JSONObject().put("url", "data:image/jpeg;base64,".concat(str)))))), null, xd0, 700, false, null, C7872tH0.m0, 48));
    }

    public void r(C0235Cg0 c0235Cg0) {
        int i = c0235Cg0.b;
        Handler handler = (Handler) this.Q;
        C1563Pa1 c1563Pa1 = (C1563Pa1) this.P;
        if (i != 0) {
            handler.post(new RunnableC4299fx(c1563Pa1, i, 0));
        } else {
            handler.post(new RunnableC2218Vi0(2, c1563Pa1, c0235Cg0.a));
        }
    }

    public void s(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C4571gy {
        executor.getClass();
        stateCallback.getClass();
        try {
            ((CameraManager) this.P).openCamera(str, new C0514Ey(executor, stateCallback), ((C6985pz) this.Q).b);
        } catch (CameraAccessException e) {
            throw C4571gy.a(e);
        }
    }

    public void t(ExecutorC3804e52 executorC3804e52, C9656zx c9656zx) {
        C5645kz c5645kz;
        C6985pz c6985pz = (C6985pz) this.Q;
        synchronized (c6985pz.a) {
            try {
                c5645kz = (C5645kz) c6985pz.a.get(c9656zx);
                if (c5645kz == null) {
                    c5645kz = new C5645kz(executorC3804e52, c9656zx);
                    c6985pz.a.put(c9656zx, c5645kz);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((CameraManager) this.P).registerAvailabilityCallback(c5645kz, c6985pz.b);
    }

    public synchronized boolean u(String str) {
        return str.length() == 0 || !((LinkedHashSet) this.Q).contains(str);
    }

    public void v(C1504Ol2 c1504Ol2, AW2 aw2) {
        ((C6595oW2) this.Q).a(new RunnableC4166fS((C8693wL1) this.P, c1504Ol2, aw2, 2));
    }

    public void w(C1504Ol2 c1504Ol2, int i) {
        ((C6595oW2) this.Q).a(new RunnableC0053Am2((C8693wL1) this.P, c1504Ol2, false, i));
    }

    public void x(CameraManager.AvailabilityCallback availabilityCallback) {
        C5645kz c5645kz;
        if (availabilityCallback != null) {
            C6985pz c6985pz = (C6985pz) this.Q;
            synchronized (c6985pz.a) {
                c5645kz = (C5645kz) c6985pz.a.remove(availabilityCallback);
            }
        } else {
            c5645kz = null;
        }
        if (c5645kz != null) {
            synchronized (c5645kz.c) {
                c5645kz.d = true;
            }
        }
        ((CameraManager) this.P).unregisterAvailabilityCallback(c5645kz);
    }

    public YJ1(Context context) {
        this.O = 22;
        this.Q = new AtomicLong(-1L);
        this.P = new C3929eZ2(context, C3929eZ2.i, new C5904lw2("mlkit:vision"), C9345ym0.b);
    }

    public YJ1(int i) {
        this.O = i;
        switch (i) {
            case TYPE_SINT64_VALUE:
                this.P = new LinkedHashMap();
                this.Q = new LinkedHashSet();
                break;
            case 21:
                C0051Am0 c0051Am0 = C0051Am0.d;
                this.P = new SparseIntArray();
                this.Q = c0051Am0;
                break;
            default:
                this.P = new C8266uk1(new HI0[16]);
                break;
        }
    }

    public YJ1(WorkDatabase workDatabase) {
        this.O = 0;
        this.P = workDatabase;
        this.Q = new MY(workDatabase, 1);
    }

    public YJ1(Context context, C6985pz c6985pz) {
        this.O = 4;
        this.P = (CameraManager) context.getSystemService("camera");
        this.Q = c6985pz;
    }

    public YJ1(String str, int i) {
        this.O = i;
        switch (i) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.P = str;
                this.Q = new C3208br2(C8823wp2.s0);
                break;
            default:
                this.P = str;
                this.Q = "image/jpeg";
                break;
        }
    }

    public YJ1(C3229bx c3229bx) {
        this.O = 8;
        C2114Ui0 c2114Ui0 = Z03.a;
        this.P = c3229bx;
        this.Q = c2114Ui0;
    }

    public YJ1(ArrayList arrayList, ArrayList arrayList2) {
        this.O = 9;
        int size = arrayList.size();
        this.P = new int[size];
        this.Q = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.P)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.Q)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public YJ1(int i, int i2) {
        this.O = 9;
        this.P = new int[]{i, i2};
        this.Q = new float[]{0.0f, 1.0f};
    }

    public YJ1(int i, int i2, int i3) {
        this.O = 9;
        this.P = new int[]{i, i2, i3};
        this.Q = new float[]{0.0f, 0.5f, 1.0f};
    }

    public YJ1(VO1 vo1, C5207jK2 c5207jK2) {
        this.O = 15;
        this.Q = vo1;
        this.P = c5207jK2;
    }
}
