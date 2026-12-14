package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class NR1 {
    public static final C8128uE0 e0 = new C8128uE0();
    public static volatile NR1 f0;
    public final C3639dU A;
    public volatile Jf3 B;
    public C2020Tk2 C;
    public final C4795hn D;
    public volatile FV1 E;
    public volatile boolean F;
    public volatile C0086Av G;
    public final C4561gv1 H;
    public final AtomicInteger I;
    public final AtomicInteger J;
    public int K;
    public volatile int L;
    public InterfaceC0139Bi0 M;
    public InterfaceC0139Bi0 N;
    public volatile String O;
    public volatile InterfaceC0555Fi0 P;
    public volatile InterfaceC0035Ai0 Q;
    public volatile boolean R;
    public volatile int S;
    public volatile InterfaceC0139Bi0 T;
    public volatile InterfaceC0555Fi0 U;
    public volatile InterfaceC0035Ai0 V;
    public volatile InterfaceC0139Bi0 W;
    public volatile boolean X;
    public volatile InterfaceC0035Ai0 Y;
    public volatile boolean Z;
    public final Context a;
    public volatile boolean a0;
    public final C5124j2 b;
    public volatile long b0;
    public final C6630oe1 c;
    public final AtomicBoolean c0;
    public final S72 d;
    public volatile C6783pC2 d0;
    public final C3639dU e;
    public final C4273fq1 f;
    public volatile HS2 g;
    public volatile boolean h;
    public volatile long i;
    public final C3036bD j;
    public volatile long k;
    public volatile long l;
    public final C3208br2 m;
    public final C3208br2 n;
    public final Object o;
    public volatile int p;
    public volatile SD0 q;
    public C8747wZ r;
    public final ConcurrentHashMap s;
    public final ConcurrentHashMap t;
    public final ConcurrentHashMap u;
    public volatile boolean v;
    public final C2544Yl2 w;
    public final C2544Yl2 x;
    public volatile C6783pC2 y;
    public final QU z;

    public NR1(Context context) {
        this.a = context;
        C5124j2 c5124j2L = C5124j2.f.l(context);
        this.b = c5124j2L;
        this.c = C6630oe1.r.f(context);
        this.d = S72.g.d(context);
        this.e = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(12L, timeUnit);
        c4005eq1.c(30L, timeUnit);
        this.f = AbstractC0094Ax.c(c4005eq1, 0L, TimeUnit.MILLISECONDS, c4005eq1);
        this.i = 2000L;
        this.j = new C3036bD();
        c5124j2L.e = new TQ1(this, 0);
        this.m = new C3208br2(new TQ1(this, 6));
        this.n = new C3208br2(new TQ1(this, 5));
        this.o = new Object();
        this.s = new ConcurrentHashMap();
        this.t = new ConcurrentHashMap();
        this.u = new ConcurrentHashMap();
        C2544Yl2 c2544Yl2A = U63.a(Boolean.FALSE);
        this.w = c2544Yl2A;
        this.x = c2544Yl2A;
        QU quV0 = XG2.P.v0(1);
        this.z = quV0;
        this.A = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), quV0));
        this.B = C1026Jw.a;
        C4795hn c4795hn = new C4795hn();
        c4795hn.c = -1L;
        this.D = c4795hn;
        TQ1 tq1 = new TQ1(this, 1);
        TQ1 tq2 = new TQ1(this, 2);
        TQ1 tq3 = new TQ1(this, 3);
        TQ1 tq4 = new TQ1(this, 4);
        C3361cR1 c3361cR1 = new C3361cR1(this, 0);
        C3361cR1 c3361cR2 = new C3361cR1(this, 1);
        C4561gv1 c4561gv1 = new C4561gv1();
        c4561gv1.a = tq1;
        c4561gv1.b = tq2;
        c4561gv1.c = tq3;
        c4561gv1.d = tq4;
        c4561gv1.e = c3361cR1;
        c4561gv1.f = c3361cR2;
        this.H = c4561gv1;
        this.I = new AtomicInteger(0);
        this.J = new AtomicInteger(0);
        this.L = -1;
        this.O = "";
        this.Q = C0828Hy1.f0;
        this.S = 16000;
        this.c0 = new AtomicBoolean(false);
    }

    public static void F(String str) {
        try {
            AbstractC3806e6.c(str);
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void K(NR1 nr1, boolean z, int i) throws JSONException {
        if ((i & 4) != 0) {
            z = false;
        }
        nr1.J(null, null, z);
    }

    public static void L(NR1 nr1, String str, String str2, Integer num, String str3, int i) throws JSONException {
        String strConcat;
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        Jf3 jf3 = nr1.B;
        C0922Iw c0922Iw = jf3 instanceof C0922Iw ? (C0922Iw) jf3 : null;
        if (c0922Iw == null) {
            return;
        }
        JSONObject jSONObjectPut = AbstractC0094Ax.p("state", str).put("call_id", c0922Iw.a);
        if (str2 != null) {
            jSONObjectPut.put("by", str2);
        }
        if (num != null) {
            jSONObjectPut.put("sec", num.intValue());
        }
        if (str3 != null) {
            jSONObjectPut.put("text", str3);
        }
        if (str2 == null || (strConcat = " by=".concat(str2)) == null) {
            strConcat = "";
        }
        U("call floor-out " + str + strConcat);
        nr1.H(new JSONObject().put("to_device", c0922Iw.d.a).put("type", "voice.call.floor").put("payload", jSONObjectPut));
    }

    public static void U(String str) {
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("RELAY " + str);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0177 A[Catch: Exception -> 0x01cc, TryCatch #1 {Exception -> 0x01cc, blocks: (B:59:0x00eb, B:61:0x0177, B:62:0x017d, B:64:0x018e, B:66:0x0195, B:68:0x019d, B:70:0x01a5, B:72:0x01ab, B:76:0x01b8, B:78:0x01c6), top: B:84:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:62:0x017d A[Catch: Exception -> 0x01cc, TryCatch #1 {Exception -> 0x01cc, blocks: (B:59:0x00eb, B:61:0x0177, B:62:0x017d, B:64:0x018e, B:66:0x0195, B:68:0x019d, B:70:0x01a5, B:72:0x01ab, B:76:0x01b8, B:78:0x01c6), top: B:84:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c6 A[Catch: Exception -> 0x01cc, TRY_LEAVE, TryCatch #1 {Exception -> 0x01cc, blocks: (B:59:0x00eb, B:61:0x0177, B:62:0x017d, B:64:0x018e, B:66:0x0195, B:68:0x019d, B:70:0x01a5, B:72:0x01ab, B:76:0x01b8, B:78:0x01c6), top: B:84:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007e, code lost:
    
        if (defpackage.AbstractC8011tn2.o(r9) == false) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.InterfaceC4174fU r9, defpackage.NR1 r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.NR1.a(fU, NR1, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:152:0x0313  */
    /* JADX WARN: Code duplicated, block: B:179:0x0366  */
    /* JADX WARN: Code duplicated, block: B:240:0x04bc A[Catch: Exception -> 0x045a, SecurityException -> 0x04d2, TryCatch #7 {SecurityException -> 0x04d2, Exception -> 0x045a, blocks: (B:212:0x0428, B:213:0x0442, B:240:0x04bc, B:215:0x0447, B:218:0x0452, B:221:0x045d, B:241:0x04c1, B:224:0x0464, B:227:0x046d, B:229:0x0475, B:230:0x0494, B:233:0x049d, B:234:0x04a4, B:237:0x04ad, B:238:0x04b4), top: B:312:0x0428 }] */
    /* JADX WARN: Code duplicated, block: B:241:0x04c1 A[Catch: Exception -> 0x045a, SecurityException -> 0x04d2, TRY_LEAVE, TryCatch #7 {SecurityException -> 0x04d2, Exception -> 0x045a, blocks: (B:212:0x0428, B:213:0x0442, B:240:0x04bc, B:215:0x0447, B:218:0x0452, B:221:0x045d, B:241:0x04c1, B:224:0x0464, B:227:0x046d, B:229:0x0475, B:230:0x0494, B:233:0x049d, B:234:0x04a4, B:237:0x04ad, B:238:0x04b4), top: B:312:0x0428 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x054b  */
    /* JADX WARN: Code duplicated, block: B:316:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0193  */
    /* JADX WARN: Code duplicated, block: B:68:0x019a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:97:0x023b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object b(NR1 nr1, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5770lR1 c5770lR1;
        JSONObject jSONObjectOptJSONObject;
        UG2 ug2;
        boolean zEquals;
        Object obj;
        String strH;
        boolean zEquals2;
        Object obj2;
        boolean zEquals3;
        Object obj3;
        FV1 fv1;
        boolean zEquals4;
        Object obj4;
        byte[] bArrDecode;
        String strOptString;
        JSONObject jSONObject2;
        KV1 kv1E;
        InterfaceC4414gN interfaceC4414gN;
        C5911ly1 c5911ly1;
        String str;
        NR1 nr2 = nr1;
        nr1.getClass();
        if (interfaceC4174fU instanceof C5770lR1) {
            c5770lR1 = (C5770lR1) interfaceC4174fU;
            int i = c5770lR1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5770lR1.W = i - Integer.MIN_VALUE;
            } else {
                c5770lR1 = new C5770lR1(nr2, interfaceC4174fU);
            }
        } else {
            c5770lR1 = new C5770lR1(nr2, interfaceC4174fU);
        }
        Object obj5 = c5770lR1.U;
        XU xu = XU.O;
        int i2 = c5770lR1.W;
        UG2 ug3 = UG2.a;
        switch (i2) {
            case 0:
                Gg3.i(obj5);
                String strOptString2 = jSONObject.optString("type");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("payload");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                if (strOptString2 != null) {
                    ug2 = ug3;
                    try {
                        switch (strOptString2.hashCode()) {
                            case -2086206438:
                                if (strOptString2.equals("job.update")) {
                                    Object objOpt = jSONObject.opt("from_device");
                                    c5770lR1.W = 3;
                                    if (nr2.x(c5770lR1, objOpt, jSONObjectOptJSONObject) == xu) {
                                        return xu;
                                    }
                                }
                                break;
                            case -1977935928:
                                if (strOptString2.equals("voice.call.line")) {
                                    Jf3 jf3 = nr2.B;
                                    Object objOpt2 = jSONObject.opt("from_device");
                                    String strOptString3 = jSONObjectOptJSONObject.optString("call_id");
                                    C0922Iw c0922Iw = jf3 instanceof C0922Iw ? (C0922Iw) jf3 : null;
                                    if (c0922Iw == null) {
                                        zEquals = false;
                                    } else {
                                        C6437nw c6437nw = c0922Iw.d;
                                        if (objOpt2 != null && (obj = c6437nw.a) != null && !objOpt2.equals(obj)) {
                                            zEquals = false;
                                        } else if (strOptString3.length() > 0) {
                                            zEquals = strOptString3.equals(c0922Iw.a);
                                        } else if (c6437nw.b()) {
                                            zEquals = false;
                                        } else {
                                            zEquals = true;
                                        }
                                    }
                                    if (zEquals) {
                                        nr2.d(new C4831hw(jSONObject.opt("from_device"), jSONObjectOptJSONObject.optString("call_id")));
                                        int iOptInt = jSONObjectOptJSONObject.optInt("seq", -1);
                                        if (iOptInt < 0 || iOptInt > nr2.L) {
                                            if (iOptInt >= 0) {
                                                nr2.L = iOptInt;
                                            }
                                            String strP0 = AbstractC5868ln2.p0(2000, AbstractC5868ln2.s0(jSONObjectOptJSONObject.optString("text")).toString());
                                            if (strP0.length() > 0 && jSONObjectOptJSONObject.optBoolean("final", true)) {
                                                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("cut", false);
                                                U("call line-in chars=" + strP0.length() + (zOptBoolean ? " cut" : ""));
                                                InterfaceC0555Fi0 interfaceC0555Fi0 = nr2.P;
                                                if (interfaceC0555Fi0 != null) {
                                                    interfaceC0555Fi0.j(strP0, Boolean.valueOf(zOptBoolean));
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case -1977616055:
                                if (strOptString2.equals("voice.call.wait")) {
                                    nr2.d(new C5901lw(jSONObjectOptJSONObject.optString("call_id"), jSONObjectOptJSONObject.optInt("eta_sec", 0)));
                                }
                                break;
                            case -1749629003:
                                if (strOptString2.equals("remote.control")) {
                                    String strOptString4 = jSONObjectOptJSONObject.optString("action");
                                    Context context = nr2.a;
                                    try {
                                        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                                        String lowerCase = AbstractC5868ln2.s0(strOptString4).toString().toLowerCase(Locale.ROOT);
                                        switch (lowerCase.hashCode()) {
                                            case -1097461934:
                                                if (!lowerCase.equals("locate")) {
                                                    strH = "Ye action samajh nahi aaya: ".concat(strOptString4);
                                                } else {
                                                    nr2.E(audioManager);
                                                    strH = "Phone zor se baj raha hai — dhoondo!";
                                                }
                                                break;
                                            case -1039745817:
                                                if (!lowerCase.equals("normal")) {
                                                    strH = "Ye action samajh nahi aaya: ".concat(strOptString4);
                                                } else {
                                                    audioManager.setRingerMode(2);
                                                    strH = "Phone ki sound wapas on kar di.";
                                                }
                                                break;
                                            case -902327211:
                                                if (!lowerCase.equals("silent")) {
                                                    strH = "Ye action samajh nahi aaya: ".concat(strOptString4);
                                                } else {
                                                    audioManager.setRingerMode(0);
                                                    strH = "Phone silent kar diya.";
                                                }
                                                break;
                                            case -331239923:
                                                if (!lowerCase.equals("battery")) {
                                                    strH = "Ye action samajh nahi aaya: ".concat(strOptString4);
                                                } else {
                                                    strH = "Phone ki battery " + ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4) + "% hai.";
                                                }
                                                break;
                                            case 3143097:
                                                if (!lowerCase.equals("find")) {
                                                    strH = "Ye action samajh nahi aaya: ".concat(strOptString4);
                                                } else {
                                                    nr2.E(audioManager);
                                                    strH = "Phone zor se baj raha hai — dhoondo!";
                                                }
                                                break;
                                            case 3500592:
                                                if (!lowerCase.equals("ring")) {
                                                    strH = "Ye action samajh nahi aaya: ".concat(strOptString4);
                                                } else {
                                                    nr2.E(audioManager);
                                                    strH = "Phone zor se baj raha hai — dhoondo!";
                                                }
                                                break;
                                            case 451310959:
                                                if (!lowerCase.equals("vibrate")) {
                                                    strH = "Ye action samajh nahi aaya: ".concat(strOptString4);
                                                } else {
                                                    audioManager.setRingerMode(1);
                                                    strH = "Phone vibrate pe kar diya.";
                                                }
                                                break;
                                            default:
                                                strH = "Ye action samajh nahi aaya: ".concat(strOptString4);
                                                break;
                                        }
                                    } catch (SecurityException unused) {
                                        strH = "Iske liye permission chahiye (Do Not Disturb access) — phone settings me de do.";
                                    } catch (Exception e) {
                                        strH = AbstractC1329Mu.h("Nahi kar payi: ", e.getMessage());
                                    }
                                    nr2.H(new JSONObject().put("to_device", jSONObject.opt("from_device")).put("type", "task.result").put("payload", new JSONObject().put("req_id", jSONObjectOptJSONObject.optString("req_id")).put("text", strH)));
                                }
                                break;
                            case -1610822232:
                                if (strOptString2.equals("voice.call.heartbeat")) {
                                    nr2.d(new C4295fw(jSONObject.opt("from_device"), jSONObjectOptJSONObject.optString("call_id"), jSONObjectOptJSONObject.optBoolean("muted", false), jSONObjectOptJSONObject.optBoolean("same_room", false)));
                                }
                                break;
                            case -1483159684:
                                if (strOptString2.equals("call.caps.ask")) {
                                    nr2.J(jSONObjectOptJSONObject.optString("req_id"), jSONObject.opt("from_device"), true);
                                }
                                break;
                            case -1191921992:
                                if (strOptString2.equals("voice.call.floor")) {
                                    Jf3 jf4 = nr2.B;
                                    Object objOpt3 = jSONObject.opt("from_device");
                                    String strOptString5 = jSONObjectOptJSONObject.optString("call_id");
                                    C0922Iw c0922Iw2 = jf4 instanceof C0922Iw ? (C0922Iw) jf4 : null;
                                    if (c0922Iw2 == null) {
                                        zEquals2 = false;
                                    } else {
                                        C6437nw c6437nw2 = c0922Iw2.d;
                                        if (objOpt3 == null || (obj2 = c6437nw2.a) == null || objOpt3.equals(obj2)) {
                                            zEquals2 = strOptString5.length() > 0 ? strOptString5.equals(c0922Iw2.a) : !c6437nw2.b();
                                        } else {
                                            zEquals2 = false;
                                        }
                                    }
                                    if (zEquals2) {
                                        nr2.d(new C4831hw(jSONObject.opt("from_device"), jSONObjectOptJSONObject.optString("call_id")));
                                        U("call floor-in " + jSONObjectOptJSONObject.optString("state") + " by=" + jSONObjectOptJSONObject.optString("by", "-"));
                                        InterfaceC0139Bi0 interfaceC0139Bi0 = nr2.W;
                                        if (interfaceC0139Bi0 != null) {
                                            interfaceC0139Bi0.k(jSONObjectOptJSONObject);
                                        }
                                    }
                                }
                                break;
                            case -1191916112:
                                if (strOptString2.equals("voice.call.flush") && nr1.v()) {
                                    Jf3 jf5 = nr2.B;
                                    Object objOpt4 = jSONObject.opt("from_device");
                                    String strOptString6 = jSONObjectOptJSONObject.optString("call_id");
                                    C0922Iw c0922Iw3 = jf5 instanceof C0922Iw ? (C0922Iw) jf5 : null;
                                    if (c0922Iw3 == null) {
                                        zEquals3 = false;
                                    } else {
                                        C6437nw c6437nw3 = c0922Iw3.d;
                                        if (objOpt4 != null && (obj3 = c6437nw3.a) != null && !objOpt4.equals(obj3)) {
                                            zEquals3 = false;
                                        } else if (strOptString6.length() > 0) {
                                            zEquals3 = strOptString6.equals(c0922Iw3.a);
                                        } else if (c6437nw3.b()) {
                                            zEquals3 = false;
                                        } else {
                                            zEquals3 = true;
                                        }
                                    }
                                    if (zEquals3 && (fv1 = nr2.E) != null) {
                                        ((BV1) fv1).h();
                                    }
                                }
                                break;
                            case -1135985638:
                                if (strOptString2.equals("voice.audio")) {
                                    Jf3 jf6 = nr2.B;
                                    Object objOpt5 = jSONObject.opt("from_device");
                                    String strOptString7 = jSONObjectOptJSONObject.optString("call_id");
                                    C0922Iw c0922Iw4 = jf6 instanceof C0922Iw ? (C0922Iw) jf6 : null;
                                    if (c0922Iw4 == null) {
                                        zEquals4 = false;
                                    } else {
                                        C6437nw c6437nw4 = c0922Iw4.d;
                                        if (objOpt5 != null && (obj4 = c6437nw4.a) != null && !objOpt5.equals(obj4)) {
                                            zEquals4 = false;
                                        } else if (strOptString7.length() > 0) {
                                            zEquals4 = strOptString7.equals(c0922Iw4.a);
                                        } else if (c6437nw4.b()) {
                                            zEquals4 = false;
                                        } else {
                                            zEquals4 = true;
                                        }
                                    }
                                    if (zEquals4) {
                                        nr2.d(new C4831hw(jSONObject.opt("from_device"), jSONObjectOptJSONObject.optString("call_id")));
                                        int iOptInt2 = jSONObjectOptJSONObject.optInt("sr", 0);
                                        nr2.S = (8000 > iOptInt2 || iOptInt2 >= 48001) ? nr1.r().equals("callee") ? 16000 : 24000 : iOptInt2;
                                        if (!nr2.Z) {
                                            nr2.Z = true;
                                            String strR = nr1.r();
                                            int i3 = nr2.S;
                                            String str2 = (8000 > iOptInt2 || iOptInt2 >= 48001) ? "inferred" : "labelled";
                                            StringBuilder sbL = AbstractC1329Mu.l("call first-in role=", i3, strR, " sr=", " ");
                                            sbL.append(str2);
                                            U(sbL.toString());
                                        }
                                        try {
                                            bArrDecode = Base64.decode(jSONObjectOptJSONObject.optString("pcm"), 2);
                                        } catch (Exception unused2) {
                                            bArrDecode = null;
                                        }
                                        if (bArrDecode != null) {
                                            if (!nr1.v()) {
                                                InterfaceC0139Bi0 interfaceC0139Bi1 = nr2.M;
                                                if (interfaceC0139Bi1 != null) {
                                                    interfaceC0139Bi1.k(bArrDecode);
                                                }
                                            } else {
                                                FV1 fv2 = nr2.E;
                                                if (fv2 != null) {
                                                    ((BV1) fv2).g(nr2.S, bArrDecode);
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case -736675561:
                                if (strOptString2.equals("file.ack")) {
                                    C5434kA1 c5434kA1 = (C5434kA1) nr2.n.getValue();
                                    c5770lR1.W = 5;
                                    if (c5434kA1.w(jSONObjectOptJSONObject, c5770lR1) == xu) {
                                        return xu;
                                    }
                                }
                                break;
                            case 737406826:
                                if (strOptString2.equals("file.offer")) {
                                    C5434kA1 c5434kA2 = (C5434kA1) nr2.n.getValue();
                                    Object objOpt6 = jSONObject.opt("from_device");
                                    c5770lR1.W = 4;
                                    if (c5434kA2.x(c5770lR1, objOpt6, jSONObjectOptJSONObject) == xu) {
                                        return xu;
                                    }
                                }
                                break;
                            case 1044567687:
                                if (strOptString2.equals("voice.call.end")) {
                                    nr2.d(new C3492cw(jSONObject.opt("from_device"), jSONObjectOptJSONObject.optString("call_id"), jSONObjectOptJSONObject.optString("reason")));
                                }
                                break;
                            case 1459415206:
                                if (strOptString2.equals("task.result")) {
                                    strOptString = jSONObjectOptJSONObject.optString("req_id");
                                    if (jSONObjectOptJSONObject.optJSONObject("job") != null) {
                                        try {
                                            HA1 ha1S = nr1.s();
                                            c5770lR1.R = nr2;
                                            c5770lR1.S = jSONObjectOptJSONObject;
                                            c5770lR1.T = strOptString;
                                            c5770lR1.W = 1;
                                            ha1S.getClass();
                                            Object objB = ha1S.b(new C2237Vn(strOptString, 11), c5770lR1);
                                            if (objB != xu) {
                                                objB = ug2;
                                            }
                                            if (objB == xu) {
                                                return xu;
                                            }
                                        } catch (Throwable unused3) {
                                        }
                                        jSONObject2 = jSONObjectOptJSONObject;
                                        jSONObjectOptJSONObject = jSONObject2;
                                        interfaceC4414gN = (InterfaceC4414gN) nr2.s.remove(strOptString);
                                        if (interfaceC4414gN != null) {
                                            ((C4682hN) interfaceC4414gN).j0(jSONObjectOptJSONObject);
                                        } else {
                                            c5911ly1 = (C5911ly1) nr2.t.remove(strOptString);
                                            if (c5911ly1 != null) {
                                                str = (String) c5911ly1.O;
                                                c5770lR1.R = null;
                                                c5770lR1.S = null;
                                                c5770lR1.T = null;
                                                c5770lR1.W = 2;
                                                if (nr2.y(str, jSONObjectOptJSONObject, c5770lR1) == xu) {
                                                    return xu;
                                                }
                                            }
                                        }
                                    } else {
                                        interfaceC4414gN = (InterfaceC4414gN) nr2.s.remove(strOptString);
                                        if (interfaceC4414gN != null) {
                                            ((C4682hN) interfaceC4414gN).j0(jSONObjectOptJSONObject);
                                        } else {
                                            c5911ly1 = (C5911ly1) nr2.t.remove(strOptString);
                                            if (c5911ly1 != null) {
                                                str = (String) c5911ly1.O;
                                                c5770lR1.R = null;
                                                c5770lR1.S = null;
                                                c5770lR1.T = null;
                                                c5770lR1.W = 2;
                                                if (nr2.y(str, jSONObjectOptJSONObject, c5770lR1) == xu) {
                                                    return xu;
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case 1553299420:
                                if (strOptString2.equals("voice.call.accept")) {
                                    nr2.d(new C3225bw(jSONObject.opt("from_device"), jSONObjectOptJSONObject.optString("call_id"), jSONObjectOptJSONObject.optString("mode", "call"), z(jSONObjectOptJSONObject)));
                                }
                                break;
                            case 1793061341:
                                if (strOptString2.equals("voice.call.invite")) {
                                    String strOptString8 = jSONObjectOptJSONObject.optString("mode", "call");
                                    if (AbstractC2894ag3.b(strOptString8, "ring")) {
                                        int iOptInt3 = jSONObjectOptJSONObject.optInt("ring_sec", 0);
                                        long jOptLong = jSONObjectOptJSONObject.optLong("ttl_ms", 0L);
                                        String strOptString9 = jSONObjectOptJSONObject.optString("kind", "");
                                        String strOptString10 = jSONObjectOptJSONObject.optString("persona", "");
                                        Double d = new Double(jSONObject.optDouble("ts", Double.NaN));
                                        kv1E = Mg3.e(iOptInt3, jOptLong, strOptString9, strOptString10, Double.isNaN(d.doubleValue()) ^ true ? d : null);
                                    } else {
                                        kv1E = null;
                                    }
                                    if (kv1E != null) {
                                        InterfaceC0035Ai0 interfaceC0035Ai0 = AbstractC7649sS1.a;
                                        InterfaceC0139Bi0 interfaceC0139Bi2 = AbstractC7649sS1.c;
                                        if (interfaceC0139Bi2 != null) {
                                            try {
                                                interfaceC0139Bi2.k(jSONObjectOptJSONObject.optString("call_id"));
                                                break;
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                    }
                                    nr2.d(new C4563gw(jSONObject.opt("from_device"), jSONObjectOptJSONObject.optString("call_id"), strOptString8, z(jSONObjectOptJSONObject), kv1E));
                                }
                                break;
                            case 2145046498:
                                if (strOptString2.equals("task.command")) {
                                    Object objOpt7 = jSONObject.opt("from_device");
                                    c5770lR1.W = 6;
                                    if (nr2.u(c5770lR1, objOpt7, jSONObjectOptJSONObject) == xu) {
                                        return xu;
                                    }
                                }
                                break;
                        }
                    } catch (Throwable unused5) {
                    }
                } else {
                    ug2 = ug3;
                }
                return ug2;
            case 1:
                String str3 = c5770lR1.T;
                jSONObject2 = c5770lR1.S;
                NR1 nr3 = c5770lR1.R;
                try {
                    Gg3.i(obj5);
                    break;
                } catch (Throwable unused6) {
                }
                strOptString = str3;
                nr2 = nr3;
                ug2 = ug3;
                jSONObjectOptJSONObject = jSONObject2;
                interfaceC4414gN = (InterfaceC4414gN) nr2.s.remove(strOptString);
                if (interfaceC4414gN != null) {
                    ((C4682hN) interfaceC4414gN).j0(jSONObjectOptJSONObject);
                } else {
                    c5911ly1 = (C5911ly1) nr2.t.remove(strOptString);
                    if (c5911ly1 != null) {
                        str = (String) c5911ly1.O;
                        c5770lR1.R = null;
                        c5770lR1.S = null;
                        c5770lR1.T = null;
                        c5770lR1.W = 2;
                        if (nr2.y(str, jSONObjectOptJSONObject, c5770lR1) == xu) {
                            return xu;
                        }
                    }
                }
                return ug2;
            case 2:
                Gg3.i(obj5);
                ug2 = ug3;
                return ug2;
            case 3:
            case 4:
            case 5:
            case 6:
                Gg3.i(obj5);
                ug2 = ug3;
                return ug2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static C6437nw z(JSONObject jSONObject) {
        return new C6437nw(null, jSONObject.optString("voice", ""), jSONObject.optString("speaker", ""), jSONObject.optString("brain", ""), jSONObject.optInt("proto", 0), jSONObject.optInt("hb_sec", 0), jSONObject.optBoolean("line_partial", false), 1);
    }

    public final void A(String str) {
        if (this.h) {
            U("reconnect (" + str + ")");
            synchronized (this.o) {
                try {
                    this.p++;
                    SD0 sd0 = this.q;
                    if (sd0 != null) {
                        sd0.g(null);
                    }
                    this.q = null;
                    HS2 hs2 = this.g;
                    if (hs2 != null) {
                        ((C7098qO1) hs2).c(1000, "relink");
                    }
                    this.g = null;
                    this.i = 1000L;
                } catch (Throwable th) {
                    throw th;
                }
            }
            P(false);
            j();
        }
    }

    public final String B() {
        Object nu1;
        BL1 bl1;
        try {
            List list = GL1.a;
            C2203Ve1 c2203Ve1E = C2203Ve1.o.e(this.a);
            synchronized (c2203Ve1E.e) {
                bl1 = c2203Ve1E.h().a;
            }
            nu1 = GL1.c(bl1, 3000);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = "";
        }
        String str = (String) nu1;
        String strI = this.c.i(30);
        if (!(!AbstractC8011tn2.o(str))) {
            str = null;
        }
        String strConcat = str != null ? "## Profile card (user ke baare me)\n".concat(str) : null;
        if (!(!AbstractC8011tn2.o(strI))) {
            strI = null;
        }
        String strQ = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{strConcat, strI}), "\n", null, null, null, 62);
        return AbstractC8011tn2.o(strQ) ? "(khaali)" : strQ;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable C(InterfaceC4174fU interfaceC4174fU) {
        C8985xR1 c8985xR1;
        Serializable nu1;
        C3809e62 c3809e62;
        if (interfaceC4174fU instanceof C8985xR1) {
            c8985xR1 = (C8985xR1) interfaceC4174fU;
            int i = c8985xR1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8985xR1.U = i - Integer.MIN_VALUE;
            } else {
                c8985xR1 = new C8985xR1(this, interfaceC4174fU);
            }
        } else {
            c8985xR1 = new C8985xR1(this, interfaceC4174fU);
        }
        Object obj = c8985xR1.S;
        XU xu = XU.O;
        int i2 = c8985xR1.U;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                C3809e62 c3809e63 = S72.g;
                S72 s72 = this.d;
                c8985xR1.R = c3809e63;
                c8985xR1.U = 1;
                Object objD = AbstractC7301r83.d(s72.f, c8985xR1);
                if (objD == xu) {
                    return xu;
                }
                c3809e62 = c3809e63;
                obj = objD;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3809e62 = c8985xR1.R;
                Gg3.i(obj);
            }
            String str = ((C4205fb1) obj).a0;
            c3809e62.getClass();
            QH0 qh0G = C3809e62.g(str);
            Set set = PH0.a;
            String str2 = qh0G.a;
            String str3 = qh0G.d;
            if (str2.equals("hinglish")) {
                nu1 = "Hinglish";
            } else {
                boolean zO = AbstractC8011tn2.o(str3);
                nu1 = str3;
                if (zO) {
                    nu1 = "Hinglish";
                }
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? "Hinglish" : nu1;
    }

    public final void D(String str, String str2) {
        AbstractC5030if3.f(this.A, null, 0, new CR1(this, str, str2, null), 3);
    }

    public final void E(AudioManager audioManager) {
        Context context = this.a;
        try {
            audioManager.setRingerMode(2);
            audioManager.setStreamVolume(2, audioManager.getStreamMaxVolume(2), 0);
        } catch (Exception unused) {
        }
        try {
            Uri actualDefaultRingtoneUri = RingtoneManager.getActualDefaultRingtoneUri(context, 1);
            if (actualDefaultRingtoneUri == null) {
                actualDefaultRingtoneUri = RingtoneManager.getDefaultUri(1);
            }
            Ringtone ringtone = RingtoneManager.getRingtone(context, actualDefaultRingtoneUri);
            ringtone.play();
            AbstractC5030if3.f(this.e, null, 0, new DR1(ringtone, null), 3);
        } catch (Exception unused2) {
        }
    }

    public final void G(int i, boolean z) {
        synchronized (this.o) {
            if (i != this.p) {
                return;
            }
            this.p++;
            this.g = null;
            P(false);
            if (this.h) {
                long j = this.i;
                long j2 = z ? 300000L : 15000L;
                long j3 = AbstractC9316yf3.j(j, 1L, j2);
                Long lValueOf = Long.valueOf(j3);
                Long lValueOf2 = Long.valueOf(AbstractC9316yf3.f(j3 * ((long) 2), j2));
                long jLongValue = lValueOf.longValue();
                this.i = lValueOf2.longValue();
                AbstractC5030if3.f(this.e, null, 0, new FR1(jLongValue, this, null), 3);
            }
        }
    }

    public final boolean H(JSONObject jSONObject) {
        HS2 hs2 = this.g;
        if (hs2 == null) {
            return false;
        }
        return ((C7098qO1) hs2).j(jSONObject.toString());
    }

    public final void I(int i, byte[] bArr) {
        Jf3 jf3 = this.B;
        C0922Iw c0922Iw = jf3 instanceof C0922Iw ? (C0922Iw) jf3 : null;
        if (c0922Iw == null || bArr.length == 0 || AbstractC2894ag3.b(c0922Iw.b, "ring")) {
            return;
        }
        if (!this.a0) {
            this.a0 = true;
            U("call first-out role=" + c0922Iw.f() + " sr=" + i);
        }
        H(new JSONObject().put("to_device", c0922Iw.d.a).put("type", "voice.audio").put("payload", new JSONObject().put("pcm", Base64.encodeToString(bArr, 2)).put("sr", i).put("call_id", c0922Iw.a)));
    }

    public final void J(String str, Object obj, boolean z) throws JSONException {
        Object nu1;
        Object nu2;
        if (this.v) {
            try {
                InterfaceC0035Ai0 interfaceC0035Ai0 = AbstractC0190Bv.a;
                boolean zA = AbstractC0190Bv.a(this.a);
                try {
                    nu2 = (Boolean) AbstractC0190Bv.a.a();
                    nu2.getClass();
                } catch (Throwable th) {
                    nu2 = new NU1(th);
                }
                Object obj2 = Boolean.FALSE;
                if (nu2 instanceof NU1) {
                    nu2 = obj2;
                }
                nu1 = new C0086Av(zA, ((Boolean) nu2).booleanValue());
            } catch (Throwable th2) {
                nu1 = new NU1(th2);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            C0086Av c0086Av = (C0086Av) nu1;
            if (c0086Av == null) {
                return;
            }
            if (z || !c0086Av.equals(this.G)) {
                InterfaceC0035Ai0 interfaceC0035Ai1 = AbstractC0190Bv.a;
                JSONObject jSONObjectP = AbstractC0094Ax.p("type", "call.caps");
                JSONObject jSONObjectPut = new JSONObject().put("ring", c0086Av.a).put("fsi", c0086Av.b).put("push", c0086Av.c).put("app_version", "5.2.73");
                if (str != null && str.length() != 0) {
                    jSONObjectPut.put("req_id", str);
                }
                JSONObject jSONObjectPut2 = jSONObjectP.put("payload", jSONObjectPut);
                if (obj == null || obj.equals(JSONObject.NULL)) {
                    jSONObjectPut2.put("to_platform", "pc");
                } else {
                    jSONObjectPut2.put("to_device", obj);
                }
                if (H(jSONObjectPut2)) {
                    this.G = c0086Av;
                    F("RING caps sent fsi=" + c0086Av.b + " push=" + c0086Av.c + ((str == null || str.length() == 0) ? "" : " (asked)"));
                }
            }
        }
    }

    public final void M(Object obj, String str) throws JSONException {
        Object nu1;
        boolean zBooleanValue;
        JSONObject jSONObjectPut = new JSONObject().put("to_device", obj).put("type", "voice.call.heartbeat");
        JSONObject jSONObjectPut2 = AbstractC0094Ax.p("call_id", str).put("seq", this.I.incrementAndGet());
        if (v()) {
            zBooleanValue = this.F;
        } else {
            try {
                Boolean bool = (Boolean) this.Q.a();
                bool.booleanValue();
                nu1 = bool;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Boolean bool2 = Boolean.FALSE;
            boolean z = nu1 instanceof NU1;
            Object obj2 = nu1;
            if (z) {
                obj2 = bool2;
            }
            zBooleanValue = ((Boolean) obj2).booleanValue();
        }
        H(jSONObjectPut.put("payload", jSONObjectPut2.put("muted", zBooleanValue).put("same_room", this.R)));
    }

    public final void N() {
        C4795hn c4795hn = this.D;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (c4795hn) {
            c4795hn.b = jElapsedRealtime;
        }
        H(new JSONObject().put("type", "ping"));
    }

    public final boolean O() {
        Object nu1;
        try {
            InterfaceC0035Ai0 interfaceC0035Ai0 = AbstractC7649sS1.a;
            nu1 = (String) AbstractC7649sS1.a.a();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        if (str == null) {
            return false;
        }
        InterfaceC0035Ai0 interfaceC0035Ai1 = AbstractC7649sS1.a;
        String string = AbstractC5868ln2.s0(str).toString();
        JSONObject jSONObjectPut = string.length() <= 4096 ? AbstractC0094Ax.p("type", "device.push_token").put("payload", AbstractC0094Ax.A("provider", "fcm", "token", string)) : null;
        if (jSONObjectPut == null) {
            return false;
        }
        return H(jSONObjectPut);
    }

    public final void P(boolean z) {
        this.v = z;
        C2544Yl2 c2544Yl2 = this.w;
        Boolean boolValueOf = Boolean.valueOf(z);
        c2544Yl2.getClass();
        c2544Yl2.j(null, boolValueOf);
        if (z) {
            return;
        }
        C4795hn c4795hn = this.D;
        synchronized (c4795hn) {
            c4795hn.d = null;
            c4795hn.a = 0L;
            c4795hn.b = 0L;
            c4795hn.c = -1L;
        }
        this.G = null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Q(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        IR1 ir1;
        TD0 td0;
        IA1 ia1E;
        IA1 ia1;
        String str2;
        NR1 nr1;
        String str3;
        if (interfaceC4174fU instanceof IR1) {
            ir1 = (IR1) interfaceC4174fU;
            int i = ir1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                ir1.W = i - Integer.MIN_VALUE;
            } else {
                ir1 = new IR1(this, interfaceC4174fU);
            }
        } else {
            ir1 = new IR1(this, interfaceC4174fU);
        }
        Object objB = ir1.U;
        XU xu = XU.O;
        int i2 = ir1.W;
        if (i2 == 0) {
            Gg3.i(objB);
            String strOptString = jSONObject.isNull("text") ? "" : jSONObject.optString("text");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("job");
            if (jSONObjectOptJSONObject == null) {
                td0 = null;
            } else {
                String strJ = AbstractC0094Ax.j("id", jSONObjectOptJSONObject);
                if (strJ.length() == 0) {
                    td0 = null;
                } else {
                    td0 = new TD0(strJ, jSONObjectOptJSONObject.optInt("steps", 0), AbstractC0094Ax.j("state", jSONObjectOptJSONObject));
                }
            }
            if (td0 != null && (ia1E = Pa3.e(td0.b)) != null) {
                if (!ia1E.P) {
                    HA1 ha1S = s();
                    ir1.R = strOptString;
                    ir1.S = ia1E;
                    ir1.W = 3;
                    ha1S.getClass();
                    Object objB2 = ha1S.b(new CA1(td0, str, strOptString, 0), ir1);
                    if (objB2 != xu) {
                        objB2 = UG2.a;
                    }
                    if (objB2 == xu) {
                        return xu;
                    }
                    ia1 = ia1E;
                    str2 = strOptString;
                    return new C6719oz1(str2, ia1);
                }
                HA1 ha1S2 = s();
                ir1.R = this;
                ir1.S = strOptString;
                ir1.T = td0;
                ir1.W = 1;
                if (ha1S2.d(td0, str, strOptString, ir1) == xu) {
                    return xu;
                }
                nr1 = this;
                str3 = strOptString;
                HA1 ha1S3 = nr1.s();
                String str4 = td0.a;
                ir1.R = str3;
                ir1.S = null;
                ir1.T = null;
                ir1.W = 2;
                ha1S3.getClass();
                objB = ha1S3.b(new C2237Vn(str4, 13), ir1);
                if (objB == xu) {
                    return xu;
                }
            }
            return new C6451nz1(strOptString);
        }
        if (i2 == 1) {
            TD0 td1 = ir1.T;
            String str5 = (String) ir1.S;
            nr1 = (NR1) ir1.R;
            Gg3.i(objB);
            td0 = td1;
            str3 = str5;
            HA1 ha1S4 = nr1.s();
            String str6 = td0.a;
            ir1.R = str3;
            ir1.S = null;
            ir1.T = null;
            ir1.W = 2;
            ha1S4.getClass();
            objB = ha1S4.b(new C2237Vn(str6, 13), ir1);
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ia1 = (IA1) ir1.S;
                str2 = (String) ir1.R;
                Gg3.i(objB);
                return new C6719oz1(str2, ia1);
            }
            str3 = (String) ir1.R;
            Gg3.i(objB);
        }
        return new C7255qz1(str3, (C9185yA1) objB);
    }

    public final void R() {
        if (this.h) {
            return;
        }
        this.h = true;
        if (this.r == null) {
            Object systemService = this.a.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                C8747wZ c8747wZ = new C8747wZ(this, 5);
                try {
                    connectivityManager.registerDefaultNetworkCallback(c8747wZ);
                    this.r = c8747wZ;
                } catch (Exception unused) {
                }
            }
        }
        j();
        AbstractC5030if3.f(this.e, null, 0, new JR1(this, null), 3);
    }

    public final void S() {
        this.h = false;
        Object systemService = this.a.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        C8747wZ c8747wZ = this.r;
        if (c8747wZ != null && connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(c8747wZ);
            } catch (Exception unused) {
            }
        }
        this.r = null;
        synchronized (this.o) {
            try {
                this.p++;
                SD0 sd0 = this.q;
                if (sd0 != null) {
                    sd0.g(null);
                }
                this.q = null;
                HS2 hs2 = this.g;
                if (hs2 != null) {
                    ((C7098qO1) hs2).c(1000, "bye");
                }
                this.g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        P(false);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x03cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:85:0x0372  */
    /* JADX WARN: Code duplicated, block: B:87:0x0388  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x03ce -> B:155:0x03dc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x0432 -> B:130:0x0461). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x032a -> B:83:0x036c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object T(java.lang.String r33, defpackage.C6783pC2 r34, defpackage.InterfaceC4174fU r35) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.NR1.T(java.lang.String, pC2, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0027  */
    public final JSONObject c(String str, String str2) throws JSONException {
        Object nu1;
        Object nu2;
        Object nu3;
        String str3;
        Jf3 jf3 = this.B;
        C0922Iw c0922Iw = jf3 instanceof C0922Iw ? (C0922Iw) jf3 : null;
        C6437nw c6437nw = c0922Iw != null ? c0922Iw.d : null;
        try {
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.T;
            if (interfaceC0139Bi0 != null) {
                if (c6437nw == null || (str3 = c6437nw.b) == null) {
                    str3 = null;
                } else {
                    if (!(str3.length() > 0)) {
                        str3 = null;
                    }
                }
                nu1 = (String) interfaceC0139Bi0.k(str3);
            } else {
                nu1 = null;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str4 = (String) nu1;
        if (str4 == null) {
            str4 = "";
        }
        try {
            InterfaceC0555Fi0 interfaceC0555Fi0 = this.U;
            if (interfaceC0555Fi0 != null) {
                String str5 = c6437nw != null ? c6437nw.c : null;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = c6437nw != null ? c6437nw.b : null;
                if (str6 == null) {
                    str6 = "";
                }
                nu2 = (String) interfaceC0555Fi0.j(str5, str6);
            } else {
                nu2 = null;
            }
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        String str7 = (String) nu2;
        JSONObject jSONObjectPut = AbstractC0094Ax.A("mode", str, "call_id", str2).put("voice", str4).put("speaker", str7 != null ? str7 : "");
        try {
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.V;
            nu3 = interfaceC0035Ai0 != null ? (String) interfaceC0035Ai0.a() : null;
        } catch (Throwable th3) {
            nu3 = new NU1(th3);
        }
        String str8 = (String) (nu3 instanceof NU1 ? null : nu3);
        if (str8 == null) {
            str8 = "live";
        }
        return jSONObjectPut.put("brain", str8).put("proto", 2).put("hb_sec", 5);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0313  */
    /* JADX WARN: Code duplicated, block: B:102:0x0315  */
    /* JADX WARN: Code duplicated, block: B:104:0x0319  */
    /* JADX WARN: Code duplicated, block: B:105:0x0322  */
    /* JADX WARN: Code duplicated, block: B:107:0x032b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x032d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0337  */
    /* JADX WARN: Code duplicated, block: B:111:0x034e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0352  */
    /* JADX WARN: Code duplicated, block: B:116:0x035b  */
    /* JADX WARN: Code duplicated, block: B:117:0x039d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x039f  */
    /* JADX WARN: Code duplicated, block: B:119:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:120:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:122:0x03df  */
    /* JADX WARN: Code duplicated, block: B:124:0x0434  */
    /* JADX WARN: Code duplicated, block: B:126:0x043f  */
    /* JADX WARN: Code duplicated, block: B:48:0x015f  */
    /* JADX WARN: Code duplicated, block: B:55:0x018c  */
    /* JADX WARN: Code duplicated, block: B:57:0x019c  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:68:0x020a  */
    /* JADX WARN: Code duplicated, block: B:69:0x021f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0224  */
    /* JADX WARN: Code duplicated, block: B:76:0x024f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0263  */
    /* JADX WARN: Code duplicated, block: B:79:0x0268  */
    /* JADX WARN: Code duplicated, block: B:81:0x0276  */
    /* JADX WARN: Code duplicated, block: B:83:0x027c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0283  */
    /* JADX WARN: Code duplicated, block: B:87:0x028e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0290  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:92:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:93:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x0301  */
    /* JADX WARN: Code duplicated, block: B:98:0x0309  */
    /* JADX WARN: Code duplicated, block: B:99:0x030b  */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x03df, please report this as an issue */
    public final C1649Pw d(Hf3 hf3) {
        Jf3 jf3;
        C1649Pw c1649PwP;
        C1649Pw c1649PwO;
        C0922Iw c0922IwE;
        boolean zEquals;
        boolean z;
        String str;
        boolean zEquals2;
        boolean zEquals3;
        boolean z2;
        ArrayList arrayList;
        boolean zBooleanValue;
        long j;
        long j2;
        C5365jw c5365jw;
        String str2;
        Jf3 jf4;
        C1649Pw c1649PwB;
        C0922Iw c0922Iw;
        Jf3 jf5;
        C1649Pw c1649PwB2;
        Object nu1;
        Jf3 jf6 = this.B;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C4561gv1 c4561gv1 = this.H;
        C2921an c2921an = C2921an.a0;
        boolean z3 = jf6 instanceof C1233Lw;
        if (z3) {
            c1649PwO = Ng3.o((C1233Lw) jf6, hf3, jElapsedRealtime, c4561gv1);
            jf3 = jf6;
        } else {
            boolean z4 = hf3 instanceof C4563gw;
            C1026Jw c1026Jw = C1026Jw.a;
            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) c4561gv1.f;
            if (z4) {
                C4563gw c4563gw = (C4563gw) hf3;
                if (AbstractC2894ag3.b(c4563gw.f, "ring")) {
                    KV1 kv1 = c4563gw.h;
                    if (kv1 == null) {
                        kv1 = new KV1(0, 0L, (String) null, (String) null, (Long) null, 63);
                    }
                    String str3 = c4563gw.e;
                    if (str3.length() == 0) {
                        c1649PwB2 = new C1649Pw(jf6, Collections.singletonList(new C2685Zv("RING invite without call_id: dropped")), 4);
                    } else {
                        boolean z5 = kv1.f;
                        if (!z5 || jf6.equals(c1026Jw)) {
                            if (z3) {
                                c1649PwB2 = Ng3.o((C1233Lw) jf6, c4563gw, jElapsedRealtime, c4561gv1);
                            } else if (jf6.equals(c1026Jw)) {
                                String str4 = z5 ? null : (String) interfaceC0139Bi0.k(str3);
                                if (str4 == null) {
                                    c1649PwB2 = Ng3.d(new C1233Lw(c4563gw.e, C6437nw.a(c4563gw.g, c4563gw.d, null, null, null, 0, 0, false, 126), kv1, jElapsedRealtime, jElapsedRealtime, 130928), jElapsedRealtime, c4561gv1);
                                    jf5 = jf6;
                                } else if (str4.length() <= 0 || str4.equals("-")) {
                                    jf5 = jf6;
                                    c1649PwB2 = new C1649Pw(jf5, Collections.singletonList(new C2685Zv(AbstractC6079mb1.e("RING repeat invite id=", str3, ": rung once already"))), 4);
                                } else {
                                    jf5 = jf6;
                                    c1649PwB2 = new C1649Pw(jf5, AbstractC6820pM.i(new C2269Vv(c4563gw.d, "pc", str3, str4), new C2685Zv(AbstractC6079mb1.f("RING repeat invite id=", str3, " after its end: told ", str4, " again"))), 4);
                                }
                            } else {
                                jf5 = jf6;
                                if (jf5 instanceof C0922Iw) {
                                    C0922Iw c0922Iw2 = (C0922Iw) jf5;
                                    if (AbstractC2894ag3.b(c0922Iw2.b, "ring")) {
                                        String str5 = c0922Iw2.a;
                                        if (AbstractC2894ag3.b(str5, str3)) {
                                            c1649PwB2 = new C1649Pw(jf5, c0922Iw2.l ? Q50.O : Collections.singletonList(new C2165Uv(c0922Iw2.d.a, str5, "ring")), 4);
                                        } else {
                                            c1649PwB2 = Ng3.b(jf5, c4563gw.d, c4563gw.e, "app call up role=".concat(c0922Iw2.f()), true);
                                        }
                                    } else {
                                        c1649PwB2 = Ng3.b(jf5, c4563gw.d, c4563gw.e, "app call up role=".concat(c0922Iw2.f()), true);
                                    }
                                } else {
                                    if (!(jf5 instanceof C1130Kw)) {
                                        throw new C6288nN();
                                    }
                                    c1649PwB2 = Ng3.b(jf5, c4563gw.d, c4563gw.e, "app call ringing out", true);
                                }
                            }
                            c1649PwO = c1649PwB2;
                            jf3 = jf5;
                        } else {
                            c1649PwB2 = new C1649Pw(jf6, Collections.singletonList(new C2685Zv("RING local test refused: a call is up")), 4);
                        }
                    }
                    jf5 = jf6;
                    c1649PwO = c1649PwB2;
                    jf3 = jf5;
                } else if (hf3 instanceof C5365jw) {
                    c5365jw = (C5365jw) hf3;
                    str2 = c5365jw.e;
                    if (str2.length() == 0) {
                        c1649PwB = new C1649Pw(jf6, Collections.singletonList(new C2685Zv("RING push without call_id: dropped")), 4);
                    } else {
                        if (z3) {
                            c1649PwB = Ng3.o((C1233Lw) jf6, c5365jw, jElapsedRealtime, c4561gv1);
                        } else if (jf6.equals(c1026Jw)) {
                            jf4 = jf6;
                            if (jf4 instanceof C0922Iw) {
                                c0922Iw = (C0922Iw) jf4;
                                if (AbstractC2894ag3.b(c0922Iw.b, "ring") || !AbstractC2894ag3.b(c0922Iw.a, str2)) {
                                    c1649PwB = Ng3.b(jf4, c5365jw.d, c5365jw.e, "push during an app call role=".concat(c0922Iw.f()), true);
                                } else {
                                    c1649PwB = new C1649Pw(jf4, Collections.singletonList(new C2685Zv(AbstractC6079mb1.e("RING push repeat id=", str2, ": already picked up"))), 4);
                                }
                            } else {
                                if (jf4 instanceof C1130Kw) {
                                    throw new C6288nN();
                                }
                                c1649PwB = Ng3.b(jf4, c5365jw.d, c5365jw.e, "push while an app call rings out", true);
                            }
                        } else if (((String) interfaceC0139Bi0.k(str2)) == null) {
                            jf4 = jf6;
                            c1649PwB = Ng3.d(new C1233Lw(c5365jw.e, new C6437nw(c5365jw.d, null, null, null, 0, 0, false, 126), KV1.a(c5365jw.f, 0L, null, 15), jElapsedRealtime, 0L, 130992), jElapsedRealtime, c4561gv1);
                        } else {
                            jf4 = jf6;
                            c1649PwB = new C1649Pw(jf4, Collections.singletonList(new C2685Zv(AbstractC6079mb1.e("RING push repeat id=", str2, ": rung once already"))), 4);
                        }
                        c1649PwO = c1649PwB;
                        jf3 = jf4;
                    }
                    jf4 = jf6;
                    c1649PwO = c1649PwB;
                    jf3 = jf4;
                } else {
                    if (jf6 instanceof C0922Iw) {
                        c0922IwE = (C0922Iw) jf6;
                        if (AbstractC2894ag3.b(c0922IwE.b, "ring")) {
                            if (z4) {
                                C4563gw c4563gw2 = (C4563gw) hf3;
                                c1649PwP = Ng3.b(c0922IwE, c4563gw2.d, c4563gw2.e, "a call during the handset call", false);
                            } else {
                                zEquals = hf3.equals(C3759dw.e);
                                z = c0922IwE.l;
                                str = c0922IwE.a;
                                if (zEquals) {
                                    List listF = Ng3.f(c0922IwE.d.a, str, "gsm_call", z);
                                    C2685Zv c2685Zv = new C2685Zv(AbstractC6079mb1.e("RING handset ended id=", str, ": a GSM call came in"));
                                    boolean z6 = c0922IwE.l;
                                    c1649PwP = new C1649Pw(c1026Jw, AbstractC6552oM.c0(AbstractC6820pM.i(c2685Zv, new C2061Tv("ended", c0922IwE.a, "gsm_call", false, null, z6, !z6, 24)), listF), 4);
                                } else {
                                    if (hf3.equals(C3759dw.f)) {
                                        zEquals2 = true;
                                    } else {
                                        zEquals2 = hf3.equals(C3759dw.g);
                                    }
                                    if (zEquals2) {
                                        zEquals3 = true;
                                    } else {
                                        zEquals3 = hf3.equals(C3759dw.h);
                                    }
                                    if (zEquals3) {
                                        z2 = true;
                                    } else {
                                        z2 = hf3 instanceof C5097iw;
                                    }
                                    if (z2) {
                                        c1649PwP = new C1649Pw(c0922IwE, (List) null, 6);
                                    } else if (hf3.equals(C3759dw.i)) {
                                        jf3 = jf6;
                                        c1649PwP = Ng3.a(c0922IwE, If3.p(c0922IwE, hf3, jElapsedRealtime, c2921an));
                                    } else if (z) {
                                        c1649PwP = Ng3.a(c0922IwE, If3.q(c0922IwE, jElapsedRealtime));
                                    } else {
                                        arrayList = new ArrayList();
                                        zBooleanValue = ((Boolean) ((InterfaceC0035Ai0) c4561gv1.b).a()).booleanValue();
                                        j = c0922IwE.m;
                                        if (zBooleanValue) {
                                            jf3 = jf6;
                                            if (j != 0) {
                                                c0922IwE = C0922Iw.e(c0922IwE, null, false, null, 0L, false, false, 0, 0L, null, 0L, 4095);
                                                arrayList.add(new C2685Zv("RING relay back after " + (jElapsedRealtime - j) + "ms id=" + str));
                                            }
                                        } else {
                                            if (j == 0) {
                                                j = jElapsedRealtime;
                                            }
                                            j2 = jElapsedRealtime - j;
                                            if (j2 > 8000) {
                                                StringBuilder sbM = AbstractC0094Ax.m("RING handset ended id=", str, ": relay down ", j2);
                                                sbM.append("ms");
                                                c1649PwP = new C1649Pw(c1026Jw, AbstractC6820pM.i(new C2685Zv(sbM.toString()), new C2061Tv("ended", c0922IwE.a, "relay_lost", false, null, false, false, 120)), 4);
                                            } else if (j == 0) {
                                                C0922Iw c0922IwE2 = C0922Iw.e(c0922IwE, null, false, null, 0L, false, false, 0, 0L, null, jElapsedRealtime, 4095);
                                                arrayList.add(new C2685Zv(AbstractC1329Mu.h("RING relay down during the call id=", str)));
                                                c0922IwE = c0922IwE2;
                                                jf3 = jf6;
                                            } else {
                                                jf3 = jf6;
                                            }
                                        }
                                        C1649Pw c1649PwA = Ng3.a(c0922IwE, If3.q(c0922IwE, jElapsedRealtime));
                                        c1649PwP = new C1649Pw(c1649PwA.a, AbstractC6552oM.c0(c1649PwA.b, arrayList), c1649PwA.c);
                                    }
                                }
                            }
                            jf3 = jf6;
                        } else {
                            jf3 = jf6;
                            c1649PwP = If3.p(jf3, hf3, jElapsedRealtime, c2921an);
                        }
                    } else {
                        jf3 = jf6;
                        c1649PwP = If3.p(jf3, hf3, jElapsedRealtime, c2921an);
                    }
                    c1649PwO = c1649PwP;
                }
            } else if (hf3 instanceof C5365jw) {
                c5365jw = (C5365jw) hf3;
                str2 = c5365jw.e;
                if (str2.length() == 0) {
                    c1649PwB = new C1649Pw(jf6, Collections.singletonList(new C2685Zv("RING push without call_id: dropped")), 4);
                } else {
                    if (z3) {
                        c1649PwB = Ng3.o((C1233Lw) jf6, c5365jw, jElapsedRealtime, c4561gv1);
                    } else if (jf6.equals(c1026Jw)) {
                        jf4 = jf6;
                        if (jf4 instanceof C0922Iw) {
                            c0922Iw = (C0922Iw) jf4;
                            if (AbstractC2894ag3.b(c0922Iw.b, "ring")) {
                                c1649PwB = Ng3.b(jf4, c5365jw.d, c5365jw.e, "push during an app call role=".concat(c0922Iw.f()), true);
                            } else {
                                c1649PwB = Ng3.b(jf4, c5365jw.d, c5365jw.e, "push during an app call role=".concat(c0922Iw.f()), true);
                            }
                        } else {
                            if (jf4 instanceof C1130Kw) {
                                throw new C6288nN();
                            }
                            c1649PwB = Ng3.b(jf4, c5365jw.d, c5365jw.e, "push while an app call rings out", true);
                        }
                    } else if (((String) interfaceC0139Bi0.k(str2)) == null) {
                        jf4 = jf6;
                        c1649PwB = Ng3.d(new C1233Lw(c5365jw.e, new C6437nw(c5365jw.d, null, null, null, 0, 0, false, 126), KV1.a(c5365jw.f, 0L, null, 15), jElapsedRealtime, 0L, 130992), jElapsedRealtime, c4561gv1);
                    } else {
                        jf4 = jf6;
                        c1649PwB = new C1649Pw(jf4, Collections.singletonList(new C2685Zv(AbstractC6079mb1.e("RING push repeat id=", str2, ": rung once already"))), 4);
                    }
                    c1649PwO = c1649PwB;
                    jf3 = jf4;
                }
                jf4 = jf6;
                c1649PwO = c1649PwB;
                jf3 = jf4;
            } else {
                if (jf6 instanceof C0922Iw) {
                    c0922IwE = (C0922Iw) jf6;
                    if (AbstractC2894ag3.b(c0922IwE.b, "ring")) {
                        if (z4) {
                            C4563gw c4563gw3 = (C4563gw) hf3;
                            c1649PwP = Ng3.b(c0922IwE, c4563gw3.d, c4563gw3.e, "a call during the handset call", false);
                        } else {
                            zEquals = hf3.equals(C3759dw.e);
                            z = c0922IwE.l;
                            str = c0922IwE.a;
                            if (zEquals) {
                                List listF2 = Ng3.f(c0922IwE.d.a, str, "gsm_call", z);
                                C2685Zv c2685Zv2 = new C2685Zv(AbstractC6079mb1.e("RING handset ended id=", str, ": a GSM call came in"));
                                boolean z7 = c0922IwE.l;
                                c1649PwP = new C1649Pw(c1026Jw, AbstractC6552oM.c0(AbstractC6820pM.i(c2685Zv2, new C2061Tv("ended", c0922IwE.a, "gsm_call", false, null, z7, !z7, 24)), listF2), 4);
                            } else {
                                if (hf3.equals(C3759dw.f)) {
                                    zEquals2 = true;
                                } else {
                                    zEquals2 = hf3.equals(C3759dw.g);
                                }
                                if (zEquals2) {
                                    zEquals3 = true;
                                } else {
                                    zEquals3 = hf3.equals(C3759dw.h);
                                }
                                if (zEquals3) {
                                    z2 = true;
                                } else {
                                    z2 = hf3 instanceof C5097iw;
                                }
                                if (z2) {
                                    c1649PwP = new C1649Pw(c0922IwE, (List) null, 6);
                                } else if (hf3.equals(C3759dw.i)) {
                                    jf3 = jf6;
                                    c1649PwP = Ng3.a(c0922IwE, If3.p(c0922IwE, hf3, jElapsedRealtime, c2921an));
                                } else if (z) {
                                    c1649PwP = Ng3.a(c0922IwE, If3.q(c0922IwE, jElapsedRealtime));
                                } else {
                                    arrayList = new ArrayList();
                                    zBooleanValue = ((Boolean) ((InterfaceC0035Ai0) c4561gv1.b).a()).booleanValue();
                                    j = c0922IwE.m;
                                    if (zBooleanValue) {
                                        if (j == 0) {
                                            j = jElapsedRealtime;
                                        }
                                        j2 = jElapsedRealtime - j;
                                        if (j2 > 8000) {
                                            StringBuilder sbM2 = AbstractC0094Ax.m("RING handset ended id=", str, ": relay down ", j2);
                                            sbM2.append("ms");
                                            c1649PwP = new C1649Pw(c1026Jw, AbstractC6820pM.i(new C2685Zv(sbM2.toString()), new C2061Tv("ended", c0922IwE.a, "relay_lost", false, null, false, false, 120)), 4);
                                        } else if (j == 0) {
                                            C0922Iw c0922IwE3 = C0922Iw.e(c0922IwE, null, false, null, 0L, false, false, 0, 0L, null, jElapsedRealtime, 4095);
                                            arrayList.add(new C2685Zv(AbstractC1329Mu.h("RING relay down during the call id=", str)));
                                            c0922IwE = c0922IwE3;
                                            jf3 = jf6;
                                        } else {
                                            jf3 = jf6;
                                        }
                                    } else {
                                        jf3 = jf6;
                                        if (j != 0) {
                                            c0922IwE = C0922Iw.e(c0922IwE, null, false, null, 0L, false, false, 0, 0L, null, 0L, 4095);
                                            arrayList.add(new C2685Zv("RING relay back after " + (jElapsedRealtime - j) + "ms id=" + str));
                                        }
                                    }
                                    C1649Pw c1649PwA2 = Ng3.a(c0922IwE, If3.q(c0922IwE, jElapsedRealtime));
                                    c1649PwP = new C1649Pw(c1649PwA2.a, AbstractC6552oM.c0(c1649PwA2.b, arrayList), c1649PwA2.c);
                                }
                            }
                        }
                        jf3 = jf6;
                    } else {
                        jf3 = jf6;
                        c1649PwP = If3.p(jf3, hf3, jElapsedRealtime, c2921an);
                    }
                } else {
                    jf3 = jf6;
                    c1649PwP = If3.p(jf3, hf3, jElapsedRealtime, c2921an);
                }
                c1649PwO = c1649PwP;
            }
        }
        this.B = c1649PwO.a;
        if ((jf3 instanceof C1026Jw) && !(c1649PwO.a instanceof C1026Jw)) {
            C2020Tk2 c2020Tk2 = this.C;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            this.C = AbstractC5030if3.f(this.A, null, 0, new LR1(this, null), 3);
        }
        for (AbstractC2957aw abstractC2957aw : c1649PwO.b) {
            try {
                i(abstractC2957aw);
                nu1 = UG2.a;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Throwable thA = OU1.a(nu1);
            if (thA != null) {
                U("call effect failed " + abstractC2957aw.getClass().getSimpleName() + ": " + thA.getClass().getSimpleName());
            }
        }
        return c1649PwO;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, String str2, long j, InterfaceC4174fU interfaceC4174fU) {
        ZQ1 zq1;
        String string;
        Object objQ;
        NR1 nr1;
        String str3;
        String str4;
        if (interfaceC4174fU instanceof ZQ1) {
            zq1 = (ZQ1) interfaceC4174fU;
            int i = zq1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                zq1.W = i - Integer.MIN_VALUE;
            } else {
                zq1 = new ZQ1(this, interfaceC4174fU);
            }
        } else {
            zq1 = new ZQ1(this, interfaceC4174fU);
        }
        Object objQ2 = zq1.U;
        XU xu = XU.O;
        int i2 = zq1.W;
        if (i2 == 0) {
            Gg3.i(objQ2);
            if (this.g == null) {
                return new C7790sz1("PC abhi connected nahi hai (relay offline).");
            }
            string = UUID.randomUUID().toString();
            C4682hN c4682hNA = Th3.a();
            this.s.put(string, c4682hNA);
            if (!H(new JSONObject().put("to_platform", str2).put("type", "task.command").put("payload", AbstractC0094Ax.A("text", str, "req_id", string).put("jobs", 1)))) {
                this.s.remove(string);
                return new C7790sz1("Message bhej nahi paya (relay offline).");
            }
            C2826aR1 c2826aR1 = new C2826aR1(c4682hNA, null);
            zq1.R = this;
            zq1.S = str;
            zq1.T = string;
            zq1.W = 1;
            objQ = AbstractC6885pb3.q(j, c2826aR1, zq1);
            if (objQ == xu) {
                return xu;
            }
            nr1 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        Gg3.i(objQ2);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = zq1.T;
                str3 = zq1.S;
                nr1 = zq1.R;
                try {
                    Gg3.i(objQ2);
                } catch (Throwable unused) {
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Set setEntrySet = nr1.t.entrySet();
                final C1873Sa c1873Sa = new C1873Sa(15, jCurrentTimeMillis);
                setEntrySet.removeIf(new Predicate() { // from class: RQ1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ((Boolean) c1873Sa.k(obj)).booleanValue();
                    }
                });
                nr1.t.put(str4, new C5911ly1(str3, new Long(jCurrentTimeMillis)));
                return new C7522rz1();
            }
            String str5 = zq1.T;
            String str6 = zq1.S;
            nr1 = zq1.R;
            Gg3.i(objQ2);
            string = str5;
            str = str6;
            objQ = objQ2;
        }
        JSONObject jSONObject = (JSONObject) objQ;
        if (jSONObject != null) {
            zq1.R = null;
            zq1.S = null;
            zq1.T = null;
            zq1.W = 3;
            objQ2 = nr1.Q(str, jSONObject, zq1);
            return objQ2 == xu ? xu : objQ2;
        }
        nr1.s.remove(string);
        try {
            HA1 ha1S = nr1.s();
            zq1.R = nr1;
            zq1.S = str;
            zq1.T = string;
            zq1.W = 2;
            if (ha1S.c(string, zq1) == xu) {
                return xu;
            }
        } catch (Throwable unused2) {
        }
        str3 = str;
        str4 = string;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Set setEntrySet2 = nr1.t.entrySet();
        final C1873Sa c1873Sa2 = new C1873Sa(15, jCurrentTimeMillis2);
        setEntrySet2.removeIf(new Predicate() { // from class: RQ1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Boolean) c1873Sa2.k(obj)).booleanValue();
            }
        });
        nr1.t.put(str4, new C5911ly1(str3, new Long(jCurrentTimeMillis2)));
        return new C7522rz1();
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0121  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object f(String str, String str2, long j, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C3094bR1 c3094bR1;
        String str3;
        long j2;
        NR1 nr1;
        String str4;
        NR1 nr2;
        InterfaceC4414gN interfaceC4414gN;
        String str5 = str;
        if (interfaceC4174fU instanceof C3094bR1) {
            c3094bR1 = (C3094bR1) interfaceC4174fU;
            int i = c3094bR1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3094bR1.X = i - Integer.MIN_VALUE;
            } else {
                c3094bR1 = new C3094bR1(this, interfaceC4174fU);
            }
        } else {
            c3094bR1 = new C3094bR1(this, interfaceC4174fU);
        }
        C3094bR1 c3094bR2 = c3094bR1;
        Object objB = c3094bR2.V;
        XU xu = XU.O;
        int i2 = c3094bR2.X;
        if (i2 == 0) {
            Gg3.i(objB);
            HA1 ha1S = s();
            c3094bR2.R = this;
            c3094bR2.S = str5;
            c3094bR2.T = str2;
            c3094bR2.U = j;
            c3094bR2.X = 1;
            ha1S.getClass();
            objB = ha1S.b(new C2237Vn(str5, 15), c3094bR2);
            if (objB == xu) {
                return xu;
            }
            str3 = str2;
            j2 = j;
            nr1 = this;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    Gg3.i(objB);
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4414gN = (InterfaceC4414gN) c3094bR2.T;
                str4 = c3094bR2.S;
                nr2 = c3094bR2.R;
                try {
                    Gg3.i(objB);
                    AbstractC8058tz1 abstractC8058tz1 = (AbstractC8058tz1) objB;
                    ((C4682hN) interfaceC4414gN).j0(abstractC8058tz1);
                    if (str4.length() > 0) {
                        nr2.u.remove(str4, interfaceC4414gN);
                    }
                    return abstractC8058tz1;
                } catch (Throwable th) {
                    th = th;
                    try {
                        ((C4682hN) interfaceC4414gN).v0(th);
                        throw th;
                    } catch (Throwable th2) {
                        if (str4.length() > 0) {
                            nr2.u.remove(str4, interfaceC4414gN);
                        }
                        throw th2;
                    }
                }
            }
            long j3 = c3094bR2.U;
            String str6 = (String) c3094bR2.T;
            String str7 = c3094bR2.S;
            NR1 nr3 = c3094bR2.R;
            Gg3.i(objB);
            j2 = j3;
            nr1 = nr3;
            str3 = str6;
            str5 = str7;
        }
        C9185yA1 c9185yA1 = (C9185yA1) objB;
        if (c9185yA1 != null) {
            return new C6987pz1(c9185yA1);
        }
        StringBuilder sb = new StringBuilder(str5.length());
        String lowerCase = str5.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = false;
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = lowerCase.charAt(i3);
            if (Character.isLetterOrDigit(cCharAt)) {
                if (z && sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(cCharAt);
                z = false;
            } else {
                z = true;
            }
        }
        String string = sb.toString();
        C4682hN c4682hNA = Th3.a();
        InterfaceC4414gN interfaceC4414gN2 = string.length() == 0 ? null : (InterfaceC4414gN) nr1.u.putIfAbsent(string, c4682hNA);
        if (interfaceC4414gN2 != null) {
            c3094bR2.R = null;
            c3094bR2.S = null;
            c3094bR2.T = null;
            c3094bR2.X = 2;
            objB = ((C4682hN) interfaceC4414gN2).A(c3094bR2);
            return objB == xu ? xu : objB;
        }
        try {
            c3094bR2.R = nr1;
            c3094bR2.S = string;
            c3094bR2.T = c4682hNA;
            c3094bR2.X = 3;
            Object objE = nr1.e(str5, str3, j2, c3094bR2);
            if (objE == xu) {
                return xu;
            }
            str4 = string;
            nr2 = nr1;
            interfaceC4414gN = c4682hNA;
            objB = objE;
            AbstractC8058tz1 abstractC8058tz2 = (AbstractC8058tz1) objB;
            ((C4682hN) interfaceC4414gN).j0(abstractC8058tz2);
            if (str4.length() > 0) {
                nr2.u.remove(str4, interfaceC4414gN);
            }
            return abstractC8058tz2;
        } catch (Throwable th3) {
            th = th3;
            str4 = string;
            nr2 = nr1;
            interfaceC4414gN = c4682hNA;
            ((C4682hN) interfaceC4414gN).v0(th);
            throw th;
        }
    }

    public final C6783pC2 g() {
        Context context = this.a;
        QQ0 qq0 = new QQ0(context);
        C3038bD1 c3038bD1 = new C3038bD1(context);
        C7658sU2 c7658sU2 = new C7658sU2(context, null);
        C5531kY2 c5531kY2 = new C5531kY2(context);
        C7675sZ c7675sZ = new C7675sZ(null, context);
        C3466cp1 c3466cp1 = new C3466cp1(context);
        C8516vg2 c8516vg2 = new C8516vg2(context, 4);
        C8516vg2 c8516vg3 = new C8516vg2(context, 5);
        C4994iY c4994iY = new C4994iY(context);
        C8516vg2 c8516vg4 = new C8516vg2(context, 1);
        AJ2 aj2 = new AJ2(context);
        C8516vg2 c8516vg5 = new C8516vg2(context, 10);
        HashMap map = S12.b;
        InterfaceC3035bC2[] interfaceC3035bC2Arr = {c3038bD1, c7658sU2, c5531kY2, c7675sZ, c3466cp1, c8516vg2, c8516vg3, c4994iY, c8516vg4, aj2, c8516vg5, new OS2(context, C0715Gw0.d("", "", "", "auto")), new C0328Dd1(context), new C0976Jj1(context), new C8516vg2(context, 9), new C1268Me2(context), new C6624od0(context), new AV0(this.c, context, (InterfaceC0659Gi0) null), qq0, new QR2(qq0)};
        InterfaceC4174fU interfaceC4174fU = null;
        return new C6783pC2(AbstractC6820pM.i(interfaceC3035bC2Arr), new C5724lG(this, interfaceC4174fU, 5), new C4923iG0(this, interfaceC4174fU, 3), null, C8823wp2.Z, C2288Vz2.a0, C2288Vz2.b0);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:49:0x0143 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0147  */
    /* JADX WARN: Code duplicated, block: B:55:0x0151  */
    /* JADX WARN: Code duplicated, block: B:58:0x015d  */
    /* JADX WARN: Code duplicated, block: B:59:0x015f  */
    /* JADX WARN: Code duplicated, block: B:62:0x016c  */
    /* JADX WARN: Code duplicated, block: B:66:0x019b  */
    /* JADX WARN: Code duplicated, block: B:68:0x019f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object h(String str, long j, InterfaceC4174fU interfaceC4174fU) {
        C3629dR1 c3629dR1;
        long j2;
        NR1 nr1;
        long j3;
        NR1 nr2;
        String str2;
        String str3;
        JSONObject jSONObject;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        String strJ;
        TD0 td0;
        Object objB;
        String str4;
        HA1 ha1S;
        IA1 ia1E;
        String str5 = str;
        if (interfaceC4174fU instanceof C3629dR1) {
            c3629dR1 = (C3629dR1) interfaceC4174fU;
            int i = c3629dR1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3629dR1.X = i - Integer.MIN_VALUE;
            } else {
                c3629dR1 = new C3629dR1(this, interfaceC4174fU);
            }
        } else {
            c3629dR1 = new C3629dR1(this, interfaceC4174fU);
        }
        Object obj = c3629dR1.V;
        XU xu = XU.O;
        int i2 = c3629dR1.X;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                if (str5 != null) {
                    HA1 ha1S2 = s();
                    c3629dR1.R = this;
                    c3629dR1.S = str5;
                    j2 = j;
                    c3629dR1.U = j2;
                    c3629dR1.X = 1;
                    ha1S2.getClass();
                    if (ha1S2.b(new C2237Vn(str5, 17), c3629dR1) == xu) {
                        return xu;
                    }
                } else {
                    j2 = j;
                }
                nr1 = this;
                j3 = j2;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            Gg3.i(obj);
                            return C9130xz1.a;
                        }
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        td0 = (TD0) c3629dR1.S;
                        str4 = (String) c3629dR1.R;
                        Gg3.i(obj);
                        ia1E = td0 != null ? Pa3.e(td0.b) : null;
                        if (td0 == null) {
                            return new C8326uz1(str4);
                        }
                        return (ia1E != null || ia1E.P) ? new C8862wz1(str4) : new C8594vz1(str4);
                    }
                    str3 = c3629dR1.T;
                    str2 = (String) c3629dR1.S;
                    nr2 = (NR1) c3629dR1.R;
                    Gg3.i(obj);
                    jSONObject = (JSONObject) obj;
                    if (jSONObject == null) {
                        nr2.s.remove(str3);
                        AbstractC5030if3.f(nr2.e, null, 0, new C4164fR1(null, nr2, str2), 3);
                        ha1S = nr2.s();
                        c3629dR1.R = null;
                        c3629dR1.S = null;
                        c3629dR1.T = null;
                        c3629dR1.X = 3;
                        if (ha1S.c(str3, c3629dR1) == xu) {
                            return xu;
                        }
                        return C9130xz1.a;
                    }
                    strOptString = jSONObject.isNull("text") ? "" : jSONObject.optString("text");
                    jSONObjectOptJSONObject = jSONObject.optJSONObject("job");
                    if (jSONObjectOptJSONObject == null) {
                        td0 = null;
                    } else {
                        strJ = AbstractC0094Ax.j("id", jSONObjectOptJSONObject);
                        if (strJ.length() == 0) {
                            td0 = null;
                        } else {
                            td0 = new TD0(strJ, jSONObjectOptJSONObject.optInt("steps", 0), AbstractC0094Ax.j("state", jSONObjectOptJSONObject));
                        }
                    }
                    HA1 ha1S3 = nr2.s();
                    c3629dR1.R = strOptString;
                    c3629dR1.S = td0;
                    c3629dR1.T = null;
                    c3629dR1.X = 4;
                    ha1S3.getClass();
                    objB = ha1S3.b(new CA1(str2, td0, strOptString), c3629dR1);
                    if (objB != xu) {
                        objB = UG2.a;
                    }
                    if (objB == xu) {
                        return xu;
                    }
                    str4 = strOptString;
                    if (td0 != null) {
                    }
                    if (td0 == null) {
                        return new C8326uz1(str4);
                    }
                    if (ia1E != null) {
                    }
                }
                j3 = c3629dR1.U;
                str5 = (String) c3629dR1.S;
                nr1 = (NR1) c3629dR1.R;
                Gg3.i(obj);
            }
            HS2 hs2 = nr1.g;
            C9130xz1 c9130xz1 = C9130xz1.b;
            if (hs2 == null) {
                AbstractC5030if3.f(nr1.e, null, 0, new C4164fR1(null, nr1, str5), 3);
                return c9130xz1;
            }
            String string = UUID.randomUUID().toString();
            C4682hN c4682hNA = Th3.a();
            nr1.s.put(string, c4682hNA);
            if (!nr1.H(new JSONObject().put("to_platform", "pc").put("type", "task.cancel").put("payload", new JSONObject().put("job_id", str5 == null ? "" : str5).put("req_id", string)))) {
                nr1.s.remove(string);
                AbstractC5030if3.f(nr1.e, null, 0, new C4164fR1(null, nr1, str5), 3);
                return c9130xz1;
            }
            C3896eR1 c3896eR1 = new C3896eR1(c4682hNA, null);
            c3629dR1.R = nr1;
            c3629dR1.S = str5;
            c3629dR1.T = string;
            c3629dR1.X = 2;
            Object objQ = AbstractC6885pb3.q(j3, c3896eR1, c3629dR1);
            if (objQ == xu) {
                return xu;
            }
            nr2 = nr1;
            str2 = str5;
            str3 = string;
            obj = objQ;
            jSONObject = (JSONObject) obj;
            if (jSONObject == null) {
                nr2.s.remove(str3);
                AbstractC5030if3.f(nr2.e, null, 0, new C4164fR1(null, nr2, str2), 3);
                ha1S = nr2.s();
                c3629dR1.R = null;
                c3629dR1.S = null;
                c3629dR1.T = null;
                c3629dR1.X = 3;
                if (ha1S.c(str3, c3629dR1) == xu) {
                    return xu;
                }
                return C9130xz1.a;
            }
            if (jSONObject.isNull("text")) {
            }
            jSONObjectOptJSONObject = jSONObject.optJSONObject("job");
            if (jSONObjectOptJSONObject == null) {
                td0 = null;
            } else {
                strJ = AbstractC0094Ax.j("id", jSONObjectOptJSONObject);
                if (strJ.length() == 0) {
                    td0 = null;
                } else {
                    td0 = new TD0(strJ, jSONObjectOptJSONObject.optInt("steps", 0), AbstractC0094Ax.j("state", jSONObjectOptJSONObject));
                }
            }
            HA1 ha1S4 = nr2.s();
            c3629dR1.R = strOptString;
            c3629dR1.S = td0;
            c3629dR1.T = null;
            c3629dR1.X = 4;
            ha1S4.getClass();
            objB = ha1S4.b(new CA1(str2, td0, strOptString), c3629dR1);
            if (objB != xu) {
                objB = UG2.a;
            }
            if (objB == xu) {
                return xu;
            }
            str4 = strOptString;
            if (td0 != null) {
            }
            if (td0 == null) {
                return new C8326uz1(str4);
            }
            if (ia1E != null) {
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ee  */
    public final void i(AbstractC2957aw abstractC2957aw) throws JSONException {
        String str;
        if (abstractC2957aw instanceof C2685Zv) {
            C2685Zv c2685Zv = (C2685Zv) abstractC2957aw;
            if (AbstractC8011tn2.u(c2685Zv.a, "RING ", false)) {
                F(c2685Zv.a);
                return;
            } else {
                U(c2685Zv.a);
                return;
            }
        }
        if (abstractC2957aw instanceof C2581Yv) {
            C2581Yv c2581Yv = (C2581Yv) abstractC2957aw;
            JSONObject jSONObjectPut = AbstractC0094Ax.p("type", "voice.call.ringing").put("payload", new JSONObject().put("call_id", c2581Yv.b));
            Object obj = c2581Yv.a;
            if (obj == null || obj.equals(JSONObject.NULL)) {
                jSONObjectPut.put("to_platform", "pc");
            } else {
                jSONObjectPut.put("to_device", obj);
            }
            H(jSONObjectPut);
            return;
        }
        if (AbstractC2894ag3.b(abstractC2957aw, C1853Rv.c)) {
            N();
            return;
        }
        if (abstractC2957aw instanceof C1957Sv) {
            AbstractC5030if3.f(this.e, null, 0, new C8717wR1(this, null), 3);
            return;
        }
        if (AbstractC2894ag3.b(abstractC2957aw, C1853Rv.b)) {
            AbstractC5030if3.f(this.e, null, 0, new C6842pR1(null, this, "ring answer waits"), 3);
            return;
        }
        if (abstractC2957aw instanceof C2061Tv) {
            C2061Tv c2061Tv = (C2061Tv) abstractC2957aw;
            if (!c2061Tv.f) {
                String str2 = c2061Tv.a;
                int iHashCode = str2.hashCode();
                if (iHashCode != 96651962) {
                    if (iHashCode != 109413649) {
                        if (iHashCode == 1085547216 && str2.equals("refused")) {
                            LV1 lv1 = LV1.a;
                            Context context = this.a;
                            String str3 = c2061Tv.b;
                            if (c2061Tv.g) {
                                str = c2061Tv.c;
                            } else {
                                str = "-";
                            }
                            lv1.b(context, str3, str);
                        }
                    } else if (str2.equals("shown")) {
                        LV1.a.b(this.a, c2061Tv.b, "");
                    }
                } else if (str2.equals("ended")) {
                    LV1 lv2 = LV1.a;
                    Context context2 = this.a;
                    String str4 = c2061Tv.b;
                    if (c2061Tv.g) {
                        str = c2061Tv.c;
                    } else {
                        str = "-";
                    }
                    lv2.b(context2, str4, str);
                }
            }
            String str5 = c2061Tv.a;
            if (AbstractC2894ag3.b(str5, "connected")) {
                this.Z = false;
                this.a0 = false;
                this.I.set(0);
                this.F = false;
            } else if (AbstractC2894ag3.b(str5, "ended")) {
                this.O = c2061Tv.c;
            }
            FV1 fv1 = this.E;
            if (fv1 != null) {
                try {
                    ((BV1) fv1).j((C2061Tv) abstractC2957aw);
                } catch (Throwable unused) {
                }
            }
            InterfaceC0035Ai0 interfaceC0035Ai0 = AbstractC7649sS1.a;
            InterfaceC0139Bi0 interfaceC0139Bi0 = AbstractC7649sS1.d;
            if (interfaceC0139Bi0 != null) {
                try {
                    interfaceC0139Bi0.k(abstractC2957aw);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
            return;
        }
        if (abstractC2957aw instanceof C2477Xv) {
            C2477Xv c2477Xv = (C2477Xv) abstractC2957aw;
            JSONObject jSONObjectPut2 = AbstractC0094Ax.p("type", "voice.call.invite").put("payload", c(c2477Xv.d, c2477Xv.c));
            Object obj2 = c2477Xv.a;
            if (obj2 != null) {
                jSONObjectPut2.put("to_device", obj2);
            } else {
                jSONObjectPut2.put("to_platform", c2477Xv.b);
            }
            H(jSONObjectPut2);
            return;
        }
        if (abstractC2957aw instanceof C2165Uv) {
            C2165Uv c2165Uv = (C2165Uv) abstractC2957aw;
            H(new JSONObject().put("to_device", c2165Uv.a).put("type", "voice.call.accept").put("payload", c(c2165Uv.c, c2165Uv.b)));
            return;
        }
        if (abstractC2957aw instanceof C2269Vv) {
            C2269Vv c2269Vv = (C2269Vv) abstractC2957aw;
            JSONObject jSONObjectPut3 = AbstractC0094Ax.p("type", "voice.call.end").put("payload", new JSONObject().put("call_id", c2269Vv.c).put("reason", c2269Vv.d));
            Object obj3 = c2269Vv.a;
            if (obj3 != null) {
                jSONObjectPut3.put("to_device", obj3);
            } else {
                jSONObjectPut3.put("to_platform", c2269Vv.b);
            }
            H(jSONObjectPut3);
            return;
        }
        if (abstractC2957aw instanceof C2373Wv) {
            C2373Wv c2373Wv = (C2373Wv) abstractC2957aw;
            M(c2373Wv.a, c2373Wv.b);
            return;
        }
        if (abstractC2957aw instanceof C1749Qv) {
            C1749Qv c1749Qv = (C1749Qv) abstractC2957aw;
            String str6 = c1749Qv.a;
            int iHashCode2 = str6.hashCode();
            if (iHashCode2 != -579210487) {
                if (iHashCode2 != 92796966) {
                    if (iHashCode2 == 96651962 && str6.equals("ended")) {
                        this.O = c1749Qv.b;
                        this.X = false;
                        this.R = false;
                    }
                } else if (str6.equals("incoming")) {
                    this.Z = false;
                    this.a0 = false;
                    this.L = -1;
                    this.J.set(0);
                    this.K = 0;
                    this.I.set(0);
                    this.R = false;
                }
            } else if (str6.equals("connected")) {
                this.Z = false;
                this.a0 = false;
                this.L = -1;
                this.J.set(0);
                this.K = 0;
                this.I.set(0);
                this.R = false;
            }
            InterfaceC0139Bi0 interfaceC0139Bi1 = this.N;
            if (interfaceC0139Bi1 != null) {
                interfaceC0139Bi1.k(c1749Qv.a);
            }
        }
    }

    public final void j() {
        synchronized (this.o) {
            if (this.h && this.g == null) {
                String strQ = this.b.q();
                boolean z = true;
                if (strQ != null && this.b.i()) {
                    KT1 kt1 = new KT1();
                    kt1.f(strQ);
                    LT1 lt1A = kt1.a();
                    this.p++;
                    this.g = this.f.c(lt1A, new YQ1(this, this.p));
                    return;
                }
                SD0 sd0 = this.q;
                if (sd0 == null || !sd0.c()) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (this.l == 0 || jElapsedRealtime - this.l > 600000) {
                        this.l = jElapsedRealtime;
                        if (strQ == null) {
                            z = false;
                        }
                        U("idle: not linked (url=" + z + ") — retrying every 15s");
                    }
                    this.q = AbstractC5030if3.f(this.e, null, 0, new C4700hR1(this, null), 3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x008c -> B:16:0x004d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(java.lang.String r18, org.json.JSONObject r19, long r20, defpackage.InterfaceC4174fU r22) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.NR1.k(java.lang.String, org.json.JSONObject, long, fU):java.lang.Object");
    }

    public final void l(String str) {
        AbstractC5030if3.f(this.A, null, 0, new C6038mR1(null, this, str), 3);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0075  */
    /* JADX WARN: Code duplicated, block: B:49:0x007c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0082  */
    /* JADX WARN: Code duplicated, block: B:62:0x0092 A[EDGE_INSN: B:62:0x0092->B:54:0x0092 BREAK  A[LOOP:0: B:3:0x0002->B:53:0x0084], SYNTHETIC] */
    public final C5911ly1 m(String str, String str2, List list) throws JSONException {
        String str3;
        C7729sk0 c7729sk0A;
        Object obj;
        int i = 0;
        while (true) {
            str3 = (String) list.get(i);
            C8801wk0 c8801wk0 = C8801wk0.a;
            c7729sk0A = C8801wk0.a(str3, str, str2, this.f, false, i < list.size() + (-1) ? 30000L : 0L);
            AbstractC9291ya3 abstractC9291ya3 = c7729sk0A.a;
            C7997tk0 c7997tk0 = abstractC9291ya3 instanceof C7997tk0 ? (C7997tk0) abstractC9291ya3 : null;
            String str4 = c7997tk0 != null ? c7997tk0.a : null;
            boolean z = abstractC9291ya3 instanceof C8265uk0;
            C8533vk0 c8533vk0 = abstractC9291ya3 instanceof C8533vk0 ? (C8533vk0) abstractC9291ya3 : null;
            int i2 = c8533vk0 != null ? c8533vk0.a : 0;
            AbstractC4248fk0 abstractC4248fk0 = c7729sk0A.b;
            EnumC4642hD enumC4642hD = abstractC4248fk0 != null ? abstractC4248fk0.a : null;
            if (str4 != null) {
                if (!str4.equals("upstream")) {
                    break;
                }
                if (i == AbstractC6820pM.f(list)) {
                    break;
                }
                if (abstractC4248fk0 != null || (obj = abstractC4248fk0.a) == null) {
                    obj = "no answer";
                }
                i++;
                Object obj2 = list.get(i);
                obj.toString();
                Objects.toString(obj2);
            } else {
                if (!z && (enumC4642hD == EnumC4642hD.Y || ((200 <= i2 && i2 < 300) || enumC4642hD == EnumC4642hD.V || enumC4642hD == EnumC4642hD.W || enumC4642hD == EnumC4642hD.a0))) {
                    break;
                }
                if (i == AbstractC6820pM.f(list)) {
                    break;
                    break;
                }
                if (abstractC4248fk0 != null) {
                    obj = "no answer";
                } else {
                    obj = "no answer";
                }
                i++;
                Object obj3 = list.get(i);
                obj.toString();
                Objects.toString(obj3);
            }
        }
        return new C5911ly1(str3, c7729sk0A);
    }

    public final void n(String str, String str2, String str3) {
        if (this.g == null || (this.B instanceof C0922Iw)) {
            return;
        }
        H(AbstractC0094Ax.A("to_platform", "pc", "type", "notification.push").put("payload", AbstractC0094Ax.A("app", str, "title", str2).put("text", str3)));
    }

    public final String o() {
        Jf3 jf3 = this.B;
        if (jf3 instanceof C0922Iw) {
            return ((C0922Iw) jf3).a;
        }
        if (jf3 instanceof C1130Kw) {
            return ((C1130Kw) jf3).a;
        }
        if (jf3 instanceof C1233Lw) {
            return ((C1233Lw) jf3).a;
        }
        if (AbstractC2894ag3.b(jf3, C1026Jw.a)) {
            return "";
        }
        throw new C6288nN();
    }

    public final boolean p() {
        Jf3 jf3 = this.B;
        if (jf3 instanceof C0922Iw) {
            return ((C0922Iw) jf3).c;
        }
        if (jf3 instanceof C1130Kw) {
            return true;
        }
        if (AbstractC2894ag3.b(jf3, C1026Jw.a) ? true : jf3 instanceof C1233Lw) {
            return false;
        }
        throw new C6288nN();
    }

    public final boolean q() {
        C6437nw c6437nw;
        Jf3 jf3 = this.B;
        C0922Iw c0922Iw = jf3 instanceof C0922Iw ? (C0922Iw) jf3 : null;
        return (c0922Iw == null || (c6437nw = c0922Iw.d) == null || !c6437nw.b()) ? false : true;
    }

    public final String r() {
        Jf3 jf3 = this.B;
        if (jf3 instanceof C0922Iw) {
            return ((C0922Iw) jf3).f();
        }
        if (jf3 instanceof C1130Kw) {
            return AbstractC2894ag3.b(((C1130Kw) jf3).b, "duet") ? "duet" : "caller";
        }
        if (AbstractC2894ag3.b(jf3, C1026Jw.a) ? true : jf3 instanceof C1233Lw) {
            return "";
        }
        throw new C6288nN();
    }

    public final HA1 s() {
        return (HA1) this.m.getValue();
    }

    public final String t() {
        Jf3 jf3 = this.B;
        if (jf3 instanceof C1233Lw) {
            return ((C1233Lw) jf3).a;
        }
        if (jf3 instanceof C0922Iw) {
            C0922Iw c0922Iw = (C0922Iw) jf3;
            if (AbstractC2894ag3.b(c0922Iw.b, "ring")) {
                return c0922Iw.a;
            }
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(InterfaceC4174fU interfaceC4174fU, Object obj, JSONObject jSONObject) {
        C6574oR1 c6574oR1;
        String strOptString;
        NR1 nr1;
        String str;
        if (interfaceC4174fU instanceof C6574oR1) {
            c6574oR1 = (C6574oR1) interfaceC4174fU;
            int i = c6574oR1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6574oR1.W = i - Integer.MIN_VALUE;
            } else {
                c6574oR1 = new C6574oR1(this, interfaceC4174fU);
            }
        } else {
            c6574oR1 = new C6574oR1(this, interfaceC4174fU);
        }
        Object objA = c6574oR1.U;
        XU xu = XU.O;
        int i2 = c6574oR1.W;
        if (i2 == 0) {
            String strI = AbstractC7896tN0.i(objA, jSONObject, "text");
            strOptString = jSONObject.optString("req_id");
            if (strI.length() == 0) {
                str = "";
                nr1 = this;
            } else {
                try {
                    c6574oR1.R = this;
                    c6574oR1.S = obj;
                    c6574oR1.T = strOptString;
                    c6574oR1.W = 1;
                    objA = a(c6574oR1, this, strI);
                    if (objA == xu) {
                        return xu;
                    }
                    nr1 = this;
                    str = (String) objA;
                } catch (Exception e) {
                    e = e;
                    nr1 = this;
                    e.getMessage();
                    str = "Phone pe ye handle nahi ho paya.";
                    nr1.H(new JSONObject().put("to_device", obj).put("type", "task.result").put("payload", AbstractC0094Ax.A("req_id", strOptString, "text", str)));
                    return UG2.a;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = c6574oR1.T;
            Object obj2 = c6574oR1.S;
            nr1 = c6574oR1.R;
            try {
                Gg3.i(objA);
                strOptString = str2;
                obj = obj2;
                try {
                    str = (String) objA;
                } catch (Exception e2) {
                    e = e2;
                    e.getMessage();
                    str = "Phone pe ye handle nahi ho paya.";
                }
            } catch (Exception e3) {
                e = e3;
                strOptString = str2;
                obj = obj2;
                e.getMessage();
                str = "Phone pe ye handle nahi ho paya.";
                nr1.H(new JSONObject().put("to_device", obj).put("type", "task.result").put("payload", AbstractC0094Ax.A("req_id", strOptString, "text", str)));
                return UG2.a;
            }
        }
        nr1.H(new JSONObject().put("to_device", obj).put("type", "task.result").put("payload", AbstractC0094Ax.A("req_id", strOptString, "text", str)));
        return UG2.a;
    }

    public final boolean v() {
        Jf3 jf3 = this.B;
        C0922Iw c0922Iw = jf3 instanceof C0922Iw ? (C0922Iw) jf3 : null;
        return AbstractC2894ag3.b(c0922Iw != null ? c0922Iw.b : null, "ring");
    }

    public final String w(String str) {
        List listQ = C6630oe1.q(this.c, str, 3, 4);
        return listQ.isEmpty() ^ true ? AbstractC6552oM.Q(listQ, " ", null, null, FI1.i0, 30) : "Phone pe iska jawab abhi nahi mil paya.";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(InterfaceC4174fU interfaceC4174fU, Object obj, JSONObject jSONObject) throws JSONException {
        C7110qR1 c7110qR1;
        NR1 nr1;
        Object nu1;
        if (interfaceC4174fU instanceof C7110qR1) {
            c7110qR1 = (C7110qR1) interfaceC4174fU;
            int i = c7110qR1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7110qR1.V = i - Integer.MIN_VALUE;
            } else {
                c7110qR1 = new C7110qR1(this, interfaceC4174fU);
            }
        } else {
            c7110qR1 = new C7110qR1(this, interfaceC4174fU);
        }
        Object objH = c7110qR1.T;
        XU xu = XU.O;
        int i2 = c7110qR1.V;
        if (i2 == 0) {
            Gg3.i(objH);
            try {
                HA1 ha1S = s();
                C5449kE0 c5449kE0C = AbstractC8249ug3.c(jSONObject);
                C3361cR1 c3361cR1 = new C3361cR1(this, 2);
                c7110qR1.R = this;
                c7110qR1.S = obj;
                c7110qR1.V = 1;
                objH = ha1S.h(c5449kE0C, c3361cR1, c7110qR1);
                if (objH == xu) {
                    return xu;
                }
                nr1 = this;
            } catch (Throwable th) {
                th = th;
                nr1 = this;
                nu1 = new NU1(th);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = c7110qR1.S;
            nr1 = c7110qR1.R;
            try {
                Gg3.i(objH);
            } catch (Throwable th2) {
                th = th2;
                nu1 = new NU1(th);
            }
        }
        nu1 = (C8950xI2) objH;
        Throwable thA = OU1.a(nu1);
        UG2 ug2 = UG2.a;
        if (thA != null) {
            String strConcat = "job update failed ".concat(thA.getClass().getSimpleName());
            nr1.getClass();
            U(strConcat);
            return ug2;
        }
        C8950xI2 c8950xI2 = (C8950xI2) nu1;
        C5911ly1 c5911ly1 = c8950xI2.a;
        if (c5911ly1 != null) {
            String str = (String) c5911ly1.O;
            JSONObject jSONObjectPut = AbstractC0094Ax.p("type", "job.ack").put("payload", new JSONObject().put("job_id", str).put("seq", ((Number) c5911ly1.P).intValue()));
            if (obj == null || obj.equals(JSONObject.NULL)) {
                jSONObjectPut.put("to_platform", "pc");
            } else {
                jSONObjectPut.put("to_device", obj);
            }
            nr1.H(jSONObjectPut);
        }
        C9185yA1 c9185yA1 = c8950xI2.b;
        if (c9185yA1 != null) {
            try {
                nr1.s().f(c9185yA1);
            } catch (Throwable unused) {
            }
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:55:0x0100  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C7377rR1 c7377rR1;
        TD0 td0;
        JSONObject jSONObject2;
        C9185yA1 c9185yA1;
        NR1 nr1;
        String str2;
        TD0 td1;
        NR1 nr2;
        IA1 ia1E;
        AbstractC8058tz1 abstractC8058tz1;
        C6451nz1 c6451nz1;
        if (interfaceC4174fU instanceof C7377rR1) {
            c7377rR1 = (C7377rR1) interfaceC4174fU;
            int i = c7377rR1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7377rR1.X = i - Integer.MIN_VALUE;
            } else {
                c7377rR1 = new C7377rR1(this, interfaceC4174fU);
            }
        } else {
            c7377rR1 = new C7377rR1(this, interfaceC4174fU);
        }
        Object objB = c7377rR1.V;
        XU xu = XU.O;
        int i2 = c7377rR1.X;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                td1 = c7377rR1.U;
                jSONObject = c7377rR1.T;
                str2 = c7377rR1.S;
                nr2 = c7377rR1.R;
                Gg3.i(objB);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = c7377rR1.S;
                nr1 = c7377rR1.R;
                Gg3.i(objB);
            }
            abstractC8058tz1 = (AbstractC8058tz1) objB;
            if (abstractC8058tz1 instanceof C7255qz1) {
                nr1.s().g(str, ((C7255qz1) abstractC8058tz1).a, true);
            } else if (abstractC8058tz1 instanceof C6451nz1) {
                c6451nz1 = (C6451nz1) abstractC8058tz1;
                if (!AbstractC8011tn2.o(c6451nz1.a)) {
                    nr1.s().g(str, c6451nz1.a, false);
                }
            } else if (abstractC8058tz1 instanceof C6719oz1) {
                nr1.s().g(str, ((C6719oz1) abstractC8058tz1).a, false);
            }
            return ug2;
        }
        Gg3.i(objB);
        U("late task.result");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("job");
        if (jSONObjectOptJSONObject == null) {
            td0 = null;
        } else {
            String strJ = AbstractC0094Ax.j("id", jSONObjectOptJSONObject);
            if (strJ.length() == 0) {
                td0 = null;
            } else {
                td0 = new TD0(strJ, jSONObjectOptJSONObject.optInt("steps", 0), AbstractC0094Ax.j("state", jSONObjectOptJSONObject));
            }
        }
        if (td0 != null) {
            HA1 ha1S = s();
            c7377rR1.R = this;
            c7377rR1.S = str;
            c7377rR1.T = jSONObject;
            c7377rR1.U = td0;
            c7377rR1.X = 1;
            ha1S.getClass();
            objB = ha1S.b(new C2237Vn(td0.a, 13), c7377rR1);
            if (objB == xu) {
                return xu;
            }
            str2 = str;
            td1 = td0;
            nr2 = this;
        } else {
            jSONObject2 = jSONObject;
            c9185yA1 = null;
            nr1 = this;
        }
        if (c9185yA1 != null) {
            return ug2;
        }
        c7377rR1.R = nr1;
        c7377rR1.S = str;
        c7377rR1.T = null;
        c7377rR1.U = null;
        c7377rR1.X = 2;
        objB = nr1.Q(str, jSONObject2, c7377rR1);
        if (objB == xu) {
            return xu;
        }
        abstractC8058tz1 = (AbstractC8058tz1) objB;
        if (abstractC8058tz1 instanceof C7255qz1) {
            nr1.s().g(str, ((C7255qz1) abstractC8058tz1).a, true);
        } else if (abstractC8058tz1 instanceof C6451nz1) {
            c6451nz1 = (C6451nz1) abstractC8058tz1;
            if (!AbstractC8011tn2.o(c6451nz1.a)) {
                nr1.s().g(str, c6451nz1.a, false);
            }
        } else if (abstractC8058tz1 instanceof C6719oz1) {
            nr1.s().g(str, ((C6719oz1) abstractC8058tz1).a, false);
        }
        return ug2;
        C9185yA1 c9185yA2 = (C9185yA1) objB;
        if (c9185yA2 == null || c9185yA2.c.P || (ia1E = Pa3.e(td1.b)) == null || ia1E.P) {
            c9185yA2 = null;
        }
        str = str2;
        c9185yA1 = c9185yA2;
        jSONObject2 = jSONObject;
        nr1 = nr2;
        if (c9185yA1 != null) {
            return ug2;
        }
        c7377rR1.R = nr1;
        c7377rR1.S = str;
        c7377rR1.T = null;
        c7377rR1.U = null;
        c7377rR1.X = 2;
        objB = nr1.Q(str, jSONObject2, c7377rR1);
        if (objB == xu) {
            return xu;
        }
        abstractC8058tz1 = (AbstractC8058tz1) objB;
        if (abstractC8058tz1 instanceof C7255qz1) {
            nr1.s().g(str, ((C7255qz1) abstractC8058tz1).a, true);
        } else if (abstractC8058tz1 instanceof C6451nz1) {
            c6451nz1 = (C6451nz1) abstractC8058tz1;
            if (!AbstractC8011tn2.o(c6451nz1.a)) {
                nr1.s().g(str, c6451nz1.a, false);
            }
        } else if (abstractC8058tz1 instanceof C6719oz1) {
            nr1.s().g(str, ((C6719oz1) abstractC8058tz1).a, false);
        }
        return ug2;
    }
}
