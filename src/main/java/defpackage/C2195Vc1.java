package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.SystemClock;
import android.service.wallpaper.WallpaperService;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;

/* JADX INFO: renamed from: Vc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2195Vc1 extends WallpaperService.Engine {
    public static final /* synthetic */ int J = 0;
    public final C3554d9 A;
    public volatile boolean B;
    public boolean C;
    public GB2 D;
    public C7866tF2 E;
    public volatile boolean F;
    public boolean G;
    public String H;
    public final /* synthetic */ MayaWallpaperService I;
    public C9567zc1 a;
    public volatile MediaPlayer b;
    public Surface c;
    public EnumC3991en d;
    public EnumC3991en e;
    public long f;
    public int g;
    public long h;
    public boolean i;
    public boolean j;
    public volatile KY1 k;
    public final Semaphore l;
    public volatile long m;
    public String n;
    public boolean o;
    public C5732lI p;
    public final C0088Av1 q;
    public boolean r;
    public C3724dn s;
    public volatile boolean t;
    public EnumC5004ia1 u;
    public EnumC6382ni1 v;
    public float w;
    public final C3639dU x;
    public volatile boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2195Vc1(MayaWallpaperService mayaWallpaperService) {
        super(mayaWallpaperService);
        this.I = mayaWallpaperService;
        this.l = new Semaphore(1);
        this.p = new C5732lI(V50.O, 0L, 0L, null, null, 126);
        this.q = new C0088Av1();
        this.u = EnumC5004ia1.O;
        this.v = EnumC6382ni1.P;
        C7747so2 c7747so2B = F63.b();
        AX ax = AbstractC5651l00.a;
        this.x = AbstractC8746wY2.d(AbstractC1743Qt1.b(c7747so2B, AbstractC8996xU0.a));
        this.A = new C3554d9(new C2650Zm0(this, 23), new QA0(this, 15));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:31:0x0108  */
    /* JADX WARN: Code duplicated, block: B:33:0x0110  */
    /* JADX WARN: Code duplicated, block: B:37:0x0124  */
    /* JADX WARN: Code duplicated, block: B:39:0x014c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0152  */
    /* JADX WARN: Code duplicated, block: B:43:0x0157  */
    /* JADX WARN: Code duplicated, block: B:45:0x015f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0162  */
    /* JADX WARN: Code duplicated, block: B:50:0x016a  */
    /* JADX WARN: Code duplicated, block: B:52:0x016e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0192  */
    /* JADX WARN: Code duplicated, block: B:57:0x019b  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0152, please report this as an issue */
    public static final Object a(C2195Vc1 c2195Vc1, InterfaceC4174fU interfaceC4174fU) {
        C0116Bc1 c0116Bc1;
        C4205fb1 c4205fb1;
        List list;
        GB2 gb2;
        String str;
        Object objH;
        GB2 gb3;
        C2195Vc1 c2195Vc2;
        String str2;
        C4205fb1 c4205fb2;
        List list2;
        C8486va2 c8486va2;
        String str3;
        C3724dn c3724dn;
        String str4;
        String str5;
        C2195Vc1 c2195Vc3 = c2195Vc1;
        c2195Vc1.getClass();
        if (interfaceC4174fU instanceof C0116Bc1) {
            c0116Bc1 = (C0116Bc1) interfaceC4174fU;
            int i = c0116Bc1.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0116Bc1.Y = i - Integer.MIN_VALUE;
            } else {
                c0116Bc1 = new C0116Bc1(c2195Vc3, interfaceC4174fU);
            }
        } else {
            c0116Bc1 = new C0116Bc1(c2195Vc3, interfaceC4174fU);
        }
        Object objD = c0116Bc1.W;
        XU xu = XU.O;
        int i2 = c0116Bc1.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                c2195Vc3 = c0116Bc1.R;
                Gg3.i(objD);
            } else if (i2 == 2) {
                C4205fb1 c4205fb3 = c0116Bc1.S;
                C2195Vc1 c2195Vc4 = c0116Bc1.R;
                Gg3.i(objD);
                c4205fb1 = c4205fb3;
                c2195Vc3 = c2195Vc4;
                list = (List) objD;
                gb2 = (GB2) WM0.w.v(c2195Vc3.I.getApplicationContext()).p.O.getValue();
                c2195Vc3.D = gb2;
                str = c4205fb1.V;
                String str6 = c4205fb1.U;
                String str7 = c4205fb1.n;
                c2195Vc3.E = new C7866tF2(str, str6, str7);
                EnumC4104fC1.P.getClass();
                String str8 = C8128uE0.e(str7).O;
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C0220Cc1 c0220Cc1 = new C0220Cc1(str, list, c4205fb1, str8, gb2, c2195Vc3.I, null);
                c0116Bc1.R = c2195Vc3;
                c0116Bc1.S = c4205fb1;
                c0116Bc1.T = list;
                c0116Bc1.U = gb2;
                c0116Bc1.V = str;
                c0116Bc1.Y = 3;
                objH = AbstractC5030if3.h(executorC8203uX, c0220Cc1, c0116Bc1);
                if (objH == xu) {
                    return xu;
                }
                gb3 = gb2;
                c2195Vc2 = c2195Vc3;
                str2 = str;
                c4205fb2 = c4205fb1;
                list2 = list;
                objD = objH;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = c0116Bc1.V;
                gb3 = c0116Bc1.U;
                list2 = c0116Bc1.T;
                c4205fb2 = c0116Bc1.S;
                c2195Vc2 = c0116Bc1.R;
                Gg3.i(objD);
            }
            c8486va2 = (C8486va2) objD;
            if (AbstractC8011tn2.o(str2)) {
                str5 = c4205fb2.U;
                if (AbstractC8011tn2.o(str5)) {
                    str5 = "(default)";
                }
                str2 = "(follow)" + ((Object) str5);
            }
            UG2 ug2 = UG2.a;
            if (c8486va2 == null) {
                File file = AbstractC3806e6.a;
                String lowerCase = gb3.name().toLowerCase(Locale.ROOT);
                int size = list2.size();
                StringBuilder sbN = AbstractC0094Ax.n("WALLPAPER no usable pack — wanted=", str2, ", tier=", lowerCase, ", catalog=");
                sbN.append(size);
                AbstractC3806e6.c(sbN.toString());
                if (c2195Vc2.r) {
                    c2195Vc2.b();
                }
            } else {
                if (c2195Vc2.r) {
                    str3 = c8486va2.a.a;
                    c3724dn = c2195Vc2.s;
                    if (c3724dn != null) {
                        str4 = c3724dn.a;
                    } else {
                        str4 = null;
                    }
                    if (!AbstractC2894ag3.b(str3, str4)) {
                        if (c2195Vc2.r) {
                            c2195Vc2.b();
                        }
                        c2195Vc2.s = c8486va2.a;
                        c2195Vc2.p = new C5732lI(c8486va2.b, 45000L, 45000L, null, null, 114);
                        c2195Vc2.r = true;
                        if (!c2195Vc2.isPreview()) {
                            C3724dn c3724dn2 = MayaWallpaperService.O;
                            C3724dn c3724dn3 = c8486va2.a;
                            MayaWallpaperService.O = true ^ c3724dn3.i ? c3724dn3 : null;
                        }
                        File file2 = AbstractC3806e6.a;
                        String str9 = c8486va2.a.a;
                        int size2 = c8486va2.b.size();
                        boolean z = c8486va2.a.i;
                        String lowerCase2 = gb3.name().toLowerCase(Locale.ROOT);
                        boolean zIsPreview = c2195Vc2.isPreview();
                        StringBuilder sbL = AbstractC1329Mu.l("WALLPAPER pack=", size2, str9, " clips=", " scene=");
                        sbL.append(z);
                        sbL.append(" wanted=");
                        sbL.append(str2);
                        sbL.append(" tier=");
                        sbL.append(lowerCase2);
                        sbL.append(" preview=");
                        sbL.append(zIsPreview);
                        AbstractC3806e6.c(sbL.toString());
                        c2195Vc2.e();
                    }
                } else {
                    if (c2195Vc2.r) {
                        c2195Vc2.b();
                    }
                    c2195Vc2.s = c8486va2.a;
                    c2195Vc2.p = new C5732lI(c8486va2.b, 45000L, 45000L, null, null, 114);
                    c2195Vc2.r = true;
                    if (!c2195Vc2.isPreview()) {
                        C3724dn c3724dn4 = MayaWallpaperService.O;
                        C3724dn c3724dn5 = c8486va2.a;
                        MayaWallpaperService.O = true ^ c3724dn5.i ? c3724dn5 : null;
                    }
                    File file3 = AbstractC3806e6.a;
                    String str10 = c8486va2.a.a;
                    int size3 = c8486va2.b.size();
                    boolean z2 = c8486va2.a.i;
                    String lowerCase3 = gb3.name().toLowerCase(Locale.ROOT);
                    boolean zIsPreview2 = c2195Vc2.isPreview();
                    StringBuilder sbL2 = AbstractC1329Mu.l("WALLPAPER pack=", size3, str10, " clips=", " scene=");
                    sbL2.append(z2);
                    sbL2.append(" wanted=");
                    sbL2.append(str2);
                    sbL2.append(" tier=");
                    sbL2.append(lowerCase3);
                    sbL2.append(" preview=");
                    sbL2.append(zIsPreview2);
                    AbstractC3806e6.c(sbL2.toString());
                    c2195Vc2.e();
                }
            }
            return ug2;
        }
        Gg3.i(objD);
        S72 s72D = S72.g.d(c2195Vc3.I.getApplicationContext());
        c0116Bc1.R = c2195Vc3;
        c0116Bc1.Y = 1;
        objD = AbstractC7301r83.d(s72D.f, c0116Bc1);
        if (objD == xu) {
            return xu;
        }
        C4205fb1 c4205fb4 = (C4205fb1) objD;
        C3456cn c3456cn = C3456cn.a;
        Context applicationContext = c2195Vc3.I.getApplicationContext();
        c0116Bc1.R = c2195Vc3;
        c0116Bc1.S = c4205fb4;
        c0116Bc1.Y = 2;
        Object objA = c3456cn.a(applicationContext, c0116Bc1);
        if (objA == xu) {
            return xu;
        }
        c4205fb1 = c4205fb4;
        objD = objA;
        list = (List) objD;
        gb2 = (GB2) WM0.w.v(c2195Vc3.I.getApplicationContext()).p.O.getValue();
        c2195Vc3.D = gb2;
        str = c4205fb1.V;
        String str11 = c4205fb1.U;
        String str12 = c4205fb1.n;
        c2195Vc3.E = new C7866tF2(str, str11, str12);
        EnumC4104fC1.P.getClass();
        String str13 = C8128uE0.e(str12).O;
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C0220Cc1 c0220Cc2 = new C0220Cc1(str, list, c4205fb1, str13, gb2, c2195Vc3.I, null);
        c0116Bc1.R = c2195Vc3;
        c0116Bc1.S = c4205fb1;
        c0116Bc1.T = list;
        c0116Bc1.U = gb2;
        c0116Bc1.V = str;
        c0116Bc1.Y = 3;
        objH = AbstractC5030if3.h(executorC8203uX2, c0220Cc2, c0116Bc1);
        if (objH == xu) {
            return xu;
        }
        gb3 = gb2;
        c2195Vc2 = c2195Vc3;
        str2 = str;
        c4205fb2 = c4205fb1;
        list2 = list;
        objD = objH;
        c8486va2 = (C8486va2) objD;
        if (AbstractC8011tn2.o(str2)) {
            str5 = c4205fb2.U;
            if (AbstractC8011tn2.o(str5)) {
                str5 = "(default)";
            }
            str2 = "(follow)" + ((Object) str5);
        }
        UG2 ug3 = UG2.a;
        if (c8486va2 == null) {
            File file4 = AbstractC3806e6.a;
            String lowerCase4 = gb3.name().toLowerCase(Locale.ROOT);
            int size4 = list2.size();
            StringBuilder sbN2 = AbstractC0094Ax.n("WALLPAPER no usable pack — wanted=", str2, ", tier=", lowerCase4, ", catalog=");
            sbN2.append(size4);
            AbstractC3806e6.c(sbN2.toString());
            if (c2195Vc2.r) {
                c2195Vc2.b();
            }
        } else {
            if (c2195Vc2.r) {
                str3 = c8486va2.a.a;
                c3724dn = c2195Vc2.s;
                if (c3724dn != null) {
                    str4 = c3724dn.a;
                } else {
                    str4 = null;
                }
                if (!AbstractC2894ag3.b(str3, str4)) {
                    if (c2195Vc2.r) {
                        c2195Vc2.b();
                    }
                    c2195Vc2.s = c8486va2.a;
                    c2195Vc2.p = new C5732lI(c8486va2.b, 45000L, 45000L, null, null, 114);
                    c2195Vc2.r = true;
                    if (!c2195Vc2.isPreview()) {
                        C3724dn c3724dn6 = MayaWallpaperService.O;
                        C3724dn c3724dn7 = c8486va2.a;
                        MayaWallpaperService.O = true ^ c3724dn7.i ? c3724dn7 : null;
                    }
                    File file5 = AbstractC3806e6.a;
                    String str14 = c8486va2.a.a;
                    int size5 = c8486va2.b.size();
                    boolean z3 = c8486va2.a.i;
                    String lowerCase5 = gb3.name().toLowerCase(Locale.ROOT);
                    boolean zIsPreview3 = c2195Vc2.isPreview();
                    StringBuilder sbL3 = AbstractC1329Mu.l("WALLPAPER pack=", size5, str14, " clips=", " scene=");
                    sbL3.append(z3);
                    sbL3.append(" wanted=");
                    sbL3.append(str2);
                    sbL3.append(" tier=");
                    sbL3.append(lowerCase5);
                    sbL3.append(" preview=");
                    sbL3.append(zIsPreview3);
                    AbstractC3806e6.c(sbL3.toString());
                    c2195Vc2.e();
                }
            } else {
                if (c2195Vc2.r) {
                    c2195Vc2.b();
                }
                c2195Vc2.s = c8486va2.a;
                c2195Vc2.p = new C5732lI(c8486va2.b, 45000L, 45000L, null, null, 114);
                c2195Vc2.r = true;
                if (!c2195Vc2.isPreview()) {
                    C3724dn c3724dn8 = MayaWallpaperService.O;
                    C3724dn c3724dn9 = c8486va2.a;
                    MayaWallpaperService.O = true ^ c3724dn9.i ? c3724dn9 : null;
                }
                File file6 = AbstractC3806e6.a;
                String str15 = c8486va2.a.a;
                int size6 = c8486va2.b.size();
                boolean z4 = c8486va2.a.i;
                String lowerCase6 = gb3.name().toLowerCase(Locale.ROOT);
                boolean zIsPreview4 = c2195Vc2.isPreview();
                StringBuilder sbL4 = AbstractC1329Mu.l("WALLPAPER pack=", size6, str15, " clips=", " scene=");
                sbL4.append(z4);
                sbL4.append(" wanted=");
                sbL4.append(str2);
                sbL4.append(" tier=");
                sbL4.append(lowerCase6);
                sbL4.append(" preview=");
                sbL4.append(zIsPreview4);
                AbstractC3806e6.c(sbL4.toString());
                c2195Vc2.e();
            }
        }
        return ug3;
    }

    public final void b() {
        this.r = false;
        if (!isPreview()) {
            C3724dn c3724dn = MayaWallpaperService.O;
            MayaWallpaperService.O = null;
        }
        this.s = null;
        this.p = new C5732lI(V50.O, 0L, 0L, null, null, 126);
        c();
        this.d = null;
        this.o = false;
        this.A.n = 0;
        this.A.o = 0;
        this.A.p = false;
    }

    public final void c() {
        KY1 ky1 = this.k;
        if (ky1 != null) {
            this.k = null;
            ky1.S = true;
            ky1.interrupt();
        }
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null) {
            return;
        }
        this.b = null;
        this.e = null;
        if (this.g == 0) {
            this.h = SystemClock.uptimeMillis();
        }
        this.g++;
        Thread thread = new Thread(new RunnableC6485o60(20, this, mediaPlayer));
        thread.setDaemon(true);
        thread.start();
    }

    public final void d(String str) {
        if (AbstractC2894ag3.b(this.H, str)) {
            return;
        }
        this.H = str;
        File file = AbstractC3806e6.a;
        PU1.f("WALLPAPER ", str);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x027c  */
    public final void e() {
        Object nu1;
        StackTraceElement stackTraceElement;
        String strP0;
        String methodName;
        String strX0;
        String str;
        int i = 0;
        int i2 = 1;
        if (AbstractC3434ch3.a) {
            d("idle: light mode after a crash loop, no player started");
            return;
        }
        if (!this.r) {
            d("idle: no pack loaded yet");
            return;
        }
        C3724dn c3724dn = this.s;
        if (c3724dn == null) {
            d("idle: no character");
            return;
        }
        if (c3724dn.i) {
            if (this.t) {
                if (this.k != null && this.d != null) {
                    this.H = null;
                    return;
                }
                if (this.o) {
                    d("idle: scene " + c3724dn.a + " could not be played on this show");
                    return;
                }
                ConcurrentHashMap concurrentHashMap = AbstractC7740sn.a;
                Context applicationContext = this.I.getApplicationContext();
                EnumC3991en enumC3991en = EnumC3991en.a0;
                File fileC = AbstractC7740sn.c(applicationContext, c3724dn, enumC3991en);
                if (fileC == null) {
                    d("idle: scene " + c3724dn.a + " is not on the phone");
                    return;
                }
                this.H = null;
                Surface surface = this.c;
                if (surface == null) {
                    File file = AbstractC3806e6.a;
                    AbstractC0094Ax.v("WALLPAPER no surface yet — scene ", c3724dn.a, " deferred");
                    return;
                }
                c();
                int i3 = this.g;
                long j = this.h;
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (i3 > 0 && jUptimeMillis - j < 1500) {
                    this.d = null;
                    return;
                }
                this.A.p = true;
                long j2 = AbstractC2894ag3.b(this.n, c3724dn.a) ? this.m : 0L;
                this.n = c3724dn.a;
                C5766lQ1 c5766lQ1 = new C5766lQ1();
                KY1 ky1 = new KY1(fileC, surface, this.l, j2, new C5410k52(this, c5766lQ1, c3724dn, this.I));
                c5766lQ1.O = ky1;
                this.k = ky1;
                this.d = enumC3991en;
                Object obj = c5766lQ1.O;
                (obj != null ? (KY1) obj : null).start();
                return;
            }
            return;
        }
        this.H = null;
        int iA = this.q.a(this.u, this.w);
        EnumC3991en enumC3991enE = this.p.e(iA, this.v, SystemClock.uptimeMillis());
        if (enumC3991enE == null) {
            EnumC6382ni1 enumC6382ni1 = this.v;
            StringBuilder sb = new StringBuilder("idle: pack serves nothing for ");
            switch (iA) {
                case 1:
                    str = "DORMANT";
                    break;
                case 2:
                    str = "WAKING";
                    break;
                case 3:
                    str = "HEARING";
                    break;
                case 4:
                    str = "THINKING";
                    break;
                case 5:
                    str = "SPEAKING";
                    break;
                case 6:
                    str = "FAULT";
                    break;
                default:
                    str = "null";
                    break;
            }
            sb.append(str);
            sb.append("/");
            sb.append(enumC6382ni1);
            d(sb.toString());
            return;
        }
        if (enumC3991enE == this.d) {
            return;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        EnumC3991en enumC3991en2 = this.e;
        long j3 = this.f;
        if (!AbstractC2894ag3.b(enumC3991en2, enumC3991enE) || jUptimeMillis2 - j3 >= 4000) {
            if (this.e == enumC3991enE) {
                File file2 = AbstractC3806e6.a;
                AbstractC0094Ax.y(AbstractC0094Ax.m("WALLPAPER ", enumC3991enE.O, " was not ready after ", jUptimeMillis2 - this.f), " ms, opening it again");
            }
            ConcurrentHashMap concurrentHashMap2 = AbstractC7740sn.a;
            File fileC2 = AbstractC7740sn.c(this.I.getApplicationContext(), c3724dn, enumC3991enE);
            if (fileC2 == null) {
                File file3 = AbstractC3806e6.a;
                AbstractC7896tN0.l("WALLPAPER clip missing: ", enumC3991enE.O, " in ", c3724dn.a);
                return;
            }
            Surface surface2 = this.c;
            if (surface2 == null) {
                if (this.i) {
                    return;
                }
                this.i = true;
                File file4 = AbstractC3806e6.a;
                AbstractC0094Ax.v("WALLPAPER no surface yet — ", enumC3991enE.O, " deferred");
                return;
            }
            c();
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            int i4 = this.g;
            long j4 = this.h;
            if (i4 > 0 && jUptimeMillis3 - j4 < 1500) {
                this.d = null;
                return;
            }
            if (i4 > 0 && !this.j) {
                this.j = true;
                File file5 = AbstractC3806e6.a;
                AbstractC0094Ax.y(AbstractC0094Ax.l("WALLPAPER the last player has not let go after ", jUptimeMillis3 - j4, " ms, opening ", enumC3991enE.O), " anyway");
            }
            this.A.p = false;
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.b = mediaPlayer;
            MayaWallpaperService mayaWallpaperService = this.I;
            try {
                mediaPlayer.setDataSource(fileC2.getAbsolutePath());
                mediaPlayer.setSurface(surface2);
                mediaPlayer.setLooping(enumC3991enE.P);
                mediaPlayer.setOnVideoSizeChangedListener(new C9031xc1(this, 0));
                mediaPlayer.setOnPreparedListener(new C5713lD0(this, mediaPlayer, enumC3991enE));
                mediaPlayer.setOnCompletionListener(new C5445kD0(this, i2));
                mediaPlayer.setOnErrorListener(new C9299yc1(i, enumC3991enE, this, mayaWallpaperService));
                mediaPlayer.prepareAsync();
                this.e = enumC3991enE;
                this.f = SystemClock.uptimeMillis();
                nu1 = UG2.a;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Throwable thA = OU1.a(nu1);
            if (thA != null) {
                File file6 = AbstractC3806e6.a;
                String str2 = enumC3991enE.O;
                String simpleName = thA.getClass().getSimpleName();
                String message = thA.getMessage();
                if (message == null) {
                    message = "";
                }
                String strP1 = AbstractC5868ln2.p0(90, message);
                StackTraceElement[] stackTrace = thA.getStackTrace();
                int length = stackTrace.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        stackTraceElement = null;
                        break;
                    }
                    stackTraceElement = stackTrace[i5];
                    if (AbstractC8011tn2.u(stackTraceElement.getClassName(), "android.media.", false)) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (stackTraceElement == null || (methodName = stackTraceElement.getMethodName()) == null || (strX0 = AbstractC5868ln2.x0(methodName, '_')) == null) {
                    strP0 = "?";
                } else {
                    strP0 = AbstractC5868ln2.p0(32, strX0);
                    if (strP0.length() == 0) {
                        strP0 = null;
                    }
                    if (strP0 == null) {
                        strP0 = "?";
                    }
                }
                StringBuilder sbN = AbstractC0094Ax.n("WALLPAPER cannot open ", str2, ": ", simpleName, " ");
                sbN.append(strP1);
                sbN.append(" at=");
                sbN.append(strP0);
                AbstractC3806e6.c(sbN.toString());
                this.d = null;
                c();
            }
        }
    }

    public final void f(boolean z) {
        if (z) {
            this.C = true;
        }
        if (this.B) {
            return;
        }
        if (!this.r || this.C) {
            this.B = true;
            this.C = false;
            AbstractC5030if3.f(this.x, null, 0, new C2091Uc1(this, null), 3);
        }
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onCreate(SurfaceHolder surfaceHolder) {
        Object value;
        super.onCreate(surfaceHolder);
        setTouchEventsEnabled(true);
        File file = AbstractC3806e6.a;
        boolean zIsPreview = isPreview();
        MayaWallpaperService mayaWallpaperService = this.I;
        AbstractC3806e6.c("WALLPAPER engine created preview=" + zIsPreview + " lowRam=" + AbstractC6384ni3.d(mayaWallpaperService.getApplicationContext()));
        if (!isPreview()) {
            this.z = true;
            C2544Yl2 c2544Yl2 = MayaWallpaperService.P;
            do {
                value = c2544Yl2.getValue();
            } while (!c2544Yl2.h(value, Integer.valueOf(((Number) value).intValue() + 1)));
        }
        C9567zc1 c9567zc1 = new C9567zc1(this, mayaWallpaperService);
        c9567zc1.setEGLContextClientVersion(2);
        c9567zc1.setEGLConfigChooser(8, 8, 8, 8, 0, 0);
        c9567zc1.setRenderer(this.A);
        c9567zc1.setRenderMode(1);
        this.a = c9567zc1;
        f(false);
        C0428Ec1 c0428Ec1 = new C0428Ec1(mayaWallpaperService, this, null);
        C3639dU c3639dU = this.x;
        AbstractC5030if3.f(c3639dU, null, 0, c0428Ec1, 3);
        AbstractC5030if3.f(c3639dU, null, 0, new C0740Hc1(mayaWallpaperService, this, null), 3);
        AbstractC5030if3.f(c3639dU, null, 0, new C0844Ic1(this, null), 3);
        AbstractC5030if3.f(c3639dU, null, 0, new C0948Jc1(this, null), 3);
        AbstractC5030if3.f(c3639dU, null, 0, new C1052Kc1(this, null), 3);
        AbstractC5030if3.f(c3639dU, null, 0, new C1156Lc1(this, null), 3);
        AbstractC5030if3.f(c3639dU, null, 0, new C1259Mc1(this, null), 3);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onDestroy() {
        Object value;
        int iIntValue;
        if (!isPreview()) {
            C3724dn c3724dn = MayaWallpaperService.O;
            MayaWallpaperService.O = null;
        }
        if (this.z) {
            this.z = false;
            C2544Yl2 c2544Yl2 = MayaWallpaperService.P;
            do {
                value = c2544Yl2.getValue();
                iIntValue = ((Number) value).intValue() - 1;
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
            } while (!c2544Yl2.h(value, Integer.valueOf(iIntValue)));
        }
        c();
        C9567zc1 c9567zc1 = this.a;
        if (c9567zc1 != null) {
            c9567zc1.a();
        }
        this.a = null;
        Surface surface = this.c;
        if (surface != null) {
            surface.release();
        }
        this.c = null;
        AbstractC8746wY2.f(this.x, null);
        super.onDestroy();
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
        c();
        C9567zc1 c9567zc1 = this.a;
        if (c9567zc1 != null) {
            c9567zc1.onPause();
        }
        super.onSurfaceDestroyed(surfaceHolder);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.p.v = true;
            e();
        }
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onVisibilityChanged(boolean z) {
        File file = AbstractC3806e6.a;
        AbstractC6079mb1.k("WALLPAPER visible=", z);
        this.t = z;
        boolean z2 = false;
        if (z) {
            C9567zc1 c9567zc1 = this.a;
            if (c9567zc1 != null) {
                c9567zc1.onResume();
            }
            if (!this.G) {
                this.G = true;
                AbstractC5030if3.f(this.x, AbstractC5651l00.b, 0, new C0012Ac1(this.I, null), 2);
            }
            f(true);
            MediaPlayer mediaPlayer = this.b;
            if (mediaPlayer != null) {
                try {
                    mediaPlayer.start();
                } catch (Throwable unused) {
                }
            }
            this.o = false;
            e();
            return;
        }
        c();
        this.d = null;
        C3724dn c3724dn = this.s;
        if (c3724dn != null && c3724dn.i) {
            z2 = true;
        }
        C9567zc1 c9567zc2 = this.a;
        if (c9567zc2 != null) {
            c9567zc2.setPreserveEGLContextOnPause(z2);
        }
        C9567zc1 c9567zc3 = this.a;
        if (c9567zc3 != null) {
            c9567zc3.onPause();
        }
        if (z2) {
            return;
        }
        Surface surface = this.c;
        if (surface != null) {
            surface.release();
        }
        this.c = null;
    }
}
