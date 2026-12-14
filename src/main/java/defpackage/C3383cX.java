package defpackage;

import java.io.File;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: cX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3383cX implements InterfaceC8130uE2 {
    public final String a;
    public final InterfaceC7594sE2 b;
    public volatile C7098qO1 e;
    public volatile boolean f;
    public volatile boolean h;
    public volatile long i;
    public ScheduledExecutorService j;
    public final String c = "multi";
    public final C4273fq1 d = C4516gk0.b;
    public final AtomicInteger g = new AtomicInteger();

    static {
        B52.i("bn", "ur", "ne", "ta", "te", "mr", "gu", "kn", "pa", "as");
    }

    public C3383cX(String str, InterfaceC7594sE2 interfaceC7594sE2) {
        this.a = str;
        this.b = interfaceC7594sE2;
    }

    public static final void g(C3383cX c3383cX, String str) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        c3383cX.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (AbstractC2894ag3.b(jSONObject.optString("type"), "Results")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("channel");
                String strOptString = (jSONObjectOptJSONObject2 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("alternatives")) == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject.optString("transcript");
                if (strOptString == null) {
                    strOptString = "";
                }
                boolean zOptBoolean = jSONObject.optBoolean("from_finalize");
                boolean z = !AbstractC8011tn2.o(strOptString);
                InterfaceC7594sE2 interfaceC7594sE2 = c3383cX.b;
                if (z) {
                    if (jSONObject.optBoolean("is_final")) {
                        interfaceC7594sE2.h(strOptString);
                    } else {
                        interfaceC7594sE2.d(strOptString);
                    }
                }
                if (zOptBoolean) {
                    interfaceC7594sE2.b();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean a() {
        return this.h;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean b(byte[] bArr) {
        C7098qO1 c7098qO1 = this.e;
        if (c7098qO1 == null || !this.h) {
            return false;
        }
        this.i = System.currentTimeMillis();
        return c7098qO1.i(2, C7191qj1.B(bArr));
    }

    @Override // defpackage.InterfaceC8130uE2
    public final void c() {
        this.f = false;
        this.h = false;
        C7098qO1 c7098qO1 = this.e;
        if (c7098qO1 != null) {
            try {
                c7098qO1.a();
            } catch (Throwable unused) {
            }
        }
        this.e = null;
        int iIncrementAndGet = this.g.incrementAndGet();
        KT1 kt1 = new KT1();
        kt1.f("wss://api.deepgram.com/v1/listen?model=nova-3&language=" + this.c + "&encoding=linear16&sample_rate=16000&channels=1&interim_results=true&smart_format=true");
        String str = this.a;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' <= cCharAt && cCharAt < 127) {
                sb.append(cCharAt);
            }
        }
        kt1.c.a("Authorization", "Token ".concat(sb.toString()));
        LT1 lt1A = kt1.a();
        File file = AbstractC3806e6.a;
        PU1.f("STT connect deepgram model=nova-3 language=", this.c);
        this.e = this.d.c(lt1A, new C3116bX(iIncrementAndGet, this));
    }

    @Override // defpackage.InterfaceC8130uE2
    public final void close() {
        this.f = true;
        this.h = false;
        ScheduledExecutorService scheduledExecutorService = this.j;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
        this.j = null;
        try {
            C7098qO1 c7098qO1 = this.e;
            if (c7098qO1 != null) {
                c7098qO1.j(new JSONObject().put("type", "CloseStream").toString());
            }
            C7098qO1 c7098qO2 = this.e;
            if (c7098qO2 != null) {
                c7098qO2.c(1000, "client");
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
        return true;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean f(int i) {
        return false;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean flush() {
        C7098qO1 c7098qO1 = this.e;
        if (c7098qO1 != null && this.h) {
            return c7098qO1.j("{\"type\":\"Finalize\"}");
        }
        return false;
    }
}
