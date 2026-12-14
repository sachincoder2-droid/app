package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.agentic.HunterSttNative;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: Mu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1330Mu0 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1954Su0 P;

    public /* synthetic */ RunnableC1330Mu0(C1954Su0 c1954Su0, int i) {
        this.O = i;
        this.P = c1954Su0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object nu1;
        Object nu2;
        PV2 pv2B;
        switch (this.O) {
            case 0:
                C1954Su0 c1954Su0 = this.P;
                if (c1954Su0.V || c1954Su0.W) {
                    return;
                }
                c1954Su0.a.e();
                return;
            case 1:
                this.P.O = 0L;
                return;
            case 2:
                C1954Su0 c1954Su1 = this.P;
                long jLongValue = ((Number) c1954Su1.c.a()).longValue();
                if (!HunterSttNative.INSTANCE.getAvailable()) {
                    c1954Su1.h("native library not on this phone");
                    return;
                }
                Context context = c1954Su1.e;
                C0083Au0 c0083Au0 = c1954Su1.d;
                try {
                    c0083Au0.getClass();
                    JSONObject jSONObject = new JSONObject(AbstractC3946ed0.m(new File(c0083Au0.c(context), c0083Au0.c)));
                    nu1 = new C9645zu0(jSONObject.optString("version"), jSONObject.getInt("blank"));
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                C9645zu0 c9645zu0 = (C9645zu0) nu1;
                try {
                    byte[] bArr = AbstractC1123Ku0.a;
                    C0083Au0 c0083Au1 = c1954Su1.d;
                    Context context2 = c1954Su1.e;
                    c0083Au1.getClass();
                    nu2 = AbstractC1123Ku0.e(AbstractC3946ed0.m(new File(c0083Au1.c(context2), "pieces.tsv")));
                    break;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                Object obj = Q50.O;
                if (nu2 instanceof NU1) {
                    nu2 = obj;
                }
                List list = (List) nu2;
                if (c9645zu0 == null || list.isEmpty() || !c1954Su1.d.g(c1954Su1.e)) {
                    c1954Su1.h("model not installed");
                    return;
                }
                C7191qj1 c7191qj1 = C7191qj1.T;
                long jT = c7191qj1.t(c1954Su1.e, c1954Su1.d, c9645zu0);
                if (jT == 0) {
                    c1954Su1.h("model would not open");
                    return;
                }
                if (c1954Su1.V) {
                    return;
                }
                c1954Su1.O = jT;
                c1954Su1.P = c9645zu0.b;
                c1954Su1.Q = list;
                boolean zNativeHasLogprobs = HunterSttNative.nativeHasLogprobs(jT);
                c1954Su1.R = zNativeHasLogprobs;
                if (zNativeHasLogprobs) {
                    Context context3 = c1954Su1.e;
                    C0083Au0 c0083Au2 = c1954Su1.d;
                    String str = c9645zu0.a;
                    synchronized (c7191qj1) {
                        if (C7191qj1.a0 != c0083Au2 || !C7191qj1.Z.equals(str) || (pv2B = C7191qj1.Y) == null) {
                            File file = new File(c0083Au2.c(context3), "lm.bin");
                            if (!c0083Au2.e.contains("lm.bin") || !file.isFile()) {
                                file = null;
                            }
                            if (file != null) {
                                int i = PV2.l;
                                pv2B = Hg3.b(file);
                            } else {
                                pv2B = null;
                            }
                            C7191qj1.Y = pv2B;
                            C7191qj1.Z = str;
                            C7191qj1.a0 = c0083Au2;
                        }
                    }
                } else {
                    pv2B = null;
                }
                c1954Su1.S = pv2B;
                C3718dl1 c3718dl1 = C5075iq0.a;
                Context context4 = c1954Su1.e;
                InterfaceC0139Bi0 interfaceC0139Bi0 = c1954Su1.b;
                if (pv2B == null) {
                    C5075iq0.a = null;
                    C5075iq0.c = null;
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if ((C5075iq0.a == null || C5075iq0.c != pv2B || C5075iq0.d || jCurrentTimeMillis - C5075iq0.b > 86400000) && C5075iq0.f.compareAndSet(false, true)) {
                        Thread thread = new Thread(new RunnableC3524d3(context4.getApplicationContext(), pv2B, interfaceC0139Bi0, 14), "hstt-names");
                        thread.setDaemon(true);
                        thread.start();
                    }
                }
                RA0 ra0 = c1954Su1.L;
                SharedPreferences sharedPreferences = (SharedPreferences) ra0.Q;
                c1954Su1.M = !AbstractC2894ag3.b(sharedPreferences.getString("session", null), ((MH0) ra0.P).name()) ? new NH0(null, null, 0, 15, 0) : new NH0(RA0.o(sharedPreferences.getString("habit", null)), RA0.o(sharedPreferences.getString("seen", null)), sharedPreferences.getInt("agree", 0), sharedPreferences.getInt("against", 0));
                C6388nj2 c6388nj2 = C6388nj2.a;
                Context context5 = c1954Su1.e;
                InterfaceC0139Bi0 interfaceC0139Bi1 = c1954Su1.b;
                InterfaceC0139Bi0 interfaceC0139Bi2 = AbstractC7753sq0.a;
                C6388nj2.d = context5.getApplicationContext();
                try {
                    C6388nj2.j.execute(new RunnableC1963Sw1(interfaceC0139Bi1));
                    break;
                } catch (Throwable unused) {
                }
                c1954Su1.X = true;
                InterfaceC0139Bi0 interfaceC0139Bi3 = c1954Su1.b;
                String str2 = c9645zu0.a;
                long jLongValue2 = ((Number) c1954Su1.c.a()).longValue() - jLongValue;
                boolean z = c1954Su1.R;
                boolean z2 = c1954Su1.d == C0083Au0.o;
                Object obj2 = c1954Su1.M.a;
                if (obj2 == null) {
                    obj2 = "open";
                }
                PV2 pv2 = c1954Su1.S;
                int length = pv2 != null ? pv2.e.length + pv2.g.length + pv2.i.length : 0;
                StringBuilder sbM = AbstractC0094Ax.m("STT connect hunter model=", str2, " open_ms=", jLongValue2);
                sbM.append(" one_script=");
                sbM.append(z);
                sbM.append(" bangla_model=");
                sbM.append(z2);
                sbM.append(" habit=");
                sbM.append(obj2);
                sbM.append(" lm=");
                sbM.append(length);
                interfaceC0139Bi3.k(sbM.toString());
                c1954Su1.a.a();
                return;
            default:
                C1954Su0 c1954Su2 = this.P;
                if (c1954Su2.V || c1954Su2.W) {
                    return;
                }
                c1954Su2.a.d("");
                return;
        }
    }
}
