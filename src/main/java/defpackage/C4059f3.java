package defpackage;

import android.content.Context;
import com.getmaya.android.core.engine.turn.TurnNative;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4059f3 implements InterfaceC2721a3 {
    public static volatile C3791e3 b;
    public static final C4059f3 a = new C4059f3();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final AtomicInteger d = new AtomicInteger(0);
    public static final ExecutorService e = Executors.newSingleThreadExecutor(new ThreadFactoryC2989b3(0));

    public static void a(Context context) {
        if (!TurnNative.INSTANCE.getAvailable()) {
            AbstractC3806e6.c("ATTEND model unavailable: no native runtime on this phone");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C4327g3 c4327g3 = C4327g3.o;
        String strF = c4327g3.f(context);
        try {
            File file = new File(c4327g3.c(context), "pieces.tsv");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), SD.a), 8192);
            try {
                ArrayList arrayList = new ArrayList(48000);
                Ta3.a(bufferedReader, new C4214fd0(arrayList, 2));
                GF2 gf2 = new GF2(arrayList);
                AbstractC8254uh3.a(bufferedReader, null);
                try {
                    C7131qW2 c7131qW2G = B83.g(AbstractC3946ed0.m(new File(c4327g3.c(context), c4327g3.c)));
                    long jNativeOpen = TurnNative.nativeOpen(new File(c4327g3.c(context), "model.onnx").getAbsolutePath(), 1);
                    if (jNativeOpen == 0) {
                        File file2 = AbstractC3806e6.a;
                        AbstractC0094Ax.v("ATTEND model ", strF, " did not load");
                        return;
                    }
                    C6956pr2 c6956pr2 = new C6956pr2(gf2, (Z2) c7131qW2G.Q);
                    long[] jArrF = c6956pr2.f("hello maya", Q50.O);
                    if (jArrF != null) {
                        TurnNative.nativeScore(jNativeOpen, jArrF);
                    }
                    C3791e3 c3791e3 = b;
                    b = new C3791e3(jNativeOpen, c6956pr2, (Y2) c7131qW2G.P, strF);
                    if (c3791e3 != null) {
                        TurnNative.nativeClose(c3791e3.a);
                    }
                    File file3 = AbstractC3806e6.a;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    Y2 y2 = (Y2) c7131qW2G.P;
                    float f = y2.a;
                    float f2 = y2.b;
                    StringBuilder sbM = AbstractC0094Ax.m("ATTEND model ", strF, " loaded in ", jCurrentTimeMillis2);
                    sbM.append("ms low=");
                    sbM.append(f);
                    sbM.append(" high=");
                    sbM.append(f2);
                    AbstractC3806e6.c(sbM.toString());
                } catch (Throwable th) {
                    File file4 = AbstractC3806e6.a;
                    AbstractC0094Ax.v("ATTEND model: addressee.json unreadable (", th.getClass().getSimpleName(), ")");
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC8254uh3.a(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            File file5 = AbstractC3806e6.a;
            AbstractC0094Ax.v("ATTEND model: tokenizer unreadable (", th4.getClass().getSimpleName(), ")");
        }
    }
}
