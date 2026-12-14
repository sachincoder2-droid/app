package defpackage;

/* JADX INFO: renamed from: bJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3061bJ0 implements LM1 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile LM1 b;

    public C3061bJ0(LM1 lm1) {
        this.b = lm1;
    }

    @Override // defpackage.LM1
    public final Object get() {
        Object obj = this.a;
        Object obj2 = c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.a;
                    if (obj == obj2) {
                        obj = this.b.get();
                        this.a = obj;
                        this.b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
