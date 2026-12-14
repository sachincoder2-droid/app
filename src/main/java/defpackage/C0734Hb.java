package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Hb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0734Hb {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public C0734Hb() {
        this.a = 5;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new ArrayDeque();
    }

    public void a(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        f();
    }

    public void b(RunnableC3617dO1 runnableC3617dO1) {
        runnableC3617dO1.P.decrementAndGet();
        a((ArrayDeque) this.d, runnableC3617dO1);
    }

    public String c(String str) {
        HashMap map = (HashMap) this.c;
        if (!map.containsKey(str)) {
            return null;
        }
        for (String str2 : (List) map.get(str)) {
            Iterator it = ((ArrayList) this.d).iterator();
            while (it.hasNext()) {
                InterfaceC1449Ny interfaceC1449NyI = ((InterfaceC1449Ny) it.next()).i();
                Re3.b("CameraInfo doesn't contain Camera2 implementation.", interfaceC1449NyI instanceof C0614Fx);
                if (str2.equals(((C0614Fx) ((C0614Fx) interfaceC1449NyI).c.P).a)) {
                    return str2;
                }
            }
        }
        return null;
    }

    public int d() {
        Paint.Cap strokeCap = ((Paint) this.b).getStrokeCap();
        int i = strokeCap == null ? -1 : AbstractC0838Ib.a[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public int e() {
        Paint.Join strokeJoin = ((Paint) this.b).getStrokeJoin();
        int i = strokeJoin == null ? -1 : AbstractC0838Ib.b[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x006e A[Catch: all -> 0x009c, TryCatch #4 {all -> 0x009c, blocks: (B:22:0x0068, B:24:0x006e, B:27:0x009e), top: B:52:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x006e, please report this as an issue */
    public void f() {
        int size;
        int i;
        RunnableC3617dO1 runnableC3617dO1;
        byte[] bArr = AbstractC5471kJ2.a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.c).iterator();
                while (it.hasNext()) {
                    RunnableC3617dO1 runnableC3617dO2 = (RunnableC3617dO1) it.next();
                    if (((ArrayDeque) this.d).size() >= 64) {
                        break;
                    }
                    if (runnableC3617dO2.P.get() < this.a) {
                        it.remove();
                        runnableC3617dO2.P.incrementAndGet();
                        arrayList.add(runnableC3617dO2);
                        ((ArrayDeque) this.d).add(runnableC3617dO2);
                    }
                }
                synchronized (this) {
                    ((ArrayDeque) this.d).size();
                    ((ArrayDeque) this.e).size();
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    runnableC3617dO1 = (RunnableC3617dO1) arrayList.get(i);
                    synchronized (this) {
                        try {
                            if (((ThreadPoolExecutor) this.b) == null) {
                                this.b = new ThreadPoolExecutor(0, Reader.READ_DONE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC5203jJ2(AbstractC5471kJ2.g + " Dispatcher", false));
                            }
                            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.b;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    C4420gO1 c4420gO1 = runnableC3617dO1.Q;
                    C0734Hb c0734Hb = c4420gO1.O.O;
                    byte[] bArr2 = AbstractC5471kJ2.a;
                    try {
                        try {
                            threadPoolExecutor.execute(runnableC3617dO1);
                        } catch (Throwable th2) {
                            c4420gO1.O.O.b(runnableC3617dO1);
                            throw th2;
                        }
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e);
                        c4420gO1.j(interruptedIOException);
                        runnableC3617dO1.O.f(interruptedIOException);
                        c4420gO1.O.O.b(runnableC3617dO1);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        size = arrayList.size();
        while (i < size) {
            runnableC3617dO1 = (RunnableC3617dO1) arrayList.get(i);
            synchronized (this) {
                if (((ThreadPoolExecutor) this.b) == null) {
                    this.b = new ThreadPoolExecutor(0, Reader.READ_DONE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC5203jJ2(AbstractC5471kJ2.g + " Dispatcher", false));
                }
                ThreadPoolExecutor threadPoolExecutor2 = (ThreadPoolExecutor) this.b;
                C4420gO1 c4420gO2 = runnableC3617dO1.Q;
                C0734Hb c0734Hb2 = c4420gO2.O.O;
                byte[] bArr3 = AbstractC5471kJ2.a;
                threadPoolExecutor2.execute(runnableC3617dO1);
            }
        }
    }

    public void g(float f) {
        ((Paint) this.b).setAlpha((int) Math.rint(f * 255.0f));
    }

    public void h(int i) {
        if (We3.h(this.a, i)) {
            return;
        }
        this.a = i;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = (Paint) this.b;
        if (i2 >= 29) {
            NW2.a.a(paint, i);
        } else {
            paint.setXfermode(new PorterDuffXfermode(T93.d(i)));
        }
    }

    public void i(long j) {
        ((Paint) this.b).setColor(Qh3.n(j));
    }

    public void j(C0482Eq c0482Eq) {
        this.d = c0482Eq;
        ((Paint) this.b).setColorFilter(c0482Eq != null ? c0482Eq.a : null);
    }

    public void k(int i) {
        ((Paint) this.b).setFilterBitmap(!AbstractC3018b83.b(i, 0));
    }

    public void l(C1565Pb c1565Pb) {
        ((Paint) this.b).setPathEffect(c1565Pb != null ? c1565Pb.a : null);
        this.e = c1565Pb;
    }

    public void m(Shader shader) {
        this.c = shader;
        ((Paint) this.b).setShader(shader);
    }

    public void n(int i) {
        Paint.Cap cap;
        if (AbstractC7291r63.a(i, 2)) {
            cap = Paint.Cap.SQUARE;
        } else if (AbstractC7291r63.a(i, 1)) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = AbstractC7291r63.a(i, 0) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        ((Paint) this.b).setStrokeCap(cap);
    }

    public void o(int i) {
        Paint.Join join;
        if (AbstractC7827t63.c(i, 0)) {
            join = Paint.Join.MITER;
        } else if (AbstractC7827t63.c(i, 2)) {
            join = Paint.Join.BEVEL;
        } else {
            join = AbstractC7827t63.c(i, 1) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        ((Paint) this.b).setStrokeJoin(join);
    }

    public void p(float f) {
        ((Paint) this.b).setStrokeWidth(f);
    }

    public void q(int i) {
        ((Paint) this.b).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public C0734Hb(Paint paint) {
        this.b = paint;
        this.a = 3;
    }
}
