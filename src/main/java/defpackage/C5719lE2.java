package defpackage;

import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: lE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5719lE2 implements InterfaceC8130uE2 {
    public final String a;
    public final List b;
    public final InterfaceC7594sE2 c;
    public volatile HS2 e;
    public volatile boolean f;
    public volatile boolean h;
    public volatile boolean i;
    public volatile C7098qO1 k;
    public volatile int l;
    public volatile boolean m;
    public volatile long n;
    public volatile long p;
    public volatile int q;
    public volatile long r;
    public volatile long s;
    public volatile long t;
    public volatile long u;
    public volatile boolean v;
    public volatile boolean w;
    public final C4273fq1 d = C4516gk0.b;
    public final AtomicInteger g = new AtomicInteger();
    public final AtomicInteger j = new AtomicInteger();
    public final Object o = new Object();

    public C5719lE2(String str, List list, InterfaceC7594sE2 interfaceC7594sE2) {
        this.a = str;
        this.b = list;
        this.c = interfaceC7594sE2;
    }

    public static final void g(C5719lE2 c5719lE2, HS2 hs2, boolean z) {
        Iterable iterable = c5719lE2.i ? Q50.O : c5719lE2.b;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectJ = AbstractC6079mb1.j("model", "models/gemini-3.5-transcribe-live");
        jSONObjectJ.put("generationConfig", new JSONObject().put("responseModalities", new JSONArray().put("TEXT")));
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        jSONObjectJ.put("inputAudioTranscription", jSONObject2.put("languageCodes", jSONArray));
        JSONObject jSONObjectPut = jSONObject.put("setup", jSONObjectJ);
        File file = AbstractC3806e6.a;
        String str = z ? "STT renew connect" : "STT connect";
        String strQ = AbstractC6552oM.Q(iterable, ",", null, null, null, 62);
        if (strQ.length() == 0) {
            strQ = "auto";
        }
        AbstractC3806e6.c(str + " model=models/gemini-3.5-transcribe-live hints=" + ((Object) strQ));
        ((C7098qO1) hs2).j(jSONObjectPut.toString());
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean a() {
        return this.h;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean b(byte[] bArr) {
        HS2 hs2 = this.e;
        if (hs2 == null || !this.h) {
            return false;
        }
        boolean zJ = ((C7098qO1) hs2).j(new JSONObject().put("realtimeInput", new JSONObject().put("audio", new JSONObject().put("data", Base64.encodeToString(bArr, 2)).put("mimeType", "audio/pcm;rate=16000"))).toString());
        if (zJ) {
            this.s = SystemClock.elapsedRealtime();
        }
        if (this.p != 0) {
            i();
        }
        return zJ;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final void c() {
        j(false);
    }

    @Override // defpackage.InterfaceC8130uE2
    public final void close() {
        this.f = true;
        this.h = false;
        synchronized (this.o) {
            h();
        }
        try {
            HS2 hs2 = this.e;
            if (hs2 != null) {
                ((C7098qO1) hs2).c(1000, "client");
            }
        } catch (Throwable unused) {
        }
        this.e = null;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean d(String str, C0317Da2 c0317Da2) {
        return false;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean e() {
        return false;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean f(int i) {
        return false;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean flush() {
        HS2 hs2 = this.e;
        if (hs2 == null || !this.h) {
            return false;
        }
        this.u = SystemClock.elapsedRealtime();
        return ((C7098qO1) hs2).j("{\"realtimeInput\":{\"audioStreamEnd\":true}}");
    }

    public final void h() {
        C7098qO1 c7098qO1 = this.k;
        if (c7098qO1 != null) {
            try {
                c7098qO1.a();
            } catch (Throwable unused) {
            }
        }
        this.k = null;
        this.l = 0;
        this.m = false;
    }

    public final void i() {
        long j = this.p;
        if (j == 0 || this.f || !this.h) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = j - jElapsedRealtime;
        if ((!this.v && jElapsedRealtime - this.t >= 1500 && jElapsedRealtime - this.u >= 1500) || j2 <= 4000) {
            synchronized (this.o) {
                try {
                    if (this.p != 0 && !this.f) {
                        C7098qO1 c7098qO1 = this.k;
                        if (c7098qO1 == null) {
                            if (this.q >= 3) {
                                return;
                            }
                            this.q++;
                            int iIncrementAndGet = this.j.incrementAndGet();
                            this.m = false;
                            this.n = jElapsedRealtime;
                            this.l = iIncrementAndGet;
                            C4273fq1 c4273fq1 = this.d;
                            KT1 kt1 = new KT1();
                            kt1.f("wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent?key=" + this.a);
                            this.k = c4273fq1.c(kt1.a(), new C3116bX(this, iIncrementAndGet));
                        } else if (this.m) {
                            k(c7098qO1, jElapsedRealtime);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void j(boolean z) {
        synchronized (this.o) {
            this.f = false;
            this.h = false;
            this.w = z;
            h();
            HS2 hs2 = this.e;
            if (hs2 != null) {
                try {
                    ((C7098qO1) hs2).a();
                } catch (Throwable unused) {
                }
            }
            this.e = null;
            this.p = 0L;
            this.q = 0;
            this.v = false;
            this.s = 0L;
            this.t = 0L;
            this.u = 0L;
            int iIncrementAndGet = this.j.incrementAndGet();
            this.g.set(iIncrementAndGet);
            C4273fq1 c4273fq1 = this.d;
            KT1 kt1 = new KT1();
            kt1.f("wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent?key=" + this.a);
            this.e = c4273fq1.c(kt1.a(), new C3116bX(this, iIncrementAndGet));
        }
    }

    public final void k(HS2 hs2, long j) {
        HS2 hs3 = this.e;
        long j2 = j - this.r;
        this.g.set(this.l);
        this.e = hs2;
        this.k = null;
        this.l = 0;
        this.m = false;
        this.p = 0L;
        this.q = 0;
        this.v = false;
        this.r = j;
        if (hs3 != null) {
            try {
                ((C7098qO1) hs3).c(1000, "renewed");
            } catch (Throwable unused) {
            }
        }
        File file = AbstractC3806e6.a;
        StringBuilder sbA = AbstractC2868ab2.a(j - this.n, "STT renewed ms=", " old_age_ms=");
        sbA.append(j2);
        AbstractC3806e6.c(sbA.toString());
    }
}
