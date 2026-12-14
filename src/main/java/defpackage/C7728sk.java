package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: sk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7728sk {
    public static final C7728sk a = new C7728sk();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final C0772Hk1 c = AbstractC9162y53.a();
    public static final C9424z42 d = A42.a(3);
    public static final InterfaceC0460Ek1[] e;
    public static final C5050ik f;
    public static final HashMap g;
    public static final AtomicBoolean h;
    public static final AtomicBoolean i;
    public static final Set j;
    public static final Set k;
    public static final Set l;

    static {
        InterfaceC0460Ek1[] interfaceC0460Ek1Arr = new InterfaceC0460Ek1[32];
        for (int i2 = 0; i2 < 32; i2++) {
            interfaceC0460Ek1Arr[i2] = AbstractC9162y53.a();
        }
        e = interfaceC0460Ek1Arr;
        f = new C5050ik(0);
        g = new HashMap();
        h = new AtomicBoolean(false);
        i = new AtomicBoolean(false);
        EnumC0250Ck enumC0250Ck = EnumC0250Ck.P;
        EnumC0250Ck enumC0250Ck2 = EnumC0250Ck.b0;
        EnumC0250Ck enumC0250Ck3 = EnumC0250Ck.c0;
        EnumC0250Ck enumC0250Ck4 = EnumC0250Ck.V;
        EnumC0250Ck enumC0250Ck5 = EnumC0250Ck.X;
        EnumC0250Ck enumC0250Ck6 = EnumC0250Ck.W;
        EnumC0250Ck enumC0250Ck7 = EnumC0250Ck.Z;
        EnumC0250Ck enumC0250Ck8 = EnumC0250Ck.a0;
        j = B52.i(enumC0250Ck, enumC0250Ck2, enumC0250Ck3, enumC0250Ck4, enumC0250Ck5, enumC0250Ck6, enumC0250Ck7, enumC0250Ck8);
        EnumC0250Ck enumC0250Ck9 = EnumC0250Ck.U;
        k = B52.i(enumC0250Ck, enumC0250Ck2, enumC0250Ck3, enumC0250Ck5, enumC0250Ck7, enumC0250Ck8, enumC0250Ck9);
        l = B52.i(EnumC0250Ck.d0, enumC0250Ck9);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Context context, C2017Tk c2017Tk, ST2 st2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C5853lk c5853lk;
        ST2 st3;
        C2017Tk c2017Tk2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Context context2;
        C2017Tk c2017Tk3;
        C5317jk c5317jk;
        Object objC;
        Context context3;
        C2017Tk c2017Tk4;
        C5317jk c5317jk2;
        C3200bp2 c3200bp2;
        Context context4;
        C3200bp2 c3200bp3;
        if (interfaceC4174fU instanceof C5853lk) {
            c5853lk = (C5853lk) interfaceC4174fU;
            int i2 = c5853lk.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5853lk.X = i2 - Integer.MIN_VALUE;
            } else {
                c5853lk = new C5853lk(interfaceC4174fU);
            }
        } else {
            c5853lk = new C5853lk(interfaceC4174fU);
        }
        Object objC2 = c5853lk.W;
        XU xu = XU.O;
        int i3 = c5853lk.X;
        UG2 ug2 = UG2.a;
        C7728sk c7728sk = a;
        C0772Hk1 c0772Hk1 = c;
        try {
            if (i3 == 0) {
                Gg3.i(objC2);
                c5853lk.R = context;
                c5853lk.S = c2017Tk;
                c5853lk.T = st2;
                c5853lk.U = c0772Hk1;
                c5853lk.X = 1;
                if (c0772Hk1.d(c5853lk, null) == xu) {
                    return xu;
                }
                st3 = st2;
                c2017Tk2 = c2017Tk;
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i3 != 1) {
                    try {
                        if (i3 == 2) {
                            interfaceC0460Ek2 = (InterfaceC0460Ek1) c5853lk.T;
                            c2017Tk3 = c5853lk.S;
                            context2 = c5853lk.R;
                            try {
                                Gg3.i(objC2);
                                c5317jk = (C5317jk) objC2;
                                ((C0772Hk1) interfaceC0460Ek2).f(null);
                                if (c5317jk != null) {
                                    C5608kp2 c5608kp2 = C5608kp2.a;
                                    c5853lk.R = context2;
                                    c5853lk.S = c2017Tk3;
                                    c5853lk.T = c5317jk;
                                    c5853lk.X = 3;
                                    objC = c5608kp2.c(context2, c5317jk.a, c5853lk);
                                    if (objC == xu) {
                                        return xu;
                                    }
                                    objC2 = objC;
                                    context3 = context2;
                                    c2017Tk4 = c2017Tk3;
                                    c5317jk2 = c5317jk;
                                    c3200bp2 = (C3200bp2) objC2;
                                    c5853lk.R = context3;
                                    c5853lk.S = c2017Tk4;
                                    c5853lk.T = c5317jk2;
                                    c5853lk.U = c3200bp2;
                                    c5853lk.V = c0772Hk1;
                                    c5853lk.X = 4;
                                    if (c0772Hk1.d(c5853lk, null) == xu) {
                                        return xu;
                                    }
                                    context4 = context3;
                                    c3200bp3 = c3200bp2;
                                }
                                return ug2;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C0772Hk1) interfaceC0460Ek2).f(null);
                                throw th;
                            }
                        }
                        if (i3 == 3) {
                            C5317jk c5317jk3 = (C5317jk) c5853lk.T;
                            C2017Tk c2017Tk5 = c5853lk.S;
                            Context context5 = c5853lk.R;
                            Gg3.i(objC2);
                            c5317jk2 = c5317jk3;
                            context3 = context5;
                            c2017Tk4 = c2017Tk5;
                            c3200bp2 = (C3200bp2) objC2;
                            c5853lk.R = context3;
                            c5853lk.S = c2017Tk4;
                            c5853lk.T = c5317jk2;
                            c5853lk.U = c3200bp2;
                            c5853lk.V = c0772Hk1;
                            c5853lk.X = 4;
                            if (c0772Hk1.d(c5853lk, null) == xu) {
                                return xu;
                            }
                            context4 = context3;
                            c3200bp3 = c3200bp2;
                        } else {
                            if (i3 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c0772Hk1 = c5853lk.V;
                            c3200bp3 = (C3200bp2) c5853lk.U;
                            c5317jk2 = (C5317jk) c5853lk.T;
                            c2017Tk4 = c5853lk.S;
                            context4 = c5853lk.R;
                            Gg3.i(objC2);
                        }
                        d(context4, c2017Tk4, c5317jk2, c3200bp3);
                        return ug2;
                    } finally {
                        c0772Hk1.f(null);
                    }
                }
                InterfaceC0460Ek1 interfaceC0460Ek3 = (InterfaceC0460Ek1) c5853lk.U;
                ST2 st4 = (ST2) c5853lk.T;
                C2017Tk c2017Tk6 = c5853lk.S;
                Context context6 = c5853lk.R;
                Gg3.i(objC2);
                st3 = st4;
                c2017Tk2 = c2017Tk6;
                interfaceC0460Ek1 = interfaceC0460Ek3;
                context = context6;
            }
            c5853lk.R = context;
            c5853lk.S = c2017Tk2;
            c5853lk.T = interfaceC0460Ek1;
            c5853lk.U = null;
            c5853lk.X = 2;
            objC2 = c7728sk.c(context, c2017Tk2, st3, c5853lk);
            if (objC2 == xu) {
                return xu;
            }
            C2017Tk c2017Tk7 = c2017Tk2;
            context2 = context;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            c2017Tk3 = c2017Tk7;
            c5317jk = (C5317jk) objC2;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            if (c5317jk != null) {
                C5608kp2 c5608kp3 = C5608kp2.a;
                c5853lk.R = context2;
                c5853lk.S = c2017Tk3;
                c5853lk.T = c5317jk;
                c5853lk.X = 3;
                objC = c5608kp3.c(context2, c5317jk.a, c5853lk);
                if (objC == xu) {
                    return xu;
                }
                objC2 = objC;
                context3 = context2;
                c2017Tk4 = c2017Tk3;
                c5317jk2 = c5317jk;
                c3200bp2 = (C3200bp2) objC2;
                c5853lk.R = context3;
                c5853lk.S = c2017Tk4;
                c5853lk.T = c5317jk2;
                c5853lk.U = c3200bp2;
                c5853lk.V = c0772Hk1;
                c5853lk.X = 4;
                if (c0772Hk1.d(c5853lk, null) == xu) {
                    return xu;
                }
                context4 = context3;
                c3200bp3 = c3200bp2;
                d(context4, c2017Tk4, c5317jk2, c3200bp3);
            }
            return ug2;
        } catch (Throwable th3) {
            InterfaceC0460Ek1 interfaceC0460Ek4 = interfaceC0460Ek1;
            th = th3;
            interfaceC0460Ek2 = interfaceC0460Ek4;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public static final Object b(Context context, ST2 st2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C6121mk c6121mk;
        Object obj;
        ST2 st3;
        C2017Tk c2017Tk;
        boolean z;
        Locale locale;
        boolean z2;
        Object next;
        String str;
        Context context2 = context;
        C7728sk c7728sk = a;
        if (interfaceC4174fU instanceof C6121mk) {
            c6121mk = (C6121mk) interfaceC4174fU;
            int i2 = c6121mk.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6121mk.X = i2 - Integer.MIN_VALUE;
            } else {
                c6121mk = new C6121mk(interfaceC4174fU);
            }
        } else {
            c6121mk = new C6121mk(interfaceC4174fU);
        }
        C6121mk c6121mk2 = c6121mk;
        Object obj2 = c6121mk2.W;
        XU xu = XU.O;
        int i3 = c6121mk2.X;
        if (i3 == 0) {
            Gg3.i(obj2);
            C2017Tk c2017TkO = C2017Tk.b.o(context2);
            h(context);
            boolean zO = c2017TkO.o();
            if (!zO && !c2017TkO.f()) {
                return UG2.a;
            }
            if (zO && i.compareAndSet(false, true)) {
                C7833t8 c7833t8 = C7833t8.a;
                C7833t8.i(context);
            }
            String str2 = zO ? "SUPPORT" : "AUTOREPLY";
            boolean z3 = st2.e;
            if (z3 && !st2.f) {
                C5050ik c5050ik = f;
                String str3 = st2.a;
                synchronized (c5050ik) {
                    LinkedHashMap linkedHashMap = c5050ik.a;
                    String string = AbstractC5868ln2.s0(str3).toString();
                    locale = Locale.ROOT;
                    z2 = linkedHashMap.remove(string.toLowerCase(locale)) != null;
                }
                if (z2) {
                    String str4 = st2.a;
                    HashMap map = g;
                    synchronized (map) {
                        SD0 sd0 = (SD0) map.remove(AbstractC5868ln2.s0(str4).toString().toLowerCase(locale));
                        if (sd0 != null) {
                            sd0.g(null);
                        }
                    }
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c(str2.concat(" dropped why=owner_replied"));
                }
                return UG2.a;
            }
            String str5 = st2.a;
            String str6 = st2.b;
            long j2 = st2.c;
            c6121mk2.R = c7728sk;
            c6121mk2.S = context2;
            c6121mk2.T = st2;
            c6121mk2.U = c2017TkO;
            c6121mk2.V = zO;
            c6121mk2.X = 1;
            Object objG = c7728sk.g(context, c2017TkO, zO, str5, str6, j2, z3, st2, c6121mk2);
            if (objG == xu) {
                return xu;
            }
            obj = objG;
            st3 = st2;
            c2017Tk = c2017TkO;
            z = zO;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z4 = c6121mk2.V;
            C2017Tk c2017Tk2 = c6121mk2.U;
            st3 = c6121mk2.T;
            Context context3 = c6121mk2.S;
            c7728sk = c6121mk2.R;
            Gg3.i(obj2);
            z = z4;
            context2 = context3;
            c2017Tk = c2017Tk2;
            obj = obj2;
        }
        AbstractC0562Fk abstractC0562Fk = (AbstractC0562Fk) obj;
        if (abstractC0562Fk instanceof C0354Dk) {
            EnumC0250Ck enumC0250Ck = ((C0354Dk) abstractC0562Fk).a;
            if (enumC0250Ck != EnumC0250Ck.Y) {
                String str7 = st3.a;
                String str8 = st3.b;
                c7728sk.getClass();
                e(c2017Tk, z, str7, str8, enumC0250Ck);
                return UG2.a;
            }
        } else {
            AbstractC2894ag3.b(abstractC0562Fk, C0458Ek.a);
        }
        C5050ik c5050ik2 = f;
        String str9 = st3.a;
        String str10 = st3.b;
        long j3 = st3.c;
        synchronized (c5050ik2) {
            String string2 = AbstractC5868ln2.s0(str10).toString();
            if (string2.length() == 0 || AbstractC8011tn2.o(str9)) {
                ArrayList arrayList = (ArrayList) c5050ik2.a.get(AbstractC5868ln2.s0(str9).toString().toLowerCase(Locale.ROOT));
                if (arrayList != null) {
                    arrayList.size();
                }
            } else {
                String lowerCase = AbstractC5868ln2.s0(str9).toString().toLowerCase(Locale.ROOT);
                LinkedHashMap linkedHashMap2 = c5050ik2.a;
                Object arrayList2 = linkedHashMap2.get(lowerCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(lowerCase, arrayList2);
                }
                ArrayList arrayList3 = (ArrayList) arrayList2;
                if ((!arrayList3.isEmpty()) && AbstractC2894ag3.b(((C4783hk) AbstractC6552oM.R(arrayList3)).b, string2)) {
                    arrayList3.size();
                } else {
                    arrayList3.add(new C4783hk(j3, string2));
                    while (arrayList3.size() > 8) {
                        arrayList3.remove(0);
                    }
                    while (c5050ik2.a.size() > 40) {
                        Iterator it = c5050ik2.a.entrySet().iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                C4783hk c4783hk = (C4783hk) AbstractC6552oM.S((List) ((Map.Entry) next).getValue());
                                long j4 = c4783hk != null ? c4783hk.a : 0L;
                                do {
                                    Object next2 = it.next();
                                    C4783hk c4783hk2 = (C4783hk) AbstractC6552oM.S((List) ((Map.Entry) next2).getValue());
                                    long j5 = c4783hk2 != null ? c4783hk2.a : 0L;
                                    if (j4 > j5) {
                                        next = next2;
                                        j4 = j5;
                                    }
                                } while (it.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry == null || (str = (String) entry.getKey()) == null || str.equals(lowerCase)) {
                            break;
                            break;
                            break;
                        }
                        c5050ik2.a.remove(str);
                    }
                    arrayList3.size();
                }
            }
        }
        c7728sk.getClass();
        f(context2, c2017Tk, st3);
        return UG2.a;
    }

    public static void d(Context context, C2017Tk c2017Tk, C5317jk c5317jk, C3200bp2 c3200bp2) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z;
        String str9;
        String str10;
        String str11;
        boolean z2;
        Object nu1;
        String str12;
        boolean z3;
        ST2 st2 = c5317jk.a;
        C8819wo2 c8819wo2P = C8819wo2.f.p(context);
        U63 u63 = c3200bp2.a;
        boolean z4 = u63 instanceof C2556Yo2;
        String str13 = c5317jk.b;
        long j2 = c3200bp2.b;
        if (z4) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("SUPPORT no_pack why=" + ((C2556Yo2) u63).c + " ms=" + j2);
            try {
                C8819wo2.a(c8819wo2P, st2.a, "", false, "", "no_pack");
            } catch (Throwable unused) {
            }
            c2017Tk.j(st2.a, str13, "", "NO_PACK", "");
            return;
        }
        if (u63 instanceof C2932ap2) {
            File file2 = AbstractC3806e6.a;
            C2932ap2 c2932ap2 = (C2932ap2) u63;
            PU1.f("SUPPORT silent why=", c2932ap2.c);
            if (AbstractC2894ag3.b(c2932ap2.c, "personal")) {
                try {
                    C8819wo2.a(c8819wo2P, st2.a, "personal", false, ((C2932ap2) u63).d, "silent");
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
            return;
        }
        if (u63 instanceof C2660Zo2) {
            C2660Zo2 c2660Zo2 = (C2660Zo2) u63;
            String str14 = c2660Zo2.c;
            EnumC2433Xk enumC2433Xk = c2660Zo2.g;
            String strH = AbstractC1329Mu.h("support:", enumC2433Xk.O);
            int i2 = c2660Zo2.d;
            String strA = AbstractC9355yo2.a(i2);
            String str15 = c2660Zo2.f;
            String str16 = AbstractC8011tn2.o(str15) ? "She replied, and says this chat needs you." : str15;
            File file3 = AbstractC3806e6.a;
            String strA2 = AbstractC9355yo2.a(i2);
            String str17 = enumC2433Xk.O;
            String str18 = c2660Zo2.h.O;
            str3 = strH;
            StringBuilder sbB = AbstractC2868ab2.b("SUPPORT written kind=", strA2, " owner=");
            boolean z5 = c2660Zo2.e;
            AbstractC0094Ax.s(z5 ? 1 : 0, " by=", str17, " ms=", sbB);
            sbB.append(j2);
            sbB.append(" image=");
            sbB.append(str18);
            AbstractC3806e6.c(sbB.toString());
            str6 = str15;
            str5 = strA;
            str4 = "sent";
            str = c2660Zo2.i;
            str8 = str14;
            String str19 = str16;
            z = z5 ? 1 : 0;
            str7 = str19;
        } else {
            if (!(u63 instanceof C2452Xo2)) {
                throw new C6288nN();
            }
            Set set = AbstractC1620Po2.a;
            C2452Xo2 c2452Xo2 = (C2452Xo2) u63;
            String str20 = c2452Xo2.d;
            String str21 = c2452Xo2.e;
            String strG = AbstractC1620Po2.g(str20, str21, "Maya");
            EnumC0893Io2 enumC0893Io2 = c2452Xo2.c;
            String strH2 = AbstractC1329Mu.h("support:hold:", enumC0893Io2.O);
            String strConcat = "hold:".concat(enumC0893Io2.O);
            String str22 = enumC0893Io2.O;
            if (str22.equals("offline")) {
                str22 = "no internet";
            } else if (str22.equals("no_model")) {
                str22 = "no model is set up";
            } else if (str22.equals("timeout")) {
                str22 = "the model did not answer in time";
            } else if (str22.equals("failed")) {
                str22 = "the model could not be reached";
            } else if (str22.equals("empty")) {
                str22 = "the model answered with nothing";
            } else if (str22.equals("refused")) {
                str22 = "the model declined to write one";
            } else if (str22.equals("unsafe")) {
                str22 = "the reply carried a link or number that is not on the allowed list";
            } else if (str22.equals("unreadable")) {
                str22 = "the model did not answer in the expected format";
            }
            str = str21;
            String strE = AbstractC6079mb1.e("No reply could be written (", str22, "). The hold line was sent.");
            File file4 = AbstractC3806e6.a;
            String str23 = enumC0893Io2.O;
            EnumC2433Xk enumC2433Xk2 = c2452Xo2.f;
            if (enumC2433Xk2 == null || (str2 = enumC2433Xk2.O) == null) {
                str2 = "nobody";
            }
            StringBuilder sbN = AbstractC0094Ax.n("SUPPORT hold why=", str23, " asked=", str2, " ms=");
            sbN.append(j2);
            AbstractC3806e6.c(sbN.toString());
            str3 = strH2;
            str4 = strConcat;
            str5 = "";
            str6 = str5;
            str7 = strE;
            str8 = strG;
            z = true;
        }
        Set set2 = AbstractC1620Po2.a;
        String string = AbstractC5868ln2.s0(str8).toString();
        String string2 = AbstractC5868ln2.s0(str).toString();
        if (string2.length() == 0) {
            string2 = string;
        } else if (string.length() != 0) {
            string = NK.g(string, "\n", string2);
            string2 = string;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
        String str24 = st2.a;
        String str25 = st2.a;
        String strG2 = C7324rE0.G(context, str24, string2);
        if (strG2 == null) {
            try {
                String str26 = str5;
                str9 = str25;
                try {
                    C8819wo2.a(c8819wo2P, st2.a, str26, z, str6, "not_sent:no_notification");
                } catch (Throwable unused3) {
                }
            } catch (Throwable unused4) {
                str9 = str25;
            }
            c2017Tk.j(st2.a, str13, string2, "NO_NOTIFICATION", str3);
            AbstractC3806e6.c("SUPPORT not sent why=no_notification");
            str10 = str9;
            str11 = str7;
            z2 = true;
        } else {
            String str27 = string2;
            try {
                str12 = str7;
                z3 = true;
                try {
                    C8819wo2.a(c8819wo2P, st2.a, str5, z, str6, str4);
                } catch (Throwable unused5) {
                }
            } catch (Throwable unused6) {
                str12 = str7;
                z3 = true;
            }
            z2 = z3;
            str11 = str12;
            str10 = str25;
            c2017Tk.j(strG2, str13, str27, null, str3);
            File file5 = AbstractC3806e6.a;
            AbstractC3806e6.c("SUPPORT sent msgs=" + c5317jk.c);
        }
        if (z) {
            try {
                nu1 = Boolean.valueOf(C2017Tk.b(c2017Tk, str10));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Boolean bool = Boolean.FALSE;
            boolean z6 = nu1 instanceof NU1;
            Object obj = nu1;
            if (z6) {
                obj = bool;
            }
            if (((Boolean) obj).booleanValue()) {
                String strJ = AbstractC3708dj.j(str11, strG2 == null ? " Not delivered: WhatsApp's reply button was gone." : "");
                Context applicationContext = context.getApplicationContext();
                try {
                    NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                    notificationManager.createNotificationChannel(new NotificationChannel("support", AbstractC8765wc3.h(applicationContext, R.string.system_channel_support, new Object[0]), 3));
                    int iHashCode = (AbstractC5868ln2.s0(str10).toString().toLowerCase(Locale.ROOT).hashCode() & 32767) + 1398079488;
                    PendingIntent activity = PendingIntent.getActivity(applicationContext, iHashCode, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "settings_autoreply").addFlags(335544320), 201326592);
                    C0892Io1 c0892Io1 = new C0892Io1(applicationContext, "support");
                    c0892Io1.B.icon = R.drawable.ic_stat_maya;
                    c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(applicationContext, R.string.system_support_title, AbstractC5868ln2.p0(60, AbstractC5868ln2.s0(str10).toString())));
                    c0892Io1.f = C0892Io1.c(strJ);
                    C0684Go1 c0684Go1 = new C0684Go1();
                    c0684Go1.P = C0892Io1.c(strJ);
                    c0892Io1.e(c0684Go1);
                    c0892Io1.d(8, z2);
                    c0892Io1.d(16, z2);
                    c0892Io1.g = activity;
                    AbstractC3672db3.e(applicationContext, c0892Io1, "support");
                    notificationManager.notify(iHashCode, c0892Io1.b());
                } catch (Throwable unused7) {
                }
            }
        }
    }

    public static void e(C2017Tk c2017Tk, boolean z, String str, String str2, EnumC0250Ck enumC0250Ck) throws JSONException {
        Set set = j;
        if (!z) {
            if (set.contains(enumC0250Ck)) {
                c2017Tk.j(str, str2, "", enumC0250Ck.name(), "");
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("AUTOREPLY held why=".concat(enumC0250Ck.name().toLowerCase(Locale.ROOT)));
                return;
            }
            return;
        }
        if (set.contains(enumC0250Ck) || l.contains(enumC0250Ck)) {
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("SUPPORT held why=".concat(enumC0250Ck.name().toLowerCase(Locale.ROOT)));
        }
        if (k.contains(enumC0250Ck)) {
            c2017Tk.j(str, str2, "", enumC0250Ck.name(), "");
        }
    }

    public static void f(Context context, C2017Tk c2017Tk, ST2 st2) {
        String lowerCase = AbstractC5868ln2.s0(st2.a).toString().toLowerCase(Locale.ROOT);
        HashMap map = g;
        synchronized (map) {
            SD0 sd0 = (SD0) map.remove(lowerCase);
            if (sd0 != null) {
                sd0.g(null);
            }
            C2020Tk2 c2020Tk2F = AbstractC5030if3.f(b, null, 2, new C6657ok(st2, c2017Tk, lowerCase, context, null), 1);
            map.put(lowerCase, c2020Tk2F);
            c2020Tk2F.d();
        }
    }

    public static void h(Context context) {
        if (h.compareAndSet(false, true)) {
            AbstractC5030if3.f(b, null, 0, new C7460rk(context.getApplicationContext(), null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:103:0x0319  */
    /* JADX WARN: Code duplicated, block: B:105:0x031d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0345  */
    /* JADX WARN: Code duplicated, block: B:113:0x0368  */
    /* JADX WARN: Code duplicated, block: B:114:0x036b  */
    /* JADX WARN: Code duplicated, block: B:117:0x037b  */
    /* JADX WARN: Code duplicated, block: B:119:0x038a  */
    /* JADX WARN: Code duplicated, block: B:121:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:99:0x02f5  */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x038a, please report this as an issue */
    public final Object c(Context context, C2017Tk c2017Tk, ST2 st2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5585kk c5585kk;
        C4515gk c4515gkF;
        String strQ;
        Context context2;
        C2017Tk c2017Tk2;
        Object obj;
        C7728sk c7728sk;
        ST2 st3;
        boolean z;
        C4515gk c4515gk;
        String str;
        ST2 st4;
        C4515gk c4515gk2;
        C2017Tk c2017Tk3;
        Context context3;
        C2913al c2913al;
        AbstractC4480gc3 abstractC4480gc3;
        String strConcat;
        EnumC2433Xk enumC2433Xk;
        String str2;
        String str3;
        String strH;
        String strConcat2;
        String strG;
        EnumC2433Xk enumC2433Xk2;
        String str4;
        ST2 st5 = st2;
        if (interfaceC4174fU instanceof C5585kk) {
            c5585kk = (C5585kk) interfaceC4174fU;
            int i2 = c5585kk.b0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5585kk.b0 = i2 - Integer.MIN_VALUE;
            } else {
                c5585kk = new C5585kk(this, interfaceC4174fU);
            }
        } else {
            c5585kk = new C5585kk(this, interfaceC4174fU);
        }
        C5585kk c5585kk2 = c5585kk;
        Object objD = c5585kk2.Z;
        XU xu = XU.O;
        int i3 = c5585kk2.b0;
        if (i3 != 0) {
            if (i3 == 1) {
                boolean z2 = c5585kk2.Y;
                st3 = c5585kk2.X;
                String str5 = c5585kk2.W;
                C4515gk c4515gk3 = (C4515gk) c5585kk2.V;
                ST2 st6 = (ST2) c5585kk2.U;
                c2017Tk2 = (C2017Tk) c5585kk2.T;
                context2 = (Context) c5585kk2.S;
                c7728sk = (C7728sk) c5585kk2.R;
                Gg3.i(objD);
                z = z2;
                st5 = st6;
                c4515gk = c4515gk3;
                str = str5;
                obj = objD;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                st4 = (ST2) c5585kk2.V;
                String str6 = (String) c5585kk2.U;
                C4515gk c4515gk4 = (C4515gk) c5585kk2.T;
                C2017Tk c2017Tk4 = (C2017Tk) c5585kk2.S;
                context3 = (Context) c5585kk2.R;
                Gg3.i(objD);
                c4515gk2 = c4515gk4;
                str = str6;
                c2017Tk3 = c2017Tk4;
            }
            c2913al = (C2913al) objD;
            abstractC4480gc3 = c2913al.a;
            if (abstractC4480gc3 instanceof C0146Bk) {
                str3 = ((C0146Bk) abstractC4480gc3).b;
                enumC2433Xk2 = c2913al.b;
                if (enumC2433Xk2 != null) {
                    str4 = enumC2433Xk2.O;
                } else {
                    str4 = null;
                }
                if (str4 == null) {
                    str4 = "";
                }
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("AUTOREPLY written by=" + str4 + " ms=" + c2913al.c);
                strConcat = str4;
            } else {
                if (abstractC4480gc3 instanceof C0042Ak) {
                    throw new C6288nN();
                }
                Set set = AbstractC0666Gk.a;
                String strH2 = AbstractC0666Gk.h(c2017Tk3.g());
                C0042Ak c0042Ak = (C0042Ak) abstractC4480gc3;
                strConcat = "default:".concat(AbstractC3708dj.a(c0042Ak.b));
                File file2 = AbstractC3806e6.a;
                String strA = AbstractC3708dj.a(c0042Ak.b);
                enumC2433Xk = c2913al.b;
                if (enumC2433Xk != null || (str2 = enumC2433Xk.O) == null) {
                    str2 = "nobody";
                }
                long j2 = c2913al.c;
                StringBuilder sbN = AbstractC0094Ax.n("AUTOREPLY fallback why=", strA, " asked=", str2, " ms=");
                sbN.append(j2);
                AbstractC3806e6.c(sbN.toString());
                str3 = strH2;
            }
            strH = AbstractC0666Gk.h(str3);
            if (strH.length() == 0) {
                strConcat2 = "- Maya (auto-reply)";
            } else {
                strConcat2 = strH.concat("\n- Maya (auto-reply)");
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            strG = C7324rE0.G(context3, st4.a, strConcat2);
            if (strG == null) {
                c2017Tk3.j(st4.a, str, strConcat2, "NO_NOTIFICATION", strConcat);
                AbstractC3806e6.c("AUTOREPLY not sent why=no_notification");
                return null;
            }
            c2017Tk3.j(strG, str, strConcat2, null, strConcat);
            AbstractC3806e6.c("AUTOREPLY sent msgs=" + c4515gk2.a.size());
            return null;
        }
        Gg3.i(objD);
        C5050ik c5050ik = f;
        String str7 = st5.a;
        synchronized (c5050ik) {
            ArrayList arrayList = (ArrayList) c5050ik.a.remove(AbstractC5868ln2.s0(str7).toString().toLowerCase(Locale.ROOT));
            c4515gkF = arrayList != null ? C5050ik.f(arrayList) : null;
        }
        if (c4515gkF == null) {
            return null;
        }
        List list = c4515gkF.a;
        if (list.size() == 1) {
            strQ = AbstractC5868ln2.p0(1200, (String) list.get(0));
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = new C6333nY0(list).iterator();
            int i4 = 0;
            while (true) {
                XU1 xu1 = (XU1) it;
                if (!((ListIterator) xu1.P).hasPrevious()) {
                    break;
                }
                String str8 = (String) ((ListIterator) xu1.P).previous();
                int length = str8.length() + 1;
                if ((!arrayList2.isEmpty()) && i4 + length > 1200) {
                    break;
                }
                arrayList2.add(AbstractC5868ln2.p0(1200, str8));
                i4 += length;
            }
            strQ = AbstractC6552oM.Q(new YU1(arrayList2), "\n", null, null, null, 62);
        }
        String str9 = strQ;
        long j3 = c4515gkF.c;
        String str10 = st5.a;
        ST2 st7 = new ST2(str10, str9, j3, st5.d, st5.e, st5.f);
        boolean zO = c2017Tk.o();
        long j4 = c4515gkF.c;
        c5585kk2.R = this;
        c5585kk2.S = context;
        c5585kk2.T = c2017Tk;
        c5585kk2.U = st5;
        c5585kk2.V = c4515gkF;
        c5585kk2.W = str9;
        c5585kk2.X = st7;
        c5585kk2.Y = zO;
        c5585kk2.b0 = 1;
        C4515gk c4515gk5 = c4515gkF;
        Object objG = g(context, c2017Tk, zO, str10, str9, j4, false, st7, c5585kk2);
        if (objG == xu) {
            return xu;
        }
        context2 = context;
        c2017Tk2 = c2017Tk;
        obj = objG;
        c7728sk = this;
        st3 = st7;
        z = zO;
        c4515gk = c4515gk5;
        str = str9;
        AbstractC0562Fk abstractC0562Fk = (AbstractC0562Fk) obj;
        if (abstractC0562Fk instanceof C0354Dk) {
            EnumC0250Ck enumC0250Ck = ((C0354Dk) abstractC0562Fk).a;
            if (enumC0250Ck != EnumC0250Ck.Y) {
                String str11 = st3.a;
                c7728sk.getClass();
                e(c2017Tk2, z, str11, str, enumC0250Ck);
                return null;
            }
            C5050ik c5050ik2 = f;
            String str12 = st3.a;
            synchronized (c5050ik2) {
                try {
                    String lowerCase = AbstractC5868ln2.s0(str12).toString().toLowerCase(Locale.ROOT);
                    Collection collection = (List) c5050ik2.a.get(lowerCase);
                    if (collection == null) {
                        collection = Q50.O;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = c4515gk.a.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(new C4783hk(c4515gk.b, (String) it2.next()));
                    }
                    if (!arrayList3.isEmpty()) {
                        arrayList3.set(arrayList3.size() - 1, new C4783hk(c4515gk.c, ((C4783hk) AbstractC6552oM.R(arrayList3)).b));
                    }
                    arrayList3.addAll(collection);
                    while (arrayList3.size() > 8) {
                        arrayList3.remove(0);
                    }
                    if (!arrayList3.isEmpty()) {
                        c5050ik2.a.put(lowerCase, arrayList3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c7728sk.getClass();
            f(context2, c2017Tk2, st5);
            return null;
        }
        AbstractC2894ag3.b(abstractC0562Fk, C0458Ek.a);
        String str13 = st3.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c2017Tk2.m();
        JSONObject jSONObjectL = c2017Tk2.l();
        String lowerCase2 = AbstractC5868ln2.s0(str13).toString().toLowerCase(Locale.ROOT);
        JSONObject jSONObjectOptJSONObject = jSONObjectL.optJSONObject(lowerCase2);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put("at", jCurrentTimeMillis);
        jSONObjectOptJSONObject.put("n", jSONObjectOptJSONObject.optInt("n") + 1);
        jSONObjectL.put(lowerCase2, jSONObjectOptJSONObject);
        if (jSONObjectL.length() > 80) {
            Iterator it3 = AbstractC6552oM.l0(AbstractC6552oM.k0(Z42.n(Z42.d(jSONObjectL.keys())), new C1913Sk(1, jSONObjectL)), jSONObjectL.length() - 80).iterator();
            while (it3.hasNext()) {
                jSONObjectL.remove((String) it3.next());
            }
        }
        SharedPreferences sharedPreferences = c2017Tk2.a;
        sharedPreferences.edit().putString("per_chat", jSONObjectL.toString()).putInt("total_today", sharedPreferences.getInt("total_today", 0) + 1).apply();
        if (z) {
            return new C5317jk(st3, str, c4515gk.a.size());
        }
        C5321jl c5321jl = C5321jl.a;
        c5585kk2.R = context2;
        c5585kk2.S = c2017Tk2;
        c5585kk2.T = c4515gk;
        c5585kk2.U = str;
        c5585kk2.V = st3;
        c5585kk2.W = null;
        c5585kk2.X = null;
        c5585kk2.b0 = 2;
        objD = c5321jl.d(context2, c2017Tk2, st3, c5585kk2);
        if (objD == xu) {
            return xu;
        }
        st4 = st3;
        c4515gk2 = c4515gk;
        c2017Tk3 = c2017Tk2;
        context3 = context2;
        c2913al = (C2913al) objD;
        abstractC4480gc3 = c2913al.a;
        if (abstractC4480gc3 instanceof C0146Bk) {
            str3 = ((C0146Bk) abstractC4480gc3).b;
            enumC2433Xk2 = c2913al.b;
            if (enumC2433Xk2 != null) {
                str4 = enumC2433Xk2.O;
            } else {
                str4 = null;
            }
            if (str4 == null) {
                str4 = "";
            }
            File file3 = AbstractC3806e6.a;
            AbstractC3806e6.c("AUTOREPLY written by=" + str4 + " ms=" + c2913al.c);
            strConcat = str4;
        } else {
            if (abstractC4480gc3 instanceof C0042Ak) {
                throw new C6288nN();
            }
            Set set2 = AbstractC0666Gk.a;
            String strH3 = AbstractC0666Gk.h(c2017Tk3.g());
            C0042Ak c0042Ak2 = (C0042Ak) abstractC4480gc3;
            strConcat = "default:".concat(AbstractC3708dj.a(c0042Ak2.b));
            File file4 = AbstractC3806e6.a;
            String strA2 = AbstractC3708dj.a(c0042Ak2.b);
            enumC2433Xk = c2913al.b;
            if (enumC2433Xk != null) {
                str2 = "nobody";
            } else {
                str2 = "nobody";
            }
            long j5 = c2913al.c;
            StringBuilder sbN2 = AbstractC0094Ax.n("AUTOREPLY fallback why=", strA2, " asked=", str2, " ms=");
            sbN2.append(j5);
            AbstractC3806e6.c(sbN2.toString());
            str3 = strH3;
        }
        strH = AbstractC0666Gk.h(str3);
        if (strH.length() == 0) {
            strConcat2 = "- Maya (auto-reply)";
        } else {
            strConcat2 = strH.concat("\n- Maya (auto-reply)");
        }
        InterfaceC0139Bi0 interfaceC0139Bi1 = MayaNotificationListener.O;
        strG = C7324rE0.G(context3, st4.a, strConcat2);
        if (strG == null) {
            c2017Tk3.j(st4.a, str, strConcat2, "NO_NOTIFICATION", strConcat);
            AbstractC3806e6.c("AUTOREPLY not sent why=no_notification");
            return null;
        }
        c2017Tk3.j(strG, str, strConcat2, null, strConcat);
        AbstractC3806e6.c("AUTOREPLY sent msgs=" + c4515gk2.a.size());
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x017a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object g(Context context, C2017Tk c2017Tk, boolean z, String str, String str2, long j2, boolean z2, ST2 st2, InterfaceC4174fU interfaceC4174fU) {
        C6925pk c6925pk;
        C7996tk c7996tk;
        String str3;
        String str4;
        ST2 st3;
        boolean z3;
        long j3;
        Context context2;
        C2017Tk c2017Tk2;
        C7996tk c7996tk2;
        C7728sk c7728sk;
        Object nu1;
        Object nu2;
        boolean z4;
        if (interfaceC4174fU instanceof C6925pk) {
            c6925pk = (C6925pk) interfaceC4174fU;
            int i2 = c6925pk.c0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6925pk.c0 = i2 - Integer.MIN_VALUE;
            } else {
                c6925pk = new C6925pk(this, interfaceC4174fU);
            }
        } else {
            c6925pk = new C6925pk(this, interfaceC4174fU);
        }
        Object obj = c6925pk.a0;
        XU xu = XU.O;
        int i3 = c6925pk.c0;
        if (i3 == 0) {
            Gg3.i(obj);
            if (z) {
                c2017Tk.getClass();
                Set set = AbstractC0666Gk.a;
                c7996tk = new C7996tk(c2017Tk.a.getBoolean("support_enabled", false), false, V50.O, c2017Tk.a(), 8000L, 40, 400, c2017Tk.a.getBoolean("support_unsaved_only", true), 2);
            } else {
                c7996tk = new C7996tk(c2017Tk.f(), c2017Tk.a.getBoolean("only_asleep", true), C2017Tk.d(c2017Tk.a.getString("allow", null)), c2017Tk.a(), 60000L, c2017Tk.p().P, c2017Tk.p().Q, false, 1538);
            }
            WM0 wm0V = WM0.w.v(context);
            c6925pk.R = this;
            c6925pk.S = context;
            c6925pk.T = c2017Tk;
            str3 = str;
            c6925pk.U = str3;
            str4 = str2;
            c6925pk.V = str4;
            st3 = st2;
            c6925pk.W = st3;
            c6925pk.X = c7996tk;
            c6925pk.Y = j2;
            z3 = z2;
            c6925pk.Z = z3;
            c6925pk.c0 = 1;
            Object objT = wm0V.t(c6925pk);
            if (objT == xu) {
                return xu;
            }
            j3 = j2;
            context2 = context;
            c2017Tk2 = c2017Tk;
            c7996tk2 = c7996tk;
            obj = objT;
            c7728sk = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z5 = c6925pk.Z;
            j3 = c6925pk.Y;
            c7996tk2 = c6925pk.X;
            ST2 st4 = c6925pk.W;
            str4 = c6925pk.V;
            String str5 = c6925pk.U;
            c2017Tk2 = c6925pk.T;
            context2 = c6925pk.S;
            c7728sk = c6925pk.R;
            Gg3.i(obj);
            z3 = z5;
            st3 = st4;
            str3 = str5;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean z6 = c7996tk2.a;
        boolean z7 = c7996tk2.c;
        Set set2 = c7996tk2.d;
        Set set3 = c7996tk2.e;
        long j4 = j3;
        long j5 = c7996tk2.f;
        int i4 = c7996tk2.g;
        int i5 = c7996tk2.h;
        long j6 = c7996tk2.i;
        boolean z8 = c7996tk2.j;
        boolean z9 = c7996tk2.k;
        c7728sk.getClass();
        try {
            nu1 = Boolean.valueOf(C9261yT1.f.o(context2).d(st3.a));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        boolean zBooleanValue2 = ((Boolean) nu1).booleanValue();
        try {
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            C5778lT1 c5778lT1S = C7324rE0.s(st3.a);
            nu2 = Boolean.valueOf(c5778lT1S != null && c5778lT1S.c);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj3 = Boolean.FALSE;
        if (nu2 instanceof NU1) {
            nu2 = obj3;
        }
        boolean zBooleanValue3 = ((Boolean) nu2).booleanValue();
        if (zBooleanValue2 || zBooleanValue3) {
            z4 = true;
        } else {
            Set set4 = AbstractC0666Gk.a;
            if (AbstractC0666Gk.f(st3.a, st3.b)) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        boolean z10 = (((Boolean) MayaForegroundService.Y6.O.getValue()).booleanValue() || MayaForegroundService.i6.O.getValue() == EnumC5004ia1.O) ? false : true;
        String str6 = MayaForegroundService.Z6;
        boolean z11 = str6 != null && (AbstractC5868ln2.x(str3, str6, true) || AbstractC5868ln2.x(str6, str3, true));
        Set set5 = AbstractC0666Gk.a;
        C8264uk c8264ukC = c2017Tk2.c(str3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z6) {
            return new C0354Dk(EnumC0250Ck.O);
        }
        if (!zBooleanValue) {
            return new C0354Dk(EnumC0250Ck.P);
        }
        if (z3) {
            return new C0354Dk(EnumC0250Ck.S);
        }
        if (AbstractC8011tn2.o(str4) || AbstractC8011tn2.o(str3)) {
            return new C0354Dk(EnumC0250Ck.T);
        }
        if (z11) {
            return new C0354Dk(EnumC0250Ck.R);
        }
        if (z7 && z10) {
            return new C0354Dk(EnumC0250Ck.Q);
        }
        if (jCurrentTimeMillis - j4 > j6) {
            return new C0354Dk(EnumC0250Ck.U);
        }
        if (AbstractC0666Gk.e(str4, z8)) {
            return new C0354Dk(EnumC0250Ck.b0);
        }
        String strG = AbstractC0666Gk.g(str4);
        List list = AbstractC0666Gk.d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(strG, (String) it.next(), false)) {
                    return new C0354Dk(EnumC0250Ck.c0);
                }
            }
        }
        if (z4) {
            return new C0354Dk(EnumC0250Ck.V);
        }
        boolean z12 = !set3.isEmpty();
        Set set6 = AbstractC0666Gk.a;
        if (z12) {
            Set<String> set7 = set3;
            if (!(set7 instanceof Collection) || !set7.isEmpty()) {
                for (String str7 : set7) {
                    String strG2 = AbstractC0666Gk.g(str7);
                    if (strG2.length() != 0) {
                        String strG3 = AbstractC0666Gk.g(str3);
                        if (AbstractC5868ln2.x(strG3, strG2, false) || AbstractC5868ln2.x(strG2, strG3, false) || AbstractC0666Gk.a(str7, str3)) {
                            return new C0354Dk(EnumC0250Ck.X);
                        }
                    }
                }
            }
        }
        if (!set2.isEmpty()) {
            Set set8 = set2;
            if (!(set8 instanceof Collection) || !set8.isEmpty()) {
                Iterator it2 = set8.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (!AbstractC0666Gk.a((String) it2.next(), str3));
            }
            return new C0354Dk(EnumC0250Ck.W);
        }
        if (z9 && !AbstractC0666Gk.c(str3)) {
            return new C0354Dk(EnumC0250Ck.d0);
        }
        if (c8264ukC.c >= i5) {
            return new C0354Dk(EnumC0250Ck.a0);
        }
        if (c8264ukC.b >= i4) {
            return new C0354Dk(EnumC0250Ck.Z);
        }
        return jCurrentTimeMillis - c8264ukC.a < j5 ? new C0354Dk(EnumC0250Ck.Y) : C0458Ek.a;
    }
}
