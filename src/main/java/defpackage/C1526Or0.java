package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Or0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1526Or0 {
    public static final H53 v = new H53(29);
    public static final C0432Ed1 w;
    public static volatile C1526Or0 x;
    public final Context a;
    public final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public final C4273fq1 c;
    public final C4273fq1 d;
    public final Object e;
    public HS2 f;
    public boolean g;
    public C2020Tk2 h;
    public C2020Tk2 i;
    public volatile boolean j;
    public volatile long k;
    public volatile long l;
    public C8747wZ m;
    public final ConcurrentHashMap n;
    public final ConcurrentHashMap o;
    public final ConcurrentHashMap p;
    public final C2544Yl2 q;
    public volatile InterfaceC0035Ai0 r;
    public volatile InterfaceC0555Fi0 s;
    public volatile InterfaceC0555Fi0 t;
    public volatile InterfaceC0139Bi0 u;

    static {
        Pattern pattern = C0432Ed1.d;
        w = AbstractC2983b13.b("application/json");
    }

    public C1526Or0(Context context) {
        this.a = context;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(12L, timeUnit);
        c4005eq1.c(20L, timeUnit);
        C4273fq1 c4273fq1C = AbstractC0094Ax.c(c4005eq1, 0L, TimeUnit.MILLISECONDS, c4005eq1);
        this.c = c4273fq1C;
        C4005eq1 c4005eq1A = c4273fq1C.a();
        c4005eq1A.c(0L, timeUnit);
        c4005eq1A.b(10L, timeUnit);
        c4005eq1A.e(15L, timeUnit);
        c4005eq1A.f(10L, timeUnit);
        this.d = new C4273fq1(c4005eq1A);
        this.e = new Object();
        this.k = SystemClock.elapsedRealtime();
        this.l = 1000L;
        this.n = new ConcurrentHashMap();
        this.o = new ConcurrentHashMap();
        this.p = new ConcurrentHashMap();
        this.q = U63.a(Boolean.FALSE);
        this.r = C0683Go0.T;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01dc A[Catch: Exception -> 0x01f3, TRY_LEAVE, TryCatch #3 {Exception -> 0x01f3, blocks: (B:113:0x01d8, B:115:0x01dc), top: B:139:0x01d8 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:125:0x020c A[Catch: Exception -> 0x021f, TRY_LEAVE, TryCatch #0 {Exception -> 0x021f, blocks: (B:123:0x0208, B:125:0x020c), top: B:133:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0224  */
    /* JADX WARN: Code duplicated, block: B:131:0x0228  */
    /* JADX WARN: Code duplicated, block: B:133:0x0208 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0128  */
    /* JADX WARN: Code duplicated, block: B:76:0x012c  */
    /* JADX WARN: Code duplicated, block: B:83:0x016c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0175  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Code duplicated, block: B:89:0x0187  */
    /* JADX WARN: Code duplicated, block: B:91:0x019a  */
    /* JADX WARN: Code duplicated, block: B:92:0x019c  */
    public static final void a(C1526Or0 c1526Or0, String str) throws JSONException {
        Object c0807Ht0;
        InterfaceC0555Fi0 interfaceC0555Fi0;
        InterfaceC0555Fi0 interfaceC0555Fi1;
        String upperCase;
        int i;
        int i2;
        InterfaceC0555Fi0 interfaceC0555Fi2;
        InterfaceC0555Fi0 interfaceC0555Fi3;
        C0703Gt0 c0703Gt0;
        Locale locale;
        String lowerCase;
        InterfaceC4414gN interfaceC4414gN;
        Object c0495Et0;
        c1526Or0.getClass();
        LQ1 lq1 = AbstractC2950au0.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("type");
            if (strOptString != null) {
                switch (strOptString) {
                    case "denied":
                        String strOptString2 = jSONObject.optString("id");
                        if (!(!AbstractC8011tn2.o(strOptString2))) {
                            strOptString2 = null;
                        }
                        c0495Et0 = strOptString2 != null ? new C0495Et0(strOptString2) : null;
                        break;
                    case "presence":
                        String strOptString3 = jSONObject.optString("id");
                        if (!(!AbstractC8011tn2.o(strOptString3))) {
                            strOptString3 = null;
                        }
                        c0495Et0 = strOptString3 != null ? new C0599Ft0(strOptString3, jSONObject.optBoolean("online", false)) : null;
                        break;
                    case "sub.ok":
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("boards");
                        if (jSONArrayOptJSONArray == null) {
                            c0807Ht0 = new C0807Ht0(Q50.O);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            int length = jSONArrayOptJSONArray.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString4 = jSONObjectOptJSONObject.optString("id");
                                    if (!AbstractC8011tn2.o(strOptString4)) {
                                        arrayList.add(jSONObjectOptJSONObject.optBoolean("ok", false) ? new C2678Zt0(strOptString4, 0, jSONObjectOptJSONObject.optBoolean("online", false)) : new C2678Zt0(strOptString4, AbstractC2894ag3.b(jSONObjectOptJSONObject.optString("why"), "unknown") ? 2 : 1, false));
                                    }
                                }
                            }
                            c0495Et0 = new C0807Ht0(arrayList);
                        }
                        break;
                    case "res":
                        String strOptString5 = jSONObject.optString("id");
                        String strOptString6 = jSONObject.optString("req");
                        c0495Et0 = (!AbstractC8011tn2.o(strOptString5) && !AbstractC8011tn2.o(strOptString6)) ? new C0703Gt0(strOptString5, strOptString6, jSONObject) : null;
                        break;
                    case "changed":
                        String strOptString7 = jSONObject.optString("id");
                        if (!(!AbstractC8011tn2.o(strOptString7))) {
                            strOptString7 = null;
                        }
                        c0495Et0 = strOptString7 != null ? new C0391Dt0(strOptString7, AbstractC2950au0.b(jSONObject)) : null;
                        break;
                    default:
                        c0495Et0 = null;
                        break;
                }
                if (c0807Ht0 == null) {
                    return;
                }
                if (c0807Ht0 instanceof C0703Gt0) {
                    c0703Gt0 = (C0703Gt0) c0807Ht0;
                    String strJ = AbstractC0094Ax.j("key", c0703Gt0.c);
                    locale = Locale.ROOT;
                    lowerCase = strJ.toLowerCase(locale);
                    if (c0703Gt0.c.optBoolean("ok", false) && AbstractC2950au0.a.e(lowerCase)) {
                        c1526Or0.p.put(c0703Gt0.a.toUpperCase(locale), new C0071Ar0(SystemClock.elapsedRealtime(), lowerCase));
                    }
                    interfaceC4414gN = (InterfaceC4414gN) c1526Or0.n.remove(c0703Gt0.b);
                    if (interfaceC4414gN != null) {
                        ((C4682hN) interfaceC4414gN).j0(c0703Gt0.c);
                        return;
                    }
                    return;
                }
                if (!(c0807Ht0 instanceof C0807Ht0)) {
                    for (C2678Zt0 c2678Zt0 : ((C0807Ht0) c0807Ht0).a) {
                        upperCase = c2678Zt0.a.toUpperCase(Locale.ROOT);
                        i = c2678Zt0.c;
                        if (i == 0) {
                            i2 = -1;
                        } else {
                            i2 = AbstractC0175Br0.a[AbstractC0094Ax.C(i)];
                        }
                        if (i2 != -1) {
                            try {
                                interfaceC0555Fi3 = c1526Or0.s;
                                if (interfaceC0555Fi3 != null) {
                                    interfaceC0555Fi3.j(upperCase, Boolean.valueOf(c2678Zt0.b));
                                }
                            } catch (Exception e) {
                                e.getMessage();
                            }
                        } else if (i2 != 1) {
                            c1526Or0.o.remove(upperCase);
                            try {
                                interfaceC0555Fi2 = c1526Or0.s;
                                if (interfaceC0555Fi2 != null) {
                                    interfaceC0555Fi2.j(upperCase, null);
                                }
                            } catch (Exception e2) {
                                e2.getMessage();
                            }
                        } else if (i2 != 2) {
                            c1526Or0.j(upperCase);
                        }
                    }
                }
                if (c0807Ht0 instanceof C0599Ft0) {
                    try {
                        interfaceC0555Fi0 = c1526Or0.s;
                        if (interfaceC0555Fi0 != null) {
                            interfaceC0555Fi0.j(((C0599Ft0) c0807Ht0).a.toUpperCase(Locale.ROOT), Boolean.valueOf(((C0599Ft0) c0807Ht0).b));
                            return;
                        }
                        return;
                    } catch (Exception e3) {
                        e3.getMessage();
                        return;
                    }
                }
                if (c0807Ht0 instanceof C0391Dt0) {
                    if (c0807Ht0 instanceof C0495Et0) {
                        c1526Or0.j(((C0495Et0) c0807Ht0).a.toUpperCase(Locale.ROOT));
                        return;
                    }
                    return;
                } else {
                    if (true ^ ((C0391Dt0) c0807Ht0).b.isEmpty()) {
                        try {
                            interfaceC0555Fi1 = c1526Or0.t;
                            if (interfaceC0555Fi1 != null) {
                                interfaceC0555Fi1.j(((C0391Dt0) c0807Ht0).a.toUpperCase(Locale.ROOT), ((C0391Dt0) c0807Ht0).b);
                                return;
                            }
                            return;
                        } catch (Exception e4) {
                            e4.getMessage();
                            return;
                        }
                    }
                    return;
                }
            }
            c0495Et0 = null;
            c0807Ht0 = c0495Et0;
        } catch (Exception unused) {
            c0807Ht0 = null;
        }
        if (c0807Ht0 == null) {
            return;
        }
        if (c0807Ht0 instanceof C0703Gt0) {
            c0703Gt0 = (C0703Gt0) c0807Ht0;
            String strJ2 = AbstractC0094Ax.j("key", c0703Gt0.c);
            locale = Locale.ROOT;
            lowerCase = strJ2.toLowerCase(locale);
            if (c0703Gt0.c.optBoolean("ok", false)) {
                c1526Or0.p.put(c0703Gt0.a.toUpperCase(locale), new C0071Ar0(SystemClock.elapsedRealtime(), lowerCase));
            }
            interfaceC4414gN = (InterfaceC4414gN) c1526Or0.n.remove(c0703Gt0.b);
            if (interfaceC4414gN != null) {
                ((C4682hN) interfaceC4414gN).j0(c0703Gt0.c);
                return;
            }
            return;
        }
        if (!(c0807Ht0 instanceof C0807Ht0)) {
            if (c0807Ht0 instanceof C0599Ft0) {
                interfaceC0555Fi0 = c1526Or0.s;
                if (interfaceC0555Fi0 != null) {
                    interfaceC0555Fi0.j(((C0599Ft0) c0807Ht0).a.toUpperCase(Locale.ROOT), Boolean.valueOf(((C0599Ft0) c0807Ht0).b));
                    return;
                }
                return;
            }
            if (c0807Ht0 instanceof C0391Dt0) {
                if (c0807Ht0 instanceof C0495Et0) {
                    c1526Or0.j(((C0495Et0) c0807Ht0).a.toUpperCase(Locale.ROOT));
                    return;
                }
                return;
            } else {
                if (true ^ ((C0391Dt0) c0807Ht0).b.isEmpty()) {
                    interfaceC0555Fi1 = c1526Or0.t;
                    if (interfaceC0555Fi1 != null) {
                        interfaceC0555Fi1.j(((C0391Dt0) c0807Ht0).a.toUpperCase(Locale.ROOT), ((C0391Dt0) c0807Ht0).b);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        while (r15.hasNext()) {
            upperCase = c2678Zt0.a.toUpperCase(Locale.ROOT);
            i = c2678Zt0.c;
            if (i == 0) {
                i2 = -1;
            } else {
                i2 = AbstractC0175Br0.a[AbstractC0094Ax.C(i)];
            }
            if (i2 != -1) {
                interfaceC0555Fi3 = c1526Or0.s;
                if (interfaceC0555Fi3 != null) {
                    interfaceC0555Fi3.j(upperCase, Boolean.valueOf(c2678Zt0.b));
                }
            } else if (i2 != 1) {
                c1526Or0.o.remove(upperCase);
                interfaceC0555Fi2 = c1526Or0.s;
                if (interfaceC0555Fi2 != null) {
                    interfaceC0555Fi2.j(upperCase, null);
                }
            } else if (i2 != 2) {
                c1526Or0.j(upperCase);
            }
        }
    }

    public static final void b(C1526Or0 c1526Or0) {
        synchronized (c1526Or0.e) {
            if (c1526Or0.g) {
                long j = c1526Or0.l;
                c1526Or0.l = AbstractC9316yf3.f(c1526Or0.l * ((long) 2), 15000L);
                C2020Tk2 c2020Tk2 = c1526Or0.h;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                c1526Or0.h = AbstractC5030if3.f(c1526Or0.b, null, 0, new C1214Lr0(j, c1526Or0, null), 3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(InterfaceC4174fU interfaceC4174fU) {
        C0279Cr0 c0279Cr0;
        boolean z;
        if (interfaceC4174fU instanceof C0279Cr0) {
            c0279Cr0 = (C0279Cr0) interfaceC4174fU;
            int i = c0279Cr0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0279Cr0.T = i - Integer.MIN_VALUE;
            } else {
                c0279Cr0 = new C0279Cr0(this, interfaceC4174fU);
            }
        } else {
            c0279Cr0 = new C0279Cr0(this, interfaceC4174fU);
        }
        Object objQ = c0279Cr0.R;
        XU xu = XU.O;
        int i2 = c0279Cr0.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            this.k = SystemClock.elapsedRealtime();
            if (this.j) {
                return Boolean.TRUE;
            }
            synchronized (this.e) {
                z = this.g;
            }
            if (z) {
                this.l = 1000L;
                e();
            } else {
                m();
            }
            C0383Dr0 c0383Dr0 = new C0383Dr0(this, null);
            c0279Cr0.T = 1;
            objQ = AbstractC6885pb3.q(12000L, c0383Dr0, c0279Cr0);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        Boolean bool = (Boolean) objQ;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(String str, String str2, String str3, String str4, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C0487Er0 c0487Er0;
        C1526Or0 c1526Or0;
        if (interfaceC4174fU instanceof C0487Er0) {
            c0487Er0 = (C0487Er0) interfaceC4174fU;
            int i = c0487Er0.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0487Er0.Y = i - Integer.MIN_VALUE;
            } else {
                c0487Er0 = new C0487Er0(this, interfaceC4174fU);
            }
        } else {
            c0487Er0 = new C0487Er0(this, interfaceC4174fU);
        }
        C0487Er0 c0487Er1 = c0487Er0;
        Object objC = c0487Er1.W;
        XU xu = XU.O;
        int i2 = c0487Er1.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                str4 = c0487Er1.V;
                str3 = c0487Er1.U;
                str2 = c0487Er1.T;
                str = c0487Er1.S;
                c1526Or0 = c0487Er1.R;
                Gg3.i(objC);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objC);
            }
            return AbstractC2950au0.a((JSONObject) objC);
        }
        Gg3.i(objC);
        c0487Er1.R = this;
        c0487Er1.S = str;
        c0487Er1.T = str2;
        c0487Er1.U = str3;
        c0487Er1.V = str4;
        c0487Er1.Y = 1;
        objC = c(c0487Er1);
        if (objC == xu) {
            return xu;
        }
        c1526Or0 = this;
        if (!((Boolean) objC).booleanValue()) {
            return C8033tt0.a;
        }
        String string = UUID.randomUUID().toString();
        LQ1 lq1 = AbstractC2950au0.a;
        String string2 = AbstractC0094Ax.A("type", "password", "id", str).put("key", str2).put("req", string).put("old", str3).put("new", str4).toString();
        c0487Er1.R = null;
        c0487Er1.S = null;
        c0487Er1.T = null;
        c0487Er1.U = null;
        c0487Er1.V = null;
        c0487Er1.Y = 2;
        objC = c1526Or0.k(string, string2, false, 10000L, 10000L, c0487Er1);
        if (objC == xu) {
            return xu;
        }
        return AbstractC2950au0.a((JSONObject) objC);
    }

    public final void e() {
        synchronized (this.e) {
            if (this.g && this.f == null) {
                C4273fq1 c4273fq1 = this.c;
                KT1 kt1 = new KT1();
                kt1.f("wss://sync.hunterislive.online/home/ws");
                this.f = c4273fq1.c(kt1.a(), new C5586kk0(this, 1));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x015d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0176 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0177  */
    /* JADX WARN: Code duplicated, block: B:55:0x017c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0187  */
    /* JADX WARN: Code duplicated, block: B:61:0x018b  */
    /* JADX WARN: Code duplicated, block: B:62:0x018d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0192  */
    /* JADX WARN: Code duplicated, block: B:66:0x019b  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r3v7, types: [Or0] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final Object f(String str, String str2, int i, String str3, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C0591Fr0 c0591Fr0;
        String str4;
        String str5;
        String str6;
        int i2;
        Object objC;
        C1526Or0 c1526Or0;
        Object obj;
        int i3;
        String str7;
        String str8;
        C1526Or0 c1526Or1;
        int i4;
        JSONObject jSONObject;
        int i5;
        C1526Or0 c1526Or2;
        JSONObject jSONObject2;
        String str9;
        String str10;
        C1526Or0 c1526Or3;
        C1526Or0 c1526Or4;
        boolean z;
        int i6;
        if (interfaceC4174fU instanceof C0591Fr0) {
            c0591Fr0 = (C0591Fr0) interfaceC4174fU;
            int i7 = c0591Fr0.Y;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c0591Fr0.Y = i7 - Integer.MIN_VALUE;
            } else {
                c0591Fr0 = new C0591Fr0(this, interfaceC4174fU);
            }
        } else {
            c0591Fr0 = new C0591Fr0(this, interfaceC4174fU);
        }
        Object objK = c0591Fr0.W;
        XU xu = XU.O;
        int i8 = c0591Fr0.Y;
        String str11 = "off";
        String str12 = null;
        if (i8 != 0) {
            if (i8 == 1) {
                int i9 = c0591Fr0.V;
                str6 = (String) c0591Fr0.U;
                String str13 = c0591Fr0.T;
                String str14 = c0591Fr0.S;
                c1526Or0 = c0591Fr0.R;
                Gg3.i(objK);
                objC = objK;
                str4 = str14;
                i2 = i9;
                str5 = str13;
            } else {
                if (i8 == 2) {
                    i4 = c0591Fr0.V;
                    str7 = c0591Fr0.T;
                    str8 = c0591Fr0.S;
                    c1526Or1 = c0591Fr0.R;
                    Gg3.i(objK);
                    obj = "on";
                    i3 = 1;
                    jSONObject = (JSONObject) objK;
                    if (jSONObject == null || c1526Or1.j || i4 == 0) {
                        i5 = 3;
                    } else {
                        c0591Fr0.R = c1526Or1;
                        c0591Fr0.S = str8;
                        c0591Fr0.T = str7;
                        c0591Fr0.U = jSONObject;
                        i5 = 3;
                        c0591Fr0.Y = 3;
                        Object objC2 = c1526Or1.c(c0591Fr0);
                        if (objC2 == xu) {
                            return xu;
                        }
                        c1526Or2 = c1526Or1;
                        jSONObject2 = jSONObject;
                        objK = objC2;
                        String str15 = str8;
                        str9 = str7;
                        str10 = str15;
                        if (((Boolean) objK).booleanValue()) {
                            c0591Fr0.R = c1526Or2;
                            c0591Fr0.S = str12;
                            c0591Fr0.T = str12;
                            c0591Fr0.U = str12;
                            c0591Fr0.Y = 4;
                            c1526Or3 = c1526Or2;
                            objK = c1526Or2.k(str10, str9, true, 4000L, 13000L, c0591Fr0);
                            if (objK == xu) {
                                return xu;
                            }
                            c1526Or4 = c1526Or3;
                        } else {
                            c1526Or1 = c1526Or2;
                            jSONObject = jSONObject2;
                        }
                    }
                    LQ1 lq1 = AbstractC2950au0.a;
                    z = c1526Or1.j;
                    if (jSONObject == null) {
                        if (z) {
                            i6 = i5;
                        } else {
                            i6 = i3;
                        }
                        return new C1950St0(i6);
                    }
                    if (jSONObject.optBoolean("denied", false)) {
                        return new C1950St0(5);
                    }
                    if (jSONObject.optBoolean("offline", false)) {
                        return new C1950St0(2);
                    }
                    if (!jSONObject.optBoolean("ok", false)) {
                        return new C1950St0(4);
                    }
                    String lowerCase = AbstractC0094Ax.j("state", jSONObject).toLowerCase(Locale.ROOT);
                    if (lowerCase.equals(obj)) {
                    }
                }
                if (i8 == 3) {
                    jSONObject2 = (JSONObject) c0591Fr0.U;
                    String str16 = c0591Fr0.T;
                    String str17 = c0591Fr0.S;
                    C1526Or0 c1526Or5 = c0591Fr0.R;
                    Gg3.i(objK);
                    str12 = null;
                    str11 = "off";
                    i3 = 1;
                    i5 = 3;
                    c1526Or2 = c1526Or5;
                    obj = "on";
                    str9 = str16;
                    str10 = str17;
                    if (((Boolean) objK).booleanValue()) {
                        c0591Fr0.R = c1526Or2;
                        c0591Fr0.S = str12;
                        c0591Fr0.T = str12;
                        c0591Fr0.U = str12;
                        c0591Fr0.Y = 4;
                        c1526Or3 = c1526Or2;
                        objK = c1526Or2.k(str10, str9, true, 4000L, 13000L, c0591Fr0);
                        if (objK == xu) {
                            return xu;
                        }
                        c1526Or4 = c1526Or3;
                    } else {
                        c1526Or1 = c1526Or2;
                        jSONObject = jSONObject2;
                    }
                    LQ1 lq2 = AbstractC2950au0.a;
                    z = c1526Or1.j;
                    if (jSONObject == null) {
                        if (z) {
                            i6 = i5;
                        } else {
                            i6 = i3;
                        }
                        return new C1950St0(i6);
                    }
                    if (jSONObject.optBoolean("denied", false)) {
                        return new C1950St0(5);
                    }
                    if (jSONObject.optBoolean("offline", false)) {
                        return new C1950St0(2);
                    }
                    if (!jSONObject.optBoolean("ok", false)) {
                        return new C1950St0(4);
                    }
                    String lowerCase2 = AbstractC0094Ax.j("state", jSONObject).toLowerCase(Locale.ROOT);
                    return (!lowerCase2.equals(obj) || lowerCase2.equals(str11)) ? new C2054Tt0(lowerCase2, AbstractC2950au0.b(jSONObject)) : new C1950St0(4);
                }
                if (i8 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1526Or4 = c0591Fr0.R;
                Gg3.i(objK);
                str11 = "off";
                i3 = 1;
                i5 = 3;
                obj = "on";
            }
            jSONObject = (JSONObject) objK;
            c1526Or1 = c1526Or4;
            LQ1 lq3 = AbstractC2950au0.a;
            z = c1526Or1.j;
            if (jSONObject == null) {
                if (z) {
                    i6 = i5;
                } else {
                    i6 = i3;
                }
                return new C1950St0(i6);
            }
            if (jSONObject.optBoolean("denied", false)) {
                return new C1950St0(5);
            }
            if (jSONObject.optBoolean("offline", false)) {
                return new C1950St0(2);
            }
            if (!jSONObject.optBoolean("ok", false)) {
                return new C1950St0(4);
            }
            String lowerCase3 = AbstractC0094Ax.j("state", jSONObject).toLowerCase(Locale.ROOT);
            if (lowerCase3.equals(obj)) {
            }
        }
        Gg3.i(objK);
        c0591Fr0.R = this;
        str4 = str;
        c0591Fr0.S = str4;
        str5 = str2;
        c0591Fr0.T = str5;
        str6 = str3;
        c0591Fr0.U = str6;
        i2 = i;
        c0591Fr0.V = i2;
        c0591Fr0.Y = 1;
        objC = c(c0591Fr0);
        if (objC == xu) {
            return xu;
        }
        c1526Or0 = this;
        if (!((Boolean) objC).booleanValue()) {
            return new C1950St0(1);
        }
        ?? r6 = (AbstractC2894ag3.b(str6, "on") || AbstractC2894ag3.b(str6, "off")) ? 1 : 0;
        String string = UUID.randomUUID().toString();
        LQ1 lq4 = AbstractC2950au0.a;
        String string2 = AbstractC0094Ax.A("type", "ctl", "id", str4).put("key", str5).put("req", string).put("ch", i2).put("action", str6).toString();
        c0591Fr0.R = c1526Or0;
        c0591Fr0.S = string;
        c0591Fr0.T = string2;
        c0591Fr0.U = null;
        c0591Fr0.V = r6;
        c0591Fr0.Y = 2;
        ?? r19 = r6;
        C1526Or0 c1526Or6 = c1526Or0;
        obj = "on";
        i3 = 1;
        Object objK2 = c1526Or0.k(string, string2, r6, 4000L, 13000L, c0591Fr0);
        if (objK2 == xu) {
            return xu;
        }
        str7 = string2;
        objK = objK2;
        str8 = string;
        c1526Or1 = c1526Or6;
        i4 = r19 == true ? 1 : 0;
        jSONObject = (JSONObject) objK;
        if (jSONObject == null) {
        }
        i5 = 3;
        LQ1 lq5 = AbstractC2950au0.a;
        z = c1526Or1.j;
        if (jSONObject == null) {
            if (z) {
                i6 = i5;
            } else {
                i6 = i3;
            }
            return new C1950St0(i6);
        }
        if (jSONObject.optBoolean("denied", false)) {
            return new C1950St0(5);
        }
        if (jSONObject.optBoolean("offline", false)) {
            return new C1950St0(2);
        }
        if (!jSONObject.optBoolean("ok", false)) {
            return new C1950St0(4);
        }
        String lowerCase4 = AbstractC0094Ax.j("state", jSONObject).toLowerCase(Locale.ROOT);
        if (lowerCase4.equals(obj)) {
        }
    }

    public final void g() {
        ConcurrentHashMap concurrentHashMap = this.n;
        List listQ0 = AbstractC6552oM.q0(concurrentHashMap.values());
        concurrentHashMap.clear();
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            ((C4682hN) ((InterfaceC4414gN) it.next())).j0(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C0903Ir0 c0903Ir0;
        C1526Or0 c1526Or0;
        JSONObject jSONObject;
        if (interfaceC4174fU instanceof C0903Ir0) {
            c0903Ir0 = (C0903Ir0) interfaceC4174fU;
            int i = c0903Ir0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0903Ir0.W = i - Integer.MIN_VALUE;
            } else {
                c0903Ir0 = new C0903Ir0(this, interfaceC4174fU);
            }
        } else {
            c0903Ir0 = new C0903Ir0(this, interfaceC4174fU);
        }
        C0903Ir0 c0903Ir1 = c0903Ir0;
        Object objC = c0903Ir1.U;
        XU xu = XU.O;
        int i2 = c0903Ir1.W;
        C2366Wt0 c2366Wt0 = C2366Wt0.a;
        if (i2 != 0) {
            if (i2 == 1) {
                str2 = c0903Ir1.T;
                str = c0903Ir1.S;
                c1526Or0 = c0903Ir1.R;
                Gg3.i(objC);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objC);
            }
            jSONObject = (JSONObject) objC;
            LQ1 lq1 = AbstractC2950au0.a;
            if (jSONObject == null) {
                return c2366Wt0;
            }
            if (jSONObject.optBoolean("denied", false)) {
                return C2262Vt0.a;
            }
            if (jSONObject.optBoolean("offline", false) && jSONObject.optBoolean("ok", false)) {
                Map mapB = AbstractC2950au0.b(jSONObject);
                return mapB.isEmpty() ? c2366Wt0 : new C2470Xt0(mapB);
            }
        }
        Gg3.i(objC);
        c0903Ir1.R = this;
        c0903Ir1.S = str;
        c0903Ir1.T = str2;
        c0903Ir1.W = 1;
        objC = c(c0903Ir1);
        if (objC == xu) {
            return xu;
        }
        c1526Or0 = this;
        if (!((Boolean) objC).booleanValue()) {
            return c2366Wt0;
        }
        String string = UUID.randomUUID().toString();
        LQ1 lq2 = AbstractC2950au0.a;
        String string2 = AbstractC0094Ax.A("type", "state", "id", str).put("key", str2).put("req", string).toString();
        c0903Ir1.R = null;
        c0903Ir1.S = null;
        c0903Ir1.T = null;
        c0903Ir1.W = 2;
        objC = c1526Or0.k(string, string2, false, 4000L, 4000L, c0903Ir1);
        if (objC == xu) {
            return xu;
        }
        jSONObject = (JSONObject) objC;
        LQ1 lq3 = AbstractC2950au0.a;
        if (jSONObject == null) {
            return c2366Wt0;
        }
        if (jSONObject.optBoolean("denied", false)) {
            return C2262Vt0.a;
        }
        return jSONObject.optBoolean("offline", false) ? c2366Wt0 : c2366Wt0;
    }

    public final void i() {
        boolean z;
        LinkedHashMap linkedHashMapP = p();
        if (linkedHashMapP.isEmpty()) {
            n();
            return;
        }
        this.k = SystemClock.elapsedRealtime();
        synchronized (this.e) {
            z = this.g;
        }
        if (!z) {
            m();
        } else {
            if (!this.j || linkedHashMapP.equals(PU0.l(this.o))) {
                return;
            }
            o();
        }
    }

    public final void j(String str) throws JSONException {
        String str2 = (String) this.o.remove(str);
        String str3 = (String) p().get(str);
        if (str3 != null && !str3.equals(str2)) {
            o();
            return;
        }
        try {
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.u;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(str);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x0031, B:39:0x00c0, B:41:0x00c9, B:48:0x00e7, B:51:0x00f5, B:31:0x008d, B:36:0x009f), top: B:63:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7 A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x0031, B:39:0x00c0, B:41:0x00c9, B:48:0x00e7, B:51:0x00f5, B:31:0x008d, B:36:0x009f), top: B:63:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [Jr0] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00bd -> B:39:0x00c0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(java.lang.String r25, java.lang.String r26, boolean r27, long r28, long r30, defpackage.InterfaceC4174fU r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1526Or0.k(java.lang.String, java.lang.String, boolean, long, long, fU):java.lang.Object");
    }

    public final boolean l(String str) {
        HS2 hs2;
        synchronized (this.e) {
            hs2 = this.f;
        }
        return hs2 != null && this.j && ((C7098qO1) hs2).j(str);
    }

    public final void m() {
        if (p().isEmpty()) {
            return;
        }
        this.k = SystemClock.elapsedRealtime();
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.g = true;
            this.i = AbstractC5030if3.f(this.b, null, 0, new C1422Nr0(this, null), 3);
            if (this.m == null) {
                Object systemService = this.a.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    C8747wZ c8747wZ = new C8747wZ(this, 1);
                    try {
                        connectivityManager.registerDefaultNetworkCallback(c8747wZ);
                        this.m = c8747wZ;
                    } catch (Exception unused) {
                    }
                }
            }
            e();
        }
    }

    public final void n() {
        HS2 hs2;
        synchronized (this.e) {
            this.g = false;
            C2020Tk2 c2020Tk2 = this.h;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            this.h = null;
            C2020Tk2 c2020Tk3 = this.i;
            if (c2020Tk3 != null) {
                c2020Tk3.g(null);
            }
            this.i = null;
            hs2 = this.f;
            this.f = null;
        }
        this.j = false;
        C2544Yl2 c2544Yl2 = this.q;
        Boolean bool = Boolean.FALSE;
        c2544Yl2.getClass();
        c2544Yl2.j(null, bool);
        Object systemService = this.a.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        C8747wZ c8747wZ = this.m;
        if (c8747wZ != null && connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(c8747wZ);
            } catch (Exception unused) {
            }
        }
        this.m = null;
        if (hs2 != null) {
            ((C7098qO1) hs2).c(1000, "bye");
        }
        g();
        this.o.clear();
    }

    public final void o() throws JSONException {
        LinkedHashMap linkedHashMapP = p();
        if (linkedHashMapP.isEmpty()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.o;
        concurrentHashMap.clear();
        concurrentHashMap.putAll(linkedHashMapP);
        LQ1 lq1 = AbstractC2950au0.a;
        ArrayList<C5911ly1> arrayList = new ArrayList(linkedHashMapP.size());
        for (Map.Entry entry : linkedHashMapP.entrySet()) {
            arrayList.add(new C5911ly1(entry.getKey(), entry.getValue()));
        }
        JSONObject jSONObjectP = AbstractC0094Ax.p("type", "sub");
        JSONArray jSONArray = new JSONArray();
        for (C5911ly1 c5911ly1 : arrayList) {
            String str = (String) c5911ly1.O;
            jSONArray.put(new JSONObject().put("id", str).put("key", (String) c5911ly1.P));
        }
        l(jSONObjectP.put("boards", jSONArray).toString());
    }

    public final LinkedHashMap p() {
        Object nu1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            nu1 = (List) this.r.a();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Q50.O;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        for (C5911ly1 c5911ly1 : (List) nu1) {
            String str = (String) c5911ly1.O;
            String str2 = (String) c5911ly1.P;
            if (AbstractC2950au0.a.e(str2)) {
                linkedHashMap.put(str.toUpperCase(Locale.ROOT), str2);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (Map.Entry entry : this.p.entrySet()) {
            String str3 = (String) entry.getKey();
            C0071Ar0 c0071Ar0 = (C0071Ar0) entry.getValue();
            if (AbstractC2894ag3.b(linkedHashMap.get(str3), c0071Ar0.a) || jElapsedRealtime - c0071Ar0.b > 30000) {
                this.p.remove(str3, c0071Ar0);
            } else if (linkedHashMap.containsKey(str3)) {
                linkedHashMap.put(str3, c0071Ar0.a);
            }
        }
        return linkedHashMap;
    }
}
