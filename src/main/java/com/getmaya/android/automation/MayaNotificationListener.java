package com.getmaya.android.automation;

import android.app.Notification;
import android.app.Person;
import android.app.RemoteInput;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import defpackage.AbstractC0450Ei;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC3835eC0;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5868ln2;
import defpackage.AbstractC6046mT1;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC8011tn2;
import defpackage.AbstractC8159uM;
import defpackage.B52;
import defpackage.B91;
import defpackage.C0789Ho2;
import defpackage.C1873Sa;
import defpackage.C2231Vl1;
import defpackage.C2409Xe;
import defpackage.C2900ai;
import defpackage.C5778lT1;
import defpackage.C5911ly1;
import defpackage.C6389nk;
import defpackage.C6793pF0;
import defpackage.C7324rE0;
import defpackage.C7728sk;
import defpackage.C8791wi;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC0763Hi0;
import defpackage.LQ1;
import defpackage.NR1;
import defpackage.NU1;
import defpackage.ST2;
import defpackage.TT2;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/automation/MayaNotificationListener;", "Landroid/service/notification/NotificationListenerService;", "<init>", "()V", "rE0", "app_release"}, k = 1, mv = {1, 9, 0})
public final class MayaNotificationListener extends NotificationListenerService {
    public static volatile InterfaceC0139Bi0 O;
    public static volatile InterfaceC0763Hi0 P;
    public static volatile InterfaceC0139Bi0 Q;
    public static volatile C5911ly1 S;
    public static volatile MayaNotificationListener Z;
    public static volatile boolean a0;
    public static volatile long b0;
    public static final Set R = B52.i("com.whatsapp", "com.whatsapp.w4b", "org.telegram.messenger", "com.google.android.apps.messaging", "com.android.mms", "com.google.android.dialer", "com.android.dialer", "com.samsung.android.dialer", "com.instagram.android", "org.thoughtcrime.securesms");
    public static final List T = AbstractC6820pM.i("incoming call", "ongoing call", "call in progress", "calling", "missed call", "dialing", "unknown", "private number", "no caller id", "tap to return to call", "voice call", "video call");
    public static final C8791wi U = new C8791wi();
    public static final C8791wi V = new C8791wi();
    public static final C8791wi W = new C8791wi();
    public static final LinkedHashMap X = new LinkedHashMap();
    public static final LinkedHashMap Y = new LinkedHashMap();
    public static final Set c0 = B52.i("new message", "new messages", "message", "messages", "checking for new messages", "you may have new messages", "sending message", "waiting for messages", "waiting for message", "naya message", "naye message");

    public final C2409Xe a(StatusBarNotification statusBarNotification, String str, String str2, String str3) {
        Object nu1;
        Notification notification = statusBarNotification.getNotification();
        try {
            NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
            nu1 = Boolean.valueOf(getCurrentRanking().getRanking(statusBarNotification.getKey(), ranking) && ranking.getImportance() < 3);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return new C2409Xe(statusBarNotification.getPackageName(), str, str2, str3, statusBarNotification.getPostTime(), statusBarNotification.isOngoing(), (notification.flags & 512) != 0, ((Boolean) nu1).booleanValue(), notification.category);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x022e  */
    /* JADX WARN: Code duplicated, block: B:233:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:252:0x041f  */
    /* JADX WARN: Code duplicated, block: B:256:0x0425  */
    /* JADX WARN: Code duplicated, block: B:262:0x0435  */
    /* JADX WARN: Code duplicated, block: B:305:0x04b9 A[Catch: all -> 0x0491, TryCatch #8 {all -> 0x0491, blocks: (B:280:0x046a, B:281:0x0472, B:283:0x0478, B:285:0x0487, B:295:0x049c, B:305:0x04b9, B:307:0x04bd, B:309:0x04c4, B:300:0x04a6), top: B:391:0x046a }] */
    /* JADX WARN: Code duplicated, block: B:307:0x04bd A[Catch: all -> 0x0491, TryCatch #8 {all -> 0x0491, blocks: (B:280:0x046a, B:281:0x0472, B:283:0x0478, B:285:0x0487, B:295:0x049c, B:305:0x04b9, B:307:0x04bd, B:309:0x04c4, B:300:0x04a6), top: B:391:0x046a }] */
    /* JADX WARN: Code duplicated, block: B:309:0x04c4 A[Catch: all -> 0x0491, TRY_LEAVE, TryCatch #8 {all -> 0x0491, blocks: (B:280:0x046a, B:281:0x0472, B:283:0x0478, B:285:0x0487, B:295:0x049c, B:305:0x04b9, B:307:0x04bd, B:309:0x04c4, B:300:0x04a6), top: B:391:0x046a }] */
    /* JADX WARN: Code duplicated, block: B:315:0x04de A[Catch: all -> 0x04e2, LOOP:7: B:313:0x04d8->B:315:0x04de, LOOP_END, TryCatch #0 {all -> 0x04e2, blocks: (B:312:0x04d0, B:313:0x04d8, B:315:0x04de, B:319:0x04e7, B:324:0x04f1), top: B:376:0x04b7 }] */
    /* JADX WARN: Code duplicated, block: B:319:0x04e7 A[Catch: all -> 0x04e2, TryCatch #0 {all -> 0x04e2, blocks: (B:312:0x04d0, B:313:0x04d8, B:315:0x04de, B:319:0x04e7, B:324:0x04f1), top: B:376:0x04b7 }] */
    /* JADX WARN: Code duplicated, block: B:321:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:323:0x04ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:327:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:330:0x0500  */
    /* JADX WARN: Code duplicated, block: B:332:0x0504  */
    /* JADX WARN: Code duplicated, block: B:337:0x0515 A[EDGE_INSN: B:337:0x0515->B:349:0x053b BREAK  A[LOOP:8: B:344:0x0528->B:425:?]] */
    /* JADX WARN: Code duplicated, block: B:350:0x053d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:422:0x04e5 A[EDGE_INSN: B:422:0x04e5->B:318:0x04e5 BREAK  A[LOOP:7: B:313:0x04d8->B:315:0x04de], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x014f  */
    public final void b(StatusBarNotification statusBarNotification, boolean z) throws Throwable {
        boolean z2;
        boolean z3;
        Object nu1;
        Object obj;
        Object objPrevious;
        Bundle bundle;
        boolean z4;
        Bundle bundle2;
        C8791wi c8791wi;
        boolean z5;
        String string;
        ST2 st2;
        long postTime;
        C8791wi c8791wi2;
        Bundle bundle3;
        ST2 st3;
        boolean z6;
        String string2;
        CharSequence name;
        Notification.Action action;
        String string3;
        C5778lT1 c5778lT1;
        boolean z7;
        boolean z8;
        boolean z9;
        Object next;
        String str;
        Bundle bundle4 = statusBarNotification.getNotification().extras;
        CharSequence charSequence = bundle4.getCharSequence("android.title");
        String string4 = charSequence != null ? charSequence.toString() : null;
        CharSequence charSequence2 = bundle4.getCharSequence("android.text");
        String string5 = charSequence2 != null ? charSequence2.toString() : null;
        if (AbstractC2894ag3.b(statusBarNotification.getNotification().category, "call")) {
            Iterator it = AbstractC6820pM.i(string4, string5).iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str2 = (String) next;
                if (str2 != null && !AbstractC8011tn2.o(str2)) {
                    String lowerCase = AbstractC5868ln2.s0(str2).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase.length() != 0) {
                        List list = T;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    break loop0;
                                }
                                str = (String) it2.next();
                                if (lowerCase.equals(str)) {
                                    break;
                                }
                            } while (!AbstractC5868ln2.x(lowerCase, str, false));
                        } else {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            String str3 = (String) next;
            if (str3 != null) {
                S = new C5911ly1(AbstractC5868ln2.s0(str3).toString(), Long.valueOf(statusBarNotification.getPostTime()));
            }
        }
        if (string4 != null && !AbstractC8011tn2.o(string4) && string5 != null && !AbstractC8011tn2.o(string5) && !statusBarNotification.isOngoing()) {
            String packageName = statusBarNotification.getPackageName();
            try {
                PackageManager packageManager = getPackageManager();
                packageName = packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString();
            } catch (Exception unused) {
            }
            String str4 = packageName;
            C8791wi c8791wi3 = V;
            synchronized (c8791wi3) {
                try {
                    if (!c8791wi3.isEmpty()) {
                        Iterator it3 = c8791wi3.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                C2900ai c2900ai = (C2900ai) it3.next();
                                if (AbstractC2894ag3.b(c2900ai.b, string4) && AbstractC2894ag3.b(c2900ai.c, string5)) {
                                    z9 = false;
                                }
                            }
                        }
                    }
                    V.h(new C2900ai(str4, statusBarNotification.getPostTime(), string4, string5));
                    while (true) {
                        C8791wi c8791wi4 = V;
                        if (c8791wi4.Q <= 60) {
                            break;
                        } else {
                            c8791wi4.o();
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z9 && z) {
                InterfaceC0763Hi0 interfaceC0763Hi0 = P;
                if (interfaceC0763Hi0 != null) {
                    try {
                        interfaceC0763Hi0.q(statusBarNotification.getPackageName(), str4, string4, string5);
                    } catch (Throwable unused2) {
                    }
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = Q;
                if (interfaceC0139Bi0 != null) {
                    try {
                        interfaceC0139Bi0.k(a(statusBarNotification, str4, string4, string5));
                    } catch (Throwable unused3) {
                    }
                }
            }
            if (z9 && R.contains(statusBarNotification.getPackageName())) {
                try {
                    NR1.e0.j(getApplicationContext()).n(str4, string4, string5);
                } catch (Exception unused4) {
                }
            }
        }
        if ((!AbstractC2894ag3.b(statusBarNotification.getPackageName(), "com.whatsapp") && !AbstractC2894ag3.b(statusBarNotification.getPackageName(), "com.whatsapp.w4b")) || string4 == null || AbstractC8011tn2.o(string4) || string5 == null || AbstractC8011tn2.o(string5) || string4.equalsIgnoreCase("WhatsApp") || string4.equalsIgnoreCase("WhatsApp Business")) {
            return;
        }
        String lowerCase2 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(string5).toString(), '.', 8230).toLowerCase(Locale.ROOT);
        if ((lowerCase2.length() == 0 || c0.contains(lowerCase2)) ? true : Pattern.compile("^\\d+\\s+(new\\s+)?messages?\\b").matcher(lowerCase2).find()) {
            b0 = Math.max(b0, statusBarNotification.getPostTime());
            return;
        }
        boolean zB = AbstractC2894ag3.b(statusBarNotification.getPackageName(), "com.whatsapp.w4b");
        Notification.Action[] actionArr = statusBarNotification.getNotification().actions;
        if (actionArr != null) {
            int length = actionArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    action = null;
                    break;
                }
                action = actionArr[i];
                RemoteInput[] remoteInputs = action.getRemoteInputs();
                if (remoteInputs != null) {
                    int length2 = remoteInputs.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            z8 = false;
                            break;
                        } else {
                            if (remoteInputs[i2].getAllowFreeFormInput()) {
                                z8 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    if (z8) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                } else {
                    z7 = false;
                }
                if (z7) {
                    break;
                } else {
                    i++;
                }
            }
            if (action != null) {
                LQ1 lq1 = AbstractC6046mT1.a;
                CharSequence charSequence3 = bundle4.getCharSequence("android.conversationTitle");
                String string6 = charSequence3 != null ? charSequence3.toString() : null;
                boolean z10 = bundle4.getBoolean("android.isGroupConversation", false);
                long postTime2 = statusBarNotification.getPostTime();
                String string7 = AbstractC5868ln2.s0(string4).toString();
                LQ1 lq2 = AbstractC6046mT1.a;
                String string8 = AbstractC5868ln2.s0(lq2.g(string7, "")).toString();
                if (string6 == null || (string3 = AbstractC5868ln2.s0(lq2.g(AbstractC5868ln2.s0(string6).toString(), "")).toString()) == null || string3.length() <= 0) {
                    string3 = null;
                }
                if (AbstractC5868ln2.x(string7, " @ ", false)) {
                    if (string3 == null) {
                        string3 = AbstractC5868ln2.s0(lq2.g(AbstractC5868ln2.s0(AbstractC5868ln2.k0(string7, " @ ")).toString(), "")).toString();
                    }
                    c5778lT1 = new C5778lT1(string7, string3, true, postTime2);
                } else if (string3 == null || (!z10 && AbstractC6046mT1.a(string3).equals(AbstractC6046mT1.a(string8)))) {
                    c5778lT1 = (z10 || AbstractC5868ln2.x(string7, ": ", false)) ? new C5778lT1(string7, string7, true, postTime2) : new C5778lT1(string7, string8, false, postTime2);
                } else {
                    c5778lT1 = new C5778lT1(string7, string3, true, postTime2);
                }
                LinkedHashMap linkedHashMap = Y;
                synchronized (linkedHashMap) {
                    linkedHashMap.put(AbstractC5868ln2.s0(string4).toString(), new B91(action, c5778lT1));
                    while (true) {
                        LinkedHashMap linkedHashMap2 = Y;
                        if (linkedHashMap2.size() <= 60) {
                            break;
                        } else {
                            linkedHashMap2.remove(AbstractC6552oM.H(linkedHashMap2.keySet()));
                        }
                    }
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string9 = AbstractC5868ln2.s0(string5).toString();
        C8791wi c8791wi5 = W;
        synchronized (c8791wi5) {
            AbstractC8159uM.w(c8791wi5, new C1873Sa(9, jCurrentTimeMillis), true);
            String strI = C7324rE0.I(string9);
            if (c8791wi5.isEmpty()) {
                z2 = false;
            } else {
                Iterator it4 = c8791wi5.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        C5911ly1 c5911ly1 = (C5911ly1) it4.next();
                        if (AbstractC8011tn2.n(string9, (String) c5911ly1.O) || AbstractC8011tn2.n(strI, (String) c5911ly1.O)) {
                            z2 = true;
                        }
                    } else {
                        z2 = false;
                    }
                }
            }
        }
        if (z2) {
            z3 = true;
        } else {
            String string10 = AbstractC5868ln2.s0(string5).toString();
            if (AbstractC8011tn2.u(string10, "You:", true) || AbstractC8011tn2.u(string10, "Aap:", true)) {
                z6 = true;
            } else {
                Parcelable[] parcelableArray = bundle4.getParcelableArray("android.messages");
                if (parcelableArray != null) {
                    Object objH = AbstractC0450Ei.H(parcelableArray);
                    Bundle bundle5 = objH instanceof Bundle ? (Bundle) objH : null;
                    if (bundle5 != null) {
                        CharSequence charSequence4 = bundle5.getCharSequence("sender");
                        if (charSequence4 == null || (string2 = charSequence4.toString()) == null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Parcelable parcelable = bundle5.getParcelable("sender_person");
                                Person personC = AbstractC3835eC0.y(parcelable) ? AbstractC3835eC0.c(parcelable) : null;
                                if (personC == null || (name = personC.getName()) == null) {
                                    string2 = null;
                                } else {
                                    string2 = name.toString();
                                }
                            } else {
                                string2 = null;
                            }
                        }
                        if (string2 != null && !AbstractC8011tn2.o(string2)) {
                            CharSequence charSequence5 = bundle4.getCharSequence("android.selfDisplayName");
                            String string11 = charSequence5 != null ? charSequence5.toString() : null;
                            if (string2.equalsIgnoreCase("You") || string2.equalsIgnoreCase("Aap") || (string11 != null && !AbstractC8011tn2.o(string11) && string2.equalsIgnoreCase(string11))) {
                                z6 = true;
                            }
                        }
                    }
                }
                z6 = false;
            }
            if (z6) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z3) {
            string5 = C7324rE0.I(string5);
        }
        String str5 = string5;
        try {
            Parcelable[] parcelableArray2 = bundle4.getParcelableArray("android.messages");
            if (parcelableArray2 == null) {
                nu1 = null;
            } else {
                Object objH2 = AbstractC0450Ei.H(parcelableArray2);
                Bundle bundle6 = objH2 instanceof Bundle ? (Bundle) objH2 : null;
                if (bundle6 != null) {
                    long j = bundle6.getLong("time", 0L);
                    nu1 = Long.valueOf(j);
                    if (j <= 0) {
                        nu1 = null;
                    }
                } else {
                    nu1 = null;
                }
            }
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        Long l = (Long) nu1;
        C8791wi c8791wi6 = U;
        synchronized (c8791wi6) {
            try {
                ListIterator listIterator = c8791wi6.listIterator(c8791wi6.d());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    } else {
                        objPrevious = listIterator.previous();
                        st3 = (ST2) objPrevious;
                    }
                } while (!(AbstractC2894ag3.b(st3.a, string4) && AbstractC2894ag3.b(st3.b, str5)));
                ST2 st4 = (ST2) objPrevious;
                try {
                    if (st4 != null) {
                        if (l != null) {
                            Bundle bundle7 = bundle4;
                            bundle3 = bundle7;
                            bundle = bundle7;
                            if (st4.c == l.longValue()) {
                            }
                            if (z4) {
                                c8791wi = c8791wi6;
                                if (z || st4 == null || !C7324rE0.l(st4, System.currentTimeMillis())) {
                                    st4 = null;
                                }
                            } else {
                                if (l != null) {
                                    postTime = l.longValue();
                                } else {
                                    postTime = statusBarNotification.getPostTime();
                                }
                                c8791wi = c8791wi6;
                                st2 = new ST2(string4, str5, postTime, zB, z3, z2);
                                U.h(st2);
                                while (true) {
                                    c8791wi2 = U;
                                    if (c8791wi2.Q <= 60) {
                                        break;
                                    } else {
                                        c8791wi2.o();
                                    }
                                }
                                if (!z) {
                                    C7324rE0.j(st2);
                                }
                                st4 = st2;
                            }
                            if (z) {
                                List list2 = TT2.a;
                                if (str5 == null && (string = AbstractC5868ln2.s0(str5).toString()) != null && string.length() != 0) {
                                    List list3 = TT2.a;
                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                        Iterator it5 = list3.iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                z5 = false;
                                                break;
                                            } else if (((LQ1) it5.next()).a(string)) {
                                                z5 = true;
                                                break;
                                            }
                                        }
                                    } else {
                                        z5 = false;
                                        break;
                                    }
                                } else {
                                    z5 = false;
                                    break;
                                }
                                if (!z5 || st4 == null) {
                                    return;
                                }
                                if (!(!st4.e)) {
                                    st4 = null;
                                }
                                if (st4 != null) {
                                    try {
                                        InterfaceC0139Bi0 interfaceC0139Bi1 = O;
                                        if (interfaceC0139Bi1 != null) {
                                            interfaceC0139Bi1.k(st4);
                                        }
                                    } catch (Throwable unused5) {
                                    }
                                    try {
                                        C2231Vl1 c2231Vl1K = C7324rE0.k(bundle2);
                                        if (c2231Vl1K != null) {
                                            C0789Ho2 c0789Ho2 = C0789Ho2.a;
                                            C0789Ho2.b(getApplicationContext(), st4.a, st4.b, c2231Vl1K);
                                        }
                                    } catch (Throwable unused6) {
                                    }
                                    try {
                                        C7728sk c7728sk = C7728sk.a;
                                        AbstractC5030if3.f(C7728sk.b, null, 0, new C6389nk(getApplicationContext().getApplicationContext(), st4, null), 3);
                                        return;
                                    } catch (Throwable unused7) {
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        bundle = bundle4;
                        z4 = true;
                        bundle2 = bundle;
                        if (z4) {
                            if (l != null) {
                                postTime = l.longValue();
                            } else {
                                postTime = statusBarNotification.getPostTime();
                            }
                            c8791wi = c8791wi6;
                            st2 = new ST2(string4, str5, postTime, zB, z3, z2);
                            U.h(st2);
                            while (true) {
                                c8791wi2 = U;
                                if (c8791wi2.Q <= 60) {
                                    break;
                                    break;
                                }
                                c8791wi2.o();
                            }
                            if (!z) {
                                C7324rE0.j(st2);
                            }
                            st4 = st2;
                        } else {
                            c8791wi = c8791wi6;
                            if (z) {
                                st4 = null;
                            } else {
                                st4 = null;
                            }
                        }
                        if (z) {
                            List list4 = TT2.a;
                            if (str5 == null) {
                                z5 = false;
                                break;
                            } else {
                                z5 = false;
                                break;
                            }
                            if (z5) {
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    }
                    bundle3 = bundle4;
                    if (z4) {
                        if (l != null) {
                            postTime = l.longValue();
                        } else {
                            postTime = statusBarNotification.getPostTime();
                        }
                        c8791wi = c8791wi6;
                        st2 = new ST2(string4, str5, postTime, zB, z3, z2);
                        U.h(st2);
                        while (true) {
                            c8791wi2 = U;
                            if (c8791wi2.Q <= 60) {
                                break;
                                break;
                            }
                            c8791wi2.o();
                        }
                        if (!z) {
                            C7324rE0.j(st2);
                        }
                        st4 = st2;
                    } else {
                        c8791wi = c8791wi6;
                        if (z) {
                            st4 = null;
                        } else {
                            st4 = null;
                        }
                    }
                    if (z) {
                        List list5 = TT2.a;
                        if (str5 == null) {
                            z5 = false;
                            break;
                        } else {
                            z5 = false;
                            break;
                        }
                        if (z5) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    obj = bundle4;
                    throw th;
                }
                z4 = false;
                bundle2 = bundle3;
            } catch (Throwable th4) {
                th = th4;
                obj = c8791wi6;
            }
        }
    }

    public final void c() {
        StatusBarNotification[] activeNotifications;
        try {
            activeNotifications = getActiveNotifications();
        } catch (Exception e) {
            e.getMessage();
            activeNotifications = null;
        }
        if (activeNotifications == null) {
            return;
        }
        Iterator it = AbstractC0450Ei.K(activeNotifications, new C6793pF0(14)).iterator();
        while (it.hasNext()) {
            b((StatusBarNotification) it.next(), false);
        }
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public final void onDestroy() {
        a0 = false;
        if (Z == this) {
            Z = null;
        }
        super.onDestroy();
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerConnected() {
        Z = this;
        a0 = true;
        c();
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerDisconnected() {
        a0 = false;
        if (Z == this) {
            Z = null;
        }
        try {
            NotificationListenerService.requestRebind(new ComponentName(this, (Class<?>) MayaNotificationListener.class));
        } catch (Throwable unused) {
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(StatusBarNotification statusBarNotification) {
        if (statusBarNotification == null) {
            return;
        }
        try {
            b(statusBarNotification, true);
        } catch (Throwable th) {
            statusBarNotification.getPackageName();
            th.getMessage();
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        if (statusBarNotification == null) {
            return;
        }
        try {
            Notification notification = statusBarNotification.getNotification();
            if (AbstractC2894ag3.b(notification != null ? notification.category : null, "call")) {
                S = null;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
