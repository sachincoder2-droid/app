package defpackage;

import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: kh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5572kh0 implements InterfaceC1446Nx0 {
    public final InterfaceC1446Nx0 P;
    public final Object O = new Object();
    public final HashSet Q = new HashSet();

    public AbstractC5572kh0(InterfaceC1446Nx0 interfaceC1446Nx0) {
        this.P = interfaceC1446Nx0;
    }

    @Override // defpackage.InterfaceC1446Nx0
    public final Image L() {
        return this.P.L();
    }

    @Override // defpackage.InterfaceC1446Nx0
    public int a() {
        return this.P.a();
    }

    @Override // defpackage.InterfaceC1446Nx0
    public int b() {
        return this.P.b();
    }

    public final void c(InterfaceC5304jh0 interfaceC5304jh0) {
        synchronized (this.O) {
            this.Q.add(interfaceC5304jh0);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        HashSet hashSet;
        this.P.close();
        synchronized (this.O) {
            hashSet = new HashSet(this.Q);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((InterfaceC5304jh0) it.next()).d(this);
        }
    }

    @Override // defpackage.InterfaceC1446Nx0
    public final int h() {
        return this.P.h();
    }

    @Override // defpackage.InterfaceC1446Nx0
    public final LW1[] k() {
        return this.P.k();
    }

    @Override // defpackage.InterfaceC1446Nx0
    public InterfaceC9389yx0 p() {
        return this.P.p();
    }
}
