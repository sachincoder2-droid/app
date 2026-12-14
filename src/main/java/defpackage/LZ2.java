package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LZ2 {
    public final Object a;
    public final Object b;
    public final Object c;

    public LZ2(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.a;
        return new IllegalArgumentException(AbstractC1329Mu.i(String.valueOf(obj), "=", String.valueOf(this.c), AbstractC0094Ax.n("Multiple entries with same key: ", String.valueOf(obj), "=", String.valueOf(this.b), " and ")));
    }
}
