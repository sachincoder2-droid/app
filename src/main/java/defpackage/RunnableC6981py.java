package defpackage;

import android.app.Application;
import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: py, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6981py implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ RunnableC6981py(int i, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
        this.P = j;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00da  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:38:0x0101  */
    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    /* JADX WARN: Code duplicated, block: B:44:0x010d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0111  */
    /* JADX WARN: Code duplicated, block: B:47:0x0115  */
    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        RunnableC0934Iz runnableC0934Iz;
        switch (this.O) {
            case 0:
                AbstractC7967te.a((CameraCaptureSession.CaptureCallback) ((C7780sx) this.Q).b, (CameraCaptureSession) this.R, (CaptureRequest) this.S, (Surface) this.T, this.P);
                return;
            default:
                C1038Jz c1038Jz = (C1038Jz) this.Q;
                Context context = (Context) this.R;
                Executor executor = (Executor) this.S;
                C3229bx c3229bx = (C3229bx) this.T;
                long j = this.P;
                c1038Jz.getClass();
                try {
                    Application applicationF = AbstractC7864tF0.f(context);
                    c1038Jz.i = applicationF;
                    if (applicationF == null) {
                        c1038Jz.i = AbstractC7864tF0.e(context);
                    }
                    if (c1038Jz.c.g() == null) {
                        throw new DA0(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                    }
                    C9608zl c9608zl = new C9608zl(c1038Jz.d, c1038Jz.e);
                    C7520rz c7520rzE = c1038Jz.c.e();
                    c1038Jz.f = new IN(c1038Jz.i, c9608zl, c7520rzE);
                    if (c1038Jz.c.i() == null) {
                        throw new DA0(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                    }
                    Context context2 = c1038Jz.i;
                    IN in = c1038Jz.f;
                    c1038Jz.g = C2589Yx.a(context2, (C5913lz) in.e, new LinkedHashSet((ArrayList) in.f));
                    if (c1038Jz.c.n() == null) {
                        throw new DA0(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                    }
                    c1038Jz.h = new C4035ey(c1038Jz.i);
                    if (executor instanceof ExecutorC1345My) {
                        ((ExecutorC1345My) executor).a(c1038Jz.f);
                    }
                    c1038Jz.a.n(c1038Jz.f);
                    AbstractC2894ag3.f(c1038Jz.i, c1038Jz.a, c7520rzE);
                    c1038Jz.a();
                    c3229bx.b(null);
                    return;
                } catch (DA0 e) {
                    e = e;
                    if (SystemClock.elapsedRealtime() - j < 2500) {
                        SystemClock.elapsedRealtime();
                        handler = c1038Jz.e;
                        runnableC0934Iz = new RunnableC0934Iz(0, j, c1038Jz, executor, c3229bx);
                        if (Build.VERSION.SDK_INT >= 28) {
                            LX.c(handler, runnableC0934Iz);
                            return;
                        }
                        Message messageObtain = Message.obtain(handler, runnableC0934Iz);
                        messageObtain.obj = "retry_token";
                        handler.sendMessageDelayed(messageObtain, 500L);
                        return;
                    }
                    synchronized (c1038Jz.b) {
                        c1038Jz.k = 3;
                        break;
                    }
                    if (e instanceof C0830Hz) {
                        c3229bx.b(null);
                        return;
                    } else if (e instanceof DA0) {
                        c3229bx.c(e);
                        return;
                    } else {
                        c3229bx.c(new DA0(e));
                        return;
                    }
                } catch (C0830Hz e2) {
                    e = e2;
                    if (SystemClock.elapsedRealtime() - j < 2500) {
                        SystemClock.elapsedRealtime();
                        handler = c1038Jz.e;
                        runnableC0934Iz = new RunnableC0934Iz(0, j, c1038Jz, executor, c3229bx);
                        if (Build.VERSION.SDK_INT >= 28) {
                            LX.c(handler, runnableC0934Iz);
                            return;
                        }
                        Message messageObtain2 = Message.obtain(handler, runnableC0934Iz);
                        messageObtain2.obj = "retry_token";
                        handler.sendMessageDelayed(messageObtain2, 500L);
                        return;
                    }
                    synchronized (c1038Jz.b) {
                        c1038Jz.k = 3;
                        if (e instanceof C0830Hz) {
                            c3229bx.b(null);
                            return;
                        } else if (e instanceof DA0) {
                            c3229bx.c(e);
                            return;
                        } else {
                            c3229bx.c(new DA0(e));
                            return;
                        }
                    }
                } catch (RuntimeException e3) {
                    e = e3;
                    if (SystemClock.elapsedRealtime() - j < 2500) {
                        SystemClock.elapsedRealtime();
                        handler = c1038Jz.e;
                        runnableC0934Iz = new RunnableC0934Iz(0, j, c1038Jz, executor, c3229bx);
                        if (Build.VERSION.SDK_INT >= 28) {
                            LX.c(handler, runnableC0934Iz);
                            return;
                        }
                        Message messageObtain3 = Message.obtain(handler, runnableC0934Iz);
                        messageObtain3.obj = "retry_token";
                        handler.sendMessageDelayed(messageObtain3, 500L);
                        return;
                    }
                    synchronized (c1038Jz.b) {
                        c1038Jz.k = 3;
                        if (e instanceof C0830Hz) {
                            c3229bx.b(null);
                            return;
                        } else if (e instanceof DA0) {
                            c3229bx.c(e);
                            return;
                        } else {
                            c3229bx.c(new DA0(e));
                            return;
                        }
                    }
                }
        }
    }
}
