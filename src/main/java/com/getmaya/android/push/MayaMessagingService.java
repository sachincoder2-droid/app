package com.getmaya.android.push;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.firebase.messaging.FirebaseMessagingService;
import defpackage.AbstractC0094Ax;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5868ln2;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC7055qD2;
import defpackage.AbstractC7743sn2;
import defpackage.AbstractC7896tN0;
import defpackage.BV1;
import defpackage.C0242Ci;
import defpackage.C8128uE0;
import defpackage.C8181uR1;
import defpackage.ER1;
import defpackage.I91;
import defpackage.JS1;
import defpackage.KV1;
import defpackage.LV1;
import defpackage.MV1;
import defpackage.Mg3;
import defpackage.NR1;
import defpackage.RM1;
import defpackage.SM1;
import defpackage.TM1;
import defpackage.UM1;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/push/MayaMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class MayaMessagingService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void c() {
        AbstractC3806e6.c("PUSH messages deleted by FCM while undelivered");
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0362  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void d(JS1 js1) {
        char c;
        String strK;
        Object rm1;
        int i;
        boolean z;
        Object obj;
        String string;
        Object obj2;
        String string2;
        boolean z2 = true;
        I91 i91 = I91.a;
        Context applicationContext = getApplicationContext();
        if (js1.P == null) {
            C0242Ci c0242Ci = new C0242Ci(0);
            Bundle bundle = js1.O;
            for (String str : bundle.keySet()) {
                Object obj3 = bundle.get(str);
                if (obj3 instanceof String) {
                    String str2 = (String) obj3;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        c0242Ci.put(str, str2);
                    }
                }
            }
            js1.P = c0242Ci;
        }
        C0242Ci c0242Ci2 = js1.P;
        Bundle bundle2 = js1.O;
        String string3 = bundle2.getString("google.delivered_priority");
        if (string3 != null) {
            if ("high".equals(string3)) {
                c = 1;
            } else if ("normal".equals(string3)) {
                c = 2;
            } else {
                c = 0;
            }
        } else if ("1".equals(bundle2.getString("google.priority_reduced"))) {
            c = 2;
        } else {
            string3 = bundle2.getString("google.priority");
            if ("high".equals(string3)) {
                c = 1;
            } else if ("normal".equals(string3)) {
                c = 2;
            } else {
                c = 0;
            }
        }
        Bundle bundle3 = js1.O;
        String string4 = bundle3.getString("google.original_priority");
        if (string4 == null) {
            string4 = bundle3.getString("google.priority");
        }
        char c2 = "high".equals(string4) ? (char) 1 : "normal".equals(string4) ? (char) 2 : (char) 0;
        Context applicationContext2 = applicationContext.getApplicationContext();
        if (!I91.b) {
            AbstractC3806e6.c("PUSH message while push is off: ignored");
            return;
        }
        if (c != c2) {
            strK = AbstractC7055qD2.k(c != 1 ? c != 2 ? "unknown" : "normal" : "high", " (sent ", c2 != 1 ? c2 != 2 ? "unknown" : "normal" : "high", ")");
        } else if (c != 1) {
            strK = c != 2 ? "unknown" : "normal";
        } else {
            strK = "high";
        }
        if (AbstractC2894ag3.b(c0242Ci2.get("type"), "maya.ring")) {
            String str3 = (String) c0242Ci2.get("call_id");
            String str4 = str3 == null ? "" : str3;
            if (str4.length() != 12) {
                rm1 = new RM1("call_id");
                break;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= str4.length()) {
                    String str5 = (String) c0242Ci2.get("from_device");
                    if (str5 == null) {
                        str5 = "";
                    }
                    String string5 = AbstractC5868ln2.s0(str5).toString();
                    if (string5.length() == 0 || string5.length() > 12) {
                        rm1 = new RM1("from_device");
                        break;
                    }
                    int i3 = 0;
                    while (true) {
                        if (i3 >= string5.length()) {
                            String str6 = (String) c0242Ci2.get("ring_sec");
                            String string6 = AbstractC5868ln2.s0(str6 != null ? str6 : "").toString();
                            int length = string6.length();
                            if (1 > length || length >= 5) {
                                i = 0;
                                break;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= string6.length()) {
                                    i = Integer.parseInt(string6);
                                    break;
                                }
                                char cCharAt = string6.charAt(i4);
                                if ('0' > cCharAt || cCharAt >= ':') {
                                    i = 0;
                                    break;
                                }
                                i4++;
                            }
                            Set set = MV1.a;
                            rm1 = new TM1(str4, i, string5, MV1.a((String) c0242Ci2.get("kind"), MV1.a), MV1.a((String) c0242Ci2.get("persona"), MV1.b));
                            break;
                        }
                        char cCharAt2 = string5.charAt(i3);
                        if ('0' > cCharAt2 || cCharAt2 >= ':') {
                            rm1 = new RM1("from_device");
                            break;
                        }
                        i3++;
                    }
                } else {
                    char cCharAt3 = str4.charAt(i2);
                    if (('0' > cCharAt3 || cCharAt3 >= ':') && ('a' > cCharAt3 || cCharAt3 >= 'g')) {
                        rm1 = new RM1("call_id");
                        break;
                    }
                    i2++;
                }
            }
        } else {
            rm1 = SM1.b;
        }
        if (rm1.equals(SM1.b)) {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.v("PUSH message not a ring prio=", strK, ": ignored");
            return;
        }
        if (rm1 instanceof RM1) {
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("PUSH ring bad " + ((RM1) rm1).b + " prio=" + strK + ": not rung from the push, relay woken for its invite");
            I91.f(applicationContext2, "");
            return;
        }
        if (rm1 instanceof TM1) {
            TM1 tm1 = (TM1) rm1;
            UM1 um1 = I91.d;
            String str7 = tm1.b;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (um1) {
                Iterator it = um1.c.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (jElapsedRealtime - ((Number) entry.getValue()).longValue() > um1.b || jElapsedRealtime < ((Number) entry.getValue()).longValue()) {
                        it.remove();
                    }
                }
                if (um1.c.containsKey(str7)) {
                    z = false;
                } else {
                    um1.c.put(str7, Long.valueOf(jElapsedRealtime));
                    while (um1.c.size() > um1.a) {
                        LinkedHashMap linkedHashMap = um1.c;
                        linkedHashMap.remove(AbstractC6552oM.H(linkedHashMap.keySet()));
                    }
                    z = true;
                }
            }
            File file3 = AbstractC3806e6.a;
            String str8 = tm1.b;
            String str9 = tm1.c;
            String str10 = tm1.d;
            if (str10.length() == 0) {
                str10 = "-";
            }
            String str11 = tm1.e;
            if (str11.length() == 0) {
                str11 = "-";
            }
            int i5 = tm1.f;
            String str12 = z ? "" : " repeat";
            StringBuilder sbN = AbstractC0094Ax.n("PUSH ring received id=", str8, " from=", str9, " kind=");
            sbN.append((Object) str10);
            sbN.append(" persona=");
            sbN.append((Object) str11);
            sbN.append(" ring_sec=");
            sbN.append(i5);
            sbN.append(" prio=");
            sbN.append(strK);
            sbN.append(str12);
            AbstractC3806e6.c(sbN.toString());
            if (z) {
                C8128uE0 c8128uE0 = NR1.e0;
                if (AbstractC2894ag3.b(c8128uE0.j(applicationContext2).t(), tm1.b)) {
                    AbstractC0094Ax.v("PUSH ring id=", tm1.b, ": its invite came first over the relay, nothing more to do");
                    return;
                }
                LV1 lv1 = LV1.a;
                if (lv1.c(applicationContext2, tm1.b) != null) {
                    AbstractC0094Ax.v("PUSH ring id=", tm1.b, ": rung before (registry), ignored");
                    return;
                }
                BV1 bv1 = BV1.a;
                String str13 = tm1.c;
                String str14 = tm1.b;
                String str15 = tm1.d;
                String str16 = tm1.e;
                int i6 = tm1.f;
                bv1.e(applicationContext2);
                if (str14.length() == 0) {
                    z2 = false;
                } else if (lv1.c(applicationContext2, str14) != null) {
                    AbstractC0094Ax.v("RING push for a call already rung id=", str14, ": ignored");
                    z2 = false;
                } else {
                    if (str13 != null && (string2 = AbstractC5868ln2.s0(str13).toString()) != null) {
                        Integer numJ = AbstractC7743sn2.j(10, string2);
                        obj2 = numJ;
                        if (numJ == null) {
                            if (str13 != null) {
                            }
                            obj = null;
                        } else {
                            obj = obj2;
                        }
                    } else if (str13 != null || (string = AbstractC5868ln2.s0(str13).toString()) == null) {
                        obj = null;
                    } else {
                        int length2 = string.length();
                        obj2 = string;
                        if (length2 == 0) {
                            obj2 = null;
                        }
                        obj = obj2;
                    }
                    KV1 kv1E = Mg3.e(i6, 0L, str15, str16, null);
                    NR1 nr1J = c8128uE0.j(applicationContext2);
                    AbstractC5030if3.f(nr1J.A, null, 0, new ER1(nr1J, obj, str14, kv1E, null), 3);
                }
                AbstractC7896tN0.l("PUSH ring id=", tm1.b, " ", z2 ? "handed to the call machine" : "not handed");
                I91.f(applicationContext2, tm1.b);
            }
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void e(String str) {
        I91 i91 = I91.a;
        Context applicationContext = getApplicationContext().getApplicationContext();
        if (I91.b) {
            String string = AbstractC5868ln2.s0(str).toString();
            boolean z = !AbstractC2894ag3.b(string, I91.e(applicationContext));
            I91.d(applicationContext, string);
            File file = AbstractC3806e6.a;
            AbstractC7896tN0.l("PUSH token present=", string.length() > 0 ? "yes" : "no", " new", z ? "" : " (same)");
            if (z) {
                NR1 nr1J = NR1.e0.j(applicationContext);
                AbstractC5030if3.f(nr1J.e, null, 0, new C8181uR1(nr1J, null), 3);
            }
        }
    }
}
