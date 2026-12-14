package androidx.work.impl;

import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import defpackage.AW2;
import defpackage.AbstractC2894ag3;
import defpackage.C6956pr2;
import defpackage.C7131qW2;
import defpackage.C7398rW2;
import defpackage.C7715sh0;
import defpackage.C9274yW2;
import defpackage.DD0;
import defpackage.InterfaceC1828Ro2;
import defpackage.InterfaceC2036To2;
import defpackage.InterfaceC5528kY;
import defpackage.NY;
import defpackage.Q50;
import defpackage.QW;
import defpackage.R50;
import defpackage.V50;
import defpackage.YJ1;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000B\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 8, 0})
public abstract class WorkDatabase {
    public volatile C7715sh0 a;
    public Executor b;
    public InterfaceC1828Ro2 c;
    public boolean e;
    public List f;
    public final LinkedHashMap j;
    public final DD0 d = d();
    public final LinkedHashMap g = new LinkedHashMap();
    public final ReentrantReadWriteLock h = new ReentrantReadWriteLock();
    public final ThreadLocal i = new ThreadLocal();

    public WorkDatabase() {
        Collections.synchronizedMap(new LinkedHashMap());
        this.j = new LinkedHashMap();
    }

    public static Object r(Class cls, InterfaceC1828Ro2 interfaceC1828Ro2) {
        if (cls.isInstance(interfaceC1828Ro2)) {
            return interfaceC1828Ro2;
        }
        if (interfaceC1828Ro2 instanceof InterfaceC5528kY) {
            return r(cls, ((InterfaceC5528kY) interfaceC1828Ro2).c());
        }
        return null;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        if (!(!(Looper.getMainLooper().getThread() == Thread.currentThread()))) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
        }
    }

    public final void b() {
        if (!h().m0().C() && this.i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
        }
    }

    public final void c() {
        a();
        a();
        C7715sh0 c7715sh0M0 = h().m0();
        this.d.c(c7715sh0M0);
        if (c7715sh0M0.F()) {
            c7715sh0M0.d();
        } else {
            c7715sh0M0.c();
        }
    }

    public abstract DD0 d();

    public abstract InterfaceC1828Ro2 e(QW qw);

    public abstract NY f();

    public List g() {
        return Q50.O;
    }

    public final InterfaceC1828Ro2 h() {
        InterfaceC1828Ro2 interfaceC1828Ro2 = this.c;
        if (interfaceC1828Ro2 == null) {
            return null;
        }
        return interfaceC1828Ro2;
    }

    public Set i() {
        return V50.O;
    }

    public Map j() {
        return R50.O;
    }

    public final void k() {
        h().m0().m();
        if (h().m0().C()) {
            return;
        }
        DD0 dd0 = this.d;
        if (dd0.e.compareAndSet(false, true)) {
            Executor executor = dd0.a.b;
            if (executor == null) {
                executor = null;
            }
            executor.execute(dd0.l);
        }
    }

    public final boolean l() {
        C7715sh0 c7715sh0 = this.a;
        return AbstractC2894ag3.b(c7715sh0 != null ? Boolean.valueOf(c7715sh0.isOpen()) : null, Boolean.TRUE);
    }

    public abstract YJ1 m();

    public final Cursor n(InterfaceC2036To2 interfaceC2036To2, CancellationSignal cancellationSignal) {
        a();
        b();
        return cancellationSignal != null ? h().m0().N(interfaceC2036To2, cancellationSignal) : h().m0().H(interfaceC2036To2);
    }

    public final Object o(Callable callable) {
        c();
        try {
            Object objCall = callable.call();
            p();
            return objCall;
        } finally {
            k();
        }
    }

    public final void p() {
        h().m0().Q();
    }

    public abstract C6956pr2 q();

    public abstract C7131qW2 s();

    public abstract C7398rW2 t();

    public abstract C9274yW2 u();

    public abstract AW2 v();
}
