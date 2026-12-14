package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: yb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9293yb0 {
    public final Context a;
    public final WindowManager b;
    public final Handler c;
    public LinearLayout d;
    public WK1 e;
    public C7150qb0 f;
    public TextView g;
    public C1865Ry h;
    public C6014mL1 i;
    public ExecutorService j;
    public HK1 k;
    public C6170mw0 l;
    public volatile String m;
    public volatile List n;
    public volatile long o;
    public volatile boolean p;
    public final C2305We q;
    public volatile C1755Qw1 r;
    public volatile String s;
    public volatile long t;
    public volatile int u;
    public final RunnableC7417rb0 v;

    public C9293yb0(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = (WindowManager) applicationContext.getSystemService(WindowManager.class);
        this.c = new Handler(Looper.getMainLooper());
        this.m = "back";
        this.n = Q50.O;
        this.q = new C2305We(5, 3, 2);
        this.v = new RunnableC7417rb0(this, 1);
    }

    public static String g(P90 p90) {
        String str;
        int iOrdinal = p90.b.a.ordinal();
        C3401cb0 c3401cb0 = p90.b;
        if (iOrdinal == 0) {
            C3134bb0 c3134bb0 = c3401cb0.b;
            return (c3134bb0 == null || (str = c3134bb0.b) == null) ? "?" : str;
        }
        if (iOrdinal == 1) {
            C3134bb0 c3134bb1 = c3401cb0.b;
            return AbstractC1329Mu.h("Maybe ", c3134bb1 != null ? c3134bb1.b : null);
        }
        if (iOrdinal == 2) {
            return "Unknown";
        }
        if (iOrdinal == 3) {
            return "Too far";
        }
        throw new C6288nN();
    }

    public static /* synthetic */ boolean j(C9293yb0 c9293yb0, String str, List list, String str2, int i) {
        if ((i & 4) != 0) {
            str2 = "Maya · face scan";
        }
        return c9293yb0.i(str, list, str2, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, InterfaceC4174fU interfaceC4174fU) {
        C8221ub0 c8221ub0;
        C9293yb0 c9293yb0;
        long jElapsedRealtime;
        if (interfaceC4174fU instanceof C8221ub0) {
            c8221ub0 = (C8221ub0) interfaceC4174fU;
            int i = c8221ub0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8221ub0.V = i - Integer.MIN_VALUE;
            } else {
                c8221ub0 = new C8221ub0(this, interfaceC4174fU);
            }
        } else {
            c8221ub0 = new C8221ub0(this, interfaceC4174fU);
        }
        Object obj = c8221ub0.T;
        XU xu = XU.O;
        int i2 = c8221ub0.V;
        if (i2 == 0) {
            Gg3.i(obj);
            c9293yb0 = this;
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jElapsedRealtime = c8221ub0.S;
            c9293yb0 = c8221ub0.R;
            Gg3.i(obj);
        }
        do {
            C2305We c2305We = c9293yb0.q;
            if (c2305We.g() >= c2305We.P || SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                return c9293yb0.q.h();
            }
            c8221ub0.R = c9293yb0;
            c8221ub0.S = jElapsedRealtime;
            c8221ub0.V = 1;
        } while (R03.b(120L, c8221ub0) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, InterfaceC4174fU interfaceC4174fU) {
        C8489vb0 c8489vb0;
        C9293yb0 c9293yb0;
        long jElapsedRealtime;
        if (interfaceC4174fU instanceof C8489vb0) {
            c8489vb0 = (C8489vb0) interfaceC4174fU;
            int i = c8489vb0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8489vb0.V = i - Integer.MIN_VALUE;
            } else {
                c8489vb0 = new C8489vb0(this, interfaceC4174fU);
            }
        } else {
            c8489vb0 = new C8489vb0(this, interfaceC4174fU);
        }
        Object obj = c8489vb0.T;
        XU xu = XU.O;
        int i2 = c8489vb0.V;
        if (i2 == 0) {
            Gg3.i(obj);
            c9293yb0 = this;
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jElapsedRealtime = c8489vb0.S;
            c9293yb0 = c8489vb0.R;
            Gg3.i(obj);
        }
        while (c9293yb0.u == 0 && SystemClock.elapsedRealtime() < jElapsedRealtime) {
            c8489vb0.R = c9293yb0;
            c8489vb0.S = jElapsedRealtime;
            c8489vb0.V = 1;
            if (R03.b(100L, c8489vb0) == xu) {
                return xu;
            }
        }
        return Boolean.valueOf(c9293yb0.u > 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum c(long j, InterfaceC4174fU interfaceC4174fU) {
        C8757wb0 c8757wb0;
        C1755Qw1 c1755Qw1;
        long jElapsedRealtime;
        EnumC1651Pw1 enumC1651Pw1;
        EnumC1651Pw1 enumC1651Pw1B;
        if (interfaceC4174fU instanceof C8757wb0) {
            c8757wb0 = (C8757wb0) interfaceC4174fU;
            int i = c8757wb0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8757wb0.V = i - Integer.MIN_VALUE;
            } else {
                c8757wb0 = new C8757wb0(this, interfaceC4174fU);
            }
        } else {
            c8757wb0 = new C8757wb0(this, interfaceC4174fU);
        }
        Object obj = c8757wb0.T;
        XU xu = XU.O;
        int i2 = c8757wb0.V;
        if (i2 == 0) {
            Gg3.i(obj);
            C1755Qw1 c1755Qw2 = this.r;
            if (c1755Qw2 == null) {
                return EnumC1651Pw1.T;
            }
            c1755Qw1 = c1755Qw2;
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jElapsedRealtime = c8757wb0.S;
            c1755Qw1 = c8757wb0.R;
            Gg3.i(obj);
        }
        while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
            synchronized (c1755Qw1) {
                enumC1651Pw1B = c1755Qw1.b(SystemClock.elapsedRealtime());
            }
            if (enumC1651Pw1B.a()) {
                return enumC1651Pw1B;
            }
            c8757wb0.R = c1755Qw1;
            c8757wb0.S = jElapsedRealtime;
            c8757wb0.V = 1;
            if (R03.b(150L, c8757wb0) == xu) {
                return xu;
            }
        }
        synchronized (c1755Qw1) {
            enumC1651Pw1 = c1755Qw1.d.a() ? c1755Qw1.d : EnumC1651Pw1.T;
        }
        return enumC1651Pw1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C9025xb0 c9025xb0;
        WK1 wk1;
        C9293yb0 c9293yb0;
        boolean z = false;
        if (interfaceC4174fU instanceof C9025xb0) {
            c9025xb0 = (C9025xb0) interfaceC4174fU;
            int i = c9025xb0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9025xb0.V = i - Integer.MIN_VALUE;
            } else {
                c9025xb0 = new C9025xb0(this, interfaceC4174fU);
            }
        } else {
            c9025xb0 = new C9025xb0(this, interfaceC4174fU);
        }
        Object obj = c9025xb0.T;
        XU xu = XU.O;
        int i2 = c9025xb0.V;
        if (i2 == 0) {
            Gg3.i(obj);
            WK1 wk2 = this.e;
            if (wk2 == null) {
                return Boolean.FALSE;
            }
            c9025xb0.R = this;
            c9025xb0.S = wk2;
            c9025xb0.V = 1;
            Context context = this.a;
            C9277yX1 c9277yX1 = new C9277yX1(AbstractC3162bg3.d(c9025xb0));
            try {
                RunnableC6784pD runnableC6784pDB = C6014mL1.b(context);
                runnableC6784pDB.a(new RunnableC2177Uy(c9277yX1, this, runnableC6784pDB), AbstractC4986iW.i(context));
            } catch (Throwable unused) {
                c9277yX1.l(null);
            }
            Object objA = c9277yX1.a();
            if (objA == xu) {
                return xu;
            }
            wk1 = wk2;
            obj = objA;
            c9293yb0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wk1 = c9025xb0.S;
            c9293yb0 = c9025xb0.R;
            Gg3.i(obj);
        }
        C6014mL1 c6014mL1 = (C6014mL1) obj;
        if (c6014mL1 == null) {
            return Boolean.FALSE;
        }
        try {
            C1865Ry c1865Ry = new C1865Ry(1);
            c1865Ry.P.g(EnumC3344cN0.S);
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            HK1 hk1D = new C8849ww0(1).d();
            hk1D.E(wk1.getSurfaceProvider());
            C7575sA c7575sA = new C7575sA(1);
            c7575sA.e();
            c7575sA.f();
            C6170mw0 c6170mw0C = c7575sA.c();
            c6170mw0C.F(executorServiceNewSingleThreadExecutor, new O2(c9293yb0, 12));
            c6014mL1.a(c1865Ry, AbstractC2894ag3.b(c9293yb0.m, "front") ? C7520rz.b : C7520rz.c, hk1D, c6170mw0C);
            c9293yb0.h = c1865Ry;
            c9293yb0.i = c6014mL1;
            c9293yb0.j = executorServiceNewSingleThreadExecutor;
            c9293yb0.k = hk1D;
            c9293yb0.l = c6170mw0C;
            z = true;
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            String simpleName = e.getClass().getSimpleName();
            String message = e.getMessage();
            AbstractC7896tN0.l("FACE overlay bind failed ", simpleName, ": ", message != null ? AbstractC5868ln2.p0(120, message) : null);
        }
        return Boolean.valueOf(z);
    }

    public final void e() {
        if (!AbstractC2894ag3.b(Looper.myLooper(), Looper.getMainLooper())) {
            this.c.post(new RunnableC7417rb0(this, 0));
            return;
        }
        this.c.removeCallbacks(this.v);
        this.p = true;
        h();
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            try {
                this.b.removeView(linearLayout);
            } catch (Throwable unused) {
            }
        }
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
    }

    public final void f() {
        Object nu1;
        WK1 wk1 = this.e;
        if (wk1 == null) {
            return;
        }
        try {
            nu1 = wk1.getBitmap();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        Bitmap bitmap = (Bitmap) nu1;
        if (bitmap == null) {
            return;
        }
        ViewParent parent = wk1.getParent();
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout == null) {
            return;
        }
        ImageView imageView = new ImageView(this.a);
        imageView.setImageBitmap(bitmap);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        frameLayout.addView(imageView, 1, new FrameLayout.LayoutParams(-1, -1));
        h();
    }

    public final void h() {
        C6014mL1 c6014mL1;
        try {
            C6170mw0 c6170mw0 = this.l;
            if (c6170mw0 != null) {
                c6170mw0.C();
            }
        } catch (Throwable unused) {
        }
        try {
            HK1 hk1 = this.k;
            C6170mw0 c6170mw1 = this.l;
            if (hk1 != null && c6170mw1 != null && (c6014mL1 = this.i) != null) {
                c6014mL1.d(hk1, c6170mw1);
            }
        } catch (Throwable unused2) {
        }
        try {
            C1865Ry c1865Ry = this.h;
            if (c1865Ry != null) {
                c1865Ry.P.g(EnumC3344cN0.O);
            }
        } catch (Throwable unused3) {
        }
        try {
            ExecutorService executorService = this.j;
            if (executorService != null) {
                executorService.shutdown();
            }
        } catch (Throwable unused4) {
        }
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
    }

    public final boolean i(String str, List list, String str2, C1755Qw1 c1755Qw1, String str3) {
        if (this.d != null) {
            e();
        }
        this.m = str;
        this.n = list;
        C2305We c2305We = this.q;
        synchronized (c2305We) {
            ((C8791wi) c2305We.Q).clear();
        }
        this.u = 0;
        this.p = false;
        this.r = c1755Qw1;
        this.s = str3;
        this.t = 0L;
        DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        int i = (int) (10 * f);
        int iMin = ((int) Math.min(displayMetrics.widthPixels * 0.92f, ((displayMetrics.heightPixels * 0.62f) * 3.0f) / 4.0f)) - (i * 2);
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(i, i, i, i);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(22 * f);
        gradientDrawable.setColor(-234024159);
        gradientDrawable.setStroke((int) (2 * f), -11567873);
        linearLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textView = new TextView(this.a);
        textView.setText(str2);
        textView.setTextColor(-1);
        textView.setTextSize(2, 13.0f);
        textView.getPaint().setFakeBoldText(true);
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(this.a);
        textView2.setText("✕");
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 18.0f);
        int i2 = i / 2;
        textView2.setPadding(i, 0, 0, i2);
        textView2.setOnClickListener(new ViewOnClickListenerC7685sb0(this, 0));
        textView2.setContentDescription("Close face scan");
        linearLayout2.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.a);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(16 * f);
        gradientDrawable2.setColor(-16777216);
        frameLayout.setBackground(gradientDrawable2);
        frameLayout.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        frameLayout.setClipToOutline(true);
        WK1 wk1 = new WK1(this.a);
        wk1.setImplementationMode(SK1.COMPATIBLE);
        wk1.setScaleType(UK1.FILL_CENTER);
        C7150qb0 c7150qb0 = new C7150qb0(this.a);
        frameLayout.addView(wk1, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(c7150qb0, new FrameLayout.LayoutParams(-1, -1));
        TextView textView3 = new TextView(this.a);
        textView3.setText("Looking…");
        textView3.setTextColor(-1);
        textView3.setTextSize(2, 19.0f);
        textView3.getPaint().setFakeBoldText(true);
        textView3.setGravity(17);
        textView3.setPadding(0, i, 0, 0);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iMin, (iMin * 4) / 3);
        layoutParams.topMargin = i2;
        linearLayout.addView(frameLayout, layoutParams);
        linearLayout.addView(textView3, new LinearLayout.LayoutParams(-1, -2));
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-2, -2, 2038, 264, -3);
        layoutParams2.gravity = 17;
        try {
            this.b.addView(linearLayout, layoutParams2);
            this.d = linearLayout;
            this.e = wk1;
            this.f = c7150qb0;
            this.g = textView3;
            c7150qb0.setScanning(true);
            this.c.postDelayed(this.v, 25000L);
            return true;
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            String simpleName = e.getClass().getSimpleName();
            String message = e.getMessage();
            AbstractC7896tN0.l("FACE overlay add failed ", simpleName, ": ", message != null ? AbstractC5868ln2.p0(100, message) : null);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060 A[EDGE_INSN: B:25:0x0060->B:26:0x0062 BREAK  A[LOOP:1: B:20:0x0049->B:42:?]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[LOOP:1: B:20:0x0049->B:42:?, LOOP_END, SYNTHETIC] */
    public final void k(List list, long j) {
        String str;
        Iterator it;
        this.p = true;
        f();
        C7150qb0 c7150qb0 = this.f;
        if (c7150qb0 != null) {
            c7150qb0.setScanning(false);
            c7150qb0.setProgress(1.0f);
            if (!list.isEmpty()) {
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            if (list.isEmpty()) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        str = "NO MATCH";
                                        break;
                                    } else if (((P90) it.next()).b.a == EnumC2866ab0.P) {
                                        str = "POSSIBLE MATCH";
                                        break;
                                    }
                                }
                            } else {
                                str = "NO MATCH";
                                break;
                            }
                        } else if (((P90) it2.next()).b.a == EnumC2866ab0.O) {
                            str = "MATCH FOUND";
                        }
                    }
                } else if (list.isEmpty()) {
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            str = "NO MATCH";
                            break;
                        } else if (((P90) it.next()).b.a == EnumC2866ab0.P) {
                            str = "POSSIBLE MATCH";
                            break;
                        }
                    }
                } else {
                    str = "NO MATCH";
                    break;
                }
            } else {
                str = "NO FACE";
            }
            c7150qb0.setVerdict(str);
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(list.isEmpty() ? "No face found" : AbstractC6552oM.Q(list, "   ", null, null, new I(this, 24), 30));
        }
        this.c.removeCallbacks(this.v);
        this.c.postDelayed(this.v, j);
    }
}
