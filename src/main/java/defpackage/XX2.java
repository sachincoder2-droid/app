package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class XX2 {
    public static final XX2 a = new XX2();
    public static final C4273fq1 b;
    public static volatile List c;
    public static volatile int d;
    public static volatile long e;
    public static final C3639dU f;

    static {
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(4L, timeUnit);
        c4005eq1.e(6L, timeUnit);
        c4005eq1.a(8L, timeUnit);
        b = new C4273fq1(c4005eq1);
        c = Q50.O;
        f = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    }

    public static final List a(String str) {
        C6026mO1 c6026mO1;
        String country = Locale.getDefault().getCountry();
        if (country.length() != 2) {
            country = null;
        }
        if (country == null) {
            country = "IN";
        }
        KT1 kt1F = AbstractC6494o8.f(AbstractC1258Mc0.j("https://www.youtube.com/results?search_query=", Uri.encode(str), "&hl=en&gl=", country));
        kt1F.c.g("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0 Safari/537.36");
        kt1F.c.g("Accept-Language", "en-IN,en;q=0.9");
        kt1F.c.g("Cookie", "CONSENT=YES+1; SOCS=CAI");
        GU1 gu1F = b.b(kt1F.a()).f();
        try {
            boolean zC = gu1F.c();
            List listA = Q50.O;
            if (zC && (c6026mO1 = gu1F.U) != null) {
                listA = AbstractC2855aY2.a(c6026mO1.y());
                AbstractC8254uh3.a(gu1F, null);
            } else {
                AbstractC8254uh3.a(gu1F, null);
            }
            return listA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(gu1F, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Context context, long j, InterfaceC4174fU interfaceC4174fU) {
        NX2 nx2;
        XX2 xx2;
        AudioManager audioManager;
        long jCurrentTimeMillis;
        Object nu1;
        if (interfaceC4174fU instanceof NX2) {
            nx2 = (NX2) interfaceC4174fU;
            int i = nx2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                nx2.W = i - Integer.MIN_VALUE;
            } else {
                nx2 = new NX2(this, interfaceC4174fU);
            }
        } else {
            nx2 = new NX2(this, interfaceC4174fU);
        }
        Object obj = nx2.U;
        XU xu = XU.O;
        int i2 = nx2.W;
        if (i2 == 0) {
            Gg3.i(obj);
            Object systemService = context.getSystemService("audio");
            AudioManager audioManager2 = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager2 == null) {
                return Boolean.FALSE;
            }
            xx2 = this;
            audioManager = audioManager2;
            jCurrentTimeMillis = System.currentTimeMillis() + j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = nx2.T;
            audioManager = nx2.S;
            xx2 = nx2.R;
            Gg3.i(obj);
        }
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            try {
                nu1 = Boolean.valueOf(audioManager.isMusicActive());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (((Boolean) nu1).booleanValue()) {
                return Boolean.TRUE;
            }
            nx2.R = xx2;
            nx2.S = audioManager;
            nx2.T = jCurrentTimeMillis;
            nx2.W = 1;
            if (R03.b(250L, nx2) == xu) {
                return xu;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, InterfaceC4174fU interfaceC4174fU) {
        OX2 ox2;
        if (interfaceC4174fU instanceof OX2) {
            ox2 = (OX2) interfaceC4174fU;
            int i = ox2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                ox2.T = i - Integer.MIN_VALUE;
            } else {
                ox2 = new OX2(this, interfaceC4174fU);
            }
        } else {
            ox2 = new OX2(this, interfaceC4174fU);
        }
        Object objH = ox2.R;
        XU xu = XU.O;
        int i2 = ox2.T;
        if (i2 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            PX2 px2 = new PX2(str, null);
            ox2.getClass();
            ox2.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, px2, ox2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        List list = (List) objH;
        if (list.isEmpty()) {
            return null;
        }
        c = list;
        d = -1;
        e = System.currentTimeMillis();
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        QX2 qx2;
        Object nu1;
        Boolean bool;
        Boolean bool2;
        EnumC8012to enumC8012to;
        Context context2;
        Object obj;
        if (interfaceC4174fU instanceof QX2) {
            qx2 = (QX2) interfaceC4174fU;
            int i = qx2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                qx2.W = i - Integer.MIN_VALUE;
            } else {
                qx2 = new QX2(this, interfaceC4174fU);
            }
        } else {
            qx2 = new QX2(this, interfaceC4174fU);
        }
        Object obj2 = qx2.U;
        XU xu = XU.O;
        int i2 = qx2.W;
        if (i2 == 0) {
            Gg3.i(obj2);
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
            if (mayaAccessibilityService2 != null) {
                try {
                    nu1 = Boolean.valueOf(AbstractC2894ag3.b(mayaAccessibilityService2.k(), "com.google.android.youtube"));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                bool = (Boolean) nu1;
            } else {
                bool = null;
            }
            if (AbstractC2894ag3.b(bool, Boolean.FALSE)) {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                SX2 sx2 = new SX2(context, null);
                qx2.R = context;
                qx2.S = str;
                qx2.T = bool;
                qx2.W = 1;
                Object objH = AbstractC5030if3.h(executorC8203uX, sx2, qx2);
                if (objH == xu) {
                    return xu;
                }
                bool2 = bool;
                obj2 = objH;
                context2 = context;
            } else {
                bool2 = bool;
                enumC8012to = EnumC8012to.O;
                context2 = context;
            }
            File file = AbstractC3806e6.a;
            if (bool2 == null) {
                obj = "n/a";
            } else {
                obj = bool2;
            }
            AbstractC3806e6.c("YT direct not-confirmed front=" + obj + " bg_start=" + enumC8012to.name().toLowerCase(Locale.ROOT));
            if (AbstractC2894ag3.b(bool2, Boolean.TRUE)) {
                AbstractC5030if3.f(f, null, 0, new RX2(context2, null), 3);
            }
            return new KX2(str, bool2, enumC8012to);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bool2 = qx2.T;
        str = qx2.S;
        context2 = qx2.R;
        Gg3.i(obj2);
        enumC8012to = (EnumC8012to) obj2;
        File file2 = AbstractC3806e6.a;
        if (bool2 == null) {
            obj = "n/a";
        } else {
            obj = bool2;
        }
        AbstractC3806e6.c("YT direct not-confirmed front=" + obj + " bg_start=" + enumC8012to.name().toLowerCase(Locale.ROOT));
        if (AbstractC2894ag3.b(bool2, Boolean.TRUE)) {
            AbstractC5030if3.f(f, null, 0, new RX2(context2, null), 3);
        }
        return new KX2(str, bool2, enumC8012to);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x012c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x012d  */
    /* JADX WARN: Code duplicated, block: B:50:0x013d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0140  */
    /* JADX WARN: Code duplicated, block: B:54:0x0170  */
    /* JADX WARN: Code duplicated, block: B:56:0x0178  */
    /* JADX WARN: Code duplicated, block: B:58:0x018c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x018d A[PHI: r0
  0x018d: PHI (r0v35 java.lang.Object) = (r0v33 java.lang.Object), (r0v1 java.lang.Object) binds: [B:57:0x018a, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object e(Context context, ZX2 zx2, long j, InterfaceC4174fU interfaceC4174fU) {
        TX2 tx2;
        Object nu1;
        MayaAccessibilityService mayaAccessibilityService;
        long j2;
        XX2 xx2;
        Context context2;
        ZX2 zx3;
        XX2 xx3;
        long j3;
        boolean zBooleanValue;
        String str;
        Context context3 = context;
        ZX2 zx4 = zx2;
        Object nu2 = UG2.a;
        if (interfaceC4174fU instanceof TX2) {
            tx2 = (TX2) interfaceC4174fU;
            int i = tx2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                tx2.Y = i - Integer.MIN_VALUE;
            } else {
                tx2 = new TX2(this, interfaceC4174fU);
            }
        } else {
            tx2 = new TX2(this, interfaceC4174fU);
        }
        Object objO = tx2.W;
        XU xu = XU.O;
        int i2 = tx2.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                long j4 = tx2.V;
                mayaAccessibilityService = tx2.U;
                ZX2 zx5 = tx2.T;
                Context context4 = tx2.S;
                xx2 = tx2.R;
                Gg3.i(objO);
                j2 = j4;
                zx4 = zx5;
                context3 = context4;
            } else if (i2 == 2) {
                j3 = tx2.V;
                mayaAccessibilityService = tx2.U;
                ZX2 zx6 = tx2.T;
                Context context5 = tx2.S;
                xx3 = tx2.R;
                Gg3.i(objO);
                context2 = context5;
                zx3 = zx6;
                zBooleanValue = ((Boolean) objO).booleanValue();
                File file = AbstractC3806e6.a;
                String str2 = zx3.a;
                if (mayaAccessibilityService == null) {
                    str = "n/a";
                } else {
                    str = "NONE";
                }
                AbstractC3806e6.c("YT direct id=" + str2 + " playing=" + zBooleanValue + " ad=" + str + " ms=" + (System.currentTimeMillis() - j3));
                if (zBooleanValue) {
                    return new LX2(zx3.b);
                }
                String str3 = zx3.b;
                tx2.R = null;
                tx2.S = null;
                tx2.T = null;
                tx2.U = null;
                tx2.Y = 3;
                objO = xx3.d(tx2, context2, str3);
                if (objO == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objO);
            }
            return objO;
        }
        Gg3.i(objO);
        Uri uri = Uri.parse("https://www.youtube.com/watch?v=" + zx4.a);
        try {
            context3.startActivity(new Intent("android.intent.action.VIEW", uri).setPackage("com.google.android.youtube").addFlags(268435456));
            nu1 = nu2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (!(!(nu1 instanceof NU1))) {
            try {
                context3.startActivity(new Intent("android.intent.action.VIEW", uri).addFlags(268435456));
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            if (!(!(nu2 instanceof NU1))) {
                return null;
            }
        }
        C3775e c3775e = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
        mayaAccessibilityService = MayaAccessibilityService.V;
        if (mayaAccessibilityService != null) {
            C0675Gm0 c0675Gm0 = C0675Gm0.Y;
            tx2.R = this;
            tx2.S = context3;
            tx2.T = zx4;
            tx2.U = mayaAccessibilityService;
            j2 = j;
            tx2.V = j2;
            tx2.Y = 1;
            objO = c0675Gm0.o(mayaAccessibilityService, tx2);
            if (objO == xu) {
                return xu;
            }
            xx2 = this;
        } else {
            j2 = j;
            xx2 = this;
        }
        tx2.R = xx2;
        tx2.S = context3;
        tx2.T = zx4;
        tx2.U = mayaAccessibilityService;
        tx2.V = j2;
        tx2.Y = 2;
        objO = xx2.b(context3, 6000L, tx2);
        if (objO == xu) {
            return xu;
        }
        context2 = context3;
        zx3 = zx4;
        xx3 = xx2;
        j3 = j2;
        zBooleanValue = ((Boolean) objO).booleanValue();
        File file2 = AbstractC3806e6.a;
        String str4 = zx3.a;
        if (mayaAccessibilityService == null) {
            str = "n/a";
        } else {
            str = "NONE";
        }
        AbstractC3806e6.c("YT direct id=" + str4 + " playing=" + zBooleanValue + " ad=" + str + " ms=" + (System.currentTimeMillis() - j3));
        if (zBooleanValue) {
            return new LX2(zx3.b);
        }
        String str5 = zx3.b;
        tx2.R = null;
        tx2.S = null;
        tx2.T = null;
        tx2.U = null;
        tx2.Y = 3;
        objO = xx3.d(tx2, context2, str5);
        if (objO == xu) {
            return xu;
        }
        return objO;
        if (((Boolean) objO).booleanValue()) {
            File file3 = AbstractC3806e6.a;
            AbstractC3806e6.c("YT direct id=" + zx4.a + " playing=ad ad=PENDING ms=" + (System.currentTimeMillis() - j2));
            AbstractC5030if3.f(f, null, 0, new UX2(mayaAccessibilityService, j2, null), 3);
            return new JX2(zx4.b);
        }
        tx2.R = xx2;
        tx2.S = context3;
        tx2.T = zx4;
        tx2.U = mayaAccessibilityService;
        tx2.V = j2;
        tx2.Y = 2;
        objO = xx2.b(context3, 6000L, tx2);
        if (objO == xu) {
            return xu;
        }
        context2 = context3;
        zx3 = zx4;
        xx3 = xx2;
        j3 = j2;
        zBooleanValue = ((Boolean) objO).booleanValue();
        File file4 = AbstractC3806e6.a;
        String str6 = zx3.a;
        if (mayaAccessibilityService == null) {
            str = "n/a";
        } else {
            str = "NONE";
        }
        AbstractC3806e6.c("YT direct id=" + str6 + " playing=" + zBooleanValue + " ad=" + str + " ms=" + (System.currentTimeMillis() - j3));
        if (zBooleanValue) {
            return new LX2(zx3.b);
        }
        String str7 = zx3.b;
        tx2.R = null;
        tx2.S = null;
        tx2.T = null;
        tx2.U = null;
        tx2.Y = 3;
        objO = xx3.d(tx2, context2, str7);
        if (objO == xu) {
            return xu;
        }
        return objO;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        VX2 vx2;
        long jCurrentTimeMillis;
        XX2 xx2;
        if (interfaceC4174fU instanceof VX2) {
            vx2 = (VX2) interfaceC4174fU;
            int i = vx2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                vx2.W = i - Integer.MIN_VALUE;
            } else {
                vx2 = new VX2(this, interfaceC4174fU);
            }
        } else {
            vx2 = new VX2(this, interfaceC4174fU);
        }
        VX2 vx3 = vx2;
        Object objH = vx3.U;
        XU xu = XU.O;
        int i2 = vx3.W;
        if (i2 != 0) {
            if (i2 == 1) {
                long j = vx3.T;
                Context context2 = vx3.S;
                XX2 xx3 = vx3.R;
                Gg3.i(objH);
                jCurrentTimeMillis = j;
                context = context2;
                xx2 = xx3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        jCurrentTimeMillis = System.currentTimeMillis();
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        WX2 wx2 = new WX2(str, null);
        vx3.R = this;
        vx3.S = context;
        vx3.T = jCurrentTimeMillis;
        vx3.W = 1;
        objH = AbstractC5030if3.h(executorC8203uX, wx2, vx3);
        if (objH == xu) {
            return xu;
        }
        xx2 = this;
        List list = (List) objH;
        if (list.isEmpty()) {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.t(System.currentTimeMillis() - jCurrentTimeMillis, "YT direct no id ms=", " — falling back to the results screen");
            return null;
        }
        c = list;
        d = 0;
        e = System.currentTimeMillis();
        ZX2 zx2 = (ZX2) list.get(0);
        vx3.R = null;
        vx3.S = null;
        vx3.W = 2;
        objH = xx2.e(context, zx2, jCurrentTimeMillis, vx3);
        return objH == xu ? xu : objH;
    }

    public final Object g(Context context, int i, AbstractC4710hU abstractC4710hU) {
        int i2;
        List list = c;
        if (list.isEmpty() || System.currentTimeMillis() - e > 10800000 || (i2 = d + i) < 0 || i2 >= list.size()) {
            return null;
        }
        d = i2;
        e = System.currentTimeMillis();
        File file = AbstractC3806e6.a;
        String str = i > 0 ? "next" : "previous";
        int size = list.size();
        StringBuilder sbL = AbstractC1329Mu.l("YT step ", i2 + 1, str, " -> result ", "/");
        sbL.append(size);
        AbstractC3806e6.c(sbL.toString());
        return e(context, (ZX2) list.get(i2), System.currentTimeMillis(), abstractC4710hU);
    }
}
