package defpackage;

import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class P42 {
    public static volatile N42 c;
    public static final P42 a = new P42();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final Set d = Collections.singleton("whatsapp_call");

    public static void a(JSONObject jSONObject, N42 n42) throws JSONException {
        long j;
        String str;
        int i;
        int i2;
        String str2;
        Object objE;
        if (n42.u0() > 0) {
            synchronized (n42) {
                i = n42.c0;
            }
            jSONObject.put("success", i != 3);
            jSONObject.put("already_done", true);
            synchronized (n42) {
                i2 = n42.c0;
            }
            String strC = c(n42.u0());
            int iC = AbstractC0094Ax.C(i2);
            if (iC != 0) {
                if (iC == 1) {
                    objE = AbstractC6079mb1.e("Ye kaam pehle hi HO CHUKA hai (", strC, " pe) - pichhli call ka jawab server ne beech me kaat diya tha, isliye tumhe pata nahi chala. Isliye dobara NAHI kiya, ek hi baar hua hai. User ko bas itna batao ki ho gaya. Agar unhone kuch naya ya alag kaha tha, to unse poochh lo - unke kehne pe hi dobara karna.");
                } else {
                    if (iC != 2) {
                        throw new C6288nN();
                    }
                    str2 = " pe shuru kiya tha, par pakka pata nahi ki poora hua ya nahi. Do baar na ho jaye isliye dobara NAHI kiya. 'Ho gaya' ya 'nahi hua' mat bolo: user ko sach batao ki pakka pata nahi, wo khud dekh lein; unke kehne pe hi dobara karna.";
                }
                jSONObject.put("message", objE);
                jSONObject.remove("_reason");
                jSONObject.put("_own_words", true);
                return;
            }
            str2 = " pe shuru kar diya tha (Send / call wala button dab chuka hai) aur wo abhi chal rahi hai. Isliye dobara NAHI kiya, warna do baar ho jata. User ko batao ki ho raha hai; dobara tabhi karna jab user saaf kahe.";
            objE = AbstractC6079mb1.e("Ye kaam pichhli call ne ", strC, str2);
            jSONObject.put("message", objE);
            jSONObject.remove("_reason");
            jSONObject.put("_own_words", true);
            return;
        }
        synchronized (n42) {
            j = n42.U;
        }
        if (j == 0) {
            return;
        }
        synchronized (n42) {
            str = n42.V;
        }
        if (AbstractC2894ag3.b(str, "server_cancel")) {
            if (n42.w0() == 3) {
                jSONObject.put("success", false);
                jSONObject.put("cancelled", true);
                jSONObject.put("message", "Ye kaam Send / call se PEHLE rok diya gaya (server ne ye call wapas le li thi), kuch bheja ya lagaya NAHI gaya. 'Ho gaya' mat bolna.");
                return;
            }
            return;
        }
        String strOptString = jSONObject.optString("message");
        int iC2 = AbstractC0094Ax.C(n42.w0());
        if (iC2 == 0 || iC2 == 1) {
            jSONObject.put("cancelled", false);
            if (!jSONObject.optBoolean("success")) {
                jSONObject.put("message", e(strOptString, "User ne rokne ko kaha tha; ye kaam waise bhi poora nahi hua (upar dekho). 'Maine rok diya' mat bolna, bas batao ki nahi hua."));
                return;
            } else {
                jSONObject.put("stop_too_late", true);
                jSONObject.put("message", e(strOptString, "User ne rokne ko kaha tha, par ye kaam beech me roka nahi ja saka aur POORA ho gaya. 'Rok diya' mat bolna: sach batao ki ho gaya."));
                return;
            }
        }
        if (iC2 == 2) {
            jSONObject.put("success", false);
            jSONObject.put("cancelled", true);
            jSONObject.put("message", "User ke kehne pe ROK diya: Send dabane se pehle hi ruk gaya, kuch bheja NAHI gaya. User ko seedha batao ki rok diya, nahi gaya. (Likha hua text app ke box me pada reh sakta hai.)");
        } else {
            if (iC2 != 3) {
                return;
            }
            String strC2 = c(n42.v0());
            jSONObject.put("cancelled", false);
            jSONObject.put("stop_too_late", true);
            jSONObject.put("sent_at", strC2);
            jSONObject.put("message", e(strOptString, "User ne rokne ko kaha tha, par Send " + strC2 + " pe pehle hi dab chuka tha, isliye ye ROKA NAHI ja saka. Upar wala nateeja hi sach hai. 'Rok diya' bilkul mat bolna: user ko sach batao."));
        }
    }

    public static M42 b(long j, String str, String str2) {
        M42 m42;
        N42 n42 = (N42) b.get(str);
        if (n42 == null) {
            return new M42(1, 30, (String) null, (String) null, (String) null);
        }
        synchronized (n42) {
            try {
                if (n42.U == 0) {
                    n42.U = j;
                    n42.V = str2;
                }
                long j2 = n42.T;
                if (j2 <= 0 || n42.W) {
                    int i = 2;
                    m42 = new M42(i, 4, n42.Q, n42.Z, n42.a0);
                } else {
                    m42 = new M42(3, j2, n42.Q, n42.Z, n42.a0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return m42;
    }

    public static String c(long j) {
        return NK.e(j, new SimpleDateFormat("HH:mm:ss", Locale.US));
    }

    public static void d(N42 n42, Boolean bool) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (n42) {
            try {
                if (n42.X == 0) {
                    n42.X = jCurrentTimeMillis;
                }
                n42.Y = bool;
            } catch (Throwable th) {
                throw th;
            }
        }
        b.remove(n42.P, n42);
    }

    public static String e(String str, String str2) {
        return AbstractC8011tn2.o(str) ? str2 : NK.g(str, " | ", str2);
    }

    public static Boolean f(long j, AbstractC4710hU abstractC4710hU) {
        N42 n42 = (N42) abstractC4710hU.h().N(N42.f0);
        boolean z = true;
        if (n42 != null) {
            synchronized (n42) {
                if (!n42.W) {
                    long j2 = n42.T;
                    if (j2 == 0 && n42.U > 0) {
                        n42.W = true;
                    } else if (j2 == 0) {
                        O2 o2 = n42.S;
                        if (o2 != null && n42.Z.length() > 0 && n42.a0.length() > 0) {
                            AbstractC3543d63 abstractC3543d63E = o2.e(j, n42.Z, n42.a0);
                            n42.d0 = abstractC3543d63E;
                            if (abstractC3543d63E instanceof J40) {
                                n42.W = true;
                                n42.b0 = ((J40) abstractC3543d63E).c;
                                n42.c0 = ((J40) abstractC3543d63E).d;
                            }
                        }
                        n42.T = j;
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static Boolean j(AbstractC4710hU abstractC4710hU) {
        N42 n42 = (N42) abstractC4710hU.h().N(N42.f0);
        return Boolean.valueOf((n42 != null ? n42.w0() : 0) == 3);
    }

    public static void k(String str, String str2, AbstractC4710hU abstractC4710hU) {
        N42 n42 = (N42) abstractC4710hU.h().N(N42.f0);
        if (n42 != null) {
            synchronized (n42) {
                n42.Z = str;
                n42.a0 = AbstractC2740a63.a(str, str2);
            }
        }
    }

    public static void l(AbstractC4710hU abstractC4710hU) {
        N42 n42 = (N42) abstractC4710hU.h().N(N42.f0);
        if (n42 != null) {
            synchronized (n42) {
                if (!n42.W) {
                    n42.T = 0L;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, String str2, long j, InterfaceC4174fU interfaceC4174fU) {
        O42 o42;
        P42 p42;
        if (interfaceC4174fU instanceof O42) {
            o42 = (O42) interfaceC4174fU;
            int i = o42.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                o42.V = i - Integer.MIN_VALUE;
            } else {
                o42 = new O42(this, interfaceC4174fU);
            }
        } else {
            o42 = new O42(this, interfaceC4174fU);
        }
        Object objF = o42.T;
        XU xu = XU.O;
        int i2 = o42.V;
        if (i2 != 0) {
            if (i2 == 1) {
                j = o42.S;
                p42 = o42.R;
                Gg3.i(objF);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objF);
            }
        }
        Gg3.i(objF);
        o42.R = this;
        o42.S = j;
        o42.V = 1;
        k(str, str2, o42);
        if (UG2.a == xu) {
            return xu;
        }
        p42 = this;
        o42.R = null;
        o42.V = 2;
        p42.getClass();
        objF = f(j, o42);
        return objF == xu ? xu : objF;
    }
}
