package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: renamed from: zc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9565zc extends ThreadLocal {
    public final /* synthetic */ int a;

    public /* synthetic */ C9565zc(int i) {
        this.a = i;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    throw new IllegalStateException("no Looper on this thread".toString());
                }
                C0114Bc c0114Bc = new C0114Bc(choreographer, Ub3.d(looperMyLooper));
                return AbstractC1743Qt1.b(c0114Bc, c0114Bc.Y);
            case 1:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(AbstractC5471kJ2.e);
                return simpleDateFormat;
            case 2:
                return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
            case 3:
                return new SimpleDateFormat("HH:mm:ss", Locale.US);
            case 4:
                return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
            case 5:
                return new Random();
            case 6:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return AbstractC3162bg3.g();
                }
                if (Looper.myLooper() != null) {
                    return new ScheduledExecutorServiceC8017tp0(new Handler(Looper.myLooper()));
                }
                return null;
            default:
                return 0L;
        }
    }
}
