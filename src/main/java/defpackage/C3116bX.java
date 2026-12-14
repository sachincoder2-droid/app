package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: bX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3116bX extends AbstractC6106mg3 {
    public final /* synthetic */ int a = 0;
    public final int b;
    public boolean c;
    public final /* synthetic */ InterfaceC8130uE2 d;

    public C3116bX(int i, C3383cX c3383cX) {
        this.b = i;
        this.d = c3383cX;
    }

    @Override // defpackage.AbstractC6106mg3
    public final void e(HS2 hs2, int i, String str) {
        switch (this.a) {
            case 0:
                l(i, str, 0);
                break;
            default:
                m(i, str, 0);
                break;
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void f(HS2 hs2, int i, String str) {
        switch (this.a) {
            case 0:
                ((C7098qO1) hs2).c(1000, null);
                l(i, str, 0);
                break;
            default:
                ((C7098qO1) hs2).c(1000, null);
                m(i, str, 0);
                break;
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void g(HS2 hs2, Throwable th, GU1 gu1) {
        switch (this.a) {
            case 0:
                String message = th.getMessage();
                if (message == null) {
                    message = "failure";
                }
                l(0, message, gu1 != null ? gu1.R : 0);
                break;
            default:
                String message2 = th.getMessage();
                if (message2 == null) {
                    message2 = "failure";
                }
                m(0, message2, gu1 != null ? gu1.R : 0);
                break;
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void h(C7098qO1 c7098qO1, C1849Ru c1849Ru) {
        switch (this.a) {
            case 0:
                if (k()) {
                    C3383cX.g((C3383cX) this.d, c1849Ru.p());
                }
                break;
            default:
                n(c7098qO1, c1849Ru.p());
                break;
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void i(C7098qO1 c7098qO1, String str) {
        switch (this.a) {
            case 0:
                if (k()) {
                    C3383cX.g((C3383cX) this.d, str);
                }
                break;
            default:
                n(c7098qO1, str);
                break;
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void j(HS2 hs2) {
        switch (this.a) {
            case 0:
                if (k()) {
                    ((C3383cX) this.d).h = true;
                    ((C3383cX) this.d).i = System.currentTimeMillis();
                    C3383cX c3383cX = (C3383cX) this.d;
                    int i = this.b;
                    ScheduledExecutorService scheduledExecutorService = c3383cX.j;
                    if (scheduledExecutorService != null) {
                        scheduledExecutorService.shutdownNow();
                    }
                    c3383cX.j = null;
                    ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC2989b3(4));
                    c3383cX.j = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                    scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new RunnableC6157mt(i, c3383cX, hs2), 4000L, 4000L, TimeUnit.MILLISECONDS);
                    AbstractC3806e6.c("STT ready (deepgram)");
                    ((C3383cX) this.d).b.a();
                    break;
                }
                break;
            default:
                int i2 = ((C5719lE2) this.d).g.get();
                int i3 = this.b;
                boolean z = i3 == i2;
                C5719lE2 c5719lE2 = (C5719lE2) this.d;
                if (z) {
                    C5719lE2.g(c5719lE2, hs2, false);
                } else if (i3 == c5719lE2.l) {
                    C5719lE2.g(c5719lE2, hs2, true);
                }
                break;
        }
    }

    public boolean k() {
        return this.b == ((C3383cX) this.d).g.get();
    }

    public void l(int i, String str, int i2) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (k()) {
            C3383cX c3383cX = (C3383cX) this.d;
            boolean z = c3383cX.h;
            c3383cX.h = false;
            c3383cX.e = null;
            ScheduledExecutorService scheduledExecutorService = c3383cX.j;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
            c3383cX.j = null;
            if (c3383cX.f) {
                return;
            }
            int iA = AbstractC9083xn2.a(str, i2, z);
            File file = AbstractC3806e6.a;
            StringBuilder sbK = AbstractC1329Mu.k(i, i2, "STT lost (deepgram) code=", " http=", " cause=");
            sbK.append(AbstractC7055qD2.t(iA));
            sbK.append(" reason=");
            sbK.append(str);
            AbstractC3806e6.c(sbK.toString());
            InterfaceC7594sE2 interfaceC7594sE2 = c3383cX.b;
            if (AbstractC8011tn2.o(str)) {
                str = AbstractC6494o8.j("close ", i);
            }
            interfaceC7594sE2.j(iA, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    public void m(int i, String str, int i2) {
        char c;
        if (this.c) {
            return;
        }
        this.c = true;
        int i3 = ((C5719lE2) this.d).g.get();
        int i4 = this.b;
        if (!(i4 == i3)) {
            if (i4 == ((C5719lE2) this.d).l) {
                C5719lE2 c5719lE2 = (C5719lE2) this.d;
                synchronized (c5719lE2.o) {
                    c5719lE2.k = null;
                    c5719lE2.l = 0;
                    c5719lE2.m = false;
                }
                File file = AbstractC3806e6.a;
                String strP0 = AbstractC5868ln2.p0(80, str);
                int i5 = c5719lE2.q;
                StringBuilder sbK = AbstractC0094Ax.k("STT renew failed code=", i, " reason=", strP0, " tries=");
                sbK.append(i5);
                AbstractC3806e6.c(sbK.toString());
                return;
            }
            return;
        }
        C5719lE2 c5719lE3 = (C5719lE2) this.d;
        c5719lE3.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - c5719lE3.r;
        long j2 = jElapsedRealtime - (c5719lE3.s != 0 ? c5719lE3.s : c5719lE3.r);
        synchronized (c5719lE3.o) {
            if (i4 != c5719lE3.g.get()) {
                return;
            }
            boolean z = c5719lE3.h;
            c5719lE3.h = false;
            c5719lE3.e = null;
            c5719lE3.h();
            if (c5719lE3.f) {
                return;
            }
            if (z) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                if (AbstractC5868ln2.x(lowerCase, "goaway", false) || AbstractC5868ln2.x(lowerCase, "go away", false)) {
                    c = 3;
                } else if ((AbstractC5868ln2.x(lowerCase, "operation was aborted", false) || AbstractC5868ln2.x(lowerCase, "client inactivity", false)) && j2 >= 45000) {
                    c = 2;
                } else {
                    c = 1;
                }
            } else {
                c = 1;
            }
            if (c != 1) {
                File file2 = AbstractC3806e6.a;
                StringBuilder sbL = AbstractC1329Mu.l("STT recycled kind=", i, c == 2 ? "idle" : "goaway", " code=", " age_ms=");
                sbL.append(j);
                sbL.append(" idle_ms=");
                sbL.append(j2);
                sbL.append(" - reconnecting quietly");
                AbstractC3806e6.c(sbL.toString());
                c5719lE3.j(true);
                return;
            }
            List list = AbstractC9083xn2.a;
            int iA = AbstractC9083xn2.a(str, i2, z || c5719lE3.w);
            if (iA != 2 || c5719lE3.i || !(!c5719lE3.b.isEmpty())) {
                File file3 = AbstractC3806e6.a;
                StringBuilder sbK2 = AbstractC1329Mu.k(i, i2, "STT lost code=", " http=", " cause=");
                sbK2.append(AbstractC7055qD2.t(iA));
                sbK2.append(" reason=");
                sbK2.append(str);
                AbstractC3806e6.c(sbK2.toString());
                c5719lE3.c.j(iA, AbstractC8011tn2.o(str) ? AbstractC6494o8.j("close ", i) : str);
                return;
            }
            c5719lE3.i = true;
            File file4 = AbstractC3806e6.a;
            AbstractC3806e6.c("STT handshake refused (close " + i + " " + str + ") — retrying without language hints");
            c5719lE3.j(false);
        }
    }

    public void n(C7098qO1 c7098qO1, String str) {
        Object nu1;
        String strOptString;
        String strOptString2;
        String string;
        int i = ((C5719lE2) this.d).g.get();
        int i2 = this.b;
        if (!(i2 == i)) {
            if (i2 == ((C5719lE2) this.d).l) {
                C5719lE2 c5719lE2 = (C5719lE2) this.d;
                c5719lE2.getClass();
                try {
                    nu1 = Boolean.valueOf(new JSONObject(str).has("setupComplete"));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object obj = Boolean.FALSE;
                if (nu1 instanceof NU1) {
                    nu1 = obj;
                }
                if (((Boolean) nu1).booleanValue()) {
                    synchronized (c5719lE2.o) {
                        if (c5719lE2.k != c7098qO1) {
                            return;
                        }
                        c5719lE2.m = true;
                        c5719lE2.i();
                        return;
                    }
                }
                return;
            }
            return;
        }
        C5719lE2 c5719lE3 = (C5719lE2) this.d;
        c5719lE3.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("setupComplete")) {
                c5719lE3.h = true;
                c5719lE3.r = SystemClock.elapsedRealtime();
                AbstractC3806e6.c("STT ready");
                c5719lE3.c.a();
                return;
            }
            if (jSONObject.has("goAway") && c5719lE3.p == 0) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("goAway");
                String strOptString3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("timeLeft") : null;
                Double dI = (strOptString3 == null || (string = AbstractC5868ln2.s0(strOptString3).toString()) == null) ? null : AbstractC7475rn2.i(AbstractC5868ln2.Z(string, "s"));
                long jDoubleValue = (dI == null || dI.doubleValue() <= 0.0d) ? 20000L : (long) (dI.doubleValue() * ((double) 1000));
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                c5719lE3.q = 0;
                c5719lE3.p = jElapsedRealtime + jDoubleValue;
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("STT goAway time_left_ms=" + jDoubleValue + " age_ms=" + (jElapsedRealtime - c5719lE3.r));
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("voiceActivity");
            String strOptString4 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("type") : null;
            if (AbstractC2894ag3.b(strOptString4, "ACTIVITY_START")) {
                c5719lE3.v = true;
            } else if (AbstractC2894ag3.b(strOptString4, "ACTIVITY_END")) {
                c5719lE3.v = false;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("serverContent");
            if (jSONObjectOptJSONObject3 != null) {
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("interimInputTranscription");
                if (jSONObjectOptJSONObject4 != null && (strOptString2 = jSONObjectOptJSONObject4.optString("text")) != null) {
                    if (!(!AbstractC8011tn2.o(strOptString2))) {
                        strOptString2 = null;
                    }
                    if (strOptString2 != null) {
                        c5719lE3.t = SystemClock.elapsedRealtime();
                        c5719lE3.c.d(strOptString2);
                    }
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("inputTranscription");
                if (jSONObjectOptJSONObject5 != null && (strOptString = jSONObjectOptJSONObject5.optString("text")) != null) {
                    String str2 = AbstractC8011tn2.o(strOptString) ^ true ? strOptString : null;
                    if (str2 != null) {
                        c5719lE3.t = SystemClock.elapsedRealtime();
                        c5719lE3.c.h(str2);
                    }
                }
            }
            if (c5719lE3.p != 0) {
                c5719lE3.i();
            }
        } catch (Exception unused) {
        }
    }

    public C3116bX(C5719lE2 c5719lE2, int i) {
        this.d = c5719lE2;
        this.b = i;
    }
}
