package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.media.MediaCodec;
import android.media.MediaPlayer;
import android.net.Uri;
import android.provider.ContactsContract;
import android.util.ArrayMap;
import android.util.Size;
import android.view.Surface;
import com.getmaya.android.core.engine.turn.TurnNative;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3524d3 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ RunnableC3524d3(InterfaceC4075f60 interfaceC4075f60, int i, String str, Throwable th) {
        this.O = 9;
        this.P = interfaceC4075f60;
        this.R = str;
        this.Q = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object nu1;
        Object nu2;
        Object nu3;
        Object obj = null;
        c3718dl1 = null;
        C3718dl1 c3718dl1 = null;
        boolean zBooleanValue = true;
        boolean z = true;
        switch (this.O) {
            case 0:
                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.P;
                List list = (List) this.Q;
                String str = (String) this.R;
                try {
                    C3791e3 c3791e3 = C4059f3.b;
                    if (c3791e3 != null) {
                        long jNanoTime = System.nanoTime();
                        try {
                            nu1 = ((C6956pr2) c3791e3.c).f(str, list);
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (!(nu1 instanceof NU1)) {
                            obj = nu1;
                        }
                        long[] jArr = (long[]) obj;
                        if (jArr != null) {
                            float fNativeScore = TurnNative.nativeScore(c3791e3.a, jArr);
                            if (fNativeScore >= 0.0f) {
                                interfaceC0555Fi0.j(Float.valueOf(fNativeScore), Long.valueOf((System.nanoTime() - jNanoTime) / 1000000));
                            }
                            break;
                        }
                        break;
                    }
                    C4059f3.d.decrementAndGet();
                    return;
                } catch (Throwable th2) {
                    C4059f3.d.decrementAndGet();
                    throw th2;
                }
            case 1:
                C0142Bj c0142Bj = (C0142Bj) this.P;
                int iC = AbstractC0094Ax.C(c0142Bj.g);
                if (iC == 0) {
                    c0142Bj.j = (Executor) this.Q;
                    c0142Bj.k = (C7131qW2) this.R;
                    return;
                } else {
                    if (iC == 1 || iC == 2) {
                        throw new AssertionError("The audio recording callback must be registered before the audio source is started.");
                    }
                    return;
                }
            case 2:
                if (AbstractC6961pt.b.remove((String) this.R) != null) {
                    AbstractC6961pt.b((Context) this.P, (C6693ot) this.Q, false);
                    return;
                }
                return;
            case 3:
                ((C1429Nt) this.P).g.g((C6666om0) this.Q, (ExecutorC3804e52) ((Executor) this.R));
                return;
            case 4:
                C7512rx c7512rx = ((C8316ux) this.P).k0;
                HashSet hashSet = (HashSet) c7512rx.b;
                AbstractC4839hy abstractC4839hy = (AbstractC4839hy) this.R;
                hashSet.add(abstractC4839hy);
                ((ArrayMap) c7512rx.c).put(abstractC4839hy, (Executor) this.Q);
                return;
            case 5:
                AbstractC7699se.a(((C7516ry) this.P).a, (CameraCaptureSession) this.Q, (Surface) this.R);
                return;
            case 6:
                if (((KX) this.P).j) {
                    ((Runnable) this.Q).run();
                    return;
                } else {
                    ((Runnable) this.R).run();
                    return;
                }
            case 7:
                ((Executor) this.P).execute(new UX((C4419gO0) ((InterfaceFutureC7364rO0) this.Q), (C3229bx) this.R));
                return;
            case 8:
                C7551s50 c7551s50 = (C7551s50) this.P;
                AbstractC7291r63 abstractC7291r63 = (AbstractC7291r63) this.Q;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.R;
                c7551s50.getClass();
                try {
                    C0027Ag0 c0027Ag0B = N03.b(c7551s50.O);
                    if (c0027Ag0B == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C9586zg0 c9586zg0 = (C9586zg0) c0027Ag0B.a;
                    synchronized (c9586zg0.R) {
                        c9586zg0.T = threadPoolExecutor;
                        break;
                    }
                    c0027Ag0B.a.a(new C7283r50(abstractC7291r63, threadPoolExecutor));
                    return;
                } catch (Throwable th3) {
                    abstractC7291r63.b(th3);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 9:
                ((InterfaceC4075f60) this.P).d(new W50((String) this.R, (Throwable) this.Q));
                return;
            case 10:
                C8360v60 c8360v60 = (C8360v60) this.P;
                if (c8360v60.C != 8) {
                    ((List) this.Q).isEmpty();
                    boolean z2 = c8360v60.f instanceof C8092u60;
                    MediaCodec mediaCodec = c8360v60.e;
                    if (!z2 || c8360v60.z) {
                        mediaCodec.stop();
                    } else {
                        mediaCodec.flush();
                        c8360v60.y = true;
                    }
                }
                Runnable runnable = (Runnable) this.R;
                if (runnable != null) {
                    runnable.run();
                }
                int i = c8360v60.C;
                if (i == 7) {
                    c8360v60.f();
                    return;
                }
                if (!c8360v60.y) {
                    c8360v60.h();
                }
                c8360v60.i(1);
                if (i == 5 || i == 6) {
                    c8360v60.k();
                    if (i == 6) {
                        c8360v60.e();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                C7288r60 c7288r60 = (C7288r60) this.P;
                LinkedHashMap linkedHashMap = c7288r60.O;
                InterfaceC0064Ap1 interfaceC0064Ap1 = (InterfaceC0064Ap1) this.Q;
                interfaceC0064Ap1.getClass();
                Executor executor = (Executor) this.R;
                executor.getClass();
                linkedHashMap.put(interfaceC0064Ap1, executor);
                executor.execute(new RunnableC6485o60(z ? 1 : 0, interfaceC0064Ap1, c7288r60.P));
                return;
            case 12:
                Executor executor2 = (Executor) this.Q;
                InterfaceC4075f60 interfaceC4075f60 = (InterfaceC4075f60) this.R;
                if (((C7824t60) this.P).j.C == 8) {
                    return;
                }
                try {
                    Objects.requireNonNull(interfaceC4075f60);
                    executor2.execute(new RunnableC7556s60(interfaceC4075f60, 1));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            case TYPE_UINT32_VALUE:
                Intent intent = (Intent) this.Q;
                C2272Vv2 c2272Vv2 = (C2272Vv2) this.R;
                V60 v60 = (V60) this.P;
                v60.getClass();
                try {
                    v60.b(intent);
                    return;
                } finally {
                    c2272Vv2.b(null);
                }
            case TYPE_ENUM_VALUE:
                Context context = (Context) this.P;
                PV2 pv2 = (PV2) this.Q;
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.R;
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C5075iq0.d = false;
                    C3718dl1 c3718dl2 = C5075iq0.a;
                    if (!C5075iq0.e && AbstractC4986iW.d(context, "android.permission.READ_CONTACTS") == 0) {
                        try {
                            ContentResolver contentResolver = context.getContentResolver();
                            Uri uri = ContactsContract.Contacts.CONTENT_URI;
                            C3718dl1 c3718dl3 = C5075iq0.a;
                            contentResolver.registerContentObserver(uri, true, new C4808hq0(null));
                            C5075iq0.e = true;
                            break;
                        } catch (Throwable unused2) {
                        }
                    }
                    try {
                        nu2 = C5075iq0.a(context);
                    } catch (Throwable th4) {
                        nu2 = new NU1(th4);
                    }
                    Q50 q50 = Q50.O;
                    boolean z3 = nu2 instanceof NU1;
                    Object obj2 = nu2;
                    if (z3) {
                        obj2 = q50;
                    }
                    List list2 = (List) obj2;
                    List list3 = q50;
                    if (!list2.isEmpty()) {
                        try {
                            nu3 = (List) AbstractC5030if3.g(O50.O, new C4540gq0(context, null));
                        } catch (Throwable th5) {
                            nu3 = new NU1(th5);
                        }
                        list3 = (List) (nu3 instanceof NU1 ? q50 : nu3);
                    }
                    E40 e40B = AbstractC0152Bl1.b(list3, list2, new C2650Zm0(pv2, 3));
                    if (e40B != null) {
                        C3718dl1 c3718dl1L = C0715Gw0.l((LinkedHashSet) ((Set) e40B.f));
                        if (c3718dl1L.d > 0) {
                            c3718dl1 = c3718dl1L;
                        }
                    }
                    C5075iq0.a = c3718dl1;
                    C5075iq0.c = pv2;
                    C5075iq0.b = System.currentTimeMillis();
                    interfaceC0139Bi0.k(e40B == null ? "STT names none contacts=" + (!list2.isEmpty()) + " ms=" + (C5075iq0.b - jCurrentTimeMillis) : "STT names phrases=" + e40B.b + " words=" + e40B.c + " spellings=" + ((Set) e40B.f).size() + " common=" + e40B.d + " people=" + e40B.e + " contacts=true ms=" + (C5075iq0.b - jCurrentTimeMillis));
                    break;
                } catch (Throwable th6) {
                    try {
                        interfaceC0139Bi0.k("STT names failed: ".concat(th6.getClass().getSimpleName()));
                    } finally {
                        C5075iq0.f.set(false);
                    }
                    break;
                }
                return;
            case TYPE_SFIXED32_VALUE:
                ((C9653zw0) this.P).I((Executor) this.Q, (AbstractC3424cf3) this.R);
                return;
            case 16:
                CountDownLatch countDownLatch = (CountDownLatch) this.P;
                Context context2 = (Context) this.Q;
                String str2 = (String) this.R;
                synchronized (C8648wA0.i) {
                    C0432Ed1 c0432Ed1 = C8648wA0.a;
                    try {
                        C8648wA0.d(System.currentTimeMillis(), context2, str2, true);
                        break;
                    } catch (Throwable unused3) {
                    }
                }
                countDownLatch.countDown();
                return;
            case TYPE_SINT32_VALUE:
                C1807Rj1 c1807Rj1 = (C1807Rj1) ((RA0) this.P).P;
                LO0 lo0 = (LO0) this.Q;
                if (lo0 != null) {
                    c1807Rj1.g(lo0);
                }
                c1807Rj1.d((LO0) this.R);
                return;
            case TYPE_SINT64_VALUE:
                C8693wL1 c8693wL1 = (C8693wL1) this.P;
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = (InterfaceFutureC7364rO0) this.Q;
                FW2 fw2 = (FW2) this.R;
                c8693wL1.getClass();
                try {
                    zBooleanValue = ((Boolean) interfaceFutureC7364rO0.get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused4) {
                }
                synchronized (c8693wL1.k) {
                    try {
                        C3382cW2 c3382cW2D = Mg3.d(fw2.Q);
                        String str3 = c3382cW2D.a;
                        if (c8693wL1.c(str3) == fw2) {
                            c8693wL1.b(str3);
                        }
                        Ki3.w().getClass();
                        Iterator it = c8693wL1.j.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC4085f80) it.next()).d(c3382cW2D, zBooleanValue);
                        }
                    } catch (Throwable th7) {
                        throw th7;
                    }
                    break;
                }
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((C2231Vl1) this.P).h((C8555vp2) this.Q, (Map.Entry) this.R);
                return;
            case 20:
                SurfaceHolderCallbackC1416Np2 surfaceHolderCallbackC1416Np2 = ((C1520Op2) this.P).f;
                C1105Kp2 c1105Kp2 = surfaceHolderCallbackC1416Np2.P;
                if (c1105Kp2 != null) {
                    Objects.toString(c1105Kp2);
                    surfaceHolderCallbackC1416Np2.P.d();
                }
                boolean z4 = surfaceHolderCallbackC1416Np2.U;
                C1105Kp2 c1105Kp3 = (C1105Kp2) this.Q;
                if (z4) {
                    surfaceHolderCallbackC1416Np2.U = false;
                    c1105Kp3.d();
                    c1105Kp3.i.b(null);
                    return;
                }
                surfaceHolderCallbackC1416Np2.P = c1105Kp3;
                surfaceHolderCallbackC1416Np2.R = (C8379vA) this.R;
                Size size = c1105Kp3.b;
                surfaceHolderCallbackC1416Np2.O = size;
                surfaceHolderCallbackC1416Np2.T = false;
                if (surfaceHolderCallbackC1416Np2.a()) {
                    return;
                }
                surfaceHolderCallbackC1416Np2.V.e.getHolder().setFixedSize(size.getWidth(), size.getHeight());
                return;
            case 21:
                MediaPlayer mediaPlayer = (MediaPlayer) this.P;
                if (mediaPlayer != null) {
                    TK2 tk2 = (TK2) this.Q;
                    if (tk2.c == mediaPlayer) {
                        ((UK2) this.R).e(tk2);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                UK2 uk2 = (UK2) this.P;
                if (uk2.h0) {
                    return;
                }
                TK2 tk3 = (TK2) this.Q;
                Surface surface = tk3.d;
                if (surface != null) {
                    surface.release();
                }
                Surface surface2 = new Surface((SurfaceTexture) this.R);
                tk3.d = surface2;
                MediaPlayer mediaPlayer2 = tk3.c;
                if (mediaPlayer2 != null) {
                    try {
                        mediaPlayer2.setSurface(surface2);
                        if (tk3 == uk2.V && !mediaPlayer2.isPlaying()) {
                            mediaPlayer2.start();
                        }
                        break;
                    } catch (Throwable unused5) {
                    }
                }
                uk2.a();
                return;
            default:
                Re3.f("Surface update cancellation should only occur on main thread.", AbstractC3672db3.g());
                ((AtomicBoolean) this.P).set(true);
                C5946m52 c5946m52 = (C5946m52) this.Q;
                ArrayList arrayList = c5946m52.b.e;
                AbstractC4839hy abstractC4839hy2 = (AbstractC4839hy) this.R;
                arrayList.remove(abstractC4839hy2);
                c5946m52.f.remove(abstractC4839hy2);
                return;
        }
    }

    public /* synthetic */ RunnableC3524d3(Object obj, Object obj2, Object obj3, int i) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }

    public /* synthetic */ RunnableC3524d3(String str, Context context, C6693ot c6693ot) {
        this.O = 2;
        this.R = str;
        this.P = context;
        this.Q = c6693ot;
    }
}
