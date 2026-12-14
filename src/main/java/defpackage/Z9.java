package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.WindowManager;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z9 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public /* synthetic */ Z9() {
        this.O = 24;
        this.P = C1494Oj0.a;
    }

    private final void a() {
        C9586zg0 c9586zg0 = (C9586zg0) this.P;
        synchronized (c9586zg0.R) {
            try {
                if (c9586zg0.V == null) {
                    return;
                }
                try {
                    C2002Tg0 c2002Tg0D = c9586zg0.d();
                    int i = c2002Tg0D.e;
                    if (i == 2) {
                        synchronized (c9586zg0.R) {
                        }
                    }
                    if (i != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                    }
                    try {
                        int i2 = SD2.a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        C6536oI c6536oI = c9586zg0.Q;
                        Context context = c9586zg0.O;
                        c6536oI.getClass();
                        Typeface typefaceG = AbstractC3051bG2.a.g(context, new C2002Tg0[]{c2002Tg0D}, 0);
                        MappedByteBuffer mappedByteBufferF = AbstractC7693sc3.f(c9586zg0.O, c2002Tg0D.a);
                        if (mappedByteBufferF == null || typefaceG == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            C6956pr2 c6956pr2 = new C6956pr2(typefaceG, AbstractC5143j53.b(mappedByteBufferF));
                            Trace.endSection();
                            Trace.endSection();
                            synchronized (c9586zg0.R) {
                                try {
                                    AbstractC7291r63 abstractC7291r63 = c9586zg0.V;
                                    if (abstractC7291r63 != null) {
                                        abstractC7291r63.c(c6956pr2);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            c9586zg0.b();
                        } catch (Throwable th2) {
                            int i3 = SD2.a;
                            Trace.endSection();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        int i4 = SD2.a;
                        Trace.endSection();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    synchronized (c9586zg0.R) {
                        try {
                            AbstractC7291r63 abstractC7291r64 = c9586zg0.V;
                            if (abstractC7291r64 != null) {
                                abstractC7291r64.b(th4);
                            }
                            c9586zg0.b();
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        long[] jArr;
        int i;
        C1495Oj1 c1495Oj1;
        int[] iArr;
        int i2;
        C1495Oj1 c1495Oj2;
        int[] iArr2;
        int i3;
        char c = 7;
        switch (this.O) {
            case 0:
                C6608oa c6608oa = (C6608oa) this.P;
                c6608oa.h1 = false;
                MotionEvent motionEvent = c6608oa.b1;
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.".toString());
                }
                c6608oa.D(motionEvent);
                return;
            case 1:
                C0106Ba c0106Ba = (C0106Ba) this.P;
                Trace.beginSection("measureAndLayout");
                try {
                    c0106Ba.d.p(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        c0106Ba.i();
                        Trace.endSection();
                        c0106Ba.J = false;
                        return;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            case 2:
                ViewOnAttachStateChangeListenerC1457Oa viewOnAttachStateChangeListenerC1457Oa = (ViewOnAttachStateChangeListenerC1457Oa) this.P;
                if (viewOnAttachStateChangeListenerC1457Oa.c()) {
                    C6608oa c6608oa2 = viewOnAttachStateChangeListenerC1457Oa.O;
                    c6608oa2.p(true);
                    viewOnAttachStateChangeListenerC1457Oa.g(c6608oa2.getSemanticsOwner().a(), viewOnAttachStateChangeListenerC1457Oa.c0);
                    viewOnAttachStateChangeListenerC1457Oa.e(c6608oa2.getSemanticsOwner().a(), viewOnAttachStateChangeListenerC1457Oa.c0);
                    C1495Oj1 c1495Oj1B = viewOnAttachStateChangeListenerC1457Oa.b();
                    int[] iArr3 = c1495Oj1B.b;
                    long[] jArr2 = c1495Oj1B.a;
                    int length = jArr2.length - 2;
                    C1495Oj1 c1495Oj3 = viewOnAttachStateChangeListenerC1457Oa.b0;
                    int i4 = 8;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr2[i5];
                            if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8 - ((~(i5 - length)) >>> 31);
                                int i7 = 0;
                                while (i7 < i6) {
                                    if ((j & 255) < 128) {
                                        int i8 = iArr3[(i5 << 3) + i7];
                                        C6745p42 c6745p42 = (C6745p42) c1495Oj3.f(i8);
                                        C7013q42 c7013q42 = (C7013q42) c1495Oj1B.f(i8);
                                        C6477o42 c6477o42 = c7013q42 != null ? c7013q42.a : null;
                                        if (c6477o42 == null) {
                                            Cf3.e("no value for specified key");
                                            throw null;
                                        }
                                        int i9 = c6477o42.g;
                                        C5137j42 c5137j42 = c6477o42.d;
                                        if (c6745p42 == null) {
                                            Iterator it = c5137j42.iterator();
                                            while (it.hasNext()) {
                                                Iterator it2 = it;
                                                Object key = ((Map.Entry) it.next()).getKey();
                                                C1495Oj1 c1495Oj4 = c1495Oj1B;
                                                C8352v42 c8352v42 = C7548s42.u;
                                                if (AbstractC2894ag3.b(key, c8352v42)) {
                                                    Object obj = c5137j42.O.get(c8352v42);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    viewOnAttachStateChangeListenerC1457Oa.f(i9, String.valueOf(list != null ? (C0950Jd) AbstractC6552oM.K(list) : null));
                                                }
                                                c1495Oj1B = c1495Oj4;
                                                it = it2;
                                            }
                                            c1495Oj2 = c1495Oj1B;
                                        } else {
                                            c1495Oj2 = c1495Oj1B;
                                            Iterator it3 = c5137j42.iterator();
                                            while (it3.hasNext()) {
                                                it3 = it3;
                                                C8352v42 c8352v43 = (C8352v42) ((Map.Entry) it3.next()).getKey();
                                                iArr3 = iArr3;
                                                C8352v42 c8352v44 = C7548s42.u;
                                                if (AbstractC2894ag3.b(c8352v43, c8352v44)) {
                                                    List list2 = (List) Mh3.c(c6745p42.a, c8352v44);
                                                    C0950Jd c0950Jd = list2 != null ? (C0950Jd) AbstractC6552oM.K(list2) : null;
                                                    Object obj2 = c5137j42.O.get(c8352v44);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list3 = (List) obj2;
                                                    C0950Jd c0950Jd2 = list3 != null ? (C0950Jd) AbstractC6552oM.K(list3) : null;
                                                    if (!AbstractC2894ag3.b(c0950Jd, c0950Jd2)) {
                                                        viewOnAttachStateChangeListenerC1457Oa.f(i9, String.valueOf(c0950Jd2));
                                                    }
                                                    c6745p42 = c6745p42;
                                                }
                                            }
                                        }
                                        iArr2 = iArr3;
                                        i3 = 8;
                                    } else {
                                        c1495Oj2 = c1495Oj1B;
                                        iArr2 = iArr3;
                                        i3 = i4;
                                    }
                                    j >>= i3;
                                    i7++;
                                    i4 = i3;
                                    c1495Oj1B = c1495Oj2;
                                    iArr3 = iArr2;
                                }
                                int i10 = i4;
                                c1495Oj1 = c1495Oj1B;
                                iArr = iArr3;
                                i2 = 1;
                                if (i6 == i10) {
                                }
                            } else {
                                c1495Oj1 = c1495Oj1B;
                                iArr = iArr3;
                                i2 = 1;
                            }
                            if (i5 != length) {
                                i5 += i2;
                                c1495Oj1B = c1495Oj1;
                                iArr3 = iArr;
                                c = 7;
                                i4 = 8;
                            }
                        }
                    }
                    c1495Oj3.a();
                    C1495Oj1 c1495Oj1B2 = viewOnAttachStateChangeListenerC1457Oa.b();
                    int[] iArr4 = c1495Oj1B2.b;
                    Object[] objArr = c1495Oj1B2.c;
                    long[] jArr3 = c1495Oj1B2.a;
                    int length2 = jArr3.length - 2;
                    if (length2 >= 0) {
                        int i11 = 0;
                        while (true) {
                            long j2 = jArr3[i11];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                int i13 = 0;
                                while (i13 < i12) {
                                    if ((j2 & 255) < 128) {
                                        int i14 = (i11 << 3) + i13;
                                        c1495Oj3.i(iArr4[i14], new C6745p42(((C7013q42) objArr[i14]).a, viewOnAttachStateChangeListenerC1457Oa.b()));
                                    }
                                    j2 >>= 8;
                                    i13++;
                                    jArr3 = jArr3;
                                }
                                jArr = jArr3;
                                i = 1;
                                if (i12 == 8) {
                                }
                            } else {
                                jArr = jArr3;
                                i = 1;
                            }
                            if (i11 != length2) {
                                i11 += i;
                                jArr3 = jArr;
                            }
                        }
                    }
                    viewOnAttachStateChangeListenerC1457Oa.c0 = new C6745p42(c6608oa2.getSemanticsOwner().a(), viewOnAttachStateChangeListenerC1457Oa.b());
                    viewOnAttachStateChangeListenerC1457Oa.d0 = false;
                    return;
                }
                return;
            case 3:
                C0142Bj c0142Bj = (C0142Bj) this.P;
                if (AbstractC0094Ax.C(c0142Bj.g) != 1) {
                    return;
                }
                c0142Bj.g = 1;
                c0142Bj.d();
                return;
            case 4:
                ((C7131qW2) this.P).getClass();
                return;
            case 5:
                ((AbstractC4839hy) this.P).a();
                return;
            case 6:
                ((InterfaceC6214n52) this.P).a();
                return;
            case 7:
                RunnableC0198Bx runnableC0198Bx = (RunnableC0198Bx) this.P;
                if (runnableC0198Bx.P) {
                    return;
                }
                Re3.f(null, ((C0302Cx) runnableC0198Bx.R).f.n0 == 7);
                if (((C0302Cx) runnableC0198Bx.R).c()) {
                    ((C0302Cx) runnableC0198Bx.R).f.G(true);
                    return;
                } else {
                    ((C0302Cx) runnableC0198Bx.R).f.H(true);
                    return;
                }
            case 8:
                ((InterfaceC1861Rx) this.P).c();
                return;
            case 9:
                AbstractC8503ve.a(((C5645kz) this.P).b);
                return;
            case 10:
                C9656zx c9656zx = (C9656zx) ((InterfaceC8056tz) this.P);
                if (c9656zx.c.n0 == 2) {
                    c9656zx.c.H(false);
                    return;
                }
                return;
            case 11:
                C6666om0 c6666om0 = (C6666om0) this.P;
                if (((C0406Dx) c6666om0.P).n0 == 4) {
                    ((C0406Dx) c6666om0.P).y();
                    return;
                }
                return;
            case 12:
                for (C2668Zq2 c2668Zq2 : (LinkedHashSet) this.P) {
                    c2668Zq2.getClass();
                    c2668Zq2.c(c2668Zq2);
                }
                return;
            case TYPE_UINT32_VALUE:
                ViewTreeObserverOnDrawListenerC8699wN viewTreeObserverOnDrawListenerC8699wN = (ViewTreeObserverOnDrawListenerC8699wN) this.P;
                Runnable runnable = viewTreeObserverOnDrawListenerC8699wN.P;
                if (runnable != null) {
                    runnable.run();
                    viewTreeObserverOnDrawListenerC8699wN.P = null;
                    return;
                }
                return;
            case TYPE_ENUM_VALUE:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!AbstractC2894ag3.b(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e2) {
                    if (!AbstractC2894ag3.b(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
            case TYPE_SFIXED32_VALUE:
                CN.c((CN) this.P);
                return;
            case 16:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.P;
                if (constraintTrackingWorker.V.O instanceof Q) {
                    return;
                }
                Object obj3 = constraintTrackingWorker.P.b.a.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                String str = obj3 instanceof String ? (String) obj3 : null;
                Ki3.w();
                if (str == null || str.length() == 0) {
                    int i15 = AbstractC4970iS.a;
                    constraintTrackingWorker.V.j(new C7632sO0());
                    return;
                }
                EW2 ew2 = constraintTrackingWorker.P.e;
                Context context = constraintTrackingWorker.O;
                WorkerParameters workerParameters = constraintTrackingWorker.S;
                ew2.getClass();
                AbstractC8704wO0 abstractC8704wO0A = EW2.a(context, str, workerParameters);
                constraintTrackingWorker.W = abstractC8704wO0A;
                if (abstractC8704wO0A == null) {
                    int i16 = AbstractC4970iS.a;
                    constraintTrackingWorker.V.j(new C7632sO0());
                    return;
                }
                C5791lW2 c5791lW2N = C5791lW2.n(constraintTrackingWorker.O);
                C9006xW2 c9006xW2O = c5791lW2N.j.u().o(constraintTrackingWorker.P.a.toString());
                if (c9006xW2O == null) {
                    C52 c52 = constraintTrackingWorker.V;
                    int i17 = AbstractC4970iS.a;
                    c52.j(new C7632sO0());
                    return;
                }
                C1563Pa1 c1563Pa1 = new C1563Pa1(c5791lW2N.q);
                constraintTrackingWorker.V.a(new Z9(UV2.a(c1563Pa1, c9006xW2O, c5791lW2N.k.b, constraintTrackingWorker), 17), new ExecutorC3510d00(3));
                if (!c1563Pa1.f(c9006xW2O)) {
                    int i18 = AbstractC4970iS.a;
                    constraintTrackingWorker.V.j(new C7900tO0());
                    return;
                }
                int i19 = AbstractC4970iS.a;
                try {
                    C52 c52D = constraintTrackingWorker.W.d();
                    c52D.a(new M7(22, constraintTrackingWorker, c52D), constraintTrackingWorker.P.c);
                    return;
                } catch (Throwable unused) {
                    int i20 = AbstractC4970iS.a;
                    synchronized (constraintTrackingWorker.T) {
                        try {
                            if (constraintTrackingWorker.U) {
                                constraintTrackingWorker.V.j(new C7900tO0());
                                return;
                            } else {
                                constraintTrackingWorker.V.j(new C7632sO0());
                                return;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            case TYPE_SINT32_VALUE:
                ((SD0) this.P).g(null);
                return;
            case TYPE_SINT64_VALUE:
                CoroutineWorker coroutineWorker = (CoroutineWorker) this.P;
                if (coroutineWorker.T.O instanceof Q) {
                    coroutineWorker.S.g(null);
                    return;
                }
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((C3229bx) this.P).c(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
                return;
            case 20:
                ((C0377Dp2) this.P).close();
                return;
            case 21:
                KX kx = (KX) this.P;
                kx.j = true;
                kx.a();
                return;
            case 22:
                ((InterfaceFutureC7364rO0) this.P).cancel(true);
                return;
            case 23:
                a();
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C1494Oj0 c1494Oj0 = (C1494Oj0) this.P;
                C1494Oj0.c.set(false);
                if (!C1494Oj0.f) {
                    Context context2 = MayaApplication.O;
                    Context context3 = MayaApplication.O;
                    if (context3 == null) {
                        return;
                    } else {
                        c1494Oj0.a(context3);
                    }
                }
                File file = C1494Oj0.e;
                if (file == null) {
                    return;
                }
                try {
                    JSONObject jSONObjectJ = C1390Nj0.d.j(System.currentTimeMillis());
                    JSONObject jSONObjectOptJSONObject = jSONObjectJ.optJSONObject("rows");
                    boolean z = (jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.length() : 0) == 0;
                    if (C1494Oj0.g && z) {
                        return;
                    }
                    Bb3.o(file, jSONObjectJ.toString());
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 25:
                C8313uw0 c8313uw0 = (C8313uw0) this.P;
                synchronized (c8313uw0.i0) {
                    try {
                        c8313uw0.k0 = null;
                        InterfaceC1446Nx0 interfaceC1446Nx0 = c8313uw0.j0;
                        if (interfaceC1446Nx0 != null) {
                            c8313uw0.j0 = null;
                            c8313uw0.f(interfaceC1446Nx0);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
            case 26:
                for (MediaPlayer mediaPlayer : (List) this.P) {
                    try {
                        mediaPlayer.setOnCompletionListener(null);
                        break;
                    } catch (Throwable unused3) {
                    }
                    try {
                        if (mediaPlayer.isPlaying()) {
                            mediaPlayer.stop();
                        }
                        break;
                    } catch (Throwable unused4) {
                    }
                    mediaPlayer.release();
                }
                return;
            case 27:
                QJ qj = ((MayaForegroundService) this.P).b0;
                if (qj != null) {
                    JK jk = (JK) qj.R;
                    if (jk != null) {
                        try {
                            ((WindowManager) qj.Q).removeView(jk);
                            break;
                        } catch (Exception unused5) {
                        }
                    }
                    qj.R = null;
                    qj.S = null;
                    qj.O = false;
                    return;
                }
                return;
            case 28:
                break;
            default:
                ((C4253fl1) this.P).c();
                return;
        }
        while (true) {
            C6119mj1 c6119mj1 = (C6119mj1) this.P;
            if (!c6119mj1.C.get()) {
                return;
            }
            try {
                byte[] bArr = (byte[]) c6119mj1.B.take();
                try {
                    C9610zl1 c9610zl1 = c6119mj1.z;
                    if (c9610zl1 != null) {
                        c9610zl1.a(bArr.length, bArr);
                    }
                    C5332jn2 c5332jn2 = c6119mj1.A;
                    if (c5332jn2 != null) {
                        c5332jn2.c(bArr.length, bArr);
                    }
                } catch (Throwable unused6) {
                }
            } catch (InterruptedException unused7) {
                return;
            }
        }
    }

    public /* synthetic */ Z9(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
    }

    public /* synthetic */ Z9(C7131qW2 c7131qW2, boolean z) {
        this.O = 4;
        this.P = c7131qW2;
    }

    public /* synthetic */ Z9(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }
}
