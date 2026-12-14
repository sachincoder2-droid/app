package defpackage;

import android.content.Context;
import com.getmaya.android.core.engine.turn.TurnNative;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: xF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8938xF2 implements AF2 {
    public static volatile C3791e3 P;
    public static final C8938xF2 O = new C8938xF2();
    public static final AtomicBoolean Q = new AtomicBoolean(false);
    public static final AtomicReference R = new AtomicReference(null);
    public static final AtomicBoolean S = new AtomicBoolean(false);
    public static final ExecutorService T = Executors.newSingleThreadExecutor(new ThreadFactoryC2989b3(14));

    public static int b() {
        String string;
        C3791e3 c3791e3 = P;
        String str = c3791e3 != null ? c3791e3.b : null;
        if (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) {
            return 0;
        }
        int length = string.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isDigit(string.charAt(i))) {
                string = string.substring(0, i);
                break;
            }
        }
        Integer numJ = AbstractC7743sn2.j(10, string);
        if (numJ != null) {
            return numJ.intValue();
        }
        return 0;
    }

    public static void d(Context context) {
        Object nu1;
        if (!TurnNative.INSTANCE.getAvailable()) {
            AbstractC3806e6.c("TURN detector unavailable: no native runtime on this phone");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        CF2 cf2 = CF2.o;
        String strF = cf2.f(context);
        try {
            File file = new File(cf2.c(context), "pieces.tsv");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), SD.a), 8192);
            try {
                ArrayList arrayList = new ArrayList(48000);
                Ta3.a(bufferedReader, new C4214fd0(arrayList, 2));
                GF2 gf2 = new GF2(arrayList);
                AbstractC8254uh3.a(bufferedReader, null);
                try {
                    nu1 = e(AbstractC3946ed0.m(new File(cf2.c(context), cf2.c)));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object kf2 = new KF2();
                if (nu1 instanceof NU1) {
                    nu1 = kf2;
                }
                KF2 kf3 = (KF2) nu1;
                CF2 cf3 = CF2.o;
                cf3.getClass();
                long jNativeOpen = TurnNative.nativeOpen(new File(cf3.c(context), "model.onnx").getAbsolutePath(), 2);
                if (jNativeOpen == 0) {
                    File file2 = AbstractC3806e6.a;
                    AbstractC0094Ax.v("TURN detector: model ", strF, " did not load");
                    return;
                }
                C2231Vl1 c2231Vl1 = new C2231Vl1(gf2);
                long[] jArrO = c2231Vl1.o("hello maya", Q50.O);
                if (jArrO != null) {
                    TurnNative.nativeScore(jNativeOpen, jArrO);
                }
                C3791e3 c3791e3 = P;
                P = new C3791e3(jNativeOpen, c2231Vl1, kf3, strF);
                if (c3791e3 != null) {
                    TurnNative.nativeClose(c3791e3.a);
                }
                File file3 = AbstractC3806e6.a;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                float f = kf3.a;
                float f2 = kf3.e;
                StringBuilder sbM = AbstractC0094Ax.m("TURN detector ", strF, " loaded in ", jCurrentTimeMillis2);
                sbM.append("ms threshold=");
                sbM.append(f);
                sbM.append(" low=");
                sbM.append(f2);
                AbstractC3806e6.c(sbM.toString());
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC8254uh3.a(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            File file4 = AbstractC3806e6.a;
            AbstractC0094Ax.v("TURN detector: tokenizer unreadable (", th4.getClass().getSimpleName(), ")");
        }
    }

    public static KF2 e(String str) {
        JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("runtime");
        if (jSONObjectOptJSONObject == null) {
            return new KF2();
        }
        float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("threshold", 0.5f);
        return new KF2(fOptDouble, jSONObjectOptJSONObject.optLong("min_delay_ms", 400L), jSONObjectOptJSONObject.optLong("incomplete_delay_ms", 1500L), jSONObjectOptJSONObject.optLong("max_delay_ms", 3000L), (float) jSONObjectOptJSONObject.optDouble("low_threshold", fOptDouble));
    }

    @Override // defpackage.AF2
    public final boolean a() {
        return P != null;
    }

    @Override // defpackage.AF2
    public final KF2 c() {
        KF2 kf2;
        C3791e3 c3791e3 = P;
        return (c3791e3 == null || (kf2 = (KF2) c3791e3.d) == null) ? new KF2() : kf2;
    }

    @Override // defpackage.AF2
    public final void f(List list, String str, InterfaceC0555Fi0 interfaceC0555Fi0) {
        if (P == null || AbstractC8011tn2.o(str)) {
            return;
        }
        R.set(new C8670wF2(list, str, interfaceC0555Fi0));
        if (S.compareAndSet(false, true)) {
            T.execute(new RunnableC1963Sw1(this, 18));
        }
    }
}
