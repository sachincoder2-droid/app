package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: kk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5586kk0 extends AbstractC6106mg3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C5586kk0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    private final void l(HS2 hs2) throws JSONException {
        char c;
        JSONArray jSONArray;
        Integer num;
        int i;
        String strConcat;
        List<String> listQ0;
        String str;
        if (((C6122mk0) this.b).U || hs2 != ((C6122mk0) this.b).n) {
            AbstractC3806e6.c("LIVE late-open after close — cancelled");
            try {
                ((C7098qO1) hs2).a();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        AbstractC5733lI0.c("t1", "socket-open");
        C6122mk0 c6122mk0 = (C6122mk0) this.b;
        c6122mk0.getClass();
        boolean z = DO0.a;
        XO0 xo0 = c6122mk0.b;
        boolean z2 = xo0.Y;
        String strD = AbstractC4691hP0.d(xo0);
        boolean z3 = AbstractC4691hP0.a.h;
        boolean z4 = DO0.a;
        if (!z2) {
            c = AbstractC5868ln2.x(strD.toLowerCase(Locale.ROOT), "3.8-live", false) ? '\b' : (char) 2;
        } else if (!z3) {
            c = 5;
        } else if (z4) {
            c = 6;
        } else {
            c = AbstractC5868ln2.x(strD.toLowerCase(Locale.ROOT), "extended-thinking", false) ? (char) 7 : (char) 1;
        }
        if (c == 1) {
            JSONArray jSONArray2 = c6122mk0.f;
            jSONArray = new JSONArray();
            int length = jSONArray2.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject == null) {
                    jSONArray.put(jSONArray2.opt(i2));
                } else {
                    JSONObject jSONObject = new JSONObject();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObjectOptJSONObject.get(next));
                    }
                    if (!jSONObject.has("behavior")) {
                        jSONObject.put("behavior", "BLOCKING");
                    }
                    jSONArray.put(jSONObject);
                }
            }
        } else {
            jSONArray = c6122mk0.f;
        }
        c6122mk0.O = c == 1;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        C4423gP0 c4423gP0 = AbstractC4691hP0.a;
        jSONObject3.put("model", AbstractC4691hP0.d(c6122mk0.b));
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("responseModalities", new JSONArray().put("AUDIO"));
        if (c6122mk0.b.P && !c6122mk0.c) {
            jSONObject4.put("enableAffectiveDialog", true);
        }
        String str2 = c6122mk0.b.U;
        if ((str2 == null || jSONObject4.put("thinkingConfig", new JSONObject().put("thinkingLevel", str2)) == null) && (num = c6122mk0.b.Q) != null) {
            jSONObject4.put("thinkingConfig", new JSONObject().put("thinkingBudget", num.intValue()));
        }
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("voiceName", c6122mk0.d);
        jSONObject6.put("prebuiltVoiceConfig", jSONObject7);
        jSONObject5.put("voiceConfig", jSONObject6);
        String str3 = c6122mk0.h;
        if (str3 != null) {
            if (!(!AbstractC8011tn2.o(str3))) {
                str3 = null;
            }
            if (str3 != null) {
                jSONObject5.put("languageCode", str3);
            }
        }
        jSONObject4.put("speechConfig", jSONObject5);
        jSONObject3.put("generationConfig", jSONObject4);
        JSONObject jSONObject8 = new JSONObject();
        List list = c6122mk0.i;
        List list2 = (!(list.isEmpty() ^ true) || C6122mk0.t0) ? null : list;
        if (list2 != null) {
            JSONArray jSONArray3 = new JSONArray();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                jSONArray3.put((String) it.next());
            }
            jSONObject8.put("languageCodes", jSONArray3);
            c6122mk0.N = true;
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("LIVE transcript hints=".concat(list2 != null ? AbstractC6552oM.Q(list2, ",", null, null, null, 62) : "auto"));
        jSONObject3.put("inputAudioTranscription", jSONObject8);
        jSONObject3.put("outputAudioTranscription", new JSONObject());
        if (c6122mk0.k) {
            JSONObject jSONObject9 = new JSONObject();
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put("disabled", true);
            jSONObject9.put("automaticActivityDetection", jSONObject10);
            jSONObject9.put("activityHandling", "START_OF_ACTIVITY_INTERRUPTS");
            jSONObject9.put("turnCoverage", "TURN_INCLUDES_ONLY_ACTIVITY");
            jSONObject3.put("realtimeInputConfig", jSONObject9);
        } else {
            WO0 wo0 = c6122mk0.b.T;
            if (wo0 == null || !(!C6122mk0.r0)) {
                wo0 = null;
            }
            boolean z5 = c6122mk0.b.V && !C6122mk0.s0 && H53.b0;
            if (z5) {
                synchronized (H53.Z) {
                    i = H53.d0 + 1;
                    H53.d0 = i;
                }
                c6122mk0.d0 = i;
            }
            boolean z6 = (!c6122mk0.b.V || C6122mk0.s0 || z5) ? false : true;
            if (wo0 != null || z6) {
                JSONObject jSONObject11 = new JSONObject();
                if (wo0 != null) {
                    c6122mk0.K = true;
                    JSONObject jSONObject12 = new JSONObject();
                    jSONObject12.put("endOfSpeechSensitivity", "END_SENSITIVITY_HIGH");
                    jSONObject12.put("silenceDurationMs", 800);
                    jSONObject11.put("automaticActivityDetection", jSONObject12);
                }
                if (z6) {
                    c6122mk0.M = true;
                    jSONObject11.put("turnCoverage", "TURN_INCLUDES_AUDIO_ACTIVITY_AND_ALL_VIDEO");
                }
                jSONObject3.put("realtimeInputConfig", jSONObject11);
            }
        }
        JSONObject jSONObject13 = new JSONObject();
        String str4 = c6122mk0.j;
        if (str4 != null) {
            jSONObject13.put("handle", str4);
        }
        jSONObject3.put("sessionResumption", jSONObject13);
        JSONObject jSONObject14 = new JSONObject();
        jSONObject14.put("slidingWindow", new JSONObject());
        jSONObject3.put("contextWindowCompression", jSONObject14);
        JSONObject jSONObject15 = new JSONObject();
        jSONObject15.put("parts", new JSONArray().put(new JSONObject().put("text", c6122mk0.e.a())));
        jSONObject3.put("systemInstruction", jSONObject15);
        if (jSONArray.length() > 0) {
            jSONObject3.put("tools", new JSONArray().put(new JSONObject().put("functionDeclarations", jSONArray)));
        }
        jSONObject2.put("setup", jSONObject3);
        String string = jSONObject2.toString();
        AtomicInteger atomicInteger = AbstractC5733lI0.a;
        int length2 = string.length();
        int length3 = c6122mk0.f.length();
        if (c != 2) {
            switch (c) {
                case 1:
                    str = "send";
                    break;
                case 2:
                    str = "-";
                    break;
                case 3:
                    str = "off-switch";
                    break;
                case 4:
                    str = "off-nonblocking";
                    break;
                case 5:
                    str = "off-remote";
                    break;
                case 6:
                    str = "off-refused";
                    break;
                case 7:
                    str = "off-model";
                    break;
                case '\b':
                    str = "unasked-nb";
                    break;
                default:
                    throw null;
            }
            strConcat = " blocking=".concat(str);
        } else {
            strConcat = "";
        }
        AbstractC5733lI0.c("t2", AbstractC1329Mu.e(length2, length3, "setup-sent bytes=", " decls=", strConcat));
        C7098qO1 c7098qO1 = (C7098qO1) hs2;
        c7098qO1.j(string);
        c6122mk0.g(string.length(), "setup");
        long jC = AbstractC2889af3.c(string);
        UO0 uo0 = c6122mk0.j0;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (uo0) {
            uo0.d = jElapsedRealtime;
            uo0.f = true;
            uo0.h(jC);
        }
        C3022b92 c3022b92 = C3022b92.l;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        long j = c6122mk0.k0.a;
        synchronized (c3022b92) {
            c3022b92.d = jElapsedRealtime2;
            c3022b92.e = jC;
            boolean z7 = j > 30000;
            c3022b92.f = z7;
            if (c3022b92.j > 0) {
                c3022b92.h++;
                c3022b92.i += jC;
                if (z7) {
                    c3022b92.k++;
                }
            }
        }
        String str5 = c6122mk0.k0.b;
        if (str5 != null) {
            long j2 = c6122mk0.k0.a;
            int i3 = c6122mk0.k0.c;
            long j3 = c6122mk0.k0.d;
            StringBuilder sbL = AbstractC0094Ax.l("LIVE setup-wait deadline_ms=", j2, " why=", str5);
            sbL.append(" kills=");
            sbL.append(i3);
            sbL.append(" last_setup_ms=");
            sbL.append(j3);
            AbstractC3806e6.c(sbL.toString());
        }
        c6122mk0.V = true;
        synchronized (c6122mk0.W) {
            listQ0 = AbstractC6552oM.q0(c6122mk0.W);
            c6122mk0.W.clear();
        }
        for (String str6 : listQ0) {
            if (c7098qO1.j(str6)) {
                c6122mk0.j0.f(AbstractC2889af3.c(str6));
            }
            c6122mk0.g(str6.length(), "held");
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void e(HS2 hs2, int i, String str) {
        switch (this.a) {
            case 0:
                C6122mk0.b((C6122mk0) this.b, i, str, "CLOSE");
                break;
            default:
                if (k(hs2)) {
                    C1526Or0.b((C1526Or0) this.b);
                }
                break;
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void f(HS2 hs2, int i, String str) {
        switch (this.a) {
            case 0:
                ((C7098qO1) hs2).c(i, str);
                break;
            default:
                ((C7098qO1) hs2).c(1000, null);
                if (k(hs2)) {
                    C1526Or0.b((C1526Or0) this.b);
                }
                break;
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void g(HS2 hs2, Throwable th, GU1 gu1) {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                String message = th.getMessage();
                if (message == null) {
                    message = "WebSocket failure";
                }
                sb.append(message);
                if (gu1 != null) {
                    AbstractC9355yo2.n(" (HTTP ", gu1.R, ")", sb);
                }
                String string = sb.toString();
                ((C6122mk0) this.b).getClass();
                C6122mk0 c6122mk0 = (C6122mk0) this.b;
                if (c6122mk0.X) {
                    string = "open-timeout: ".concat(string);
                }
                C6122mk0.b(c6122mk0, 0, string, "FAILURE");
                break;
            default:
                th.getMessage();
                if (k(hs2)) {
                    C1526Or0.b((C1526Or0) this.b);
                }
                break;
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public void h(C7098qO1 c7098qO1, C1849Ru c1849Ru) {
        switch (this.a) {
            case 0:
                ((C6122mk0) this.b).q = System.currentTimeMillis();
                C6122mk0.c((C6122mk0) this.b);
                ((C6122mk0) this.b).e(c1849Ru.p());
                break;
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void i(C7098qO1 c7098qO1, String str) {
        boolean z;
        switch (this.a) {
            case 0:
                ((C6122mk0) this.b).q = System.currentTimeMillis();
                C6122mk0.c((C6122mk0) this.b);
                ((C6122mk0) this.b).e(str);
                return;
            default:
                C1526Or0 c1526Or0 = (C1526Or0) this.b;
                synchronized (c1526Or0.e) {
                    z = c1526Or0.f == c7098qO1;
                }
                if (z) {
                    try {
                        C1526Or0.a((C1526Or0) this.b, str);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
        }
    }

    @Override // defpackage.AbstractC6106mg3
    public final void j(HS2 hs2) throws JSONException {
        boolean z;
        switch (this.a) {
            case 0:
                l(hs2);
                return;
            default:
                C1526Or0 c1526Or0 = (C1526Or0) this.b;
                synchronized (c1526Or0.e) {
                    if (c1526Or0.f == hs2) {
                        z = true;
                        c1526Or0.j = true;
                    } else {
                        z = false;
                    }
                    break;
                }
                if (!z) {
                    ((C7098qO1) hs2).c(1000, null);
                    return;
                }
                ((C1526Or0) this.b).l = 1000L;
                C1526Or0 c1526Or1 = (C1526Or0) this.b;
                C2544Yl2 c2544Yl2 = c1526Or1.q;
                Boolean boolValueOf = Boolean.valueOf(c1526Or1.j);
                c2544Yl2.getClass();
                c2544Yl2.j(null, boolValueOf);
                ((C1526Or0) this.b).o();
                return;
        }
    }

    public boolean k(HS2 hs2) {
        boolean z;
        C1526Or0 c1526Or0 = (C1526Or0) this.b;
        synchronized (c1526Or0.e) {
            if (c1526Or0.f == hs2) {
                c1526Or0.f = null;
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            C1526Or0 c1526Or1 = (C1526Or0) this.b;
            c1526Or1.j = false;
            C2544Yl2 c2544Yl2 = c1526Or1.q;
            Boolean bool = Boolean.FALSE;
            c2544Yl2.getClass();
            c2544Yl2.j(null, bool);
            ((C1526Or0) this.b).g();
            ((C1526Or0) this.b).o.clear();
        }
        return z;
    }
}
