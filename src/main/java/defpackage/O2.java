package defpackage;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.os.Bundle;
import android.os.SystemClock;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.TextView;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.ScreenCapturePermissionActivity;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O2 implements H2, InterfaceC3496cx, InterfaceC0272Cp1, InterfaceC1905Si, InterfaceC1550Ox0, EN, InterfaceC5098iw0, InterfaceC4442gU, InterfaceC4498gg1, InterfaceC1108Kq1, InterfaceC6330nX1 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public /* synthetic */ O2(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    @Override // defpackage.InterfaceC0272Cp1
    public void A(Object obj) {
        ((C0510Ex) this.P).h(obj);
    }

    @Override // defpackage.H2
    public void a(Object obj) {
        boolean z = false;
        switch (this.O) {
            case 0:
                ((InterfaceC0139Bi0) ((InterfaceC2232Vl2) this.P).getValue()).k(obj);
                break;
            case 2:
                G2 g2 = (G2) obj;
                BrowserActivity browserActivity = (BrowserActivity) this.P;
                ValueCallback valueCallback = browserActivity.n0;
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(g2.O, g2.P));
                }
                browserActivity.n0 = null;
                break;
            case TYPE_SINT32_VALUE:
                C7324rE0 c7324rE0 = MainActivity.n0;
                if (AbstractC2894ag3.b(((Map) obj).get("android.permission.RECORD_AUDIO"), Boolean.TRUE)) {
                    MainActivity mainActivity = (MainActivity) this.P;
                    boolean z2 = mainActivity.m0;
                    mainActivity.m0 = false;
                    AbstractC5030if3.f(AbstractC8790wh3.a(mainActivity), null, 0, new C8460vU0(mainActivity, z2, null), 3);
                }
                break;
            default:
                ScreenCapturePermissionActivity screenCapturePermissionActivity = (ScreenCapturePermissionActivity) this.P;
                G2 g3 = (G2) obj;
                int i = ScreenCapturePermissionActivity.j0;
                if (g3.O == -1 && g3.P != null) {
                    z = true;
                }
                C5482kM1.a.c(System.currentTimeMillis(), z ? EnumC4144fM1.R : EnumC4144fM1.S, EnumC4144fM1.P, EnumC4144fM1.Q);
                if (z) {
                    GD0 gd0 = MayaForegroundService.T5;
                    MayaForegroundService.D7 = g3.P;
                    GD0.G(screenCapturePermissionActivity, new Intent(screenCapturePermissionActivity, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.START_SCREEN_SHARE"));
                }
                screenCapturePermissionActivity.finish();
                break;
        }
    }

    @Override // defpackage.InterfaceC1905Si
    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public InterfaceFutureC7364rO0 mo2apply(Object obj) {
        Object obj2 = this.P;
        switch (this.O) {
            case 7:
                C1757Qx c1757Qx = (C1757Qx) obj2;
                c1757Qx.getClass();
                if (!Boolean.TRUE.equals((Boolean) obj)) {
                    return C0831Hz0.Q;
                }
                long j = c1757Qx.f;
                C5407k5 c5407k5 = new C5407k5(1);
                Set set = C2277Vx.h;
                C1965Sx c1965Sx = new C1965Sx(j, c5407k5);
                c1757Qx.c.a(c1965Sx);
                return c1965Sx.b;
            case 23:
                return ((OK1) obj2).d.g();
            default:
                return ((C1038Jz) obj2).j;
        }
    }

    @Override // defpackage.InterfaceC4498gg1
    public void b(byte[] bArr) {
        LinkedBlockingQueue linkedBlockingQueue = ((C6119mj1) this.P).B;
        if (linkedBlockingQueue.size() < 50) {
            linkedBlockingQueue.offer(bArr);
        } else {
            linkedBlockingQueue.size();
        }
    }

    @Override // defpackage.InterfaceC5098iw0
    public void c(D52 d52) throws Exception {
        Object nu1;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        String str;
        Bitmap bitmapCreateBitmap;
        switch (this.O) {
            case 12:
                final C9293yb0 c9293yb0 = (C9293yb0) this.P;
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (!c9293yb0.p && jElapsedRealtime - c9293yb0.o >= 250) {
                        c9293yb0.o = jElapsedRealtime;
                        Q90 q90B = Q90.m.b(c9293yb0.a);
                        if (q90B != null) {
                            try {
                                nu1 = d52.z();
                            } catch (Throwable th) {
                                nu1 = new NU1(th);
                            }
                            if (nu1 instanceof NU1) {
                                nu1 = null;
                            }
                            Bitmap bitmap4 = (Bitmap) nu1;
                            if (bitmap4 == null) {
                                bitmap = null;
                            } else {
                                int iB = d52.S.b();
                                if (iB == 0) {
                                    bitmap = bitmap4;
                                } else {
                                    int width = bitmap4.getWidth();
                                    int height = bitmap4.getHeight();
                                    Matrix matrix = new Matrix();
                                    matrix.postRotate(iB);
                                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap4, 0, 0, width, height, matrix, true);
                                    if (bitmapCreateBitmap2 != bitmap4) {
                                        bitmap4.recycle();
                                    }
                                    bitmap = bitmapCreateBitmap2;
                                }
                            }
                            if (bitmap != null) {
                                try {
                                    final ArrayList arrayListB = Q90.b(q90B, bitmap, c9293yb0.n);
                                    c9293yb0.q.e(arrayListB);
                                    c9293yb0.u++;
                                    final int width2 = bitmap.getWidth();
                                    final int height2 = bitmap.getHeight();
                                    final boolean zB = AbstractC2894ag3.b(c9293yb0.m, "front");
                                    C1755Qw1 c1755Qw1 = c9293yb0.r;
                                    final C5766lQ1 c5766lQ1 = new C5766lQ1();
                                    C4964iQ1 c4964iQ1 = new C4964iQ1();
                                    if (c1755Qw1 != null) {
                                        try {
                                            C1547Ow1 c1547Ow1B = AbstractC5808la3.b(c9293yb0.s, arrayListB);
                                            if (!c1547Ow1B.a() || jElapsedRealtime - c9293yb0.t <= 1000) {
                                                bitmap3 = bitmap;
                                                c4964iQ1 = c4964iQ1;
                                                c1755Qw1 = c1755Qw1;
                                            } else {
                                                c9293yb0.t = jElapsedRealtime;
                                                if (zB) {
                                                    int width3 = bitmap.getWidth();
                                                    int height3 = bitmap.getHeight();
                                                    Matrix matrix2 = new Matrix();
                                                    matrix2.preScale(-1.0f, 1.0f);
                                                    bitmap3 = bitmap;
                                                    try {
                                                        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width3, height3, matrix2, true);
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        bitmap2 = bitmap3;
                                                        bitmap2.recycle();
                                                        throw th;
                                                    }
                                                } else {
                                                    bitmap3 = bitmap;
                                                    bitmapCreateBitmap = null;
                                                }
                                                C1799Rh1.r(bitmapCreateBitmap == null ? bitmap3 : bitmapCreateBitmap, 0, 6);
                                                c9293yb0.getClass();
                                                if (bitmapCreateBitmap != null) {
                                                    bitmapCreateBitmap.recycle();
                                                }
                                            }
                                            synchronized (c1755Qw1) {
                                                c1755Qw1.a(c1547Ow1B, jElapsedRealtime);
                                                EnumC1651Pw1 enumC1651Pw1 = c1755Qw1.d;
                                                int i = c1755Qw1.e;
                                                int iOrdinal = enumC1651Pw1.ordinal();
                                                if (iOrdinal == 2) {
                                                    str = "Now turn your head to one side";
                                                } else if (iOrdinal == 3) {
                                                    str = "✓ It's you";
                                                } else if (iOrdinal == 4) {
                                                    str = "Not recognised";
                                                } else if (iOrdinal != 5) {
                                                    int iC = AbstractC0094Ax.C(i);
                                                    if (iC == 0) {
                                                        str = "Look at the camera";
                                                    } else if (iC != 1) {
                                                        str = iC != 4 ? "Hold still…" : "Looking for the owner…";
                                                    } else {
                                                        str = "Come a little closer";
                                                    }
                                                } else {
                                                    str = "Couldn't see you clearly";
                                                }
                                                c5766lQ1.O = str;
                                                c4964iQ1.O = c1755Qw1.f;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bitmap3 = bitmap;
                                        }
                                    } else {
                                        bitmap3 = bitmap;
                                        c4964iQ1 = c4964iQ1;
                                        c1755Qw1 = c1755Qw1;
                                    }
                                    final C4964iQ1 c4964iQ2 = c4964iQ1;
                                    final C1755Qw1 c1755Qw2 = c1755Qw1;
                                    bitmap2 = bitmap3;
                                    try {
                                        c9293yb0.c.post(new Runnable() { // from class: tb0
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                char c;
                                                int i2;
                                                C9293yb0 c9293yb1 = c9293yb0;
                                                C1755Qw1 c1755Qw3 = c1755Qw2;
                                                C4964iQ1 c4964iQ3 = c4964iQ2;
                                                List<P90> list = arrayListB;
                                                int i3 = width2;
                                                int i4 = height2;
                                                boolean z = zB;
                                                C5766lQ1 c5766lQ2 = c5766lQ1;
                                                if (c9293yb1.p) {
                                                    return;
                                                }
                                                C7150qb0 c7150qb0 = c9293yb1.f;
                                                if (c7150qb0 != null) {
                                                    c7150qb0.setProgress(c1755Qw3 != null ? c4964iQ3.O : AbstractC9316yf3.e(c9293yb1.q.g() / 3, 1.0f));
                                                }
                                                C7150qb0 c7150qb1 = c9293yb1.f;
                                                if (c7150qb1 != null) {
                                                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                                                    for (P90 p90 : list) {
                                                        N90 n90 = p90.a;
                                                        float f = n90.b;
                                                        float f2 = n90.c;
                                                        RectF rectF = new RectF(f, f2, n90.d + f, n90.e + f2);
                                                        float[] fArr = p90.a.f;
                                                        String strG = C9293yb0.g(p90);
                                                        int iOrdinal2 = p90.b.a.ordinal();
                                                        if (iOrdinal2 == 0) {
                                                            c = 3;
                                                            i2 = -13315175;
                                                        } else if (iOrdinal2 == 1) {
                                                            c = 3;
                                                            i2 = -278748;
                                                        } else if (iOrdinal2 != 2) {
                                                            c = 3;
                                                            if (iOrdinal2 != 3) {
                                                                throw new C6288nN();
                                                            }
                                                            i2 = -7035976;
                                                        } else {
                                                            c = 3;
                                                            i2 = -495247;
                                                        }
                                                        arrayList.add(new C6882pb0(rectF, fArr, strG, i2, p90.b.a == EnumC2866ab0.O));
                                                    }
                                                    c7150qb1.O = arrayList;
                                                    if (i3 < 1) {
                                                        i3 = 1;
                                                    }
                                                    c7150qb1.Q = i3;
                                                    if (i4 < 1) {
                                                        i4 = 1;
                                                    }
                                                    c7150qb1.R = i4;
                                                    c7150qb1.S = z;
                                                    c7150qb1.invalidate();
                                                }
                                                TextView textView = c9293yb1.g;
                                                if (textView == null) {
                                                    return;
                                                }
                                                String str2 = (String) c5766lQ2.O;
                                                if (str2 == null) {
                                                    str2 = list.isEmpty() ? "Looking…" : "Scanning…";
                                                }
                                                textView.setText(str2);
                                            }
                                        });
                                        bitmap2.recycle();
                                    } catch (Throwable th4) {
                                        th = th4;
                                        bitmap2.recycle();
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    bitmap2 = bitmap;
                                }
                            }
                            break;
                        }
                        d52.close();
                        return;
                    }
                } catch (Throwable th6) {
                    try {
                        File file = AbstractC3806e6.a;
                        String simpleName = th6.getClass().getSimpleName();
                        String message = th6.getMessage();
                        AbstractC3806e6.c("FACE overlay frame failed " + simpleName + ": " + (message != null ? AbstractC5868ln2.p0(100, message) : null));
                    } finally {
                        d52.close();
                    }
                    break;
                }
                return;
            default:
                ((InterfaceC5098iw0) this.P).c(d52);
                return;
        }
    }

    @Override // defpackage.InterfaceC1550Ox0
    public void d(InterfaceC1654Px0 interfaceC1654Px0) {
        switch (this.O) {
            case 9:
                C8890x5 c8890x5 = (C8890x5) this.P;
                c8890x5.getClass();
                try {
                    InterfaceC1446Nx0 interfaceC1446Nx0H = interfaceC1654Px0.h();
                    if (interfaceC1446Nx0H != null) {
                        c8890x5.B(interfaceC1446Nx0H);
                    } else {
                        c8890x5.G(new C0195Bw0(2, "Failed to acquire latest image", null));
                    }
                    return;
                } catch (IllegalStateException e) {
                    c8890x5.G(new C0195Bw0(2, "Failed to acquire latest image", e));
                    return;
                }
            default:
                C2415Xf1 c2415Xf1 = (C2415Xf1) this.P;
                synchronized (c2415Xf1.O) {
                    c2415Xf1.Q++;
                    break;
                }
                c2415Xf1.g(interfaceC1654Px0);
                return;
        }
    }

    public AbstractC3543d63 e(long j, String str, String str2) {
        Object objPrevious;
        AbstractC3543d63 k40;
        C3937eb1 c3937eb1 = (C3937eb1) this.P;
        C5671l40 c5671l40 = c3937eb1.r1;
        long j2 = C4133fJ2.b.get();
        long j3 = c3937eb1.m0;
        synchronized (c5671l40) {
            AbstractC8159uM.w(c5671l40.c, new C3252c20(j, c5671l40, 1), true);
            if (str.length() == 0 || str2.length() == 0) {
                k40 = I40.c;
            } else {
                C8791wi c8791wi = c5671l40.c;
                ListIterator listIterator = c8791wi.listIterator(c8791wi.d());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    H40 h40 = (H40) objPrevious;
                    if (AbstractC2894ag3.b(h40.a, str) && AbstractC2894ag3.b(h40.b, str2)) {
                        break;
                    }
                }
                H40 h41 = (H40) objPrevious;
                if (h41 == null) {
                    k40 = I40.c;
                } else {
                    long j4 = j2 - h41.d;
                    long j5 = h41.g;
                    if (j5 >= 0) {
                        if (j2 <= j5) {
                            k40 = new J40(h41.f, h41.c, j4);
                        } else {
                            k40 = new K40("told_then_new_words");
                        }
                    } else if (j4 <= 0) {
                        k40 = new J40(h41.f, h41.c, j4);
                    } else if (j4 == 1 && j3 == h41.e) {
                        k40 = new J40(h41.f, h41.c, j4);
                    } else {
                        k40 = j4 == 1 ? new K40("new_words_after_her_reply") : new K40("new_words");
                    }
                }
            }
        }
        return k40;
    }

    public void f() {
        InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.P;
        synchronized (AbstractC0757Hg2.b) {
            try {
                List list = AbstractC0757Hg2.g;
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                boolean z = false;
                for (Object obj : list) {
                    boolean z2 = true;
                    if (!z && AbstractC2894ag3.b(obj, interfaceC0555Fi0)) {
                        z = true;
                        z2 = false;
                    }
                    if (z2) {
                        arrayList.add(obj);
                    }
                }
                AbstractC0757Hg2.g = arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object g(CameraCharacteristics.Key key) {
        return ((C9124xy) this.P).a(key);
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        return this.P;
    }

    public void i(int i, byte[] bArr) {
        ((ByteBuffer) this.P).put(bArr, 0, i);
    }

    @Override // defpackage.InterfaceC4442gU
    public Object k(C8795wi3 c8795wi3) throws IOException {
        Object obj;
        ((C4561gv1) this.P).getClass();
        synchronized (c8795wi3.a) {
            Je3.j("Task is not yet complete", c8795wi3.c);
            if (c8795wi3.d) {
                throw new CancellationException("Task is already canceled.");
            }
            if (IOException.class.isInstance(c8795wi3.f)) {
                throw ((Throwable) IOException.class.cast(c8795wi3.f));
            }
            Exception exc = c8795wi3.f;
            if (exc != null) {
                throw new C5258jX1(exc);
            }
            obj = c8795wi3.e;
        }
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null || (string = bundle.getString("unregistered")) != null) {
            return string;
        }
        String string2 = bundle.getString("error");
        if ("RST".equals(string2)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string2 != null) {
            throw new IOException(string2);
        }
        bundle.toString();
        new Throwable();
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    @Override // defpackage.InterfaceC1108Kq1
    public void m(C8795wi3 c8795wi3) throws Exception {
        ((InterfaceC1446Nx0) this.P).close();
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        switch (this.O) {
            case 1:
                C0142Bj c0142Bj = (C0142Bj) this.P;
                c0142Bj.a.execute(new M7(6, c0142Bj, c3229bx));
                return "AudioSource-release";
            case 3:
                C8316ux c8316ux = (C8316ux) this.P;
                c8316ux.getClass();
                c8316ux.P.execute(new M7(10, c8316ux, c3229bx));
                return "updateSessionConfigAsync";
            case 6:
                C1030Jx c1030Jx = (C1030Jx) this.P;
                C8777wf0 c8777wf0 = c1030Jx.a.U;
                if (c8777wf0.b) {
                    C6236nA c6236nA = new C6236nA();
                    c6236nA.c = c8777wf0.c;
                    c6236nA.f = true;
                    C2911ak1 c2911ak1G = C2911ak1.g();
                    c2911ak1G.p(C3500cy.N(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 1);
                    c6236nA.c(new C3500cy(C7239qv1.e(c2911ak1G), 14));
                    c6236nA.b(new C1653Px(c3229bx, 2));
                    c8777wf0.a.p(Collections.singletonList(c6236nA.d()));
                } else {
                    c3229bx.c(new C0098Ay("Camera is not active."));
                }
                c1030Jx.b.b = true;
                return "AePreCapture";
            case 8:
                ((C1965Sx) this.P).a = c3229bx;
                return "waitFor3AResult";
            case TYPE_UINT32_VALUE:
                ExecutorC3510d00 executorC3510d00B = AbstractC3162bg3.b();
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = (InterfaceFutureC7364rO0) this.P;
                Z03.i(false, interfaceFutureC7364rO0, c3229bx, executorC3510d00B);
                return "nonCancellationPropagating[" + interfaceFutureC7364rO0 + "]";
            default:
                RA0 ra0 = (RA0) this.P;
                ra0.getClass();
                AbstractC3162bg3.g().execute(new RunnableC6485o60(17, ra0, c3229bx));
                return ra0 + " [fetch@" + SystemClock.uptimeMillis() + "]";
        }
    }

    @Override // defpackage.InterfaceC6330nX1
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        C6866pX1 c6866pX1 = (C6866pX1) this.P;
        c6866pX1.getClass();
        while (cursor.moveToNext()) {
            c6866pX1.w(cursor.getInt(0), EnumC4699hR0.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }
}
