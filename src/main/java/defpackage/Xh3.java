package defpackage;

import android.content.Context;
import android.text.StaticLayout;
import android.util.Log;
import androidx.security.crypto.MasterKey;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: loaded from: classes.dex */
public class Xh3 {
    public static Xh3 e;
    public int a;
    public final Object b;
    public final Object c;
    public Object d;

    public Xh3(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new Qe3(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public static synchronized Xh3 d(Context context) {
        try {
            if (e == null) {
                e = new Xh3(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new ThreadFactoryC0256Cl1("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    public Object a() {
        Object objRemoveLast;
        synchronized (this.c) {
            objRemoveLast = ((ArrayDeque) this.b).removeLast();
        }
        return objRemoveLast;
    }

    public void b(Object obj) {
        Object objA;
        synchronized (this.c) {
            try {
                objA = ((ArrayDeque) this.b).size() >= this.a ? a() : null;
                ((ArrayDeque) this.b).addFirst(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((C2485Xx) this.d) == null || objA == null) {
            return;
        }
        ((InterfaceC1446Nx0) objA).close();
    }

    public boolean c() {
        boolean zIsEmpty;
        synchronized (this.c) {
            zIsEmpty = ((ArrayDeque) this.b).isEmpty();
        }
        return zIsEmpty;
    }

    public synchronized C8795wi3 e(Sf3 sf3) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Queueing ".concat(sf3.toString());
            }
            if (!((Qe3) this.d).d(sf3)) {
                Qe3 qe3 = new Qe3(this);
                this.d = qe3;
                qe3.d(sf3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sf3.b.a;
    }

    public Xh3(Interpreter interpreter, int i) {
        this.b = interpreter;
        this.a = i;
        this.c = new float[][]{new float[i]};
        this.d = new float[][]{new float[1]};
    }

    public Xh3(int i, C2485Xx c2485Xx) {
        this.c = new Object();
        this.a = i;
        this.b = new ArrayDeque(i);
        this.d = c2485Xx;
    }

    public Xh3(float f, float f2, int i) {
        this.a = i;
        this.b = new int[i];
        this.c = new int[i];
        this.d = new float[i + 1];
        if (1 <= i && i < 65) {
            double d = ((double) 16000) / ((double) 512);
            double d2 = f;
            double d3 = 21.4d;
            double dLog10 = Math.log10((d2 * 0.00437d) + 1.0d) * 21.4d;
            double dLog11 = Math.log10((((double) f2) * 0.00437d) + 1.0d) * 21.4d;
            int iK = AbstractC7404rY0.k(d2 / d);
            iK = iK < 1 ? 1 : iK;
            if (i >= 0) {
                int i2 = 0;
                while (true) {
                    ((float[]) this.d)[i2] = (float) ((Math.pow(10.0d, ((((dLog11 - dLog10) * ((double) i2)) / ((double) this.a)) + dLog10) / d3) - 1.0d) / 0.00437d);
                    if (i2 == i) {
                        break;
                    }
                    i2++;
                    d3 = 21.4d;
                }
            }
            int i3 = this.a;
            int i4 = 0;
            while (i4 < i3) {
                ((int[]) this.b)[i4] = iK;
                int i5 = i4 + 1;
                int iK2 = AbstractC7404rY0.k(((double) ((float[]) this.d)[i5]) / d);
                iK2 = iK2 <= iK ? iK + 1 : iK2;
                iK = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                if (iK2 <= 256) {
                    iK = iK2;
                }
                ((int[]) this.c)[i4] = iK;
                i4 = i5;
            }
            return;
        }
        throw new IllegalArgumentException("bands must be 1..64".toString());
    }

    public /* synthetic */ Xh3(int i, Integer num, Integer num2, int i2) {
        this(i, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : num2, (String) null);
    }

    public Xh3(int i, Integer num, Integer num2, String str) {
        this.a = i;
        this.b = num;
        this.c = num2;
        this.d = str;
    }

    public Xh3(StaticLayout staticLayout, StaticLayout staticLayout2, float[] fArr, int i) {
        this.b = staticLayout;
        this.c = staticLayout2;
        this.d = fArr;
        this.a = i;
    }
}
