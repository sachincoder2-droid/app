package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: eu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4020eu0 {
    public final /* synthetic */ int a = 0;
    public int b;
    public int c;
    public int d;
    public int e;
    public Object f;
    public Object g;

    public /* synthetic */ C4020eu0() {
    }

    public Object a(Object obj) {
        synchronized (((C0715Gw0) this.g)) {
            Object obj2 = ((C5050ik) this.f).a.get(obj);
            if (obj2 != null) {
                this.d++;
                return obj2;
            }
            this.e++;
            return null;
        }
    }

    public int b(float f) {
        int i = this.b;
        int i2 = this.c;
        return f <= 1.0f ? O93.c(f, i, i2) : O93.c(f - 1.0f, i2, -1);
    }

    public Object c(Object obj, Object obj2) {
        Object objPut;
        synchronized (((C0715Gw0) this.g)) {
            this.c++;
            objPut = ((C5050ik) this.f).a.put(obj, obj2);
            if (objPut != null) {
                this.c--;
            }
        }
        int i = this.b;
        while (true) {
            synchronized (((C0715Gw0) this.g)) {
                try {
                    if (this.c < 0 || (((C5050ik) this.f).a.isEmpty() && this.c != 0)) {
                        break;
                    }
                    if (this.c > i && !((C5050ik) this.f).a.isEmpty()) {
                        Map.Entry entry = (Map.Entry) AbstractC6552oM.J(((C5050ik) this.f).a.entrySet());
                        if (entry != null) {
                            Object key = entry.getKey();
                            entry.getValue();
                            ((C5050ik) this.f).a.remove(key);
                            this.c--;
                        }
                    }
                    return objPut;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return objPut;
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 1:
                synchronized (((C0715Gw0) this.g)) {
                    try {
                        int i = this.d;
                        int i2 = this.e + i;
                        str = "LruCache[maxSize=" + this.b + ",hits=" + this.d + ",misses=" + this.e + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public C4020eu0(int i) {
        this.b = i;
        if (i <= 0) {
            Zg3.d("maxSize <= 0");
            throw null;
        }
        this.f = new C5050ik(1);
        this.g = new C0715Gw0(2);
    }
}
