package defpackage;

/* JADX INFO: renamed from: y10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9139y10 implements KM1 {
    public static final Object Q = new Object();
    public volatile KM1 O;
    public volatile Object P;

    public static KM1 a(KM1 km1) {
        if (km1 instanceof C9139y10) {
            return km1;
        }
        C9139y10 c9139y10 = new C9139y10();
        c9139y10.P = Q;
        c9139y10.O = km1;
        return c9139y10;
    }

    @Override // defpackage.KM1
    public final Object get() {
        Object obj = this.P;
        Object obj2 = Q;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.P;
                    if (obj == obj2) {
                        obj = this.O.get();
                        Object obj3 = this.P;
                        if (obj3 != obj2 && obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                        this.P = obj;
                        this.O = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
