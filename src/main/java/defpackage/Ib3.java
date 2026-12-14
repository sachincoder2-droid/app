package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ib3 extends AbstractBinderC6771p93 {
    public static final WeakReference d = new WeakReference(null);
    public WeakReference c;

    @Override // defpackage.AbstractBinderC6771p93
    public final byte[] i() {
        byte[] bArrJ;
        synchronized (this) {
            try {
                bArrJ = (byte[]) this.c.get();
                if (bArrJ == null) {
                    bArrJ = j();
                    this.c = new WeakReference(bArrJ);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrJ;
    }

    public abstract byte[] j();
}
