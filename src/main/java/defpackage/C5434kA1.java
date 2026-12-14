package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.getmaya.android.R;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: renamed from: kA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5434kA1 {
    public static final C7324rE0 s = new C7324rE0();
    public static volatile C5434kA1 t;
    public final Context a;
    public final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public final C0772Hk1 c = AbstractC9162y53.a();
    public final File d;
    public final File e;
    public final File f;
    public LA1 g;
    public boolean h;
    public final C2544Yl2 i;
    public final C2544Yl2 j;
    public final ConcurrentHashMap k;
    public final ConcurrentHashMap.KeySetView l;
    public final ConcurrentHashMap.KeySetView m;
    public final ConcurrentHashMap n;
    public volatile long o;
    public volatile C0739Hc0 p;
    public final AtomicBoolean q;
    public final C3208br2 r;

    public C5434kA1(Context context) {
        this.a = context;
        this.d = new File(context.getFilesDir(), "pc_transfers.json");
        this.e = new File(context.getFilesDir(), "pc_inbox");
        this.f = new File(context.getFilesDir(), "pc_outbox");
        C2544Yl2 c2544Yl2A = U63.a(Q50.O);
        this.i = c2544Yl2A;
        this.j = c2544Yl2A;
        this.k = new ConcurrentHashMap();
        this.l = ConcurrentHashMap.newKeySet();
        this.m = ConcurrentHashMap.newKeySet();
        this.n = new ConcurrentHashMap();
        this.q = new AtomicBoolean(false);
        this.r = new C3208br2(new C3561dA1(this, 1));
    }

    public static boolean D(C5434kA1 c5434kA1, String str, String str2, boolean z, String str3, String str4, String str5, int i) throws JSONException {
        if ((i & 8) != 0) {
            str3 = "";
        }
        if ((i & 16) != 0) {
            str4 = "";
        }
        if ((i & 32) != 0) {
            str5 = "";
        }
        c5434kA1.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("file_id", str2).put("ok", z);
        if (!AbstractC8011tn2.o(str3)) {
            jSONObjectPut.put("saved_as", str3);
        }
        if ((!AbstractC8011tn2.o(str5)) && !AbstractC8011tn2.u(str5, "content:", false) && !AbstractC8011tn2.u(str5, "/", false)) {
            jSONObjectPut.put("where", str5);
        }
        if (!AbstractC8011tn2.o(str4)) {
            jSONObjectPut.put("error", AbstractC5868ln2.p0(300, str4));
        }
        JSONObject jSONObjectPut2 = new JSONObject().put("type", "file.ack").put("payload", jSONObjectPut);
        Long lK = AbstractC7743sn2.k(str);
        if (lK != null) {
            jSONObjectPut2.put("to_device", lK.longValue());
        } else {
            jSONObjectPut2.put("to_platform", "pc");
        }
        return NR1.e0.j(c5434kA1.a).H(jSONObjectPut2);
    }

    public static final KA1 a(C5434kA1 c5434kA1, LA1 la1, String str, long j) {
        c5434kA1.getClass();
        KA1 ka1 = (KA1) la1.a.get(str);
        if (ka1 == null || ka1.t || c5434kA1.m.contains(str)) {
            return null;
        }
        la1.b(j, C2683Zu1.f0, str);
        return (KA1) la1.a.get(str);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 25241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final java.lang.Object b(defpackage.C5434kA1 r45, java.lang.String r46, defpackage.InterfaceC4174fU r47) {
        /*
            Method dump skipped, instruction units count: 2524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5434kA1.b(kA1, java.lang.String, fU):java.lang.Object");
    }

    public static final LA1 c(C5434kA1 c5434kA1) throws JSONException {
        int i;
        LA1 la1 = c5434kA1.g;
        if (la1 == null) {
            C3440cj c3440cjB = X53.b(c5434kA1.d, C2683Zu1.m0);
            c5434kA1.h = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str == null || (la1 = Va3.a(str)) == null) {
                la1 = new LA1();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            LinkedHashMap linkedHashMap = la1.a;
            boolean z = false;
            for (Map.Entry entry : AbstractC6552oM.q0(linkedHashMap.entrySet())) {
                String str2 = (String) entry.getKey();
                KA1 ka1 = (KA1) entry.getValue();
                if (ka1.b == 1 && ((i = ka1.h) == 1 || i == 2)) {
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    linkedHashMap2.put(str2, KA1.a(ka1, 0L, null, null, 9, 0L, EnumC0323Dc0.j0, null, null, null, null, null, jCurrentTimeMillis, false, false, false, false, 7601535));
                    linkedHashMap = linkedHashMap2;
                    z = true;
                } else {
                    linkedHashMap = linkedHashMap;
                }
            }
            LinkedHashMap linkedHashMap3 = linkedHashMap;
            ArrayList<KA1> arrayList = new ArrayList();
            for (KA1 ka2 : AbstractC6552oM.q0(linkedHashMap3.values())) {
                if (!AbstractC7055qD2.b(ka2.h) && jCurrentTimeMillis - ka2.s > 259200000) {
                    linkedHashMap3.remove(ka2.a);
                    arrayList.add(ka2);
                }
            }
            int size = linkedHashMap3.size() - 30;
            if (size > 0) {
                Collection collectionValues = linkedHashMap3.values();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : collectionValues) {
                    if (!AbstractC7055qD2.b(((KA1) obj).h)) {
                        arrayList2.add(obj);
                    }
                }
                for (KA1 ka3 : AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList2, new C9086xo1(7)), size)) {
                    linkedHashMap3.remove(ka3.a);
                    arrayList.add(ka3);
                }
            }
            for (KA1 ka4 : arrayList) {
                if (ka4.b == 2) {
                    String str3 = ka4.g;
                    if (!AbstractC8011tn2.o(str3)) {
                        try {
                            new File(c5434kA1.e, str3 + ".part").delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
                c5434kA1.i(ka4);
            }
            if (z || (!arrayList.isEmpty())) {
                c5434kA1.B(la1);
            }
            c5434kA1.g = la1;
        }
        return la1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Code duplicated, block: B:24:0x008a  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:57:0x0104 A[PHI: r15
  0x0104: PHI (r15v3 long) = (r15v2 long), (r15v4 long) binds: [B:56:0x0102, B:49:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x011b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0127  */
    /* JADX WARN: Code duplicated, block: B:64:0x012b  */
    /* JADX WARN: Code duplicated, block: B:65:0x012e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0156  */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00bd A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:82:0x00df A[SYNTHETIC] */
    public static final Object d(C5434kA1 c5434kA1, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C2495Xz1 c2495Xz1;
        long jCurrentTimeMillis;
        boolean z2;
        C5434kA1 c5434kA2;
        boolean z3;
        Iterator it;
        KA1 ka1;
        long j;
        int i;
        int i2;
        String str;
        int iC;
        EnumC0323Dc0 enumC0323Dc0;
        EnumC0323Dc0 enumC0323Dc1;
        long j2;
        Integer num;
        int iIntValue;
        String str2;
        C5434kA1 c5434kA3 = c5434kA1;
        c5434kA1.getClass();
        if (interfaceC4174fU instanceof C2495Xz1) {
            c2495Xz1 = (C2495Xz1) interfaceC4174fU;
            int i3 = c2495Xz1.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2495Xz1.X = i3 - Integer.MIN_VALUE;
            } else {
                c2495Xz1 = new C2495Xz1(c5434kA3, interfaceC4174fU);
            }
        } else {
            c2495Xz1 = new C2495Xz1(c5434kA3, interfaceC4174fU);
        }
        Object objM = c2495Xz1.V;
        XU xu = XU.O;
        int i4 = c2495Xz1.X;
        int i5 = 2;
        if (i4 != 0) {
            if (i4 == 1) {
                jCurrentTimeMillis = c2495Xz1.U;
                boolean z4 = c2495Xz1.T;
                C5434kA1 c5434kA4 = c2495Xz1.R;
                Gg3.i(objM);
                z2 = z4;
                c5434kA3 = c5434kA4;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jCurrentTimeMillis = c2495Xz1.U;
                z3 = c2495Xz1.T;
                it = c2495Xz1.S;
                c5434kA2 = c2495Xz1.R;
                Gg3.i(objM);
            }
            while (it.hasNext()) {
                ka1 = (KA1) it.next();
                if (!c5434kA2.k.containsKey(ka1.a)) {
                    i = ka1.b;
                    i2 = ka1.h;
                    str = ka1.a;
                    if (i != i5 && i2 == 7) {
                        c5434kA2.s(str);
                    } else if (i != i5 && i2 == 6) {
                        c5434kA2.s(str);
                    } else if (z3) {
                        if (i == 1 || i2 != 3) {
                            if (i2 == 9) {
                                iC = AbstractC0094Ax.C(i);
                                enumC0323Dc0 = EnumC0323Dc0.S;
                                enumC0323Dc1 = ka1.j;
                                j2 = jCurrentTimeMillis;
                                long j3 = ka1.r;
                                if (iC == 0) {
                                    j = j2;
                                    if (AbstractC6552oM.B(B52.i(enumC0323Dc0, EnumC0323Dc0.j0, EnumC0323Dc0.h0), enumC0323Dc1) && j - j3 < 7200000) {
                                        ConcurrentHashMap concurrentHashMap = c5434kA2.n;
                                        Integer num2 = new Integer(1);
                                        C2599Yz1 c2599Yz1 = C2599Yz1.W;
                                        num = (Integer) concurrentHashMap.merge(str, num2, new C9666zz1(0));
                                        if (num == null) {
                                            num = new Integer(1);
                                        }
                                        iIntValue = num.intValue();
                                        if (iIntValue <= 5) {
                                            File file = AbstractC3806e6.a;
                                            if (enumC0323Dc1 != null) {
                                                str2 = enumC0323Dc1.O;
                                            } else {
                                                str2 = null;
                                            }
                                            AbstractC3806e6.c("PCFILE auto-retry " + AbstractC7055qD2.c(i) + " " + str2 + " n=" + iIntValue);
                                            if (i == 1) {
                                                c5434kA2.t(str);
                                            } else {
                                                c5434kA2.s(str);
                                            }
                                        }
                                    }
                                } else {
                                    if (iC != 1) {
                                        throw new C6288nN();
                                    }
                                    j = j2;
                                    if (enumC0323Dc1 == enumC0323Dc0 && j - j3 < 86400000) {
                                        ConcurrentHashMap concurrentHashMap2 = c5434kA2.n;
                                        Integer num3 = new Integer(1);
                                        C2599Yz1 c2599Yz2 = C2599Yz1.W;
                                        num = (Integer) concurrentHashMap2.merge(str, num3, new C9666zz1(0));
                                        if (num == null) {
                                            num = new Integer(1);
                                        }
                                        iIntValue = num.intValue();
                                        if (iIntValue <= 5) {
                                            File file2 = AbstractC3806e6.a;
                                            if (enumC0323Dc1 != null) {
                                                str2 = enumC0323Dc1.O;
                                            } else {
                                                str2 = null;
                                            }
                                            AbstractC3806e6.c("PCFILE auto-retry " + AbstractC7055qD2.c(i) + " " + str2 + " n=" + iIntValue);
                                            if (i == 1) {
                                                c5434kA2.t(str);
                                            } else {
                                                c5434kA2.s(str);
                                            }
                                        }
                                    }
                                }
                            }
                            jCurrentTimeMillis = j;
                            i5 = 2;
                        } else {
                            c2495Xz1.R = c5434kA2;
                            c2495Xz1.S = it;
                            c2495Xz1.T = z3;
                            c2495Xz1.U = jCurrentTimeMillis;
                            c2495Xz1.X = i5;
                            if (c5434kA2.v(str, c2495Xz1) == xu) {
                                return xu;
                            }
                        }
                    }
                }
                j = jCurrentTimeMillis;
                jCurrentTimeMillis = j;
                i5 = 2;
            }
            return UG2.a;
        }
        Gg3.i(objM);
        jCurrentTimeMillis = System.currentTimeMillis();
        C7884tK0 c7884tK0 = C7884tK0.b0;
        c2495Xz1.R = c5434kA3;
        z2 = z;
        c2495Xz1.T = z2;
        c2495Xz1.U = jCurrentTimeMillis;
        c2495Xz1.X = 1;
        objM = c5434kA3.m(c7884tK0, c2495Xz1);
        if (objM == xu) {
            return xu;
        }
        c5434kA2 = c5434kA3;
        z3 = z2;
        it = ((List) objM).iterator();
        while (it.hasNext()) {
            ka1 = (KA1) it.next();
            if (!c5434kA2.k.containsKey(ka1.a)) {
                i = ka1.b;
                i2 = ka1.h;
                str = ka1.a;
                if (i != i5) {
                    if (i != i5) {
                        if (z3) {
                            if (i == 1) {
                            }
                            if (i2 == 9) {
                                iC = AbstractC0094Ax.C(i);
                                enumC0323Dc0 = EnumC0323Dc0.S;
                                enumC0323Dc1 = ka1.j;
                                j2 = jCurrentTimeMillis;
                                long j4 = ka1.r;
                                if (iC == 0) {
                                    j = j2;
                                    if (AbstractC6552oM.B(B52.i(enumC0323Dc0, EnumC0323Dc0.j0, EnumC0323Dc0.h0), enumC0323Dc1)) {
                                        ConcurrentHashMap concurrentHashMap3 = c5434kA2.n;
                                        Integer num4 = new Integer(1);
                                        C2599Yz1 c2599Yz3 = C2599Yz1.W;
                                        num = (Integer) concurrentHashMap3.merge(str, num4, new C9666zz1(0));
                                        if (num == null) {
                                            num = new Integer(1);
                                        }
                                        iIntValue = num.intValue();
                                        if (iIntValue <= 5) {
                                            File file3 = AbstractC3806e6.a;
                                            if (enumC0323Dc1 != null) {
                                                str2 = enumC0323Dc1.O;
                                            } else {
                                                str2 = null;
                                            }
                                            AbstractC3806e6.c("PCFILE auto-retry " + AbstractC7055qD2.c(i) + " " + str2 + " n=" + iIntValue);
                                            if (i == 1) {
                                                c5434kA2.t(str);
                                            } else {
                                                c5434kA2.s(str);
                                            }
                                        }
                                    }
                                } else {
                                    if (iC != 1) {
                                        throw new C6288nN();
                                    }
                                    j = j2;
                                    if (enumC0323Dc1 == enumC0323Dc0) {
                                        ConcurrentHashMap concurrentHashMap4 = c5434kA2.n;
                                        Integer num5 = new Integer(1);
                                        C2599Yz1 c2599Yz4 = C2599Yz1.W;
                                        num = (Integer) concurrentHashMap4.merge(str, num5, new C9666zz1(0));
                                        if (num == null) {
                                            num = new Integer(1);
                                        }
                                        iIntValue = num.intValue();
                                        if (iIntValue <= 5) {
                                            File file4 = AbstractC3806e6.a;
                                            if (enumC0323Dc1 != null) {
                                                str2 = enumC0323Dc1.O;
                                            } else {
                                                str2 = null;
                                            }
                                            AbstractC3806e6.c("PCFILE auto-retry " + AbstractC7055qD2.c(i) + " " + str2 + " n=" + iIntValue);
                                            if (i == 1) {
                                                c5434kA2.t(str);
                                            } else {
                                                c5434kA2.s(str);
                                            }
                                        }
                                    }
                                }
                            }
                            jCurrentTimeMillis = j;
                            i5 = 2;
                        }
                    } else if (z3) {
                        if (i == 1) {
                        }
                        if (i2 == 9) {
                            iC = AbstractC0094Ax.C(i);
                            enumC0323Dc0 = EnumC0323Dc0.S;
                            enumC0323Dc1 = ka1.j;
                            j2 = jCurrentTimeMillis;
                            long j5 = ka1.r;
                            if (iC == 0) {
                                j = j2;
                                if (AbstractC6552oM.B(B52.i(enumC0323Dc0, EnumC0323Dc0.j0, EnumC0323Dc0.h0), enumC0323Dc1)) {
                                    ConcurrentHashMap concurrentHashMap5 = c5434kA2.n;
                                    Integer num6 = new Integer(1);
                                    C2599Yz1 c2599Yz5 = C2599Yz1.W;
                                    num = (Integer) concurrentHashMap5.merge(str, num6, new C9666zz1(0));
                                    if (num == null) {
                                        num = new Integer(1);
                                    }
                                    iIntValue = num.intValue();
                                    if (iIntValue <= 5) {
                                        File file5 = AbstractC3806e6.a;
                                        if (enumC0323Dc1 != null) {
                                            str2 = enumC0323Dc1.O;
                                        } else {
                                            str2 = null;
                                        }
                                        AbstractC3806e6.c("PCFILE auto-retry " + AbstractC7055qD2.c(i) + " " + str2 + " n=" + iIntValue);
                                        if (i == 1) {
                                            c5434kA2.t(str);
                                        } else {
                                            c5434kA2.s(str);
                                        }
                                    }
                                }
                            } else {
                                if (iC != 1) {
                                    throw new C6288nN();
                                }
                                j = j2;
                                if (enumC0323Dc1 == enumC0323Dc0) {
                                    ConcurrentHashMap concurrentHashMap6 = c5434kA2.n;
                                    Integer num7 = new Integer(1);
                                    C2599Yz1 c2599Yz6 = C2599Yz1.W;
                                    num = (Integer) concurrentHashMap6.merge(str, num7, new C9666zz1(0));
                                    if (num == null) {
                                        num = new Integer(1);
                                    }
                                    iIntValue = num.intValue();
                                    if (iIntValue <= 5) {
                                        File file6 = AbstractC3806e6.a;
                                        if (enumC0323Dc1 != null) {
                                            str2 = enumC0323Dc1.O;
                                        } else {
                                            str2 = null;
                                        }
                                        AbstractC3806e6.c("PCFILE auto-retry " + AbstractC7055qD2.c(i) + " " + str2 + " n=" + iIntValue);
                                        if (i == 1) {
                                            c5434kA2.t(str);
                                        } else {
                                            c5434kA2.s(str);
                                        }
                                    }
                                }
                            }
                        }
                        jCurrentTimeMillis = j;
                        i5 = 2;
                    }
                } else if (i != i5) {
                    if (z3) {
                        if (i == 1) {
                        }
                        if (i2 == 9) {
                            iC = AbstractC0094Ax.C(i);
                            enumC0323Dc0 = EnumC0323Dc0.S;
                            enumC0323Dc1 = ka1.j;
                            j2 = jCurrentTimeMillis;
                            long j6 = ka1.r;
                            if (iC == 0) {
                                j = j2;
                                if (AbstractC6552oM.B(B52.i(enumC0323Dc0, EnumC0323Dc0.j0, EnumC0323Dc0.h0), enumC0323Dc1)) {
                                    ConcurrentHashMap concurrentHashMap7 = c5434kA2.n;
                                    Integer num8 = new Integer(1);
                                    C2599Yz1 c2599Yz7 = C2599Yz1.W;
                                    num = (Integer) concurrentHashMap7.merge(str, num8, new C9666zz1(0));
                                    if (num == null) {
                                        num = new Integer(1);
                                    }
                                    iIntValue = num.intValue();
                                    if (iIntValue <= 5) {
                                        File file7 = AbstractC3806e6.a;
                                        if (enumC0323Dc1 != null) {
                                            str2 = enumC0323Dc1.O;
                                        } else {
                                            str2 = null;
                                        }
                                        AbstractC3806e6.c("PCFILE auto-retry " + AbstractC7055qD2.c(i) + " " + str2 + " n=" + iIntValue);
                                        if (i == 1) {
                                            c5434kA2.t(str);
                                        } else {
                                            c5434kA2.s(str);
                                        }
                                    }
                                }
                            } else {
                                if (iC != 1) {
                                    throw new C6288nN();
                                }
                                j = j2;
                                if (enumC0323Dc1 == enumC0323Dc0) {
                                    ConcurrentHashMap concurrentHashMap8 = c5434kA2.n;
                                    Integer num9 = new Integer(1);
                                    C2599Yz1 c2599Yz8 = C2599Yz1.W;
                                    num = (Integer) concurrentHashMap8.merge(str, num9, new C9666zz1(0));
                                    if (num == null) {
                                        num = new Integer(1);
                                    }
                                    iIntValue = num.intValue();
                                    if (iIntValue <= 5) {
                                        File file8 = AbstractC3806e6.a;
                                        if (enumC0323Dc1 != null) {
                                            str2 = enumC0323Dc1.O;
                                        } else {
                                            str2 = null;
                                        }
                                        AbstractC3806e6.c("PCFILE auto-retry " + AbstractC7055qD2.c(i) + " " + str2 + " n=" + iIntValue);
                                        if (i == 1) {
                                            c5434kA2.t(str);
                                        } else {
                                            c5434kA2.s(str);
                                        }
                                    }
                                }
                            }
                        }
                        jCurrentTimeMillis = j;
                        i5 = 2;
                    }
                } else if (z3) {
                    if (i == 1) {
                    }
                    if (i2 == 9) {
                        iC = AbstractC0094Ax.C(i);
                        enumC0323Dc0 = EnumC0323Dc0.S;
                        enumC0323Dc1 = ka1.j;
                        j2 = jCurrentTimeMillis;
                        long j7 = ka1.r;
                        if (iC == 0) {
                            j = j2;
                            if (AbstractC6552oM.B(B52.i(enumC0323Dc0, EnumC0323Dc0.j0, EnumC0323Dc0.h0), enumC0323Dc1)) {
                                ConcurrentHashMap concurrentHashMap9 = c5434kA2.n;
                                Integer num10 = new Integer(1);
                                C2599Yz1 c2599Yz9 = C2599Yz1.W;
                                num = (Integer) concurrentHashMap9.merge(str, num10, new C9666zz1(0));
                                if (num == null) {
                                    num = new Integer(1);
                                }
                                iIntValue = num.intValue();
                                if (iIntValue <= 5) {
                                    File file9 = AbstractC3806e6.a;
                                    if (enumC0323Dc1 != null) {
                                        str2 = enumC0323Dc1.O;
                                    } else {
                                        str2 = null;
                                    }
                                    AbstractC3806e6.c("PCFILE auto-retry " + AbstractC7055qD2.c(i) + " " + str2 + " n=" + iIntValue);
                                    if (i == 1) {
                                        c5434kA2.t(str);
                                    } else {
                                        c5434kA2.s(str);
                                    }
                                }
                            }
                        } else {
                            if (iC != 1) {
                                throw new C6288nN();
                            }
                            j = j2;
                            if (enumC0323Dc1 == enumC0323Dc0) {
                                ConcurrentHashMap concurrentHashMap10 = c5434kA2.n;
                                Integer num11 = new Integer(1);
                                C2599Yz1 c2599Yz10 = C2599Yz1.W;
                                num = (Integer) concurrentHashMap10.merge(str, num11, new C9666zz1(0));
                                if (num == null) {
                                    num = new Integer(1);
                                }
                                iIntValue = num.intValue();
                                if (iIntValue <= 5) {
                                    File file10 = AbstractC3806e6.a;
                                    if (enumC0323Dc1 != null) {
                                        str2 = enumC0323Dc1.O;
                                    } else {
                                        str2 = null;
                                    }
                                    AbstractC3806e6.c("PCFILE auto-retry " + AbstractC7055qD2.c(i) + " " + str2 + " n=" + iIntValue);
                                    if (i == 1) {
                                        c5434kA2.t(str);
                                    } else {
                                        c5434kA2.s(str);
                                    }
                                }
                            }
                        }
                    }
                    jCurrentTimeMillis = j;
                    i5 = 2;
                }
            }
            j = jCurrentTimeMillis;
            jCurrentTimeMillis = j;
            i5 = 2;
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0287  */
    /* JADX WARN: Code duplicated, block: B:104:0x028b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0292  */
    /* JADX WARN: Code duplicated, block: B:108:0x0296  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b7 A[PHI: r0 r1 r3 r5
  0x02b7: PHI (r0v52 zE2) = (r0v33 zE2), (r0v53 zE2) binds: [B:107:0x0294, B:115:0x02b4] A[DONT_GENERATE, DONT_INLINE]
  0x02b7: PHI (r1v22 java.lang.String) = (r1v13 java.lang.String), (r1v23 java.lang.String) binds: [B:107:0x0294, B:115:0x02b4] A[DONT_GENERATE, DONT_INLINE]
  0x02b7: PHI (r3v30 java.lang.String) = (r3v15 java.lang.String), (r3v34 java.lang.String) binds: [B:107:0x0294, B:115:0x02b4] A[DONT_GENERATE, DONT_INLINE]
  0x02b7: PHI (r5v6 kA1) = (r5v2 kA1), (r5v7 kA1) binds: [B:107:0x0294, B:115:0x02b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c6 A[PHI: r0 r1 r5
  0x02c6: PHI (r0v50 zE2) = (r0v33 zE2), (r0v51 zE2), (r0v51 zE2) binds: [B:105:0x0290, B:119:0x02bd, B:120:0x02bf] A[DONT_GENERATE, DONT_INLINE]
  0x02c6: PHI (r1v20 java.lang.String) = (r1v13 java.lang.String), (r1v21 java.lang.String), (r1v21 java.lang.String) binds: [B:105:0x0290, B:119:0x02bd, B:120:0x02bf] A[DONT_GENERATE, DONT_INLINE]
  0x02c6: PHI (r5v3 kA1) = (r5v2 kA1), (r5v5 kA1), (r5v5 kA1) binds: [B:105:0x0290, B:119:0x02bd, B:120:0x02bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:129:0x0305  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00de  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:41:0x0107  */
    /* JADX WARN: Code duplicated, block: B:43:0x010b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0114  */
    /* JADX WARN: Code duplicated, block: B:49:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0126  */
    /* JADX WARN: Code duplicated, block: B:53:0x0139  */
    /* JADX WARN: Code duplicated, block: B:55:0x0141  */
    /* JADX WARN: Code duplicated, block: B:58:0x0154  */
    /* JADX WARN: Code duplicated, block: B:60:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0177  */
    /* JADX WARN: Code duplicated, block: B:67:0x017f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0192  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x020a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0212  */
    /* JADX WARN: Code duplicated, block: B:91:0x023a  */
    /* JADX WARN: Code duplicated, block: B:95:0x024c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0267  */
    public static final Object e(C5434kA1 c5434kA1, String str, InterfaceC4174fU interfaceC4174fU) {
        C3828eA1 c3828eA1;
        KA1 ka1;
        C2683Zu1 c2683Zu1;
        C5434kA1 c5434kA2;
        String str2;
        KA1 ka2;
        C5498kQ1 c5498kQ1;
        InputStream inputStreamY;
        String str3;
        C0739Hc0 c0739Hc0;
        EnumC0323Dc0 enumC0323Dc0;
        C5891lt1 c5891lt1;
        C5498kQ1 c5498kQ2;
        String str4;
        C0739Hc0 c0739Hc1;
        EnumC0323Dc0 enumC0323Dc1;
        EnumC0323Dc0 enumC0323Dc2;
        EnumC0323Dc0 enumC0323Dc3;
        Object nu1;
        C0739Hc0 c0739Hc2;
        String str5;
        String str6;
        C5434kA1 c5434kA3;
        KA1 ka3;
        String str7;
        String str8;
        AbstractC9470zE2 abstractC9470zE2F;
        EnumC0323Dc0 enumC0323Dc4;
        C8666wE2 c8666wE2;
        String str9;
        Object objA;
        C4096fA1 c4096fA1;
        C5434kA1 c5434kA4;
        C4096fA1 c4096fA2;
        String str10;
        C5434kA1 c5434kA5;
        C5434kA1 c5434kA6;
        String str11;
        BY0 by0;
        String str12;
        KA1 ka4;
        C8666wE2 c8666wE3;
        EnumC0323Dc0 enumC0323Dc5;
        C5434kA1 c5434kA7 = c5434kA1;
        String str13 = str;
        c5434kA1.getClass();
        if (interfaceC4174fU instanceof C3828eA1) {
            c3828eA1 = (C3828eA1) interfaceC4174fU;
            int i = c3828eA1.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3828eA1.Y = i - Integer.MIN_VALUE;
            } else {
                c3828eA1 = new C3828eA1(c5434kA7, interfaceC4174fU);
            }
        } else {
            c3828eA1 = new C3828eA1(c5434kA7, interfaceC4174fU);
        }
        Object objA2 = c3828eA1.W;
        XU xu = XU.O;
        int i2 = c3828eA1.Y;
        EnumC0323Dc0 enumC0323Dc6 = EnumC0323Dc0.g0;
        UG2 ug2 = UG2.a;
        switch (i2) {
            case 0:
                Gg3.i(objA2);
                c3828eA1.R = c5434kA7;
                c3828eA1.S = str13;
                c3828eA1.Y = 1;
                objA2 = c5434kA7.A(str13, c3828eA1);
                if (objA2 == xu) {
                    return xu;
                }
                ka1 = (KA1) objA2;
                if (ka1 != null) {
                    c2683Zu1 = C2683Zu1.r0;
                    c3828eA1.R = c5434kA7;
                    c3828eA1.S = str13;
                    c3828eA1.T = ka1;
                    c3828eA1.Y = 2;
                    if (c5434kA7.h(str13, c2683Zu1, c3828eA1) == xu) {
                        return xu;
                    }
                    c5434kA2 = c5434kA7;
                    str2 = str13;
                    ka2 = ka1;
                    c5498kQ1 = new C5498kQ1();
                    inputStreamY = c5434kA2.y(ka2);
                    if (inputStreamY != null) {
                        try {
                            nu1 = Ka3.f(new C4900iA1(inputStreamY, c5498kQ1), new C1144Kz1(c5434kA2, str2, 2));
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        str3 = (String) nu1;
                    } else {
                        str3 = null;
                    }
                    if (c5434kA2.l.contains(str2)) {
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.Y = 3;
                        if (c5434kA2.p(str2, enumC0323Dc6, "", c3828eA1) == xu) {
                            return xu;
                        }
                    } else if (str3 == null) {
                        enumC0323Dc3 = EnumC0323Dc0.c0;
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.Y = 4;
                        if (c5434kA2.p(str2, enumC0323Dc3, "", c3828eA1) == xu) {
                            return xu;
                        }
                    } else if (c5498kQ1.O <= 0) {
                        enumC0323Dc2 = EnumC0323Dc0.d0;
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.Y = 5;
                        if (c5434kA2.p(str2, enumC0323Dc2, "", c3828eA1) == xu) {
                            return xu;
                        }
                    } else {
                        C5911ly1 c5911ly1U = c5434kA2.u();
                        c0739Hc0 = (C0739Hc0) c5911ly1U.O;
                        enumC0323Dc0 = (EnumC0323Dc0) c5911ly1U.P;
                        if (c0739Hc0 == null) {
                            if (enumC0323Dc0 == null) {
                                enumC0323Dc0 = EnumC0323Dc0.U;
                            }
                            c3828eA1.R = null;
                            c3828eA1.S = null;
                            c3828eA1.T = null;
                            c3828eA1.Y = 6;
                            if (c5434kA2.p(str2, enumC0323Dc0, "", c3828eA1) == xu) {
                                return xu;
                            }
                        } else if (c5498kQ1.O > c0739Hc0.a) {
                            enumC0323Dc1 = EnumC0323Dc0.V;
                            c3828eA1.R = null;
                            c3828eA1.S = null;
                            c3828eA1.T = null;
                            c3828eA1.Y = 7;
                            if (c5434kA2.p(str2, enumC0323Dc1, "", c3828eA1) == xu) {
                                return xu;
                            }
                        } else {
                            c5891lt1 = new C5891lt1(2, c5498kQ1, str3);
                            c3828eA1.R = c5434kA2;
                            c3828eA1.S = str2;
                            c3828eA1.T = c5498kQ1;
                            c3828eA1.U = str3;
                            c3828eA1.V = c0739Hc0;
                            c3828eA1.Y = 8;
                            if (c5434kA2.h(str2, c5891lt1, c3828eA1) == xu) {
                                return xu;
                            }
                            c5498kQ2 = c5498kQ1;
                            str4 = str3;
                            c0739Hc1 = c0739Hc0;
                            c3828eA1.R = c5434kA2;
                            c3828eA1.S = str2;
                            c3828eA1.T = c5498kQ2;
                            c3828eA1.U = str4;
                            c3828eA1.V = c0739Hc1;
                            c3828eA1.Y = 9;
                            objA2 = c5434kA2.A(str2, c3828eA1);
                            if (objA2 == xu) {
                                return xu;
                            }
                            c0739Hc2 = c0739Hc1;
                            str5 = str4;
                            str6 = str2;
                            c5434kA3 = c5434kA2;
                            ka3 = (KA1) objA2;
                            if (ka3 != null) {
                                C5166jA1 c5166jA1 = new C5166jA1(ka3, c5498kQ2, c5434kA3);
                                C5498kQ1 c5498kQ3 = new C5498kQ1();
                                C5970mA1 c5970mA1Q = c5434kA3.q();
                                str7 = ka3.g;
                                if (AbstractC8011tn2.o(str7)) {
                                    str8 = null;
                                } else {
                                    str8 = str7;
                                }
                                abstractC9470zE2F = c5970mA1Q.f(c5166jA1, str5, c0739Hc2, str8, new U7(c5498kQ3, c5434kA3, str6, 16), new C1144Kz1(c5434kA3, str6, 1), new C5891lt1(3, c5434kA3, str6));
                                if (abstractC9470zE2F instanceof C8934xE2) {
                                    if (c5434kA3.l.contains(str6)) {
                                        c5434kA3.q().a(((C8934xE2) abstractC9470zE2F).a);
                                        c4096fA2 = new C4096fA1(abstractC9470zE2F, 0);
                                        c3828eA1.R = c5434kA3;
                                        c3828eA1.S = str6;
                                        c3828eA1.T = null;
                                        c3828eA1.U = null;
                                        c3828eA1.V = null;
                                        c3828eA1.Y = 10;
                                        if (c5434kA3.h(str6, c4096fA2, c3828eA1) == xu) {
                                            return xu;
                                        }
                                        str10 = str6;
                                        c5434kA5 = c5434kA3;
                                        c3828eA1.R = null;
                                        c3828eA1.S = null;
                                        c3828eA1.Y = 11;
                                        if (c5434kA5.p(str10, enumC0323Dc6, "", c3828eA1) == xu) {
                                            return xu;
                                        }
                                    } else {
                                        c4096fA1 = new C4096fA1(abstractC9470zE2F, 1);
                                        c3828eA1.R = c5434kA3;
                                        c3828eA1.S = str6;
                                        c3828eA1.T = abstractC9470zE2F;
                                        c3828eA1.U = null;
                                        c3828eA1.V = null;
                                        c3828eA1.Y = 12;
                                        if (c5434kA3.h(str6, c4096fA1, c3828eA1) == xu) {
                                            return xu;
                                        }
                                        c5434kA4 = c5434kA3;
                                        File file = AbstractC3806e6.a;
                                        AbstractC7896tN0.l("PCFILE uploaded ", str6, " file=", ((C8934xE2) abstractC9470zE2F).a);
                                        c3828eA1.R = null;
                                        c3828eA1.S = null;
                                        c3828eA1.T = null;
                                        c3828eA1.Y = 13;
                                        if (c5434kA4.v(str6, c3828eA1) == xu) {
                                            return xu;
                                        }
                                    }
                                } else if (abstractC9470zE2F instanceof C8666wE2) {
                                    c8666wE2 = (C8666wE2) abstractC9470zE2F;
                                    if (c8666wE2.a != enumC0323Dc6) {
                                        c5434kA6 = c5434kA3;
                                        str11 = ((C8666wE2) abstractC9470zE2F).b;
                                        if (str11 != null) {
                                            by0 = new BY0(str11, 12);
                                            c3828eA1.R = c5434kA6;
                                            c3828eA1.S = str6;
                                            c3828eA1.T = abstractC9470zE2F;
                                            c3828eA1.U = null;
                                            c3828eA1.V = null;
                                            c3828eA1.Y = 15;
                                            if (c5434kA6.h(str6, by0, c3828eA1) == xu) {
                                                return xu;
                                            }
                                        }
                                    } else {
                                        str9 = c8666wE2.b;
                                        if (str9 == null) {
                                            c3828eA1.R = c5434kA3;
                                            c3828eA1.S = str6;
                                            c3828eA1.T = abstractC9470zE2F;
                                            c3828eA1.U = null;
                                            c3828eA1.V = null;
                                            c3828eA1.Y = 14;
                                            objA = c5434kA3.A(str6, c3828eA1);
                                            if (objA == xu) {
                                                return xu;
                                            }
                                            ka4 = (KA1) objA;
                                            if (ka4 != null) {
                                                str9 = ka4.g;
                                            } else {
                                                str9 = null;
                                            }
                                            str12 = str9 != null ? str9 : "";
                                        }
                                        if (!AbstractC8011tn2.o(str12)) {
                                            c5434kA3.q().a(str12);
                                        }
                                        c5434kA6 = c5434kA3;
                                        str11 = ((C8666wE2) abstractC9470zE2F).b;
                                        if (str11 != null) {
                                            by0 = new BY0(str11, 12);
                                            c3828eA1.R = c5434kA6;
                                            c3828eA1.S = str6;
                                            c3828eA1.T = abstractC9470zE2F;
                                            c3828eA1.U = null;
                                            c3828eA1.V = null;
                                            c3828eA1.Y = 15;
                                            if (c5434kA6.h(str6, by0, c3828eA1) == xu) {
                                                return xu;
                                            }
                                        }
                                    }
                                    c8666wE3 = (C8666wE2) abstractC9470zE2F;
                                    enumC0323Dc5 = c8666wE3.a;
                                    c3828eA1.R = null;
                                    c3828eA1.S = null;
                                    c3828eA1.T = null;
                                    c3828eA1.U = null;
                                    c3828eA1.V = null;
                                    c3828eA1.Y = 16;
                                    if (c5434kA6.p(str6, enumC0323Dc5, c8666wE3.c, c3828eA1) == xu) {
                                        return xu;
                                    }
                                } else {
                                    enumC0323Dc4 = EnumC0323Dc0.Y;
                                    c3828eA1.R = null;
                                    c3828eA1.S = null;
                                    c3828eA1.T = null;
                                    c3828eA1.U = null;
                                    c3828eA1.V = null;
                                    c3828eA1.Y = 17;
                                    if (c5434kA3.p(str6, enumC0323Dc4, "unexpected", c3828eA1) == xu) {
                                        return xu;
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return ug2;
            case 1:
                String str14 = c3828eA1.S;
                C5434kA1 c5434kA8 = c3828eA1.R;
                Gg3.i(objA2);
                str13 = str14;
                c5434kA7 = c5434kA8;
                ka1 = (KA1) objA2;
                if (ka1 != null) {
                    c2683Zu1 = C2683Zu1.r0;
                    c3828eA1.R = c5434kA7;
                    c3828eA1.S = str13;
                    c3828eA1.T = ka1;
                    c3828eA1.Y = 2;
                    if (c5434kA7.h(str13, c2683Zu1, c3828eA1) == xu) {
                        return xu;
                    }
                    c5434kA2 = c5434kA7;
                    str2 = str13;
                    ka2 = ka1;
                    c5498kQ1 = new C5498kQ1();
                    inputStreamY = c5434kA2.y(ka2);
                    if (inputStreamY != null) {
                        nu1 = Ka3.f(new C4900iA1(inputStreamY, c5498kQ1), new C1144Kz1(c5434kA2, str2, 2));
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        str3 = (String) nu1;
                    } else {
                        str3 = null;
                    }
                    if (c5434kA2.l.contains(str2)) {
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.Y = 3;
                        if (c5434kA2.p(str2, enumC0323Dc6, "", c3828eA1) == xu) {
                            return xu;
                        }
                    } else if (str3 == null) {
                        enumC0323Dc3 = EnumC0323Dc0.c0;
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.Y = 4;
                        if (c5434kA2.p(str2, enumC0323Dc3, "", c3828eA1) == xu) {
                            return xu;
                        }
                    } else if (c5498kQ1.O <= 0) {
                        enumC0323Dc2 = EnumC0323Dc0.d0;
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.Y = 5;
                        if (c5434kA2.p(str2, enumC0323Dc2, "", c3828eA1) == xu) {
                            return xu;
                        }
                    } else {
                        C5911ly1 c5911ly1U2 = c5434kA2.u();
                        c0739Hc0 = (C0739Hc0) c5911ly1U2.O;
                        enumC0323Dc0 = (EnumC0323Dc0) c5911ly1U2.P;
                        if (c0739Hc0 == null) {
                            if (enumC0323Dc0 == null) {
                                enumC0323Dc0 = EnumC0323Dc0.U;
                            }
                            c3828eA1.R = null;
                            c3828eA1.S = null;
                            c3828eA1.T = null;
                            c3828eA1.Y = 6;
                            if (c5434kA2.p(str2, enumC0323Dc0, "", c3828eA1) == xu) {
                                return xu;
                            }
                        } else if (c5498kQ1.O > c0739Hc0.a) {
                            enumC0323Dc1 = EnumC0323Dc0.V;
                            c3828eA1.R = null;
                            c3828eA1.S = null;
                            c3828eA1.T = null;
                            c3828eA1.Y = 7;
                            if (c5434kA2.p(str2, enumC0323Dc1, "", c3828eA1) == xu) {
                                return xu;
                            }
                        } else {
                            c5891lt1 = new C5891lt1(2, c5498kQ1, str3);
                            c3828eA1.R = c5434kA2;
                            c3828eA1.S = str2;
                            c3828eA1.T = c5498kQ1;
                            c3828eA1.U = str3;
                            c3828eA1.V = c0739Hc0;
                            c3828eA1.Y = 8;
                            if (c5434kA2.h(str2, c5891lt1, c3828eA1) == xu) {
                                return xu;
                            }
                            c5498kQ2 = c5498kQ1;
                            str4 = str3;
                            c0739Hc1 = c0739Hc0;
                            c3828eA1.R = c5434kA2;
                            c3828eA1.S = str2;
                            c3828eA1.T = c5498kQ2;
                            c3828eA1.U = str4;
                            c3828eA1.V = c0739Hc1;
                            c3828eA1.Y = 9;
                            objA2 = c5434kA2.A(str2, c3828eA1);
                            if (objA2 == xu) {
                                return xu;
                            }
                            c0739Hc2 = c0739Hc1;
                            str5 = str4;
                            str6 = str2;
                            c5434kA3 = c5434kA2;
                            ka3 = (KA1) objA2;
                            if (ka3 != null) {
                                C5166jA1 c5166jA2 = new C5166jA1(ka3, c5498kQ2, c5434kA3);
                                C5498kQ1 c5498kQ4 = new C5498kQ1();
                                C5970mA1 c5970mA1Q2 = c5434kA3.q();
                                str7 = ka3.g;
                                if (AbstractC8011tn2.o(str7)) {
                                    str8 = null;
                                } else {
                                    str8 = str7;
                                }
                                abstractC9470zE2F = c5970mA1Q2.f(c5166jA2, str5, c0739Hc2, str8, new U7(c5498kQ4, c5434kA3, str6, 16), new C1144Kz1(c5434kA3, str6, 1), new C5891lt1(3, c5434kA3, str6));
                                if (abstractC9470zE2F instanceof C8934xE2) {
                                    if (c5434kA3.l.contains(str6)) {
                                        c5434kA3.q().a(((C8934xE2) abstractC9470zE2F).a);
                                        c4096fA2 = new C4096fA1(abstractC9470zE2F, 0);
                                        c3828eA1.R = c5434kA3;
                                        c3828eA1.S = str6;
                                        c3828eA1.T = null;
                                        c3828eA1.U = null;
                                        c3828eA1.V = null;
                                        c3828eA1.Y = 10;
                                        if (c5434kA3.h(str6, c4096fA2, c3828eA1) == xu) {
                                            return xu;
                                        }
                                        str10 = str6;
                                        c5434kA5 = c5434kA3;
                                        c3828eA1.R = null;
                                        c3828eA1.S = null;
                                        c3828eA1.Y = 11;
                                        if (c5434kA5.p(str10, enumC0323Dc6, "", c3828eA1) == xu) {
                                            return xu;
                                        }
                                    } else {
                                        c4096fA1 = new C4096fA1(abstractC9470zE2F, 1);
                                        c3828eA1.R = c5434kA3;
                                        c3828eA1.S = str6;
                                        c3828eA1.T = abstractC9470zE2F;
                                        c3828eA1.U = null;
                                        c3828eA1.V = null;
                                        c3828eA1.Y = 12;
                                        if (c5434kA3.h(str6, c4096fA1, c3828eA1) == xu) {
                                            return xu;
                                        }
                                        c5434kA4 = c5434kA3;
                                        File file2 = AbstractC3806e6.a;
                                        AbstractC7896tN0.l("PCFILE uploaded ", str6, " file=", ((C8934xE2) abstractC9470zE2F).a);
                                        c3828eA1.R = null;
                                        c3828eA1.S = null;
                                        c3828eA1.T = null;
                                        c3828eA1.Y = 13;
                                        if (c5434kA4.v(str6, c3828eA1) == xu) {
                                            return xu;
                                        }
                                    }
                                } else if (abstractC9470zE2F instanceof C8666wE2) {
                                    c8666wE2 = (C8666wE2) abstractC9470zE2F;
                                    if (c8666wE2.a != enumC0323Dc6) {
                                        c5434kA6 = c5434kA3;
                                        str11 = ((C8666wE2) abstractC9470zE2F).b;
                                        if (str11 != null) {
                                            by0 = new BY0(str11, 12);
                                            c3828eA1.R = c5434kA6;
                                            c3828eA1.S = str6;
                                            c3828eA1.T = abstractC9470zE2F;
                                            c3828eA1.U = null;
                                            c3828eA1.V = null;
                                            c3828eA1.Y = 15;
                                            if (c5434kA6.h(str6, by0, c3828eA1) == xu) {
                                                return xu;
                                            }
                                        }
                                    } else {
                                        str9 = c8666wE2.b;
                                        if (str9 == null) {
                                            c3828eA1.R = c5434kA3;
                                            c3828eA1.S = str6;
                                            c3828eA1.T = abstractC9470zE2F;
                                            c3828eA1.U = null;
                                            c3828eA1.V = null;
                                            c3828eA1.Y = 14;
                                            objA = c5434kA3.A(str6, c3828eA1);
                                            if (objA == xu) {
                                                return xu;
                                            }
                                            ka4 = (KA1) objA;
                                            if (ka4 != null) {
                                                str9 = ka4.g;
                                            } else {
                                                str9 = null;
                                            }
                                            if (str9 != null) {
                                            }
                                        }
                                        if (!AbstractC8011tn2.o(str12)) {
                                            c5434kA3.q().a(str12);
                                        }
                                        c5434kA6 = c5434kA3;
                                        str11 = ((C8666wE2) abstractC9470zE2F).b;
                                        if (str11 != null) {
                                            by0 = new BY0(str11, 12);
                                            c3828eA1.R = c5434kA6;
                                            c3828eA1.S = str6;
                                            c3828eA1.T = abstractC9470zE2F;
                                            c3828eA1.U = null;
                                            c3828eA1.V = null;
                                            c3828eA1.Y = 15;
                                            if (c5434kA6.h(str6, by0, c3828eA1) == xu) {
                                                return xu;
                                            }
                                        }
                                    }
                                    c8666wE3 = (C8666wE2) abstractC9470zE2F;
                                    enumC0323Dc5 = c8666wE3.a;
                                    c3828eA1.R = null;
                                    c3828eA1.S = null;
                                    c3828eA1.T = null;
                                    c3828eA1.U = null;
                                    c3828eA1.V = null;
                                    c3828eA1.Y = 16;
                                    if (c5434kA6.p(str6, enumC0323Dc5, c8666wE3.c, c3828eA1) == xu) {
                                        return xu;
                                    }
                                } else {
                                    enumC0323Dc4 = EnumC0323Dc0.Y;
                                    c3828eA1.R = null;
                                    c3828eA1.S = null;
                                    c3828eA1.T = null;
                                    c3828eA1.U = null;
                                    c3828eA1.V = null;
                                    c3828eA1.Y = 17;
                                    if (c5434kA3.p(str6, enumC0323Dc4, "unexpected", c3828eA1) == xu) {
                                        return xu;
                                    }
                                }
                            }
                        }
                    }
                }
                return ug2;
            case 2:
                ka2 = (KA1) c3828eA1.T;
                String str15 = c3828eA1.S;
                C5434kA1 c5434kA9 = c3828eA1.R;
                Gg3.i(objA2);
                c5434kA2 = c5434kA9;
                str2 = str15;
                c5498kQ1 = new C5498kQ1();
                inputStreamY = c5434kA2.y(ka2);
                if (inputStreamY != null) {
                    nu1 = Ka3.f(new C4900iA1(inputStreamY, c5498kQ1), new C1144Kz1(c5434kA2, str2, 2));
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    str3 = (String) nu1;
                } else {
                    str3 = null;
                }
                if (c5434kA2.l.contains(str2)) {
                    c3828eA1.R = null;
                    c3828eA1.S = null;
                    c3828eA1.T = null;
                    c3828eA1.Y = 3;
                    if (c5434kA2.p(str2, enumC0323Dc6, "", c3828eA1) == xu) {
                        return xu;
                    }
                } else if (str3 == null) {
                    enumC0323Dc3 = EnumC0323Dc0.c0;
                    c3828eA1.R = null;
                    c3828eA1.S = null;
                    c3828eA1.T = null;
                    c3828eA1.Y = 4;
                    if (c5434kA2.p(str2, enumC0323Dc3, "", c3828eA1) == xu) {
                        return xu;
                    }
                } else if (c5498kQ1.O <= 0) {
                    enumC0323Dc2 = EnumC0323Dc0.d0;
                    c3828eA1.R = null;
                    c3828eA1.S = null;
                    c3828eA1.T = null;
                    c3828eA1.Y = 5;
                    if (c5434kA2.p(str2, enumC0323Dc2, "", c3828eA1) == xu) {
                        return xu;
                    }
                } else {
                    C5911ly1 c5911ly1U3 = c5434kA2.u();
                    c0739Hc0 = (C0739Hc0) c5911ly1U3.O;
                    enumC0323Dc0 = (EnumC0323Dc0) c5911ly1U3.P;
                    if (c0739Hc0 == null) {
                        if (enumC0323Dc0 == null) {
                            enumC0323Dc0 = EnumC0323Dc0.U;
                        }
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.Y = 6;
                        if (c5434kA2.p(str2, enumC0323Dc0, "", c3828eA1) == xu) {
                            return xu;
                        }
                    } else if (c5498kQ1.O > c0739Hc0.a) {
                        enumC0323Dc1 = EnumC0323Dc0.V;
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.Y = 7;
                        if (c5434kA2.p(str2, enumC0323Dc1, "", c3828eA1) == xu) {
                            return xu;
                        }
                    } else {
                        c5891lt1 = new C5891lt1(2, c5498kQ1, str3);
                        c3828eA1.R = c5434kA2;
                        c3828eA1.S = str2;
                        c3828eA1.T = c5498kQ1;
                        c3828eA1.U = str3;
                        c3828eA1.V = c0739Hc0;
                        c3828eA1.Y = 8;
                        if (c5434kA2.h(str2, c5891lt1, c3828eA1) == xu) {
                            return xu;
                        }
                        c5498kQ2 = c5498kQ1;
                        str4 = str3;
                        c0739Hc1 = c0739Hc0;
                        c3828eA1.R = c5434kA2;
                        c3828eA1.S = str2;
                        c3828eA1.T = c5498kQ2;
                        c3828eA1.U = str4;
                        c3828eA1.V = c0739Hc1;
                        c3828eA1.Y = 9;
                        objA2 = c5434kA2.A(str2, c3828eA1);
                        if (objA2 == xu) {
                            return xu;
                        }
                        c0739Hc2 = c0739Hc1;
                        str5 = str4;
                        str6 = str2;
                        c5434kA3 = c5434kA2;
                        ka3 = (KA1) objA2;
                        if (ka3 != null) {
                            C5166jA1 c5166jA3 = new C5166jA1(ka3, c5498kQ2, c5434kA3);
                            C5498kQ1 c5498kQ5 = new C5498kQ1();
                            C5970mA1 c5970mA1Q3 = c5434kA3.q();
                            str7 = ka3.g;
                            if (AbstractC8011tn2.o(str7)) {
                                str8 = null;
                            } else {
                                str8 = str7;
                            }
                            abstractC9470zE2F = c5970mA1Q3.f(c5166jA3, str5, c0739Hc2, str8, new U7(c5498kQ5, c5434kA3, str6, 16), new C1144Kz1(c5434kA3, str6, 1), new C5891lt1(3, c5434kA3, str6));
                            if (abstractC9470zE2F instanceof C8934xE2) {
                                if (c5434kA3.l.contains(str6)) {
                                    c5434kA3.q().a(((C8934xE2) abstractC9470zE2F).a);
                                    c4096fA2 = new C4096fA1(abstractC9470zE2F, 0);
                                    c3828eA1.R = c5434kA3;
                                    c3828eA1.S = str6;
                                    c3828eA1.T = null;
                                    c3828eA1.U = null;
                                    c3828eA1.V = null;
                                    c3828eA1.Y = 10;
                                    if (c5434kA3.h(str6, c4096fA2, c3828eA1) == xu) {
                                        return xu;
                                    }
                                    str10 = str6;
                                    c5434kA5 = c5434kA3;
                                    c3828eA1.R = null;
                                    c3828eA1.S = null;
                                    c3828eA1.Y = 11;
                                    if (c5434kA5.p(str10, enumC0323Dc6, "", c3828eA1) == xu) {
                                        return xu;
                                    }
                                } else {
                                    c4096fA1 = new C4096fA1(abstractC9470zE2F, 1);
                                    c3828eA1.R = c5434kA3;
                                    c3828eA1.S = str6;
                                    c3828eA1.T = abstractC9470zE2F;
                                    c3828eA1.U = null;
                                    c3828eA1.V = null;
                                    c3828eA1.Y = 12;
                                    if (c5434kA3.h(str6, c4096fA1, c3828eA1) == xu) {
                                        return xu;
                                    }
                                    c5434kA4 = c5434kA3;
                                    File file3 = AbstractC3806e6.a;
                                    AbstractC7896tN0.l("PCFILE uploaded ", str6, " file=", ((C8934xE2) abstractC9470zE2F).a);
                                    c3828eA1.R = null;
                                    c3828eA1.S = null;
                                    c3828eA1.T = null;
                                    c3828eA1.Y = 13;
                                    if (c5434kA4.v(str6, c3828eA1) == xu) {
                                        return xu;
                                    }
                                }
                            } else if (abstractC9470zE2F instanceof C8666wE2) {
                                c8666wE2 = (C8666wE2) abstractC9470zE2F;
                                if (c8666wE2.a != enumC0323Dc6) {
                                    c5434kA6 = c5434kA3;
                                    str11 = ((C8666wE2) abstractC9470zE2F).b;
                                    if (str11 != null) {
                                        by0 = new BY0(str11, 12);
                                        c3828eA1.R = c5434kA6;
                                        c3828eA1.S = str6;
                                        c3828eA1.T = abstractC9470zE2F;
                                        c3828eA1.U = null;
                                        c3828eA1.V = null;
                                        c3828eA1.Y = 15;
                                        if (c5434kA6.h(str6, by0, c3828eA1) == xu) {
                                            return xu;
                                        }
                                    }
                                } else {
                                    str9 = c8666wE2.b;
                                    if (str9 == null) {
                                        c3828eA1.R = c5434kA3;
                                        c3828eA1.S = str6;
                                        c3828eA1.T = abstractC9470zE2F;
                                        c3828eA1.U = null;
                                        c3828eA1.V = null;
                                        c3828eA1.Y = 14;
                                        objA = c5434kA3.A(str6, c3828eA1);
                                        if (objA == xu) {
                                            return xu;
                                        }
                                        ka4 = (KA1) objA;
                                        if (ka4 != null) {
                                            str9 = ka4.g;
                                        } else {
                                            str9 = null;
                                        }
                                        if (str9 != null) {
                                        }
                                    }
                                    if (!AbstractC8011tn2.o(str12)) {
                                        c5434kA3.q().a(str12);
                                    }
                                    c5434kA6 = c5434kA3;
                                    str11 = ((C8666wE2) abstractC9470zE2F).b;
                                    if (str11 != null) {
                                        by0 = new BY0(str11, 12);
                                        c3828eA1.R = c5434kA6;
                                        c3828eA1.S = str6;
                                        c3828eA1.T = abstractC9470zE2F;
                                        c3828eA1.U = null;
                                        c3828eA1.V = null;
                                        c3828eA1.Y = 15;
                                        if (c5434kA6.h(str6, by0, c3828eA1) == xu) {
                                            return xu;
                                        }
                                    }
                                }
                                c8666wE3 = (C8666wE2) abstractC9470zE2F;
                                enumC0323Dc5 = c8666wE3.a;
                                c3828eA1.R = null;
                                c3828eA1.S = null;
                                c3828eA1.T = null;
                                c3828eA1.U = null;
                                c3828eA1.V = null;
                                c3828eA1.Y = 16;
                                if (c5434kA6.p(str6, enumC0323Dc5, c8666wE3.c, c3828eA1) == xu) {
                                    return xu;
                                }
                            } else {
                                enumC0323Dc4 = EnumC0323Dc0.Y;
                                c3828eA1.R = null;
                                c3828eA1.S = null;
                                c3828eA1.T = null;
                                c3828eA1.U = null;
                                c3828eA1.V = null;
                                c3828eA1.Y = 17;
                                if (c5434kA3.p(str6, enumC0323Dc4, "unexpected", c3828eA1) == xu) {
                                    return xu;
                                }
                            }
                        }
                    }
                }
                return ug2;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            case TYPE_UINT32_VALUE:
            case 16:
            case TYPE_SINT32_VALUE:
                Gg3.i(objA2);
                return ug2;
            case 8:
                c0739Hc1 = c3828eA1.V;
                str4 = c3828eA1.U;
                c5498kQ2 = (C5498kQ1) c3828eA1.T;
                str2 = c3828eA1.S;
                c5434kA2 = c3828eA1.R;
                Gg3.i(objA2);
                c3828eA1.R = c5434kA2;
                c3828eA1.S = str2;
                c3828eA1.T = c5498kQ2;
                c3828eA1.U = str4;
                c3828eA1.V = c0739Hc1;
                c3828eA1.Y = 9;
                objA2 = c5434kA2.A(str2, c3828eA1);
                if (objA2 == xu) {
                    return xu;
                }
                c0739Hc2 = c0739Hc1;
                str5 = str4;
                str6 = str2;
                c5434kA3 = c5434kA2;
                ka3 = (KA1) objA2;
                if (ka3 != null) {
                    C5166jA1 c5166jA4 = new C5166jA1(ka3, c5498kQ2, c5434kA3);
                    C5498kQ1 c5498kQ6 = new C5498kQ1();
                    C5970mA1 c5970mA1Q4 = c5434kA3.q();
                    str7 = ka3.g;
                    if (AbstractC8011tn2.o(str7)) {
                        str8 = null;
                    } else {
                        str8 = str7;
                    }
                    abstractC9470zE2F = c5970mA1Q4.f(c5166jA4, str5, c0739Hc2, str8, new U7(c5498kQ6, c5434kA3, str6, 16), new C1144Kz1(c5434kA3, str6, 1), new C5891lt1(3, c5434kA3, str6));
                    if (abstractC9470zE2F instanceof C8934xE2) {
                        if (c5434kA3.l.contains(str6)) {
                            c5434kA3.q().a(((C8934xE2) abstractC9470zE2F).a);
                            c4096fA2 = new C4096fA1(abstractC9470zE2F, 0);
                            c3828eA1.R = c5434kA3;
                            c3828eA1.S = str6;
                            c3828eA1.T = null;
                            c3828eA1.U = null;
                            c3828eA1.V = null;
                            c3828eA1.Y = 10;
                            if (c5434kA3.h(str6, c4096fA2, c3828eA1) == xu) {
                                return xu;
                            }
                            str10 = str6;
                            c5434kA5 = c5434kA3;
                            c3828eA1.R = null;
                            c3828eA1.S = null;
                            c3828eA1.Y = 11;
                            if (c5434kA5.p(str10, enumC0323Dc6, "", c3828eA1) == xu) {
                                return xu;
                            }
                        } else {
                            c4096fA1 = new C4096fA1(abstractC9470zE2F, 1);
                            c3828eA1.R = c5434kA3;
                            c3828eA1.S = str6;
                            c3828eA1.T = abstractC9470zE2F;
                            c3828eA1.U = null;
                            c3828eA1.V = null;
                            c3828eA1.Y = 12;
                            if (c5434kA3.h(str6, c4096fA1, c3828eA1) == xu) {
                                return xu;
                            }
                            c5434kA4 = c5434kA3;
                            File file4 = AbstractC3806e6.a;
                            AbstractC7896tN0.l("PCFILE uploaded ", str6, " file=", ((C8934xE2) abstractC9470zE2F).a);
                            c3828eA1.R = null;
                            c3828eA1.S = null;
                            c3828eA1.T = null;
                            c3828eA1.Y = 13;
                            if (c5434kA4.v(str6, c3828eA1) == xu) {
                                return xu;
                            }
                        }
                    } else if (abstractC9470zE2F instanceof C8666wE2) {
                        c8666wE2 = (C8666wE2) abstractC9470zE2F;
                        if (c8666wE2.a != enumC0323Dc6) {
                            c5434kA6 = c5434kA3;
                            str11 = ((C8666wE2) abstractC9470zE2F).b;
                            if (str11 != null) {
                                by0 = new BY0(str11, 12);
                                c3828eA1.R = c5434kA6;
                                c3828eA1.S = str6;
                                c3828eA1.T = abstractC9470zE2F;
                                c3828eA1.U = null;
                                c3828eA1.V = null;
                                c3828eA1.Y = 15;
                                if (c5434kA6.h(str6, by0, c3828eA1) == xu) {
                                    return xu;
                                }
                            }
                        } else {
                            str9 = c8666wE2.b;
                            if (str9 == null) {
                                c3828eA1.R = c5434kA3;
                                c3828eA1.S = str6;
                                c3828eA1.T = abstractC9470zE2F;
                                c3828eA1.U = null;
                                c3828eA1.V = null;
                                c3828eA1.Y = 14;
                                objA = c5434kA3.A(str6, c3828eA1);
                                if (objA == xu) {
                                    return xu;
                                }
                                ka4 = (KA1) objA;
                                if (ka4 != null) {
                                    str9 = ka4.g;
                                } else {
                                    str9 = null;
                                }
                                if (str9 != null) {
                                }
                            }
                            if (!AbstractC8011tn2.o(str12)) {
                                c5434kA3.q().a(str12);
                            }
                            c5434kA6 = c5434kA3;
                            str11 = ((C8666wE2) abstractC9470zE2F).b;
                            if (str11 != null) {
                                by0 = new BY0(str11, 12);
                                c3828eA1.R = c5434kA6;
                                c3828eA1.S = str6;
                                c3828eA1.T = abstractC9470zE2F;
                                c3828eA1.U = null;
                                c3828eA1.V = null;
                                c3828eA1.Y = 15;
                                if (c5434kA6.h(str6, by0, c3828eA1) == xu) {
                                    return xu;
                                }
                            }
                        }
                        c8666wE3 = (C8666wE2) abstractC9470zE2F;
                        enumC0323Dc5 = c8666wE3.a;
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.U = null;
                        c3828eA1.V = null;
                        c3828eA1.Y = 16;
                        if (c5434kA6.p(str6, enumC0323Dc5, c8666wE3.c, c3828eA1) == xu) {
                            return xu;
                        }
                    } else {
                        enumC0323Dc4 = EnumC0323Dc0.Y;
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.U = null;
                        c3828eA1.V = null;
                        c3828eA1.Y = 17;
                        if (c5434kA3.p(str6, enumC0323Dc4, "unexpected", c3828eA1) == xu) {
                            return xu;
                        }
                    }
                }
                return ug2;
            case 9:
                c0739Hc1 = c3828eA1.V;
                str4 = c3828eA1.U;
                c5498kQ2 = (C5498kQ1) c3828eA1.T;
                str2 = c3828eA1.S;
                c5434kA2 = c3828eA1.R;
                Gg3.i(objA2);
                c0739Hc2 = c0739Hc1;
                str5 = str4;
                str6 = str2;
                c5434kA3 = c5434kA2;
                ka3 = (KA1) objA2;
                if (ka3 != null) {
                    C5166jA1 c5166jA5 = new C5166jA1(ka3, c5498kQ2, c5434kA3);
                    C5498kQ1 c5498kQ7 = new C5498kQ1();
                    C5970mA1 c5970mA1Q5 = c5434kA3.q();
                    str7 = ka3.g;
                    if (AbstractC8011tn2.o(str7)) {
                        str8 = null;
                    } else {
                        str8 = str7;
                    }
                    abstractC9470zE2F = c5970mA1Q5.f(c5166jA5, str5, c0739Hc2, str8, new U7(c5498kQ7, c5434kA3, str6, 16), new C1144Kz1(c5434kA3, str6, 1), new C5891lt1(3, c5434kA3, str6));
                    if (abstractC9470zE2F instanceof C8934xE2) {
                        if (c5434kA3.l.contains(str6)) {
                            c5434kA3.q().a(((C8934xE2) abstractC9470zE2F).a);
                            c4096fA2 = new C4096fA1(abstractC9470zE2F, 0);
                            c3828eA1.R = c5434kA3;
                            c3828eA1.S = str6;
                            c3828eA1.T = null;
                            c3828eA1.U = null;
                            c3828eA1.V = null;
                            c3828eA1.Y = 10;
                            if (c5434kA3.h(str6, c4096fA2, c3828eA1) == xu) {
                                return xu;
                            }
                            str10 = str6;
                            c5434kA5 = c5434kA3;
                            c3828eA1.R = null;
                            c3828eA1.S = null;
                            c3828eA1.Y = 11;
                            if (c5434kA5.p(str10, enumC0323Dc6, "", c3828eA1) == xu) {
                                return xu;
                            }
                        } else {
                            c4096fA1 = new C4096fA1(abstractC9470zE2F, 1);
                            c3828eA1.R = c5434kA3;
                            c3828eA1.S = str6;
                            c3828eA1.T = abstractC9470zE2F;
                            c3828eA1.U = null;
                            c3828eA1.V = null;
                            c3828eA1.Y = 12;
                            if (c5434kA3.h(str6, c4096fA1, c3828eA1) == xu) {
                                return xu;
                            }
                            c5434kA4 = c5434kA3;
                            File file5 = AbstractC3806e6.a;
                            AbstractC7896tN0.l("PCFILE uploaded ", str6, " file=", ((C8934xE2) abstractC9470zE2F).a);
                            c3828eA1.R = null;
                            c3828eA1.S = null;
                            c3828eA1.T = null;
                            c3828eA1.Y = 13;
                            if (c5434kA4.v(str6, c3828eA1) == xu) {
                                return xu;
                            }
                        }
                    } else if (abstractC9470zE2F instanceof C8666wE2) {
                        c8666wE2 = (C8666wE2) abstractC9470zE2F;
                        if (c8666wE2.a != enumC0323Dc6) {
                            c5434kA6 = c5434kA3;
                            str11 = ((C8666wE2) abstractC9470zE2F).b;
                            if (str11 != null) {
                                by0 = new BY0(str11, 12);
                                c3828eA1.R = c5434kA6;
                                c3828eA1.S = str6;
                                c3828eA1.T = abstractC9470zE2F;
                                c3828eA1.U = null;
                                c3828eA1.V = null;
                                c3828eA1.Y = 15;
                                if (c5434kA6.h(str6, by0, c3828eA1) == xu) {
                                    return xu;
                                }
                            }
                        } else {
                            str9 = c8666wE2.b;
                            if (str9 == null) {
                                c3828eA1.R = c5434kA3;
                                c3828eA1.S = str6;
                                c3828eA1.T = abstractC9470zE2F;
                                c3828eA1.U = null;
                                c3828eA1.V = null;
                                c3828eA1.Y = 14;
                                objA = c5434kA3.A(str6, c3828eA1);
                                if (objA == xu) {
                                    return xu;
                                }
                                ka4 = (KA1) objA;
                                if (ka4 != null) {
                                    str9 = ka4.g;
                                } else {
                                    str9 = null;
                                }
                                if (str9 != null) {
                                }
                            }
                            if (!AbstractC8011tn2.o(str12)) {
                                c5434kA3.q().a(str12);
                            }
                            c5434kA6 = c5434kA3;
                            str11 = ((C8666wE2) abstractC9470zE2F).b;
                            if (str11 != null) {
                                by0 = new BY0(str11, 12);
                                c3828eA1.R = c5434kA6;
                                c3828eA1.S = str6;
                                c3828eA1.T = abstractC9470zE2F;
                                c3828eA1.U = null;
                                c3828eA1.V = null;
                                c3828eA1.Y = 15;
                                if (c5434kA6.h(str6, by0, c3828eA1) == xu) {
                                    return xu;
                                }
                            }
                        }
                        c8666wE3 = (C8666wE2) abstractC9470zE2F;
                        enumC0323Dc5 = c8666wE3.a;
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.U = null;
                        c3828eA1.V = null;
                        c3828eA1.Y = 16;
                        if (c5434kA6.p(str6, enumC0323Dc5, c8666wE3.c, c3828eA1) == xu) {
                            return xu;
                        }
                    } else {
                        enumC0323Dc4 = EnumC0323Dc0.Y;
                        c3828eA1.R = null;
                        c3828eA1.S = null;
                        c3828eA1.T = null;
                        c3828eA1.U = null;
                        c3828eA1.V = null;
                        c3828eA1.Y = 17;
                        if (c5434kA3.p(str6, enumC0323Dc4, "unexpected", c3828eA1) == xu) {
                            return xu;
                        }
                    }
                }
                return ug2;
            case 10:
                str10 = c3828eA1.S;
                c5434kA5 = c3828eA1.R;
                Gg3.i(objA2);
                c3828eA1.R = null;
                c3828eA1.S = null;
                c3828eA1.Y = 11;
                if (c5434kA5.p(str10, enumC0323Dc6, "", c3828eA1) == xu) {
                    return xu;
                }
                return ug2;
            case 12:
                abstractC9470zE2F = (AbstractC9470zE2) c3828eA1.T;
                str6 = c3828eA1.S;
                c5434kA4 = c3828eA1.R;
                Gg3.i(objA2);
                File file6 = AbstractC3806e6.a;
                AbstractC7896tN0.l("PCFILE uploaded ", str6, " file=", ((C8934xE2) abstractC9470zE2F).a);
                c3828eA1.R = null;
                c3828eA1.S = null;
                c3828eA1.T = null;
                c3828eA1.Y = 13;
                if (c5434kA4.v(str6, c3828eA1) == xu) {
                    return xu;
                }
                return ug2;
            case TYPE_ENUM_VALUE:
                abstractC9470zE2F = (AbstractC9470zE2) c3828eA1.T;
                str6 = c3828eA1.S;
                c5434kA3 = c3828eA1.R;
                Gg3.i(objA2);
                objA = objA2;
                ka4 = (KA1) objA;
                if (ka4 != null) {
                    str9 = ka4.g;
                } else {
                    str9 = null;
                }
                if (str9 != null) {
                }
                if (!AbstractC8011tn2.o(str12)) {
                    c5434kA3.q().a(str12);
                }
                c5434kA6 = c5434kA3;
                str11 = ((C8666wE2) abstractC9470zE2F).b;
                if (str11 != null) {
                    by0 = new BY0(str11, 12);
                    c3828eA1.R = c5434kA6;
                    c3828eA1.S = str6;
                    c3828eA1.T = abstractC9470zE2F;
                    c3828eA1.U = null;
                    c3828eA1.V = null;
                    c3828eA1.Y = 15;
                    if (c5434kA6.h(str6, by0, c3828eA1) == xu) {
                        return xu;
                    }
                }
                c8666wE3 = (C8666wE2) abstractC9470zE2F;
                enumC0323Dc5 = c8666wE3.a;
                c3828eA1.R = null;
                c3828eA1.S = null;
                c3828eA1.T = null;
                c3828eA1.U = null;
                c3828eA1.V = null;
                c3828eA1.Y = 16;
                if (c5434kA6.p(str6, enumC0323Dc5, c8666wE3.c, c3828eA1) == xu) {
                    return xu;
                }
                return ug2;
            case TYPE_SFIXED32_VALUE:
                abstractC9470zE2F = (AbstractC9470zE2) c3828eA1.T;
                str6 = c3828eA1.S;
                c5434kA6 = c3828eA1.R;
                Gg3.i(objA2);
                c8666wE3 = (C8666wE2) abstractC9470zE2F;
                enumC0323Dc5 = c8666wE3.a;
                c3828eA1.R = null;
                c3828eA1.S = null;
                c3828eA1.T = null;
                c3828eA1.U = null;
                c3828eA1.V = null;
                c3828eA1.Y = 16;
                if (c5434kA6.p(str6, enumC0323Dc5, c8666wE3.c, c3828eA1) == xu) {
                    return xu;
                }
                return ug2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object A(String str, AbstractC4710hU abstractC4710hU) {
        return m(new C2237Vn(str, 10), abstractC4710hU);
    }

    public final void B(LA1 la1) throws JSONException {
        String str;
        boolean z = this.h;
        LinkedHashMap linkedHashMap = la1.a;
        boolean zIsEmpty = AbstractC6552oM.q0(linkedHashMap.values()).isEmpty();
        if (z && zIsEmpty) {
            return;
        }
        File file = this.d;
        JSONArray jSONArray = new JSONArray();
        for (KA1 ka1 : linkedHashMap.values()) {
            JSONObject jSONObjectPut = new JSONObject().put("id", ka1.a).put("dir", AbstractC7055qD2.c(ka1.b)).put("name", ka1.c).put("size", ka1.d).put("mime", ka1.e).put("sha", ka1.f).put("file_id", ka1.g).put("stage", AbstractC7055qD2.d(ka1.h)).put("done", ka1.i);
            EnumC0323Dc0 enumC0323Dc0 = ka1.j;
            if (enumC0323Dc0 == null || (str = enumC0323Dc0.O) == null) {
                str = "";
            }
            jSONArray.put(jSONObjectPut.put("failure", str).put("detail", ka1.k).put("saved_as", ka1.l).put("where", ka1.m).put("open_uri", ka1.n).put("note", ka1.o).put("source", ka1.p).put("from", ka1.q).put("started", ka1.r).put("updated", ka1.s).put("told", ka1.t).put("acked", ka1.u).put("hidden", ka1.v).put("force", ka1.w));
        }
        if (Bb3.o(file, new JSONObject().put("v", 1).put("rows", jSONArray).toString())) {
            this.h = false;
        } else {
            AbstractC3806e6.c("PCFILE store write failed");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(C0104Az1 c0104Az1, String str, InterfaceC4174fU interfaceC4174fU) {
        C2758aA1 c2758aA1;
        C5434kA1 c5434kA1;
        C0104Az1 c0104Az2;
        String str2;
        if (interfaceC4174fU instanceof C2758aA1) {
            c2758aA1 = (C2758aA1) interfaceC4174fU;
            int i = c2758aA1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2758aA1.W = i - Integer.MIN_VALUE;
            } else {
                c2758aA1 = new C2758aA1(this, interfaceC4174fU);
            }
        } else {
            c2758aA1 = new C2758aA1(this, interfaceC4174fU);
        }
        Object obj = c2758aA1.U;
        XU xu = XU.O;
        int i2 = c2758aA1.W;
        if (i2 == 0) {
            Gg3.i(obj);
            String strConcat = "out-".concat(AbstractC5868ln2.p0(12, AbstractC8011tn2.r(UUID.randomUUID().toString(), "-", "", false)));
            U7 u7 = new U7(c0104Az1, str, strConcat, 15);
            c2758aA1.R = this;
            c2758aA1.S = c0104Az1;
            c2758aA1.T = strConcat;
            c2758aA1.W = 1;
            if (m(u7, c2758aA1) == xu) {
                return xu;
            }
            c5434kA1 = this;
            c0104Az2 = c0104Az1;
            str2 = strConcat;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c2758aA1.T;
            c0104Az2 = c2758aA1.S;
            c5434kA1 = c2758aA1.R;
            Gg3.i(obj);
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("PCFILE send start " + str2 + " size=" + c0104Az2.d);
        c5434kA1.t(str2);
        return str2;
    }

    public final void E() {
        if (this.q.compareAndSet(false, true)) {
            C3026bA1 c3026bA1 = new C3026bA1(this, null);
            C3639dU c3639dU = this.b;
            AbstractC5030if3.f(c3639dU, null, 0, c3026bA1, 3);
            AbstractC5030if3.f(c3639dU, null, 0, new C3293cA1(this, null), 3);
        }
    }

    public final void F(KA1 ka1) {
        Context context = this.a;
        int i = ka1.h;
        String str = ka1.a;
        String str2 = ka1.c;
        if (i != 8) {
            String strJ = C7191qj1.J(100, AbstractC8011tn2.o(str2) ? "file" : str2);
            EnumC0323Dc0 enumC0323Dc0 = ka1.j;
            Ra3.d(context, AbstractC1258Mc0.j("PC ne ek file bheji (", strJ, ") par phone pe nahi aa payi: ", Ta3.b(enumC0323Dc0)), AbstractC8765wc3.h(context, R.string.system_pcwork_file_in_failed, new Object[0]), AbstractC8765wc3.h(context, R.string.system_pcwork_file_reason, str2, n(enumC0323Dc0)), AbstractC1329Mu.h("file-", str));
            return;
        }
        String str3 = ka1.o;
        String strE = AbstractC8011tn2.o(str3) ^ true ? AbstractC6079mb1.e(" PC ka note: ", C7191qj1.J(200, str3), ".") : "";
        String str4 = ka1.l;
        String str5 = AbstractC8011tn2.o(str4) ? str2 : str4;
        String strJ2 = C7191qj1.J(100, AbstractC8011tn2.o(str5) ? "file" : str5);
        long j = ka1.d;
        String strF = j >= 1048576 ? String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1)) : AbstractC1329Mu.f(Math.max(1L, j / ((long) 1024)), " KB");
        String str6 = ka1.m;
        String str7 = AbstractC8011tn2.o(str6) ? "Download/Maya PC" : str6;
        StringBuilder sbN = AbstractC0094Ax.n("PC se ek file aayi aur check ho gayi: ", strJ2, " (", strF, "). Phone me yahan rakhi hai: ");
        sbN.append((Object) str7);
        sbN.append(".");
        sbN.append(strE);
        String string = sbN.toString();
        String strH = AbstractC8765wc3.h(context, R.string.system_pcwork_file_in, new Object[0]);
        if (!AbstractC8011tn2.o(str4)) {
            str2 = str4;
        }
        String strN0 = AbstractC5868ln2.n0(str6, '/', str6);
        if (!AbstractC8011tn2.o(strN0)) {
            str6 = strN0;
        }
        Ra3.d(context, string, strH, AbstractC8765wc3.h(context, R.string.system_pcwork_file_in_body, str2, str6), AbstractC1329Mu.h("file-", str));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0092  */
    public final void G(KA1 ka1) {
        String strH;
        Context context = this.a;
        int i = ka1.h;
        String str = ka1.a;
        String str2 = ka1.c;
        if (i != 5) {
            EnumC0323Dc0 enumC0323Dc0 = EnumC0323Dc0.i0;
            EnumC0323Dc0 enumC0323Dc1 = ka1.j;
            if (enumC0323Dc1 == enumC0323Dc0) {
                String str3 = ka1.k;
                if (!AbstractC8011tn2.o(str3)) {
                    strH = AbstractC1329Mu.h(" PC ne kaha: ", C7191qj1.J(200, str3));
                } else {
                    strH = "";
                }
            } else {
                strH = "";
            }
            Ra3.d(context, AbstractC7055qD2.k(C7191qj1.J(100, AbstractC8011tn2.o(str2) ? "file" : str2), " PC tak nahi ja payi: ", Ta3.b(enumC0323Dc1), strH), AbstractC8765wc3.h(context, R.string.system_pcwork_file_out_failed, new Object[0]), AbstractC8765wc3.h(context, R.string.system_pcwork_file_reason, str2, n(enumC0323Dc1)), AbstractC1329Mu.h("file-", str));
            return;
        }
        String strJ = C7191qj1.J(100, AbstractC8011tn2.o(str2) ? "file" : str2);
        String str4 = ka1.m;
        boolean z = !AbstractC8011tn2.o(str4);
        String str5 = ka1.l;
        String strE = ".";
        if (z) {
            strE = AbstractC6079mb1.e(". PC pe yahan rakhi hai: ", C7191qj1.J(300, str4), ".");
        } else if (!AbstractC8011tn2.o(str5)) {
            strE = AbstractC6079mb1.e(" (PC pe naam: ", C7191qj1.J(100, AbstractC8011tn2.o(str5) ? "file" : str5), ", Downloads/Maya Phone folder me).");
        }
        String strG = NK.g(strJ, " PC pe pahunch gayi", strE);
        String strH2 = AbstractC8765wc3.h(context, R.string.system_pcwork_file_out_done, new Object[0]);
        if (!AbstractC8011tn2.o(str5)) {
            str2 = str5;
        }
        Ra3.d(context, strG, strH2, str2, AbstractC1329Mu.h("file-", str));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, long j, InterfaceC4174fU interfaceC4174fU) {
        C0520Ez1 c0520Ez1;
        C5434kA1 c5434kA1;
        if (interfaceC4174fU instanceof C0520Ez1) {
            c0520Ez1 = (C0520Ez1) interfaceC4174fU;
            int i = c0520Ez1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0520Ez1.V = i - Integer.MIN_VALUE;
            } else {
                c0520Ez1 = new C0520Ez1(this, interfaceC4174fU);
            }
        } else {
            c0520Ez1 = new C0520Ez1(this, interfaceC4174fU);
        }
        Object objM = c0520Ez1.T;
        XU xu = XU.O;
        int i2 = c0520Ez1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c0520Ez1.S;
                c5434kA1 = c0520Ez1.R;
                Gg3.i(objM);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objM);
            }
        }
        Gg3.i(objM);
        this.m.add(str);
        C0728Gz1 c0728Gz1 = new C0728Gz1(this, str, null);
        c0520Ez1.R = this;
        c0520Ez1.S = str;
        c0520Ez1.V = 1;
        if (AbstractC6885pb3.q(j, c0728Gz1, c0520Ez1) == xu) {
            return xu;
        }
        c5434kA1 = this;
        S8 s8 = new S8(27, c5434kA1, str);
        c0520Ez1.R = null;
        c0520Ez1.S = null;
        c0520Ez1.V = 2;
        objM = c5434kA1.m(s8, c0520Ez1);
        return objM == xu ? xu : objM;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object g(String str, InterfaceC4174fU interfaceC4174fU) {
        C0832Hz1 c0832Hz1;
        C5434kA1 c5434kA1;
        String str2 = str;
        if (interfaceC4174fU instanceof C0832Hz1) {
            c0832Hz1 = (C0832Hz1) interfaceC4174fU;
            int i = c0832Hz1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0832Hz1.V = i - Integer.MIN_VALUE;
            } else {
                c0832Hz1 = new C0832Hz1(this, interfaceC4174fU);
            }
        } else {
            c0832Hz1 = new C0832Hz1(this, interfaceC4174fU);
        }
        Object objA = c0832Hz1.T;
        XU xu = XU.O;
        int i2 = c0832Hz1.V;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(objA);
            c0832Hz1.R = this;
            c0832Hz1.S = str2;
            c0832Hz1.V = 1;
            objA = A(str2, c0832Hz1);
            if (objA == xu) {
                return xu;
            }
            c5434kA1 = this;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    Gg3.i(objA);
                }
                if (i2 == 3) {
                    Gg3.i(objA);
                }
                if (i2 == 4) {
                    Gg3.i(objA);
                }
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
                return ug2;
            }
            str2 = c0832Hz1.S;
            c5434kA1 = c0832Hz1.R;
            Gg3.i(objA);
        }
        KA1 ka1 = (KA1) objA;
        if (ka1 == null) {
            return ug2;
        }
        c5434kA1.l.add(str2);
        if (c5434kA1.k.containsKey(str2)) {
            return ug2;
        }
        EnumC0323Dc0 enumC0323Dc0 = EnumC0323Dc0.g0;
        int i3 = ka1.h;
        int i4 = ka1.b;
        if (i4 == 1 && (i3 == 3 || i3 == 4)) {
            String str3 = ka1.g;
            if (true ^ AbstractC8011tn2.o(str3)) {
                c5434kA1.q().a(str3);
            }
            c0832Hz1.R = null;
            c0832Hz1.S = null;
            c0832Hz1.V = 2;
            return c5434kA1.p(str2, enumC0323Dc0, "", c0832Hz1) == xu ? xu : ug2;
        }
        if (i4 == 2 && i3 == 6) {
            c0832Hz1.R = null;
            c0832Hz1.S = null;
            c0832Hz1.V = 3;
            return c5434kA1.o(str2, enumC0323Dc0, "", c0832Hz1) == xu ? xu : ug2;
        }
        if (AbstractC7055qD2.b(i3)) {
            c0832Hz1.R = null;
            c0832Hz1.S = null;
            if (i4 == 1) {
                c0832Hz1.V = 4;
                return c5434kA1.p(str2, enumC0323Dc0, "", c0832Hz1) == xu ? xu : ug2;
            }
            c0832Hz1.V = 5;
            if (c5434kA1.o(str2, enumC0323Dc0, "", c0832Hz1) == xu) {
                return xu;
            }
        }
        return ug2;
    }

    public final Object h(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        Object objM = m(new S8(28, str, interfaceC0139Bi0), interfaceC4174fU);
        return objM == XU.O ? objM : UG2.a;
    }

    public final void i(KA1 ka1) {
        Object nu1;
        int i = ka1.b;
        String str = ka1.p;
        if (i != 1) {
            return;
        }
        try {
            nu1 = Uri.parse(str).getPath();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str2 = (String) nu1;
        if (str2 != null && AbstractC2894ag3.b(Uri.parse(str).getScheme(), "file") && AbstractC8011tn2.u(str2, this.f.getAbsolutePath(), false)) {
            try {
                new File(str2).delete();
                File parentFile = new File(str2).getParentFile();
                if (parentFile != null) {
                    File[] fileArrListFiles = parentFile.listFiles();
                    File file = (fileArrListFiles == null || fileArrListFiles.length == 0) ? parentFile : null;
                    if (file != null) {
                        file.delete();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean j() {
        Object nu1;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getSystemService("connectivity");
            nu1 = Boolean.valueOf(connectivityManager.isActiveNetworkMetered() && connectivityManager.getRestrictBackgroundStatus() == 3);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public final C0104Az1 k(Uri uri) {
        Object nu1;
        long length;
        String string;
        try {
            boolean zB = AbstractC2894ag3.b(uri.getScheme(), "file");
            Context context = this.a;
            if (zB) {
                String path = uri.getPath();
                if (path == null) {
                    return null;
                }
                File file = new File(path);
                if (!file.isFile()) {
                    return null;
                }
                string = file.getName();
                length = file.length();
            } else {
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name", "_size"}, null, null, null);
                length = -1;
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(0);
                            if (string == null) {
                                string = "";
                            }
                            if (!cursorQuery.isNull(1)) {
                                length = cursorQuery.getLong(1);
                            }
                        } else {
                            string = "";
                        }
                        AbstractC8254uh3.a(cursorQuery, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(cursorQuery, th);
                            throw th2;
                        }
                    }
                } else {
                    string = "";
                }
            }
            long j = length;
            String type = AbstractC2894ag3.b(uri.getScheme(), "file") ? null : context.getContentResolver().getType(uri);
            if (type == null && (type = MimeTypeMap.getSingleton().getMimeTypeFromExtension(AbstractC5868ln2.j0(string, '.', "").toLowerCase(Locale.ROOT))) == null) {
                type = "application/octet-stream";
            }
            nu1 = new C0104Az1(uri.toString(), j, AbstractC8011tn2.o(string) ? "file" : string, type);
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        return (C0104Az1) (nu1 instanceof NU1 ? null : nu1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(String str, InterfaceC4174fU interfaceC4174fU) {
        C1247Lz1 c1247Lz1;
        C5434kA1 c5434kA1;
        if (interfaceC4174fU instanceof C1247Lz1) {
            c1247Lz1 = (C1247Lz1) interfaceC4174fU;
            int i = c1247Lz1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1247Lz1.V = i - Integer.MIN_VALUE;
            } else {
                c1247Lz1 = new C1247Lz1(this, interfaceC4174fU);
            }
        } else {
            c1247Lz1 = new C1247Lz1(this, interfaceC4174fU);
        }
        Object obj = c1247Lz1.T;
        XU xu = XU.O;
        int i2 = c1247Lz1.V;
        if (i2 == 0) {
            Gg3.i(obj);
            C2683Zu1 c2683Zu1 = C2683Zu1.j0;
            c1247Lz1.R = this;
            c1247Lz1.S = str;
            c1247Lz1.V = 1;
            if (h(str, c2683Zu1, c1247Lz1) == xu) {
                return xu;
            }
            c5434kA1 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c1247Lz1.S;
            c5434kA1 = c1247Lz1.R;
            Gg3.i(obj);
        }
        c5434kA1.s(str);
        return UG2.a;
    }

    public final Object m(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C1351Mz1(this, interfaceC0555Fi0, null), interfaceC4174fU);
    }

    public final String n(EnumC0323Dc0 enumC0323Dc0) {
        int i;
        switch (enumC0323Dc0 == null ? -1 : AbstractC0416Dz1.a[enumC0323Dc0.ordinal()]) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                i = R.string.toolsui_pcwork_why_unknown;
                break;
            case 0:
            default:
                throw new C6288nN();
            case 1:
                i = R.string.toolsui_pcwork_why_not_linked;
                break;
            case 2:
                i = R.string.toolsui_pcwork_why_auth;
                break;
            case 3:
                i = R.string.toolsui_pcwork_why_network;
                break;
            case 4:
                i = R.string.toolsui_pcwork_why_not_deployed;
                break;
            case 5:
                i = R.string.toolsui_pcwork_why_no_limits;
                break;
            case 6:
                i = R.string.toolsui_pcwork_why_too_big;
                break;
            case 7:
                i = R.string.toolsui_pcwork_why_account_full;
                break;
            case 8:
                i = R.string.toolsui_pcwork_why_server_full;
                break;
            case 9:
                i = R.string.toolsui_pcwork_why_refused;
                break;
            case 10:
                i = R.string.toolsui_pcwork_why_hash;
                break;
            case 11:
                i = R.string.toolsui_pcwork_why_gone;
                break;
            case 12:
                i = R.string.toolsui_pcwork_why_bad_offer;
                break;
            case TYPE_UINT32_VALUE:
                i = R.string.toolsui_pcwork_why_unreadable;
                break;
            case TYPE_ENUM_VALUE:
                i = R.string.toolsui_pcwork_why_empty;
                break;
            case TYPE_SFIXED32_VALUE:
                i = R.string.toolsui_pcwork_why_no_space;
                break;
            case 16:
                i = R.string.toolsui_pcwork_why_save_failed;
                break;
            case TYPE_SINT32_VALUE:
                i = R.string.toolsui_pcwork_why_cancelled;
                break;
            case TYPE_SINT64_VALUE:
                i = R.string.toolsui_pcwork_why_relay;
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                i = R.string.toolsui_pcwork_why_pc_refused;
                break;
            case 20:
                i = R.string.toolsui_pcwork_why_interrupted;
                break;
            case 21:
                i = R.string.toolsui_pcwork_why_taken_elsewhere;
                break;
        }
        return AbstractC8765wc3.h(this.a, i, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:39:0x0112 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0113  */
    /* JADX WARN: Code duplicated, block: B:43:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object o(String str, EnumC0323Dc0 enumC0323Dc0, String str2, InterfaceC4174fU interfaceC4174fU) {
        C1455Nz1 c1455Nz1;
        C5434kA1 c5434kA1;
        String str3;
        KA1 ka1;
        Object obj;
        C5434kA1 c5434kA2;
        KA1 ka2;
        String strB;
        String str4;
        C2683Zu1 c2683Zu1;
        KA1 ka3;
        String str5 = str;
        EnumC0323Dc0 enumC0323Dc1 = enumC0323Dc0;
        String str6 = str2;
        if (interfaceC4174fU instanceof C1455Nz1) {
            c1455Nz1 = (C1455Nz1) interfaceC4174fU;
            int i = c1455Nz1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1455Nz1.X = i - Integer.MIN_VALUE;
            } else {
                c1455Nz1 = new C1455Nz1(this, interfaceC4174fU);
            }
        } else {
            c1455Nz1 = new C1455Nz1(this, interfaceC4174fU);
        }
        Object objA = c1455Nz1.V;
        XU xu = XU.O;
        int i2 = c1455Nz1.X;
        EnumC0323Dc0 enumC0323Dc2 = EnumC0323Dc0.g0;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                String str7 = (String) c1455Nz1.U;
                enumC0323Dc1 = (EnumC0323Dc0) c1455Nz1.T;
                String str8 = (String) c1455Nz1.S;
                c5434kA1 = c1455Nz1.R;
                Gg3.i(objA);
                str6 = str7;
                str5 = str8;
            } else {
                if (i2 == 2) {
                    ka1 = (KA1) c1455Nz1.U;
                    enumC0323Dc1 = (EnumC0323Dc0) c1455Nz1.T;
                    String str9 = (String) c1455Nz1.S;
                    C5434kA1 c5434kA3 = c1455Nz1.R;
                    Gg3.i(objA);
                    str3 = str9;
                    c5434kA2 = c5434kA3;
                    obj = objA;
                    ka2 = (KA1) obj;
                    if (enumC0323Dc1 != EnumC0323Dc0.S) {
                        if (enumC0323Dc1 == enumC0323Dc2) {
                            strB = "Phone pe cancel kar diya.";
                        } else {
                            strB = Ta3.b(enumC0323Dc1);
                        }
                        str4 = strB;
                        if (D(c5434kA2, ka1.q, ka1.g, false, null, str4, null, 40)) {
                            c2683Zu1 = C2683Zu1.k0;
                            c1455Nz1.R = c5434kA2;
                            c1455Nz1.S = enumC0323Dc1;
                            c1455Nz1.T = ka2;
                            c1455Nz1.U = null;
                            c1455Nz1.X = 3;
                            if (c5434kA2.h(str3, c2683Zu1, c1455Nz1) == xu) {
                                return xu;
                            }
                            ka3 = ka2;
                        }
                    }
                    if (enumC0323Dc1 != enumC0323Dc2 && ka2 != null) {
                        c5434kA2.F(ka2);
                    }
                    return ug2;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ka3 = (KA1) c1455Nz1.T;
                enumC0323Dc1 = (EnumC0323Dc0) c1455Nz1.S;
                c5434kA2 = c1455Nz1.R;
                Gg3.i(objA);
            }
            ka2 = ka3;
            if (enumC0323Dc1 != enumC0323Dc2) {
                c5434kA2.F(ka2);
            }
            return ug2;
        }
        Gg3.i(objA);
        File file = AbstractC3806e6.a;
        StringBuilder sbN = AbstractC0094Ax.n("PCFILE receive failed ", AbstractC5868ln2.p0(8, str5), " ", enumC0323Dc1.O, " ");
        sbN.append(str6);
        AbstractC3806e6.c(AbstractC5868ln2.s0(sbN.toString()).toString());
        c1455Nz1.R = this;
        c1455Nz1.S = str5;
        c1455Nz1.T = enumC0323Dc1;
        c1455Nz1.U = str6;
        c1455Nz1.X = 1;
        objA = A(str5, c1455Nz1);
        if (objA == xu) {
            return xu;
        }
        c5434kA1 = this;
        KA1 ka4 = (KA1) objA;
        if (ka4 == null) {
            return ug2;
        }
        C1663Pz1 c1663Pz1 = new C1663Pz1(str5, enumC0323Dc1, c5434kA1, str6);
        c1455Nz1.R = c5434kA1;
        c1455Nz1.S = str5;
        c1455Nz1.T = enumC0323Dc1;
        c1455Nz1.U = ka4;
        c1455Nz1.X = 2;
        Object objM = c5434kA1.m(c1663Pz1, c1455Nz1);
        if (objM == xu) {
            return xu;
        }
        str3 = str5;
        ka1 = ka4;
        C5434kA1 c5434kA4 = c5434kA1;
        obj = objM;
        c5434kA2 = c5434kA4;
        ka2 = (KA1) obj;
        if (enumC0323Dc1 != EnumC0323Dc0.S) {
            if (enumC0323Dc1 == enumC0323Dc2) {
                strB = "Phone pe cancel kar diya.";
            } else {
                strB = Ta3.b(enumC0323Dc1);
            }
            str4 = strB;
            if (D(c5434kA2, ka1.q, ka1.g, false, null, str4, null, 40)) {
                c2683Zu1 = C2683Zu1.k0;
                c1455Nz1.R = c5434kA2;
                c1455Nz1.S = enumC0323Dc1;
                c1455Nz1.T = ka2;
                c1455Nz1.U = null;
                c1455Nz1.X = 3;
                if (c5434kA2.h(str3, c2683Zu1, c1455Nz1) == xu) {
                    return xu;
                }
                ka3 = ka2;
                ka2 = ka3;
            }
        }
        if (enumC0323Dc1 != enumC0323Dc2) {
            c5434kA2.F(ka2);
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(String str, EnumC0323Dc0 enumC0323Dc0, String str2, InterfaceC4174fU interfaceC4174fU) {
        C1767Qz1 c1767Qz1;
        C5434kA1 c5434kA1;
        if (interfaceC4174fU instanceof C1767Qz1) {
            c1767Qz1 = (C1767Qz1) interfaceC4174fU;
            int i = c1767Qz1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1767Qz1.U = i - Integer.MIN_VALUE;
            } else {
                c1767Qz1 = new C1767Qz1(this, interfaceC4174fU);
            }
        } else {
            c1767Qz1 = new C1767Qz1(this, interfaceC4174fU);
        }
        Object objM = c1767Qz1.S;
        XU xu = XU.O;
        int i2 = c1767Qz1.U;
        if (i2 == 0) {
            Gg3.i(objM);
            File file = AbstractC3806e6.a;
            StringBuilder sbN = AbstractC0094Ax.n("PCFILE send failed ", str, " ", enumC0323Dc0.O, " ");
            sbN.append(str2);
            AbstractC3806e6.c(AbstractC5868ln2.s0(sbN.toString()).toString());
            C1663Pz1 c1663Pz1 = new C1663Pz1(str, this, enumC0323Dc0, str2);
            c1767Qz1.R = this;
            c1767Qz1.U = 1;
            objM = m(c1663Pz1, c1767Qz1);
            if (objM == xu) {
                return xu;
            }
            c5434kA1 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5434kA1 = c1767Qz1.R;
            Gg3.i(objM);
        }
        KA1 ka1 = (KA1) objM;
        if (ka1 != null) {
            c5434kA1.G(ka1);
        }
        return UG2.a;
    }

    public final C5970mA1 q() {
        return (C5970mA1) this.r.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(String str, InterfaceC4174fU interfaceC4174fU) {
        C1871Rz1 c1871Rz1;
        C5434kA1 c5434kA1;
        KA1 ka1;
        C5434kA1 c5434kA2;
        if (interfaceC4174fU instanceof C1871Rz1) {
            c1871Rz1 = (C1871Rz1) interfaceC4174fU;
            int i = c1871Rz1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1871Rz1.V = i - Integer.MIN_VALUE;
            } else {
                c1871Rz1 = new C1871Rz1(this, interfaceC4174fU);
            }
        } else {
            c1871Rz1 = new C1871Rz1(this, interfaceC4174fU);
        }
        Object objA = c1871Rz1.T;
        XU xu = XU.O;
        int i2 = c1871Rz1.V;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) c1871Rz1.S;
                c5434kA1 = c1871Rz1.R;
                Gg3.i(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ka1 = (KA1) c1871Rz1.S;
                c5434kA2 = c1871Rz1.R;
                Gg3.i(objA);
            }
            c5434kA2.i(ka1);
            return ug2;
        }
        Gg3.i(objA);
        c1871Rz1.R = this;
        c1871Rz1.S = str;
        c1871Rz1.V = 1;
        objA = A(str, c1871Rz1);
        if (objA == xu) {
            return xu;
        }
        c5434kA1 = this;
        KA1 ka2 = (KA1) objA;
        if (ka2 == null || AbstractC7055qD2.b(ka2.h)) {
            return ug2;
        }
        C2683Zu1 c2683Zu1 = C2683Zu1.l0;
        c1871Rz1.R = c5434kA1;
        c1871Rz1.S = ka2;
        c1871Rz1.V = 2;
        if (c5434kA1.h(str, c2683Zu1, c1871Rz1) == xu) {
            return xu;
        }
        ka1 = ka2;
        c5434kA2 = c5434kA1;
        c5434kA2.i(ka1);
        return ug2;
    }

    public final void s(String str) {
        ConcurrentHashMap concurrentHashMap = this.k;
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        this.l.remove(str);
        concurrentHashMap.put(str, AbstractC5030if3.f(this.b, null, 0, new C1975Sz1(this, str, null), 3));
    }

    public final void t(String str) {
        ConcurrentHashMap concurrentHashMap = this.k;
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        this.l.remove(str);
        concurrentHashMap.put(str, AbstractC5030if3.f(this.b, null, 0, new C2079Tz1(this, str, null), 3));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    public final C5911ly1 u() {
        C5911ly1 c5911ly1;
        C0739Hc0 c0739Hc0;
        C0739Hc0 c0739Hc1 = this.p;
        if (c0739Hc1 != null && System.currentTimeMillis() - this.o < 600000) {
            return new C5911ly1(c0739Hc1, null);
        }
        C5970mA1 c5970mA1Q = q();
        c5970mA1Q.getClass();
        try {
            C4820ht0 c4820ht0 = (C4820ht0) c5970mA1Q.d(new QA0(c5970mA1Q, 22));
            int i = c4820ht0.a;
            if (i == 200) {
                JSONObject jSONObjectB = c4820ht0.b();
                if (jSONObjectB == null) {
                    c0739Hc0 = null;
                } else {
                    long jOptLong = jSONObjectB.optLong("max_bytes", 0L);
                    long jOptLong2 = jSONObjectB.optLong("chunk_bytes", 0L);
                    if (jOptLong <= 0 || jOptLong2 <= 0) {
                        c0739Hc0 = null;
                    } else {
                        c0739Hc0 = new C0739Hc0((int) AbstractC9316yf3.f(jOptLong2, 2147483647L), jOptLong, jSONObjectB.optLong("ttl_sec", 0L), jSONObjectB.optLong("user_quota_bytes", 0L));
                    }
                }
                c5911ly1 = c0739Hc0 != null ? new C5911ly1(c0739Hc0, null) : new C5911ly1(null, EnumC0323Dc0.U);
            } else if (i == 401 || i == 403) {
                c5911ly1 = new C5911ly1(null, EnumC0323Dc0.R);
            } else {
                c5911ly1 = i != 404 ? new C5911ly1(null, EnumC0323Dc0.Y) : new C5911ly1(null, EnumC0323Dc0.T);
            }
        } catch (C2927ao1 unused) {
            c5911ly1 = new C5911ly1(null, EnumC0323Dc0.Q);
        } catch (IOException unused2) {
            c5911ly1 = new C5911ly1(null, EnumC0323Dc0.S);
        }
        C0739Hc0 c0739Hc2 = (C0739Hc0) c5911ly1.O;
        EnumC0323Dc0 enumC0323Dc0 = (EnumC0323Dc0) c5911ly1.P;
        if (c0739Hc2 != null) {
            this.p = c0739Hc2;
            this.o = System.currentTimeMillis();
        }
        return new C5911ly1(c0739Hc2, enumC0323Dc0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C2183Uz1 c2183Uz1;
        C5434kA1 c5434kA1;
        if (interfaceC4174fU instanceof C2183Uz1) {
            c2183Uz1 = (C2183Uz1) interfaceC4174fU;
            int i = c2183Uz1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2183Uz1.V = i - Integer.MIN_VALUE;
            } else {
                c2183Uz1 = new C2183Uz1(this, interfaceC4174fU);
            }
        } else {
            c2183Uz1 = new C2183Uz1(this, interfaceC4174fU);
        }
        Object objA = c2183Uz1.T;
        XU xu = XU.O;
        int i2 = c2183Uz1.V;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(objA);
            c2183Uz1.R = this;
            c2183Uz1.S = str;
            c2183Uz1.V = 1;
            objA = A(str, c2183Uz1);
            if (objA == xu) {
                return xu;
            }
            c5434kA1 = this;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    str = (String) c2183Uz1.R;
                    Gg3.i(objA);
                    File file = AbstractC3806e6.a;
                    PU1.f("PCFILE offered ", str);
                    return ug2;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c2183Uz1.R;
                Gg3.i(objA);
                File file2 = AbstractC3806e6.a;
                PU1.f("PCFILE offer waits for the relay ", str);
                return ug2;
            }
            str = c2183Uz1.S;
            c5434kA1 = (C5434kA1) c2183Uz1.R;
            Gg3.i(objA);
        }
        KA1 ka1 = (KA1) objA;
        if (ka1 == null || AbstractC8011tn2.o(ka1.g)) {
            return ug2;
        }
        JSONObject jSONObjectPut = new JSONObject().put("file_id", ka1.g).put("name", ka1.c).put("size", ka1.d).put("sha256", ka1.f);
        String str2 = ka1.e;
        if (AbstractC8011tn2.o(str2)) {
            str2 = "application/octet-stream";
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("mime", str2);
        if (true ^ AbstractC8011tn2.o(ka1.o)) {
            jSONObjectPut2.put("note", ka1.o);
        }
        C8128uE0 c8128uE0 = NR1.e0;
        if (c8128uE0.j(c5434kA1.a).v && c8128uE0.j(c5434kA1.a).H(AbstractC0094Ax.A("to_platform", "pc", "type", "file.offer").put("payload", jSONObjectPut2))) {
            C2683Zu1 c2683Zu1 = C2683Zu1.n0;
            c2183Uz1.R = str;
            c2183Uz1.S = null;
            c2183Uz1.V = 2;
            if (c5434kA1.h(str, c2683Zu1, c2183Uz1) == xu) {
                return xu;
            }
            File file3 = AbstractC3806e6.a;
            PU1.f("PCFILE offered ", str);
            return ug2;
        }
        C2683Zu1 c2683Zu2 = C2683Zu1.o0;
        c2183Uz1.R = str;
        c2183Uz1.S = null;
        c2183Uz1.V = 3;
        if (c5434kA1.h(str, c2683Zu2, c2183Uz1) == xu) {
            return xu;
        }
        File file4 = AbstractC3806e6.a;
        PU1.f("PCFILE offer waits for the relay ", str);
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C2287Vz1 c2287Vz1;
        String lowerCase;
        C5434kA1 c5434kA1;
        boolean z;
        C5434kA1 c5434kA2;
        C5434kA1 c5434kA3;
        C5434kA1 c5434kA4;
        KA1 ka1;
        if (interfaceC4174fU instanceof C2287Vz1) {
            c2287Vz1 = (C2287Vz1) interfaceC4174fU;
            int i = c2287Vz1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2287Vz1.W = i - Integer.MIN_VALUE;
            } else {
                c2287Vz1 = new C2287Vz1(this, interfaceC4174fU);
            }
        } else {
            c2287Vz1 = new C2287Vz1(this, interfaceC4174fU);
        }
        Object objM = c2287Vz1.U;
        XU xu = XU.O;
        int i2 = c2287Vz1.W;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                z = c2287Vz1.T;
                lowerCase = (String) c2287Vz1.S;
                c5434kA1 = c2287Vz1.R;
                Gg3.i(objM);
            } else if (i2 == 2) {
                c5434kA2 = (C5434kA1) c2287Vz1.S;
                c5434kA3 = c2287Vz1.R;
                Gg3.i(objM);
                c2287Vz1.R = c5434kA3;
                c2287Vz1.S = null;
                c2287Vz1.W = 3;
                objM = c5434kA2.A((String) objM, c2287Vz1);
                if (objM == xu) {
                    return xu;
                }
                c5434kA4 = c5434kA3;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5434kA4 = c2287Vz1.R;
                Gg3.i(objM);
            }
            ka1 = (KA1) objM;
            if (ka1 != null) {
                c5434kA4.i(ka1);
            }
            return ug2;
        }
        lowerCase = AbstractC7896tN0.i(objM, jSONObject, "file_id").toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return ug2;
        }
        boolean zOptBoolean = jSONObject.optBoolean("ok", false);
        C0590Fr c0590Fr = new C0590Fr(jSONObject, lowerCase, zOptBoolean, this);
        c2287Vz1.R = this;
        c2287Vz1.S = lowerCase;
        c2287Vz1.T = zOptBoolean;
        c2287Vz1.W = 1;
        Object objM2 = m(c0590Fr, c2287Vz1);
        if (objM2 == xu) {
            return xu;
        }
        c5434kA1 = this;
        objM = objM2;
        z = zOptBoolean;
        KA1 ka2 = (KA1) objM;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("PCFILE ack " + lowerCase + " ok=" + z);
        if (ka2 != null) {
            c5434kA1.G(ka2);
        }
        if (z) {
            c2287Vz1.R = c5434kA1;
            c2287Vz1.S = c5434kA1;
            c2287Vz1.W = 2;
            c5434kA1.getClass();
            objM = c5434kA1.m(new C2237Vn(lowerCase, 9), c2287Vz1);
            if (objM == xu) {
                return xu;
            }
            c5434kA2 = c5434kA1;
            c5434kA3 = c5434kA2;
            c2287Vz1.R = c5434kA3;
            c2287Vz1.S = null;
            c2287Vz1.W = 3;
            objM = c5434kA2.A((String) objM, c2287Vz1);
            if (objM == xu) {
                return xu;
            }
            c5434kA4 = c5434kA3;
            ka1 = (KA1) objM;
            if (ka1 != null) {
                c5434kA4.i(ka1);
            }
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0158  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object x(InterfaceC4174fU interfaceC4174fU, Object obj, JSONObject jSONObject) throws JSONException {
        C2391Wz1 c2391Wz1;
        C0843Ic0 c0843Ic0;
        String str;
        C5434kA1 c5434kA1;
        C5434kA1 c5434kA2;
        KA1 ka1;
        if (interfaceC4174fU instanceof C2391Wz1) {
            c2391Wz1 = (C2391Wz1) interfaceC4174fU;
            int i = c2391Wz1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2391Wz1.W = i - Integer.MIN_VALUE;
            } else {
                c2391Wz1 = new C2391Wz1(this, interfaceC4174fU);
            }
        } else {
            c2391Wz1 = new C2391Wz1(this, interfaceC4174fU);
        }
        Object objM = c2391Wz1.U;
        XU xu = XU.O;
        int i2 = c2391Wz1.W;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c2391Wz1.T;
                c0843Ic0 = c2391Wz1.S;
                c5434kA1 = c2391Wz1.R;
                Gg3.i(objM);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5434kA2 = c2391Wz1.R;
                Gg3.i(objM);
            }
            ka1 = (KA1) objM;
            if (ka1 != null) {
                c5434kA2.F(ka1);
            }
            return UG2.a;
        }
        Gg3.i(objM);
        String strJ = AbstractC0094Ax.j("file_id", jSONObject);
        Locale locale = Locale.ROOT;
        c0843Ic0 = new C0843Ic0(jSONObject.optLong("size", 0L), strJ.toLowerCase(locale), jSONObject.isNull("name") ? "" : jSONObject.optString("name"), AbstractC5868ln2.s0(jSONObject.optString("sha256")).toString().toLowerCase(locale), AbstractC0094Ax.j("mime", jSONObject), jSONObject.isNull("note") ? "" : AbstractC5868ln2.p0(300, AbstractC5868ln2.s0(jSONObject.optString("note")).toString()));
        String string = obj != null ? obj.toString() : null;
        str = string == null ? "" : string;
        U7 u7 = new U7(c0843Ic0, this, str, 14);
        c2391Wz1.R = this;
        c2391Wz1.S = c0843Ic0;
        c2391Wz1.T = str;
        c2391Wz1.W = 1;
        objM = m(u7, c2391Wz1);
        if (objM == xu) {
            return xu;
        }
        c5434kA1 = this;
        String str2 = str;
        AbstractC1104Kp1 abstractC1104Kp1 = (AbstractC1104Kp1) objM;
        File file = AbstractC3806e6.a;
        String strP0 = AbstractC5868ln2.p0(8, c0843Ic0.a);
        String simpleName = abstractC1104Kp1.getClass().getSimpleName();
        StringBuilder sbB = AbstractC2868ab2.b("PCFILE offer in ", strP0, " size=");
        sbB.append(c0843Ic0.c);
        sbB.append(" -> ");
        sbB.append(simpleName);
        AbstractC3806e6.c(sbB.toString());
        if (abstractC1104Kp1 instanceof C0896Ip1) {
            c5434kA1.s(((C0896Ip1) abstractC1104Kp1).a);
        } else if (abstractC1104Kp1 instanceof C0688Gp1) {
            C0688Gp1 c0688Gp1 = (C0688Gp1) abstractC1104Kp1;
            D(c5434kA1, str2, c0843Ic0.a, true, c0688Gp1.a, null, c0688Gp1.b, 16);
        } else if (abstractC1104Kp1 instanceof C0792Hp1) {
            D(c5434kA1, str2, c0843Ic0.a, false, null, Ta3.b(((C0792Hp1) abstractC1104Kp1).a), null, 40);
            S8 s8 = new S8(29, c5434kA1, c0843Ic0);
            c2391Wz1.R = c5434kA1;
            c2391Wz1.S = null;
            c2391Wz1.T = null;
            c2391Wz1.W = 2;
            objM = c5434kA1.m(s8, c2391Wz1);
            if (objM == xu) {
                return xu;
            }
            c5434kA2 = c5434kA1;
            ka1 = (KA1) objM;
            if (ka1 != null) {
                c5434kA2.F(ka1);
            }
        } else {
            abstractC1104Kp1.equals(C1000Jp1.a);
        }
        return UG2.a;
    }

    public final InputStream y(KA1 ka1) {
        Object nu1;
        try {
            Uri uri = Uri.parse(ka1.p);
            nu1 = AbstractC2894ag3.b(uri.getScheme(), "file") ? new FileInputStream(new File(uri.getPath())) : this.a.getContentResolver().openInputStream(uri);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        return (InputStream) nu1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(String str, InterfaceC4174fU interfaceC4174fU) {
        C2703Zz1 c2703Zz1;
        C5434kA1 c5434kA1;
        C5434kA1 c5434kA2;
        if (interfaceC4174fU instanceof C2703Zz1) {
            c2703Zz1 = (C2703Zz1) interfaceC4174fU;
            int i = c2703Zz1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2703Zz1.V = i - Integer.MIN_VALUE;
            } else {
                c2703Zz1 = new C2703Zz1(this, interfaceC4174fU);
            }
        } else {
            c2703Zz1 = new C2703Zz1(this, interfaceC4174fU);
        }
        Object objA = c2703Zz1.T;
        XU xu = XU.O;
        int i2 = c2703Zz1.V;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c2703Zz1.S;
                c5434kA1 = c2703Zz1.R;
                Gg3.i(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = c2703Zz1.S;
                c5434kA2 = c2703Zz1.R;
                Gg3.i(objA);
            }
            c5434kA2.s(str);
            return ug2;
        }
        Gg3.i(objA);
        c2703Zz1.R = this;
        c2703Zz1.S = str;
        c2703Zz1.V = 1;
        objA = A(str, c2703Zz1);
        if (objA == xu) {
            return xu;
        }
        c5434kA1 = this;
        KA1 ka1 = (KA1) objA;
        if (ka1 == null || ka1.h != 9) {
            return ug2;
        }
        c5434kA1.n.remove(str);
        if (ka1.b == 1) {
            c5434kA1.t(str);
        } else {
            C2683Zu1 c2683Zu1 = C2683Zu1.p0;
            c2703Zz1.R = c5434kA1;
            c2703Zz1.S = str;
            c2703Zz1.V = 2;
            if (c5434kA1.h(str, c2683Zu1, c2703Zz1) == xu) {
                return xu;
            }
            c5434kA2 = c5434kA1;
            c5434kA2.s(str);
        }
        return ug2;
    }
}
