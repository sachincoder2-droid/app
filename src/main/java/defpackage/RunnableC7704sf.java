package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: sf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7704sf implements Runnable {
    public final /* synthetic */ int O;
    public final int P;
    public final Object Q;
    public final Object R;

    public /* synthetic */ RunnableC7704sf(Object obj, int i, Object obj2, int i2) {
        this.O = i2;
        this.R = obj;
        this.P = i;
        this.Q = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        C3229bx c3229bx;
        ArrayList arrayList2;
        switch (this.O) {
            case 0:
                ((TextView) this.Q).setTypeface((Typeface) this.R, this.P);
                return;
            case 1:
                int i = this.P;
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = (InterfaceFutureC7364rO0) this.Q;
                C4419gO0 c4419gO0 = (C4419gO0) this.R;
                AtomicInteger atomicInteger = c4419gO0.R;
                ArrayList arrayList3 = c4419gO0.P;
                boolean zIsDone = c4419gO0.isDone();
                boolean z = c4419gO0.Q;
                if (zIsDone || arrayList3 == null) {
                    Re3.f("Future was done before all dependencies completed", z);
                    return;
                }
                try {
                    Re3.f("Tried to set value from future which is not done", interfaceFutureC7364rO0.isDone());
                    arrayList3.set(i, Z03.e(interfaceFutureC7364rO0));
                    int iDecrementAndGet = atomicInteger.decrementAndGet();
                    Re3.f("Less than 0 remaining futures", iDecrementAndGet >= 0);
                    if (iDecrementAndGet == 0) {
                        if (arrayList != null) {
                            c3229bx = c4419gO0.T;
                            arrayList2 = new ArrayList(arrayList);
                            c3229bx.b(arrayList2);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (ExecutionException e) {
                    if (z) {
                        c4419gO0.T.c(e.getCause());
                    }
                    int iDecrementAndGet2 = atomicInteger.decrementAndGet();
                    Re3.f("Less than 0 remaining futures", iDecrementAndGet2 >= 0);
                    if (iDecrementAndGet2 == 0) {
                        if (arrayList != null) {
                            c3229bx = c4419gO0.T;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } catch (CancellationException unused) {
                    if (z) {
                        c4419gO0.cancel(false);
                    }
                    int iDecrementAndGet3 = atomicInteger.decrementAndGet();
                    Re3.f("Less than 0 remaining futures", iDecrementAndGet3 >= 0);
                    if (iDecrementAndGet3 == 0) {
                        if (arrayList != null) {
                            c3229bx = c4419gO0.T;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } catch (Error e2) {
                    c4419gO0.T.c(e2);
                    int iDecrementAndGet4 = atomicInteger.decrementAndGet();
                    Re3.f("Less than 0 remaining futures", iDecrementAndGet4 >= 0);
                    if (iDecrementAndGet4 == 0) {
                        if (arrayList != null) {
                            c3229bx = c4419gO0.T;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } catch (RuntimeException e3) {
                    if (z) {
                        c4419gO0.T.c(e3);
                    }
                    int iDecrementAndGet5 = atomicInteger.decrementAndGet();
                    Re3.f("Less than 0 remaining futures", iDecrementAndGet5 >= 0);
                    if (iDecrementAndGet5 == 0) {
                        if (arrayList != null) {
                            c3229bx = c4419gO0.T;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } finally {
                    int iDecrementAndGet6 = atomicInteger.decrementAndGet();
                    Re3.f("Less than 0 remaining futures", iDecrementAndGet6 >= 0);
                    if (iDecrementAndGet6 == 0) {
                        arrayList = c4419gO0.P;
                        if (arrayList != null) {
                            c4419gO0.T.b(new ArrayList(arrayList));
                        } else {
                            Re3.f(null, c4419gO0.isDone());
                        }
                    }
                }
            case 2:
                ((C4546gr2) this.Q).a((Intent) this.R, this.P);
                return;
            default:
                ((SystemForegroundService) this.R).S.notify(this.P, (Notification) this.Q);
                return;
        }
    }

    public /* synthetic */ RunnableC7704sf(Object obj, Object obj2, int i, int i2) {
        this.O = i2;
        this.Q = obj;
        this.R = obj2;
        this.P = i;
    }
}
