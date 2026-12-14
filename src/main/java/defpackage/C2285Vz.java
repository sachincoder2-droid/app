package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: Vz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2285Vz extends C5752lN {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(C2285Vz.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C2285Vz(InterfaceC4174fU interfaceC4174fU, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + interfaceC4174fU + " was cancelled normally");
        }
        super(th, z);
        this._resumed$volatile = 0;
    }
}
