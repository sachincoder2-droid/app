package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONObject;

/* JADX INFO: renamed from: Lf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1169Lf2 {
    public static final C1169Lf2 a = new C1169Lf2();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public static final C0772Hk1 c = AbstractC9162y53.a();
    public static volatile boolean d;
    public static volatile Context e;
    public static final C2544Yl2 f;
    public static final ZN1 g;
    public static final C2544Yl2 h;
    public static final ZN1 i;
    public static final C5294jf0 j;
    public static C2020Tk2 k;
    public static volatile long l;
    public static final Set m;
    public static String n;
    public static long o;
    public static volatile boolean p;
    public static volatile Set q;
    public static final ConcurrentLinkedQueue r;

    static {
        C2544Yl2 c2544Yl2A = U63.a(null);
        f = c2544Yl2A;
        g = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(new C0129Bf2(false, null, 0L));
        h = c2544Yl2A2;
        i = new ZN1(c2544Yl2A2);
        j = new C5294jf0(3);
        m = Collections.synchronizedSet(new HashSet());
        q = V50.O;
        r = new ConcurrentLinkedQueue();
    }

    public static final void a(TF1 tf1) {
        XI1 xi1;
        String str;
        C4499gg2 c4499gg2;
        C1169Lf2 c1169Lf2 = a;
        Context context = e;
        String strValueOf = null;
        C5730lH1 c5730lH1K = context != null ? C5730lH1.Y.k(context) : null;
        if (c5730lH1K == null || (xi1 = ((C5998mH1) c5730lH1K.e.O.getValue()).a) == null || (str = xi1.a) == null) {
            return;
        }
        FW1 fw1 = tf1.b;
        if (fw1 == null || !AbstractC2894ag3.b(fw1.b, "snakes")) {
            n = null;
            return;
        }
        C2893ag2 c2893ag2F = AbstractC9137y03.f(fw1, str);
        if (c2893ag2F == null) {
            return;
        }
        if (!AbstractC2894ag3.b(n, c2893ag2F.a)) {
            j.c();
            r.clear();
            if (c2893ag2F.b()) {
                c(true);
            }
            n = c2893ag2F.a;
            p = c2893ag2F.b();
            q = c2893ag2F.r;
        } else if (!p && c2893ag2F.b()) {
            c(true);
        }
        p = c2893ag2F.b();
        Qg3 qg3 = tf1.a;
        if (qg3 instanceof C8469vW1) {
            C7397rW1 c7397rW1 = ((C8469vW1) qg3).a;
            boolean zRemove = m.remove(fw1.a + "#" + c7397rW1.a);
            String str2 = c7397rW1.b;
            Integer num = c2893ag2F.d;
            if (num != null) {
                int iIntValue = num.intValue();
                LQ1 lq1 = AbstractC8784wg2.a;
                strValueOf = String.valueOf(iIntValue);
            }
            boolean zB = AbstractC2894ag3.b(str2, strValueOf);
            if (!zB) {
                try {
                    C9203yF c9203yF = C9203yF.a;
                    InterfaceC0035Ai0 interfaceC0035Ai0 = C9203yF.y;
                    if (interfaceC0035Ai0 != null) {
                        interfaceC0035Ai0.a();
                    }
                } catch (Throwable unused) {
                }
            }
            int size = c2893ag2F.g.size();
            int i2 = size - 1;
            C7739sm2 c7739sm2 = (C7739sm2) AbstractC6552oM.L(i2, c2893ag2F.g);
            if (!zRemove && c7739sm2 != null) {
                if (i2 == 0) {
                    int i3 = c2893ag2F.c;
                    C1892Se2 c1892Se2 = C1892Se2.c;
                    ArrayList arrayList = new ArrayList(i3);
                    for (int i4 = 0; i4 < i3; i4++) {
                        arrayList.add(0);
                    }
                    c4499gg2 = new C4499gg2(i3, arrayList, 0, 0, null, c1892Se2, V50.O);
                } else {
                    c4499gg2 = ((C7739sm2) c2893ag2F.g.get(size - 2)).j;
                }
                j.a(c7739sm2, c4499gg2, j(c2893ag2F), c7397rW1.e && zB);
                c1169Lf2.k();
            }
            if (c2893ag2F.b()) {
                c(false);
            }
        } else if ((qg3 instanceof C8737wW1) && c2893ag2F.b() && !c2893ag2F.a()) {
            Iterator it = AbstractC6552oM.j0(B52.e(c2893ag2F.r, q)).iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) it.next()).intValue();
                Integer num2 = c2893ag2F.d;
                if (num2 == null || iIntValue2 != num2.intValue()) {
                    r.add("[SYSTEM EVENT - Saanp seedhi dost ke saath] " + AbstractC5040ih3.c(c2893ag2F.c(iIntValue2)) + " game chhod ke chala gaya: ab uski baari nahi aayegi, baaki khiladi khelte rahenge. Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Chaho to ek chhoti line bolo, apne andaaz me, warna chup. Koi tool mat chalao.");
                    c1169Lf2.k();
                }
            }
        }
        q = c2893ag2F.r;
    }

    public static boolean b() {
        C2893ag2 c2893ag2 = (C2893ag2) f.getValue();
        return (c2893ag2 == null || !c2893ag2.b() || c2893ag2.a()) ? false : true;
    }

    public static void c(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || jCurrentTimeMillis - o >= 60000) {
            o = jCurrentTimeMillis;
            try {
                C7051qC2 c7051qC2 = C7051qC2.a;
                C7051qC2.a(C8511vf2.s);
            } catch (Throwable unused) {
            }
        }
    }

    public static C0025Af2 d(AbstractC6726p03 abstractC6726p03, C2312Wf2 c2312Wf2) {
        C2544Yl2 c2544Yl2 = h;
        C0129Bf2 c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl2.getValue(), false, abstractC6726p03, System.currentTimeMillis(), 1);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c0129Bf2A);
        return new C0025Af2(abstractC6726p03, c2312Wf2);
    }

    public static /* synthetic */ C0025Af2 e(AbstractC6726p03 abstractC6726p03) {
        return d(abstractC6726p03, null);
    }

    public static String f(AbstractC6726p03 abstractC6726p03) {
        if (abstractC6726p03 instanceof C9315yf2) {
            return AbstractC2868ab2.e(((C9315yf2) abstractC6726p03).b).toLowerCase(Locale.ROOT);
        }
        if (abstractC6726p03 instanceof C9583zf2) {
            return ((C9583zf2) abstractC6726p03).b;
        }
        if (abstractC6726p03.equals(C9047xf2.b)) {
            return "offline";
        }
        if (abstractC6726p03.equals(C9047xf2.d)) {
            return "timeout";
        }
        if (abstractC6726p03.equals(C9047xf2.c)) {
            return "roll_unknown";
        }
        throw new C6288nN();
    }

    public static Object i(String str, InterfaceC4174fU interfaceC4174fU) {
        Context context = e;
        C5730lH1 c5730lH1K = context != null ? C5730lH1.Y.k(context) : null;
        if (c5730lH1K == null) {
            return PF1.a;
        }
        FW1 fw1 = (FW1) c5730lH1K.i.O.getValue();
        return fw1 == null ? new OF1("room_closed") : c5730lH1K.K(str, fw1.a, interfaceC4174fU);
    }

    public static ArrayList j(C2893ag2 c2893ag2) {
        int i2 = c2893ag2.c;
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        while (i3 < i2) {
            Integer num = c2893ag2.d;
            arrayList.add((num != null && i3 == num.intValue()) ? new C4325g22(1) : new C4325g22(3, c2893ag2.c(i3)));
            i3++;
        }
        return arrayList;
    }

    public static void l(String str) {
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("PLAY snakes " + str);
        } catch (Throwable unused) {
        }
    }

    public final void g(Context context) {
        if (d) {
            return;
        }
        synchronized (this) {
            if (d) {
                return;
            }
            d = true;
            e = context.getApplicationContext();
            LH1.a.a("snakes", C4634hB.e);
            C5730lH1 c5730lH1K = C5730lH1.Y.k(context.getApplicationContext());
            C3639dU c3639dU = b;
            AbstractC5030if3.f(c3639dU, null, 0, new C0441Ef2(c5730lH1K, null), 3);
            AbstractC5030if3.f(c3639dU, null, 0, new C0545Ff2(c5730lH1K, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0318 A[Catch: all -> 0x06c5, TryCatch #4 {all -> 0x06c5, blocks: (B:120:0x0367, B:122:0x036b, B:123:0x0371, B:125:0x037a, B:100:0x0314, B:102:0x0318, B:104:0x0327, B:116:0x034a), top: B:305:0x0314 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0327 A[Catch: all -> 0x06c5, TRY_LEAVE, TryCatch #4 {all -> 0x06c5, blocks: (B:120:0x0367, B:122:0x036b, B:123:0x0371, B:125:0x037a, B:100:0x0314, B:102:0x0318, B:104:0x0327, B:116:0x034a), top: B:305:0x0314 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x032d  */
    /* JADX WARN: Code duplicated, block: B:109:0x033e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0342  */
    /* JADX WARN: Code duplicated, block: B:114:0x0345 A[Catch: all -> 0x0308, TRY_LEAVE, TryCatch #7 {all -> 0x0308, blocks: (B:93:0x02fe, B:82:0x02c5, B:89:0x02e1, B:107:0x032e, B:114:0x0345), top: B:307:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0364 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:0x0365  */
    /* JADX WARN: Code duplicated, block: B:122:0x036b A[Catch: all -> 0x06c5, TryCatch #4 {all -> 0x06c5, blocks: (B:120:0x0367, B:122:0x036b, B:123:0x0371, B:125:0x037a, B:100:0x0314, B:102:0x0318, B:104:0x0327, B:116:0x034a), top: B:305:0x0314 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x037a A[Catch: all -> 0x06c5, TRY_LEAVE, TryCatch #4 {all -> 0x06c5, blocks: (B:120:0x0367, B:122:0x036b, B:123:0x0371, B:125:0x037a, B:100:0x0314, B:102:0x0318, B:104:0x0327, B:116:0x034a), top: B:305:0x0314 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:148:0x040e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0416  */
    /* JADX WARN: Code duplicated, block: B:160:0x0479 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:161:0x047a  */
    /* JADX WARN: Code duplicated, block: B:166:0x0493 A[Catch: all -> 0x06b5, TryCatch #17 {all -> 0x06b5, blocks: (B:164:0x048f, B:166:0x0493, B:168:0x04a4, B:170:0x04af), top: B:325:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:168:0x04a4 A[Catch: all -> 0x06b5, TryCatch #17 {all -> 0x06b5, blocks: (B:164:0x048f, B:166:0x0493, B:168:0x04a4, B:170:0x04af), top: B:325:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:173:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:176:0x04c0 A[Catch: all -> 0x05a3, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x05a3, blocks: (B:162:0x048b, B:176:0x04c0), top: B:303:0x048b }] */
    /* JADX WARN: Code duplicated, block: B:178:0x04e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:179:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:182:0x04f8 A[Catch: all -> 0x0596, TryCatch #18 {all -> 0x0596, blocks: (B:180:0x04e8, B:182:0x04f8, B:184:0x0505, B:190:0x0531), top: B:327:0x04e8 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0505 A[Catch: all -> 0x0596, TRY_LEAVE, TryCatch #18 {all -> 0x0596, blocks: (B:180:0x04e8, B:182:0x04f8, B:184:0x0505, B:190:0x0531), top: B:327:0x04e8 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x057c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:195:0x057d  */
    /* JADX WARN: Code duplicated, block: B:207:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:210:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:211:0x05b2 A[Catch: all -> 0x0589, TryCatch #8 {all -> 0x0589, blocks: (B:196:0x0582, B:208:0x05ac, B:225:0x05e7, B:211:0x05b2, B:213:0x05b6, B:214:0x05c0, B:217:0x05cb, B:220:0x05d6, B:222:0x05da), top: B:310:0x0582 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x05b6 A[Catch: all -> 0x0589, TryCatch #8 {all -> 0x0589, blocks: (B:196:0x0582, B:208:0x05ac, B:225:0x05e7, B:211:0x05b2, B:213:0x05b6, B:214:0x05c0, B:217:0x05cb, B:220:0x05d6, B:222:0x05da), top: B:310:0x0582 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x05c0 A[Catch: all -> 0x0589, TryCatch #8 {all -> 0x0589, blocks: (B:196:0x0582, B:208:0x05ac, B:225:0x05e7, B:211:0x05b2, B:213:0x05b6, B:214:0x05c0, B:217:0x05cb, B:220:0x05d6, B:222:0x05da), top: B:310:0x0582 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:217:0x05cb A[Catch: all -> 0x0589, TryCatch #8 {all -> 0x0589, blocks: (B:196:0x0582, B:208:0x05ac, B:225:0x05e7, B:211:0x05b2, B:213:0x05b6, B:214:0x05c0, B:217:0x05cb, B:220:0x05d6, B:222:0x05da), top: B:310:0x0582 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:220:0x05d6 A[Catch: all -> 0x0589, TryCatch #8 {all -> 0x0589, blocks: (B:196:0x0582, B:208:0x05ac, B:225:0x05e7, B:211:0x05b2, B:213:0x05b6, B:214:0x05c0, B:217:0x05cb, B:220:0x05d6, B:222:0x05da), top: B:310:0x0582 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x05da A[Catch: all -> 0x0589, TRY_LEAVE, TryCatch #8 {all -> 0x0589, blocks: (B:196:0x0582, B:208:0x05ac, B:225:0x05e7, B:211:0x05b2, B:213:0x05b6, B:214:0x05c0, B:217:0x05cb, B:220:0x05d6, B:222:0x05da), top: B:310:0x0582 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x05e7 A[Catch: all -> 0x0589, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x0589, blocks: (B:196:0x0582, B:208:0x05ac, B:225:0x05e7, B:211:0x05b2, B:213:0x05b6, B:214:0x05c0, B:217:0x05cb, B:220:0x05d6, B:222:0x05da), top: B:310:0x0582 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0634  */
    /* JADX WARN: Code duplicated, block: B:234:0x065d A[Catch: all -> 0x06aa, TryCatch #9 {all -> 0x06aa, blocks: (B:232:0x0636, B:234:0x065d, B:237:0x0663, B:243:0x06af, B:244:0x06b4), top: B:312:0x05ae }] */
    /* JADX WARN: Code duplicated, block: B:236:0x0661  */
    /* JADX WARN: Code duplicated, block: B:242:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:257:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:264:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:268:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:272:0x071f  */
    /* JADX WARN: Code duplicated, block: B:275:0x072d A[Catch: all -> 0x06e6, TRY_LEAVE, TryCatch #5 {all -> 0x06e6, blocks: (B:258:0x06cd, B:265:0x06ea, B:269:0x0701, B:273:0x0727, B:275:0x072d, B:278:0x0742, B:280:0x0748, B:283:0x075d, B:285:0x0761, B:290:0x0787, B:291:0x078c), top: B:307:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:278:0x0742 A[Catch: all -> 0x06e6, TRY_ENTER, TryCatch #5 {all -> 0x06e6, blocks: (B:258:0x06cd, B:265:0x06ea, B:269:0x0701, B:273:0x0727, B:275:0x072d, B:278:0x0742, B:280:0x0748, B:283:0x075d, B:285:0x0761, B:290:0x0787, B:291:0x078c), top: B:307:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:280:0x0748 A[Catch: all -> 0x06e6, TRY_LEAVE, TryCatch #5 {all -> 0x06e6, blocks: (B:258:0x06cd, B:265:0x06ea, B:269:0x0701, B:273:0x0727, B:275:0x072d, B:278:0x0742, B:280:0x0748, B:283:0x075d, B:285:0x0761, B:290:0x0787, B:291:0x078c), top: B:307:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:283:0x075d A[Catch: all -> 0x06e6, TRY_ENTER, TryCatch #5 {all -> 0x06e6, blocks: (B:258:0x06cd, B:265:0x06ea, B:269:0x0701, B:273:0x0727, B:275:0x072d, B:278:0x0742, B:280:0x0748, B:283:0x075d, B:285:0x0761, B:290:0x0787, B:291:0x078c), top: B:307:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x0761 A[Catch: all -> 0x06e6, TRY_LEAVE, TryCatch #5 {all -> 0x06e6, blocks: (B:258:0x06cd, B:265:0x06ea, B:269:0x0701, B:273:0x0727, B:275:0x072d, B:278:0x0742, B:280:0x0748, B:283:0x075d, B:285:0x0761, B:290:0x0787, B:291:0x078c), top: B:307:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:290:0x0787 A[Catch: all -> 0x06e6, TRY_ENTER, TryCatch #5 {all -> 0x06e6, blocks: (B:258:0x06cd, B:265:0x06ea, B:269:0x0701, B:273:0x0727, B:275:0x072d, B:278:0x0742, B:280:0x0748, B:283:0x075d, B:285:0x0761, B:290:0x0787, B:291:0x078c), top: B:307:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0384 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x0314 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x03b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x0527 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x01f4 A[Catch: all -> 0x0222, TryCatch #0 {all -> 0x0222, blocks: (B:259:0x06d1, B:260:0x06e1, B:266:0x06ee, B:270:0x070e, B:276:0x0731, B:281:0x074c, B:286:0x076e, B:41:0x01f0, B:43:0x01f4, B:46:0x0202, B:47:0x0209, B:49:0x0217, B:56:0x0225, B:58:0x0231, B:68:0x024f, B:69:0x025b, B:61:0x0238, B:66:0x0248), top: B:298:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:46:0x0202 A[Catch: all -> 0x0222, TryCatch #0 {all -> 0x0222, blocks: (B:259:0x06d1, B:260:0x06e1, B:266:0x06ee, B:270:0x070e, B:276:0x0731, B:281:0x074c, B:286:0x076e, B:41:0x01f0, B:43:0x01f4, B:46:0x0202, B:47:0x0209, B:49:0x0217, B:56:0x0225, B:58:0x0231, B:68:0x024f, B:69:0x025b, B:61:0x0238, B:66:0x0248), top: B:298:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0209 A[Catch: all -> 0x0222, TryCatch #0 {all -> 0x0222, blocks: (B:259:0x06d1, B:260:0x06e1, B:266:0x06ee, B:270:0x070e, B:276:0x0731, B:281:0x074c, B:286:0x076e, B:41:0x01f0, B:43:0x01f4, B:46:0x0202, B:47:0x0209, B:49:0x0217, B:56:0x0225, B:58:0x0231, B:68:0x024f, B:69:0x025b, B:61:0x0238, B:66:0x0248), top: B:298:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0217 A[Catch: all -> 0x0222, TryCatch #0 {all -> 0x0222, blocks: (B:259:0x06d1, B:260:0x06e1, B:266:0x06ee, B:270:0x070e, B:276:0x0731, B:281:0x074c, B:286:0x076e, B:41:0x01f0, B:43:0x01f4, B:46:0x0202, B:47:0x0209, B:49:0x0217, B:56:0x0225, B:58:0x0231, B:68:0x024f, B:69:0x025b, B:61:0x0238, B:66:0x0248), top: B:298:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x021a  */
    /* JADX WARN: Code duplicated, block: B:52:0x021d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0231 A[Catch: all -> 0x0222, TryCatch #0 {all -> 0x0222, blocks: (B:259:0x06d1, B:260:0x06e1, B:266:0x06ee, B:270:0x070e, B:276:0x0731, B:281:0x074c, B:286:0x076e, B:41:0x01f0, B:43:0x01f4, B:46:0x0202, B:47:0x0209, B:49:0x0217, B:56:0x0225, B:58:0x0231, B:68:0x024f, B:69:0x025b, B:61:0x0238, B:66:0x0248), top: B:298:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0237  */
    /* JADX WARN: Code duplicated, block: B:61:0x0238 A[Catch: all -> 0x0222, TryCatch #0 {all -> 0x0222, blocks: (B:259:0x06d1, B:260:0x06e1, B:266:0x06ee, B:270:0x070e, B:276:0x0731, B:281:0x074c, B:286:0x076e, B:41:0x01f0, B:43:0x01f4, B:46:0x0202, B:47:0x0209, B:49:0x0217, B:56:0x0225, B:58:0x0231, B:68:0x024f, B:69:0x025b, B:61:0x0238, B:66:0x0248), top: B:298:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x023e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0241  */
    /* JADX WARN: Code duplicated, block: B:66:0x0248 A[Catch: all -> 0x0222, TryCatch #0 {all -> 0x0222, blocks: (B:259:0x06d1, B:260:0x06e1, B:266:0x06ee, B:270:0x070e, B:276:0x0731, B:281:0x074c, B:286:0x076e, B:41:0x01f0, B:43:0x01f4, B:46:0x0202, B:47:0x0209, B:49:0x0217, B:56:0x0225, B:58:0x0231, B:68:0x024f, B:69:0x025b, B:61:0x0238, B:66:0x0248), top: B:298:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x024f A[Catch: all -> 0x0222, TryCatch #0 {all -> 0x0222, blocks: (B:259:0x06d1, B:260:0x06e1, B:266:0x06ee, B:270:0x070e, B:276:0x0731, B:281:0x074c, B:286:0x076e, B:41:0x01f0, B:43:0x01f4, B:46:0x0202, B:47:0x0209, B:49:0x0217, B:56:0x0225, B:58:0x0231, B:68:0x024f, B:69:0x025b, B:61:0x0238, B:66:0x0248), top: B:298:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x025b A[Catch: all -> 0x0222, TRY_LEAVE, TryCatch #0 {all -> 0x0222, blocks: (B:259:0x06d1, B:260:0x06e1, B:266:0x06ee, B:270:0x070e, B:276:0x0731, B:281:0x074c, B:286:0x076e, B:41:0x01f0, B:43:0x01f4, B:46:0x0202, B:47:0x0209, B:49:0x0217, B:56:0x0225, B:58:0x0231, B:68:0x024f, B:69:0x025b, B:61:0x0238, B:66:0x0248), top: B:298:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0288 A[Catch: all -> 0x013d, TRY_ENTER, TRY_LEAVE, TryCatch #21 {all -> 0x013d, blocks: (B:26:0x011e, B:31:0x015d, B:34:0x019e, B:72:0x0288), top: B:307:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x029a A[Catch: all -> 0x078d, TRY_ENTER, TryCatch #12 {all -> 0x078d, blocks: (B:79:0x02ba, B:70:0x0282, B:75:0x029a), top: B:317:0x0282 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x02b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:82:0x02c5 A[Catch: all -> 0x0308, TRY_ENTER, TryCatch #7 {all -> 0x0308, blocks: (B:93:0x02fe, B:82:0x02c5, B:89:0x02e1, B:107:0x032e, B:114:0x0345), top: B:307:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x02da  */
    /* JADX WARN: Code duplicated, block: B:87:0x02de  */
    /* JADX WARN: Code duplicated, block: B:89:0x02e1 A[Catch: all -> 0x0308, TryCatch #7 {all -> 0x0308, blocks: (B:93:0x02fe, B:82:0x02c5, B:89:0x02e1, B:107:0x032e, B:114:0x0345), top: B:307:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:98:0x030e  */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x0505, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:225:0x05e7, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v25, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r22v11, types: [p03] */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v14, types: [p03] */
    /* JADX WARN: Type inference failed for: r22v16 */
    /* JADX WARN: Type inference failed for: r22v17 */
    /* JADX WARN: Type inference failed for: r22v18 */
    /* JADX WARN: Type inference failed for: r22v19 */
    /* JADX WARN: Type inference failed for: r22v20 */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v22 */
    /* JADX WARN: Type inference failed for: r22v23 */
    /* JADX WARN: Type inference failed for: r22v24 */
    /* JADX WARN: Type inference failed for: r22v25 */
    /* JADX WARN: Type inference failed for: r22v26 */
    /* JADX WARN: Type inference failed for: r22v27 */
    /* JADX WARN: Type inference failed for: r22v28 */
    /* JADX WARN: Type inference failed for: r22v29 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v24, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v9, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v100 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v78 */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Type inference failed for: r7v82 */
    /* JADX WARN: Type inference failed for: r7v83 */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r7v85 */
    /* JADX WARN: Type inference failed for: r7v86 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v88 */
    /* JADX WARN: Type inference failed for: r7v89 */
    /* JADX WARN: Type inference failed for: r7v9, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r7v90 */
    /* JADX WARN: Type inference failed for: r7v91 */
    /* JADX WARN: Type inference failed for: r7v92 */
    /* JADX WARN: Type inference failed for: r7v93 */
    /* JADX WARN: Type inference failed for: r7v94 */
    /* JADX WARN: Type inference failed for: r7v95 */
    /* JADX WARN: Type inference failed for: r7v96 */
    /* JADX WARN: Type inference failed for: r7v97 */
    /* JADX WARN: Type inference failed for: r7v98 */
    /* JADX WARN: Type inference failed for: r7v99 */
    /* JADX WARN: Type inference failed for: r8v0, types: [xf2] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v4, types: [Yl2] */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v55 */
    /* JADX WARN: Type inference failed for: r8v56 */
    /* JADX WARN: Type inference failed for: r8v61 */
    /* JADX WARN: Type inference failed for: r8v63 */
    /* JADX WARN: Type inference failed for: r8v64 */
    /* JADX WARN: Type inference failed for: r8v65 */
    /* JADX WARN: Type inference failed for: r8v66 */
    /* JADX WARN: Type inference failed for: r8v67 */
    /* JADX WARN: Type inference failed for: r8v69 */
    /* JADX WARN: Type inference failed for: r8v70 */
    /* JADX WARN: Type inference failed for: r8v71, types: [xf2] */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final Object h(boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        C0649Gf2 c0649Gf2;
        ?? r7;
        boolean z3;
        boolean z4;
        Context context;
        C5730lH1 c5730lH1K;
        XI1 xi1;
        String str;
        C9047xf2 c9047xf2;
        FW1 fw1;
        int iE;
        String str2;
        int i2;
        String str3;
        String str4;
        String strJ;
        Set set;
        String str5;
        Integer numI;
        Object objE;
        boolean z5;
        Integer num;
        String str6;
        int iIntValue;
        ?? r6;
        C5730lH1 c5730lH1;
        C2544Yl2 c2544Yl2;
        C0025Af2 c0025Af2D;
        ?? r22;
        SF1 sf1;
        PF1 pf1;
        C9047xf2 c9047xf3;
        C2544Yl2 c2544Yl3;
        C0129Bf2 c0129Bf2A;
        JSONObject jSONObject;
        boolean z6;
        Integer num2;
        Integer num3;
        int iIntValue2;
        int iIntValue3;
        Integer num4;
        int iIntValue4;
        boolean z7;
        Integer num5;
        ?? r23;
        ?? r8;
        ?? r9;
        String str7;
        boolean z8;
        String str8;
        FW1 fw2;
        AbstractC7797t03 abstractC7797t03F;
        ?? r10;
        C2312Wf2 c2312Wf2;
        String string;
        Set set2;
        String str9;
        boolean z9;
        C2544Yl2 c2544Yl4;
        C9047xf2 c9047xf4;
        String str10;
        Set set3;
        int i3;
        PF1 pf2;
        XU xu;
        C5730lH1 c5730lH2;
        PF1 pf3;
        Object objJ;
        boolean z10;
        ?? r11;
        String str11;
        boolean z11;
        int i4;
        String str12;
        C5730lH1 c5730lH3;
        FW1 fw3;
        C2312Wf2 c2312Wf3;
        ?? r24;
        ?? r25;
        ?? r12;
        ?? r26;
        ?? r13;
        ?? r27;
        ?? r14;
        Integer num6;
        SF1 sf2;
        PF1 pf4;
        String str13;
        boolean z12;
        String str14;
        ?? r5;
        C0857If2 c0857If2;
        SF1 sf3;
        int i5;
        ?? r2;
        C5730lH1 c5730lH4;
        OF1 of1;
        String str15;
        ?? r28;
        AbstractC7797t03 abstractC7797t03F2;
        boolean z13;
        ?? r15;
        int i6;
        C2312Wf2 c2312Wf4;
        String str16;
        String str17;
        ?? r29;
        Object objJ2;
        C2312Wf2 c2312Wf5;
        int i7;
        ?? r16;
        AbstractC6726p03 c9583zf2;
        C4513gj1 c4513gj1;
        String str18;
        ?? r17;
        if (interfaceC4174fU instanceof C0649Gf2) {
            c0649Gf2 = (C0649Gf2) interfaceC4174fU;
            int i8 = c0649Gf2.c0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c0649Gf2.c0 = i8 - Integer.MIN_VALUE;
            } else {
                c0649Gf2 = new C0649Gf2(this, interfaceC4174fU);
            }
        } else {
            c0649Gf2 = new C0649Gf2(this, interfaceC4174fU);
        }
        Object objM = c0649Gf2.a0;
        XU xu2 = XU.O;
        ?? r18 = c0649Gf2.c0;
        ?? r19 = C9047xf2.c;
        C9047xf2 c9047xf5 = C9047xf2.d;
        PF1 pf5 = PF1.b;
        PF1 pf6 = PF1.a;
        Set set4 = m;
        C9047xf2 c9047xf6 = C9047xf2.b;
        C2544Yl2 c2544Yl5 = h;
        C1169Lf2 c1169Lf2 = a;
        PF1 pf7 = pf6;
        try {
            try {
                try {
                    try {
                        try {
                            switch (r18) {
                                case 0:
                                    Gg3.i(objM);
                                    C0772Hk1 c0772Hk1 = c;
                                    c0649Gf2.T = c0772Hk1;
                                    c0649Gf2.R = z;
                                    c0649Gf2.S = z2;
                                    c0649Gf2.c0 = 1;
                                    if (c0772Hk1.d(c0649Gf2, null) == xu2) {
                                        return xu2;
                                    }
                                    z3 = z;
                                    r18 = c0772Hk1;
                                    z4 = z2;
                                    try {
                                        context = e;
                                        if (context != null) {
                                            c5730lH1K = C5730lH1.Y.k(context);
                                        } else {
                                            c5730lH1K = null;
                                        }
                                        if (c5730lH1K == null) {
                                            c0025Af2D = d(c9047xf6, null);
                                            r10 = r18;
                                        } else {
                                            xi1 = ((C5998mH1) c5730lH1K.e.O.getValue()).a;
                                            if (xi1 != null) {
                                                str = xi1.a;
                                            } else {
                                                str = null;
                                            }
                                            if (str == null) {
                                                str = "";
                                            }
                                            c9047xf2 = c9047xf6;
                                            fw1 = (FW1) c5730lH1K.i.O.getValue();
                                            if (z3) {
                                                iE = AbstractC8333v03.e(fw1, str);
                                                if (iE == 0) {
                                                    if (fw1.d()) {
                                                        iE = 7;
                                                    } else {
                                                        iE = 0;
                                                    }
                                                }
                                            } else {
                                                iE = AbstractC8333v03.e(fw1, str);
                                            }
                                            str2 = " turn=";
                                            i2 = iE;
                                            if (i2 != 0) {
                                                str3 = fw1.a;
                                                str4 = "resend after turn_left seq=";
                                                strJ = fw1.j(str);
                                                set = set4;
                                                C0129Bf2 c0129Bf2A2 = C0129Bf2.a((C0129Bf2) c2544Yl5.getValue(), true, null, 0L, 6);
                                                c2544Yl5.getClass();
                                                str5 = "#";
                                                c2544Yl5.j(null, c0129Bf2A2);
                                                try {
                                                    numI = fw1.i(strJ);
                                                    if (numI != null) {
                                                        str6 = " seq=";
                                                        iIntValue = numI.intValue();
                                                        r6 = r18;
                                                        c5730lH1 = c5730lH1K;
                                                        c2544Yl2 = c2544Yl5;
                                                    } else {
                                                        c0649Gf2.T = r18;
                                                        c0649Gf2.U = str;
                                                        c0649Gf2.V = c5730lH1K;
                                                        c0649Gf2.W = fw1;
                                                        c0649Gf2.X = strJ;
                                                        c0649Gf2.Y = numI;
                                                        c0649Gf2.R = z3;
                                                        c0649Gf2.S = z4;
                                                        c0649Gf2.c0 = 2;
                                                        objE = c5730lH1K.E(str3, c0649Gf2);
                                                        if (objE == xu2) {
                                                            return xu2;
                                                        }
                                                        z5 = z4;
                                                        objM = objE;
                                                        num = numI;
                                                        r18 = r18;
                                                        r22 = r19;
                                                        sf1 = (SF1) objM;
                                                        c2544Yl2 = c2544Yl5;
                                                        if (sf1 instanceof QF1) {
                                                            num4 = new Integer(((QF1) sf1).a.optInt("value", 0));
                                                            iIntValue4 = num4.intValue();
                                                            if (1 <= iIntValue4 || iIntValue4 >= 7) {
                                                                num4 = null;
                                                            }
                                                            if (num4 != null) {
                                                                c0649Gf2.T = r18;
                                                                c0649Gf2.U = str;
                                                                c0649Gf2.V = c5730lH1K;
                                                                c0649Gf2.W = fw1;
                                                                c0649Gf2.X = num;
                                                                c0649Gf2.Y = null;
                                                                c0649Gf2.R = z3;
                                                                c0649Gf2.S = z5;
                                                                c0649Gf2.c0 = 3;
                                                                objM = c1169Lf2.m(c5730lH1K, strJ, c0649Gf2);
                                                                if (objM == xu2) {
                                                                    return xu2;
                                                                }
                                                                z7 = z3;
                                                                num5 = num;
                                                                r8 = r18;
                                                                r23 = r22;
                                                                num4 = (Integer) objM;
                                                                z4 = z5;
                                                                str6 = " seq=";
                                                                numI = num5;
                                                                z3 = z7;
                                                                r18 = r8;
                                                                r24 = r23;
                                                                if (num4 == null) {
                                                                    iIntValue = num4.intValue();
                                                                    r6 = r18;
                                                                    c5730lH1 = c5730lH1K;
                                                                } else {
                                                                    c2544Yl3 = c2544Yl2;
                                                                    c0025Af2D = e(r24);
                                                                    c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                    r9 = r18;
                                                                    c2544Yl3.i(c0129Bf2A);
                                                                    r10 = r9;
                                                                }
                                                            } else {
                                                                z4 = z5;
                                                                str6 = " seq=";
                                                                r12 = r18;
                                                                r25 = r22;
                                                                numI = num;
                                                                r18 = r12;
                                                                r24 = r25;
                                                                if (num4 == null) {
                                                                    iIntValue = num4.intValue();
                                                                    r6 = r18;
                                                                    c5730lH1 = c5730lH1K;
                                                                } else {
                                                                    c2544Yl3 = c2544Yl2;
                                                                    c0025Af2D = e(r24);
                                                                    c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                    r9 = r18;
                                                                    c2544Yl3.i(c0129Bf2A);
                                                                    r10 = r9;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                if (sf1 instanceof OF1) {
                                                                    str6 = " seq=";
                                                                    if (AbstractC2894ag3.b(((OF1) sf1).a, "already")) {
                                                                        jSONObject = ((OF1) sf1).d;
                                                                        if (jSONObject != null) {
                                                                            num3 = new Integer(jSONObject.optInt("value", 0));
                                                                            iIntValue2 = num3.intValue();
                                                                            if (1 <= iIntValue2 || iIntValue2 >= 7) {
                                                                                num3 = null;
                                                                            }
                                                                            if (num3 != null) {
                                                                                iIntValue3 = num3.intValue();
                                                                                r13 = r18;
                                                                                r26 = r22;
                                                                            }
                                                                            num4 = new Integer(iIntValue3);
                                                                            z4 = z5;
                                                                            r12 = r13;
                                                                            r25 = r26;
                                                                            numI = num;
                                                                            r18 = r12;
                                                                            r24 = r25;
                                                                            if (num4 == null) {
                                                                                iIntValue = num4.intValue();
                                                                                r6 = r18;
                                                                                c5730lH1 = c5730lH1K;
                                                                            } else {
                                                                                c2544Yl3 = c2544Yl2;
                                                                                c0025Af2D = e(r24);
                                                                                c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                                r9 = r18;
                                                                            }
                                                                        }
                                                                        c0649Gf2.T = r18;
                                                                        c0649Gf2.U = str;
                                                                        c0649Gf2.V = c5730lH1K;
                                                                        c0649Gf2.W = fw1;
                                                                        c0649Gf2.X = num;
                                                                        c0649Gf2.Y = null;
                                                                        c0649Gf2.R = z3;
                                                                        c0649Gf2.S = z5;
                                                                        c0649Gf2.c0 = 4;
                                                                        objM = c1169Lf2.m(c5730lH1K, strJ, c0649Gf2);
                                                                        if (objM == xu2) {
                                                                            return xu2;
                                                                        }
                                                                        z6 = z3;
                                                                        num2 = num;
                                                                        r14 = r18;
                                                                        r27 = r22;
                                                                        num6 = (Integer) objM;
                                                                        if (num6 != null) {
                                                                            iIntValue3 = num6.intValue();
                                                                            num = num2;
                                                                            z3 = z6;
                                                                            r13 = r14;
                                                                            r26 = r27;
                                                                            num4 = new Integer(iIntValue3);
                                                                            z4 = z5;
                                                                            r12 = r13;
                                                                            r25 = r26;
                                                                            numI = num;
                                                                            r18 = r12;
                                                                            r24 = r25;
                                                                            if (num4 == null) {
                                                                                iIntValue = num4.intValue();
                                                                                r6 = r18;
                                                                                c5730lH1 = c5730lH1K;
                                                                            } else {
                                                                                c2544Yl3 = c2544Yl2;
                                                                                c0025Af2D = e(r24);
                                                                                c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                                r9 = r18;
                                                                            }
                                                                        } else {
                                                                            c2544Yl3 = c2544Yl2;
                                                                            c0025Af2D = e(r27);
                                                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                            r9 = r14;
                                                                        }
                                                                    } else {
                                                                        c2544Yl3 = c2544Yl2;
                                                                        c0025Af2D = e(new C9583zf2(((OF1) sf1).a));
                                                                        c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                        r9 = r18;
                                                                    }
                                                                } else {
                                                                    pf1 = pf5;
                                                                    c9047xf3 = c9047xf2;
                                                                    c2544Yl3 = c2544Yl2;
                                                                    if (AbstractC2894ag3.b(sf1, pf7)) {
                                                                        c0025Af2D = e(c9047xf3);
                                                                        c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                        r9 = r18;
                                                                    } else if (AbstractC2894ag3.b(sf1, pf1)) {
                                                                        c0025Af2D = e(c9047xf5);
                                                                        c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                        r9 = r18;
                                                                    } else {
                                                                        if (!(sf1 instanceof RF1)) {
                                                                            throw new C6288nN();
                                                                        }
                                                                        c0025Af2D = e(new C9583zf2(((RF1) sf1).a));
                                                                        c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                        r9 = r18;
                                                                    }
                                                                }
                                                                c2544Yl3.i(c0129Bf2A);
                                                                r10 = r9;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                r19 = c2544Yl2;
                                                            }
                                                        }
                                                    }
                                                    str7 = str;
                                                    z8 = z3;
                                                    if (numI != null) {
                                                        try {
                                                            int i9 = fw1.f + 1;
                                                            StringBuilder sb = new StringBuilder("resumed a drawn roll ");
                                                            sb.append(iIntValue);
                                                            str8 = str6;
                                                            sb.append(str8);
                                                            sb.append(i9);
                                                            l(sb.toString());
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            r19 = c2544Yl2;
                                                        }
                                                    } else {
                                                        str8 = str6;
                                                    }
                                                    try {
                                                        fw2 = (FW1) c5730lH1.i.O.getValue();
                                                        abstractC7797t03F = AbstractC8333v03.f(fw2, str7, iIntValue, z8);
                                                        if (abstractC7797t03F instanceof C2416Xf2) {
                                                            c2544Yl5 = c2544Yl2;
                                                            try {
                                                                c2312Wf2 = (C2312Wf2) abstractC7797t03F;
                                                                String str19 = c2312Wf2.c;
                                                                int i10 = c2312Wf2.d;
                                                                StringBuilder sb2 = new StringBuilder();
                                                                sb2.append(str19);
                                                                String str20 = str5;
                                                                sb2.append(str20);
                                                                sb2.append(i10);
                                                                string = sb2.toString();
                                                                if (z4) {
                                                                    set2 = set;
                                                                    try {
                                                                        set2.add(string);
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        r19 = c2544Yl5;
                                                                    }
                                                                } else {
                                                                    set2 = set;
                                                                }
                                                                String str21 = c2312Wf2.c;
                                                                int i11 = c2312Wf2.i();
                                                                c2544Yl2 = c2544Yl5;
                                                                String str22 = c2312Wf2.e;
                                                                String str23 = c2312Wf2.f;
                                                                boolean z14 = c2312Wf2.j;
                                                                str9 = str8;
                                                                C4513gj1 c4513gj2 = c2312Wf2.h;
                                                                String str24 = c2312Wf2.g;
                                                                c0649Gf2.T = r6;
                                                                c0649Gf2.U = str7;
                                                                c0649Gf2.V = c5730lH1;
                                                                c0649Gf2.W = string;
                                                                c0649Gf2.X = c2312Wf2;
                                                                c0649Gf2.Y = fw2;
                                                                c0649Gf2.R = z8;
                                                                c0649Gf2.S = z4;
                                                                c0649Gf2.Z = iIntValue;
                                                                z9 = z4;
                                                                c0649Gf2.c0 = 5;
                                                                C5730lH1 c5730lH5 = c5730lH1;
                                                                c2544Yl4 = c2544Yl2;
                                                                c9047xf4 = c9047xf2;
                                                                str10 = str20;
                                                                set3 = set2;
                                                                i3 = iIntValue;
                                                                pf2 = pf5;
                                                                xu = xu2;
                                                                c5730lH2 = c5730lH1;
                                                                pf3 = pf7;
                                                                try {
                                                                    objJ = c5730lH5.J(str21, i11, str22, str23, z14, c4513gj2, str24, c0649Gf2);
                                                                    if (objJ == xu) {
                                                                        return xu;
                                                                    }
                                                                    z10 = z9;
                                                                    r11 = r6;
                                                                    str11 = str7;
                                                                    z11 = z8;
                                                                    i4 = i3;
                                                                    str12 = string;
                                                                    c5730lH3 = c5730lH2;
                                                                    fw3 = fw2;
                                                                    c2312Wf3 = c2312Wf2;
                                                                    try {
                                                                        sf2 = (SF1) objJ;
                                                                        pf4 = pf2;
                                                                        try {
                                                                            try {
                                                                                if (sf2 instanceof OF1) {
                                                                                    of1 = (OF1) sf2;
                                                                                    pf7 = pf3;
                                                                                    str13 = str10;
                                                                                    if (!AbstractC2894ag3.b(of1.a, "bad_request") && (AbstractC2894ag3.b(of1.c, "turn_left") || AbstractC2894ag3.b(of1.b, "turn_left"))) {
                                                                                        z12 = true;
                                                                                    }
                                                                                    if (z12) {
                                                                                        c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                                                        c0649Gf2.T = r11;
                                                                                        c0649Gf2.U = str11;
                                                                                        c0649Gf2.V = c5730lH3;
                                                                                        c0649Gf2.W = str12;
                                                                                        c0649Gf2.X = sf2;
                                                                                        c0649Gf2.Y = c2312Wf3;
                                                                                        c0649Gf2.R = z11;
                                                                                        c0649Gf2.S = z10;
                                                                                        c0649Gf2.Z = i4;
                                                                                        c0649Gf2.c0 = 6;
                                                                                        if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                                                            return xu;
                                                                                        }
                                                                                        sf3 = sf2;
                                                                                        i5 = i4;
                                                                                        r2 = r11;
                                                                                        c5730lH4 = c5730lH3;
                                                                                        str15 = str11;
                                                                                        try {
                                                                                            abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                                                            z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                                                            r15 = z13;
                                                                                            if (z13) {
                                                                                                i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                                                                r15 = i6;
                                                                                                if (i6 == c2312Wf3.i()) {
                                                                                                    set3.remove(str12);
                                                                                                    c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                                                                    str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                                                                    if (z10) {
                                                                                                        try {
                                                                                                            set3.add(str16);
                                                                                                        } catch (Throwable th4) {
                                                                                                            th = th4;
                                                                                                            r19 = c2544Yl4;
                                                                                                        }
                                                                                                    }
                                                                                                    int i12 = c2312Wf4.i();
                                                                                                    String str25 = c2312Wf4.g;
                                                                                                    StringBuilder sb3 = new StringBuilder(str4);
                                                                                                    sb3.append(i12);
                                                                                                    String str26 = str2;
                                                                                                    sb3.append(str26);
                                                                                                    sb3.append(str25);
                                                                                                    l(sb3.toString());
                                                                                                    str17 = c2312Wf4.c;
                                                                                                    int i13 = c2312Wf4.i();
                                                                                                    String str27 = c2312Wf4.e;
                                                                                                    String str28 = c2312Wf4.f;
                                                                                                    boolean z15 = c2312Wf4.j;
                                                                                                    C4513gj1 c4513gj3 = c2312Wf4.h;
                                                                                                    String str29 = c2312Wf4.g;
                                                                                                    c0649Gf2.T = r2;
                                                                                                    c0649Gf2.U = str16;
                                                                                                    c0649Gf2.V = c2312Wf4;
                                                                                                    r29 = r2;
                                                                                                    try {
                                                                                                        c0649Gf2.W = null;
                                                                                                        c0649Gf2.X = null;
                                                                                                        c0649Gf2.Y = null;
                                                                                                        c0649Gf2.Z = i5;
                                                                                                        c0649Gf2.c0 = 7;
                                                                                                        str14 = str26;
                                                                                                        objJ2 = c5730lH4.J(str17, i13, str27, str28, z15, c4513gj3, str29, c0649Gf2);
                                                                                                        if (objJ2 == xu) {
                                                                                                            return xu;
                                                                                                        }
                                                                                                        c2312Wf5 = c2312Wf4;
                                                                                                        i7 = i5;
                                                                                                        objM = objJ2;
                                                                                                        r16 = r29;
                                                                                                        r17 = str17;
                                                                                                        try {
                                                                                                            sf2 = (SF1) objM;
                                                                                                            i4 = i7;
                                                                                                            c2312Wf3 = c2312Wf5;
                                                                                                            str12 = str16;
                                                                                                            r5 = r16;
                                                                                                            r19 = r17;
                                                                                                        } catch (Throwable th5) {
                                                                                                            th = th5;
                                                                                                            r19 = c2544Yl4;
                                                                                                        }
                                                                                                    } catch (Throwable th6) {
                                                                                                        th = th6;
                                                                                                        r28 = r29;
                                                                                                        r19 = c2544Yl4;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            ?? r210 = r2;
                                                                                            str14 = str2;
                                                                                            i4 = i5;
                                                                                            sf2 = sf3;
                                                                                            r5 = r210;
                                                                                            r19 = r15;
                                                                                        } catch (Throwable th7) {
                                                                                            th = th7;
                                                                                            r28 = r2;
                                                                                        }
                                                                                    } else {
                                                                                        str14 = str2;
                                                                                        r5 = r11;
                                                                                        r19 = str11;
                                                                                    }
                                                                                    if (sf2 instanceof QF1) {
                                                                                        c9583zf2 = null;
                                                                                    } else if (sf2 instanceof OF1) {
                                                                                        c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                                                                    } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                                                        c9583zf2 = c9047xf4;
                                                                                    } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                                                        c9583zf2 = c9047xf5;
                                                                                    } else {
                                                                                        if (!(sf2 instanceof RF1)) {
                                                                                            throw new C6288nN();
                                                                                        }
                                                                                        c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                                                                    }
                                                                                    if (c9583zf2 != null) {
                                                                                        set3.remove(str12);
                                                                                        l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                                                        c0025Af2D = d(c9583zf2, c2312Wf3);
                                                                                        c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                                                                    } else {
                                                                                        C2544Yl2 c2544Yl6 = c2544Yl4;
                                                                                        c2544Yl6.i(C0129Bf2.a((C0129Bf2) c2544Yl6.getValue(), false, null, 0L, 5));
                                                                                        c(false);
                                                                                        int i14 = c2312Wf3.i();
                                                                                        String str30 = c2312Wf3.g;
                                                                                        boolean z16 = c2312Wf3.j;
                                                                                        c4513gj1 = c2312Wf3.h;
                                                                                        if (c4513gj1 != null || (str18 = c4513gj1.b) == null) {
                                                                                            str18 = "-";
                                                                                        }
                                                                                        l("move sent seq=" + i14 + " roll=" + i4 + str14 + str30 + " by_maya=" + z16 + " end=" + str18);
                                                                                        c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                                                        c2544Yl6.i(C0129Bf2.a((C0129Bf2) c2544Yl6.getValue(), false, null, 0L, 6));
                                                                                    }
                                                                                    r10 = r5;
                                                                                } else {
                                                                                    str13 = str10;
                                                                                    pf7 = pf3;
                                                                                }
                                                                                if (sf2 instanceof QF1) {
                                                                                    c9583zf2 = null;
                                                                                } else if (sf2 instanceof OF1) {
                                                                                    c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                                                                } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                                                    c9583zf2 = c9047xf4;
                                                                                } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                                                    c9583zf2 = c9047xf5;
                                                                                } else {
                                                                                    if (!(sf2 instanceof RF1)) {
                                                                                        throw new C6288nN();
                                                                                    }
                                                                                    c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                                                                }
                                                                                if (c9583zf2 != null) {
                                                                                    set3.remove(str12);
                                                                                    l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                                                    c0025Af2D = d(c9583zf2, c2312Wf3);
                                                                                    c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                                                                } else {
                                                                                    C2544Yl2 c2544Yl7 = c2544Yl4;
                                                                                    c2544Yl7.i(C0129Bf2.a((C0129Bf2) c2544Yl7.getValue(), false, null, 0L, 5));
                                                                                    c(false);
                                                                                    int i15 = c2312Wf3.i();
                                                                                    String str31 = c2312Wf3.g;
                                                                                    boolean z17 = c2312Wf3.j;
                                                                                    c4513gj1 = c2312Wf3.h;
                                                                                    if (c4513gj1 != null) {
                                                                                        str18 = "-";
                                                                                    } else {
                                                                                        str18 = "-";
                                                                                    }
                                                                                    l("move sent seq=" + i15 + " roll=" + i4 + str14 + str31 + " by_maya=" + z17 + " end=" + str18);
                                                                                    c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                                                    c2544Yl7.i(C0129Bf2.a((C0129Bf2) c2544Yl7.getValue(), false, null, 0L, 6));
                                                                                }
                                                                                r10 = r5;
                                                                            } catch (Throwable th8) {
                                                                                th = th8;
                                                                            }
                                                                            z12 = false;
                                                                            if (z12) {
                                                                                c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                                                c0649Gf2.T = r11;
                                                                                c0649Gf2.U = str11;
                                                                                c0649Gf2.V = c5730lH3;
                                                                                c0649Gf2.W = str12;
                                                                                c0649Gf2.X = sf2;
                                                                                c0649Gf2.Y = c2312Wf3;
                                                                                c0649Gf2.R = z11;
                                                                                c0649Gf2.S = z10;
                                                                                c0649Gf2.Z = i4;
                                                                                c0649Gf2.c0 = 6;
                                                                                if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                                                    return xu;
                                                                                }
                                                                                sf3 = sf2;
                                                                                i5 = i4;
                                                                                r2 = r11;
                                                                                c5730lH4 = c5730lH3;
                                                                                str15 = str11;
                                                                                abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                                                z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                                                r15 = z13;
                                                                                if (z13) {
                                                                                    i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                                                    r15 = i6;
                                                                                    if (i6 == c2312Wf3.i()) {
                                                                                        set3.remove(str12);
                                                                                        c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                                                        str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                                                        if (z10) {
                                                                                            set3.add(str16);
                                                                                        }
                                                                                        int i16 = c2312Wf4.i();
                                                                                        String str210 = c2312Wf4.g;
                                                                                        StringBuilder sb4 = new StringBuilder(str4);
                                                                                        sb4.append(i16);
                                                                                        String str211 = str2;
                                                                                        sb4.append(str211);
                                                                                        sb4.append(str210);
                                                                                        l(sb4.toString());
                                                                                        str17 = c2312Wf4.c;
                                                                                        int i17 = c2312Wf4.i();
                                                                                        String str212 = c2312Wf4.e;
                                                                                        String str213 = c2312Wf4.f;
                                                                                        boolean z18 = c2312Wf4.j;
                                                                                        C4513gj1 c4513gj4 = c2312Wf4.h;
                                                                                        String str214 = c2312Wf4.g;
                                                                                        c0649Gf2.T = r2;
                                                                                        c0649Gf2.U = str16;
                                                                                        c0649Gf2.V = c2312Wf4;
                                                                                        r29 = r2;
                                                                                        c0649Gf2.W = null;
                                                                                        c0649Gf2.X = null;
                                                                                        c0649Gf2.Y = null;
                                                                                        c0649Gf2.Z = i5;
                                                                                        c0649Gf2.c0 = 7;
                                                                                        str14 = str211;
                                                                                        objJ2 = c5730lH4.J(str17, i17, str212, str213, z18, c4513gj4, str214, c0649Gf2);
                                                                                        if (objJ2 == xu) {
                                                                                            return xu;
                                                                                        }
                                                                                        c2312Wf5 = c2312Wf4;
                                                                                        i7 = i5;
                                                                                        objM = objJ2;
                                                                                        r16 = r29;
                                                                                        r17 = str17;
                                                                                        sf2 = (SF1) objM;
                                                                                        i4 = i7;
                                                                                        c2312Wf3 = c2312Wf5;
                                                                                        str12 = str16;
                                                                                        r5 = r16;
                                                                                        r19 = r17;
                                                                                    }
                                                                                }
                                                                                ?? r211 = r2;
                                                                                str14 = str2;
                                                                                i4 = i5;
                                                                                sf2 = sf3;
                                                                                r5 = r211;
                                                                                r19 = r15;
                                                                            } else {
                                                                                str14 = str2;
                                                                                r5 = r11;
                                                                                r19 = str11;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            r19 = c2544Yl4;
                                                                        }
                                                                    } catch (Throwable th10) {
                                                                        th = th10;
                                                                    }
                                                                } catch (Throwable th11) {
                                                                    th = th11;
                                                                    r19 = c2544Yl4;
                                                                }
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                                r19 = c2544Yl5;
                                                            }
                                                            break;
                                                        } else {
                                                            try {
                                                                c0025Af2D = d(new C9315yf2(((C2416Xf2) abstractC7797t03F).c), null);
                                                                try {
                                                                    C0129Bf2 c0129Bf2A3 = C0129Bf2.a((C0129Bf2) c2544Yl2.getValue(), false, null, 0L, 6);
                                                                    c2544Yl2.getClass();
                                                                    c2544Yl2.j(null, c0129Bf2A3);
                                                                    r10 = r6;
                                                                } catch (Throwable th13) {
                                                                    th = th13;
                                                                    r7 = r6;
                                                                    ((C0772Hk1) r7).f(null);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th14) {
                                                                th = th14;
                                                                c2544Yl5 = c2544Yl2;
                                                            }
                                                        }
                                                    } catch (Throwable th15) {
                                                        th = th15;
                                                        r19 = c2544Yl2;
                                                    }
                                                    break;
                                                } catch (Throwable th16) {
                                                    th = th16;
                                                    r19 = c2544Yl5;
                                                }
                                                r19 = c2544Yl5;
                                                r19.i(C0129Bf2.a((C0129Bf2) r19.getValue(), false, null, 0L, 6));
                                                throw th;
                                            }
                                            c0025Af2D = d(new C9315yf2(i2), null);
                                            r10 = r18;
                                        }
                                        ((C0772Hk1) r10).f(null);
                                        return c0025Af2D;
                                    } catch (Throwable th17) {
                                        th = th17;
                                        r7 = r18;
                                        ((C0772Hk1) r7).f(null);
                                        throw th;
                                    }
                                case 1:
                                    boolean z19 = c0649Gf2.S;
                                    z3 = c0649Gf2.R;
                                    InterfaceC0460Ek1 interfaceC0460Ek1 = c0649Gf2.T;
                                    Gg3.i(objM);
                                    z4 = z19;
                                    r18 = interfaceC0460Ek1;
                                    context = e;
                                    if (context != null) {
                                        c5730lH1K = C5730lH1.Y.k(context);
                                    } else {
                                        c5730lH1K = null;
                                    }
                                    if (c5730lH1K == null) {
                                        c0025Af2D = d(c9047xf6, null);
                                        r10 = r18;
                                    } else {
                                        xi1 = ((C5998mH1) c5730lH1K.e.O.getValue()).a;
                                        if (xi1 != null) {
                                            str = xi1.a;
                                        } else {
                                            str = null;
                                        }
                                        if (str == null) {
                                            str = "";
                                        }
                                        c9047xf2 = c9047xf6;
                                        fw1 = (FW1) c5730lH1K.i.O.getValue();
                                        if (z3) {
                                            iE = AbstractC8333v03.e(fw1, str);
                                            if (iE == 0) {
                                                if (fw1.d()) {
                                                    iE = 7;
                                                } else {
                                                    iE = 0;
                                                }
                                            }
                                        } else {
                                            iE = AbstractC8333v03.e(fw1, str);
                                        }
                                        str2 = " turn=";
                                        i2 = iE;
                                        if (i2 != 0) {
                                            str3 = fw1.a;
                                            str4 = "resend after turn_left seq=";
                                            strJ = fw1.j(str);
                                            set = set4;
                                            C0129Bf2 c0129Bf2A4 = C0129Bf2.a((C0129Bf2) c2544Yl5.getValue(), true, null, 0L, 6);
                                            c2544Yl5.getClass();
                                            str5 = "#";
                                            c2544Yl5.j(null, c0129Bf2A4);
                                            numI = fw1.i(strJ);
                                            if (numI != null) {
                                                str6 = " seq=";
                                                iIntValue = numI.intValue();
                                                r6 = r18;
                                                c5730lH1 = c5730lH1K;
                                                c2544Yl2 = c2544Yl5;
                                            } else {
                                                c0649Gf2.T = r18;
                                                c0649Gf2.U = str;
                                                c0649Gf2.V = c5730lH1K;
                                                c0649Gf2.W = fw1;
                                                c0649Gf2.X = strJ;
                                                c0649Gf2.Y = numI;
                                                c0649Gf2.R = z3;
                                                c0649Gf2.S = z4;
                                                c0649Gf2.c0 = 2;
                                                objE = c5730lH1K.E(str3, c0649Gf2);
                                                if (objE == xu2) {
                                                    return xu2;
                                                }
                                                z5 = z4;
                                                objM = objE;
                                                num = numI;
                                                r18 = r18;
                                                r22 = r19;
                                                sf1 = (SF1) objM;
                                                c2544Yl2 = c2544Yl5;
                                                if (sf1 instanceof QF1) {
                                                    num4 = new Integer(((QF1) sf1).a.optInt("value", 0));
                                                    iIntValue4 = num4.intValue();
                                                    if (1 <= iIntValue4) {
                                                        num4 = null;
                                                    } else {
                                                        num4 = null;
                                                    }
                                                    if (num4 != null) {
                                                        c0649Gf2.T = r18;
                                                        c0649Gf2.U = str;
                                                        c0649Gf2.V = c5730lH1K;
                                                        c0649Gf2.W = fw1;
                                                        c0649Gf2.X = num;
                                                        c0649Gf2.Y = null;
                                                        c0649Gf2.R = z3;
                                                        c0649Gf2.S = z5;
                                                        c0649Gf2.c0 = 3;
                                                        objM = c1169Lf2.m(c5730lH1K, strJ, c0649Gf2);
                                                        if (objM == xu2) {
                                                            return xu2;
                                                        }
                                                        z7 = z3;
                                                        num5 = num;
                                                        r8 = r18;
                                                        r23 = r22;
                                                        num4 = (Integer) objM;
                                                        z4 = z5;
                                                        str6 = " seq=";
                                                        numI = num5;
                                                        z3 = z7;
                                                        r18 = r8;
                                                        r24 = r23;
                                                        if (num4 == null) {
                                                            iIntValue = num4.intValue();
                                                            r6 = r18;
                                                            c5730lH1 = c5730lH1K;
                                                        } else {
                                                            c2544Yl3 = c2544Yl2;
                                                            c0025Af2D = e(r24);
                                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                            r9 = r18;
                                                            c2544Yl3.i(c0129Bf2A);
                                                            r10 = r9;
                                                        }
                                                    } else {
                                                        z4 = z5;
                                                        str6 = " seq=";
                                                        r12 = r18;
                                                        r25 = r22;
                                                        numI = num;
                                                        r18 = r12;
                                                        r24 = r25;
                                                        if (num4 == null) {
                                                            iIntValue = num4.intValue();
                                                            r6 = r18;
                                                            c5730lH1 = c5730lH1K;
                                                        } else {
                                                            c2544Yl3 = c2544Yl2;
                                                            c0025Af2D = e(r24);
                                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                            r9 = r18;
                                                            c2544Yl3.i(c0129Bf2A);
                                                            r10 = r9;
                                                        }
                                                    }
                                                } else {
                                                    if (sf1 instanceof OF1) {
                                                        str6 = " seq=";
                                                        if (AbstractC2894ag3.b(((OF1) sf1).a, "already")) {
                                                            jSONObject = ((OF1) sf1).d;
                                                            if (jSONObject != null) {
                                                                num3 = new Integer(jSONObject.optInt("value", 0));
                                                                iIntValue2 = num3.intValue();
                                                                if (1 <= iIntValue2) {
                                                                    num3 = null;
                                                                } else {
                                                                    num3 = null;
                                                                }
                                                                if (num3 != null) {
                                                                    iIntValue3 = num3.intValue();
                                                                    r13 = r18;
                                                                    r26 = r22;
                                                                }
                                                                num4 = new Integer(iIntValue3);
                                                                z4 = z5;
                                                                r12 = r13;
                                                                r25 = r26;
                                                                numI = num;
                                                                r18 = r12;
                                                                r24 = r25;
                                                                if (num4 == null) {
                                                                    iIntValue = num4.intValue();
                                                                    r6 = r18;
                                                                    c5730lH1 = c5730lH1K;
                                                                } else {
                                                                    c2544Yl3 = c2544Yl2;
                                                                    c0025Af2D = e(r24);
                                                                    c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                    r9 = r18;
                                                                }
                                                            }
                                                            c0649Gf2.T = r18;
                                                            c0649Gf2.U = str;
                                                            c0649Gf2.V = c5730lH1K;
                                                            c0649Gf2.W = fw1;
                                                            c0649Gf2.X = num;
                                                            c0649Gf2.Y = null;
                                                            c0649Gf2.R = z3;
                                                            c0649Gf2.S = z5;
                                                            c0649Gf2.c0 = 4;
                                                            objM = c1169Lf2.m(c5730lH1K, strJ, c0649Gf2);
                                                            if (objM == xu2) {
                                                                return xu2;
                                                            }
                                                            z6 = z3;
                                                            num2 = num;
                                                            r14 = r18;
                                                            r27 = r22;
                                                            num6 = (Integer) objM;
                                                            if (num6 != null) {
                                                                iIntValue3 = num6.intValue();
                                                                num = num2;
                                                                z3 = z6;
                                                                r13 = r14;
                                                                r26 = r27;
                                                                num4 = new Integer(iIntValue3);
                                                                z4 = z5;
                                                                r12 = r13;
                                                                r25 = r26;
                                                                numI = num;
                                                                r18 = r12;
                                                                r24 = r25;
                                                                if (num4 == null) {
                                                                    iIntValue = num4.intValue();
                                                                    r6 = r18;
                                                                    c5730lH1 = c5730lH1K;
                                                                } else {
                                                                    c2544Yl3 = c2544Yl2;
                                                                    c0025Af2D = e(r24);
                                                                    c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                    r9 = r18;
                                                                }
                                                            } else {
                                                                c2544Yl3 = c2544Yl2;
                                                                c0025Af2D = e(r27);
                                                                c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                                r9 = r14;
                                                            }
                                                        } else {
                                                            c2544Yl3 = c2544Yl2;
                                                            c0025Af2D = e(new C9583zf2(((OF1) sf1).a));
                                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                            r9 = r18;
                                                        }
                                                    } else {
                                                        pf1 = pf5;
                                                        c9047xf3 = c9047xf2;
                                                        c2544Yl3 = c2544Yl2;
                                                        if (AbstractC2894ag3.b(sf1, pf7)) {
                                                            c0025Af2D = e(c9047xf3);
                                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                            r9 = r18;
                                                        } else if (AbstractC2894ag3.b(sf1, pf1)) {
                                                            c0025Af2D = e(c9047xf5);
                                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                            r9 = r18;
                                                        } else {
                                                            if (!(sf1 instanceof RF1)) {
                                                                throw new C6288nN();
                                                            }
                                                            c0025Af2D = e(new C9583zf2(((RF1) sf1).a));
                                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                            r9 = r18;
                                                        }
                                                    }
                                                    c2544Yl3.i(c0129Bf2A);
                                                    r10 = r9;
                                                }
                                            }
                                            str7 = str;
                                            z8 = z3;
                                            if (numI != null) {
                                                int i18 = fw1.f + 1;
                                                StringBuilder sb5 = new StringBuilder("resumed a drawn roll ");
                                                sb5.append(iIntValue);
                                                str8 = str6;
                                                sb5.append(str8);
                                                sb5.append(i18);
                                                l(sb5.toString());
                                                break;
                                            } else {
                                                str8 = str6;
                                            }
                                            fw2 = (FW1) c5730lH1.i.O.getValue();
                                            abstractC7797t03F = AbstractC8333v03.f(fw2, str7, iIntValue, z8);
                                            if (abstractC7797t03F instanceof C2416Xf2) {
                                                c2544Yl5 = c2544Yl2;
                                                c2312Wf2 = (C2312Wf2) abstractC7797t03F;
                                                String str110 = c2312Wf2.c;
                                                int i19 = c2312Wf2.d;
                                                StringBuilder sb6 = new StringBuilder();
                                                sb6.append(str110);
                                                String str215 = str5;
                                                sb6.append(str215);
                                                sb6.append(i19);
                                                string = sb6.toString();
                                                if (z4) {
                                                    set2 = set;
                                                    set2.add(string);
                                                } else {
                                                    set2 = set;
                                                }
                                                String str216 = c2312Wf2.c;
                                                int i110 = c2312Wf2.i();
                                                c2544Yl2 = c2544Yl5;
                                                String str217 = c2312Wf2.e;
                                                String str218 = c2312Wf2.f;
                                                boolean z110 = c2312Wf2.j;
                                                str9 = str8;
                                                C4513gj1 c4513gj5 = c2312Wf2.h;
                                                String str219 = c2312Wf2.g;
                                                c0649Gf2.T = r6;
                                                c0649Gf2.U = str7;
                                                c0649Gf2.V = c5730lH1;
                                                c0649Gf2.W = string;
                                                c0649Gf2.X = c2312Wf2;
                                                c0649Gf2.Y = fw2;
                                                c0649Gf2.R = z8;
                                                c0649Gf2.S = z4;
                                                c0649Gf2.Z = iIntValue;
                                                z9 = z4;
                                                c0649Gf2.c0 = 5;
                                                C5730lH1 c5730lH6 = c5730lH1;
                                                c2544Yl4 = c2544Yl2;
                                                c9047xf4 = c9047xf2;
                                                str10 = str215;
                                                set3 = set2;
                                                i3 = iIntValue;
                                                pf2 = pf5;
                                                xu = xu2;
                                                c5730lH2 = c5730lH1;
                                                pf3 = pf7;
                                                objJ = c5730lH6.J(str216, i110, str217, str218, z110, c4513gj5, str219, c0649Gf2);
                                                if (objJ == xu) {
                                                    return xu;
                                                }
                                                z10 = z9;
                                                r11 = r6;
                                                str11 = str7;
                                                z11 = z8;
                                                i4 = i3;
                                                str12 = string;
                                                c5730lH3 = c5730lH2;
                                                fw3 = fw2;
                                                c2312Wf3 = c2312Wf2;
                                                sf2 = (SF1) objJ;
                                                pf4 = pf2;
                                                if (sf2 instanceof OF1) {
                                                    of1 = (OF1) sf2;
                                                    pf7 = pf3;
                                                    str13 = str10;
                                                    if (!AbstractC2894ag3.b(of1.a, "bad_request")) {
                                                    }
                                                    if (z12) {
                                                        c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                        c0649Gf2.T = r11;
                                                        c0649Gf2.U = str11;
                                                        c0649Gf2.V = c5730lH3;
                                                        c0649Gf2.W = str12;
                                                        c0649Gf2.X = sf2;
                                                        c0649Gf2.Y = c2312Wf3;
                                                        c0649Gf2.R = z11;
                                                        c0649Gf2.S = z10;
                                                        c0649Gf2.Z = i4;
                                                        c0649Gf2.c0 = 6;
                                                        if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                            return xu;
                                                        }
                                                        sf3 = sf2;
                                                        i5 = i4;
                                                        r2 = r11;
                                                        c5730lH4 = c5730lH3;
                                                        str15 = str11;
                                                        abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                        z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                        r15 = z13;
                                                        if (z13) {
                                                            i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                            r15 = i6;
                                                            if (i6 == c2312Wf3.i()) {
                                                                set3.remove(str12);
                                                                c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                                str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                                if (z10) {
                                                                    set3.add(str16);
                                                                }
                                                                int i111 = c2312Wf4.i();
                                                                String str2110 = c2312Wf4.g;
                                                                StringBuilder sb7 = new StringBuilder(str4);
                                                                sb7.append(i111);
                                                                String str2111 = str2;
                                                                sb7.append(str2111);
                                                                sb7.append(str2110);
                                                                l(sb7.toString());
                                                                str17 = c2312Wf4.c;
                                                                int i112 = c2312Wf4.i();
                                                                String str2112 = c2312Wf4.e;
                                                                String str2113 = c2312Wf4.f;
                                                                boolean z111 = c2312Wf4.j;
                                                                C4513gj1 c4513gj6 = c2312Wf4.h;
                                                                String str2114 = c2312Wf4.g;
                                                                c0649Gf2.T = r2;
                                                                c0649Gf2.U = str16;
                                                                c0649Gf2.V = c2312Wf4;
                                                                r29 = r2;
                                                                c0649Gf2.W = null;
                                                                c0649Gf2.X = null;
                                                                c0649Gf2.Y = null;
                                                                c0649Gf2.Z = i5;
                                                                c0649Gf2.c0 = 7;
                                                                str14 = str2111;
                                                                objJ2 = c5730lH4.J(str17, i112, str2112, str2113, z111, c4513gj6, str2114, c0649Gf2);
                                                                if (objJ2 == xu) {
                                                                    return xu;
                                                                }
                                                                c2312Wf5 = c2312Wf4;
                                                                i7 = i5;
                                                                objM = objJ2;
                                                                r16 = r29;
                                                                r17 = str17;
                                                                sf2 = (SF1) objM;
                                                                i4 = i7;
                                                                c2312Wf3 = c2312Wf5;
                                                                str12 = str16;
                                                                r5 = r16;
                                                                r19 = r17;
                                                            }
                                                        }
                                                        ?? r212 = r2;
                                                        str14 = str2;
                                                        i4 = i5;
                                                        sf2 = sf3;
                                                        r5 = r212;
                                                        r19 = r15;
                                                    } else {
                                                        str14 = str2;
                                                        r5 = r11;
                                                        r19 = str11;
                                                    }
                                                    if (sf2 instanceof QF1) {
                                                        c9583zf2 = null;
                                                    } else if (sf2 instanceof OF1) {
                                                        c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                                    } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                        c9583zf2 = c9047xf4;
                                                    } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                        c9583zf2 = c9047xf5;
                                                    } else {
                                                        if (!(sf2 instanceof RF1)) {
                                                            throw new C6288nN();
                                                        }
                                                        c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                                    }
                                                    if (c9583zf2 != null) {
                                                        set3.remove(str12);
                                                        l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                        c0025Af2D = d(c9583zf2, c2312Wf3);
                                                        c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                                    } else {
                                                        C2544Yl2 c2544Yl8 = c2544Yl4;
                                                        c2544Yl8.i(C0129Bf2.a((C0129Bf2) c2544Yl8.getValue(), false, null, 0L, 5));
                                                        c(false);
                                                        int i113 = c2312Wf3.i();
                                                        String str32 = c2312Wf3.g;
                                                        boolean z112 = c2312Wf3.j;
                                                        c4513gj1 = c2312Wf3.h;
                                                        if (c4513gj1 != null) {
                                                            str18 = "-";
                                                        } else {
                                                            str18 = "-";
                                                        }
                                                        l("move sent seq=" + i113 + " roll=" + i4 + str14 + str32 + " by_maya=" + z112 + " end=" + str18);
                                                        c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                        c2544Yl8.i(C0129Bf2.a((C0129Bf2) c2544Yl8.getValue(), false, null, 0L, 6));
                                                    }
                                                    r10 = r5;
                                                } else {
                                                    str13 = str10;
                                                    pf7 = pf3;
                                                }
                                                z12 = false;
                                                if (z12) {
                                                    c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                    c0649Gf2.T = r11;
                                                    c0649Gf2.U = str11;
                                                    c0649Gf2.V = c5730lH3;
                                                    c0649Gf2.W = str12;
                                                    c0649Gf2.X = sf2;
                                                    c0649Gf2.Y = c2312Wf3;
                                                    c0649Gf2.R = z11;
                                                    c0649Gf2.S = z10;
                                                    c0649Gf2.Z = i4;
                                                    c0649Gf2.c0 = 6;
                                                    if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                        return xu;
                                                    }
                                                    sf3 = sf2;
                                                    i5 = i4;
                                                    r2 = r11;
                                                    c5730lH4 = c5730lH3;
                                                    str15 = str11;
                                                    abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                    z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                    r15 = z13;
                                                    if (z13) {
                                                        i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                        r15 = i6;
                                                        if (i6 == c2312Wf3.i()) {
                                                            set3.remove(str12);
                                                            c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                            str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                            if (z10) {
                                                                set3.add(str16);
                                                            }
                                                            int i114 = c2312Wf4.i();
                                                            String str2115 = c2312Wf4.g;
                                                            StringBuilder sb8 = new StringBuilder(str4);
                                                            sb8.append(i114);
                                                            String str2116 = str2;
                                                            sb8.append(str2116);
                                                            sb8.append(str2115);
                                                            l(sb8.toString());
                                                            str17 = c2312Wf4.c;
                                                            int i115 = c2312Wf4.i();
                                                            String str2117 = c2312Wf4.e;
                                                            String str2118 = c2312Wf4.f;
                                                            boolean z113 = c2312Wf4.j;
                                                            C4513gj1 c4513gj7 = c2312Wf4.h;
                                                            String str2119 = c2312Wf4.g;
                                                            c0649Gf2.T = r2;
                                                            c0649Gf2.U = str16;
                                                            c0649Gf2.V = c2312Wf4;
                                                            r29 = r2;
                                                            c0649Gf2.W = null;
                                                            c0649Gf2.X = null;
                                                            c0649Gf2.Y = null;
                                                            c0649Gf2.Z = i5;
                                                            c0649Gf2.c0 = 7;
                                                            str14 = str2116;
                                                            objJ2 = c5730lH4.J(str17, i115, str2117, str2118, z113, c4513gj7, str2119, c0649Gf2);
                                                            if (objJ2 == xu) {
                                                                return xu;
                                                            }
                                                            c2312Wf5 = c2312Wf4;
                                                            i7 = i5;
                                                            objM = objJ2;
                                                            r16 = r29;
                                                            r17 = str17;
                                                            sf2 = (SF1) objM;
                                                            i4 = i7;
                                                            c2312Wf3 = c2312Wf5;
                                                            str12 = str16;
                                                            r5 = r16;
                                                            r19 = r17;
                                                        }
                                                    }
                                                    ?? r213 = r2;
                                                    str14 = str2;
                                                    i4 = i5;
                                                    sf2 = sf3;
                                                    r5 = r213;
                                                    r19 = r15;
                                                } else {
                                                    str14 = str2;
                                                    r5 = r11;
                                                    r19 = str11;
                                                }
                                                if (sf2 instanceof QF1) {
                                                    c9583zf2 = null;
                                                } else if (sf2 instanceof OF1) {
                                                    c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                                } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                    c9583zf2 = c9047xf4;
                                                } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                    c9583zf2 = c9047xf5;
                                                } else {
                                                    if (!(sf2 instanceof RF1)) {
                                                        throw new C6288nN();
                                                    }
                                                    c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                                }
                                                if (c9583zf2 != null) {
                                                    set3.remove(str12);
                                                    l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                    c0025Af2D = d(c9583zf2, c2312Wf3);
                                                    c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                                } else {
                                                    C2544Yl2 c2544Yl9 = c2544Yl4;
                                                    c2544Yl9.i(C0129Bf2.a((C0129Bf2) c2544Yl9.getValue(), false, null, 0L, 5));
                                                    c(false);
                                                    int i116 = c2312Wf3.i();
                                                    String str33 = c2312Wf3.g;
                                                    boolean z114 = c2312Wf3.j;
                                                    c4513gj1 = c2312Wf3.h;
                                                    if (c4513gj1 != null) {
                                                        str18 = "-";
                                                    } else {
                                                        str18 = "-";
                                                    }
                                                    l("move sent seq=" + i116 + " roll=" + i4 + str14 + str33 + " by_maya=" + z114 + " end=" + str18);
                                                    c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                    c2544Yl9.i(C0129Bf2.a((C0129Bf2) c2544Yl9.getValue(), false, null, 0L, 6));
                                                }
                                                r10 = r5;
                                                break;
                                                break;
                                            } else {
                                                c0025Af2D = d(new C9315yf2(((C2416Xf2) abstractC7797t03F).c), null);
                                                C0129Bf2 c0129Bf2A5 = C0129Bf2.a((C0129Bf2) c2544Yl2.getValue(), false, null, 0L, 6);
                                                c2544Yl2.getClass();
                                                c2544Yl2.j(null, c0129Bf2A5);
                                                r10 = r6;
                                            }
                                            r19 = c2544Yl5;
                                            r19.i(C0129Bf2.a((C0129Bf2) r19.getValue(), false, null, 0L, 6));
                                            throw th;
                                        }
                                        c0025Af2D = d(new C9315yf2(i2), null);
                                        r10 = r18;
                                    }
                                    ((C0772Hk1) r10).f(null);
                                    return c0025Af2D;
                                case 2:
                                    boolean z20 = c0649Gf2.S;
                                    z3 = c0649Gf2.R;
                                    Integer num7 = (Integer) c0649Gf2.Y;
                                    String str34 = (String) c0649Gf2.X;
                                    FW1 fw4 = (FW1) c0649Gf2.W;
                                    C5730lH1 c5730lH7 = (C5730lH1) c0649Gf2.V;
                                    String str35 = c0649Gf2.U;
                                    InterfaceC0460Ek1 interfaceC0460Ek2 = c0649Gf2.T;
                                    Gg3.i(objM);
                                    str5 = "#";
                                    str2 = " turn=";
                                    set = set4;
                                    z5 = z20;
                                    num = num7;
                                    pf5 = pf5;
                                    str = str35;
                                    str4 = "resend after turn_left seq=";
                                    strJ = str34;
                                    r22 = r19;
                                    c5730lH1K = c5730lH7;
                                    c9047xf2 = c9047xf6;
                                    fw1 = fw4;
                                    r18 = interfaceC0460Ek2;
                                    sf1 = (SF1) objM;
                                    c2544Yl2 = c2544Yl5;
                                    if (sf1 instanceof QF1) {
                                        num4 = new Integer(((QF1) sf1).a.optInt("value", 0));
                                        iIntValue4 = num4.intValue();
                                        if (1 <= iIntValue4) {
                                            num4 = null;
                                        } else {
                                            num4 = null;
                                        }
                                        if (num4 != null) {
                                            z4 = z5;
                                            str6 = " seq=";
                                            r12 = r18;
                                            r25 = r22;
                                            numI = num;
                                            r18 = r12;
                                            r24 = r25;
                                            if (num4 == null) {
                                                c2544Yl3 = c2544Yl2;
                                                c0025Af2D = e(r24);
                                                c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                r9 = r18;
                                                c2544Yl3.i(c0129Bf2A);
                                                r10 = r9;
                                                ((C0772Hk1) r10).f(null);
                                                return c0025Af2D;
                                            }
                                            iIntValue = num4.intValue();
                                            r6 = r18;
                                            c5730lH1 = c5730lH1K;
                                            str7 = str;
                                            z8 = z3;
                                            if (numI != null) {
                                                int i117 = fw1.f + 1;
                                                StringBuilder sb9 = new StringBuilder("resumed a drawn roll ");
                                                sb9.append(iIntValue);
                                                str8 = str6;
                                                sb9.append(str8);
                                                sb9.append(i117);
                                                l(sb9.toString());
                                                break;
                                            } else {
                                                str8 = str6;
                                            }
                                            fw2 = (FW1) c5730lH1.i.O.getValue();
                                            abstractC7797t03F = AbstractC8333v03.f(fw2, str7, iIntValue, z8);
                                            if (abstractC7797t03F instanceof C2416Xf2) {
                                                c0025Af2D = d(new C9315yf2(((C2416Xf2) abstractC7797t03F).c), null);
                                                C0129Bf2 c0129Bf2A6 = C0129Bf2.a((C0129Bf2) c2544Yl2.getValue(), false, null, 0L, 6);
                                                c2544Yl2.getClass();
                                                c2544Yl2.j(null, c0129Bf2A6);
                                                r10 = r6;
                                                ((C0772Hk1) r10).f(null);
                                                return c0025Af2D;
                                            }
                                            c2544Yl5 = c2544Yl2;
                                            c2312Wf2 = (C2312Wf2) abstractC7797t03F;
                                            String str111 = c2312Wf2.c;
                                            int i118 = c2312Wf2.d;
                                            StringBuilder sb10 = new StringBuilder();
                                            sb10.append(str111);
                                            String str2120 = str5;
                                            sb10.append(str2120);
                                            sb10.append(i118);
                                            string = sb10.toString();
                                            if (z4) {
                                                set2 = set;
                                                set2.add(string);
                                                break;
                                            } else {
                                                set2 = set;
                                            }
                                            String str2121 = c2312Wf2.c;
                                            int i119 = c2312Wf2.i();
                                            c2544Yl2 = c2544Yl5;
                                            String str2122 = c2312Wf2.e;
                                            String str2123 = c2312Wf2.f;
                                            boolean z115 = c2312Wf2.j;
                                            str9 = str8;
                                            C4513gj1 c4513gj8 = c2312Wf2.h;
                                            String str2124 = c2312Wf2.g;
                                            c0649Gf2.T = r6;
                                            c0649Gf2.U = str7;
                                            c0649Gf2.V = c5730lH1;
                                            c0649Gf2.W = string;
                                            c0649Gf2.X = c2312Wf2;
                                            c0649Gf2.Y = fw2;
                                            c0649Gf2.R = z8;
                                            c0649Gf2.S = z4;
                                            c0649Gf2.Z = iIntValue;
                                            z9 = z4;
                                            c0649Gf2.c0 = 5;
                                            C5730lH1 c5730lH8 = c5730lH1;
                                            c2544Yl4 = c2544Yl2;
                                            c9047xf4 = c9047xf2;
                                            str10 = str2120;
                                            set3 = set2;
                                            i3 = iIntValue;
                                            pf2 = pf5;
                                            xu = xu2;
                                            c5730lH2 = c5730lH1;
                                            pf3 = pf7;
                                            objJ = c5730lH8.J(str2121, i119, str2122, str2123, z115, c4513gj8, str2124, c0649Gf2);
                                            if (objJ == xu) {
                                                return xu;
                                            }
                                            z10 = z9;
                                            r11 = r6;
                                            str11 = str7;
                                            z11 = z8;
                                            i4 = i3;
                                            str12 = string;
                                            c5730lH3 = c5730lH2;
                                            fw3 = fw2;
                                            c2312Wf3 = c2312Wf2;
                                            sf2 = (SF1) objJ;
                                            pf4 = pf2;
                                            if (sf2 instanceof OF1) {
                                                of1 = (OF1) sf2;
                                                pf7 = pf3;
                                                str13 = str10;
                                                if (!AbstractC2894ag3.b(of1.a, "bad_request")) {
                                                    break;
                                                }
                                                if (z12) {
                                                    c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                    c0649Gf2.T = r11;
                                                    c0649Gf2.U = str11;
                                                    c0649Gf2.V = c5730lH3;
                                                    c0649Gf2.W = str12;
                                                    c0649Gf2.X = sf2;
                                                    c0649Gf2.Y = c2312Wf3;
                                                    c0649Gf2.R = z11;
                                                    c0649Gf2.S = z10;
                                                    c0649Gf2.Z = i4;
                                                    c0649Gf2.c0 = 6;
                                                    if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                        return xu;
                                                    }
                                                    sf3 = sf2;
                                                    i5 = i4;
                                                    r2 = r11;
                                                    c5730lH4 = c5730lH3;
                                                    str15 = str11;
                                                    abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                    z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                    r15 = z13;
                                                    if (z13) {
                                                        i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                        r15 = i6;
                                                        if (i6 == c2312Wf3.i()) {
                                                            set3.remove(str12);
                                                            c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                            str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                            if (z10) {
                                                                set3.add(str16);
                                                            }
                                                            int i1110 = c2312Wf4.i();
                                                            String str21110 = c2312Wf4.g;
                                                            StringBuilder sb11 = new StringBuilder(str4);
                                                            sb11.append(i1110);
                                                            String str21111 = str2;
                                                            sb11.append(str21111);
                                                            sb11.append(str21110);
                                                            l(sb11.toString());
                                                            str17 = c2312Wf4.c;
                                                            int i1111 = c2312Wf4.i();
                                                            String str21112 = c2312Wf4.e;
                                                            String str21113 = c2312Wf4.f;
                                                            boolean z116 = c2312Wf4.j;
                                                            C4513gj1 c4513gj9 = c2312Wf4.h;
                                                            String str21114 = c2312Wf4.g;
                                                            c0649Gf2.T = r2;
                                                            c0649Gf2.U = str16;
                                                            c0649Gf2.V = c2312Wf4;
                                                            r29 = r2;
                                                            c0649Gf2.W = null;
                                                            c0649Gf2.X = null;
                                                            c0649Gf2.Y = null;
                                                            c0649Gf2.Z = i5;
                                                            c0649Gf2.c0 = 7;
                                                            str14 = str21111;
                                                            objJ2 = c5730lH4.J(str17, i1111, str21112, str21113, z116, c4513gj9, str21114, c0649Gf2);
                                                            if (objJ2 == xu) {
                                                                return xu;
                                                            }
                                                            c2312Wf5 = c2312Wf4;
                                                            i7 = i5;
                                                            objM = objJ2;
                                                            r16 = r29;
                                                            r17 = str17;
                                                            sf2 = (SF1) objM;
                                                            i4 = i7;
                                                            c2312Wf3 = c2312Wf5;
                                                            str12 = str16;
                                                            r5 = r16;
                                                            r19 = r17;
                                                        }
                                                    }
                                                    ?? r214 = r2;
                                                    str14 = str2;
                                                    i4 = i5;
                                                    sf2 = sf3;
                                                    r5 = r214;
                                                    r19 = r15;
                                                    break;
                                                } else {
                                                    str14 = str2;
                                                    r5 = r11;
                                                    r19 = str11;
                                                }
                                                if (sf2 instanceof QF1) {
                                                    c9583zf2 = null;
                                                } else if (sf2 instanceof OF1) {
                                                    c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                                } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                    c9583zf2 = c9047xf4;
                                                } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                    c9583zf2 = c9047xf5;
                                                } else {
                                                    if (!(sf2 instanceof RF1)) {
                                                        throw new C6288nN();
                                                    }
                                                    c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                                }
                                                if (c9583zf2 != null) {
                                                    set3.remove(str12);
                                                    l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                    c0025Af2D = d(c9583zf2, c2312Wf3);
                                                    c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                                } else {
                                                    C2544Yl2 c2544Yl10 = c2544Yl4;
                                                    c2544Yl10.i(C0129Bf2.a((C0129Bf2) c2544Yl10.getValue(), false, null, 0L, 5));
                                                    c(false);
                                                    int i1112 = c2312Wf3.i();
                                                    String str36 = c2312Wf3.g;
                                                    boolean z117 = c2312Wf3.j;
                                                    c4513gj1 = c2312Wf3.h;
                                                    if (c4513gj1 != null) {
                                                        str18 = "-";
                                                    } else {
                                                        str18 = "-";
                                                    }
                                                    l("move sent seq=" + i1112 + " roll=" + i4 + str14 + str36 + " by_maya=" + z117 + " end=" + str18);
                                                    c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                    c2544Yl10.i(C0129Bf2.a((C0129Bf2) c2544Yl10.getValue(), false, null, 0L, 6));
                                                }
                                                r10 = r5;
                                                ((C0772Hk1) r10).f(null);
                                                return c0025Af2D;
                                            }
                                            str13 = str10;
                                            pf7 = pf3;
                                            z12 = false;
                                            if (z12) {
                                                c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                c0649Gf2.T = r11;
                                                c0649Gf2.U = str11;
                                                c0649Gf2.V = c5730lH3;
                                                c0649Gf2.W = str12;
                                                c0649Gf2.X = sf2;
                                                c0649Gf2.Y = c2312Wf3;
                                                c0649Gf2.R = z11;
                                                c0649Gf2.S = z10;
                                                c0649Gf2.Z = i4;
                                                c0649Gf2.c0 = 6;
                                                if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                    return xu;
                                                }
                                                sf3 = sf2;
                                                i5 = i4;
                                                r2 = r11;
                                                c5730lH4 = c5730lH3;
                                                str15 = str11;
                                                abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                r15 = z13;
                                                if (z13) {
                                                    i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                    r15 = i6;
                                                    if (i6 == c2312Wf3.i()) {
                                                        set3.remove(str12);
                                                        c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                        str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                        if (z10) {
                                                            set3.add(str16);
                                                        }
                                                        int i1113 = c2312Wf4.i();
                                                        String str21115 = c2312Wf4.g;
                                                        StringBuilder sb12 = new StringBuilder(str4);
                                                        sb12.append(i1113);
                                                        String str21116 = str2;
                                                        sb12.append(str21116);
                                                        sb12.append(str21115);
                                                        l(sb12.toString());
                                                        str17 = c2312Wf4.c;
                                                        int i1114 = c2312Wf4.i();
                                                        String str21117 = c2312Wf4.e;
                                                        String str21118 = c2312Wf4.f;
                                                        boolean z118 = c2312Wf4.j;
                                                        C4513gj1 c4513gj10 = c2312Wf4.h;
                                                        String str21119 = c2312Wf4.g;
                                                        c0649Gf2.T = r2;
                                                        c0649Gf2.U = str16;
                                                        c0649Gf2.V = c2312Wf4;
                                                        r29 = r2;
                                                        c0649Gf2.W = null;
                                                        c0649Gf2.X = null;
                                                        c0649Gf2.Y = null;
                                                        c0649Gf2.Z = i5;
                                                        c0649Gf2.c0 = 7;
                                                        str14 = str21116;
                                                        objJ2 = c5730lH4.J(str17, i1114, str21117, str21118, z118, c4513gj10, str21119, c0649Gf2);
                                                        if (objJ2 == xu) {
                                                            return xu;
                                                        }
                                                        c2312Wf5 = c2312Wf4;
                                                        i7 = i5;
                                                        objM = objJ2;
                                                        r16 = r29;
                                                        r17 = str17;
                                                        sf2 = (SF1) objM;
                                                        i4 = i7;
                                                        c2312Wf3 = c2312Wf5;
                                                        str12 = str16;
                                                        r5 = r16;
                                                        r19 = r17;
                                                    }
                                                }
                                                ?? r215 = r2;
                                                str14 = str2;
                                                i4 = i5;
                                                sf2 = sf3;
                                                r5 = r215;
                                                r19 = r15;
                                                break;
                                            } else {
                                                str14 = str2;
                                                r5 = r11;
                                                r19 = str11;
                                            }
                                            if (sf2 instanceof QF1) {
                                                c9583zf2 = null;
                                            } else if (sf2 instanceof OF1) {
                                                c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                            } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                c9583zf2 = c9047xf4;
                                            } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                c9583zf2 = c9047xf5;
                                            } else {
                                                if (!(sf2 instanceof RF1)) {
                                                    throw new C6288nN();
                                                }
                                                c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                            }
                                            if (c9583zf2 != null) {
                                                set3.remove(str12);
                                                l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                c0025Af2D = d(c9583zf2, c2312Wf3);
                                                c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                            } else {
                                                C2544Yl2 c2544Yl11 = c2544Yl4;
                                                c2544Yl11.i(C0129Bf2.a((C0129Bf2) c2544Yl11.getValue(), false, null, 0L, 5));
                                                c(false);
                                                int i1115 = c2312Wf3.i();
                                                String str37 = c2312Wf3.g;
                                                boolean z119 = c2312Wf3.j;
                                                c4513gj1 = c2312Wf3.h;
                                                if (c4513gj1 != null) {
                                                    str18 = "-";
                                                } else {
                                                    str18 = "-";
                                                }
                                                l("move sent seq=" + i1115 + " roll=" + i4 + str14 + str37 + " by_maya=" + z119 + " end=" + str18);
                                                c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                c2544Yl11.i(C0129Bf2.a((C0129Bf2) c2544Yl11.getValue(), false, null, 0L, 6));
                                            }
                                            r10 = r5;
                                            ((C0772Hk1) r10).f(null);
                                            return c0025Af2D;
                                            r19 = c2544Yl5;
                                            r19.i(C0129Bf2.a((C0129Bf2) r19.getValue(), false, null, 0L, 6));
                                            throw th;
                                        }
                                        c0649Gf2.T = r18;
                                        c0649Gf2.U = str;
                                        c0649Gf2.V = c5730lH1K;
                                        c0649Gf2.W = fw1;
                                        c0649Gf2.X = num;
                                        c0649Gf2.Y = null;
                                        c0649Gf2.R = z3;
                                        c0649Gf2.S = z5;
                                        c0649Gf2.c0 = 3;
                                        objM = c1169Lf2.m(c5730lH1K, strJ, c0649Gf2);
                                        if (objM == xu2) {
                                            return xu2;
                                        }
                                        z7 = z3;
                                        num5 = num;
                                        r8 = r18;
                                        r23 = r22;
                                        num4 = (Integer) objM;
                                        z4 = z5;
                                        str6 = " seq=";
                                        numI = num5;
                                        z3 = z7;
                                        r18 = r8;
                                        r24 = r23;
                                        if (num4 == null) {
                                            c2544Yl3 = c2544Yl2;
                                            c0025Af2D = e(r24);
                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                            r9 = r18;
                                            c2544Yl3.i(c0129Bf2A);
                                            r10 = r9;
                                            ((C0772Hk1) r10).f(null);
                                            return c0025Af2D;
                                        }
                                        iIntValue = num4.intValue();
                                        r6 = r18;
                                        c5730lH1 = c5730lH1K;
                                        str7 = str;
                                        z8 = z3;
                                        if (numI != null) {
                                            int i1116 = fw1.f + 1;
                                            StringBuilder sb13 = new StringBuilder("resumed a drawn roll ");
                                            sb13.append(iIntValue);
                                            str8 = str6;
                                            sb13.append(str8);
                                            sb13.append(i1116);
                                            l(sb13.toString());
                                            break;
                                        } else {
                                            str8 = str6;
                                        }
                                        fw2 = (FW1) c5730lH1.i.O.getValue();
                                        abstractC7797t03F = AbstractC8333v03.f(fw2, str7, iIntValue, z8);
                                        if (abstractC7797t03F instanceof C2416Xf2) {
                                            c0025Af2D = d(new C9315yf2(((C2416Xf2) abstractC7797t03F).c), null);
                                            C0129Bf2 c0129Bf2A7 = C0129Bf2.a((C0129Bf2) c2544Yl2.getValue(), false, null, 0L, 6);
                                            c2544Yl2.getClass();
                                            c2544Yl2.j(null, c0129Bf2A7);
                                            r10 = r6;
                                            ((C0772Hk1) r10).f(null);
                                            return c0025Af2D;
                                        }
                                        c2544Yl5 = c2544Yl2;
                                        c2312Wf2 = (C2312Wf2) abstractC7797t03F;
                                        String str112 = c2312Wf2.c;
                                        int i1117 = c2312Wf2.d;
                                        StringBuilder sb14 = new StringBuilder();
                                        sb14.append(str112);
                                        String str2125 = str5;
                                        sb14.append(str2125);
                                        sb14.append(i1117);
                                        string = sb14.toString();
                                        if (z4) {
                                            set2 = set;
                                            set2.add(string);
                                            break;
                                        } else {
                                            set2 = set;
                                        }
                                        String str2126 = c2312Wf2.c;
                                        int i1118 = c2312Wf2.i();
                                        c2544Yl2 = c2544Yl5;
                                        String str2127 = c2312Wf2.e;
                                        String str2128 = c2312Wf2.f;
                                        boolean z1110 = c2312Wf2.j;
                                        str9 = str8;
                                        C4513gj1 c4513gj11 = c2312Wf2.h;
                                        String str2129 = c2312Wf2.g;
                                        c0649Gf2.T = r6;
                                        c0649Gf2.U = str7;
                                        c0649Gf2.V = c5730lH1;
                                        c0649Gf2.W = string;
                                        c0649Gf2.X = c2312Wf2;
                                        c0649Gf2.Y = fw2;
                                        c0649Gf2.R = z8;
                                        c0649Gf2.S = z4;
                                        c0649Gf2.Z = iIntValue;
                                        z9 = z4;
                                        c0649Gf2.c0 = 5;
                                        C5730lH1 c5730lH9 = c5730lH1;
                                        c2544Yl4 = c2544Yl2;
                                        c9047xf4 = c9047xf2;
                                        str10 = str2125;
                                        set3 = set2;
                                        i3 = iIntValue;
                                        pf2 = pf5;
                                        xu = xu2;
                                        c5730lH2 = c5730lH1;
                                        pf3 = pf7;
                                        objJ = c5730lH9.J(str2126, i1118, str2127, str2128, z1110, c4513gj11, str2129, c0649Gf2);
                                        if (objJ == xu) {
                                            return xu;
                                        }
                                        z10 = z9;
                                        r11 = r6;
                                        str11 = str7;
                                        z11 = z8;
                                        i4 = i3;
                                        str12 = string;
                                        c5730lH3 = c5730lH2;
                                        fw3 = fw2;
                                        c2312Wf3 = c2312Wf2;
                                        sf2 = (SF1) objJ;
                                        pf4 = pf2;
                                        if (sf2 instanceof OF1) {
                                            of1 = (OF1) sf2;
                                            pf7 = pf3;
                                            str13 = str10;
                                            if (!AbstractC2894ag3.b(of1.a, "bad_request")) {
                                                break;
                                            }
                                            if (z12) {
                                                c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                c0649Gf2.T = r11;
                                                c0649Gf2.U = str11;
                                                c0649Gf2.V = c5730lH3;
                                                c0649Gf2.W = str12;
                                                c0649Gf2.X = sf2;
                                                c0649Gf2.Y = c2312Wf3;
                                                c0649Gf2.R = z11;
                                                c0649Gf2.S = z10;
                                                c0649Gf2.Z = i4;
                                                c0649Gf2.c0 = 6;
                                                if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                    return xu;
                                                }
                                                sf3 = sf2;
                                                i5 = i4;
                                                r2 = r11;
                                                c5730lH4 = c5730lH3;
                                                str15 = str11;
                                                abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                r15 = z13;
                                                if (z13) {
                                                    i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                    r15 = i6;
                                                    if (i6 == c2312Wf3.i()) {
                                                        set3.remove(str12);
                                                        c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                        str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                        if (z10) {
                                                            set3.add(str16);
                                                        }
                                                        int i1119 = c2312Wf4.i();
                                                        String str211110 = c2312Wf4.g;
                                                        StringBuilder sb15 = new StringBuilder(str4);
                                                        sb15.append(i1119);
                                                        String str211111 = str2;
                                                        sb15.append(str211111);
                                                        sb15.append(str211110);
                                                        l(sb15.toString());
                                                        str17 = c2312Wf4.c;
                                                        int i11110 = c2312Wf4.i();
                                                        String str211112 = c2312Wf4.e;
                                                        String str211113 = c2312Wf4.f;
                                                        boolean z1111 = c2312Wf4.j;
                                                        C4513gj1 c4513gj12 = c2312Wf4.h;
                                                        String str211114 = c2312Wf4.g;
                                                        c0649Gf2.T = r2;
                                                        c0649Gf2.U = str16;
                                                        c0649Gf2.V = c2312Wf4;
                                                        r29 = r2;
                                                        c0649Gf2.W = null;
                                                        c0649Gf2.X = null;
                                                        c0649Gf2.Y = null;
                                                        c0649Gf2.Z = i5;
                                                        c0649Gf2.c0 = 7;
                                                        str14 = str211111;
                                                        objJ2 = c5730lH4.J(str17, i11110, str211112, str211113, z1111, c4513gj12, str211114, c0649Gf2);
                                                        if (objJ2 == xu) {
                                                            return xu;
                                                        }
                                                        c2312Wf5 = c2312Wf4;
                                                        i7 = i5;
                                                        objM = objJ2;
                                                        r16 = r29;
                                                        r17 = str17;
                                                        sf2 = (SF1) objM;
                                                        i4 = i7;
                                                        c2312Wf3 = c2312Wf5;
                                                        str12 = str16;
                                                        r5 = r16;
                                                        r19 = r17;
                                                    }
                                                }
                                                ?? r216 = r2;
                                                str14 = str2;
                                                i4 = i5;
                                                sf2 = sf3;
                                                r5 = r216;
                                                r19 = r15;
                                                break;
                                            } else {
                                                str14 = str2;
                                                r5 = r11;
                                                r19 = str11;
                                            }
                                            if (sf2 instanceof QF1) {
                                                c9583zf2 = null;
                                            } else if (sf2 instanceof OF1) {
                                                c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                            } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                c9583zf2 = c9047xf4;
                                            } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                c9583zf2 = c9047xf5;
                                            } else {
                                                if (!(sf2 instanceof RF1)) {
                                                    throw new C6288nN();
                                                }
                                                c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                            }
                                            if (c9583zf2 != null) {
                                                set3.remove(str12);
                                                l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                c0025Af2D = d(c9583zf2, c2312Wf3);
                                                c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                            } else {
                                                C2544Yl2 c2544Yl12 = c2544Yl4;
                                                c2544Yl12.i(C0129Bf2.a((C0129Bf2) c2544Yl12.getValue(), false, null, 0L, 5));
                                                c(false);
                                                int i11111 = c2312Wf3.i();
                                                String str38 = c2312Wf3.g;
                                                boolean z1112 = c2312Wf3.j;
                                                c4513gj1 = c2312Wf3.h;
                                                if (c4513gj1 != null) {
                                                    str18 = "-";
                                                } else {
                                                    str18 = "-";
                                                }
                                                l("move sent seq=" + i11111 + " roll=" + i4 + str14 + str38 + " by_maya=" + z1112 + " end=" + str18);
                                                c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                c2544Yl12.i(C0129Bf2.a((C0129Bf2) c2544Yl12.getValue(), false, null, 0L, 6));
                                            }
                                            r10 = r5;
                                            ((C0772Hk1) r10).f(null);
                                            return c0025Af2D;
                                        }
                                        str13 = str10;
                                        pf7 = pf3;
                                        z12 = false;
                                        if (z12) {
                                            c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                            c0649Gf2.T = r11;
                                            c0649Gf2.U = str11;
                                            c0649Gf2.V = c5730lH3;
                                            c0649Gf2.W = str12;
                                            c0649Gf2.X = sf2;
                                            c0649Gf2.Y = c2312Wf3;
                                            c0649Gf2.R = z11;
                                            c0649Gf2.S = z10;
                                            c0649Gf2.Z = i4;
                                            c0649Gf2.c0 = 6;
                                            if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                return xu;
                                            }
                                            sf3 = sf2;
                                            i5 = i4;
                                            r2 = r11;
                                            c5730lH4 = c5730lH3;
                                            str15 = str11;
                                            abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                            z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                            r15 = z13;
                                            if (z13) {
                                                i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                r15 = i6;
                                                if (i6 == c2312Wf3.i()) {
                                                    set3.remove(str12);
                                                    c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                    str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                    if (z10) {
                                                        set3.add(str16);
                                                    }
                                                    int i11112 = c2312Wf4.i();
                                                    String str211115 = c2312Wf4.g;
                                                    StringBuilder sb16 = new StringBuilder(str4);
                                                    sb16.append(i11112);
                                                    String str211116 = str2;
                                                    sb16.append(str211116);
                                                    sb16.append(str211115);
                                                    l(sb16.toString());
                                                    str17 = c2312Wf4.c;
                                                    int i11113 = c2312Wf4.i();
                                                    String str211117 = c2312Wf4.e;
                                                    String str211118 = c2312Wf4.f;
                                                    boolean z1113 = c2312Wf4.j;
                                                    C4513gj1 c4513gj13 = c2312Wf4.h;
                                                    String str211119 = c2312Wf4.g;
                                                    c0649Gf2.T = r2;
                                                    c0649Gf2.U = str16;
                                                    c0649Gf2.V = c2312Wf4;
                                                    r29 = r2;
                                                    c0649Gf2.W = null;
                                                    c0649Gf2.X = null;
                                                    c0649Gf2.Y = null;
                                                    c0649Gf2.Z = i5;
                                                    c0649Gf2.c0 = 7;
                                                    str14 = str211116;
                                                    objJ2 = c5730lH4.J(str17, i11113, str211117, str211118, z1113, c4513gj13, str211119, c0649Gf2);
                                                    if (objJ2 == xu) {
                                                        return xu;
                                                    }
                                                    c2312Wf5 = c2312Wf4;
                                                    i7 = i5;
                                                    objM = objJ2;
                                                    r16 = r29;
                                                    r17 = str17;
                                                    sf2 = (SF1) objM;
                                                    i4 = i7;
                                                    c2312Wf3 = c2312Wf5;
                                                    str12 = str16;
                                                    r5 = r16;
                                                    r19 = r17;
                                                }
                                            }
                                            ?? r217 = r2;
                                            str14 = str2;
                                            i4 = i5;
                                            sf2 = sf3;
                                            r5 = r217;
                                            r19 = r15;
                                            break;
                                        } else {
                                            str14 = str2;
                                            r5 = r11;
                                            r19 = str11;
                                        }
                                        if (sf2 instanceof QF1) {
                                            c9583zf2 = null;
                                        } else if (sf2 instanceof OF1) {
                                            c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                        } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                            c9583zf2 = c9047xf4;
                                        } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                            c9583zf2 = c9047xf5;
                                        } else {
                                            if (!(sf2 instanceof RF1)) {
                                                throw new C6288nN();
                                            }
                                            c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                        }
                                        if (c9583zf2 != null) {
                                            set3.remove(str12);
                                            l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                            c0025Af2D = d(c9583zf2, c2312Wf3);
                                            c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                        } else {
                                            C2544Yl2 c2544Yl13 = c2544Yl4;
                                            c2544Yl13.i(C0129Bf2.a((C0129Bf2) c2544Yl13.getValue(), false, null, 0L, 5));
                                            c(false);
                                            int i11114 = c2312Wf3.i();
                                            String str39 = c2312Wf3.g;
                                            boolean z1114 = c2312Wf3.j;
                                            c4513gj1 = c2312Wf3.h;
                                            if (c4513gj1 != null) {
                                                str18 = "-";
                                            } else {
                                                str18 = "-";
                                            }
                                            l("move sent seq=" + i11114 + " roll=" + i4 + str14 + str39 + " by_maya=" + z1114 + " end=" + str18);
                                            c0025Af2D = new C0025Af2(null, c2312Wf3);
                                            c2544Yl13.i(C0129Bf2.a((C0129Bf2) c2544Yl13.getValue(), false, null, 0L, 6));
                                        }
                                        r10 = r5;
                                        ((C0772Hk1) r10).f(null);
                                        return c0025Af2D;
                                        r19 = c2544Yl5;
                                        r19.i(C0129Bf2.a((C0129Bf2) r19.getValue(), false, null, 0L, 6));
                                        throw th;
                                    }
                                    if (sf1 instanceof OF1) {
                                        str6 = " seq=";
                                        if (AbstractC2894ag3.b(((OF1) sf1).a, "already")) {
                                            jSONObject = ((OF1) sf1).d;
                                            if (jSONObject != null) {
                                                num3 = new Integer(jSONObject.optInt("value", 0));
                                                iIntValue2 = num3.intValue();
                                                if (1 <= iIntValue2) {
                                                    num3 = null;
                                                } else {
                                                    num3 = null;
                                                }
                                                if (num3 != null) {
                                                    iIntValue3 = num3.intValue();
                                                    r13 = r18;
                                                    r26 = r22;
                                                }
                                                num4 = new Integer(iIntValue3);
                                                z4 = z5;
                                                r12 = r13;
                                                r25 = r26;
                                                numI = num;
                                                r18 = r12;
                                                r24 = r25;
                                                if (num4 == null) {
                                                    iIntValue = num4.intValue();
                                                    r6 = r18;
                                                    c5730lH1 = c5730lH1K;
                                                    str7 = str;
                                                    z8 = z3;
                                                    if (numI != null) {
                                                        int i11115 = fw1.f + 1;
                                                        StringBuilder sb17 = new StringBuilder("resumed a drawn roll ");
                                                        sb17.append(iIntValue);
                                                        str8 = str6;
                                                        sb17.append(str8);
                                                        sb17.append(i11115);
                                                        l(sb17.toString());
                                                        break;
                                                    } else {
                                                        str8 = str6;
                                                    }
                                                    fw2 = (FW1) c5730lH1.i.O.getValue();
                                                    abstractC7797t03F = AbstractC8333v03.f(fw2, str7, iIntValue, z8);
                                                    if (abstractC7797t03F instanceof C2416Xf2) {
                                                        c0025Af2D = d(new C9315yf2(((C2416Xf2) abstractC7797t03F).c), null);
                                                        C0129Bf2 c0129Bf2A8 = C0129Bf2.a((C0129Bf2) c2544Yl2.getValue(), false, null, 0L, 6);
                                                        c2544Yl2.getClass();
                                                        c2544Yl2.j(null, c0129Bf2A8);
                                                        r10 = r6;
                                                        ((C0772Hk1) r10).f(null);
                                                        return c0025Af2D;
                                                    }
                                                    c2544Yl5 = c2544Yl2;
                                                    c2312Wf2 = (C2312Wf2) abstractC7797t03F;
                                                    String str113 = c2312Wf2.c;
                                                    int i11116 = c2312Wf2.d;
                                                    StringBuilder sb18 = new StringBuilder();
                                                    sb18.append(str113);
                                                    String str21210 = str5;
                                                    sb18.append(str21210);
                                                    sb18.append(i11116);
                                                    string = sb18.toString();
                                                    if (z4) {
                                                        set2 = set;
                                                        set2.add(string);
                                                        break;
                                                    } else {
                                                        set2 = set;
                                                    }
                                                    String str21211 = c2312Wf2.c;
                                                    int i11117 = c2312Wf2.i();
                                                    c2544Yl2 = c2544Yl5;
                                                    String str21212 = c2312Wf2.e;
                                                    String str21213 = c2312Wf2.f;
                                                    boolean z1115 = c2312Wf2.j;
                                                    str9 = str8;
                                                    C4513gj1 c4513gj14 = c2312Wf2.h;
                                                    String str21214 = c2312Wf2.g;
                                                    c0649Gf2.T = r6;
                                                    c0649Gf2.U = str7;
                                                    c0649Gf2.V = c5730lH1;
                                                    c0649Gf2.W = string;
                                                    c0649Gf2.X = c2312Wf2;
                                                    c0649Gf2.Y = fw2;
                                                    c0649Gf2.R = z8;
                                                    c0649Gf2.S = z4;
                                                    c0649Gf2.Z = iIntValue;
                                                    z9 = z4;
                                                    c0649Gf2.c0 = 5;
                                                    C5730lH1 c5730lH10 = c5730lH1;
                                                    c2544Yl4 = c2544Yl2;
                                                    c9047xf4 = c9047xf2;
                                                    str10 = str21210;
                                                    set3 = set2;
                                                    i3 = iIntValue;
                                                    pf2 = pf5;
                                                    xu = xu2;
                                                    c5730lH2 = c5730lH1;
                                                    pf3 = pf7;
                                                    objJ = c5730lH10.J(str21211, i11117, str21212, str21213, z1115, c4513gj14, str21214, c0649Gf2);
                                                    if (objJ == xu) {
                                                        return xu;
                                                    }
                                                    z10 = z9;
                                                    r11 = r6;
                                                    str11 = str7;
                                                    z11 = z8;
                                                    i4 = i3;
                                                    str12 = string;
                                                    c5730lH3 = c5730lH2;
                                                    fw3 = fw2;
                                                    c2312Wf3 = c2312Wf2;
                                                    sf2 = (SF1) objJ;
                                                    pf4 = pf2;
                                                    if (sf2 instanceof OF1) {
                                                        of1 = (OF1) sf2;
                                                        pf7 = pf3;
                                                        str13 = str10;
                                                        if (!AbstractC2894ag3.b(of1.a, "bad_request")) {
                                                            break;
                                                        }
                                                        if (z12) {
                                                            c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                            c0649Gf2.T = r11;
                                                            c0649Gf2.U = str11;
                                                            c0649Gf2.V = c5730lH3;
                                                            c0649Gf2.W = str12;
                                                            c0649Gf2.X = sf2;
                                                            c0649Gf2.Y = c2312Wf3;
                                                            c0649Gf2.R = z11;
                                                            c0649Gf2.S = z10;
                                                            c0649Gf2.Z = i4;
                                                            c0649Gf2.c0 = 6;
                                                            if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                                return xu;
                                                            }
                                                            sf3 = sf2;
                                                            i5 = i4;
                                                            r2 = r11;
                                                            c5730lH4 = c5730lH3;
                                                            str15 = str11;
                                                            abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                            z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                            r15 = z13;
                                                            if (z13) {
                                                                i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                                r15 = i6;
                                                                if (i6 == c2312Wf3.i()) {
                                                                    set3.remove(str12);
                                                                    c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                                    str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                                    if (z10) {
                                                                        set3.add(str16);
                                                                    }
                                                                    int i11118 = c2312Wf4.i();
                                                                    String str2111110 = c2312Wf4.g;
                                                                    StringBuilder sb19 = new StringBuilder(str4);
                                                                    sb19.append(i11118);
                                                                    String str2111111 = str2;
                                                                    sb19.append(str2111111);
                                                                    sb19.append(str2111110);
                                                                    l(sb19.toString());
                                                                    str17 = c2312Wf4.c;
                                                                    int i11119 = c2312Wf4.i();
                                                                    String str2111112 = c2312Wf4.e;
                                                                    String str2111113 = c2312Wf4.f;
                                                                    boolean z1116 = c2312Wf4.j;
                                                                    C4513gj1 c4513gj15 = c2312Wf4.h;
                                                                    String str2111114 = c2312Wf4.g;
                                                                    c0649Gf2.T = r2;
                                                                    c0649Gf2.U = str16;
                                                                    c0649Gf2.V = c2312Wf4;
                                                                    r29 = r2;
                                                                    c0649Gf2.W = null;
                                                                    c0649Gf2.X = null;
                                                                    c0649Gf2.Y = null;
                                                                    c0649Gf2.Z = i5;
                                                                    c0649Gf2.c0 = 7;
                                                                    str14 = str2111111;
                                                                    objJ2 = c5730lH4.J(str17, i11119, str2111112, str2111113, z1116, c4513gj15, str2111114, c0649Gf2);
                                                                    if (objJ2 == xu) {
                                                                        return xu;
                                                                    }
                                                                    c2312Wf5 = c2312Wf4;
                                                                    i7 = i5;
                                                                    objM = objJ2;
                                                                    r16 = r29;
                                                                    r17 = str17;
                                                                    sf2 = (SF1) objM;
                                                                    i4 = i7;
                                                                    c2312Wf3 = c2312Wf5;
                                                                    str12 = str16;
                                                                    r5 = r16;
                                                                    r19 = r17;
                                                                }
                                                            }
                                                            ?? r218 = r2;
                                                            str14 = str2;
                                                            i4 = i5;
                                                            sf2 = sf3;
                                                            r5 = r218;
                                                            r19 = r15;
                                                            break;
                                                        } else {
                                                            str14 = str2;
                                                            r5 = r11;
                                                            r19 = str11;
                                                        }
                                                        if (sf2 instanceof QF1) {
                                                            c9583zf2 = null;
                                                        } else if (sf2 instanceof OF1) {
                                                            c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                                        } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                            c9583zf2 = c9047xf4;
                                                        } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                            c9583zf2 = c9047xf5;
                                                        } else {
                                                            if (!(sf2 instanceof RF1)) {
                                                                throw new C6288nN();
                                                            }
                                                            c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                                        }
                                                        if (c9583zf2 != null) {
                                                            set3.remove(str12);
                                                            l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                            c0025Af2D = d(c9583zf2, c2312Wf3);
                                                            c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                                        } else {
                                                            C2544Yl2 c2544Yl14 = c2544Yl4;
                                                            c2544Yl14.i(C0129Bf2.a((C0129Bf2) c2544Yl14.getValue(), false, null, 0L, 5));
                                                            c(false);
                                                            int i111110 = c2312Wf3.i();
                                                            String str310 = c2312Wf3.g;
                                                            boolean z1117 = c2312Wf3.j;
                                                            c4513gj1 = c2312Wf3.h;
                                                            if (c4513gj1 != null) {
                                                                str18 = "-";
                                                            } else {
                                                                str18 = "-";
                                                            }
                                                            l("move sent seq=" + i111110 + " roll=" + i4 + str14 + str310 + " by_maya=" + z1117 + " end=" + str18);
                                                            c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                            c2544Yl14.i(C0129Bf2.a((C0129Bf2) c2544Yl14.getValue(), false, null, 0L, 6));
                                                        }
                                                        r10 = r5;
                                                        ((C0772Hk1) r10).f(null);
                                                        return c0025Af2D;
                                                    }
                                                    str13 = str10;
                                                    pf7 = pf3;
                                                    z12 = false;
                                                    if (z12) {
                                                        c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                        c0649Gf2.T = r11;
                                                        c0649Gf2.U = str11;
                                                        c0649Gf2.V = c5730lH3;
                                                        c0649Gf2.W = str12;
                                                        c0649Gf2.X = sf2;
                                                        c0649Gf2.Y = c2312Wf3;
                                                        c0649Gf2.R = z11;
                                                        c0649Gf2.S = z10;
                                                        c0649Gf2.Z = i4;
                                                        c0649Gf2.c0 = 6;
                                                        if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                            return xu;
                                                        }
                                                        sf3 = sf2;
                                                        i5 = i4;
                                                        r2 = r11;
                                                        c5730lH4 = c5730lH3;
                                                        str15 = str11;
                                                        abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                        z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                        r15 = z13;
                                                        if (z13) {
                                                            i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                            r15 = i6;
                                                            if (i6 == c2312Wf3.i()) {
                                                                set3.remove(str12);
                                                                c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                                str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                                if (z10) {
                                                                    set3.add(str16);
                                                                }
                                                                int i111111 = c2312Wf4.i();
                                                                String str2111115 = c2312Wf4.g;
                                                                StringBuilder sb110 = new StringBuilder(str4);
                                                                sb110.append(i111111);
                                                                String str2111116 = str2;
                                                                sb110.append(str2111116);
                                                                sb110.append(str2111115);
                                                                l(sb110.toString());
                                                                str17 = c2312Wf4.c;
                                                                int i111112 = c2312Wf4.i();
                                                                String str2111117 = c2312Wf4.e;
                                                                String str2111118 = c2312Wf4.f;
                                                                boolean z1118 = c2312Wf4.j;
                                                                C4513gj1 c4513gj16 = c2312Wf4.h;
                                                                String str2111119 = c2312Wf4.g;
                                                                c0649Gf2.T = r2;
                                                                c0649Gf2.U = str16;
                                                                c0649Gf2.V = c2312Wf4;
                                                                r29 = r2;
                                                                c0649Gf2.W = null;
                                                                c0649Gf2.X = null;
                                                                c0649Gf2.Y = null;
                                                                c0649Gf2.Z = i5;
                                                                c0649Gf2.c0 = 7;
                                                                str14 = str2111116;
                                                                objJ2 = c5730lH4.J(str17, i111112, str2111117, str2111118, z1118, c4513gj16, str2111119, c0649Gf2);
                                                                if (objJ2 == xu) {
                                                                    return xu;
                                                                }
                                                                c2312Wf5 = c2312Wf4;
                                                                i7 = i5;
                                                                objM = objJ2;
                                                                r16 = r29;
                                                                r17 = str17;
                                                                sf2 = (SF1) objM;
                                                                i4 = i7;
                                                                c2312Wf3 = c2312Wf5;
                                                                str12 = str16;
                                                                r5 = r16;
                                                                r19 = r17;
                                                            }
                                                        }
                                                        ?? r219 = r2;
                                                        str14 = str2;
                                                        i4 = i5;
                                                        sf2 = sf3;
                                                        r5 = r219;
                                                        r19 = r15;
                                                        break;
                                                    } else {
                                                        str14 = str2;
                                                        r5 = r11;
                                                        r19 = str11;
                                                    }
                                                    if (sf2 instanceof QF1) {
                                                        c9583zf2 = null;
                                                    } else if (sf2 instanceof OF1) {
                                                        c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                                    } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                        c9583zf2 = c9047xf4;
                                                    } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                        c9583zf2 = c9047xf5;
                                                    } else {
                                                        if (!(sf2 instanceof RF1)) {
                                                            throw new C6288nN();
                                                        }
                                                        c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                                    }
                                                    if (c9583zf2 != null) {
                                                        set3.remove(str12);
                                                        l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                        c0025Af2D = d(c9583zf2, c2312Wf3);
                                                        c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                                    } else {
                                                        C2544Yl2 c2544Yl15 = c2544Yl4;
                                                        c2544Yl15.i(C0129Bf2.a((C0129Bf2) c2544Yl15.getValue(), false, null, 0L, 5));
                                                        c(false);
                                                        int i111113 = c2312Wf3.i();
                                                        String str311 = c2312Wf3.g;
                                                        boolean z1119 = c2312Wf3.j;
                                                        c4513gj1 = c2312Wf3.h;
                                                        if (c4513gj1 != null) {
                                                            str18 = "-";
                                                        } else {
                                                            str18 = "-";
                                                        }
                                                        l("move sent seq=" + i111113 + " roll=" + i4 + str14 + str311 + " by_maya=" + z1119 + " end=" + str18);
                                                        c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                        c2544Yl15.i(C0129Bf2.a((C0129Bf2) c2544Yl15.getValue(), false, null, 0L, 6));
                                                    }
                                                    r10 = r5;
                                                    ((C0772Hk1) r10).f(null);
                                                    return c0025Af2D;
                                                    r19 = c2544Yl5;
                                                    r19.i(C0129Bf2.a((C0129Bf2) r19.getValue(), false, null, 0L, 6));
                                                    throw th;
                                                }
                                                c2544Yl3 = c2544Yl2;
                                                c0025Af2D = e(r24);
                                                c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                r9 = r18;
                                            }
                                            c0649Gf2.T = r18;
                                            c0649Gf2.U = str;
                                            c0649Gf2.V = c5730lH1K;
                                            c0649Gf2.W = fw1;
                                            c0649Gf2.X = num;
                                            c0649Gf2.Y = null;
                                            c0649Gf2.R = z3;
                                            c0649Gf2.S = z5;
                                            c0649Gf2.c0 = 4;
                                            objM = c1169Lf2.m(c5730lH1K, strJ, c0649Gf2);
                                            if (objM == xu2) {
                                                return xu2;
                                            }
                                            z6 = z3;
                                            num2 = num;
                                            r14 = r18;
                                            r27 = r22;
                                            num6 = (Integer) objM;
                                            if (num6 != null) {
                                                iIntValue3 = num6.intValue();
                                                num = num2;
                                                z3 = z6;
                                                r13 = r14;
                                                r26 = r27;
                                                num4 = new Integer(iIntValue3);
                                                z4 = z5;
                                                r12 = r13;
                                                r25 = r26;
                                                numI = num;
                                                r18 = r12;
                                                r24 = r25;
                                                if (num4 == null) {
                                                    iIntValue = num4.intValue();
                                                    r6 = r18;
                                                    c5730lH1 = c5730lH1K;
                                                    str7 = str;
                                                    z8 = z3;
                                                    if (numI != null) {
                                                        int i111114 = fw1.f + 1;
                                                        StringBuilder sb111 = new StringBuilder("resumed a drawn roll ");
                                                        sb111.append(iIntValue);
                                                        str8 = str6;
                                                        sb111.append(str8);
                                                        sb111.append(i111114);
                                                        l(sb111.toString());
                                                        break;
                                                    } else {
                                                        str8 = str6;
                                                    }
                                                    fw2 = (FW1) c5730lH1.i.O.getValue();
                                                    abstractC7797t03F = AbstractC8333v03.f(fw2, str7, iIntValue, z8);
                                                    if (abstractC7797t03F instanceof C2416Xf2) {
                                                        c0025Af2D = d(new C9315yf2(((C2416Xf2) abstractC7797t03F).c), null);
                                                        C0129Bf2 c0129Bf2A9 = C0129Bf2.a((C0129Bf2) c2544Yl2.getValue(), false, null, 0L, 6);
                                                        c2544Yl2.getClass();
                                                        c2544Yl2.j(null, c0129Bf2A9);
                                                        r10 = r6;
                                                        ((C0772Hk1) r10).f(null);
                                                        return c0025Af2D;
                                                    }
                                                    c2544Yl5 = c2544Yl2;
                                                    c2312Wf2 = (C2312Wf2) abstractC7797t03F;
                                                    String str114 = c2312Wf2.c;
                                                    int i111115 = c2312Wf2.d;
                                                    StringBuilder sb112 = new StringBuilder();
                                                    sb112.append(str114);
                                                    String str21215 = str5;
                                                    sb112.append(str21215);
                                                    sb112.append(i111115);
                                                    string = sb112.toString();
                                                    if (z4) {
                                                        set2 = set;
                                                        set2.add(string);
                                                        break;
                                                    } else {
                                                        set2 = set;
                                                    }
                                                    String str21216 = c2312Wf2.c;
                                                    int i111116 = c2312Wf2.i();
                                                    c2544Yl2 = c2544Yl5;
                                                    String str21217 = c2312Wf2.e;
                                                    String str21218 = c2312Wf2.f;
                                                    boolean z11110 = c2312Wf2.j;
                                                    str9 = str8;
                                                    C4513gj1 c4513gj17 = c2312Wf2.h;
                                                    String str21219 = c2312Wf2.g;
                                                    c0649Gf2.T = r6;
                                                    c0649Gf2.U = str7;
                                                    c0649Gf2.V = c5730lH1;
                                                    c0649Gf2.W = string;
                                                    c0649Gf2.X = c2312Wf2;
                                                    c0649Gf2.Y = fw2;
                                                    c0649Gf2.R = z8;
                                                    c0649Gf2.S = z4;
                                                    c0649Gf2.Z = iIntValue;
                                                    z9 = z4;
                                                    c0649Gf2.c0 = 5;
                                                    C5730lH1 c5730lH11 = c5730lH1;
                                                    c2544Yl4 = c2544Yl2;
                                                    c9047xf4 = c9047xf2;
                                                    str10 = str21215;
                                                    set3 = set2;
                                                    i3 = iIntValue;
                                                    pf2 = pf5;
                                                    xu = xu2;
                                                    c5730lH2 = c5730lH1;
                                                    pf3 = pf7;
                                                    objJ = c5730lH11.J(str21216, i111116, str21217, str21218, z11110, c4513gj17, str21219, c0649Gf2);
                                                    if (objJ == xu) {
                                                        return xu;
                                                    }
                                                    z10 = z9;
                                                    r11 = r6;
                                                    str11 = str7;
                                                    z11 = z8;
                                                    i4 = i3;
                                                    str12 = string;
                                                    c5730lH3 = c5730lH2;
                                                    fw3 = fw2;
                                                    c2312Wf3 = c2312Wf2;
                                                    sf2 = (SF1) objJ;
                                                    pf4 = pf2;
                                                    if (sf2 instanceof OF1) {
                                                        of1 = (OF1) sf2;
                                                        pf7 = pf3;
                                                        str13 = str10;
                                                        if (!AbstractC2894ag3.b(of1.a, "bad_request")) {
                                                            break;
                                                        }
                                                        if (z12) {
                                                            c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                            c0649Gf2.T = r11;
                                                            c0649Gf2.U = str11;
                                                            c0649Gf2.V = c5730lH3;
                                                            c0649Gf2.W = str12;
                                                            c0649Gf2.X = sf2;
                                                            c0649Gf2.Y = c2312Wf3;
                                                            c0649Gf2.R = z11;
                                                            c0649Gf2.S = z10;
                                                            c0649Gf2.Z = i4;
                                                            c0649Gf2.c0 = 6;
                                                            if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                                return xu;
                                                            }
                                                            sf3 = sf2;
                                                            i5 = i4;
                                                            r2 = r11;
                                                            c5730lH4 = c5730lH3;
                                                            str15 = str11;
                                                            abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                            z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                            r15 = z13;
                                                            if (z13) {
                                                                i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                                r15 = i6;
                                                                if (i6 == c2312Wf3.i()) {
                                                                    set3.remove(str12);
                                                                    c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                                    str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                                    if (z10) {
                                                                        set3.add(str16);
                                                                    }
                                                                    int i111117 = c2312Wf4.i();
                                                                    String str21111110 = c2312Wf4.g;
                                                                    StringBuilder sb113 = new StringBuilder(str4);
                                                                    sb113.append(i111117);
                                                                    String str21111111 = str2;
                                                                    sb113.append(str21111111);
                                                                    sb113.append(str21111110);
                                                                    l(sb113.toString());
                                                                    str17 = c2312Wf4.c;
                                                                    int i111118 = c2312Wf4.i();
                                                                    String str21111112 = c2312Wf4.e;
                                                                    String str21111113 = c2312Wf4.f;
                                                                    boolean z11111 = c2312Wf4.j;
                                                                    C4513gj1 c4513gj18 = c2312Wf4.h;
                                                                    String str21111114 = c2312Wf4.g;
                                                                    c0649Gf2.T = r2;
                                                                    c0649Gf2.U = str16;
                                                                    c0649Gf2.V = c2312Wf4;
                                                                    r29 = r2;
                                                                    c0649Gf2.W = null;
                                                                    c0649Gf2.X = null;
                                                                    c0649Gf2.Y = null;
                                                                    c0649Gf2.Z = i5;
                                                                    c0649Gf2.c0 = 7;
                                                                    str14 = str21111111;
                                                                    objJ2 = c5730lH4.J(str17, i111118, str21111112, str21111113, z11111, c4513gj18, str21111114, c0649Gf2);
                                                                    if (objJ2 == xu) {
                                                                        return xu;
                                                                    }
                                                                    c2312Wf5 = c2312Wf4;
                                                                    i7 = i5;
                                                                    objM = objJ2;
                                                                    r16 = r29;
                                                                    r17 = str17;
                                                                    sf2 = (SF1) objM;
                                                                    i4 = i7;
                                                                    c2312Wf3 = c2312Wf5;
                                                                    str12 = str16;
                                                                    r5 = r16;
                                                                    r19 = r17;
                                                                }
                                                            }
                                                            ?? r2110 = r2;
                                                            str14 = str2;
                                                            i4 = i5;
                                                            sf2 = sf3;
                                                            r5 = r2110;
                                                            r19 = r15;
                                                            break;
                                                        } else {
                                                            str14 = str2;
                                                            r5 = r11;
                                                            r19 = str11;
                                                        }
                                                        if (sf2 instanceof QF1) {
                                                            c9583zf2 = null;
                                                        } else if (sf2 instanceof OF1) {
                                                            c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                                        } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                            c9583zf2 = c9047xf4;
                                                        } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                            c9583zf2 = c9047xf5;
                                                        } else {
                                                            if (!(sf2 instanceof RF1)) {
                                                                throw new C6288nN();
                                                            }
                                                            c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                                        }
                                                        if (c9583zf2 != null) {
                                                            set3.remove(str12);
                                                            l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                            c0025Af2D = d(c9583zf2, c2312Wf3);
                                                            c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                                        } else {
                                                            C2544Yl2 c2544Yl16 = c2544Yl4;
                                                            c2544Yl16.i(C0129Bf2.a((C0129Bf2) c2544Yl16.getValue(), false, null, 0L, 5));
                                                            c(false);
                                                            int i111119 = c2312Wf3.i();
                                                            String str312 = c2312Wf3.g;
                                                            boolean z11112 = c2312Wf3.j;
                                                            c4513gj1 = c2312Wf3.h;
                                                            if (c4513gj1 != null) {
                                                                str18 = "-";
                                                            } else {
                                                                str18 = "-";
                                                            }
                                                            l("move sent seq=" + i111119 + " roll=" + i4 + str14 + str312 + " by_maya=" + z11112 + " end=" + str18);
                                                            c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                            c2544Yl16.i(C0129Bf2.a((C0129Bf2) c2544Yl16.getValue(), false, null, 0L, 6));
                                                        }
                                                        r10 = r5;
                                                        ((C0772Hk1) r10).f(null);
                                                        return c0025Af2D;
                                                    }
                                                    str13 = str10;
                                                    pf7 = pf3;
                                                    z12 = false;
                                                    if (z12) {
                                                        c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                        c0649Gf2.T = r11;
                                                        c0649Gf2.U = str11;
                                                        c0649Gf2.V = c5730lH3;
                                                        c0649Gf2.W = str12;
                                                        c0649Gf2.X = sf2;
                                                        c0649Gf2.Y = c2312Wf3;
                                                        c0649Gf2.R = z11;
                                                        c0649Gf2.S = z10;
                                                        c0649Gf2.Z = i4;
                                                        c0649Gf2.c0 = 6;
                                                        if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                            return xu;
                                                        }
                                                        sf3 = sf2;
                                                        i5 = i4;
                                                        r2 = r11;
                                                        c5730lH4 = c5730lH3;
                                                        str15 = str11;
                                                        abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                        z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                        r15 = z13;
                                                        if (z13) {
                                                            i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                            r15 = i6;
                                                            if (i6 == c2312Wf3.i()) {
                                                                set3.remove(str12);
                                                                c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                                str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                                if (z10) {
                                                                    set3.add(str16);
                                                                }
                                                                int i1111110 = c2312Wf4.i();
                                                                String str21111115 = c2312Wf4.g;
                                                                StringBuilder sb114 = new StringBuilder(str4);
                                                                sb114.append(i1111110);
                                                                String str21111116 = str2;
                                                                sb114.append(str21111116);
                                                                sb114.append(str21111115);
                                                                l(sb114.toString());
                                                                str17 = c2312Wf4.c;
                                                                int i1111111 = c2312Wf4.i();
                                                                String str21111117 = c2312Wf4.e;
                                                                String str21111118 = c2312Wf4.f;
                                                                boolean z11113 = c2312Wf4.j;
                                                                C4513gj1 c4513gj19 = c2312Wf4.h;
                                                                String str21111119 = c2312Wf4.g;
                                                                c0649Gf2.T = r2;
                                                                c0649Gf2.U = str16;
                                                                c0649Gf2.V = c2312Wf4;
                                                                r29 = r2;
                                                                c0649Gf2.W = null;
                                                                c0649Gf2.X = null;
                                                                c0649Gf2.Y = null;
                                                                c0649Gf2.Z = i5;
                                                                c0649Gf2.c0 = 7;
                                                                str14 = str21111116;
                                                                objJ2 = c5730lH4.J(str17, i1111111, str21111117, str21111118, z11113, c4513gj19, str21111119, c0649Gf2);
                                                                if (objJ2 == xu) {
                                                                    return xu;
                                                                }
                                                                c2312Wf5 = c2312Wf4;
                                                                i7 = i5;
                                                                objM = objJ2;
                                                                r16 = r29;
                                                                r17 = str17;
                                                                sf2 = (SF1) objM;
                                                                i4 = i7;
                                                                c2312Wf3 = c2312Wf5;
                                                                str12 = str16;
                                                                r5 = r16;
                                                                r19 = r17;
                                                            }
                                                        }
                                                        ?? r2111 = r2;
                                                        str14 = str2;
                                                        i4 = i5;
                                                        sf2 = sf3;
                                                        r5 = r2111;
                                                        r19 = r15;
                                                        break;
                                                    } else {
                                                        str14 = str2;
                                                        r5 = r11;
                                                        r19 = str11;
                                                    }
                                                    if (sf2 instanceof QF1) {
                                                        c9583zf2 = null;
                                                    } else if (sf2 instanceof OF1) {
                                                        c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                                    } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                        c9583zf2 = c9047xf4;
                                                    } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                        c9583zf2 = c9047xf5;
                                                    } else {
                                                        if (!(sf2 instanceof RF1)) {
                                                            throw new C6288nN();
                                                        }
                                                        c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                                    }
                                                    if (c9583zf2 != null) {
                                                        set3.remove(str12);
                                                        l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                        c0025Af2D = d(c9583zf2, c2312Wf3);
                                                        c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                                    } else {
                                                        C2544Yl2 c2544Yl17 = c2544Yl4;
                                                        c2544Yl17.i(C0129Bf2.a((C0129Bf2) c2544Yl17.getValue(), false, null, 0L, 5));
                                                        c(false);
                                                        int i1111112 = c2312Wf3.i();
                                                        String str313 = c2312Wf3.g;
                                                        boolean z11114 = c2312Wf3.j;
                                                        c4513gj1 = c2312Wf3.h;
                                                        if (c4513gj1 != null) {
                                                            str18 = "-";
                                                        } else {
                                                            str18 = "-";
                                                        }
                                                        l("move sent seq=" + i1111112 + " roll=" + i4 + str14 + str313 + " by_maya=" + z11114 + " end=" + str18);
                                                        c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                        c2544Yl17.i(C0129Bf2.a((C0129Bf2) c2544Yl17.getValue(), false, null, 0L, 6));
                                                    }
                                                    r10 = r5;
                                                    ((C0772Hk1) r10).f(null);
                                                    return c0025Af2D;
                                                    r19 = c2544Yl5;
                                                    r19.i(C0129Bf2.a((C0129Bf2) r19.getValue(), false, null, 0L, 6));
                                                    throw th;
                                                }
                                                c2544Yl3 = c2544Yl2;
                                                c0025Af2D = e(r24);
                                                c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                r9 = r18;
                                            } else {
                                                c2544Yl3 = c2544Yl2;
                                                c0025Af2D = e(r27);
                                                c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                                r9 = r14;
                                            }
                                        } else {
                                            c2544Yl3 = c2544Yl2;
                                            c0025Af2D = e(new C9583zf2(((OF1) sf1).a));
                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                            r9 = r18;
                                        }
                                    } else {
                                        pf1 = pf5;
                                        c9047xf3 = c9047xf2;
                                        c2544Yl3 = c2544Yl2;
                                        if (AbstractC2894ag3.b(sf1, pf7)) {
                                            c0025Af2D = e(c9047xf3);
                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                            r9 = r18;
                                        } else if (AbstractC2894ag3.b(sf1, pf1)) {
                                            c0025Af2D = e(c9047xf5);
                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                            r9 = r18;
                                        } else {
                                            if (!(sf1 instanceof RF1)) {
                                                throw new C6288nN();
                                            }
                                            c0025Af2D = e(new C9583zf2(((RF1) sf1).a));
                                            c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                            r9 = r18;
                                        }
                                    }
                                    c2544Yl3.i(c0129Bf2A);
                                    r10 = r9;
                                    ((C0772Hk1) r10).f(null);
                                    return c0025Af2D;
                                case 3:
                                    boolean z21 = c0649Gf2.S;
                                    z7 = c0649Gf2.R;
                                    num5 = (Integer) c0649Gf2.X;
                                    FW1 fw5 = (FW1) c0649Gf2.W;
                                    C5730lH1 c5730lH12 = (C5730lH1) c0649Gf2.V;
                                    String str40 = c0649Gf2.U;
                                    InterfaceC0460Ek1 interfaceC0460Ek3 = c0649Gf2.T;
                                    Gg3.i(objM);
                                    str5 = "#";
                                    str4 = "resend after turn_left seq=";
                                    str2 = " turn=";
                                    c2544Yl2 = c2544Yl5;
                                    c9047xf2 = c9047xf6;
                                    set = set4;
                                    z5 = z21;
                                    fw1 = fw5;
                                    pf5 = pf5;
                                    str = str40;
                                    r23 = r19;
                                    c5730lH1K = c5730lH12;
                                    r8 = interfaceC0460Ek3;
                                    num4 = (Integer) objM;
                                    z4 = z5;
                                    str6 = " seq=";
                                    numI = num5;
                                    z3 = z7;
                                    r18 = r8;
                                    r24 = r23;
                                    if (num4 == null) {
                                        c2544Yl3 = c2544Yl2;
                                        c0025Af2D = e(r24);
                                        c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                        r9 = r18;
                                        c2544Yl3.i(c0129Bf2A);
                                        r10 = r9;
                                        ((C0772Hk1) r10).f(null);
                                        return c0025Af2D;
                                    }
                                    iIntValue = num4.intValue();
                                    r6 = r18;
                                    c5730lH1 = c5730lH1K;
                                    str7 = str;
                                    z8 = z3;
                                    if (numI != null) {
                                        int i1111113 = fw1.f + 1;
                                        StringBuilder sb115 = new StringBuilder("resumed a drawn roll ");
                                        sb115.append(iIntValue);
                                        str8 = str6;
                                        sb115.append(str8);
                                        sb115.append(i1111113);
                                        l(sb115.toString());
                                        break;
                                    } else {
                                        str8 = str6;
                                    }
                                    fw2 = (FW1) c5730lH1.i.O.getValue();
                                    abstractC7797t03F = AbstractC8333v03.f(fw2, str7, iIntValue, z8);
                                    if (abstractC7797t03F instanceof C2416Xf2) {
                                        c0025Af2D = d(new C9315yf2(((C2416Xf2) abstractC7797t03F).c), null);
                                        C0129Bf2 c0129Bf2A10 = C0129Bf2.a((C0129Bf2) c2544Yl2.getValue(), false, null, 0L, 6);
                                        c2544Yl2.getClass();
                                        c2544Yl2.j(null, c0129Bf2A10);
                                        r10 = r6;
                                        ((C0772Hk1) r10).f(null);
                                        return c0025Af2D;
                                    }
                                    c2544Yl5 = c2544Yl2;
                                    c2312Wf2 = (C2312Wf2) abstractC7797t03F;
                                    String str115 = c2312Wf2.c;
                                    int i1111114 = c2312Wf2.d;
                                    StringBuilder sb116 = new StringBuilder();
                                    sb116.append(str115);
                                    String str212110 = str5;
                                    sb116.append(str212110);
                                    sb116.append(i1111114);
                                    string = sb116.toString();
                                    if (z4) {
                                        set2 = set;
                                        set2.add(string);
                                        break;
                                    } else {
                                        set2 = set;
                                    }
                                    String str212111 = c2312Wf2.c;
                                    int i1111115 = c2312Wf2.i();
                                    c2544Yl2 = c2544Yl5;
                                    String str212112 = c2312Wf2.e;
                                    String str212113 = c2312Wf2.f;
                                    boolean z11115 = c2312Wf2.j;
                                    str9 = str8;
                                    C4513gj1 c4513gj110 = c2312Wf2.h;
                                    String str212114 = c2312Wf2.g;
                                    c0649Gf2.T = r6;
                                    c0649Gf2.U = str7;
                                    c0649Gf2.V = c5730lH1;
                                    c0649Gf2.W = string;
                                    c0649Gf2.X = c2312Wf2;
                                    c0649Gf2.Y = fw2;
                                    c0649Gf2.R = z8;
                                    c0649Gf2.S = z4;
                                    c0649Gf2.Z = iIntValue;
                                    z9 = z4;
                                    c0649Gf2.c0 = 5;
                                    C5730lH1 c5730lH13 = c5730lH1;
                                    c2544Yl4 = c2544Yl2;
                                    c9047xf4 = c9047xf2;
                                    str10 = str212110;
                                    set3 = set2;
                                    i3 = iIntValue;
                                    pf2 = pf5;
                                    xu = xu2;
                                    c5730lH2 = c5730lH1;
                                    pf3 = pf7;
                                    objJ = c5730lH13.J(str212111, i1111115, str212112, str212113, z11115, c4513gj110, str212114, c0649Gf2);
                                    if (objJ == xu) {
                                        return xu;
                                    }
                                    z10 = z9;
                                    r11 = r6;
                                    str11 = str7;
                                    z11 = z8;
                                    i4 = i3;
                                    str12 = string;
                                    c5730lH3 = c5730lH2;
                                    fw3 = fw2;
                                    c2312Wf3 = c2312Wf2;
                                    sf2 = (SF1) objJ;
                                    pf4 = pf2;
                                    if (sf2 instanceof OF1) {
                                        of1 = (OF1) sf2;
                                        pf7 = pf3;
                                        str13 = str10;
                                        if (!AbstractC2894ag3.b(of1.a, "bad_request")) {
                                            break;
                                        }
                                        if (z12) {
                                            c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                            c0649Gf2.T = r11;
                                            c0649Gf2.U = str11;
                                            c0649Gf2.V = c5730lH3;
                                            c0649Gf2.W = str12;
                                            c0649Gf2.X = sf2;
                                            c0649Gf2.Y = c2312Wf3;
                                            c0649Gf2.R = z11;
                                            c0649Gf2.S = z10;
                                            c0649Gf2.Z = i4;
                                            c0649Gf2.c0 = 6;
                                            if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                return xu;
                                            }
                                            sf3 = sf2;
                                            i5 = i4;
                                            r2 = r11;
                                            c5730lH4 = c5730lH3;
                                            str15 = str11;
                                            abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                            z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                            r15 = z13;
                                            if (z13) {
                                                i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                r15 = i6;
                                                if (i6 == c2312Wf3.i()) {
                                                    set3.remove(str12);
                                                    c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                    str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                    if (z10) {
                                                        set3.add(str16);
                                                    }
                                                    int i1111116 = c2312Wf4.i();
                                                    String str211111110 = c2312Wf4.g;
                                                    StringBuilder sb117 = new StringBuilder(str4);
                                                    sb117.append(i1111116);
                                                    String str211111111 = str2;
                                                    sb117.append(str211111111);
                                                    sb117.append(str211111110);
                                                    l(sb117.toString());
                                                    str17 = c2312Wf4.c;
                                                    int i1111117 = c2312Wf4.i();
                                                    String str211111112 = c2312Wf4.e;
                                                    String str211111113 = c2312Wf4.f;
                                                    boolean z11116 = c2312Wf4.j;
                                                    C4513gj1 c4513gj111 = c2312Wf4.h;
                                                    String str211111114 = c2312Wf4.g;
                                                    c0649Gf2.T = r2;
                                                    c0649Gf2.U = str16;
                                                    c0649Gf2.V = c2312Wf4;
                                                    r29 = r2;
                                                    c0649Gf2.W = null;
                                                    c0649Gf2.X = null;
                                                    c0649Gf2.Y = null;
                                                    c0649Gf2.Z = i5;
                                                    c0649Gf2.c0 = 7;
                                                    str14 = str211111111;
                                                    objJ2 = c5730lH4.J(str17, i1111117, str211111112, str211111113, z11116, c4513gj111, str211111114, c0649Gf2);
                                                    if (objJ2 == xu) {
                                                        return xu;
                                                    }
                                                    c2312Wf5 = c2312Wf4;
                                                    i7 = i5;
                                                    objM = objJ2;
                                                    r16 = r29;
                                                    r17 = str17;
                                                    sf2 = (SF1) objM;
                                                    i4 = i7;
                                                    c2312Wf3 = c2312Wf5;
                                                    str12 = str16;
                                                    r5 = r16;
                                                    r19 = r17;
                                                }
                                            }
                                            ?? r2112 = r2;
                                            str14 = str2;
                                            i4 = i5;
                                            sf2 = sf3;
                                            r5 = r2112;
                                            r19 = r15;
                                            break;
                                        } else {
                                            str14 = str2;
                                            r5 = r11;
                                            r19 = str11;
                                        }
                                        if (sf2 instanceof QF1) {
                                            c9583zf2 = null;
                                        } else if (sf2 instanceof OF1) {
                                            c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                        } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                            c9583zf2 = c9047xf4;
                                        } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                            c9583zf2 = c9047xf5;
                                        } else {
                                            if (!(sf2 instanceof RF1)) {
                                                throw new C6288nN();
                                            }
                                            c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                        }
                                        if (c9583zf2 != null) {
                                            set3.remove(str12);
                                            l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                            c0025Af2D = d(c9583zf2, c2312Wf3);
                                            c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                        } else {
                                            C2544Yl2 c2544Yl18 = c2544Yl4;
                                            c2544Yl18.i(C0129Bf2.a((C0129Bf2) c2544Yl18.getValue(), false, null, 0L, 5));
                                            c(false);
                                            int i1111118 = c2312Wf3.i();
                                            String str314 = c2312Wf3.g;
                                            boolean z11117 = c2312Wf3.j;
                                            c4513gj1 = c2312Wf3.h;
                                            if (c4513gj1 != null) {
                                                str18 = "-";
                                            } else {
                                                str18 = "-";
                                            }
                                            l("move sent seq=" + i1111118 + " roll=" + i4 + str14 + str314 + " by_maya=" + z11117 + " end=" + str18);
                                            c0025Af2D = new C0025Af2(null, c2312Wf3);
                                            c2544Yl18.i(C0129Bf2.a((C0129Bf2) c2544Yl18.getValue(), false, null, 0L, 6));
                                        }
                                        r10 = r5;
                                        ((C0772Hk1) r10).f(null);
                                        return c0025Af2D;
                                    }
                                    str13 = str10;
                                    pf7 = pf3;
                                    z12 = false;
                                    if (z12) {
                                        c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                        c0649Gf2.T = r11;
                                        c0649Gf2.U = str11;
                                        c0649Gf2.V = c5730lH3;
                                        c0649Gf2.W = str12;
                                        c0649Gf2.X = sf2;
                                        c0649Gf2.Y = c2312Wf3;
                                        c0649Gf2.R = z11;
                                        c0649Gf2.S = z10;
                                        c0649Gf2.Z = i4;
                                        c0649Gf2.c0 = 6;
                                        if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                            return xu;
                                        }
                                        sf3 = sf2;
                                        i5 = i4;
                                        r2 = r11;
                                        c5730lH4 = c5730lH3;
                                        str15 = str11;
                                        abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                        z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                        r15 = z13;
                                        if (z13) {
                                            i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                            r15 = i6;
                                            if (i6 == c2312Wf3.i()) {
                                                set3.remove(str12);
                                                c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                if (z10) {
                                                    set3.add(str16);
                                                }
                                                int i1111119 = c2312Wf4.i();
                                                String str211111115 = c2312Wf4.g;
                                                StringBuilder sb118 = new StringBuilder(str4);
                                                sb118.append(i1111119);
                                                String str211111116 = str2;
                                                sb118.append(str211111116);
                                                sb118.append(str211111115);
                                                l(sb118.toString());
                                                str17 = c2312Wf4.c;
                                                int i11111110 = c2312Wf4.i();
                                                String str211111117 = c2312Wf4.e;
                                                String str211111118 = c2312Wf4.f;
                                                boolean z11118 = c2312Wf4.j;
                                                C4513gj1 c4513gj112 = c2312Wf4.h;
                                                String str211111119 = c2312Wf4.g;
                                                c0649Gf2.T = r2;
                                                c0649Gf2.U = str16;
                                                c0649Gf2.V = c2312Wf4;
                                                r29 = r2;
                                                c0649Gf2.W = null;
                                                c0649Gf2.X = null;
                                                c0649Gf2.Y = null;
                                                c0649Gf2.Z = i5;
                                                c0649Gf2.c0 = 7;
                                                str14 = str211111116;
                                                objJ2 = c5730lH4.J(str17, i11111110, str211111117, str211111118, z11118, c4513gj112, str211111119, c0649Gf2);
                                                if (objJ2 == xu) {
                                                    return xu;
                                                }
                                                c2312Wf5 = c2312Wf4;
                                                i7 = i5;
                                                objM = objJ2;
                                                r16 = r29;
                                                r17 = str17;
                                                sf2 = (SF1) objM;
                                                i4 = i7;
                                                c2312Wf3 = c2312Wf5;
                                                str12 = str16;
                                                r5 = r16;
                                                r19 = r17;
                                            }
                                        }
                                        ?? r2113 = r2;
                                        str14 = str2;
                                        i4 = i5;
                                        sf2 = sf3;
                                        r5 = r2113;
                                        r19 = r15;
                                        break;
                                    } else {
                                        str14 = str2;
                                        r5 = r11;
                                        r19 = str11;
                                    }
                                    if (sf2 instanceof QF1) {
                                        c9583zf2 = null;
                                    } else if (sf2 instanceof OF1) {
                                        c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                    } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                        c9583zf2 = c9047xf4;
                                    } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                        c9583zf2 = c9047xf5;
                                    } else {
                                        if (!(sf2 instanceof RF1)) {
                                            throw new C6288nN();
                                        }
                                        c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                    }
                                    if (c9583zf2 != null) {
                                        set3.remove(str12);
                                        l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                        c0025Af2D = d(c9583zf2, c2312Wf3);
                                        c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                    } else {
                                        C2544Yl2 c2544Yl19 = c2544Yl4;
                                        c2544Yl19.i(C0129Bf2.a((C0129Bf2) c2544Yl19.getValue(), false, null, 0L, 5));
                                        c(false);
                                        int i11111111 = c2312Wf3.i();
                                        String str315 = c2312Wf3.g;
                                        boolean z11119 = c2312Wf3.j;
                                        c4513gj1 = c2312Wf3.h;
                                        if (c4513gj1 != null) {
                                            str18 = "-";
                                        } else {
                                            str18 = "-";
                                        }
                                        l("move sent seq=" + i11111111 + " roll=" + i4 + str14 + str315 + " by_maya=" + z11119 + " end=" + str18);
                                        c0025Af2D = new C0025Af2(null, c2312Wf3);
                                        c2544Yl19.i(C0129Bf2.a((C0129Bf2) c2544Yl19.getValue(), false, null, 0L, 6));
                                    }
                                    r10 = r5;
                                    ((C0772Hk1) r10).f(null);
                                    return c0025Af2D;
                                    r19 = c2544Yl5;
                                    r19.i(C0129Bf2.a((C0129Bf2) r19.getValue(), false, null, 0L, 6));
                                    throw th;
                                case 4:
                                    boolean z22 = c0649Gf2.S;
                                    z6 = c0649Gf2.R;
                                    num2 = (Integer) c0649Gf2.X;
                                    FW1 fw6 = (FW1) c0649Gf2.W;
                                    C5730lH1 c5730lH14 = (C5730lH1) c0649Gf2.V;
                                    String str41 = c0649Gf2.U;
                                    InterfaceC0460Ek1 interfaceC0460Ek4 = c0649Gf2.T;
                                    Gg3.i(objM);
                                    str5 = "#";
                                    str6 = " seq=";
                                    str4 = "resend after turn_left seq=";
                                    str2 = " turn=";
                                    c2544Yl2 = c2544Yl5;
                                    c9047xf2 = c9047xf6;
                                    set = set4;
                                    z5 = z22;
                                    fw1 = fw6;
                                    pf5 = pf5;
                                    str = str41;
                                    r27 = r19;
                                    c5730lH1K = c5730lH14;
                                    r14 = interfaceC0460Ek4;
                                    num6 = (Integer) objM;
                                    if (num6 != null) {
                                        iIntValue3 = num6.intValue();
                                        num = num2;
                                        z3 = z6;
                                        r13 = r14;
                                        r26 = r27;
                                        num4 = new Integer(iIntValue3);
                                        z4 = z5;
                                        r12 = r13;
                                        r25 = r26;
                                        numI = num;
                                        r18 = r12;
                                        r24 = r25;
                                        if (num4 == null) {
                                            iIntValue = num4.intValue();
                                            r6 = r18;
                                            c5730lH1 = c5730lH1K;
                                            str7 = str;
                                            z8 = z3;
                                            if (numI != null) {
                                                int i11111112 = fw1.f + 1;
                                                StringBuilder sb119 = new StringBuilder("resumed a drawn roll ");
                                                sb119.append(iIntValue);
                                                str8 = str6;
                                                sb119.append(str8);
                                                sb119.append(i11111112);
                                                l(sb119.toString());
                                                break;
                                            } else {
                                                str8 = str6;
                                            }
                                            fw2 = (FW1) c5730lH1.i.O.getValue();
                                            abstractC7797t03F = AbstractC8333v03.f(fw2, str7, iIntValue, z8);
                                            if (abstractC7797t03F instanceof C2416Xf2) {
                                                c0025Af2D = d(new C9315yf2(((C2416Xf2) abstractC7797t03F).c), null);
                                                C0129Bf2 c0129Bf2A11 = C0129Bf2.a((C0129Bf2) c2544Yl2.getValue(), false, null, 0L, 6);
                                                c2544Yl2.getClass();
                                                c2544Yl2.j(null, c0129Bf2A11);
                                                r10 = r6;
                                                ((C0772Hk1) r10).f(null);
                                                return c0025Af2D;
                                            }
                                            c2544Yl5 = c2544Yl2;
                                            c2312Wf2 = (C2312Wf2) abstractC7797t03F;
                                            String str116 = c2312Wf2.c;
                                            int i11111113 = c2312Wf2.d;
                                            StringBuilder sb1110 = new StringBuilder();
                                            sb1110.append(str116);
                                            String str212115 = str5;
                                            sb1110.append(str212115);
                                            sb1110.append(i11111113);
                                            string = sb1110.toString();
                                            if (z4) {
                                                set2 = set;
                                                set2.add(string);
                                                break;
                                            } else {
                                                set2 = set;
                                            }
                                            String str212116 = c2312Wf2.c;
                                            int i11111114 = c2312Wf2.i();
                                            c2544Yl2 = c2544Yl5;
                                            String str212117 = c2312Wf2.e;
                                            String str212118 = c2312Wf2.f;
                                            boolean z111110 = c2312Wf2.j;
                                            str9 = str8;
                                            C4513gj1 c4513gj113 = c2312Wf2.h;
                                            String str212119 = c2312Wf2.g;
                                            c0649Gf2.T = r6;
                                            c0649Gf2.U = str7;
                                            c0649Gf2.V = c5730lH1;
                                            c0649Gf2.W = string;
                                            c0649Gf2.X = c2312Wf2;
                                            c0649Gf2.Y = fw2;
                                            c0649Gf2.R = z8;
                                            c0649Gf2.S = z4;
                                            c0649Gf2.Z = iIntValue;
                                            z9 = z4;
                                            c0649Gf2.c0 = 5;
                                            C5730lH1 c5730lH15 = c5730lH1;
                                            c2544Yl4 = c2544Yl2;
                                            c9047xf4 = c9047xf2;
                                            str10 = str212115;
                                            set3 = set2;
                                            i3 = iIntValue;
                                            pf2 = pf5;
                                            xu = xu2;
                                            c5730lH2 = c5730lH1;
                                            pf3 = pf7;
                                            objJ = c5730lH15.J(str212116, i11111114, str212117, str212118, z111110, c4513gj113, str212119, c0649Gf2);
                                            if (objJ == xu) {
                                                return xu;
                                            }
                                            z10 = z9;
                                            r11 = r6;
                                            str11 = str7;
                                            z11 = z8;
                                            i4 = i3;
                                            str12 = string;
                                            c5730lH3 = c5730lH2;
                                            fw3 = fw2;
                                            c2312Wf3 = c2312Wf2;
                                            sf2 = (SF1) objJ;
                                            pf4 = pf2;
                                            if (sf2 instanceof OF1) {
                                                of1 = (OF1) sf2;
                                                pf7 = pf3;
                                                str13 = str10;
                                                if (!AbstractC2894ag3.b(of1.a, "bad_request")) {
                                                    break;
                                                }
                                                if (z12) {
                                                    c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                    c0649Gf2.T = r11;
                                                    c0649Gf2.U = str11;
                                                    c0649Gf2.V = c5730lH3;
                                                    c0649Gf2.W = str12;
                                                    c0649Gf2.X = sf2;
                                                    c0649Gf2.Y = c2312Wf3;
                                                    c0649Gf2.R = z11;
                                                    c0649Gf2.S = z10;
                                                    c0649Gf2.Z = i4;
                                                    c0649Gf2.c0 = 6;
                                                    if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                        return xu;
                                                    }
                                                    sf3 = sf2;
                                                    i5 = i4;
                                                    r2 = r11;
                                                    c5730lH4 = c5730lH3;
                                                    str15 = str11;
                                                    abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                    z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                    r15 = z13;
                                                    if (z13) {
                                                        i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                        r15 = i6;
                                                        if (i6 == c2312Wf3.i()) {
                                                            set3.remove(str12);
                                                            c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                            str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                            if (z10) {
                                                                set3.add(str16);
                                                            }
                                                            int i11111115 = c2312Wf4.i();
                                                            String str2111111110 = c2312Wf4.g;
                                                            StringBuilder sb1111 = new StringBuilder(str4);
                                                            sb1111.append(i11111115);
                                                            String str2111111111 = str2;
                                                            sb1111.append(str2111111111);
                                                            sb1111.append(str2111111110);
                                                            l(sb1111.toString());
                                                            str17 = c2312Wf4.c;
                                                            int i11111116 = c2312Wf4.i();
                                                            String str2111111112 = c2312Wf4.e;
                                                            String str2111111113 = c2312Wf4.f;
                                                            boolean z111111 = c2312Wf4.j;
                                                            C4513gj1 c4513gj114 = c2312Wf4.h;
                                                            String str2111111114 = c2312Wf4.g;
                                                            c0649Gf2.T = r2;
                                                            c0649Gf2.U = str16;
                                                            c0649Gf2.V = c2312Wf4;
                                                            r29 = r2;
                                                            c0649Gf2.W = null;
                                                            c0649Gf2.X = null;
                                                            c0649Gf2.Y = null;
                                                            c0649Gf2.Z = i5;
                                                            c0649Gf2.c0 = 7;
                                                            str14 = str2111111111;
                                                            objJ2 = c5730lH4.J(str17, i11111116, str2111111112, str2111111113, z111111, c4513gj114, str2111111114, c0649Gf2);
                                                            if (objJ2 == xu) {
                                                                return xu;
                                                            }
                                                            c2312Wf5 = c2312Wf4;
                                                            i7 = i5;
                                                            objM = objJ2;
                                                            r16 = r29;
                                                            r17 = str17;
                                                            sf2 = (SF1) objM;
                                                            i4 = i7;
                                                            c2312Wf3 = c2312Wf5;
                                                            str12 = str16;
                                                            r5 = r16;
                                                            r19 = r17;
                                                        }
                                                    }
                                                    ?? r2114 = r2;
                                                    str14 = str2;
                                                    i4 = i5;
                                                    sf2 = sf3;
                                                    r5 = r2114;
                                                    r19 = r15;
                                                    break;
                                                } else {
                                                    str14 = str2;
                                                    r5 = r11;
                                                    r19 = str11;
                                                }
                                                if (sf2 instanceof QF1) {
                                                    c9583zf2 = null;
                                                } else if (sf2 instanceof OF1) {
                                                    c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                                } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                    c9583zf2 = c9047xf4;
                                                } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                    c9583zf2 = c9047xf5;
                                                } else {
                                                    if (!(sf2 instanceof RF1)) {
                                                        throw new C6288nN();
                                                    }
                                                    c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                                }
                                                if (c9583zf2 != null) {
                                                    set3.remove(str12);
                                                    l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                    c0025Af2D = d(c9583zf2, c2312Wf3);
                                                    c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                                } else {
                                                    C2544Yl2 c2544Yl110 = c2544Yl4;
                                                    c2544Yl110.i(C0129Bf2.a((C0129Bf2) c2544Yl110.getValue(), false, null, 0L, 5));
                                                    c(false);
                                                    int i11111117 = c2312Wf3.i();
                                                    String str316 = c2312Wf3.g;
                                                    boolean z111112 = c2312Wf3.j;
                                                    c4513gj1 = c2312Wf3.h;
                                                    if (c4513gj1 != null) {
                                                        str18 = "-";
                                                    } else {
                                                        str18 = "-";
                                                    }
                                                    l("move sent seq=" + i11111117 + " roll=" + i4 + str14 + str316 + " by_maya=" + z111112 + " end=" + str18);
                                                    c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                    c2544Yl110.i(C0129Bf2.a((C0129Bf2) c2544Yl110.getValue(), false, null, 0L, 6));
                                                }
                                                r10 = r5;
                                                ((C0772Hk1) r10).f(null);
                                                return c0025Af2D;
                                            }
                                            str13 = str10;
                                            pf7 = pf3;
                                            z12 = false;
                                            if (z12) {
                                                c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                                c0649Gf2.T = r11;
                                                c0649Gf2.U = str11;
                                                c0649Gf2.V = c5730lH3;
                                                c0649Gf2.W = str12;
                                                c0649Gf2.X = sf2;
                                                c0649Gf2.Y = c2312Wf3;
                                                c0649Gf2.R = z11;
                                                c0649Gf2.S = z10;
                                                c0649Gf2.Z = i4;
                                                c0649Gf2.c0 = 6;
                                                if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                    return xu;
                                                }
                                                sf3 = sf2;
                                                i5 = i4;
                                                r2 = r11;
                                                c5730lH4 = c5730lH3;
                                                str15 = str11;
                                                abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                                z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                                r15 = z13;
                                                if (z13) {
                                                    i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                    r15 = i6;
                                                    if (i6 == c2312Wf3.i()) {
                                                        set3.remove(str12);
                                                        c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                        str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                        if (z10) {
                                                            set3.add(str16);
                                                        }
                                                        int i11111118 = c2312Wf4.i();
                                                        String str2111111115 = c2312Wf4.g;
                                                        StringBuilder sb1112 = new StringBuilder(str4);
                                                        sb1112.append(i11111118);
                                                        String str2111111116 = str2;
                                                        sb1112.append(str2111111116);
                                                        sb1112.append(str2111111115);
                                                        l(sb1112.toString());
                                                        str17 = c2312Wf4.c;
                                                        int i11111119 = c2312Wf4.i();
                                                        String str2111111117 = c2312Wf4.e;
                                                        String str2111111118 = c2312Wf4.f;
                                                        boolean z111113 = c2312Wf4.j;
                                                        C4513gj1 c4513gj115 = c2312Wf4.h;
                                                        String str2111111119 = c2312Wf4.g;
                                                        c0649Gf2.T = r2;
                                                        c0649Gf2.U = str16;
                                                        c0649Gf2.V = c2312Wf4;
                                                        r29 = r2;
                                                        c0649Gf2.W = null;
                                                        c0649Gf2.X = null;
                                                        c0649Gf2.Y = null;
                                                        c0649Gf2.Z = i5;
                                                        c0649Gf2.c0 = 7;
                                                        str14 = str2111111116;
                                                        objJ2 = c5730lH4.J(str17, i11111119, str2111111117, str2111111118, z111113, c4513gj115, str2111111119, c0649Gf2);
                                                        if (objJ2 == xu) {
                                                            return xu;
                                                        }
                                                        c2312Wf5 = c2312Wf4;
                                                        i7 = i5;
                                                        objM = objJ2;
                                                        r16 = r29;
                                                        r17 = str17;
                                                        sf2 = (SF1) objM;
                                                        i4 = i7;
                                                        c2312Wf3 = c2312Wf5;
                                                        str12 = str16;
                                                        r5 = r16;
                                                        r19 = r17;
                                                    }
                                                }
                                                ?? r2115 = r2;
                                                str14 = str2;
                                                i4 = i5;
                                                sf2 = sf3;
                                                r5 = r2115;
                                                r19 = r15;
                                                break;
                                            } else {
                                                str14 = str2;
                                                r5 = r11;
                                                r19 = str11;
                                            }
                                            if (sf2 instanceof QF1) {
                                                c9583zf2 = null;
                                            } else if (sf2 instanceof OF1) {
                                                c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                            } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                c9583zf2 = c9047xf4;
                                            } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                c9583zf2 = c9047xf5;
                                            } else {
                                                if (!(sf2 instanceof RF1)) {
                                                    throw new C6288nN();
                                                }
                                                c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                            }
                                            if (c9583zf2 != null) {
                                                set3.remove(str12);
                                                l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                c0025Af2D = d(c9583zf2, c2312Wf3);
                                                c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                            } else {
                                                C2544Yl2 c2544Yl111 = c2544Yl4;
                                                c2544Yl111.i(C0129Bf2.a((C0129Bf2) c2544Yl111.getValue(), false, null, 0L, 5));
                                                c(false);
                                                int i111111110 = c2312Wf3.i();
                                                String str317 = c2312Wf3.g;
                                                boolean z111114 = c2312Wf3.j;
                                                c4513gj1 = c2312Wf3.h;
                                                if (c4513gj1 != null) {
                                                    str18 = "-";
                                                } else {
                                                    str18 = "-";
                                                }
                                                l("move sent seq=" + i111111110 + " roll=" + i4 + str14 + str317 + " by_maya=" + z111114 + " end=" + str18);
                                                c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                c2544Yl111.i(C0129Bf2.a((C0129Bf2) c2544Yl111.getValue(), false, null, 0L, 6));
                                            }
                                            r10 = r5;
                                            ((C0772Hk1) r10).f(null);
                                            return c0025Af2D;
                                            r19 = c2544Yl5;
                                            r19.i(C0129Bf2.a((C0129Bf2) r19.getValue(), false, null, 0L, 6));
                                            throw th;
                                        }
                                        c2544Yl3 = c2544Yl2;
                                        c0025Af2D = e(r24);
                                        c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                        r9 = r18;
                                    } else {
                                        c2544Yl3 = c2544Yl2;
                                        c0025Af2D = e(r27);
                                        c0129Bf2A = C0129Bf2.a((C0129Bf2) c2544Yl3.getValue(), false, null, 0L, 6);
                                        r9 = r14;
                                    }
                                    c2544Yl3.i(c0129Bf2A);
                                    r10 = r9;
                                    ((C0772Hk1) r10).f(null);
                                    return c0025Af2D;
                                case 5:
                                    int i20 = c0649Gf2.Z;
                                    boolean z23 = c0649Gf2.S;
                                    boolean z24 = c0649Gf2.R;
                                    FW1 fw7 = (FW1) c0649Gf2.Y;
                                    C2312Wf2 c2312Wf6 = (C2312Wf2) c0649Gf2.X;
                                    String str42 = (String) c0649Gf2.W;
                                    C5730lH1 c5730lH16 = (C5730lH1) c0649Gf2.V;
                                    String str43 = c0649Gf2.U;
                                    InterfaceC0460Ek1 interfaceC0460Ek5 = c0649Gf2.T;
                                    Gg3.i(objM);
                                    str9 = " seq=";
                                    str4 = "resend after turn_left seq=";
                                    str2 = " turn=";
                                    pf2 = pf5;
                                    pf3 = pf7;
                                    c5730lH3 = c5730lH16;
                                    fw3 = fw7;
                                    c2544Yl4 = c2544Yl5;
                                    i4 = i20;
                                    str12 = str42;
                                    c9047xf4 = c9047xf6;
                                    r11 = interfaceC0460Ek5;
                                    xu = xu2;
                                    c2312Wf3 = c2312Wf6;
                                    z11 = z24;
                                    str11 = str43;
                                    objJ = objM;
                                    str10 = "#";
                                    set3 = set4;
                                    z10 = z23;
                                    sf2 = (SF1) objJ;
                                    pf4 = pf2;
                                    if (sf2 instanceof OF1) {
                                        of1 = (OF1) sf2;
                                        pf7 = pf3;
                                        str13 = str10;
                                        if (!AbstractC2894ag3.b(of1.a, "bad_request")) {
                                            break;
                                        }
                                        if (z12) {
                                            c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                            c0649Gf2.T = r11;
                                            c0649Gf2.U = str11;
                                            c0649Gf2.V = c5730lH3;
                                            c0649Gf2.W = str12;
                                            c0649Gf2.X = sf2;
                                            c0649Gf2.Y = c2312Wf3;
                                            c0649Gf2.R = z11;
                                            c0649Gf2.S = z10;
                                            c0649Gf2.Z = i4;
                                            c0649Gf2.c0 = 6;
                                            if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                                return xu;
                                            }
                                            sf3 = sf2;
                                            i5 = i4;
                                            r2 = r11;
                                            c5730lH4 = c5730lH3;
                                            str15 = str11;
                                            abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                            z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                            r15 = z13;
                                            if (z13) {
                                                i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                                r15 = i6;
                                                if (i6 == c2312Wf3.i()) {
                                                    set3.remove(str12);
                                                    c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                    str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                    if (z10) {
                                                        set3.add(str16);
                                                    }
                                                    int i111111111 = c2312Wf4.i();
                                                    String str21111111110 = c2312Wf4.g;
                                                    StringBuilder sb1113 = new StringBuilder(str4);
                                                    sb1113.append(i111111111);
                                                    String str21111111111 = str2;
                                                    sb1113.append(str21111111111);
                                                    sb1113.append(str21111111110);
                                                    l(sb1113.toString());
                                                    str17 = c2312Wf4.c;
                                                    int i111111112 = c2312Wf4.i();
                                                    String str21111111112 = c2312Wf4.e;
                                                    String str21111111113 = c2312Wf4.f;
                                                    boolean z111115 = c2312Wf4.j;
                                                    C4513gj1 c4513gj116 = c2312Wf4.h;
                                                    String str21111111114 = c2312Wf4.g;
                                                    c0649Gf2.T = r2;
                                                    c0649Gf2.U = str16;
                                                    c0649Gf2.V = c2312Wf4;
                                                    r29 = r2;
                                                    c0649Gf2.W = null;
                                                    c0649Gf2.X = null;
                                                    c0649Gf2.Y = null;
                                                    c0649Gf2.Z = i5;
                                                    c0649Gf2.c0 = 7;
                                                    str14 = str21111111111;
                                                    objJ2 = c5730lH4.J(str17, i111111112, str21111111112, str21111111113, z111115, c4513gj116, str21111111114, c0649Gf2);
                                                    if (objJ2 == xu) {
                                                        return xu;
                                                    }
                                                    c2312Wf5 = c2312Wf4;
                                                    i7 = i5;
                                                    objM = objJ2;
                                                    r16 = r29;
                                                    r17 = str17;
                                                    sf2 = (SF1) objM;
                                                    i4 = i7;
                                                    c2312Wf3 = c2312Wf5;
                                                    str12 = str16;
                                                    r5 = r16;
                                                    r19 = r17;
                                                }
                                            }
                                            ?? r2116 = r2;
                                            str14 = str2;
                                            i4 = i5;
                                            sf2 = sf3;
                                            r5 = r2116;
                                            r19 = r15;
                                            break;
                                        } else {
                                            str14 = str2;
                                            r5 = r11;
                                            r19 = str11;
                                        }
                                        if (sf2 instanceof QF1) {
                                            c9583zf2 = null;
                                        } else if (sf2 instanceof OF1) {
                                            c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                        } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                            c9583zf2 = c9047xf4;
                                        } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                            c9583zf2 = c9047xf5;
                                        } else {
                                            if (!(sf2 instanceof RF1)) {
                                                throw new C6288nN();
                                            }
                                            c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                        }
                                        if (c9583zf2 != null) {
                                            set3.remove(str12);
                                            l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                            c0025Af2D = d(c9583zf2, c2312Wf3);
                                            c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                        } else {
                                            C2544Yl2 c2544Yl112 = c2544Yl4;
                                            c2544Yl112.i(C0129Bf2.a((C0129Bf2) c2544Yl112.getValue(), false, null, 0L, 5));
                                            c(false);
                                            int i111111113 = c2312Wf3.i();
                                            String str318 = c2312Wf3.g;
                                            boolean z111116 = c2312Wf3.j;
                                            c4513gj1 = c2312Wf3.h;
                                            if (c4513gj1 != null) {
                                                str18 = "-";
                                            } else {
                                                str18 = "-";
                                            }
                                            l("move sent seq=" + i111111113 + " roll=" + i4 + str14 + str318 + " by_maya=" + z111116 + " end=" + str18);
                                            c0025Af2D = new C0025Af2(null, c2312Wf3);
                                            c2544Yl112.i(C0129Bf2.a((C0129Bf2) c2544Yl112.getValue(), false, null, 0L, 6));
                                        }
                                        r10 = r5;
                                        ((C0772Hk1) r10).f(null);
                                        return c0025Af2D;
                                    }
                                    str13 = str10;
                                    pf7 = pf3;
                                    z12 = false;
                                    if (z12) {
                                        c0857If2 = new C0857If2(c5730lH3, fw3, null);
                                        c0649Gf2.T = r11;
                                        c0649Gf2.U = str11;
                                        c0649Gf2.V = c5730lH3;
                                        c0649Gf2.W = str12;
                                        c0649Gf2.X = sf2;
                                        c0649Gf2.Y = c2312Wf3;
                                        c0649Gf2.R = z11;
                                        c0649Gf2.S = z10;
                                        c0649Gf2.Z = i4;
                                        c0649Gf2.c0 = 6;
                                        if (AbstractC6885pb3.q(2000L, c0857If2, c0649Gf2) == xu) {
                                            return xu;
                                        }
                                        sf3 = sf2;
                                        i5 = i4;
                                        r2 = r11;
                                        c5730lH4 = c5730lH3;
                                        str15 = str11;
                                        abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                        z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                        r15 = z13;
                                        if (z13) {
                                            i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                            r15 = i6;
                                            if (i6 == c2312Wf3.i()) {
                                                set3.remove(str12);
                                                c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                                str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                                if (z10) {
                                                    set3.add(str16);
                                                }
                                                int i111111114 = c2312Wf4.i();
                                                String str21111111115 = c2312Wf4.g;
                                                StringBuilder sb1114 = new StringBuilder(str4);
                                                sb1114.append(i111111114);
                                                String str21111111116 = str2;
                                                sb1114.append(str21111111116);
                                                sb1114.append(str21111111115);
                                                l(sb1114.toString());
                                                str17 = c2312Wf4.c;
                                                int i111111115 = c2312Wf4.i();
                                                String str21111111117 = c2312Wf4.e;
                                                String str21111111118 = c2312Wf4.f;
                                                boolean z111117 = c2312Wf4.j;
                                                C4513gj1 c4513gj117 = c2312Wf4.h;
                                                String str21111111119 = c2312Wf4.g;
                                                c0649Gf2.T = r2;
                                                c0649Gf2.U = str16;
                                                c0649Gf2.V = c2312Wf4;
                                                r29 = r2;
                                                c0649Gf2.W = null;
                                                c0649Gf2.X = null;
                                                c0649Gf2.Y = null;
                                                c0649Gf2.Z = i5;
                                                c0649Gf2.c0 = 7;
                                                str14 = str21111111116;
                                                objJ2 = c5730lH4.J(str17, i111111115, str21111111117, str21111111118, z111117, c4513gj117, str21111111119, c0649Gf2);
                                                if (objJ2 == xu) {
                                                    return xu;
                                                }
                                                c2312Wf5 = c2312Wf4;
                                                i7 = i5;
                                                objM = objJ2;
                                                r16 = r29;
                                                r17 = str17;
                                                sf2 = (SF1) objM;
                                                i4 = i7;
                                                c2312Wf3 = c2312Wf5;
                                                str12 = str16;
                                                r5 = r16;
                                                r19 = r17;
                                            }
                                        }
                                        ?? r2117 = r2;
                                        str14 = str2;
                                        i4 = i5;
                                        sf2 = sf3;
                                        r5 = r2117;
                                        r19 = r15;
                                        break;
                                    } else {
                                        str14 = str2;
                                        r5 = r11;
                                        r19 = str11;
                                    }
                                    if (sf2 instanceof QF1) {
                                        c9583zf2 = null;
                                    } else if (sf2 instanceof OF1) {
                                        c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                    } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                        c9583zf2 = c9047xf4;
                                    } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                        c9583zf2 = c9047xf5;
                                    } else {
                                        if (!(sf2 instanceof RF1)) {
                                            throw new C6288nN();
                                        }
                                        c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                    }
                                    if (c9583zf2 != null) {
                                        set3.remove(str12);
                                        l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                        c0025Af2D = d(c9583zf2, c2312Wf3);
                                        c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                    } else {
                                        C2544Yl2 c2544Yl113 = c2544Yl4;
                                        c2544Yl113.i(C0129Bf2.a((C0129Bf2) c2544Yl113.getValue(), false, null, 0L, 5));
                                        c(false);
                                        int i111111116 = c2312Wf3.i();
                                        String str319 = c2312Wf3.g;
                                        boolean z111118 = c2312Wf3.j;
                                        c4513gj1 = c2312Wf3.h;
                                        if (c4513gj1 != null) {
                                            str18 = "-";
                                        } else {
                                            str18 = "-";
                                        }
                                        l("move sent seq=" + i111111116 + " roll=" + i4 + str14 + str319 + " by_maya=" + z111118 + " end=" + str18);
                                        c0025Af2D = new C0025Af2(null, c2312Wf3);
                                        c2544Yl113.i(C0129Bf2.a((C0129Bf2) c2544Yl113.getValue(), false, null, 0L, 6));
                                    }
                                    r10 = r5;
                                    ((C0772Hk1) r10).f(null);
                                    return c0025Af2D;
                                case 6:
                                    int i21 = c0649Gf2.Z;
                                    boolean z25 = c0649Gf2.S;
                                    boolean z26 = c0649Gf2.R;
                                    C2312Wf2 c2312Wf7 = (C2312Wf2) c0649Gf2.Y;
                                    SF1 sf4 = (SF1) c0649Gf2.X;
                                    String str44 = (String) c0649Gf2.W;
                                    C5730lH1 c5730lH17 = (C5730lH1) c0649Gf2.V;
                                    String str45 = c0649Gf2.U;
                                    InterfaceC0460Ek1 interfaceC0460Ek6 = c0649Gf2.T;
                                    Gg3.i(objM);
                                    i5 = i21;
                                    str13 = "#";
                                    str9 = " seq=";
                                    str4 = "resend after turn_left seq=";
                                    r2 = interfaceC0460Ek6;
                                    str2 = " turn=";
                                    set3 = set4;
                                    sf3 = sf4;
                                    xu = xu2;
                                    z10 = z25;
                                    z11 = z26;
                                    c2312Wf3 = c2312Wf7;
                                    c5730lH4 = c5730lH17;
                                    str15 = str45;
                                    str12 = str44;
                                    c2544Yl4 = c2544Yl5;
                                    c9047xf4 = c9047xf6;
                                    pf4 = pf5;
                                    abstractC7797t03F2 = AbstractC8333v03.f((FW1) c5730lH4.i.getValue(), str15, i5, z11);
                                    z13 = abstractC7797t03F2 instanceof C2312Wf2;
                                    r15 = z13;
                                    if (z13) {
                                        i6 = ((C2312Wf2) abstractC7797t03F2).i();
                                        r15 = i6;
                                        if (i6 == c2312Wf3.i()) {
                                            set3.remove(str12);
                                            c2312Wf4 = (C2312Wf2) abstractC7797t03F2;
                                            str16 = c2312Wf4.c + str13 + c2312Wf4.i();
                                            if (z10) {
                                                set3.add(str16);
                                                break;
                                            }
                                            int i111111117 = c2312Wf4.i();
                                            String str211111111110 = c2312Wf4.g;
                                            StringBuilder sb1115 = new StringBuilder(str4);
                                            sb1115.append(i111111117);
                                            String str211111111111 = str2;
                                            sb1115.append(str211111111111);
                                            sb1115.append(str211111111110);
                                            l(sb1115.toString());
                                            str17 = c2312Wf4.c;
                                            int i111111118 = c2312Wf4.i();
                                            String str211111111112 = c2312Wf4.e;
                                            String str211111111113 = c2312Wf4.f;
                                            boolean z111119 = c2312Wf4.j;
                                            C4513gj1 c4513gj118 = c2312Wf4.h;
                                            String str211111111114 = c2312Wf4.g;
                                            c0649Gf2.T = r2;
                                            c0649Gf2.U = str16;
                                            c0649Gf2.V = c2312Wf4;
                                            r29 = r2;
                                            c0649Gf2.W = null;
                                            c0649Gf2.X = null;
                                            c0649Gf2.Y = null;
                                            c0649Gf2.Z = i5;
                                            c0649Gf2.c0 = 7;
                                            str14 = str211111111111;
                                            objJ2 = c5730lH4.J(str17, i111111118, str211111111112, str211111111113, z111119, c4513gj118, str211111111114, c0649Gf2);
                                            if (objJ2 == xu) {
                                                return xu;
                                            }
                                            c2312Wf5 = c2312Wf4;
                                            i7 = i5;
                                            objM = objJ2;
                                            r16 = r29;
                                            r17 = str17;
                                            sf2 = (SF1) objM;
                                            i4 = i7;
                                            c2312Wf3 = c2312Wf5;
                                            str12 = str16;
                                            r5 = r16;
                                            r19 = r17;
                                            if (sf2 instanceof QF1) {
                                                c9583zf2 = null;
                                            } else if (sf2 instanceof OF1) {
                                                c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                            } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                                c9583zf2 = c9047xf4;
                                            } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                                c9583zf2 = c9047xf5;
                                            } else {
                                                if (!(sf2 instanceof RF1)) {
                                                    throw new C6288nN();
                                                }
                                                c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                            }
                                            if (c9583zf2 != null) {
                                                set3.remove(str12);
                                                l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                                c0025Af2D = d(c9583zf2, c2312Wf3);
                                                c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                            } else {
                                                C2544Yl2 c2544Yl114 = c2544Yl4;
                                                c2544Yl114.i(C0129Bf2.a((C0129Bf2) c2544Yl114.getValue(), false, null, 0L, 5));
                                                c(false);
                                                int i111111119 = c2312Wf3.i();
                                                String str3110 = c2312Wf3.g;
                                                boolean z1111110 = c2312Wf3.j;
                                                c4513gj1 = c2312Wf3.h;
                                                if (c4513gj1 != null) {
                                                    str18 = "-";
                                                } else {
                                                    str18 = "-";
                                                }
                                                l("move sent seq=" + i111111119 + " roll=" + i4 + str14 + str3110 + " by_maya=" + z1111110 + " end=" + str18);
                                                c0025Af2D = new C0025Af2(null, c2312Wf3);
                                                c2544Yl114.i(C0129Bf2.a((C0129Bf2) c2544Yl114.getValue(), false, null, 0L, 6));
                                            }
                                            r10 = r5;
                                            ((C0772Hk1) r10).f(null);
                                            return c0025Af2D;
                                        }
                                    }
                                    ?? r2118 = r2;
                                    str14 = str2;
                                    i4 = i5;
                                    sf2 = sf3;
                                    r5 = r2118;
                                    r19 = r15;
                                    if (sf2 instanceof QF1) {
                                        c9583zf2 = null;
                                    } else if (sf2 instanceof OF1) {
                                        c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                    } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                        c9583zf2 = c9047xf4;
                                    } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                        c9583zf2 = c9047xf5;
                                    } else {
                                        if (!(sf2 instanceof RF1)) {
                                            throw new C6288nN();
                                        }
                                        c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                    }
                                    if (c9583zf2 != null) {
                                        set3.remove(str12);
                                        l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                        c0025Af2D = d(c9583zf2, c2312Wf3);
                                        c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                    } else {
                                        C2544Yl2 c2544Yl115 = c2544Yl4;
                                        c2544Yl115.i(C0129Bf2.a((C0129Bf2) c2544Yl115.getValue(), false, null, 0L, 5));
                                        c(false);
                                        int i1111111110 = c2312Wf3.i();
                                        String str3111 = c2312Wf3.g;
                                        boolean z1111111 = c2312Wf3.j;
                                        c4513gj1 = c2312Wf3.h;
                                        if (c4513gj1 != null) {
                                            str18 = "-";
                                        } else {
                                            str18 = "-";
                                        }
                                        l("move sent seq=" + i1111111110 + " roll=" + i4 + str14 + str3111 + " by_maya=" + z1111111 + " end=" + str18);
                                        c0025Af2D = new C0025Af2(null, c2312Wf3);
                                        c2544Yl115.i(C0129Bf2.a((C0129Bf2) c2544Yl115.getValue(), false, null, 0L, 6));
                                    }
                                    r10 = r5;
                                    ((C0772Hk1) r10).f(null);
                                    return c0025Af2D;
                                case 7:
                                    int i22 = c0649Gf2.Z;
                                    C2312Wf2 c2312Wf8 = (C2312Wf2) c0649Gf2.V;
                                    String str46 = c0649Gf2.U;
                                    InterfaceC0460Ek1 interfaceC0460Ek7 = c0649Gf2.T;
                                    try {
                                        Gg3.i(objM);
                                        str9 = " seq=";
                                        str14 = " turn=";
                                        c2544Yl4 = c2544Yl5;
                                        c9047xf4 = c9047xf6;
                                        pf4 = pf5;
                                        str16 = str46;
                                        c2312Wf5 = c2312Wf8;
                                        i7 = i22;
                                        set3 = set4;
                                        r16 = interfaceC0460Ek7;
                                        r17 = r19;
                                        sf2 = (SF1) objM;
                                        i4 = i7;
                                        c2312Wf3 = c2312Wf5;
                                        str12 = str16;
                                        r5 = r16;
                                        r19 = r17;
                                        if (sf2 instanceof QF1) {
                                            c9583zf2 = null;
                                        } else if (sf2 instanceof OF1) {
                                            c9583zf2 = new C9583zf2(((OF1) sf2).a);
                                        } else if (AbstractC2894ag3.b(sf2, pf7)) {
                                            c9583zf2 = c9047xf4;
                                        } else if (AbstractC2894ag3.b(sf2, pf4)) {
                                            c9583zf2 = c9047xf5;
                                        } else {
                                            if (!(sf2 instanceof RF1)) {
                                                throw new C6288nN();
                                            }
                                            c9583zf2 = new C9583zf2(((RF1) sf2).a);
                                        }
                                        if (c9583zf2 != null) {
                                            set3.remove(str12);
                                            l("move refused " + f(c9583zf2) + str9 + c2312Wf3.i() + " by_maya=" + c2312Wf3.j);
                                            c0025Af2D = d(c9583zf2, c2312Wf3);
                                            c2544Yl4.i(C0129Bf2.a((C0129Bf2) c2544Yl4.getValue(), false, null, 0L, 6));
                                        } else {
                                            C2544Yl2 c2544Yl116 = c2544Yl4;
                                            c2544Yl116.i(C0129Bf2.a((C0129Bf2) c2544Yl116.getValue(), false, null, 0L, 5));
                                            c(false);
                                            int i1111111111 = c2312Wf3.i();
                                            String str3112 = c2312Wf3.g;
                                            boolean z1111112 = c2312Wf3.j;
                                            c4513gj1 = c2312Wf3.h;
                                            if (c4513gj1 != null) {
                                                str18 = "-";
                                            } else {
                                                str18 = "-";
                                            }
                                            l("move sent seq=" + i1111111111 + " roll=" + i4 + str14 + str3112 + " by_maya=" + z1111112 + " end=" + str18);
                                            c0025Af2D = new C0025Af2(null, c2312Wf3);
                                            c2544Yl116.i(C0129Bf2.a((C0129Bf2) c2544Yl116.getValue(), false, null, 0L, 6));
                                        }
                                        r10 = r5;
                                        ((C0772Hk1) r10).f(null);
                                        return c0025Af2D;
                                    } catch (Throwable th18) {
                                        th = th18;
                                        r19 = c2544Yl5;
                                    }
                                    break;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th19) {
                            th = th19;
                        }
                    } catch (Throwable th20) {
                        th = th20;
                    }
                } catch (Throwable th21) {
                    th = th21;
                    r7 = c0649Gf2;
                }
            } catch (Throwable th22) {
                th = th22;
            }
        } catch (Throwable th23) {
            th = th23;
        }
    }

    public final synchronized void k() {
        l = System.nanoTime();
        C2020Tk2 c2020Tk2 = k;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            k = AbstractC5030if3.f(b, null, 0, new C0961Jf2(2, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0075 -> B:25:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x0049
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(defpackage.C5730lH1 r8, java.lang.String r9, defpackage.InterfaceC4174fU r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.C1065Kf2
            if (r0 == 0) goto L13
            r0 = r10
            Kf2 r0 = (defpackage.C1065Kf2) r0
            int r1 = r0.X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.X = r1
            goto L18
        L13:
            Kf2 r0 = new Kf2
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.V
            XU r1 = defpackage.XU.O
            int r2 = r0.X
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            int r8 = r0.U
            int r9 = r0.T
            java.lang.String r2 = r0.S
            lH1 r4 = r0.R
            defpackage.Gg3.i(r10)
            r10 = r9
            r9 = r4
            r6 = r2
            r2 = r0
            r0 = r6
            goto L78
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            defpackage.Gg3.i(r10)
            r10 = 15
            r2 = 0
            r6 = r9
            r9 = r8
            r8 = r2
            r2 = r0
            r0 = r6
        L47:
            if (r8 >= r10) goto L7a
            ZN1 r4 = r9.i
            Wl2 r4 = r4.O
            java.lang.Object r4 = r4.getValue()
            FW1 r4 = (defpackage.FW1) r4
            if (r4 == 0) goto L65
            java.lang.Integer r4 = r4.i(r0)
            if (r4 == 0) goto L65
            int r8 = r4.intValue()
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r8)
            return r9
        L65:
            r2.R = r9
            r2.S = r0
            r2.T = r10
            r2.U = r8
            r2.X = r3
            r4 = 100
            java.lang.Object r4 = defpackage.R03.b(r4, r2)
            if (r4 != r1) goto L78
            return r1
        L78:
            int r8 = r8 + r3
            goto L47
        L7a:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1169Lf2.m(lH1, java.lang.String, fU):java.lang.Object");
    }
}
