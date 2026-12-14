package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: zZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9553zZ1 implements InterfaceC3035bC2 {
    public final /* synthetic */ int a;
    public final List b;
    public final Object c;
    public final Object d;
    public volatile Object e;

    public C9553zZ1(Context context) {
        this.a = 0;
        this.c = context;
        this.d = C7945tZ1.e.l(context);
        this.b = AbstractC6820pM.i("schedule_task", "list_scheduled_tasks", "cancel_scheduled_task");
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0295  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:137:0x0304  */
    /* JADX WARN: Code duplicated, block: B:139:0x0314  */
    /* JADX WARN: Code duplicated, block: B:145:0x0337 A[PHI: r4
  0x0337: PHI (r4v24 long) = (r4v23 long), (r4v26 long) binds: [B:138:0x0312, B:144:0x0327] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:147:0x0342  */
    /* JADX WARN: Code duplicated, block: B:148:0x0348  */
    /* JADX WARN: Code duplicated, block: B:151:0x0351  */
    /* JADX WARN: Code duplicated, block: B:153:0x0364  */
    /* JADX WARN: Code duplicated, block: B:173:0x0419  */
    /* JADX WARN: Code duplicated, block: B:175:0x042d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x047d  */
    /* JADX WARN: Code duplicated, block: B:187:0x048c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0494  */
    /* JADX WARN: Code duplicated, block: B:192:0x049d  */
    /* JADX WARN: Code duplicated, block: B:194:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:198:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:200:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:206:0x04df  */
    /* JADX WARN: Code duplicated, block: B:211:0x0503  */
    /* JADX WARN: Code duplicated, block: B:213:0x050b  */
    /* JADX WARN: Code duplicated, block: B:214:0x052b  */
    /* JADX WARN: Code duplicated, block: B:217:0x0535  */
    /* JADX WARN: Code duplicated, block: B:219:0x053d  */
    /* JADX WARN: Code duplicated, block: B:223:0x0556  */
    /* JADX WARN: Code duplicated, block: B:227:0x056a  */
    /* JADX WARN: Code duplicated, block: B:229:0x0585  */
    /* JADX WARN: Code duplicated, block: B:231:0x0592  */
    /* JADX WARN: Code duplicated, block: B:242:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:246:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:249:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:250:0x0605  */
    /* JADX WARN: Code duplicated, block: B:252:0x0621  */
    /* JADX WARN: Code duplicated, block: B:253:0x0624  */
    /* JADX WARN: Code duplicated, block: B:256:0x0670  */
    /* JADX WARN: Code duplicated, block: B:257:0x067a  */
    /* JADX WARN: Code duplicated, block: B:265:0x0698  */
    /* JADX WARN: Code duplicated, block: B:269:0x06ad A[Catch: all -> 0x06db, Exception -> 0x06dd, TryCatch #0 {Exception -> 0x06dd, blocks: (B:267:0x06a3, B:269:0x06ad, B:272:0x06b4), top: B:353:0x06a3 }] */
    /* JADX WARN: Code duplicated, block: B:270:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:272:0x06b4 A[Catch: all -> 0x06db, Exception -> 0x06dd, TRY_LEAVE, TryCatch #0 {Exception -> 0x06dd, blocks: (B:267:0x06a3, B:269:0x06ad, B:272:0x06b4), top: B:353:0x06a3 }] */
    /* JADX WARN: Code duplicated, block: B:284:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:290:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:293:0x06fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:310:0x073c A[EDGE_INSN: B:310:0x073c->B:311:0x073d BREAK  A[LOOP:1: B:305:0x0727->B:374:?]] */
    /* JADX WARN: Code duplicated, block: B:312:0x073f  */
    /* JADX WARN: Code duplicated, block: B:314:0x0785  */
    /* JADX WARN: Code duplicated, block: B:316:0x0793  */
    /* JADX WARN: Code duplicated, block: B:318:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:319:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:321:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:324:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:325:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:327:0x07df  */
    /* JADX WARN: Code duplicated, block: B:329:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:332:0x0803  */
    /* JADX WARN: Code duplicated, block: B:333:0x0808  */
    /* JADX WARN: Code duplicated, block: B:335:0x080c  */
    /* JADX WARN: Code duplicated, block: B:338:0x0824  */
    /* JADX WARN: Code duplicated, block: B:339:0x0828  */
    /* JADX WARN: Code duplicated, block: B:341:0x082e  */
    /* JADX WARN: Code duplicated, block: B:344:0x0850  */
    /* JADX WARN: Code duplicated, block: B:346:0x0855  */
    /* JADX WARN: Code duplicated, block: B:349:0x0876  */
    /* JADX WARN: Code duplicated, block: B:357:0x05a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x04b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x04ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x04e2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:398:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    /* JADX WARN: Code duplicated, block: B:45:0x0111  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:49:0x012c  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:80:0x0211  */
    /* JADX WARN: Code duplicated, block: B:82:0x0215  */
    /* JADX WARN: Code duplicated, block: B:84:0x021b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0225  */
    /* JADX WARN: Code duplicated, block: B:86:0x022d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0233  */
    /* JADX WARN: Code duplicated, block: B:89:0x0242  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0261  */
    /* JADX WARN: Code duplicated, block: B:96:0x0265  */
    /* JADX WARN: Code duplicated, block: B:99:0x026d  */
    /* JADX WARN: Instruction removed from duplicated block: B:253:0x0624, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:312:0x073f, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v196 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v17, types: [oZ1] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50, types: [mZ1] */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r35v0, types: [oZ1] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42, types: [android.app.KeyguardManager] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    public static final Object d(C9553zZ1 c9553zZ1, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C9017xZ1 c9017xZ1;
        String strJ;
        Object objO;
        C9553zZ1 c9553zZ2;
        int iOrdinal;
        String str;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        AbstractC6647oh3 abstractC6647oh3D;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        long j;
        long jCurrentTimeMillis;
        ZoneId zoneIdSystemDefault;
        double dOptDouble;
        long jRound;
        C9553zZ1 c9553zZ3;
        String str2;
        String str3;
        String str4;
        String strOptString;
        String strOptString2;
        String str5;
        String strE;
        ?? r0;
        LocalTime localTimeC;
        LocalDate localDate;
        ?? lowerCase;
        Object nu1;
        long epochMilli;
        AbstractC6915ph3 c5000iZ1;
        String string;
        String string2;
        String str6;
        JSONObject jSONObjectR3;
        long j2;
        JSONObject jSONObject4;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Object objH;
        String str12;
        Iterator it;
        String str13;
        String str14;
        Object obj;
        Object obj2;
        C7409rZ1 c7409rZ1;
        String str15;
        long j3;
        String str16;
        long j4;
        Object nu2;
        Object obj3;
        boolean zBooleanValue;
        C7409rZ1 c7409rZ1B;
        String str17;
        String str18;
        JSONObject jSONObject5;
        ?? ValueOf;
        Object nu3;
        Object obj4;
        boolean zBooleanValue2;
        Context context;
        Object nu4;
        boolean z;
        Object obj5;
        boolean zBooleanValue3;
        String strH;
        String strC;
        String strE2;
        Object systemService;
        ?? r4;
        boolean z2;
        JSONObject jSONObjectR4;
        long j5;
        C6267nH2 c6267nH2;
        long j6;
        long j7;
        String strH2;
        String strC2;
        String strH3;
        Object next;
        C7409rZ1 c7409rZ2;
        Object obj6;
        long j8;
        long j9;
        ?? c6070mZ1;
        String str19;
        C6070mZ1 c6070mZ2;
        JSONObject jSONObject6 = jSONObject;
        int i = 3;
        c9553zZ1.getClass();
        if (interfaceC4174fU instanceof C9017xZ1) {
            c9017xZ1 = (C9017xZ1) interfaceC4174fU;
            int i2 = c9017xZ1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9017xZ1.W = i2 - Integer.MIN_VALUE;
            } else {
                c9017xZ1 = new C9017xZ1(c9553zZ1, interfaceC4174fU);
            }
        } else {
            c9017xZ1 = new C9017xZ1(c9553zZ1, interfaceC4174fU);
        }
        C9017xZ1 c9017xZ2 = c9017xZ1;
        Object objE = c9017xZ2.U;
        XU xu = XU.O;
        int i3 = c9017xZ2.W;
        int i4 = 1;
        InterfaceC4174fU interfaceC4174fU2 = null;
        if (i3 == 0) {
            Gg3.i(objE);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jSONObject6.optBoolean("unlock_ok", false) && (((C6267nH2) c9553zZ1.e) != null || (!AbstractC8011tn2.o(jSONObject6.optString("task_id"))))) {
                c9017xZ2.W = 1;
                objE = c9553zZ1.e(jSONObject6, c9017xZ2);
                if (objE == xu) {
                    return xu;
                }
                return objE;
            }
            strJ = AbstractC0094Ax.j("task", jSONObject6);
            if (strJ.length() == 0) {
                JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Kya karna hai wo nahi aaya. 'task' me Boss ke shabd bhejo.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR5;
                }
                jSONObjectR5.put("_reason", "needs_input");
                return jSONObjectR5;
            }
            C8096u7 c8096u7 = new C8096u7(i4, i, interfaceC4174fU2);
            C7677sZ1 c7677sZ1 = C7677sZ1.T;
            c9017xZ2.R = c9553zZ1;
            c9017xZ2.S = jSONObject6;
            c9017xZ2.T = strJ;
            c9017xZ2.W = 2;
            objO = Ki3.e0.O("schedule_task", jCurrentTimeMillis2, c8096u7, c7677sZ1, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c9017xZ2);
            if (objO == xu) {
                return xu;
            }
            c9553zZ2 = c9553zZ1;
            iOrdinal = ((OY1) objO).ordinal();
            str = "nothing_to_do";
            if (iOrdinal != 1) {
                AbstractC3806e6.c("TASK schedule refused: no time in the user's words");
                jSONObject2 = new JSONObject();
                jSONObject2.put("success", false);
                jSONObject2.put("message", "Boss ki baat me koi time ya schedule nahi suna, isliye kuch schedule NAHI kiya. Agar unhone sach me kaha tha to poochho kab karna hai.");
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObject2.put("_reason", "nothing_to_do");
                }
                return jSONObject2.put("_words_gate", true);
            }
            if (iOrdinal != 3) {
                AbstractC3806e6.c("TASK schedule refused: inside a scheduled run, nobody spoke");
                jSONObject3 = new JSONObject();
                jSONObject3.put("success", false);
                jSONObject3.put("message", "Ye ek scheduled kaam chal raha hai, Boss ne abhi kuch nahi kaha. Naya kaam schedule NAHI kiya. Wahi karo jo is kaam me likha hai.");
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObject3.put("_reason", "blocked_by_policy");
                }
                return jSONObject3;
            }
            Map map = AbstractC5534kZ1.a;
            abstractC6647oh3D = AbstractC5534kZ1.d(jSONObject6.optString("repeat"));
            if (abstractC6647oh3D instanceof C3661dZ1) {
                j = ((C3661dZ1) abstractC6647oh3D).a;
            } else {
                if (abstractC6647oh3D.equals(C3928eZ1.a)) {
                    if (abstractC6647oh3D instanceof C4196fZ1) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC2951au1.f(((C4196fZ1) abstractC6647oh3D).a, "Har ", " minute bahut jaldi hai: har baar mujhe jagna padta hai, mic aur net chalta hai. Kam se kam har 15 minute rakh sakti hoon. Boss se poochho kitna rakhun."), false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR2;
                        }
                        jSONObjectR2.put("_reason", "needs_input");
                        return jSONObjectR2;
                    }
                    if (abstractC6647oh3D instanceof C4464gZ1) {
                        throw new C6288nN();
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Repeat '", ((C4464gZ1) abstractC6647oh3D).a, "' samajh nahi aaya. 'daily', 'hourly', 'weekly' ya minutes bhejo (jaise 120)."), false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "needs_input");
                    return jSONObjectR;
                }
                j = 0;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            zoneIdSystemDefault = ZoneId.systemDefault();
            dOptDouble = jSONObject6.optDouble("in_minutes", 0.0d);
            if (Double.isNaN(dOptDouble)) {
                jRound = 0;
            } else {
                jRound = Math.round(dOptDouble);
            }
            c9553zZ3 = c9553zZ2;
            if (jRound <= 0) {
                str2 = "at";
            } else {
                str2 = "at";
            }
            str3 = r8;
            str4 = r10;
            strOptString = jSONObject6.optString(str2);
            strOptString2 = jSONObject6.optString("day");
            str5 = strJ;
            strE = "";
            if (jRound > 0) {
                if (strOptString != null) {
                    r0 = interfaceC4174fU2;
                } else {
                    r0 = interfaceC4174fU2;
                }
                if (r0 == 0) {
                    localTimeC = AbstractC5534kZ1.c(r0);
                    if (localTimeC == null) {
                        c5000iZ1 = new C5266jZ1(AbstractC6079mb1.e("'", r0, "' samajh nahi aaya. at ko 24-hour 'HH:mm' me bhejo, jaise 19:30."));
                    } else {
                        localDate = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(zoneIdSystemDefault).toLocalDate();
                        if (strOptString2 != null) {
                            lowerCase = interfaceC4174fU2;
                        } else {
                            lowerCase = interfaceC4174fU2;
                        }
                        if (lowerCase == 0) {
                            lowerCase = "";
                        }
                        if (lowerCase.length() != 0) {
                            localDate = lowerCase.equals("tomorrow") ? localDate.plusDays(1L) : localDate.plusDays(1L);
                        }
                        if (localDate == null) {
                            if (strOptString2 == null) {
                                strOptString2 = "";
                            }
                            c5000iZ1 = new C5266jZ1(AbstractC6079mb1.e("Din '", strOptString2, "' samajh nahi aaya. 'today', 'tomorrow' ya YYYY-MM-DD bhejo."));
                        } else {
                            epochMilli = ZonedDateTime.of(localDate, localTimeC, zoneIdSystemDefault).toInstant().toEpochMilli();
                            if (epochMilli <= jCurrentTimeMillis) {
                                if (strOptString2 != null) {
                                }
                                epochMilli = ZonedDateTime.of(localDate.plusDays(1L), localTimeC, zoneIdSystemDefault).toInstant().toEpochMilli();
                                if (epochMilli - jCurrentTimeMillis > 31622400000L) {
                                    c5000iZ1 = new C5266jZ1("Itna aage ka time nahi rakh sakti — ek saal ke andar ka batao.");
                                } else {
                                    c5000iZ1 = new C5000iZ1(epochMilli);
                                }
                            } else if (epochMilli - jCurrentTimeMillis > 31622400000L) {
                                c5000iZ1 = new C5266jZ1("Itna aage ka time nahi rakh sakti — ek saal ke andar ka batao.");
                            } else {
                                c5000iZ1 = new C5000iZ1(epochMilli);
                            }
                        }
                    }
                    if (c5000iZ1 instanceof C5000iZ1) {
                        str6 = str3;
                        if (c5000iZ1 instanceof C5266jZ1) {
                            throw new C6288nN();
                        }
                        jSONObjectR3 = AbstractC0094Ax.r(str6, "message", ((C5266jZ1) c5000iZ1).a, false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put(str4, "needs_input");
                        return jSONObjectR3;
                    }
                    j2 = ((C5000iZ1) c5000iZ1).a;
                    String strJ2 = AbstractC0094Ax.j("until", jSONObject6);
                    if (1 <= j) {
                        jSONObject4 = jSONObject6;
                        str7 = str;
                        str8 = str5;
                        str9 = "message";
                        String str20 = str3;
                        str10 = "none";
                        str11 = str20;
                        objH = interfaceC4174fU2;
                        str12 = str10;
                    } else {
                        jSONObject4 = jSONObject6;
                        str7 = str;
                        str8 = str5;
                        str9 = "message";
                        String str21 = str3;
                        str10 = "none";
                        str11 = str21;
                        objH = interfaceC4174fU2;
                        str12 = str10;
                    }
                    if (objH != null) {
                    }
                    it = ((C7945tZ1) c9553zZ3.d).a().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            str13 = str12;
                            str14 = str4;
                            obj = objH;
                            obj2 = interfaceC4174fU2;
                            break;
                        }
                        next = it.next();
                        Iterator it2 = it;
                        c7409rZ2 = (C7409rZ1) next;
                        if (c7409rZ2.m) {
                            str13 = str12;
                            if (c7409rZ2.b == EnumC7142qZ1.TASK) {
                                str14 = str4;
                                obj6 = objH;
                                if (c7409rZ2.e == j) {
                                    j8 = c7409rZ2.d;
                                    if (j8 == j2) {
                                        obj = obj6;
                                    } else {
                                        obj = obj6;
                                        j9 = jCurrentTimeMillis - c7409rZ2.f;
                                        if (0 > j9) {
                                            continue;
                                        }
                                    }
                                    obj2 = next;
                                    break;
                                }
                                obj = obj6;
                            }
                            it = it2;
                            str4 = str14;
                            str12 = str13;
                            objH = obj;
                        } else {
                            str13 = str12;
                        }
                        str14 = str4;
                        obj = objH;
                        it = it2;
                        str4 = str14;
                        str12 = str13;
                        objH = obj;
                    }
                    c7409rZ1 = (C7409rZ1) obj2;
                    str15 = str14;
                    j3 = j;
                    if (c7409rZ1 != null) {
                        j5 = c7409rZ1.d;
                        if (j5 != j2) {
                            File file = AbstractC3806e6.a;
                            StringBuilder sbA = AbstractC2868ab2.a(c7409rZ1.a, "TASK same ask said back id=", " apart_s=");
                            sbA.append((j2 - j5) / ((long) 1000));
                            AbstractC3806e6.c(sbA.toString());
                        }
                        c6267nH2 = (C6267nH2) c9553zZ3.e;
                        if (c6267nH2 != null) {
                            j6 = c6267nH2.a;
                            j7 = c7409rZ1.a;
                            if (j6 == j7) {
                                strH2 = h(j7);
                                C3302cC2 c3302cC2 = C3302cC2.a;
                                strC2 = C3302cC2.c("appLockTaskUnlockAsk", new C5911ly1("id", strH2));
                                if (strC2 != null) {
                                    strE = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH2, ")");
                                } else {
                                    strE = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH2, ")");
                                }
                            }
                        }
                        return AbstractC0094Ax.r(str11, str9, AbstractC3708dj.j(i(c7409rZ1, jCurrentTimeMillis, zoneIdSystemDefault, true), strE), true);
                    }
                    str16 = str11;
                    UH0 uh0 = UH0.a;
                    j4 = UH0.f;
                    if (j4 > 0) {
                        C9238yN2 c9238yN2 = C9238yN2.a;
                        nu2 = Boolean.valueOf(C9238yN2.V("GUARD proof").a());
                        obj3 = Boolean.FALSE;
                        if (nu2 instanceof NU1) {
                            nu2 = obj3;
                        }
                        zBooleanValue = ((Boolean) nu2).booleanValue();
                    } else {
                        C9238yN2 c9238yN3 = C9238yN2.a;
                        nu2 = Boolean.valueOf(C9238yN2.V("GUARD proof").a());
                        obj3 = Boolean.FALSE;
                        if (nu2 instanceof NU1) {
                            nu2 = obj3;
                        }
                        zBooleanValue = ((Boolean) nu2).booleanValue();
                    }
                    c7409rZ1B = ((C7945tZ1) c9553zZ3.d).b(new C9285yZ1(str8, j2, j3, jCurrentTimeMillis, zBooleanValue, obj));
                    if (c7409rZ1B == null) {
                        jSONObjectR4 = AbstractC0094Ax.r(str16, str9, "Pehle se 20 kaam schedule hain, naya NAHI joda. Boss se poochho koi purana hata dun?", false);
                        if (AbstractC8011tn2.o(str7)) {
                            return jSONObjectR4;
                        }
                        jSONObjectR4.put(str15, str7);
                        return jSONObjectR4;
                    }
                    str17 = str9;
                    AbstractC8909x83.b((Context) c9553zZ3.c, c7409rZ1B, c7409rZ1B.d);
                    File file2 = AbstractC3806e6.a;
                    long j10 = c7409rZ1B.a;
                    long j11 = (c7409rZ1B.d - jCurrentTimeMillis) / ((long) 1000);
                    if (obj == null) {
                        str18 = str10;
                    } else {
                        ?? r1 = obj;
                        str18 = r1.a + "-" + r1.b;
                    }
                    StringBuilder sbA2 = AbstractC2868ab2.a(j10, "TASK scheduled id=", " in_s=");
                    sbA2.append(j11);
                    PU1.h(sbA2, " repeat_min=", j3, " window=");
                    sbA2.append(str18);
                    sbA2.append(" window_src=");
                    sbA2.append((Object) str13);
                    AbstractC3806e6.c(sbA2.toString());
                    jSONObject5 = jSONObject4;
                    if (jSONObject5.has("needs_unlock")) {
                        ValueOf = Boolean.valueOf(jSONObject5.optBoolean("needs_unlock"));
                    } else {
                        ValueOf = interfaceC4174fU2;
                    }
                    List list = AbstractC6535oH2.a;
                    C0442Eg c0442Eg = C0442Eg.a;
                    nu3 = Boolean.valueOf(C0442Eg.b.d());
                    obj4 = Boolean.FALSE;
                    if (nu3 instanceof NU1) {
                        nu3 = obj4;
                    }
                    zBooleanValue2 = ((Boolean) nu3).booleanValue();
                    context = (Context) c9553zZ3.c;
                    systemService = context.getSystemService("keyguard");
                    if (systemService instanceof KeyguardManager) {
                        r4 = (KeyguardManager) systemService;
                    } else {
                        r4 = interfaceC4174fU2;
                    }
                    if (r4 == 0) {
                        z = false;
                    } else {
                        z = false;
                    }
                    nu4 = Boolean.valueOf(z);
                    obj5 = Boolean.FALSE;
                    if (nu4 instanceof NU1) {
                        nu4 = obj5;
                    }
                    boolean zBooleanValue4 = ((Boolean) nu4).booleanValue();
                    EnumC7142qZ1 enumC7142qZ1 = c7409rZ1B.b;
                    String str22 = c7409rZ1B.c;
                    if (!zBooleanValue2) {
                        zBooleanValue3 = false;
                        break;
                    }
                    zBooleanValue3 = false;
                    break;
                    if (zBooleanValue3) {
                        return AbstractC0094Ax.r(str16, str17, i(c7409rZ1B, jCurrentTimeMillis, zoneIdSystemDefault, false), true);
                    }
                    c9553zZ3.e = new C6267nH2(c7409rZ1B.a, C4133fJ2.b.get(), jCurrentTimeMillis);
                    File file3 = AbstractC3806e6.a;
                    AbstractC3806e6.c("TASK unlock consent asked id=" + c7409rZ1B.a);
                    String strI = i(c7409rZ1B, jCurrentTimeMillis, zoneIdSystemDefault, false);
                    strH = h(c7409rZ1B.a);
                    C3302cC2 c3302cC3 = C3302cC2.a;
                    strC = C3302cC2.c("appLockTaskUnlockAsk", new C5911ly1("id", strH));
                    if (strC != null) {
                        strE2 = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH, ")");
                    } else {
                        strE2 = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH, ")");
                    }
                    return AbstractC0094Ax.r(str16, str17, AbstractC3708dj.j(strI, strE2), true);
                }
                if (j > 0) {
                    c5000iZ1 = new C5000iZ1((60000 * j) + jCurrentTimeMillis);
                } else {
                    c5000iZ1 = new C5266jZ1("Time nahi mila, isliye kuch schedule NAHI kiya. Boss se poochho kab karna hai (jaise 'shaam 7 baje' ya '20 minute baad'), phir at ya in_minutes ke saath dobara bulao.");
                }
            } else if (jRound > 527040) {
                c5000iZ1 = new C5266jZ1("Itna aage ka time nahi rakh sakti — ek saal ke andar ka batao.");
            } else {
                c5000iZ1 = new C5000iZ1((jRound * 60000) + jCurrentTimeMillis);
            }
            str3 = str3;
            str = "nothing_to_do";
            if (c5000iZ1 instanceof C5000iZ1) {
                str6 = str3;
                if (c5000iZ1 instanceof C5266jZ1) {
                    throw new C6288nN();
                }
                jSONObjectR3 = AbstractC0094Ax.r(str6, "message", ((C5266jZ1) c5000iZ1).a, false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put(str4, "needs_input");
                return jSONObjectR3;
            }
            j2 = ((C5000iZ1) c5000iZ1).a;
            String strJ3 = AbstractC0094Ax.j("until", jSONObject6);
            if (1 <= j) {
                jSONObject4 = jSONObject6;
                str7 = str;
                str8 = str5;
                str9 = "message";
                String str23 = str3;
                str10 = "none";
                str11 = str23;
                objH = interfaceC4174fU2;
                str12 = str10;
            } else {
                jSONObject4 = jSONObject6;
                str7 = str;
                str8 = str5;
                str9 = "message";
                String str24 = str3;
                str10 = "none";
                str11 = str24;
                objH = interfaceC4174fU2;
                str12 = str10;
            }
            if (objH != null) {
            }
            it = ((C7945tZ1) c9553zZ3.d).a().iterator();
            while (true) {
                if (it.hasNext()) {
                    str13 = str12;
                    str14 = str4;
                    obj = objH;
                    obj2 = interfaceC4174fU2;
                    break;
                }
                next = it.next();
                Iterator it3 = it;
                c7409rZ2 = (C7409rZ1) next;
                if (c7409rZ2.m) {
                    str13 = str12;
                    if (c7409rZ2.b == EnumC7142qZ1.TASK) {
                        str14 = str4;
                        obj6 = objH;
                        if (c7409rZ2.e == j) {
                            j8 = c7409rZ2.d;
                            if (j8 == j2) {
                                obj = obj6;
                            } else {
                                obj = obj6;
                                j9 = jCurrentTimeMillis - c7409rZ2.f;
                                if (0 > j9) {
                                    continue;
                                }
                            }
                            obj2 = next;
                            break;
                        }
                        obj = obj6;
                    }
                    it = it3;
                    str4 = str14;
                    str12 = str13;
                    objH = obj;
                } else {
                    str13 = str12;
                }
                str14 = str4;
                obj = objH;
                it = it3;
                str4 = str14;
                str12 = str13;
                objH = obj;
            }
            c7409rZ1 = (C7409rZ1) obj2;
            str15 = str14;
            j3 = j;
            if (c7409rZ1 != null) {
                j5 = c7409rZ1.d;
                if (j5 != j2) {
                    File file4 = AbstractC3806e6.a;
                    StringBuilder sbA3 = AbstractC2868ab2.a(c7409rZ1.a, "TASK same ask said back id=", " apart_s=");
                    sbA3.append((j2 - j5) / ((long) 1000));
                    AbstractC3806e6.c(sbA3.toString());
                }
                c6267nH2 = (C6267nH2) c9553zZ3.e;
                if (c6267nH2 != null) {
                    j6 = c6267nH2.a;
                    j7 = c7409rZ1.a;
                    if (j6 == j7) {
                        strH2 = h(j7);
                        C3302cC2 c3302cC4 = C3302cC2.a;
                        strC2 = C3302cC2.c("appLockTaskUnlockAsk", new C5911ly1("id", strH2));
                        if (strC2 != null) {
                            strE = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH2, ")");
                        } else {
                            strE = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH2, ")");
                        }
                    }
                }
                return AbstractC0094Ax.r(str11, str9, AbstractC3708dj.j(i(c7409rZ1, jCurrentTimeMillis, zoneIdSystemDefault, true), strE), true);
            }
            str16 = str11;
            UH0 uh1 = UH0.a;
            j4 = UH0.f;
            if (j4 > 0) {
                C9238yN2 c9238yN4 = C9238yN2.a;
                nu2 = Boolean.valueOf(C9238yN2.V("GUARD proof").a());
                obj3 = Boolean.FALSE;
                if (nu2 instanceof NU1) {
                    nu2 = obj3;
                }
                zBooleanValue = ((Boolean) nu2).booleanValue();
            } else {
                C9238yN2 c9238yN5 = C9238yN2.a;
                nu2 = Boolean.valueOf(C9238yN2.V("GUARD proof").a());
                obj3 = Boolean.FALSE;
                if (nu2 instanceof NU1) {
                    nu2 = obj3;
                }
                zBooleanValue = ((Boolean) nu2).booleanValue();
            }
            c7409rZ1B = ((C7945tZ1) c9553zZ3.d).b(new C9285yZ1(str8, j2, j3, jCurrentTimeMillis, zBooleanValue, obj));
            if (c7409rZ1B == null) {
                jSONObjectR4 = AbstractC0094Ax.r(str16, str9, "Pehle se 20 kaam schedule hain, naya NAHI joda. Boss se poochho koi purana hata dun?", false);
                if (AbstractC8011tn2.o(str7)) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put(str15, str7);
                return jSONObjectR4;
            }
            str17 = str9;
            AbstractC8909x83.b((Context) c9553zZ3.c, c7409rZ1B, c7409rZ1B.d);
            File file5 = AbstractC3806e6.a;
            long j12 = c7409rZ1B.a;
            long j13 = (c7409rZ1B.d - jCurrentTimeMillis) / ((long) 1000);
            if (obj == null) {
                str18 = str10;
            } else {
                ?? r2 = obj;
                str18 = r2.a + "-" + r2.b;
            }
            StringBuilder sbA4 = AbstractC2868ab2.a(j12, "TASK scheduled id=", " in_s=");
            sbA4.append(j13);
            PU1.h(sbA4, " repeat_min=", j3, " window=");
            sbA4.append(str18);
            sbA4.append(" window_src=");
            sbA4.append((Object) str13);
            AbstractC3806e6.c(sbA4.toString());
            jSONObject5 = jSONObject4;
            if (jSONObject5.has("needs_unlock")) {
                ValueOf = Boolean.valueOf(jSONObject5.optBoolean("needs_unlock"));
            } else {
                ValueOf = interfaceC4174fU2;
            }
            List list2 = AbstractC6535oH2.a;
            C0442Eg c0442Eg2 = C0442Eg.a;
            nu3 = Boolean.valueOf(C0442Eg.b.d());
            obj4 = Boolean.FALSE;
            if (nu3 instanceof NU1) {
                nu3 = obj4;
            }
            zBooleanValue2 = ((Boolean) nu3).booleanValue();
            context = (Context) c9553zZ3.c;
            systemService = context.getSystemService("keyguard");
            if (systemService instanceof KeyguardManager) {
                r4 = (KeyguardManager) systemService;
            } else {
                r4 = interfaceC4174fU2;
            }
            if (r4 == 0) {
                z = false;
            } else {
                z = false;
            }
            nu4 = Boolean.valueOf(z);
            obj5 = Boolean.FALSE;
            if (nu4 instanceof NU1) {
                nu4 = obj5;
            }
            boolean zBooleanValue5 = ((Boolean) nu4).booleanValue();
            EnumC7142qZ1 enumC7142qZ2 = c7409rZ1B.b;
            String str25 = c7409rZ1B.c;
            if (!zBooleanValue2) {
                zBooleanValue3 = false;
                break;
            }
            zBooleanValue3 = false;
            break;
            if (zBooleanValue3) {
                return AbstractC0094Ax.r(str16, str17, i(c7409rZ1B, jCurrentTimeMillis, zoneIdSystemDefault, false), true);
            }
            c9553zZ3.e = new C6267nH2(c7409rZ1B.a, C4133fJ2.b.get(), jCurrentTimeMillis);
            File file6 = AbstractC3806e6.a;
            AbstractC3806e6.c("TASK unlock consent asked id=" + c7409rZ1B.a);
            String strI2 = i(c7409rZ1B, jCurrentTimeMillis, zoneIdSystemDefault, false);
            strH = h(c7409rZ1B.a);
            C3302cC2 c3302cC5 = C3302cC2.a;
            strC = C3302cC2.c("appLockTaskUnlockAsk", new C5911ly1("id", strH));
            if (strC != null) {
                strE2 = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH, ")");
            } else {
                strE2 = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH, ")");
            }
            return AbstractC0094Ax.r(str16, str17, AbstractC3708dj.j(strI2, strE2), true);
        }
        if (i3 == 1) {
            Gg3.i(objE);
            return objE;
        }
        if (i3 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str26 = c9017xZ2.T;
        jSONObject6 = c9017xZ2.S;
        c9553zZ2 = c9017xZ2.R;
        Gg3.i(objE);
        objO = objE;
        strJ = str26;
        iOrdinal = ((OY1) objO).ordinal();
        str = "nothing_to_do";
        if (iOrdinal != 1) {
            AbstractC3806e6.c("TASK schedule refused: no time in the user's words");
            jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put("message", "Boss ki baat me koi time ya schedule nahi suna, isliye kuch schedule NAHI kiya. Agar unhone sach me kaha tha to poochho kab karna hai.");
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObject2.put("_reason", "nothing_to_do");
            }
            return jSONObject2.put("_words_gate", true);
        }
        if (iOrdinal != 3) {
            AbstractC3806e6.c("TASK schedule refused: inside a scheduled run, nobody spoke");
            jSONObject3 = new JSONObject();
            jSONObject3.put("success", false);
            jSONObject3.put("message", "Ye ek scheduled kaam chal raha hai, Boss ne abhi kuch nahi kaha. Naya kaam schedule NAHI kiya. Wahi karo jo is kaam me likha hai.");
            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                jSONObject3.put("_reason", "blocked_by_policy");
            }
            return jSONObject3;
        }
        Map map2 = AbstractC5534kZ1.a;
        abstractC6647oh3D = AbstractC5534kZ1.d(jSONObject6.optString("repeat"));
        if (abstractC6647oh3D instanceof C3661dZ1) {
            j = ((C3661dZ1) abstractC6647oh3D).a;
        } else {
            if (abstractC6647oh3D.equals(C3928eZ1.a)) {
                if (abstractC6647oh3D instanceof C4196fZ1) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC2951au1.f(((C4196fZ1) abstractC6647oh3D).a, "Har ", " minute bahut jaldi hai: har baar mujhe jagna padta hai, mic aur net chalta hai. Kam se kam har 15 minute rakh sakti hoon. Boss se poochho kitna rakhun."), false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR2;
                    }
                    jSONObjectR2.put("_reason", "needs_input");
                    return jSONObjectR2;
                }
                if (abstractC6647oh3D instanceof C4464gZ1) {
                    throw new C6288nN();
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Repeat '", ((C4464gZ1) abstractC6647oh3D).a, "' samajh nahi aaya. 'daily', 'hourly', 'weekly' ya minutes bhejo (jaise 120)."), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "needs_input");
                return jSONObjectR;
            }
            j = 0;
        }
        jCurrentTimeMillis = System.currentTimeMillis();
        zoneIdSystemDefault = ZoneId.systemDefault();
        dOptDouble = jSONObject6.optDouble("in_minutes", 0.0d);
        if (Double.isNaN(dOptDouble)) {
            jRound = 0;
        } else {
            jRound = Math.round(dOptDouble);
        }
        c9553zZ3 = c9553zZ2;
        if (jRound <= 0 || !AbstractC8011tn2.o(jSONObject6.optString("at"))) {
            str2 = "at";
        } else {
            str2 = "at";
            ArrayList arrayListD0 = AbstractC6552oM.d0(strJ, AbstractC6552oM.c0(new C6333nY0(UH0.b(3, 0L)), AbstractC6820pM.i(UH0.d(UH0.a, 0L, 3), UH0.g(2, 90000L))));
            Set set = AbstractC9339yk2.a;
            String strA = AbstractC9339yk2.a(arrayListD0, j > 0);
            if (strA != null) {
                AbstractC3806e6.c("TASK schedule: no time in the call, a time in his words: told the model");
                JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Kuch schedule NAHI kiya: at / in_minutes nahi aaya, par Boss ne time bola tha: \"", AbstractC0094Ax.g(strA, 160), "\". Abhi ka time ", NK.e(jCurrentTimeMillis, new SimpleDateFormat("HH:mm, EEE dd MMM", Locale.ENGLISH)), " hai. Isi se at (24-hour HH:mm, zaroorat ho to day) ya in_minutes khud nikaalo aur schedule_task turant dobara bulao. Boss se time dobara MAT poochho; sirf tab poochho jab ye time is kaam ka na lage."), false);
                if (AbstractC8011tn2.o(r12)) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "needs_input");
                return jSONObjectR6;
            }
        }
        str3 = r8;
        str4 = r10;
        strOptString = jSONObject6.optString(str2);
        strOptString2 = jSONObject6.optString("day");
        str5 = strJ;
        strE = "";
        if (jRound > 0) {
            if (strOptString != null || (string2 = AbstractC5868ln2.s0(strOptString).toString()) == null) {
                r0 = interfaceC4174fU2;
            } else {
                int length = string2.length();
                r0 = string2;
                if (length <= 0) {
                    r0 = interfaceC4174fU2;
                }
            }
            if (r0 == 0) {
                localTimeC = AbstractC5534kZ1.c(r0);
                if (localTimeC == null) {
                    c5000iZ1 = new C5266jZ1(AbstractC6079mb1.e("'", r0, "' samajh nahi aaya. at ko 24-hour 'HH:mm' me bhejo, jaise 19:30."));
                } else {
                    localDate = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(zoneIdSystemDefault).toLocalDate();
                    if (strOptString2 != null || (string = AbstractC5868ln2.s0(strOptString2).toString()) == null) {
                        lowerCase = interfaceC4174fU2;
                    } else {
                        lowerCase = string.toLowerCase(Locale.ROOT);
                    }
                    if (lowerCase == 0) {
                        lowerCase = "";
                    }
                    if (lowerCase.length() != 0 && !lowerCase.equals("today") && !lowerCase.equals("aaj")) {
                        if (lowerCase.equals("tomorrow") && !lowerCase.equals("kal")) {
                            if (lowerCase.equals("parso") || lowerCase.equals("day after tomorrow")) {
                                localDate = localDate.plusDays(2L);
                            } else {
                                DayOfWeek dayOfWeek = (DayOfWeek) AbstractC5534kZ1.a.get(lowerCase);
                                if (dayOfWeek != null) {
                                    localDate = localDate.plusDays(1L);
                                    while (localDate.getDayOfWeek() != dayOfWeek) {
                                        localDate = localDate.plusDays(1L);
                                    }
                                } else {
                                    try {
                                        nu1 = LocalDate.parse(lowerCase);
                                    } catch (Throwable th) {
                                        nu1 = new NU1(th);
                                    }
                                    if (nu1 instanceof NU1) {
                                        nu1 = interfaceC4174fU2;
                                    }
                                    localDate = (LocalDate) nu1;
                                }
                            }
                        }
                    }
                    if (localDate == null) {
                        if (strOptString2 == null) {
                            strOptString2 = "";
                        }
                        c5000iZ1 = new C5266jZ1(AbstractC6079mb1.e("Din '", strOptString2, "' samajh nahi aaya. 'today', 'tomorrow' ya YYYY-MM-DD bhejo."));
                    } else {
                        epochMilli = ZonedDateTime.of(localDate, localTimeC, zoneIdSystemDefault).toInstant().toEpochMilli();
                        if (epochMilli <= jCurrentTimeMillis) {
                            if (epochMilli - jCurrentTimeMillis > 31622400000L) {
                                c5000iZ1 = new C5266jZ1("Itna aage ka time nahi rakh sakti — ek saal ke andar ka batao.");
                            } else {
                                c5000iZ1 = new C5000iZ1(epochMilli);
                            }
                        } else if (strOptString2 != null || AbstractC8011tn2.o(strOptString2)) {
                            epochMilli = ZonedDateTime.of(localDate.plusDays(1L), localTimeC, zoneIdSystemDefault).toInstant().toEpochMilli();
                            if (epochMilli - jCurrentTimeMillis > 31622400000L) {
                                c5000iZ1 = new C5266jZ1("Itna aage ka time nahi rakh sakti — ek saal ke andar ka batao.");
                            } else {
                                c5000iZ1 = new C5000iZ1(epochMilli);
                            }
                        } else {
                            c5000iZ1 = new C5266jZ1("Ye time to nikal chuka hai. Aage ka time batao.");
                        }
                    }
                }
                if (c5000iZ1 instanceof C5000iZ1) {
                    str6 = str3;
                    if (c5000iZ1 instanceof C5266jZ1) {
                        throw new C6288nN();
                    }
                    jSONObjectR3 = AbstractC0094Ax.r(str6, "message", ((C5266jZ1) c5000iZ1).a, false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR3;
                    }
                    jSONObjectR3.put(str4, "needs_input");
                    return jSONObjectR3;
                }
                j2 = ((C5000iZ1) c5000iZ1).a;
                String strJ4 = AbstractC0094Ax.j("until", jSONObject6);
                if (1 <= j || j >= 1440) {
                    jSONObject4 = jSONObject6;
                    str7 = str;
                    str8 = str5;
                    str9 = "message";
                    String str27 = str3;
                    str10 = "none";
                    str11 = str27;
                    objH = interfaceC4174fU2;
                    str12 = str10;
                } else {
                    C3208br2 c3208br2 = C6874pZ1.a;
                    ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(j2).atZone(zoneIdSystemDefault);
                    int minute = zonedDateTimeAtZone.getMinute() + (zonedDateTimeAtZone.getHour() * 60);
                    if (strJ4.length() > 0) {
                        LocalTime localTimeC2 = AbstractC5534kZ1.c(strJ4);
                        if (localTimeC2 == null) {
                            JSONObject jSONObjectR7 = AbstractC0094Ax.r(str3, "message", AbstractC6079mb1.e("until '", strJ4, "' samajh nahi aaya, isliye kuch schedule NAHI kiya. 24-hour 'HH:mm' me bhejo, jaise 08:00."), false);
                            if (AbstractC8011tn2.o(r12)) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put(str4, "needs_input");
                            return jSONObjectR7;
                        }
                        str9 = "message";
                        String str28 = str3;
                        str10 = "none";
                        str11 = str28;
                        jSONObject4 = jSONObject6;
                        str7 = str;
                        c6070mZ1 = new C6070mZ1(localTimeC2.getHour(), localTimeC2.getMinute(), true);
                        str8 = str5;
                        str19 = "until";
                    } else {
                        jSONObject4 = jSONObject6;
                        str7 = str;
                        str9 = "message";
                        String str29 = str3;
                        str10 = "none";
                        str11 = str29;
                        str8 = str5;
                        C6338nZ1 c6338nZ1G = C6874pZ1.g(AbstractC6820pM.i(str8, UH0.d(UH0.a, 0L, 3), UH0.g(2, 90000L)));
                        if (c6338nZ1G == null || (c6070mZ2 = c6338nZ1G.b) == null) {
                            c6070mZ1 = interfaceC4174fU2;
                            str19 = str10;
                        } else {
                            c6070mZ1 = c6070mZ2;
                            str19 = "words";
                        }
                    }
                    if (c6070mZ1 != 0) {
                        objH = C6874pZ1.h(minute, c6070mZ1);
                        str12 = str19;
                    } else {
                        str12 = str19;
                        objH = null;
                    }
                }
                if (objH != null && 1 <= j && j < 60) {
                    File file7 = AbstractC3806e6.a;
                    AbstractC3806e6.c("TASK schedule refused: short repeat without an end repeat_min=" + j);
                    JSONObject jSONObjectR8 = AbstractC0094Ax.r(str11, str9, AbstractC3708dj.i(j, " minute wala kaam bina 'kab tak' ke NAHI lagaya, warna wo din-raat chalta rahega. Boss se poochho kis time se kis time tak (jaise 'subah 6 se 8 baje tak'), phir at aur until ke saath dobara bulao.", new StringBuilder("Har ")), false);
                    if (AbstractC8011tn2.o(r12)) {
                        return jSONObjectR8;
                    }
                    jSONObjectR8.put(str4, "needs_input");
                    return jSONObjectR8;
                }
                it = ((C7945tZ1) c9553zZ3.d).a().iterator();
                while (true) {
                    if (it.hasNext()) {
                        str13 = str12;
                        str14 = str4;
                        obj = objH;
                        obj2 = interfaceC4174fU2;
                        break;
                    }
                    next = it.next();
                    Iterator it4 = it;
                    c7409rZ2 = (C7409rZ1) next;
                    if (c7409rZ2.m) {
                        str13 = str12;
                        if (c7409rZ2.b == EnumC7142qZ1.TASK) {
                            str14 = str4;
                            obj6 = objH;
                            if (c7409rZ2.e == j && B83.h(c7409rZ2.c).equals(B83.h(str8))) {
                                j8 = c7409rZ2.d;
                                if (j8 == j2) {
                                    obj = obj6;
                                } else {
                                    obj = obj6;
                                    j9 = jCurrentTimeMillis - c7409rZ2.f;
                                    if (0 > j9 || j9 >= 120001 || Math.abs(j8 - j2) > 120000) {
                                    }
                                }
                                obj2 = next;
                                break;
                            }
                            obj = obj6;
                        }
                        it = it4;
                        str4 = str14;
                        str12 = str13;
                        objH = obj;
                    } else {
                        str13 = str12;
                    }
                    str14 = str4;
                    obj = objH;
                    it = it4;
                    str4 = str14;
                    str12 = str13;
                    objH = obj;
                }
                c7409rZ1 = (C7409rZ1) obj2;
                str15 = str14;
                j3 = j;
                if (c7409rZ1 != null) {
                    j5 = c7409rZ1.d;
                    if (j5 != j2) {
                        File file8 = AbstractC3806e6.a;
                        StringBuilder sbA5 = AbstractC2868ab2.a(c7409rZ1.a, "TASK same ask said back id=", " apart_s=");
                        sbA5.append((j2 - j5) / ((long) 1000));
                        AbstractC3806e6.c(sbA5.toString());
                    }
                    c6267nH2 = (C6267nH2) c9553zZ3.e;
                    if (c6267nH2 != null) {
                        j6 = c6267nH2.a;
                        j7 = c7409rZ1.a;
                        if (j6 == j7 && !c7409rZ1.o) {
                            strH2 = h(j7);
                            C3302cC2 c3302cC6 = C3302cC2.a;
                            strC2 = C3302cC2.c("appLockTaskUnlockAsk", new C5911ly1("id", strH2));
                            if (strC2 != null || (strH3 = AbstractC1329Mu.h(" ", AbstractC5868ln2.s0(strC2).toString())) == null) {
                                strE = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH2, ")");
                            } else {
                                strE = strH3;
                            }
                        }
                    }
                    return AbstractC0094Ax.r(str11, str9, AbstractC3708dj.j(i(c7409rZ1, jCurrentTimeMillis, zoneIdSystemDefault, true), strE), true);
                }
                str16 = str11;
                UH0 uh2 = UH0.a;
                j4 = UH0.f;
                if (j4 > 0 || jCurrentTimeMillis - j4 > 90000 || !AbstractC4510gi3.j((Context) c9553zZ3.c)) {
                    try {
                        C9238yN2 c9238yN6 = C9238yN2.a;
                        nu2 = Boolean.valueOf(C9238yN2.V("GUARD proof").a());
                    } catch (Throwable th2) {
                        nu2 = new NU1(th2);
                    }
                    obj3 = Boolean.FALSE;
                    if (nu2 instanceof NU1) {
                        nu2 = obj3;
                    }
                    zBooleanValue = ((Boolean) nu2).booleanValue();
                } else {
                    zBooleanValue = true;
                }
                c7409rZ1B = ((C7945tZ1) c9553zZ3.d).b(new C9285yZ1(str8, j2, j3, jCurrentTimeMillis, zBooleanValue, obj));
                if (c7409rZ1B == null) {
                    jSONObjectR4 = AbstractC0094Ax.r(str16, str9, "Pehle se 20 kaam schedule hain, naya NAHI joda. Boss se poochho koi purana hata dun?", false);
                    if (AbstractC8011tn2.o(str7)) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put(str15, str7);
                    return jSONObjectR4;
                }
                str17 = str9;
                AbstractC8909x83.b((Context) c9553zZ3.c, c7409rZ1B, c7409rZ1B.d);
                File file9 = AbstractC3806e6.a;
                long j14 = c7409rZ1B.a;
                long j15 = (c7409rZ1B.d - jCurrentTimeMillis) / ((long) 1000);
                if (obj == null) {
                    str18 = str10;
                } else {
                    ?? r3 = obj;
                    str18 = r3.a + "-" + r3.b;
                }
                StringBuilder sbA6 = AbstractC2868ab2.a(j14, "TASK scheduled id=", " in_s=");
                sbA6.append(j15);
                PU1.h(sbA6, " repeat_min=", j3, " window=");
                sbA6.append(str18);
                sbA6.append(" window_src=");
                sbA6.append((Object) str13);
                AbstractC3806e6.c(sbA6.toString());
                jSONObject5 = jSONObject4;
                if (jSONObject5.has("needs_unlock")) {
                    ValueOf = Boolean.valueOf(jSONObject5.optBoolean("needs_unlock"));
                } else {
                    ValueOf = interfaceC4174fU2;
                }
                List list3 = AbstractC6535oH2.a;
                try {
                    C0442Eg c0442Eg3 = C0442Eg.a;
                    nu3 = Boolean.valueOf(C0442Eg.b.d());
                } catch (Throwable th3) {
                    nu3 = new NU1(th3);
                }
                obj4 = Boolean.FALSE;
                if (nu3 instanceof NU1) {
                    nu3 = obj4;
                }
                zBooleanValue2 = ((Boolean) nu3).booleanValue();
                context = (Context) c9553zZ3.c;
                try {
                    try {
                        systemService = context.getSystemService("keyguard");
                        if (systemService instanceof KeyguardManager) {
                            r4 = (KeyguardManager) systemService;
                        } else {
                            r4 = interfaceC4174fU2;
                        }
                        if (r4 == 0 && r4.isDeviceSecure() && C4309fz1.a.h(context)) {
                            try {
                                z2 = context.getApplicationContext().getSharedPreferences("maya_lock", 0).getBoolean("auto_unlock", true);
                            } catch (Exception unused) {
                                z2 = true;
                            }
                            if (z2) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    } catch (Throwable th4) {
                        nu4 = new NU1(th4);
                    }
                } catch (Exception unused2) {
                }
                nu4 = Boolean.valueOf(z);
                obj5 = Boolean.FALSE;
                if (nu4 instanceof NU1) {
                    nu4 = obj5;
                }
                boolean zBooleanValue6 = ((Boolean) nu4).booleanValue();
                EnumC7142qZ1 enumC7142qZ3 = c7409rZ1B.b;
                String str210 = c7409rZ1B.c;
                if (!zBooleanValue2 || !zBooleanValue6 || enumC7142qZ3 != EnumC7142qZ1.TASK) {
                    zBooleanValue3 = false;
                    break;
                }
                if (ValueOf == 0) {
                    String strE3 = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(str210)), " ");
                    List list4 = AbstractC6535oH2.a;
                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                        Iterator it5 = list4.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                zBooleanValue3 = false;
                                break;
                            }
                            if (AbstractC5868ln2.x(strE3, (String) it5.next(), false)) {
                                zBooleanValue3 = true;
                                break;
                            }
                        }
                    } else {
                        zBooleanValue3 = false;
                        break;
                    }
                } else {
                    zBooleanValue3 = ValueOf.booleanValue();
                }
                if (zBooleanValue3) {
                    return AbstractC0094Ax.r(str16, str17, i(c7409rZ1B, jCurrentTimeMillis, zoneIdSystemDefault, false), true);
                }
                c9553zZ3.e = new C6267nH2(c7409rZ1B.a, C4133fJ2.b.get(), jCurrentTimeMillis);
                File file10 = AbstractC3806e6.a;
                AbstractC3806e6.c("TASK unlock consent asked id=" + c7409rZ1B.a);
                String strI3 = i(c7409rZ1B, jCurrentTimeMillis, zoneIdSystemDefault, false);
                strH = h(c7409rZ1B.a);
                C3302cC2 c3302cC7 = C3302cC2.a;
                strC = C3302cC2.c("appLockTaskUnlockAsk", new C5911ly1("id", strH));
                if (strC != null || (strE2 = AbstractC1329Mu.h(" ", AbstractC5868ln2.s0(strC).toString())) == null) {
                    strE2 = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH, ")");
                }
                return AbstractC0094Ax.r(str16, str17, AbstractC3708dj.j(strI3, strE2), true);
            }
            if (j > 0) {
                c5000iZ1 = new C5000iZ1((60000 * j) + jCurrentTimeMillis);
            } else {
                c5000iZ1 = new C5266jZ1("Time nahi mila, isliye kuch schedule NAHI kiya. Boss se poochho kab karna hai (jaise 'shaam 7 baje' ya '20 minute baad'), phir at ya in_minutes ke saath dobara bulao.");
            }
        } else if (jRound > 527040) {
            c5000iZ1 = new C5266jZ1("Itna aage ka time nahi rakh sakti — ek saal ke andar ka batao.");
        } else {
            c5000iZ1 = new C5000iZ1((jRound * 60000) + jCurrentTimeMillis);
        }
        str3 = str3;
        str = "nothing_to_do";
        if (c5000iZ1 instanceof C5000iZ1) {
            str6 = str3;
            if (c5000iZ1 instanceof C5266jZ1) {
                throw new C6288nN();
            }
            jSONObjectR3 = AbstractC0094Ax.r(str6, "message", ((C5266jZ1) c5000iZ1).a, false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put(str4, "needs_input");
            return jSONObjectR3;
        }
        j2 = ((C5000iZ1) c5000iZ1).a;
        String strJ5 = AbstractC0094Ax.j("until", jSONObject6);
        if (1 <= j) {
            jSONObject4 = jSONObject6;
            str7 = str;
            str8 = str5;
            str9 = "message";
            String str211 = str3;
            str10 = "none";
            str11 = str211;
            objH = interfaceC4174fU2;
            str12 = str10;
        } else {
            jSONObject4 = jSONObject6;
            str7 = str;
            str8 = str5;
            str9 = "message";
            String str212 = str3;
            str10 = "none";
            str11 = str212;
            objH = interfaceC4174fU2;
            str12 = str10;
        }
        if (objH != null) {
        }
        it = ((C7945tZ1) c9553zZ3.d).a().iterator();
        while (true) {
            if (it.hasNext()) {
                str13 = str12;
                str14 = str4;
                obj = objH;
                obj2 = interfaceC4174fU2;
                break;
            }
            next = it.next();
            Iterator it6 = it;
            c7409rZ2 = (C7409rZ1) next;
            if (c7409rZ2.m) {
                str13 = str12;
                if (c7409rZ2.b == EnumC7142qZ1.TASK) {
                    str14 = str4;
                    obj6 = objH;
                    if (c7409rZ2.e == j) {
                        j8 = c7409rZ2.d;
                        if (j8 == j2) {
                            obj = obj6;
                        } else {
                            obj = obj6;
                            j9 = jCurrentTimeMillis - c7409rZ2.f;
                            if (0 > j9) {
                                continue;
                            }
                        }
                        obj2 = next;
                        break;
                    }
                    obj = obj6;
                }
                it = it6;
                str4 = str14;
                str12 = str13;
                objH = obj;
            } else {
                str13 = str12;
            }
            str14 = str4;
            obj = objH;
            it = it6;
            str4 = str14;
            str12 = str13;
            objH = obj;
        }
        c7409rZ1 = (C7409rZ1) obj2;
        str15 = str14;
        j3 = j;
        if (c7409rZ1 != null) {
            j5 = c7409rZ1.d;
            if (j5 != j2) {
                File file11 = AbstractC3806e6.a;
                StringBuilder sbA7 = AbstractC2868ab2.a(c7409rZ1.a, "TASK same ask said back id=", " apart_s=");
                sbA7.append((j2 - j5) / ((long) 1000));
                AbstractC3806e6.c(sbA7.toString());
            }
            c6267nH2 = (C6267nH2) c9553zZ3.e;
            if (c6267nH2 != null) {
                j6 = c6267nH2.a;
                j7 = c7409rZ1.a;
                if (j6 == j7) {
                    strH2 = h(j7);
                    C3302cC2 c3302cC8 = C3302cC2.a;
                    strC2 = C3302cC2.c("appLockTaskUnlockAsk", new C5911ly1("id", strH2));
                    if (strC2 != null) {
                        strE = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH2, ")");
                    } else {
                        strE = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH2, ")");
                    }
                }
            }
            return AbstractC0094Ax.r(str11, str9, AbstractC3708dj.j(i(c7409rZ1, jCurrentTimeMillis, zoneIdSystemDefault, true), strE), true);
        }
        str16 = str11;
        UH0 uh3 = UH0.a;
        j4 = UH0.f;
        if (j4 > 0) {
            C9238yN2 c9238yN7 = C9238yN2.a;
            nu2 = Boolean.valueOf(C9238yN2.V("GUARD proof").a());
            obj3 = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj3;
            }
            zBooleanValue = ((Boolean) nu2).booleanValue();
        } else {
            C9238yN2 c9238yN8 = C9238yN2.a;
            nu2 = Boolean.valueOf(C9238yN2.V("GUARD proof").a());
            obj3 = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj3;
            }
            zBooleanValue = ((Boolean) nu2).booleanValue();
        }
        c7409rZ1B = ((C7945tZ1) c9553zZ3.d).b(new C9285yZ1(str8, j2, j3, jCurrentTimeMillis, zBooleanValue, obj));
        if (c7409rZ1B == null) {
            jSONObjectR4 = AbstractC0094Ax.r(str16, str9, "Pehle se 20 kaam schedule hain, naya NAHI joda. Boss se poochho koi purana hata dun?", false);
            if (AbstractC8011tn2.o(str7)) {
                return jSONObjectR4;
            }
            jSONObjectR4.put(str15, str7);
            return jSONObjectR4;
        }
        str17 = str9;
        AbstractC8909x83.b((Context) c9553zZ3.c, c7409rZ1B, c7409rZ1B.d);
        File file12 = AbstractC3806e6.a;
        long j16 = c7409rZ1B.a;
        long j17 = (c7409rZ1B.d - jCurrentTimeMillis) / ((long) 1000);
        if (obj == null) {
            str18 = str10;
        } else {
            ?? r5 = obj;
            str18 = r5.a + "-" + r5.b;
        }
        StringBuilder sbA8 = AbstractC2868ab2.a(j16, "TASK scheduled id=", " in_s=");
        sbA8.append(j17);
        PU1.h(sbA8, " repeat_min=", j3, " window=");
        sbA8.append(str18);
        sbA8.append(" window_src=");
        sbA8.append((Object) str13);
        AbstractC3806e6.c(sbA8.toString());
        jSONObject5 = jSONObject4;
        if (jSONObject5.has("needs_unlock")) {
            ValueOf = Boolean.valueOf(jSONObject5.optBoolean("needs_unlock"));
        } else {
            ValueOf = interfaceC4174fU2;
        }
        List list5 = AbstractC6535oH2.a;
        C0442Eg c0442Eg4 = C0442Eg.a;
        nu3 = Boolean.valueOf(C0442Eg.b.d());
        obj4 = Boolean.FALSE;
        if (nu3 instanceof NU1) {
            nu3 = obj4;
        }
        zBooleanValue2 = ((Boolean) nu3).booleanValue();
        context = (Context) c9553zZ3.c;
        systemService = context.getSystemService("keyguard");
        if (systemService instanceof KeyguardManager) {
            r4 = (KeyguardManager) systemService;
        } else {
            r4 = interfaceC4174fU2;
        }
        if (r4 == 0) {
            z = false;
        } else {
            z = false;
        }
        nu4 = Boolean.valueOf(z);
        obj5 = Boolean.FALSE;
        if (nu4 instanceof NU1) {
            nu4 = obj5;
        }
        boolean zBooleanValue7 = ((Boolean) nu4).booleanValue();
        EnumC7142qZ1 enumC7142qZ4 = c7409rZ1B.b;
        String str213 = c7409rZ1B.c;
        if (!zBooleanValue2) {
            zBooleanValue3 = false;
            break;
        }
        zBooleanValue3 = false;
        break;
        if (zBooleanValue3) {
            return AbstractC0094Ax.r(str16, str17, i(c7409rZ1B, jCurrentTimeMillis, zoneIdSystemDefault, false), true);
        }
        c9553zZ3.e = new C6267nH2(c7409rZ1B.a, C4133fJ2.b.get(), jCurrentTimeMillis);
        File file13 = AbstractC3806e6.a;
        AbstractC3806e6.c("TASK unlock consent asked id=" + c7409rZ1B.a);
        String strI4 = i(c7409rZ1B, jCurrentTimeMillis, zoneIdSystemDefault, false);
        strH = h(c7409rZ1B.a);
        C3302cC2 c3302cC9 = C3302cC2.a;
        strC = C3302cC2.c("appLockTaskUnlockAsk", new C5911ly1("id", strH));
        if (strC != null) {
            strE2 = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH, ")");
        } else {
            strE2 = AbstractC6079mb1.e(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH, ")");
        }
        return AbstractC0094Ax.r(str16, str17, AbstractC3708dj.j(strI4, strE2), true);
    }

    public static String h(long j) {
        return AbstractC5868ln2.U(String.valueOf(j % 10000), 4, '0');
    }

    public static String i(C7409rZ1 c7409rZ1, long j, ZoneId zoneId, boolean z) {
        String strH;
        Map map = AbstractC5534kZ1.a;
        String strG = AbstractC5534kZ1.g(c7409rZ1.d, j, zoneId);
        C6606oZ1 c6606oZ1C = c7409rZ1.c();
        if (c7409rZ1.b()) {
            long j2 = c7409rZ1.e;
            if (c6606oZ1C != null) {
                C3208br2 c3208br2 = C6874pZ1.a;
                strH = AbstractC6079mb1.f(", phir roz sirf ", C6874pZ1.c(c6606oZ1C), " ", AbstractC5534kZ1.e(j2), " (us ke baad agle din tak nahi)");
            } else {
                strH = AbstractC1329Mu.h(", phir ", AbstractC5534kZ1.e(j2));
            }
        } else {
            strH = "";
        }
        return AbstractC1329Mu.j(AbstractC2868ab2.c(z ? "Ye pehle se schedule hai" : "Schedule kar diya", ": ", strG, strH, " — \""), c7409rZ1.c, "\" (id ", h(c7409rZ1.a), "). Us time main khud uth ke ye kar dungi. Boss ko exact time bata do.");
    }

    public static Object j(Context context, JSONObject jSONObject, AbstractC4710hU abstractC4710hU) {
        ZP1 zp1 = ZP1.i;
        Set set = AbstractC8173uP1.a;
        String strOptString = jSONObject.optString("video");
        String strOptString2 = jSONObject.optString("media_hint");
        String strOptString3 = jSONObject.optString("path");
        String string = AbstractC5868ln2.s0(strOptString).toString();
        if (string.length() == 0) {
            string = AbstractC5868ln2.s0(strOptString2).toString();
        }
        if (string.length() == 0) {
            string = AbstractC5868ln2.s0(strOptString3).toString();
        }
        return AbstractC5030if3.h(AbstractC5651l00.b, new AP1(null, context, string), abstractC4710hU);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        switch (this.a) {
            case 0:
                return AbstractC5030if3.h(AbstractC5651l00.b, new C8749wZ1(str, this, jSONObject, null), interfaceC4174fU);
            default:
                if (AbstractC2894ag3.b(str, "post_to_social")) {
                    return g(jSONObject, interfaceC4174fU);
                }
                return AbstractC2894ag3.b(str, "reel_editor") ? f(jSONObject, interfaceC4174fU) : AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        switch (this.a) {
            case 0:
                return AbstractC6820pM.i(C7854tC2.a("schedule_task"), C7854tC2.a("list_scheduled_tasks"), C7854tC2.a("cancel_scheduled_task"));
            default:
                return AbstractC6820pM.i(C7854tC2.a("post_to_social"), C7854tC2.a("reel_editor"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0233  */
    /* JADX WARN: Code duplicated, block: B:143:0x023d  */
    /* JADX WARN: Code duplicated, block: B:146:0x024c  */
    /* JADX WARN: Code duplicated, block: B:147:0x024e  */
    /* JADX WARN: Code duplicated, block: B:226:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0253 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:? A[LOOP:0: B:141:0x0237->B:228:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object e(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8481vZ1 c8481vZ1;
        C6267nH2 c6267nH2;
        C8481vZ1 c8481vZ2;
        Object obj;
        C7409rZ1 c7409rZ1;
        C9553zZ1 c9553zZ1;
        Object nu1;
        int i;
        String str;
        List list;
        Iterator it;
        Object nu2;
        if (interfaceC4174fU instanceof C8481vZ1) {
            c8481vZ1 = (C8481vZ1) interfaceC4174fU;
            int i2 = c8481vZ1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8481vZ1.W = i2 - Integer.MIN_VALUE;
            } else {
                c8481vZ1 = new C8481vZ1(this, interfaceC4174fU);
            }
        } else {
            c8481vZ1 = new C8481vZ1(this, interfaceC4174fU);
        }
        Object obj2 = c8481vZ1.U;
        XU xu = XU.O;
        int i3 = c8481vZ1.W;
        if (i3 == 0) {
            Gg3.i(obj2);
            c6267nH2 = (C6267nH2) this.e;
            String strX0 = AbstractC5868ln2.x0(AbstractC0094Ax.j("task_id", jSONObject), '#');
            Iterator it2 = ((C7945tZ1) this.d).a().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    c8481vZ2 = c8481vZ1;
                    obj = null;
                    break;
                }
                Object next = it2.next();
                C7409rZ1 c7409rZ2 = (C7409rZ1) next;
                if (strX0.length() > 0) {
                    c8481vZ2 = c8481vZ1;
                    if (AbstractC2894ag3.b(String.valueOf(c7409rZ2.a), strX0) || AbstractC8011tn2.l(String.valueOf(c7409rZ2.a), strX0, false)) {
                        obj = next;
                        break;
                    }
                    it2 = it2;
                    c8481vZ1 = c8481vZ2;
                } else {
                    c8481vZ2 = c8481vZ1;
                    if (c6267nH2 != null) {
                        if (c7409rZ2.a == c6267nH2.a) {
                            obj = next;
                            break;
                        }
                    }
                    it2 = it2;
                    c8481vZ1 = c8481vZ2;
                }
            }
            C7409rZ1 c7409rZ3 = (C7409rZ1) obj;
            if (c7409rZ3 == null) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Aisa koi scheduled kaam nahi mila. list_scheduled_tasks se dekh lo.", false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put("_reason", "not_found");
                }
                return jSONObjectR;
            }
            if (c7409rZ3.o) {
                String str2 = c7409rZ3.c;
                C3302cC2 c3302cC2 = C3302cC2.a;
                String strC = C3302cC2.c("appLockTaskConsentStored", new C5911ly1("task", str2));
                return AbstractC0094Ax.r("success", "message", strC != null ? strC : "Phone kholne ki haan save ho gayi.", true);
            }
            if (c6267nH2 != null && c6267nH2.a == c7409rZ3.a) {
                long j = c6267nH2.b;
                C8481vZ1 c8481vZ3 = c8481vZ2;
                c8481vZ3.R = this;
                c8481vZ3.S = c6267nH2;
                c8481vZ3.T = c7409rZ3;
                c8481vZ3.W = 1;
                if (Rg3.y(j, c8481vZ3, "schedule_task") == xu) {
                    return xu;
                }
            }
            c7409rZ1 = c7409rZ3;
            c9553zZ1 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7409rZ1 = c8481vZ1.T;
            c6267nH2 = c8481vZ1.S;
            c9553zZ1 = c8481vZ1.R;
            Gg3.i(obj2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strD = UH0.d(UH0.a, 0L, 3);
        if (strD == null) {
            strD = UH0.g(3, 0L);
        }
        String str3 = strD;
        List list2 = AbstractC6535oH2.a;
        long j2 = c7409rZ1.a;
        long j3 = C4133fJ2.b.get();
        try {
            C0442Eg c0442Eg = C0442Eg.a;
            if (C0442Eg.b.d() && C0442Eg.b.j()) {
                ZQ0 zq0 = ZQ0.a;
                if (ZQ0.b.c || C0442Eg.b.g() || ZQ0.a(jCurrentTimeMillis)) {
                    nu1 = Boolean.valueOf(z);
                } else {
                    try {
                        C9238yN2 c9238yN2 = C9238yN2.a;
                        nu2 = Boolean.valueOf(C9238yN2.F() && C9238yN2.y());
                    } catch (Throwable th) {
                        nu2 = new NU1(th);
                    }
                    Object obj3 = Boolean.FALSE;
                    if (nu2 instanceof NU1) {
                        nu2 = obj3;
                    }
                    if (((Boolean) nu2).booleanValue()) {
                        C9238yN2 c9238yN3 = C9238yN2.a;
                        boolean z = C9238yN2.X();
                        nu1 = Boolean.valueOf(z);
                    }
                    nu1 = Boolean.valueOf(z);
                }
            } else {
                nu1 = Boolean.valueOf(z);
            }
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        Object obj4 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj4;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        if (c6267nH2 == null || c6267nH2.a != j2) {
            i = 2;
        } else {
            long j4 = c6267nH2.c;
            if (jCurrentTimeMillis - j4 > 300000 || jCurrentTimeMillis < j4) {
                i = 3;
            } else if (j3 <= c6267nH2.b) {
                i = 4;
            } else {
                i = 6;
                if (str3 != null && !AbstractC8011tn2.o(str3)) {
                    if (AbstractC6535oH2.a(str3)) {
                        i = 5;
                    } else if (!BX2.a(str3)) {
                        String strE = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(str3)), " ");
                        List list3 = AbstractC6535oH2.b;
                        if ((list3 instanceof Collection) && list3.isEmpty()) {
                            list = AbstractC6535oH2.d;
                            if (list instanceof Collection) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                            if (zBooleanValue) {
                                                i = 1;
                                            } else {
                                                i = 7;
                                            }
                                        }
                                    }
                                }
                            } else {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                            if (zBooleanValue) {
                                                i = 7;
                                            } else {
                                                i = 1;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            Iterator it3 = list3.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    list = AbstractC6535oH2.d;
                                    if ((list instanceof Collection) || !list.isEmpty()) {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                                }
                                            }
                                        }
                                    }
                                } else if (AbstractC5868ln2.x(strE, (String) it3.next(), false)) {
                                }
                                if (zBooleanValue) {
                                    i = 7;
                                } else {
                                    i = 1;
                                }
                            }
                        }
                    } else if (zBooleanValue) {
                        i = 7;
                    } else {
                        i = 1;
                    }
                }
            }
        }
        File file = AbstractC3806e6.a;
        long j5 = c7409rZ1.a;
        switch (i) {
            case 1:
                str = "stored";
                break;
            case 2:
                str = "not_asked";
                break;
            case 3:
                str = "expired";
                break;
            case 4:
                str = "not_answered";
                break;
            case 5:
                str = "said_no";
                break;
            case 6:
                str = "not_a_yes";
                break;
            case 7:
                str = "not_owner";
                break;
            default:
                throw null;
        }
        AbstractC3806e6.c("TASK unlock consent id=" + j5 + " outcome=" + str);
        List list4 = AbstractC6535oH2.a;
        switch (AbstractC0094Ax.C(i)) {
            case 0:
            case 1:
            case 2:
            case 4:
                C6267nH2 c6267nH3 = (C6267nH2) c9553zZ1.e;
                if (c6267nH3 != null && c6267nH3.a == c7409rZ1.a) {
                    c9553zZ1.e = null;
                }
                break;
            case 3:
            case 5:
            case 6:
                break;
            default:
                throw new C6288nN();
        }
        switch (AbstractC0094Ax.C(i)) {
            case 0:
                ((C7945tZ1) c9553zZ1.d).h(c7409rZ1.a, C7677sZ1.S);
                String str4 = c7409rZ1.c;
                C3302cC2 c3302cC3 = C3302cC2.a;
                String strC2 = C3302cC2.c("appLockTaskConsentStored", new C5911ly1("task", str4));
                return AbstractC0094Ax.r("success", "message", strC2 != null ? strC2 : "Phone kholne ki haan save ho gayi.", true);
            case 1:
            case 2:
                c9553zZ1.e = new C6267nH2(c7409rZ1.a, C4133fJ2.b.get(), jCurrentTimeMillis);
                String strH = h(c7409rZ1.a);
                C3302cC2 c3302cC4 = C3302cC2.a;
                String strC3 = C3302cC2.c("appLockTaskConsentNotAsked", new C5911ly1("id", strH));
                if (strC3 == null) {
                    strC3 = AbstractC6079mb1.e("Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", strH, ")");
                }
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", strC3, false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "needs_input");
                return jSONObjectR2;
            case 3:
                C3302cC2 c3302cC5 = C3302cC2.a;
                String strC4 = C3302cC2.c("appLockTaskConsentNotYet", new C5911ly1[0]);
                JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", strC4 != null ? strC4 : "Phone kholne ki haan save NAHI hui.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "needs_input");
                return jSONObjectR3;
            case 4:
                C3302cC2 c3302cC6 = C3302cC2.a;
                String strC5 = C3302cC2.c("appLockTaskConsentNo", new C5911ly1[0]);
                JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", strC5 != null ? strC5 : "Phone kholne ki haan save NAHI hui.", false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "nothing_to_do");
                return jSONObjectR4;
            case 5:
                long j6 = c7409rZ1.a;
                c9553zZ1.getClass();
                String strH2 = h(j6);
                C3302cC2 c3302cC7 = C3302cC2.a;
                String strC6 = C3302cC2.c("appLockTaskConsentUnclear", new C5911ly1("id", strH2));
                if (strC6 == null) {
                    String strC7 = C3302cC2.c("appLockTaskConsentNo", new C5911ly1[0]);
                    strC6 = strC7 != null ? strC7 : "Phone kholne ki haan save NAHI hui.";
                }
                JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", strC6, false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR5;
                }
                jSONObjectR5.put("_reason", "needs_input");
                return jSONObjectR5;
            case 6:
                C3302cC2 c3302cC8 = C3302cC2.a;
                String strC8 = C3302cC2.c("appLockTaskConsentNotOwner", new C5911ly1[0]);
                JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", strC8 != null ? strC8 : "Phone kholne ki haan save NAHI hui.", false);
                if (AbstractC8011tn2.o("blocked_by_policy")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "blocked_by_policy");
                return jSONObjectR6;
            default:
                throw new C6288nN();
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0133  */
    /* JADX WARN: Code duplicated, block: B:77:0x0173 A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:13:0x003f, B:75:0x016f, B:77:0x0173, B:84:0x018a, B:87:0x019c, B:80:0x0181, B:90:0x01a9), top: B:102:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:79:0x017e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181 A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:13:0x003f, B:75:0x016f, B:77:0x0173, B:84:0x018a, B:87:0x019c, B:80:0x0181, B:90:0x01a9), top: B:102:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0185  */
    /* JADX WARN: Code duplicated, block: B:83:0x0188  */
    /* JADX WARN: Code duplicated, block: B:86:0x019b  */
    /* JADX WARN: Code duplicated, block: B:87:0x019c A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #1 {all -> 0x0046, blocks: (B:13:0x003f, B:75:0x016f, B:77:0x0173, B:84:0x018a, B:87:0x019c, B:80:0x0181, B:90:0x01a9), top: B:102:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01a9 A[Catch: all -> 0x0046, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0046, blocks: (B:13:0x003f, B:75:0x016f, B:77:0x0173, B:84:0x018a, B:87:0x019c, B:80:0x0181, B:90:0x01a9), top: B:102:0x003f }] */
    public Object f(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4241fi2 c4241fi2;
        C9553zZ1 c9553zZ1;
        Context context;
        EnumC2778aF1 enumC2778aF1;
        String str;
        C9553zZ1 c9553zZ2;
        FP1 fp1;
        String str2;
        AbstractC6651oi2 abstractC6651oi2;
        String str3;
        JSONObject jSONObject2;
        if (interfaceC4174fU instanceof C4241fi2) {
            c4241fi2 = (C4241fi2) interfaceC4174fU;
            int i = c4241fi2.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4241fi2.X = i - Integer.MIN_VALUE;
            } else {
                c4241fi2 = new C4241fi2(this, interfaceC4174fU);
            }
        } else {
            c4241fi2 = new C4241fi2(this, interfaceC4174fU);
        }
        Object obj = c4241fi2.V;
        XU xu = XU.O;
        int i2 = c4241fi2.X;
        if (i2 == 0) {
            Gg3.i(obj);
            if (((A11) this.c).b()) {
                return AbstractC0094Ax.r("success", "message", "Ek post ya task pehle se chal raha hai — usko hone do ya cancel karo, phir reel editor kholungi.", false);
            }
            Context context2 = MayaApplication.O;
            Context context3 = MayaApplication.O;
            if (context3 == null) {
                return AbstractC0094Ax.r("success", "message", "App abhi poori tarah chalu nahi hui — ek second baad dobara bolo.", false);
            }
            String strB = X03.b(jSONObject.optString("platform", "instagram"));
            if (strB.equals("both")) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Reel editor ek baar me ek hi app ka khulta hai — platform me 'instagram' ya 'facebook' do. Dono pe seedha daalna ho to post_to_social use karo.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            EnumC2778aF1 enumC2778aF2 = strB.equals("facebook") ? EnumC2778aF1.S : EnumC2778aF1.R;
            c4241fi2.R = this;
            c4241fi2.S = context3;
            c4241fi2.T = enumC2778aF2;
            c4241fi2.X = 1;
            Object objJ = j(context3, jSONObject, c4241fi2);
            if (objJ == xu) {
                return xu;
            }
            c9553zZ1 = this;
            EnumC2778aF1 enumC2778aF3 = enumC2778aF2;
            obj = objJ;
            context = context3;
            enumC2778aF1 = enumC2778aF3;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = c4241fi2.U;
                fp1 = (FP1) c4241fi2.T;
                enumC2778aF1 = (EnumC2778aF1) c4241fi2.S;
                c9553zZ2 = c4241fi2.R;
                try {
                    Gg3.i(obj);
                    str = "_reason";
                    abstractC6651oi2 = (AbstractC6651oi2) obj;
                    if (abstractC6651oi2 != null) {
                        String strF = Yf3.f(enumC2778aF1, fp1.a.b, fp1.b);
                        c9553zZ2.e = new C6714oy0(str2, System.currentTimeMillis(), strF);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("success", true);
                        jSONObject3.put("message", strF);
                        ((AtomicBoolean) c9553zZ2.d).set(false);
                        return jSONObject3;
                    }
                    String strE = Yf3.e(abstractC6651oi2);
                    c9553zZ2.getClass();
                    if (abstractC6651oi2 instanceof C5044ii2) {
                        str3 = "not_found";
                    } else if (abstractC6651oi2 instanceof C5311ji2) {
                        str3 = "needs_permission";
                    } else {
                        str3 = "error";
                    }
                    jSONObject2 = new JSONObject();
                    jSONObject2.put("success", false);
                    jSONObject2.put("message", strE);
                    if (AbstractC8011tn2.o(str3)) {
                        jSONObject2.put(str, str3);
                    }
                    ((AtomicBoolean) c9553zZ2.d).set(false);
                    return jSONObject2;
                } catch (Throwable th) {
                    th = th;
                    ((AtomicBoolean) c9553zZ2.d).set(false);
                    throw th;
                }
            }
            EnumC2778aF1 enumC2778aF4 = (EnumC2778aF1) c4241fi2.T;
            Context context4 = (Context) c4241fi2.S;
            c9553zZ1 = c4241fi2.R;
            Gg3.i(obj);
            enumC2778aF1 = enumC2778aF4;
            context = context4;
        }
        GP1 gp1 = (GP1) obj;
        if (gp1 instanceof EP1) {
            EP1 ep1 = (EP1) gp1;
            String str4 = ep1.a;
            String str5 = ep1.b;
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", str4, false);
            if (str5 != null && !AbstractC8011tn2.o(str5)) {
                jSONObjectR2.put("_reason", str5);
            }
            return jSONObjectR2;
        }
        if (!(gp1 instanceof FP1)) {
            throw new C6288nN();
        }
        FP1 fp2 = (FP1) gp1;
        String str6 = enumC2778aF1.name() + "|" + fp2.a.a;
        C6714oy0 c6714oy0 = (C6714oy0) c9553zZ1.e;
        if (c6714oy0 != null) {
            if (AbstractC2894ag3.b(c6714oy0.a, str6)) {
                str = "_reason";
                if (System.currentTimeMillis() - c6714oy0.c >= 8000) {
                }
                if (c6714oy0 != null) {
                    return AbstractC0094Ax.r("success", "message", c6714oy0.b, true);
                }
            } else {
                str = "_reason";
            }
            c6714oy0 = null;
            if (c6714oy0 != null) {
                return AbstractC0094Ax.r("success", "message", c6714oy0.b, true);
            }
        } else {
            str = "_reason";
        }
        if (!((AtomicBoolean) c9553zZ1.d).compareAndSet(false, true)) {
            return AbstractC0094Ax.r("success", "message", "Reel editor khul hi raha hai — dobara nahi khol rahi. Pehli call ke result ka intezaar karo.", true);
        }
        try {
            ZP1 zp1 = ZP1.i;
            IP1 ip1 = fp2.a;
            c4241fi2.R = c9553zZ1;
            c4241fi2.S = enumC2778aF1;
            c4241fi2.T = fp2;
            c4241fi2.U = str6;
            c4241fi2.X = 2;
            Object objH = AbstractC5030if3.h(AbstractC5651l00.a, new BP1(enumC2778aF1, ip1, context, null), c4241fi2);
            if (objH == xu) {
                return xu;
            }
            fp1 = fp2;
            c9553zZ2 = c9553zZ1;
            obj = objH;
            str2 = str6;
            abstractC6651oi2 = (AbstractC6651oi2) obj;
            if (abstractC6651oi2 != null) {
                String strF2 = Yf3.f(enumC2778aF1, fp1.a.b, fp1.b);
                c9553zZ2.e = new C6714oy0(str2, System.currentTimeMillis(), strF2);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("success", true);
                jSONObject4.put("message", strF2);
                ((AtomicBoolean) c9553zZ2.d).set(false);
                return jSONObject4;
            }
            String strE2 = Yf3.e(abstractC6651oi2);
            c9553zZ2.getClass();
            if (abstractC6651oi2 instanceof C5044ii2) {
                str3 = "not_found";
            } else if (abstractC6651oi2 instanceof C5311ji2) {
                str3 = "needs_permission";
            } else {
                str3 = "error";
            }
            jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put("message", strE2);
            if (AbstractC8011tn2.o(str3)) {
                jSONObject2.put(str, str3);
            }
            ((AtomicBoolean) c9553zZ2.d).set(false);
            return jSONObject2;
        } catch (Throwable th2) {
            th = th2;
            c9553zZ2 = c9553zZ1;
            ((AtomicBoolean) c9553zZ2.d).set(false);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object g(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4509gi2 c4509gi2;
        Context context;
        String strB;
        List listF;
        C9553zZ1 c9553zZ1;
        String str;
        String str2;
        String strE;
        if (interfaceC4174fU instanceof C4509gi2) {
            c4509gi2 = (C4509gi2) interfaceC4174fU;
            int i = c4509gi2.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4509gi2.Z = i - Integer.MIN_VALUE;
            } else {
                c4509gi2 = new C4509gi2(this, interfaceC4174fU);
            }
        } else {
            c4509gi2 = new C4509gi2(this, interfaceC4174fU);
        }
        Object obj = c4509gi2.X;
        XU xu = XU.O;
        int i2 = c4509gi2.Z;
        if (i2 == 0) {
            Gg3.i(obj);
            if (((A11) this.c).b()) {
                return AbstractC0094Ax.r("success", "message", "Ek post pehle se ho rahi hai — usko hone do ya cancel karo.", false);
            }
            Context context2 = MayaApplication.O;
            context = MayaApplication.O;
            if (context == null) {
                return AbstractC0094Ax.r("success", "message", "App abhi poori tarah chalu nahi hui — ek second baad dobara bolo.", false);
            }
            strB = X03.b(jSONObject.optString("platform", "instagram"));
            C8977xP1 c8977xP1 = C8977xP1.h;
            listF = Zf3.f(strB);
            String string = AbstractC5868ln2.s0(jSONObject.optString("caption", "")).toString();
            String string2 = AbstractC5868ln2.s0(jSONObject.optString("caption_style", "funny")).toString();
            c4509gi2.R = this;
            c4509gi2.S = context;
            c4509gi2.T = strB;
            c4509gi2.U = listF;
            c4509gi2.V = string;
            c4509gi2.W = string2;
            c4509gi2.Z = 1;
            Object objJ = j(context, jSONObject, c4509gi2);
            if (objJ == xu) {
                return xu;
            }
            c9553zZ1 = this;
            str = string;
            str2 = string2;
            obj = objJ;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = c4509gi2.W;
            String str4 = c4509gi2.V;
            listF = c4509gi2.U;
            strB = c4509gi2.T;
            context = c4509gi2.S;
            c9553zZ1 = c4509gi2.R;
            Gg3.i(obj);
            str2 = str3;
            str = str4;
        }
        String str5 = strB;
        List list = listF;
        GP1 gp1 = (GP1) obj;
        if (gp1 instanceof EP1) {
            EP1 ep1 = (EP1) gp1;
            String str6 = ep1.a;
            String str7 = ep1.b;
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", str6, false);
            if (str7 != null && !AbstractC8011tn2.o(str7)) {
                jSONObjectR.put("_reason", str7);
            }
            return jSONObjectR;
        }
        if (!(gp1 instanceof FP1)) {
            throw new C6288nN();
        }
        FP1 fp1 = (FP1) gp1;
        if (str.length() == 0) {
            boolean z = fp1.b instanceof C7369rP1;
        }
        ZP1 zp1 = ZP1.i;
        IP1 ip1 = fp1.a;
        ZP1 zp2 = ZP1.i;
        if (zp2 != null) {
            zp2.r();
        }
        ZP1 zp3 = new ZP1(context.getApplicationContext(), list, ip1);
        for (C9513zP1 c9513zP1 : zp3.d) {
            ConcurrentHashMap concurrentHashMap = AbstractC9079xm2.a;
            String str8 = c9513zP1.c;
            DP1 dp1 = new DP1(zp3, c9513zP1);
            String strB2 = AbstractC9079xm2.b(str8);
            if (strB2.length() > 0) {
                AbstractC9079xm2.a.put(strB2, dp1);
            }
        }
        ZP1.i = zp3;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("SOCIAL reel staged apps=" + list.size() + " mime=" + ip1.c);
        A11 a11 = (A11) c9553zZ1.c;
        C2736a6 c2736a6 = a11.a.G1;
        if (c2736a6 == null) {
            strE = "Abhi session ready nahi hai — ek sec baad try karo.";
        } else if (c2736a6.m()) {
            strE = "Ek task pehle se chal raha hai.";
        } else {
            a11.a.V1 = true;
            MayaForegroundService mayaForegroundService = a11.a;
            AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C6491o71(mayaForegroundService, str5, str, str2, null), 3);
            strE = AbstractC6079mb1.e("Theek hai — ", str5.equals("facebook") ? "Facebook reel" : str5.equals("both") ? "Instagram + Facebook reel" : "Instagram reel", " taiyaar kar rahi hoon, caption screen pe dikhega, confirm karna.");
        }
        if (((A11) c9553zZ1.c).b()) {
            String str9 = fp1.a.b;
            String strE2 = fp1.b instanceof C7369rP1 ? AbstractC6079mb1.e("Sabse nayi video '", str9, "'") : AbstractC6079mb1.e("Video '", str9, "'");
            String strQ = AbstractC6552oM.Q(list, " aur ", null, null, FI1.e0, 30);
            StringBuilder sbC = AbstractC2868ab2.c(strE2, " ki reel ", strQ, " ke liye taiyaar kar rahi hoon. Caption screen pe dikhega — user confirm karega tabhi video app ko dungi aur post karungi. Ye background me chalega aur nateeja main khud bataungi; tab tak ", strQ);
            sbC.append(" me khud tap mat karna. User ko video ka naam batao.");
            return AbstractC0094Ax.r("success", "message", sbC.toString(), true);
        }
        ZP1 zp4 = ZP1.i;
        zp3.r();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("success", false);
        jSONObject2.put("message", strE);
        return jSONObject2;
    }

    public C9553zZ1(A11 a11) {
        this.a = 1;
        this.c = a11;
        this.b = AbstractC6820pM.i("post_to_social", "reel_editor");
        this.d = new AtomicBoolean(false);
    }
}
