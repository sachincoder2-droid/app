package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: bG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3051bG2 {
    public static final AbstractC7158qc3 a;
    public static final C4020eu0 b;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new C4121fG2();
        } else if (i >= 28) {
            a = new C3853eG2();
        } else {
            a = new C3586dG2();
        }
        b = new C4020eu0(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface a(Context context, InterfaceC0651Gg0 interfaceC0651Gg0, Resources resources, int i, String str, int i2, int i3, Cg3 cg3, boolean z) {
        Typeface typefaceF;
        Typeface typefaceCreate;
        Typeface typeface;
        int i4 = 2;
        boolean z2 = false;
        byte b2 = 0;
        int i5 = 1;
        int i6 = -3;
        if (interfaceC0651Gg0 instanceof C0963Jg0) {
            C0963Jg0 c0963Jg0 = (C0963Jg0) interfaceC0651Gg0;
            String str2 = c0963Jg0.d;
            typefaceF = null;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (cg3 != null) {
                    new Handler(Looper.getMainLooper()).post(new PO1(i5, cg3, typefaceCreate));
                }
                return typefaceCreate;
            }
            byte b3 = !z ? cg3 != null : c0963Jg0.c != 0;
            int i7 = z ? c0963Jg0.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            C1563Pa1 c1563Pa1 = new C1563Pa1(14, z2);
            c1563Pa1.P = cg3;
            C8890x5 c8890x5 = c0963Jg0.a;
            YJ1 yj1 = new YJ1(3, c1563Pa1, handler);
            if (b3 == true) {
                C4020eu0 c4020eu0 = AbstractC0339Dg0.a;
                String str3 = ((String) c8890x5.f) + "-" + i3;
                typeface = (Typeface) AbstractC0339Dg0.a.a(str3);
                if (typeface != null) {
                    handler.post(new RunnableC2218Vi0(i4, c1563Pa1, typeface));
                    typefaceF = typeface;
                } else if (i7 == -1) {
                    C0235Cg0 c0235Cg0A = AbstractC0339Dg0.a(str3, context, c8890x5, i3);
                    yj1.r(c0235Cg0A);
                    typefaceF = c0235Cg0A.a;
                } else {
                    try {
                        try {
                            try {
                                C0235Cg0 c0235Cg0 = (C0235Cg0) AbstractC0339Dg0.b.submit(new CallableC0131Bg0(str3, context, c8890x5, i3, 0)).get(i7, TimeUnit.MILLISECONDS);
                                yj1.r(c0235Cg0);
                                typefaceF = c0235Cg0.a;
                            } catch (ExecutionException e) {
                                throw new RuntimeException(e);
                            } catch (TimeoutException unused) {
                                throw new InterruptedException("timeout");
                            }
                        } catch (InterruptedException e2) {
                            throw e2;
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) yj1.Q).post(new RunnableC4299fx((C1563Pa1) yj1.P, i6, b2 == true ? 1 : 0));
                    }
                }
            } else {
                C4020eu0 c4020eu1 = AbstractC0339Dg0.a;
                String str4 = ((String) c8890x5.f) + "-" + i3;
                typeface = (Typeface) AbstractC0339Dg0.a.a(str4);
                if (typeface != null) {
                    handler.post(new RunnableC2218Vi0(i4, c1563Pa1, typeface));
                    typefaceF = typeface;
                } else {
                    C8082u40 c8082u40 = new C8082u40(yj1, 1);
                    synchronized (AbstractC0339Dg0.c) {
                        try {
                            C0629Ga2 c0629Ga2 = AbstractC0339Dg0.d;
                            ArrayList arrayList = (ArrayList) c0629Ga2.get(str4);
                            if (arrayList != null) {
                                arrayList.add(c8082u40);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(c8082u40);
                                c0629Ga2.put(str4, arrayList2);
                                CallableC0131Bg0 callableC0131Bg0 = new CallableC0131Bg0(str4, context, c8890x5, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = AbstractC0339Dg0.b;
                                C8082u40 c8082u41 = new C8082u40(str4, 2);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                RunnableC4166fS runnableC4166fS = new RunnableC4166fS();
                                runnableC4166fS.P = callableC0131Bg0;
                                runnableC4166fS.Q = c8082u41;
                                runnableC4166fS.R = handler2;
                                threadPoolExecutor.execute(runnableC4166fS);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            typefaceF = a.f(context, (C0755Hg0) interfaceC0651Gg0, resources, i3);
            if (cg3 != null) {
                if (typefaceF != null) {
                    new Handler(Looper.getMainLooper()).post(new PO1(i5, cg3, typefaceF));
                } else {
                    cg3.a(-3);
                }
            }
        }
        if (typefaceF != null) {
            b.c(b(resources, i, str, i2, i3), typefaceF);
        }
        return typefaceF;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
