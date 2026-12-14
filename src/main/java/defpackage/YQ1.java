package defpackage;

import android.os.SystemClock;
import java.net.UnknownHostException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class YQ1 extends AbstractC6106mg3 {
    public final int a;
    public final /* synthetic */ NR1 b;

    public YQ1(NR1 nr1, int i) {
        this.b = nr1;
        this.a = i;
    }

    @Override // defpackage.AbstractC6106mg3
    public final void e(HS2 hs2, int i, String str) {
        boolean zK = k();
        NR1 nr1 = this.b;
        if (zK) {
            String str2 = "closed code=" + i + " reason=" + AbstractC5868ln2.p0(40, str);
            nr1.getClass();
            NR1.U(str2);
        }
        nr1.G(this.a, false);
    }

    @Override // defpackage.AbstractC6106mg3
    public final void f(HS2 hs2, int i, String str) {
        try {
            ((C7098qO1) hs2).c(1000, null);
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void g(HS2 hs2, Throwable th, GU1 gu1) {
        String str;
        String str2;
        int i;
        th.getMessage();
        if (k()) {
            C3036bD c3036bD = this.b.j;
            Integer numValueOf = gu1 != null ? Integer.valueOf(gu1.R) : null;
            String str3 = "code=" + numValueOf + " " + th.getClass().getSimpleName();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (c3036bD) {
                if (!str3.equals((String) c3036bD.c) || jElapsedRealtime - c3036bD.b >= 600000) {
                    if (!str3.equals((String) c3036bD.c) || (i = c3036bD.a) <= 0) {
                        str = "";
                    } else {
                        str = " (+" + i + " like it since the last line)";
                    }
                    c3036bD.c = str3;
                    c3036bD.b = jElapsedRealtime;
                    c3036bD.a = 0;
                    str2 = "failure " + str3 + str;
                } else {
                    c3036bD.a++;
                    str2 = null;
                }
            }
            if (str2 != null) {
                this.b.getClass();
                NR1.U(str2);
            }
            Integer numValueOf2 = gu1 != null ? Integer.valueOf(gu1.R) : null;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((numValueOf2 == null || numValueOf2.intValue() != 401) && (numValueOf2 == null || numValueOf2.intValue() != 403)) || (this.b.k != 0 && jElapsedRealtime2 - this.b.k <= 60000)) {
                this.b.G(this.a, th instanceof UnknownHostException);
                return;
            }
            this.b.k = jElapsedRealtime2;
            NR1 nr1 = this.b;
            synchronized (nr1.o) {
                if (this.a != nr1.p) {
                    return;
                }
                nr1.p++;
                nr1.g = null;
                this.b.P(false);
                NR1 nr2 = this.b;
                AbstractC5030if3.f(nr2.e, null, 0, new UQ1(nr2, numValueOf2, null), 3);
            }
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void i(C7098qO1 c7098qO1, String str) {
        if (k()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("type");
                if (AbstractC2894ag3.b(strOptString, "pong")) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    this.b.b0 = jElapsedRealtime;
                    double dOptDouble = jSONObject.optDouble("ts", Double.NaN);
                    NR1 nr1 = this.b;
                    AbstractC5030if3.f(nr1.A, null, 0, new VQ1(nr1, dOptDouble, jElapsedRealtime, null), 3);
                    return;
                }
                if (AbstractC8011tn2.u(strOptString, "voice.", false)) {
                    NR1 nr2 = this.b;
                    AbstractC5030if3.f(nr2.A, null, 0, new WQ1(nr2, jSONObject, null), 3);
                } else {
                    NR1 nr3 = this.b;
                    AbstractC5030if3.f(nr3.e, null, 0, new XQ1(nr3, jSONObject, null), 3);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void j(HS2 hs2) throws JSONException {
        if (!k()) {
            try {
                ((C7098qO1) hs2).c(1000, "stale");
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        this.b.i = 2000L;
        C3036bD c3036bD = this.b.j;
        synchronized (c3036bD) {
            c3036bD.c = null;
            c3036bD.a = 0;
        }
        this.b.P(true);
        this.b.getClass();
        NR1.U("connected");
        NR1 nr1 = this.b;
        C4795hn c4795hn = nr1.D;
        synchronized (c4795hn) {
            c4795hn.d = null;
            c4795hn.a = 0L;
            c4795hn.b = 0L;
            c4795hn.c = -1L;
        }
        nr1.N();
        nr1.O();
        NR1.K(nr1, true, 3);
        AbstractC5030if3.f(nr1.e, null, 0, new C7645sR1(nr1, null), 3);
        InterfaceC0035Ai0 interfaceC0035Ai0 = AbstractC7649sS1.a;
        InterfaceC0035Ai0 interfaceC0035Ai1 = AbstractC7649sS1.b;
        if (interfaceC0035Ai1 != null) {
            try {
                interfaceC0035Ai1.a();
            } catch (Throwable unused2) {
            }
        }
    }

    public final boolean k() {
        return this.a == this.b.p;
    }
}
