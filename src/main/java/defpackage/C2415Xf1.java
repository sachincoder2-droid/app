package defpackage;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Xf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2415Xf1 implements InterfaceC1654Px0, InterfaceC5304jh0 {
    public final Object O;
    public final C2311Wf1 P;
    public int Q;
    public final O2 R;
    public boolean S;
    public final InterfaceC1654Px0 T;
    public InterfaceC1550Ox0 U;
    public Executor V;
    public final LongSparseArray W;
    public final LongSparseArray X;
    public int Y;
    public final ArrayList Z;
    public final ArrayList a0;

    public C2415Xf1(int i, int i2, int i3, int i4) {
        C7416rb c7416rb = new C7416rb(ImageReader.newInstance(i, i2, i3, i4));
        this.O = new Object();
        this.P = new C2311Wf1(this, 0);
        this.Q = 0;
        this.R = new O2(this, 19);
        this.S = false;
        this.W = new LongSparseArray();
        this.X = new LongSparseArray();
        this.a0 = new ArrayList();
        this.T = c7416rb;
        this.Y = 0;
        this.Z = new ArrayList(q());
    }

    @Override // defpackage.InterfaceC1654Px0
    public final int a() {
        int iA;
        synchronized (this.O) {
            iA = this.T.a();
        }
        return iA;
    }

    @Override // defpackage.InterfaceC1654Px0
    public final int b() {
        int iB;
        synchronized (this.O) {
            iB = this.T.b();
        }
        return iB;
    }

    @Override // defpackage.InterfaceC1654Px0
    public final Surface c() {
        Surface surfaceC;
        synchronized (this.O) {
            surfaceC = this.T.c();
        }
        return surfaceC;
    }

    @Override // defpackage.InterfaceC1654Px0
    public final void close() {
        synchronized (this.O) {
            try {
                if (this.S) {
                    return;
                }
                Iterator it = new ArrayList(this.Z).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1446Nx0) it.next()).close();
                }
                this.Z.clear();
                this.T.close();
                this.S = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC5304jh0
    public final void d(InterfaceC1446Nx0 interfaceC1446Nx0) {
        synchronized (this.O) {
            e(interfaceC1446Nx0);
        }
    }

    public final void e(InterfaceC1446Nx0 interfaceC1446Nx0) {
        synchronized (this.O) {
            try {
                int iIndexOf = this.Z.indexOf(interfaceC1446Nx0);
                if (iIndexOf >= 0) {
                    this.Z.remove(iIndexOf);
                    int i = this.Y;
                    if (iIndexOf <= i) {
                        this.Y = i - 1;
                    }
                }
                this.a0.remove(interfaceC1446Nx0);
                if (this.Q > 0) {
                    g(this.T);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(D52 d52) {
        InterfaceC1550Ox0 interfaceC1550Ox0;
        Executor executor;
        synchronized (this.O) {
            try {
                if (this.Z.size() < q()) {
                    d52.c(this);
                    this.Z.add(d52);
                    interfaceC1550Ox0 = this.U;
                    executor = this.V;
                } else {
                    d52.close();
                    interfaceC1550Ox0 = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC1550Ox0 != null) {
            if (executor != null) {
                executor.execute(new RunnableC6485o60(21, this, interfaceC1550Ox0));
            } else {
                interfaceC1550Ox0.d(this);
            }
        }
    }

    public final void g(InterfaceC1654Px0 interfaceC1654Px0) {
        InterfaceC1446Nx0 interfaceC1446Nx0R;
        synchronized (this.O) {
            try {
                if (this.S) {
                    return;
                }
                int size = this.X.size() + this.Z.size();
                if (size >= interfaceC1654Px0.q()) {
                    return;
                }
                do {
                    try {
                        interfaceC1446Nx0R = interfaceC1654Px0.r();
                        if (interfaceC1446Nx0R != null) {
                            this.Q--;
                            size++;
                            this.X.put(interfaceC1446Nx0R.p().d(), interfaceC1446Nx0R);
                            i();
                        }
                    } catch (IllegalStateException unused) {
                        interfaceC1446Nx0R = null;
                    }
                    if (interfaceC1446Nx0R == null || this.Q <= 0) {
                        break;
                    }
                } while (size < interfaceC1654Px0.q());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC1654Px0
    public final InterfaceC1446Nx0 h() {
        synchronized (this.O) {
            try {
                if (this.Z.isEmpty()) {
                    return null;
                }
                if (this.Y >= this.Z.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.Z.size() - 1; i++) {
                    if (!this.a0.contains(this.Z.get(i))) {
                        arrayList.add((InterfaceC1446Nx0) this.Z.get(i));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1446Nx0) it.next()).close();
                }
                int size = this.Z.size();
                ArrayList arrayList2 = this.Z;
                this.Y = size;
                InterfaceC1446Nx0 interfaceC1446Nx0 = (InterfaceC1446Nx0) arrayList2.get(size - 1);
                this.a0.add(interfaceC1446Nx0);
                return interfaceC1446Nx0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        synchronized (this.O) {
            try {
                for (int size = this.W.size() - 1; size >= 0; size--) {
                    InterfaceC9389yx0 interfaceC9389yx0 = (InterfaceC9389yx0) this.W.valueAt(size);
                    long jD = interfaceC9389yx0.d();
                    InterfaceC1446Nx0 interfaceC1446Nx0 = (InterfaceC1446Nx0) this.X.get(jD);
                    if (interfaceC1446Nx0 != null) {
                        this.X.remove(jD);
                        this.W.removeAt(size);
                        f(new D52(interfaceC1446Nx0, null, interfaceC9389yx0));
                    }
                }
                j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        synchronized (this.O) {
            try {
                if (this.X.size() != 0 && this.W.size() != 0) {
                    long jKeyAt = this.X.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.W.keyAt(0);
                    Re3.c(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.X.size() - 1; size >= 0; size--) {
                            if (this.X.keyAt(size) < jKeyAt2) {
                                ((InterfaceC1446Nx0) this.X.valueAt(size)).close();
                                this.X.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.W.size() - 1; size2 >= 0; size2--) {
                            if (this.W.keyAt(size2) < jKeyAt) {
                                this.W.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC1654Px0
    public final int k() {
        int iK;
        synchronized (this.O) {
            iK = this.T.k();
        }
        return iK;
    }

    @Override // defpackage.InterfaceC1654Px0
    public final void l() {
        synchronized (this.O) {
            this.T.l();
            this.U = null;
            this.V = null;
            this.Q = 0;
        }
    }

    @Override // defpackage.InterfaceC1654Px0
    public final void n(InterfaceC1550Ox0 interfaceC1550Ox0, Executor executor) {
        synchronized (this.O) {
            interfaceC1550Ox0.getClass();
            this.U = interfaceC1550Ox0;
            executor.getClass();
            this.V = executor;
            this.T.n(this.R, executor);
        }
    }

    @Override // defpackage.InterfaceC1654Px0
    public final int q() {
        int iQ;
        synchronized (this.O) {
            iQ = this.T.q();
        }
        return iQ;
    }

    @Override // defpackage.InterfaceC1654Px0
    public final InterfaceC1446Nx0 r() {
        synchronized (this.O) {
            try {
                if (this.Z.isEmpty()) {
                    return null;
                }
                if (this.Y >= this.Z.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.Z;
                int i = this.Y;
                this.Y = i + 1;
                InterfaceC1446Nx0 interfaceC1446Nx0 = (InterfaceC1446Nx0) arrayList.get(i);
                this.a0.add(interfaceC1446Nx0);
                return interfaceC1446Nx0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
