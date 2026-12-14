package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Process;
import android.os.StrictMode;
import android.os.SystemClock;
import android.util.ArrayMap;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.getmaya.android.ui.facelock.FaceLockActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M7 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ M7(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object nu1;
        Object nu2;
        C2485Xx c2485Xx;
        boolean z;
        int i = 2;
        int i2 = 1;
        switch (this.O) {
            case 0:
                ((AtomicBoolean) this.P).set(true);
                ((C4420gO1) this.Q).d();
                return;
            case 1:
                C1249Ma.a((ViewOnAttachStateChangeListenerC1457Oa) this.P, (LongSparseArray) this.Q);
                return;
            case 2:
                C7416rb c7416rb = (C7416rb) this.P;
                c7416rb.getClass();
                ((InterfaceC1550Ox0) this.Q).d(c7416rb);
                return;
            case 3:
                Context context = (Context) this.P;
                String str = (String) this.Q;
                Set set = AbstractC0731Ha0.a;
                String packageName = context.getPackageName();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - AbstractC0546Fg.f > 600000) {
                    AbstractC0546Fg.e = F73.d(context);
                    AbstractC0546Fg.f = jElapsedRealtime;
                }
                if (AbstractC0731Ha0.a(str, packageName, AbstractC0546Fg.e)) {
                    return;
                }
                try {
                    PackageManager packageManager = context.getPackageManager();
                    nu1 = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)).toString();
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = str;
                }
                String str2 = (String) nu1;
                AbstractC3806e6.c("FACELOCK app lock shown");
                try {
                    context.startActivity(new Intent(context, (Class<?>) FaceLockActivity.class).addFlags(276889600).putExtra("pkg", str).putExtra("label", str2));
                    nu2 = UG2.a;
                    break;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                Throwable thA = OU1.a(nu2);
                if (thA != null) {
                    File file = AbstractC3806e6.a;
                    AbstractC1258Mc0.m("FACELOCK app lock launch failed ", thA);
                    return;
                }
                return;
            case 4:
                C7131qW2 c7131qW2 = (C7131qW2) this.P;
                c7131qW2.getClass();
                Throwable th3 = (Throwable) this.Q;
                if (th3 instanceof C0246Cj) {
                    ((InterfaceC7379rS) c7131qW2.P).a(th3);
                    return;
                }
                return;
            case 5:
                C0142Bj c0142Bj = (C0142Bj) this.P;
                int iC = AbstractC0094Ax.C(c0142Bj.g);
                if (iC != 0 && iC != 1) {
                    if (iC == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                C7288r60 c7288r60 = c0142Bj.l;
                C7288r60 c7288r61 = (C7288r60) this.Q;
                if (c7288r60 != c7288r61) {
                    c0142Bj.b(c7288r61);
                    return;
                }
                return;
            case 6:
                C3229bx c3229bx = (C3229bx) this.Q;
                C0142Bj c0142Bj2 = (C0142Bj) this.P;
                c0142Bj2.getClass();
                C1429Nt c1429Nt = c0142Bj2.d;
                try {
                    int iC2 = AbstractC0094Ax.C(c0142Bj2.g);
                    if (iC2 == 0 || iC2 == 1) {
                        c0142Bj2.b(null);
                        c0142Bj2.e.e();
                        c1429Nt.e();
                        if (c0142Bj2.i) {
                            c0142Bj2.i = false;
                            c1429Nt.f();
                        }
                        c0142Bj2.g = 3;
                    }
                    c3229bx.b(null);
                    return;
                } catch (Throwable th4) {
                    c3229bx.c(th4);
                    return;
                }
            case 7:
                ((VO1) ((C7131qW2) this.Q).Q).X = ((C0142Bj) this.P).t;
                return;
            case 8:
                C7504rv c7504rv = (C7504rv) this.P;
                EnumC4827hv enumC4827hv = (EnumC4827hv) this.Q;
                if (c7504rv.h) {
                    return;
                }
                c7504rv.h = true;
                enumC4827hv.toString();
                c7504rv.h();
                InterfaceC0139Bi0 interfaceC0139Bi0 = c7504rv.k;
                if (interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k(enumC4827hv);
                }
                c7504rv.k = null;
                return;
            case 9:
                C7512rx c7512rx = ((C8316ux) this.P).k0;
                HashSet hashSet = (HashSet) c7512rx.b;
                AbstractC4839hy abstractC4839hy = (AbstractC4839hy) this.Q;
                hashSet.remove(abstractC4839hy);
                ((ArrayMap) c7512rx.c).remove(abstractC4839hy);
                return;
            case 10:
                C8316ux c8316ux = (C8316ux) this.P;
                Z03.i(true, Kf3.i(new C6977px(c8316ux, c8316ux.q())), (C3229bx) this.Q, AbstractC3162bg3.b());
                return;
            case 11:
                ((AbstractC4839hy) this.P).b((InterfaceC5909ly) this.Q);
                return;
            case 12:
                ((AbstractC4839hy) this.P).c((Ki3) this.Q);
                return;
            case TYPE_UINT32_VALUE:
                C7780sx c7780sx = (C7780sx) this.P;
                c7780sx.getClass();
                HashSet hashSet2 = new HashSet();
                HashSet<InterfaceC8048tx> hashSet3 = (HashSet) c7780sx.b;
                for (InterfaceC8048tx interfaceC8048tx : hashSet3) {
                    if (interfaceC8048tx.i((TotalCaptureResult) this.Q)) {
                        hashSet2.add(interfaceC8048tx);
                    }
                }
                if (hashSet2.isEmpty()) {
                    return;
                }
                hashSet3.removeAll(hashSet2);
                return;
            case TYPE_ENUM_VALUE:
                C0406Dx c0406Dx = (C0406Dx) this.P;
                C8890x5 c8890x5 = c0406Dx.e0;
                C3229bx c3229bx2 = (C3229bx) this.Q;
                if (c8890x5 == null) {
                    c3229bx2.b(Boolean.FALSE);
                    return;
                } else {
                    c3229bx2.b(Boolean.valueOf(c0406Dx.O.e(C0406Dx.t(c8890x5))));
                    return;
                }
            case TYPE_SFIXED32_VALUE:
                ((Surface) this.P).release();
                ((SurfaceTexture) this.Q).release();
                return;
            case 16:
                C0406Dx c0406Dx2 = (C0406Dx) this.P;
                c0406Dx2.getClass();
                c0406Dx2.toString();
                LinkedHashMap linkedHashMap = c0406Dx2.O.a;
                String str3 = (String) this.Q;
                if (linkedHashMap.containsKey(str3)) {
                    OI2 oi2 = (OI2) linkedHashMap.get(str3);
                    oi2.d = false;
                    if (!oi2.c) {
                        linkedHashMap.remove(str3);
                    }
                }
                c0406Dx2.I();
                return;
            case TYPE_SINT32_VALUE:
                int i3 = AbstractActivityC9503zN.h0;
                AbstractActivityC9503zN abstractActivityC9503zN = (AbstractActivityC9503zN) this.P;
                abstractActivityC9503zN.getClass();
                abstractActivityC9503zN.O.a(new C1625Pq(i2, (C0068Aq1) this.Q, abstractActivityC9503zN));
                return;
            case TYPE_SINT64_VALUE:
                C6703ov1 c6703ov1 = (C6703ov1) this.P;
                LM1 lm1 = (LM1) this.Q;
                if (c6703ov1.b != C6703ov1.d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (c6703ov1) {
                    c2485Xx = c6703ov1.a;
                    c6703ov1.a = null;
                    c6703ov1.b = lm1;
                    break;
                }
                c2485Xx.getClass();
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                EK0 ek0 = (EK0) this.P;
                LM1 lm2 = (LM1) this.Q;
                synchronized (ek0) {
                    try {
                        if (ek0.b == null) {
                            ek0.a.add(lm2);
                        } else {
                            ek0.b.add(lm2.get());
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return;
            case 20:
                InterfaceC0064Ap1 interfaceC0064Ap1 = (InterfaceC0064Ap1) this.Q;
                YR yr = (YR) this.P;
                yr.getClass();
                try {
                    interfaceC0064Ap1.b(yr.O.P);
                    return;
                } catch (InterruptedException | ExecutionException e) {
                    interfaceC0064Ap1.a(e);
                    return;
                }
            case 21:
                Iterator it = ((List) this.P).iterator();
                while (it.hasNext()) {
                    ((C3096bS) it.next()).a(((AbstractC4434gS) this.Q).e);
                }
                return;
            case 22:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.P;
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = (InterfaceFutureC7364rO0) this.Q;
                synchronized (constraintTrackingWorker.T) {
                    try {
                        if (constraintTrackingWorker.U) {
                            C52 c52 = constraintTrackingWorker.V;
                            int i4 = AbstractC4970iS.a;
                            c52.j(new C7900tO0());
                        } else {
                            constraintTrackingWorker.V.l(interfaceFutureC7364rO0);
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                return;
            case 23:
                YV yv = (YV) this.P;
                Process.setThreadPriority(yv.c);
                StrictMode.ThreadPolicy threadPolicy = yv.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.Q).run();
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                KX kx = (KX) this.P;
                C0377Dp2 c0377Dp2 = (C0377Dp2) this.Q;
                ScheduledExecutorServiceC8017tp0 scheduledExecutorServiceC8017tp0 = kx.c;
                C0206Bz c0206Bz = new C0206Bz(i, kx, c0377Dp2);
                synchronized (c0377Dp2.O) {
                    c0377Dp2.U = scheduledExecutorServiceC8017tp0;
                    c0377Dp2.T = c0206Bz;
                    z = c0377Dp2.V;
                    break;
                }
                if (z) {
                    c0377Dp2.c();
                }
                Surface surface = c0377Dp2.P;
                C1535Ot1 c1535Ot1 = kx.a;
                c1535Ot1.d(true);
                c1535Ot1.c();
                HashMap map = c1535Ot1.b;
                if (!map.containsKey(surface)) {
                    map.put(surface, C1535Ot1.t);
                }
                kx.h.put(c0377Dp2, surface);
                return;
            case 25:
                ((KX) this.P).k.add((C0566Fl) this.Q);
                return;
            case 26:
                final KX kx2 = (KX) this.P;
                kx2.i++;
                C1535Ot1 c1535Ot2 = kx2.a;
                c1535Ot2.d(true);
                c1535Ot2.c();
                final SurfaceTexture surfaceTexture = new SurfaceTexture(c1535Ot2.i);
                C1105Kp2 c1105Kp2 = (C1105Kp2) this.Q;
                surfaceTexture.setDefaultBufferSize(c1105Kp2.b.getWidth(), c1105Kp2.b.getHeight());
                final Surface surface2 = new Surface(surfaceTexture);
                c1105Kp2.b(surface2, kx2.c, new InterfaceC7379rS() { // from class: JX
                    @Override // defpackage.InterfaceC7379rS
                    public final void a(Object obj) {
                        KX kx3 = kx2;
                        kx3.getClass();
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface2.release();
                        kx3.i--;
                        kx3.a();
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(kx2, kx2.d);
                return;
            case 27:
                Callable callable = (Callable) this.P;
                LW1 lw1 = (LW1) this.Q;
                try {
                    ((ScheduledFutureC7403rY) lw1.P).i(callable.call());
                    return;
                } catch (Exception e2) {
                    ((ScheduledFutureC7403rY) lw1.P).j(e2);
                    return;
                }
            case 28:
                ((C8360v60) this.P).l.remove((C3229bx) this.Q);
                return;
            default:
                ((C8360v60) this.P).m.remove((JA0) this.Q);
                return;
        }
    }
}
